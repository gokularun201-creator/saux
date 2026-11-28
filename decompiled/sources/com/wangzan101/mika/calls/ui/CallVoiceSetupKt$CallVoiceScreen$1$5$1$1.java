package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallVoiceOpsKt;
import com.wangzan101.mika.voice.model.CallEngine;
import com.wangzan101.mika.voice.model.VoiceSelections;
import com.wangzan101.mika.voice.ui.VoiceCatalogViewModel;
import com.wangzan101.mika.voice.ui.VoiceOption;
import com.wangzan101.mika.voice.ui.VoiceSetupKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CallVoiceSetup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallVoiceSetupKt$CallVoiceScreen$1$5$1$1", f = "CallVoiceSetup.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
final class CallVoiceSetupKt$CallVoiceScreen$1$5$1$1 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
    final /* synthetic */ VoiceOption $option;
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ VoiceSelections $s;
    final /* synthetic */ VoiceCatalogViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallVoiceSetupKt$CallVoiceScreen$1$5$1$1(CallRuntime callRuntime, VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption voiceOption, VoiceSelections voiceSelections, Continuation<? super CallVoiceSetupKt$CallVoiceScreen$1$5$1$1> continuation) {
        super(1, continuation);
        this.$runtime = callRuntime;
        this.$viewModel = voiceCatalogViewModel;
        this.$option = voiceOption;
        this.$s = voiceSelections;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CallVoiceSetupKt$CallVoiceScreen$1$5$1$1(this.$runtime, this.$viewModel, this.$option, this.$s, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallActionResult> continuation) {
        return ((CallVoiceSetupKt$CallVoiceScreen$1$5$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CallVoiceOpsKt.selectPhoneVoice(this.$runtime, CallEngine.Standard, VoiceSetupKt.ensureInCatalog(this.$viewModel, this.$option), this.$s.getCallTts(), this.$s.getCallTtsVoice(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
