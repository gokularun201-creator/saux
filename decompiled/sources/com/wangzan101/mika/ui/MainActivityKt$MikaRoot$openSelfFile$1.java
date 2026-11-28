package com.wangzan101.mika.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt", f = "MainActivity.kt", i = {0}, l = {614}, m = "MikaRoot$openSelfFile", n = {"context"}, s = {"L$0"})
final class MainActivityKt$MikaRoot$openSelfFile$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    MainActivityKt$MikaRoot$openSelfFile$1(Continuation<? super MainActivityKt$MikaRoot$openSelfFile$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MainActivityKt.MikaRoot$openSelfFile(null, null, this);
    }
}
