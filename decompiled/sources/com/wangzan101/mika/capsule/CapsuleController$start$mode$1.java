package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "m", "quit", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$mode$1", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleController$start$mode$1 extends SuspendLambda implements Function3<CapsuleMode, Boolean, Continuation<? super CapsuleMode>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    CapsuleController$start$mode$1(Continuation<? super CapsuleController$start$mode$1> continuation) {
        super(3, continuation);
    }

    public final Object invoke(CapsuleMode capsuleMode, boolean z, Continuation<? super CapsuleMode> continuation) {
        CapsuleController$start$mode$1 capsuleController$start$mode$1 = new CapsuleController$start$mode$1(continuation);
        capsuleController$start$mode$1.L$0 = capsuleMode;
        capsuleController$start$mode$1.Z$0 = z;
        return capsuleController$start$mode$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CapsuleMode capsuleMode, Boolean bool, Continuation<? super CapsuleMode> continuation) {
        return invoke(capsuleMode, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.Z$0 ? CapsuleMode.Off : (CapsuleMode) this.L$0;
    }
}
