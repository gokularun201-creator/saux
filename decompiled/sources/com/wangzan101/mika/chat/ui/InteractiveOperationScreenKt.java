package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.task.ScreenControl;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: InteractiveOperationScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aC\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"InteractiveOperationScreen", "", "run", "Lcom/wangzan101/mika/task/ScreenControl;", "frame", "Landroid/graphics/Bitmap;", "mode", "Lcom/wangzan101/mika/chat/ui/PipMode;", "onConversations", "Lkotlin/Function0;", "onClose", "(Lcom/wangzan101/mika/task/ScreenControl;Landroid/graphics/Bitmap;Lcom/wangzan101/mika/chat/ui/PipMode;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "control", "Lcom/wangzan101/mika/core/run/ManualControl$State;", "busy", "", "text", "", "viewport", "Landroidx/compose/ui/unit/IntSize;", "resizing"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InteractiveOperationScreenKt {

    /* JADX INFO: compiled from: InteractiveOperationScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ManualControl.State.values().length];
            try {
                iArr[ManualControl.State.Automatic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ManualControl.State.Requesting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ManualControl.State.Manual.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ManualControl.State.Closed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InteractiveOperationScreen$lambda$19(ScreenControl screenControl, Bitmap bitmap, PipMode pipMode, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        InteractiveOperationScreen(screenControl, bitmap, pipMode, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$InteractiveOperationScreen$lambda$11(MutableState mutableState) {
        return InteractiveOperationScreen$lambda$11(mutableState);
    }

    public static final /* synthetic */ boolean access$InteractiveOperationScreen$lambda$2(MutableState mutableState) {
        return InteractiveOperationScreen$lambda$2(mutableState);
    }

    public static final /* synthetic */ String access$InteractiveOperationScreen$lambda$5(MutableState mutableState) {
        return InteractiveOperationScreen$lambda$5(mutableState);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:154:0x040c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0449  */
    /* JADX WARN: Code duplicated, block: B:159:0x044c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x044e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0450  */
    /* JADX WARN: Code duplicated, block: B:162:0x0453  */
    /* JADX WARN: Code duplicated, block: B:164:0x0459  */
    /* JADX WARN: Code duplicated, block: B:165:0x045c  */
    /* JADX WARN: Code duplicated, block: B:166:0x045f  */
    /* JADX WARN: Code duplicated, block: B:169:0x046e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0471  */
    /* JADX WARN: Code duplicated, block: B:173:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:175:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:178:0x04e4  */
    public static final void InteractiveOperationScreen(final ScreenControl run, final Bitmap bitmap, final PipMode mode, final Function0<Unit> onConversations, final Function0<Unit> onClose, Composer composer, final int i) {
        int i2;
        Object objMutableStateOf$default;
        MutableState mutableState;
        State state;
        MutableState mutableState2;
        MutableState mutableState3;
        Context context;
        Composer composer2;
        int i3;
        Composer composer3;
        boolean z;
        boolean z2;
        Object objRememberedValue;
        Composer composer4;
        int i4;
        final Context context2;
        int i5;
        int i6;
        ComposableLambda composableLambdaRememberComposableLambda;
        boolean zChanged;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(onConversations, "onConversations");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(-481645889);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(run) : composerStartRestartGroup.changedInstance(run) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bitmap) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(mode.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onConversations) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClose) ? 16384 : 8192;
        }
        int i7 = i2;
        if ((i7 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer4 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-481645889, i7, -1, "com.wangzan101.mika.chat.ui.InteractiveOperationScreen (InteractiveOperationScreen.kt:44)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(run.getManualControl().getState(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue3 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue3).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context3 = (Context) objConsume;
            String key = run.getKey();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(key);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            String key2 = run.getKey();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(key2);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            boolean z3 = InteractiveOperationScreen$lambda$0(stateCollectAsState) == ManualControl.State.Manual;
            String key3 = run.getKey();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged4 = composerStartRestartGroup.changed(key3);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(IntSize.m6464boximpl(IntSize.INSTANCE.m6477getZeroYbymL2g()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue6 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            String key4 = run.getKey();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged5 = composerStartRestartGroup.changed(key4);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue7;
            }
            MutableState mutableState7 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            String key5 = run.getKey();
            IntSize intSizeM6464boximpl = IntSize.m6464boximpl(InteractiveOperationScreen$lambda$8(mutableState6));
            Boolean boolValueOf = Boolean.valueOf(bitmap != null);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i8 = i7 & 14;
            boolean zChanged6 = composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changedInstance(bitmap) | composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changed(mutableState7) | (i8 == 4 || ((i7 & 8) != 0 && composerStartRestartGroup.changedInstance(run)));
            InteractiveOperationScreenKt$InteractiveOperationScreen$1$1 interactiveOperationScreenKt$InteractiveOperationScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || interactiveOperationScreenKt$InteractiveOperationScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState7;
                state = stateCollectAsState;
                interactiveOperationScreenKt$InteractiveOperationScreen$1$1RememberedValue = new InteractiveOperationScreenKt$InteractiveOperationScreen$1$1(bitmap, run, mutableState6, state, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(interactiveOperationScreenKt$InteractiveOperationScreen$1$1RememberedValue);
            } else {
                mutableState = mutableState7;
                state = stateCollectAsState;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(key5, intSizeM6464boximpl, boolValueOf, (Function2) interactiveOperationScreenKt$InteractiveOperationScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            int width = bitmap != null ? bitmap.getWidth() : 0;
            int height = bitmap != null ? bitmap.getHeight() : 0;
            Modifier.Companion companion = Modifier.INSTANCE;
            Object[] objArr = {run.getKey(), InteractiveOperationScreen$lambda$0(state), Boolean.valueOf(InteractiveOperationScreen$lambda$2(mutableState4)), Boolean.valueOf(InteractiveOperationScreen$lambda$11(mutableState)), IntSize.m6464boximpl(InteractiveOperationScreen$lambda$8(mutableState6)), Integer.valueOf(width), Integer.valueOf(height)};
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            MutableState mutableState8 = mutableState;
            State state2 = state;
            final boolean z4 = z3;
            boolean zChanged7 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changed(state2) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context3) | (i8 == 4 || ((i7 & 8) != 0 && composerStartRestartGroup.changedInstance(run)));
            InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1 interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState8;
                mutableState3 = mutableState4;
                context = context3;
                composer2 = composerStartRestartGroup;
                i3 = -1224400529;
                interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1RememberedValue = new InteractiveOperationScreenKt$InteractiveOperationScreen$touch$1$1(width, height, z4, mutableState3, mutableState2, state2, run, coroutineScope, context, null);
                composer2.updateRememberedValue(interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1RememberedValue);
            } else {
                mutableState2 = mutableState8;
                mutableState3 = mutableState4;
                composer2 = composerStartRestartGroup;
                context = context3;
                i3 = -1224400529;
            }
            composer2.endReplaceGroup();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput((Modifier) companion, objArr, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) interactiveOperationScreenKt$InteractiveOperationScreen$touch$1$1RememberedValue);
            boolean z5 = (InteractiveOperationScreen$lambda$2(mutableState3) || InteractiveOperationScreen$lambda$11(mutableState2) || (!z4 && bitmap == null) || InteractiveOperationScreen$lambda$0(state2) == ManualControl.State.Requesting || InteractiveOperationScreen$lambda$0(state2) == ManualControl.State.Closed) ? false : true;
            String strStringResource = StringResources_androidKt.stringResource(z4 ? R.string.screen_control_resume : R.string.screen_control_start, composer2, 0);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), "screen-control-toggle");
            composer2.startReplaceGroup(i3);
            final MutableState mutableState9 = mutableState3;
            Context context4 = context;
            boolean zChanged8 = composer2.changed(mutableState9) | composer2.changedInstance(coroutineScope) | composer2.changedInstance(context4) | composer2.changed(z4);
            if (i8 != 4) {
                if ((i7 & 8) != 0) {
                    composer3 = composer2;
                    if (composer3.changedInstance(run)) {
                    }
                    z2 = zChanged8 | z;
                    objRememberedValue = composer3.rememberedValue();
                    if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        composer4 = composer3;
                        i4 = 4;
                        context2 = context4;
                        Function0 function0 = new Function0() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$16$lambda$15(z4, run, coroutineScope, mutableState9, context2);
                            }
                        };
                        composer4.updateRememberedValue(function0);
                        objRememberedValue = function0;
                    } else {
                        composer4 = composer3;
                        context2 = context4;
                        i4 = 4;
                    }
                    composer4.endReplaceGroup();
                    Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierTestTag, z5, strStringResource, null, (Function0) objRememberedValue, 4, null);
                    i5 = WhenMappings.$EnumSwitchMapping$0[InteractiveOperationScreen$lambda$0(state2).ordinal()];
                    if (i5 == 1) {
                        i6 = R.string.screen_control_hint;
                    } else if (i5 == 2) {
                        i6 = R.string.screen_control_wait;
                    } else if (i5 == 3) {
                        i6 = R.string.screen_control_active;
                    } else {
                        if (i5 != i4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i6 = R.string.task_done;
                    }
                    String strStringResource2 = StringResources_androidKt.stringResource(i6, composer4, 0);
                    composer4.startReplaceGroup(994903206);
                    if (z4) {
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(264091264, true, new AnonymousClass3(mutableState9, coroutineScope, context2, run, width, height, mutableState5, mutableState2), composer4, 54);
                    } else {
                        composableLambdaRememberComposableLambda = null;
                    }
                    composer4.endReplaceGroup();
                    composer4.startReplaceGroup(5004770);
                    zChanged = composer4.changed(mutableState6);
                    objRememberedValue2 = composer4.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function2() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$18$lambda$17(mutableState6, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        };
                        composer4.updateRememberedValue(objRememberedValue2);
                    }
                    composer4.endReplaceGroup();
                    OperationScreenPaneKt.OperationScreenPane(bitmap, mode, onConversations, onClose, null, modifierPointerInput, composableLambdaRememberComposableLambda, modifierM271clickableXHw0xAI$default, strStringResource2, (Function2) objRememberedValue2, composer4, (i7 >> 3) & 8190, 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3 = composer2;
                }
                z = false;
                z2 = zChanged8 | z;
                objRememberedValue = composer3.rememberedValue();
                if (z2) {
                    composer4 = composer3;
                    i4 = 4;
                    context2 = context4;
                    Function0 function1 = new Function0() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$16$lambda$15(z4, run, coroutineScope, mutableState9, context2);
                        }
                    };
                    composer4.updateRememberedValue(function1);
                    objRememberedValue = function1;
                } else {
                    composer4 = composer3;
                    i4 = 4;
                    context2 = context4;
                    Function0 function2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$16$lambda$15(z4, run, coroutineScope, mutableState9, context2);
                        }
                    };
                    composer4.updateRememberedValue(function2);
                    objRememberedValue = function2;
                }
                composer4.endReplaceGroup();
                Modifier modifierM271clickableXHw0xAI$default2 = ClickableKt.m271clickableXHw0xAI$default(modifierTestTag, z5, strStringResource, null, (Function0) objRememberedValue, 4, null);
                i5 = WhenMappings.$EnumSwitchMapping$0[InteractiveOperationScreen$lambda$0(state2).ordinal()];
                if (i5 == 1) {
                    i6 = R.string.screen_control_hint;
                } else if (i5 == 2) {
                    i6 = R.string.screen_control_wait;
                } else if (i5 == 3) {
                    i6 = R.string.screen_control_active;
                } else {
                    if (i5 != i4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i6 = R.string.task_done;
                }
                String strStringResource3 = StringResources_androidKt.stringResource(i6, composer4, 0);
                composer4.startReplaceGroup(994903206);
                if (z4) {
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(264091264, true, new AnonymousClass3(mutableState9, coroutineScope, context2, run, width, height, mutableState5, mutableState2), composer4, 54);
                }
                composer4.endReplaceGroup();
                composer4.startReplaceGroup(5004770);
                zChanged = composer4.changed(mutableState6);
                objRememberedValue2 = composer4.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new Function2() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$18$lambda$17(mutableState6, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function2() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$18$lambda$17(mutableState6, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                }
                composer4.endReplaceGroup();
                OperationScreenPaneKt.OperationScreenPane(bitmap, mode, onConversations, onClose, null, modifierPointerInput, composableLambdaRememberComposableLambda, modifierM271clickableXHw0xAI$default2, strStringResource3, (Function2) objRememberedValue2, composer4, (i7 >> 3) & 8190, 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer3 = composer2;
            }
            z = true;
            z2 = zChanged8 | z;
            objRememberedValue = composer3.rememberedValue();
            if (z2) {
                composer4 = composer3;
                i4 = 4;
                context2 = context4;
                Function0 function3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$16$lambda$15(z4, run, coroutineScope, mutableState9, context2);
                    }
                };
                composer4.updateRememberedValue(function3);
                objRememberedValue = function3;
            } else {
                composer4 = composer3;
                i4 = 4;
                context2 = context4;
                Function0 function4 = new Function0() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$16$lambda$15(z4, run, coroutineScope, mutableState9, context2);
                    }
                };
                composer4.updateRememberedValue(function4);
                objRememberedValue = function4;
            }
            composer4.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default3 = ClickableKt.m271clickableXHw0xAI$default(modifierTestTag, z5, strStringResource, null, (Function0) objRememberedValue, 4, null);
            i5 = WhenMappings.$EnumSwitchMapping$0[InteractiveOperationScreen$lambda$0(state2).ordinal()];
            if (i5 == 1) {
                i6 = R.string.screen_control_hint;
            } else if (i5 == 2) {
                i6 = R.string.screen_control_wait;
            } else if (i5 == 3) {
                i6 = R.string.screen_control_active;
            } else {
                if (i5 != i4) {
                    throw new NoWhenBranchMatchedException();
                }
                i6 = R.string.task_done;
            }
            String strStringResource4 = StringResources_androidKt.stringResource(i6, composer4, 0);
            composer4.startReplaceGroup(994903206);
            if (z4) {
                composableLambdaRememberComposableLambda = null;
            } else {
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(264091264, true, new AnonymousClass3(mutableState9, coroutineScope, context2, run, width, height, mutableState5, mutableState2), composer4, 54);
            }
            composer4.endReplaceGroup();
            composer4.startReplaceGroup(5004770);
            zChanged = composer4.changed(mutableState6);
            objRememberedValue2 = composer4.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new Function2() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$18$lambda$17(mutableState6, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function2() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$18$lambda$17(mutableState6, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
            }
            composer4.endReplaceGroup();
            OperationScreenPaneKt.OperationScreenPane(bitmap, mode, onConversations, onClose, null, modifierPointerInput, composableLambdaRememberComposableLambda, modifierM271clickableXHw0xAI$default3, strStringResource4, (Function2) objRememberedValue2, composer4, (i7 >> 3) & 8190, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$19(run, bitmap, mode, onConversations, onClose, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InteractiveOperationScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InteractiveOperationScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InteractiveOperationScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long InteractiveOperationScreen$lambda$8(MutableState<IntSize> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    private static final void InteractiveOperationScreen$lambda$9(MutableState<IntSize> mutableState, long j) {
        mutableState.setValue(IntSize.m6464boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InteractiveOperationScreen$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InteractiveOperationScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InteractiveOperationScreen$perform(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, Context context, Function1<? super Continuation<? super Boolean>, ? extends Object> function1) {
        if (InteractiveOperationScreen$lambda$2(mutableState)) {
            return;
        }
        InteractiveOperationScreen$lambda$3(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InteractiveOperationScreenKt$InteractiveOperationScreen$perform$1(function1, context, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InteractiveOperationScreen$lambda$16$lambda$15(boolean z, ScreenControl screenControl, CoroutineScope coroutineScope, MutableState mutableState, Context context) {
        InteractiveOperationScreen$perform(coroutineScope, mutableState, context, new InteractiveOperationScreenKt$InteractiveOperationScreen$2$1$1(z, screenControl, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.InteractiveOperationScreenKt$InteractiveOperationScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: InteractiveOperationScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $h;
        final /* synthetic */ MutableState<Boolean> $resizing$delegate;
        final /* synthetic */ ScreenControl $run;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<String> $text$delegate;
        final /* synthetic */ int $w;

        AnonymousClass3(MutableState<Boolean> mutableState, CoroutineScope coroutineScope, Context context, ScreenControl screenControl, int i, int i2, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
            this.$busy$delegate = mutableState;
            this.$scope = coroutineScope;
            this.$context = context;
            this.$run = screenControl;
            this.$w = i;
            this.$h = i2;
            this.$text$delegate = mutableState2;
            this.$resizing$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$1$lambda$0(ScreenControl screenControl, int i, int i2, CoroutineScope coroutineScope, MutableState mutableState, Context context) {
            InteractiveOperationScreenKt.InteractiveOperationScreen$perform(coroutineScope, mutableState, context, new InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$1$1$1(screenControl, i, i2, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$6(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState mutableState, ScreenControl screenControl, int i, int i2, CoroutineScope coroutineScope, MutableState mutableState2, Context context) {
            InteractiveOperationScreenKt.InteractiveOperationScreen$perform(coroutineScope, mutableState2, context, new InteractiveOperationScreenKt$InteractiveOperationScreen$3$1$3$1$1(screenControl, i, i2, InteractiveOperationScreenKt.InteractiveOperationScreen$lambda$5(mutableState), mutableState, null));
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v22 ??, still in use, count: 1, list:
              (r1v22 ?? I:java.lang.Object) from 0x0283: INVOKE (r33v0 ?? I:androidx.compose.runtime.Composer A[IMMUTABLE_TYPE, METHOD_ARGUMENT]), (r1v22 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:185)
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
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v22 ??, still in use, count: 1, list:
              (r1v22 ?? I:java.lang.Object) from 0x0283: INVOKE (r33v0 ?? I:androidx.compose.runtime.Composer A[IMMUTABLE_TYPE, METHOD_ARGUMENT]), (r1v22 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:185)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r33v0 ??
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
    public static final Unit InteractiveOperationScreen$lambda$18$lambda$17(MutableState mutableState, int i, int i2) {
        InteractiveOperationScreen$lambda$9(mutableState, IntSizeKt.IntSize(i, i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ManualControl.State InteractiveOperationScreen$lambda$0(State<? extends ManualControl.State> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InteractiveOperationScreen$lambda$6(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
