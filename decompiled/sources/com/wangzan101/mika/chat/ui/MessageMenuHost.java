package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: MessageMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/chat/ui/MessageMenuHost;", "", "selecting", "", AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function1;", "Lcom/wangzan101/mika/chat/ui/MessageTarget;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getSelecting", "()Ljava/lang/String;", "getOpen", "()Lkotlin/jvm/functions/Function1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageMenuHost {
    public static final int $stable = 0;
    private final Function1<MessageTarget, Unit> open;
    private final String selecting;

    /* JADX WARN: Multi-variable type inference failed */
    public MessageMenuHost(String str, Function1<? super MessageTarget, Unit> open) {
        Intrinsics.checkNotNullParameter(open, "open");
        this.selecting = str;
        this.open = open;
    }

    public final Function1<MessageTarget, Unit> getOpen() {
        return this.open;
    }

    public final String getSelecting() {
        return this.selecting;
    }
}
