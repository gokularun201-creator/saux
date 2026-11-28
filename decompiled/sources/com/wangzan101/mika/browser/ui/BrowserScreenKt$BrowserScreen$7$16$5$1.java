package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.browser.UserBrowser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BrowserScreenKt$BrowserScreen$7$16$5$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    BrowserScreenKt$BrowserScreen$7$16$5$1(Object obj) {
        super(1, obj, UserBrowser.class, "setFindQuery", "setFindQuery(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((UserBrowser) this.receiver).setFindQuery(p0);
    }
}
