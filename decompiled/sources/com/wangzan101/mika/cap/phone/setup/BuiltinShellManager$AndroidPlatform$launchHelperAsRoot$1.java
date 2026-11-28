package com.wangzan101.mika.cap.phone.setup;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform", f = "BuiltinShellManager.kt", i = {0, 0, 1}, l = {259, 274}, m = "launchHelperAsRoot", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "before", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1", "L$0"})
final class BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BuiltinShellManager.AndroidPlatform this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1(BuiltinShellManager.AndroidPlatform androidPlatform, Continuation<? super BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1> continuation) {
        super(continuation);
        this.this$0 = androidPlatform;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.launchHelperAsRoot(this);
    }
}
