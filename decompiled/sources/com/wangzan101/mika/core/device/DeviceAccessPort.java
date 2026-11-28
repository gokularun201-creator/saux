package com.wangzan101.mika.core.device;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010\u0004J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0096@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/device/DeviceAccessPort;", "", "state", "Lcom/wangzan101/mika/core/device/DeviceState;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wake", "", "dismiss", "revealCredential", "revealCredentialFallback", "credentialReady", "kind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "(Lcom/wangzan101/mika/core/device/CredentialKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectedCredentialKind", "credentialDiagnostics", "", "", "enter", "credential", "Lcom/wangzan101/mika/core/device/DeviceCredential;", "(Lcom/wangzan101/mika/core/device/DeviceCredential;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceAccessPort {
    Object credentialDiagnostics(Continuation<? super List<String>> continuation);

    Object credentialReady(CredentialKind credentialKind, Continuation<? super Boolean> continuation);

    Object detectedCredentialKind(Continuation<? super CredentialKind> continuation);

    Object dismiss(Continuation<? super Boolean> continuation);

    Object enter(DeviceCredential deviceCredential, Continuation<? super Boolean> continuation);

    Object revealCredential(Continuation<? super Boolean> continuation);

    Object revealCredentialFallback(Continuation<? super Boolean> continuation);

    Object state(Continuation<? super DeviceState> continuation);

    Object wake(Continuation<? super Boolean> continuation);

    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object detectedCredentialKind(DeviceAccessPort deviceAccessPort, Continuation<? super CredentialKind> continuation) {
            return null;
        }

        public static Object revealCredential(DeviceAccessPort deviceAccessPort, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        public static Object revealCredentialFallback(DeviceAccessPort deviceAccessPort, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        public static Object credentialDiagnostics(DeviceAccessPort deviceAccessPort, Continuation<? super List<String>> continuation) {
            return CollectionsKt.emptyList();
        }
    }
}
