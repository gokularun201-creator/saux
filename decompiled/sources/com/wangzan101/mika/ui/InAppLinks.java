package com.wangzan101.mika.ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/ui/InAppLinks;", "", "<init>", "()V", AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function1;", "", "", "getOpen", "()Lkotlin/jvm/functions/Function1;", "setOpen", "(Lkotlin/jvm/functions/Function1;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InAppLinks {
    private static volatile Function1<? super String, Boolean> open;
    public static final InAppLinks INSTANCE = new InAppLinks();
    public static final int $stable = 8;

    private InAppLinks() {
    }

    public final Function1<String, Boolean> getOpen() {
        return open;
    }

    public final void setOpen(Function1<? super String, Boolean> function1) {
        open = function1;
    }
}
