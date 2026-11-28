package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.browser.SiteLooks;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BrowserScreenKt$BrowserScreen$face$1$1$1 extends FunctionReferenceImpl implements Function1<String, File> {
    BrowserScreenKt$BrowserScreen$face$1$1$1(Object obj) {
        super(1, obj, SiteLooks.class, "iconFile", "iconFile(Ljava/lang/String;)Ljava/io/File;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final File invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((SiteLooks) this.receiver).iconFile(p0);
    }
}
