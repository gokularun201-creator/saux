package com.wangzan101.mika.core.action;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Approval.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/action/ApprovalSettings;", "", "autonomous", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ApprovalSettings {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    boolean autonomous();

    /* JADX INFO: compiled from: Approval.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/action/ApprovalSettings$Companion;", "", "<init>", "()V", "ASK", "Lcom/wangzan101/mika/core/action/ApprovalSettings;", "getASK", "()Lcom/wangzan101/mika/core/action/ApprovalSettings;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final ApprovalSettings ASK = new ApprovalSettings() { // from class: com.wangzan101.mika.core.action.ApprovalSettings$Companion$$ExternalSyntheticLambda0
            @Override // com.wangzan101.mika.core.action.ApprovalSettings
            public final boolean autonomous() {
                return ApprovalSettings.Companion.ASK$lambda$0();
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean ASK$lambda$0() {
            return false;
        }

        private Companion() {
        }

        public final ApprovalSettings getASK() {
            return ASK;
        }
    }
}
