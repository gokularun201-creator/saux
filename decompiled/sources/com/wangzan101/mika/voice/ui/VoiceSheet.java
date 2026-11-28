package com.wangzan101.mika.voice.ui;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechServiceTarget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceSheet;", "", "Permission", "MicBlocked", "Unavailable", "ServicePermission", "Lcom/wangzan101/mika/voice/ui/VoiceSheet$MicBlocked;", "Lcom/wangzan101/mika/voice/ui/VoiceSheet$Permission;", "Lcom/wangzan101/mika/voice/ui/VoiceSheet$ServicePermission;", "Lcom/wangzan101/mika/voice/ui/VoiceSheet$Unavailable;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceSheet {

    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceSheet$Permission;", "Lcom/wangzan101/mika/voice/ui/VoiceSheet;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Permission implements VoiceSheet {
        public static final int $stable = 0;
        public static final Permission INSTANCE = new Permission();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Permission)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -347150789;
        }

        public String toString() {
            return "Permission";
        }

        private Permission() {
        }
    }

    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceSheet$MicBlocked;", "Lcom/wangzan101/mika/voice/ui/VoiceSheet;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MicBlocked implements VoiceSheet {
        public static final int $stable = 0;
        public static final MicBlocked INSTANCE = new MicBlocked();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MicBlocked)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1803920913;
        }

        public String toString() {
            return "MicBlocked";
        }

        private MicBlocked() {
        }
    }

    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceSheet$Unavailable;", "Lcom/wangzan101/mika/voice/ui/VoiceSheet;", "why", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;)V", "getWhy", "()Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unavailable implements VoiceSheet {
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

    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceSheet$ServicePermission;", "Lcom/wangzan101/mika/voice/ui/VoiceSheet;", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/SpeechServiceTarget;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechServiceTarget;)V", "getService", "()Lcom/wangzan101/mika/voice/SpeechServiceTarget;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ServicePermission implements VoiceSheet {
        public static final int $stable = 0;
        private final SpeechServiceTarget service;

        public static /* synthetic */ ServicePermission copy$default(ServicePermission servicePermission, SpeechServiceTarget speechServiceTarget, int i, Object obj) {
            if ((i & 1) != 0) {
                speechServiceTarget = servicePermission.service;
            }
            return servicePermission.copy(speechServiceTarget);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpeechServiceTarget getService() {
            return this.service;
        }

        public final ServicePermission copy(SpeechServiceTarget service) {
            Intrinsics.checkNotNullParameter(service, "service");
            return new ServicePermission(service);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServicePermission) && Intrinsics.areEqual(this.service, ((ServicePermission) other).service);
        }

        public int hashCode() {
            return this.service.hashCode();
        }

        public String toString() {
            return "ServicePermission(service=" + this.service + ")";
        }

        public ServicePermission(SpeechServiceTarget service) {
            Intrinsics.checkNotNullParameter(service, "service");
            this.service = service;
        }

        public final SpeechServiceTarget getService() {
            return this.service;
        }
    }
}
