package com.wangzan101.mika.voice;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure;", "", "NoPermission", "Busy", "Network", "MicUnavailable", "AudioError", "ServiceNoPermission", "Provider", "Unavailable", "Lcom/wangzan101/mika/voice/SpeechFailure$AudioError;", "Lcom/wangzan101/mika/voice/SpeechFailure$Busy;", "Lcom/wangzan101/mika/voice/SpeechFailure$MicUnavailable;", "Lcom/wangzan101/mika/voice/SpeechFailure$Network;", "Lcom/wangzan101/mika/voice/SpeechFailure$NoPermission;", "Lcom/wangzan101/mika/voice/SpeechFailure$Provider;", "Lcom/wangzan101/mika/voice/SpeechFailure$ServiceNoPermission;", "Lcom/wangzan101/mika/voice/SpeechFailure$Unavailable;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechFailure {

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$NoPermission;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoPermission implements SpeechFailure {
        public static final int $stable = 0;
        public static final NoPermission INSTANCE = new NoPermission();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoPermission)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -81560997;
        }

        public String toString() {
            return "NoPermission";
        }

        private NoPermission() {
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$Busy;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Busy implements SpeechFailure {
        public static final int $stable = 0;
        public static final Busy INSTANCE = new Busy();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Busy)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 629912804;
        }

        public String toString() {
            return "Busy";
        }

        private Busy() {
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$Network;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Network implements SpeechFailure {
        public static final int $stable = 0;
        public static final Network INSTANCE = new Network();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Network)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1671722141;
        }

        public String toString() {
            return "Network";
        }

        private Network() {
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$MicUnavailable;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MicUnavailable implements SpeechFailure {
        public static final int $stable = 0;
        public static final MicUnavailable INSTANCE = new MicUnavailable();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MicUnavailable)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1142550708;
        }

        public String toString() {
            return "MicUnavailable";
        }

        private MicUnavailable() {
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$AudioError;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AudioError implements SpeechFailure {
        public static final int $stable = 0;
        public static final AudioError INSTANCE = new AudioError();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioError)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -124878211;
        }

        public String toString() {
            return "AudioError";
        }

        private AudioError() {
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$ServiceNoPermission;", "Lcom/wangzan101/mika/voice/SpeechFailure;", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/SpeechServiceTarget;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechServiceTarget;)V", "getService", "()Lcom/wangzan101/mika/voice/SpeechServiceTarget;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ServiceNoPermission implements SpeechFailure {
        public static final int $stable = 0;
        private final SpeechServiceTarget service;

        public static /* synthetic */ ServiceNoPermission copy$default(ServiceNoPermission serviceNoPermission, SpeechServiceTarget speechServiceTarget, int i, Object obj) {
            if ((i & 1) != 0) {
                speechServiceTarget = serviceNoPermission.service;
            }
            return serviceNoPermission.copy(speechServiceTarget);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpeechServiceTarget getService() {
            return this.service;
        }

        public final ServiceNoPermission copy(SpeechServiceTarget service) {
            Intrinsics.checkNotNullParameter(service, "service");
            return new ServiceNoPermission(service);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServiceNoPermission) && Intrinsics.areEqual(this.service, ((ServiceNoPermission) other).service);
        }

        public int hashCode() {
            return this.service.hashCode();
        }

        public String toString() {
            return "ServiceNoPermission(service=" + this.service + ")";
        }

        public ServiceNoPermission(SpeechServiceTarget service) {
            Intrinsics.checkNotNullParameter(service, "service");
            this.service = service;
        }

        public final SpeechServiceTarget getService() {
            return this.service;
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$Provider;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getError", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Provider implements SpeechFailure {
        public static final int $stable = 8;
        private final Exception error;

        public static /* synthetic */ Provider copy$default(Provider provider, Exception exc, int i, Object obj) {
            if ((i & 1) != 0) {
                exc = provider.error;
            }
            return provider.copy(exc);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Exception getError() {
            return this.error;
        }

        public final Provider copy(Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Provider(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Provider) && Intrinsics.areEqual(this.error, ((Provider) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Provider(error=" + this.error + ")";
        }

        public Provider(Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final Exception getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechFailure$Unavailable;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "why", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;)V", "getWhy", "()Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unavailable implements SpeechFailure {
        public static final int $stable = 0;
        private final SpeechEngineSpec.Why why;

        public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, SpeechEngineSpec.Why why, int i, Object obj) {
            if ((i & 1) != 0) {
                why = unavailable.why;
            }
            return unavailable.copy(why);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpeechEngineSpec.Why getWhy() {
            return this.why;
        }

        public final Unavailable copy(SpeechEngineSpec.Why why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new Unavailable(why);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unavailable) && this.why == ((Unavailable) other).why;
        }

        public int hashCode() {
            return this.why.hashCode();
        }

        public String toString() {
            return "Unavailable(why=" + this.why + ")";
        }

        public Unavailable(SpeechEngineSpec.Why why) {
            Intrinsics.checkNotNullParameter(why, "why");
            this.why = why;
        }

        public final SpeechEngineSpec.Why getWhy() {
            return this.why;
        }
    }
}
