package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PhoneDesk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H&J\b\u0010\t\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/calls/OwnerAsk;", "", "ask", "Lcom/wangzan101/mika/calls/OwnerReach;", "question", "", "onReply", "Lkotlin/Function1;", "", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface OwnerAsk {
    OwnerReach ask(String question, Function1<? super String, Unit> onReply);

    void cancel();
}
