package com.wangzan101.mika.voice.ui;

import android.content.Context;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: VoiceSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/TtsResponse;", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2", f = "VoiceSetup.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
final class VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2 extends SuspendLambda implements Function3<VoiceModelRef, TtsRequest, Continuation<? super TtsResponse>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ VoiceModelEnvironment $voiceModels;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2(VoiceModelEnvironment voiceModelEnvironment, Context context, Continuation<? super VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2> continuation) {
        super(3, continuation);
        this.$voiceModels = voiceModelEnvironment;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(VoiceModelRef voiceModelRef, TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation) {
        VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2 voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2 = new VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2(this.$voiceModels, this.$context, continuation);
        voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2.L$0 = voiceModelRef;
        voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2.L$1 = ttsRequest;
        return voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$probe$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VoiceModelRef voiceModelRef = (VoiceModelRef) this.L$0;
            TtsRequest ttsRequest = (TtsRequest) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = this.$voiceModels.getTts().createTts(this.$context, voiceModelRef, new TtsCapabilities(null, 0, null, 7, null)).synthesize(ttsRequest, this);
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
