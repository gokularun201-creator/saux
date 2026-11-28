package com.wangzan101.mika.voice.model.adapters;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.calls.CallRealtimeProvider;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.OpenAiCallProtocol;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.RealtimeProtocol;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RealtimeAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/ConfiguredRealtimeProvider;", "Lcom/wangzan101/mika/calls/CallRealtimeProvider;", "resolved", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "binding", "Lcom/wangzan101/mika/voice/model/RealtimeBinding;", "delegate", "<init>", "(Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;Lcom/wangzan101/mika/voice/model/RealtimeBinding;Lcom/wangzan101/mika/calls/CallRealtimeProvider;)V", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "validate", "", "systemPrompt", "", "enablePhoneDtmf", "", "connect", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "(Lcom/wangzan101/mika/calls/CallVoiceProfile;Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ConfiguredRealtimeProvider implements CallRealtimeProvider {
    private final RealtimeBinding binding;
    private final VolcRealtimeCredentials credentials;
    private final CallRealtimeProvider delegate;
    private final CallVoiceProfile profile;
    private final ResolvedVoiceModel resolved;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.ConfiguredRealtimeProvider$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: RealtimeAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.ConfiguredRealtimeProvider", f = "RealtimeAdapters.kt", i = {}, l = {125}, m = "connect", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfiguredRealtimeProvider.this.connect(null, null, null, false, this);
        }
    }

    public ConfiguredRealtimeProvider(ResolvedVoiceModel resolved, RealtimeBinding binding, CallRealtimeProvider delegate) throws VoiceModelError.MissingCredentials, VoiceModelError.IncompleteConfig {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.resolved = resolved;
        this.binding = binding;
        this.delegate = delegate;
        CallVoiceProfile callVoiceProfileRealtimeProfile$default = RealtimeAdaptersKt.realtimeProfile$default(resolved.getModel(), true, false, 2, null);
        this.profile = callVoiceProfileRealtimeProfile$default;
        VoiceCredentials credentials = resolved.getAccount().getCredentials();
        VolcRealtimeCredentials volcRealtimeCredentials = new VolcRealtimeCredentials(credentials.getApiKey(), credentials.getAppId(), credentials.getAccessKey());
        this.credentials = volcRealtimeCredentials;
        if (binding.getProtocol() == RealtimeProtocol.OpenAiRealtime && !Intrinsics.areEqual(callVoiceProfileRealtimeProfile$default.getEndpoint(), OpenAiCallProtocol.ENDPOINT)) {
            throw new VoiceModelError.IncompleteConfig("OpenAI Realtime endpoint must be wss://api.openai.com/v1/realtime");
        }
        if (!volcRealtimeCredentials.getValid() || (binding.getProtocol() == RealtimeProtocol.OpenAiRealtime && StringsKt.isBlank(resolved.getAccount().getCredentials().getApiKey()))) {
            throw new VoiceModelError.MissingCredentials(null, 1, null);
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeProvider
    public void validate(CallVoiceProfile profile, String systemPrompt, boolean enablePhoneDtmf) throws VoiceModelError {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        try {
            this.delegate.validate(this.profile, systemPrompt, enablePhoneDtmf);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            throw VoiceModelError.INSTANCE.from(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.calls.CallRealtimeProvider
    public Object connect(CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, String str, boolean z, Continuation<? super CallRealtimeSession> continuation) throws VoiceModelError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objConnect = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objConnect);
                CallRealtimeProvider callRealtimeProvider = this.delegate;
                CallVoiceProfile callVoiceProfile2 = this.profile;
                VolcRealtimeCredentials volcRealtimeCredentials2 = this.credentials;
                anonymousClass2.label = 1;
                objConnect = callRealtimeProvider.connect(callVoiceProfile2, volcRealtimeCredentials2, str, z, anonymousClass2);
                if (objConnect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objConnect);
            }
            return new CategorizedRealtimeSession((CallRealtimeSession) objConnect);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            throw VoiceModelError.INSTANCE.from(th);
        }
    }
}
