package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SystemSpeech;
import com.wangzan101.mika.voice.Transcriber;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "wav", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$defaultProviderSession$1$1", f = "SttAdapters.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
final class SttAdaptersKt$defaultProviderSession$1$1 extends SuspendLambda implements Function2<byte[], Continuation<? super String>, Object> {
    final /* synthetic */ String $key;
    final /* synthetic */ ResolvedVoiceModel $model;
    final /* synthetic */ SpeechEngineSpec.Provider $spec;
    final /* synthetic */ String $tag;
    final /* synthetic */ Transcriber $transcriber;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SttAdaptersKt$defaultProviderSession$1$1(Transcriber transcriber, SpeechEngineSpec.Provider provider, String str, ResolvedVoiceModel resolvedVoiceModel, String str2, Continuation<? super SttAdaptersKt$defaultProviderSession$1$1> continuation) {
        super(2, continuation);
        this.$transcriber = transcriber;
        this.$spec = provider;
        this.$key = str;
        this.$model = resolvedVoiceModel;
        this.$tag = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SttAdaptersKt$defaultProviderSession$1$1 sttAdaptersKt$defaultProviderSession$1$1 = new SttAdaptersKt$defaultProviderSession$1$1(this.$transcriber, this.$spec, this.$key, this.$model, this.$tag, continuation);
        sttAdaptersKt$defaultProviderSession$1$1.L$0 = obj;
        return sttAdaptersKt$defaultProviderSession$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(byte[] bArr, Continuation<? super String> continuation) {
        return ((SttAdaptersKt$defaultProviderSession$1$1) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ModelError {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        byte[] bArr = (byte[]) this.L$0;
        this.label = 1;
        Object objTranscribe = this.$transcriber.transcribe(this.$spec.getProvider(), this.$key, this.$model.getModel().getId(), this.$spec.getMethod(), bArr, SystemSpeech.INSTANCE.isoCode(this.$tag), (192 & 64) != 0 ? "audio/wav" : null, (192 & 128) != 0 ? "audio.wav" : null, this);
        return objTranscribe == coroutine_suspended ? coroutine_suspended : objTranscribe;
    }
}
