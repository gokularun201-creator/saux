package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.voice.model.RealtimeSelectionController;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VoiceSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3", f = "VoiceSetup.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
final class VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3 extends SuspendLambda implements Function2<VoiceModelRef, Continuation<? super Unit>, Object> {
    final /* synthetic */ VoiceModelEnvironment $voiceModels;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3(VoiceModelEnvironment voiceModelEnvironment, Continuation<? super VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3> continuation) {
        super(2, continuation);
        this.$voiceModels = voiceModelEnvironment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3 voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3 = new VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3(this.$voiceModels, continuation);
        voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3.L$0 = obj;
        return voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(VoiceModelRef voiceModelRef, Continuation<? super Unit> continuation) {
        return ((VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$3) create(voiceModelRef, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VoiceModelRef voiceModelRef = (VoiceModelRef) this.L$0;
            RealtimeSelectionController realtime = this.$voiceModels.getRealtime();
            this.label = 1;
            obj = realtime.provider(voiceModelRef).connect(realtime.profile(voiceModelRef), realtime.credentials(voiceModelRef), "", false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((CallRealtimeSession) obj).close();
        return Unit.INSTANCE;
    }
}
