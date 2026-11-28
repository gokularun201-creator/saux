package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TriageConsent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageGate;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "NoModel", "NeedsConsent", "Ready", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TriageGate {
    Off,
    NoModel,
    NeedsConsent,
    Ready;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<TriageGate> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: TriageConsent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageGate$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/proactive/TriageGate;", "on", "", "consent", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "target", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TriageGate of(boolean on, TriageConsent consent, TriageTarget target) {
            if (!on) {
                return TriageGate.Off;
            }
            if (target == null) {
                return TriageGate.NoModel;
            }
            if (consent == null || !consent.covers(target)) {
                return TriageGate.NeedsConsent;
            }
            return TriageGate.Ready;
        }
    }
}
