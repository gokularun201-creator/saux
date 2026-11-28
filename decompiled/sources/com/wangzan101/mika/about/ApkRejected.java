package com.wangzan101.mika.about;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApkIntegrity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/about/ApkRejected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/about/ApkRejected$Reason;", "<init>", "(Lcom/wangzan101/mika/about/ApkRejected$Reason;)V", "getReason", "()Lcom/wangzan101/mika/about/ApkRejected$Reason;", "Reason", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApkRejected extends Exception {
    public static final int $stable = 8;
    private final Reason reason;

    /* JADX INFO: compiled from: ApkIntegrity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/about/ApkRejected$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "Corrupt", "NotNewer", "Signer", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Reason {
        Corrupt,
        NotNewer,
        Signer;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApkRejected(Reason reason) {
        super(reason.name());
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public final Reason getReason() {
        return this.reason;
    }
}
