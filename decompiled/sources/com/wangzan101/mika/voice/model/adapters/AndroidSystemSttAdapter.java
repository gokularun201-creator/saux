package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.FailedSession;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechFailure;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.SystemCapability;
import com.wangzan101.mika.voice.SystemSpeech;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.SttProtocol;
import com.wangzan101.mika.voice.model.VoiceModelError;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B3\u0012*\b\u0002\u0010\u0002\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0016J*\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u0007H\u0016R0\u0010\u0002\u001a$\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/AndroidSystemSttAdapter;", "Lcom/wangzan101/mika/voice/model/adapters/SttAdapter;", "sessionFactory", "Lkotlin/Function4;", "Landroid/content/Context;", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "", "Lcom/wangzan101/mika/voice/model/adapters/SttHooks;", "Lcom/wangzan101/mika/voice/SpeechSession;", "Lcom/wangzan101/mika/voice/model/adapters/SttSessionFactory;", "<init>", "(Lkotlin/jvm/functions/Function4;)V", "protocol", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "getProtocol", "()Lcom/wangzan101/mika/voice/model/SttProtocol;", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ProviderStore.USE_MODEL, RootControl.KEY_START, "context", "language", "hooks", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSystemSttAdapter implements SttAdapter {
    public static final int $stable = 0;
    private final SttProtocol protocol;
    private final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> sessionFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSystemSttAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSystemSttAdapter(Function4<? super Context, ? super ResolvedVoiceModel, ? super String, ? super SttHooks, ? extends SpeechSession> sessionFactory) {
        Intrinsics.checkNotNullParameter(sessionFactory, "sessionFactory");
        this.sessionFactory = sessionFactory;
        this.protocol = SttProtocol.AndroidSystem;
    }

    public /* synthetic */ AndroidSystemSttAdapter(Function4 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SttAdaptersKt.defaultSystemSession : function4);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SttProtocol getProtocol() {
        return this.protocol;
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SpeechEngineSpec spec(ResolvedVoiceModel model) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(model, "model");
        SttAdaptersKt.sttBinding(model, getProtocol());
        return new SpeechEngineSpec.System(false);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SpeechSession start(final Context context, final ResolvedVoiceModel model, final String language, final SttHooks hooks) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        spec(model);
        if (hooks.getRecorder() != null) {
            return new FailedSession(new SpeechFailure.Unavailable(SpeechEngineSpec.Why.SystemGone));
        }
        SystemCapability systemCapability = hooks.getSystemCapability();
        if (systemCapability == null) {
            systemCapability = SystemSpeech.capability$default(SystemSpeech.INSTANCE, context, false, 2, null);
        }
        if (!systemCapability.getUsable()) {
            return new FailedSession(new SpeechFailure.Unavailable(systemCapability.getAvailable() ? SpeechEngineSpec.Why.SystemNoResponse : SpeechEngineSpec.Why.SystemGone));
        }
        return SttAdaptersKt.categorizedSession(new Function0() { // from class: com.wangzan101.mika.voice.model.adapters.AndroidSystemSttAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSystemSttAdapter.start$lambda$0(this.f$0, context, model, language, hooks);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechSession start$lambda$0(AndroidSystemSttAdapter androidSystemSttAdapter, Context context, ResolvedVoiceModel resolvedVoiceModel, String str, SttHooks sttHooks) {
        return androidSystemSttAdapter.sessionFactory.invoke(context, resolvedVoiceModel, SttAdaptersKt.languageTag(context, str), sttHooks);
    }
}
