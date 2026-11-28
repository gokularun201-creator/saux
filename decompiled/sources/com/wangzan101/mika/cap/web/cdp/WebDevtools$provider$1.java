package com.wangzan101.mika.cap.web.cdp;

import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebDevtools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WebDevtools$provider$1 extends FunctionReferenceImpl implements Function1<WebTab, CdpSession> {
    WebDevtools$provider$1(Object obj) {
        super(1, obj, WebDevtools.class, "cached", "cached(Lcom/wangzan101/mika/cap/web/WebTab;)Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CdpSession invoke(WebTab p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((WebDevtools) this.receiver).cached(p0);
    }
}
