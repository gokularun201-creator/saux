package com.wangzan101.mika.calls;

import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VolcRealtimeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u001d\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeException;", "Ljava/io/IOException;", "kind", "Lcom/wangzan101/mika/calls/VolcRealtimeException$Kind;", "code", "", "<init>", "(Lcom/wangzan101/mika/calls/VolcRealtimeException$Kind;Ljava/lang/Long;)V", "getKind", "()Lcom/wangzan101/mika/calls/VolcRealtimeException$Kind;", "getCode", "()Ljava/lang/Long;", "Ljava/lang/Long;", "Kind", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolcRealtimeException extends IOException {
    public static final int $stable = 8;
    private final Long code;
    private final Kind kind;

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeException$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "AUTH", "RATE_LIMITED", "TIMEOUT", "NETWORK", "PROTOCOL", "PROVIDER", "BACKPRESSURE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        AUTH,
        RATE_LIMITED,
        TIMEOUT,
        NETWORK,
        PROTOCOL,
        PROVIDER,
        BACKPRESSURE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ VolcRealtimeException(Kind kind, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(kind, (i & 2) != 0 ? null : l);
    }

    public final Long getCode() {
        return this.code;
    }

    public final Kind getKind() {
        return this.kind;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VolcRealtimeException(Kind kind, Long l) {
        String str;
        Intrinsics.checkNotNullParameter(kind, "kind");
        String lowerCase = kind.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (l != null) {
            str = " (" + l.longValue() + ")";
        } else {
            str = null;
        }
        super("Realtime voice: " + lowerCase + (str == null ? "" : str));
        this.kind = kind;
        this.code = l;
    }
}
