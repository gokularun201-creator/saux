package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$1$1", f = "CallSettingsScreen.kt", i = {}, l = {281, 285}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $handledLiveNavigation$delegate;
    final /* synthetic */ MutableIntState $handledTaskNavigation$delegate;
    final /* synthetic */ MutableIntState $liveNavigation$delegate;
    final /* synthetic */ ScrollState $scroll;
    final /* synthetic */ MutableState<CallWorkspaceTab> $tab$delegate;
    final /* synthetic */ MutableIntState $taskNavigation$delegate;
    int label;

    /* JADX INFO: compiled from: CallSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CallWorkspaceTab.values().length];
            try {
                iArr[CallWorkspaceTab.Receive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallWorkspaceTab.Task.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallWorkspaceTab.History.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$1$1(ScrollState scrollState, MutableState<CallWorkspaceTab> mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableIntState mutableIntState3, MutableIntState mutableIntState4, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$1$1> continuation) {
        super(2, continuation);
        this.$scroll = scrollState;
        this.$tab$delegate = mutableState;
        this.$liveNavigation$delegate = mutableIntState;
        this.$handledLiveNavigation$delegate = mutableIntState2;
        this.$taskNavigation$delegate = mutableIntState3;
        this.$handledTaskNavigation$delegate = mutableIntState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$1$1(this.$scroll, this.$tab$delegate, this.$liveNavigation$delegate, this.$handledLiveNavigation$delegate, this.$taskNavigation$delegate, this.$handledTaskNavigation$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = WhenMappings.$EnumSwitchMapping$0[CallSettingsScreenKt.CallSettingsWorkspace$lambda$47(this.$tab$delegate).ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (CallSettingsScreenKt.CallSettingsWorkspace$lambda$62(this.$taskNavigation$delegate) != CallSettingsScreenKt.CallSettingsWorkspace$lambda$66(this.$handledTaskNavigation$delegate)) {
                    this.label = 2;
                    if (this.$scroll.scrollTo(0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.$handledTaskNavigation$delegate.setIntValue(CallSettingsScreenKt.CallSettingsWorkspace$lambda$62(this.$taskNavigation$delegate));
                }
            } else if (CallSettingsScreenKt.CallSettingsWorkspace$lambda$51(this.$liveNavigation$delegate) != CallSettingsScreenKt.CallSettingsWorkspace$lambda$54(this.$handledLiveNavigation$delegate)) {
                this.label = 1;
                if (this.$scroll.scrollTo(0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$handledLiveNavigation$delegate.setIntValue(CallSettingsScreenKt.CallSettingsWorkspace$lambda$51(this.$liveNavigation$delegate));
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
            this.$handledLiveNavigation$delegate.setIntValue(CallSettingsScreenKt.CallSettingsWorkspace$lambda$51(this.$liveNavigation$delegate));
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$handledTaskNavigation$delegate.setIntValue(CallSettingsScreenKt.CallSettingsWorkspace$lambda$62(this.$taskNavigation$delegate));
        }
        return Unit.INSTANCE;
    }
}
