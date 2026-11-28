package com.wangzan101.mika.settings.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AppAccessScreenKt", f = "AppAccessScreen.kt", i = {}, l = {84}, m = "AppAccessScreen$loadApps", n = {}, s = {})
final class AppAccessScreenKt$AppAccessScreen$loadApps$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    AppAccessScreenKt$AppAccessScreen$loadApps$1(Continuation<? super AppAccessScreenKt$AppAccessScreen$loadApps$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AppAccessScreenKt.AppAccessScreen$loadApps(null, null, this);
    }
}
