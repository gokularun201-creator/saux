package com.wangzan101.mika.core.device;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003Jo\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001J\u0013\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/device/DeviceAccessResult;", "", NotificationCompat.CATEGORY_STATUS, "", "state", "Lcom/wangzan101/mika/core/device/DeviceState;", PocketGuardManager.ENABLED, "", "credentialConfigured", "attemptBlocked", "storedKind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "detectedKind", "keyguardDiagnostics", "", "performedUnlock", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/device/DeviceState;ZZZLcom/wangzan101/mika/core/device/CredentialKind;Lcom/wangzan101/mika/core/device/CredentialKind;Ljava/util/List;Z)V", "getStatus", "()Ljava/lang/String;", "getState", "()Lcom/wangzan101/mika/core/device/DeviceState;", "getEnabled", "()Z", "getCredentialConfigured", "getAttemptBlocked", "getStoredKind", "()Lcom/wangzan101/mika/core/device/CredentialKind;", "getDetectedKind", "getKeyguardDiagnostics", "()Ljava/util/List;", "getPerformedUnlock", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceAccessResult {
    private final boolean attemptBlocked;
    private final boolean credentialConfigured;
    private final CredentialKind detectedKind;
    private final boolean enabled;
    private final List<String> keyguardDiagnostics;
    private final boolean performedUnlock;
    private final DeviceState state;
    private final String status;
    private final CredentialKind storedKind;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCredentialConfigured() {
        return this.credentialConfigured;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAttemptBlocked() {
        return this.attemptBlocked;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CredentialKind getStoredKind() {
        return this.storedKind;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CredentialKind getDetectedKind() {
        return this.detectedKind;
    }

    public final List<String> component8() {
        return this.keyguardDiagnostics;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPerformedUnlock() {
        return this.performedUnlock;
    }

    public final DeviceAccessResult copy(String status, DeviceState state, boolean enabled, boolean credentialConfigured, boolean attemptBlocked, CredentialKind storedKind, CredentialKind detectedKind, List<String> keyguardDiagnostics, boolean performedUnlock) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(keyguardDiagnostics, "keyguardDiagnostics");
        return new DeviceAccessResult(status, state, enabled, credentialConfigured, attemptBlocked, storedKind, detectedKind, keyguardDiagnostics, performedUnlock);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceAccessResult)) {
            return false;
        }
        DeviceAccessResult deviceAccessResult = (DeviceAccessResult) other;
        return Intrinsics.areEqual(this.status, deviceAccessResult.status) && Intrinsics.areEqual(this.state, deviceAccessResult.state) && this.enabled == deviceAccessResult.enabled && this.credentialConfigured == deviceAccessResult.credentialConfigured && this.attemptBlocked == deviceAccessResult.attemptBlocked && this.storedKind == deviceAccessResult.storedKind && this.detectedKind == deviceAccessResult.detectedKind && Intrinsics.areEqual(this.keyguardDiagnostics, deviceAccessResult.keyguardDiagnostics) && this.performedUnlock == deviceAccessResult.performedUnlock;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        DeviceState deviceState = this.state;
        int iHashCode2 = (((((((iHashCode + (deviceState == null ? 0 : deviceState.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.credentialConfigured)) * 31) + Boolean.hashCode(this.attemptBlocked)) * 31;
        CredentialKind credentialKind = this.storedKind;
        int iHashCode3 = (iHashCode2 + (credentialKind == null ? 0 : credentialKind.hashCode())) * 31;
        CredentialKind credentialKind2 = this.detectedKind;
        return ((((iHashCode3 + (credentialKind2 != null ? credentialKind2.hashCode() : 0)) * 31) + this.keyguardDiagnostics.hashCode()) * 31) + Boolean.hashCode(this.performedUnlock);
    }

    public String toString() {
        return "DeviceAccessResult(status=" + this.status + ", state=" + this.state + ", enabled=" + this.enabled + ", credentialConfigured=" + this.credentialConfigured + ", attemptBlocked=" + this.attemptBlocked + ", storedKind=" + this.storedKind + ", detectedKind=" + this.detectedKind + ", keyguardDiagnostics=" + this.keyguardDiagnostics + ", performedUnlock=" + this.performedUnlock + ")";
    }

    public DeviceAccessResult(String status, DeviceState deviceState, boolean z, boolean z2, boolean z3, CredentialKind credentialKind, CredentialKind credentialKind2, List<String> keyguardDiagnostics, boolean z4) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(keyguardDiagnostics, "keyguardDiagnostics");
        this.status = status;
        this.state = deviceState;
        this.enabled = z;
        this.credentialConfigured = z2;
        this.attemptBlocked = z3;
        this.storedKind = credentialKind;
        this.detectedKind = credentialKind2;
        this.keyguardDiagnostics = keyguardDiagnostics;
        this.performedUnlock = z4;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final DeviceState getState() {
        return this.state;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getAttemptBlocked() {
        return this.attemptBlocked;
    }

    public final boolean getCredentialConfigured() {
        return this.credentialConfigured;
    }

    public final CredentialKind getDetectedKind() {
        return this.detectedKind;
    }

    public final CredentialKind getStoredKind() {
        return this.storedKind;
    }

    public /* synthetic */ DeviceAccessResult(String str, DeviceState deviceState, boolean z, boolean z2, boolean z3, CredentialKind credentialKind, CredentialKind credentialKind2, List list, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, deviceState, z, z2, z3, (i & 32) != 0 ? null : credentialKind, (i & 64) != 0 ? null : credentialKind2, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? false : z4);
    }

    public final List<String> getKeyguardDiagnostics() {
        return this.keyguardDiagnostics;
    }

    public final boolean getPerformedUnlock() {
        return this.performedUnlock;
    }
}
