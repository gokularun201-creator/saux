package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion", f = "AndroidSandbox.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {535, 553, 555, 557}, m = "launch$app_release", n = {"started", "limitMs", "begin", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "collector", "reader", "begin", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "collector", "reader", "begin", "finished", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "collector", "reader", "begin", "finished", "code"}, s = {"L$0", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "Z$0", "L$0", "L$1", "L$2", "J$0", "Z$0", "I$0"})
final class AndroidSandbox$Companion$launch$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidSandbox.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$Companion$launch$1(AndroidSandbox.Companion companion, Continuation<? super AndroidSandbox$Companion$launch$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.launch$app_release(null, null, 0L, null, this);
    }
}
