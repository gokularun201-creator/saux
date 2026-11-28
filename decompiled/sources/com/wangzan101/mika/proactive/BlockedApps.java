package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.NoticeDecision;
import com.wangzan101.mika.core.proactive.NoticeFilter;
import com.wangzan101.mika.core.proactive.NoticeInbox;
import com.wangzan101.mika.core.proactive.NoticeRecord;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockedApps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000bJ$\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000bJ8\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\tJ,\u0010\u0012\u001a\u00020\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J&\u0010\u001a\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/proactive/BlockedApps;", "", "<init>", "()V", "readable", "", "pkg", "", "allowed", "", "gate", "Lcom/wangzan101/mika/proactive/AppGate;", "admits", "r", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "learnEligible", "optOut", "blocked", "purge", "", "inbox", "Lcom/wangzan101/mika/core/proactive/NoticeInbox;", "triage", "Lcom/wangzan101/mika/proactive/TriageRunner;", "learn", "Lcom/wangzan101/mika/proactive/LearnRunner;", "accessChanged", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlockedApps {
    public static final int $stable = 0;
    public static final BlockedApps INSTANCE = new BlockedApps();

    private BlockedApps() {
    }

    public final boolean readable(String pkg, Set<String> allowed, AppGate gate) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        Intrinsics.checkNotNullParameter(gate, "gate");
        return gate.getKnown() && NoticeFilter.INSTANCE.decidePackage(pkg, allowed, gate.getBlocked()) == NoticeDecision.Keep;
    }

    public final boolean admits(NoticeRecord r, Set<String> allowed, AppGate gate) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        Intrinsics.checkNotNullParameter(gate, "gate");
        return gate.getKnown() && NoticeFilter.INSTANCE.decide(r, allowed, gate.getBlocked()) == NoticeDecision.Keep;
    }

    public final boolean learnEligible(String pkg, Set<String> allowed, Set<String> optOut, Set<String> blocked) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        Intrinsics.checkNotNullParameter(optOut, "optOut");
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        return (!allowed.contains(pkg) || optOut.contains(pkg) || blocked.contains(pkg) || NoticeFilter.INSTANCE.isSelf(pkg)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean purge$lambda$0(Set set, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(it);
    }

    public final void purge(final Set<String> blocked, NoticeInbox inbox, TriageRunner triage, LearnRunner learn) {
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        Intrinsics.checkNotNullParameter(inbox, "inbox");
        Intrinsics.checkNotNullParameter(triage, "triage");
        Intrinsics.checkNotNullParameter(learn, "learn");
        inbox.removePackages(new Function1() { // from class: com.wangzan101.mika.proactive.BlockedApps$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BlockedApps.purge$lambda$0(blocked, (String) obj));
            }
        });
        triage.dropApps(new Function1() { // from class: com.wangzan101.mika.proactive.BlockedApps$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BlockedApps.purge$lambda$1(blocked, (String) obj));
            }
        });
        learn.forgetApps(blocked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean purge$lambda$1(Set set, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(it);
    }

    public final void accessChanged(AppGate gate, NoticeInbox inbox, TriageRunner triage, LearnRunner learn) {
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(inbox, "inbox");
        Intrinsics.checkNotNullParameter(triage, "triage");
        Intrinsics.checkNotNullParameter(learn, "learn");
        if (gate.getKnown()) {
            purge(gate.getBlocked(), inbox, triage, learn);
        } else {
            learn.poke();
        }
        triage.poke();
    }
}
