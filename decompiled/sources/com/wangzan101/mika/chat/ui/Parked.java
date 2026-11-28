package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/chat/ui/Parked;", "", "exchange", "Lcom/wangzan101/mika/chat/ui/Exchange;", "screenSeen", "", "pipClosed", "<init>", "(Lcom/wangzan101/mika/chat/ui/Exchange;ZZ)V", "getExchange", "()Lcom/wangzan101/mika/chat/ui/Exchange;", "getScreenSeen", "()Z", "getPipClosed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Parked {
    public static final int $stable = 8;
    private final Exchange exchange;
    private final boolean pipClosed;
    private final boolean screenSeen;

    public Parked(Exchange exchange, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        this.exchange = exchange;
        this.screenSeen = z;
        this.pipClosed = z2;
    }

    public /* synthetic */ Parked(Exchange exchange, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(exchange, z, (i & 4) != 0 ? false : z2);
    }

    public final Exchange getExchange() {
        return this.exchange;
    }

    public final boolean getPipClosed() {
        return this.pipClosed;
    }

    public final boolean getScreenSeen() {
        return this.screenSeen;
    }
}
