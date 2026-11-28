package com.wangzan101.mika.voice;

import com.wangzan101.mika.settings.Provider;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechResolver;", "", "<init>", "()V", "resolve", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "choice", "Lcom/wangzan101/mika/voice/SpeechChoice;", "system", "Lcom/wangzan101/mika/voice/SystemCapability;", "providers", "", "Lcom/wangzan101/mika/settings/Provider;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechResolver {
    public static final int $stable = 0;
    public static final SpeechResolver INSTANCE = new SpeechResolver();

    private SpeechResolver() {
    }

    public final SpeechEngineSpec resolve(SpeechChoice choice, SystemCapability system, List<Provider> providers) {
        Object next;
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(providers, "providers");
        if (Intrinsics.areEqual(choice, SpeechChoice.Off.INSTANCE)) {
            return new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.Off);
        }
        if (choice instanceof SpeechChoice.Doubao) {
            SpeechChoice.Doubao doubao = (SpeechChoice.Doubao) choice;
            return DoubaoProtocol.INSTANCE.getResources().contains(doubao.getResourceId()) ? new SpeechEngineSpec.Doubao(doubao.getResourceId()) : new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.DoubaoNotConfigured);
        }
        if (choice instanceof SpeechChoice.FunAsr) {
            SpeechChoice.FunAsr funAsr = (SpeechChoice.FunAsr) choice;
            return new SpeechEngineSpec.FunAsr(funAsr.getUrl(), funAsr.getLanguage());
        }
        if (choice instanceof SpeechChoice.Bailian) {
            SpeechChoice.Bailian bailian = (SpeechChoice.Bailian) choice;
            return new SpeechEngineSpec.Bailian(bailian.getModel(), bailian.getRegion(), bailian.getWorkspace(), bailian.getLanguage());
        }
        if (Intrinsics.areEqual(choice, SpeechChoice.Auto.INSTANCE)) {
            if (system.getUsable()) {
                return new SpeechEngineSpec.System(system.getOnDevice());
            }
            return system.getAvailable() ? new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.SystemNoResponse) : new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.NoSystemNoModel);
        }
        if (Intrinsics.areEqual(choice, SpeechChoice.System.INSTANCE)) {
            if (system.getUsable()) {
                return new SpeechEngineSpec.System(system.getOnDevice());
            }
            return system.getAvailable() ? new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.SystemNoResponse) : new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.SystemGone);
        }
        if (!(choice instanceof SpeechChoice.Provider)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterator<T> it = providers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Provider) next).getId(), ((SpeechChoice.Provider) choice).getProviderId()));
        Provider provider = (Provider) next;
        if (provider == null) {
            return new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.ProviderGone);
        }
        SpeechChoice.Provider provider2 = (SpeechChoice.Provider) choice;
        return new SpeechEngineSpec.Provider(provider, provider2.getModel(), provider2.getMethod());
    }
}
