package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelecomMuteLease.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003J\u001f\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/calls/TelecomMuteLease;", "", "originalMuted", "", "<init>", "(Z)V", "needsMuteRequest", "getNeedsMuteRequest", "()Z", "muteRequested", "telecomAcknowledged", "relinquished", "releasing", "markMuteRequested", "", "observeTelecomMute", "muted", "isConfirmed", "telecomMuted", "hardwareMuted", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z", "beginRelease", "Lcom/wangzan101/mika/calls/TelecomMuteLease$Release;", "sameCall", "Release", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TelecomMuteLease {
    private boolean muteRequested;
    private final boolean originalMuted;
    private boolean releasing;
    private boolean relinquished;
    private boolean telecomAcknowledged;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ TelecomMuteLease(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private TelecomMuteLease(boolean z) {
        this.originalMuted = z;
        this.telecomAcknowledged = z;
    }

    /* JADX INFO: compiled from: TelecomMuteLease.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\rj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/calls/TelecomMuteLease$Release;", "", "<init>", "(Ljava/lang/String;I)V", "PRESERVE", "VERIFY_OVERRIDE", "REQUEST_UNMUTE", "VERIFY_UNMUTED", "confirmed", "", "sameCall", "telecomMuted", "hardwareMuted", "(ZLjava/lang/Boolean;Ljava/lang/Boolean;)Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Release {
        PRESERVE,
        VERIFY_OVERRIDE,
        REQUEST_UNMUTE,
        VERIFY_UNMUTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: compiled from: TelecomMuteLease.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Release.values().length];
                try {
                    iArr[Release.PRESERVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Release.VERIFY_OVERRIDE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Release.REQUEST_UNMUTE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Release.VERIFY_UNMUTED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static EnumEntries<Release> getEntries() {
            return $ENTRIES;
        }

        public final boolean confirmed(boolean sameCall, Boolean telecomMuted, Boolean hardwareMuted) {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1 || i == 2) {
                if (!sameCall) {
                    return true;
                }
                if (telecomMuted != null && Intrinsics.areEqual(telecomMuted, hardwareMuted)) {
                    return true;
                }
            } else {
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (Intrinsics.areEqual((Object) hardwareMuted, (Object) false) && (!sameCall || Intrinsics.areEqual((Object) telecomMuted, (Object) false))) {
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean getNeedsMuteRequest() {
        return !this.originalMuted;
    }

    public final void markMuteRequested() {
        if (!getNeedsMuteRequest() || this.muteRequested || this.releasing) {
            throw new IllegalStateException("Check failed.");
        }
        this.muteRequested = true;
    }

    public final boolean observeTelecomMute(boolean muted) {
        if (!this.releasing && !this.relinquished) {
            if (muted) {
                this.telecomAcknowledged = true;
            } else if (this.telecomAcknowledged) {
                this.relinquished = true;
                return true;
            }
        }
        return false;
    }

    public final boolean isConfirmed(Boolean telecomMuted, Boolean hardwareMuted) {
        return !this.releasing && !this.relinquished && this.telecomAcknowledged && Intrinsics.areEqual((Object) telecomMuted, (Object) true) && Intrinsics.areEqual((Object) hardwareMuted, (Object) true);
    }

    public final Release beginRelease(boolean sameCall) {
        boolean z = this.releasing;
        this.releasing = true;
        if (this.relinquished) {
            return Release.VERIFY_OVERRIDE;
        }
        if (!this.muteRequested) {
            return Release.PRESERVE;
        }
        if (sameCall && !z) {
            return Release.REQUEST_UNMUTE;
        }
        return Release.VERIFY_UNMUTED;
    }

    /* JADX INFO: compiled from: TelecomMuteLease.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/calls/TelecomMuteLease$Companion;", "", "<init>", "()V", "fromBaseline", "Lcom/wangzan101/mika/calls/TelecomMuteLease;", "telecomMuted", "", "hardwareMuted", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/wangzan101/mika/calls/TelecomMuteLease;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TelecomMuteLease fromBaseline(Boolean telecomMuted, Boolean hardwareMuted) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (telecomMuted == null) {
                return null;
            }
            if (!Intrinsics.areEqual(Boolean.valueOf(telecomMuted.booleanValue()), hardwareMuted)) {
                telecomMuted = null;
            }
            if (telecomMuted != null) {
                return new TelecomMuteLease(telecomMuted.booleanValue(), defaultConstructorMarker);
            }
            return null;
        }
    }
}
