package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AppAccessScreenKt", f = "AppAccessScreen.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {90, 103}, m = "AppAccessScreen$refresh", n = {"store", KnowledgeIndex.APP, "language", "busy$delegate", "failure$delegate", "apps$delegate", "$classifyApps", "classifyNow", "store", "busy$delegate", "failure$delegate", "classifier", "batch"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$5"})
final class AppAccessScreenKt$AppAccessScreen$refresh$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;

    AppAccessScreenKt$AppAccessScreen$refresh$1(Continuation<? super AppAccessScreenKt$AppAccessScreen$refresh$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AppAccessScreenKt.AppAccessScreen$refresh(false, null, null, null, null, null, null, false, this);
    }
}
