package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.voice.VoicePlayer;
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
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "bytes", "", "mime", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1", f = "VoiceSetup.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
final class VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1 extends SuspendLambda implements Function3<byte[], String, Continuation<? super Unit>, Object> {
    final /* synthetic */ VoicePlayer $player;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1(VoicePlayer voicePlayer, Continuation<? super VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1> continuation) {
        super(3, continuation);
        this.$player = voicePlayer;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(byte[] bArr, String str, Continuation<? super Unit> continuation) {
        VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1 voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1 = new VoiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1(this.$player, continuation);
        voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1.L$0 = bArr;
        voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1.L$1 = str;
        return voiceSetupKt$rememberVoiceCatalogViewModel$viewModel$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) this.L$0;
            String str = (String) this.L$1;
            this.L$0 = null;
            this.label = 1;
            if (this.$player.play(bArr, str, this) == coroutine_suspended) {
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
}
