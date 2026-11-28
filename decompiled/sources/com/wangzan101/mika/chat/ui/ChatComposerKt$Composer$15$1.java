package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.unit.Density;
import com.wangzan101.mika.voice.ui.VoiceHold;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ChatComposer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$15$1", f = "ChatComposer.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
final class ChatComposerKt$Composer$15$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Density $density;
    final /* synthetic */ MutableState<Boolean> $fieldFocused$delegate;
    final /* synthetic */ FocusManager $focus;
    final /* synthetic */ WindowInsets $ime;
    final /* synthetic */ VoiceHold $vh;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatComposerKt$Composer$15$1(VoiceHold voiceHold, WindowInsets windowInsets, Density density, FocusManager focusManager, MutableState<Boolean> mutableState, Continuation<? super ChatComposerKt$Composer$15$1> continuation) {
        super(2, continuation);
        this.$vh = voiceHold;
        this.$ime = windowInsets;
        this.$density = density;
        this.$focus = focusManager;
        this.$fieldFocused$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatComposerKt$Composer$15$1(this.$vh, this.$ime, this.$density, this.$focus, this.$fieldFocused$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatComposerKt$Composer$15$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$vh == null) {
                return Unit.INSTANCE;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final WindowInsets windowInsets = this.$ime;
            final Density density = this.$density;
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$15$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ChatComposerKt$Composer$15$1.invokeSuspend$lambda$0(windowInsets, density));
                }
            });
            final FocusManager focusManager = this.$focus;
            final MutableState<Boolean> mutableState = this.$fieldFocused$delegate;
            this.label = 1;
            if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatComposerKt$Composer$15$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                    if (booleanRef.element && !z && ChatComposerKt.Composer$lambda$25(mutableState)) {
                        FocusManager.clearFocus$default(focusManager, false, 1, null);
                    }
                    booleanRef.element = z;
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(WindowInsets windowInsets, Density density) {
        return windowInsets.getBottom(density) > 0;
    }
}
