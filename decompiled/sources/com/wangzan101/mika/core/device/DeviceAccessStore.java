package com.wangzan101.mika.core.device;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/device/DeviceAccessStore;", "", PocketGuardManager.ENABLED, "", "getEnabled", "()Z", "localEnabled", "getLocalEnabled", "credentialConfigured", "getCredentialConfigured", "attemptBlocked", "getAttemptBlocked", "credential", "Lcom/wangzan101/mika/core/device/DeviceCredential;", "beginAttempt", "beginLocalAttempt", "completeAttempt", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceAccessStore {

    /* JADX INFO: compiled from: DeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean beginLocalAttempt(DeviceAccessStore deviceAccessStore) {
            return false;
        }

        public static boolean getLocalEnabled(DeviceAccessStore deviceAccessStore) {
            return false;
        }
    }

    boolean beginAttempt(DeviceCredential credential);

    boolean beginLocalAttempt();

    void completeAttempt(DeviceCredential credential);

    DeviceCredential credential();

    boolean getAttemptBlocked();

    boolean getCredentialConfigured();

    boolean getEnabled();

    boolean getLocalEnabled();
}
