package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.browser.UserBrowser;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BrowserScreenKt$BrowserScreen$32$1$1 extends FunctionReferenceImpl implements Function2<Boolean, String, Unit> {
    BrowserScreenKt$BrowserScreen$32$1$1(Object obj) {
        super(2, obj, UserBrowser.class, "answerDialog", "answerDialog(ZLjava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
        invoke(bool.booleanValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, String str) {
        ((UserBrowser) this.receiver).answerDialog(z, str);
    }
}
