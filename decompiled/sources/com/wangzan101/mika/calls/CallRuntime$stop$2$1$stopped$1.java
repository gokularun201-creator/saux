package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CallRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallRuntime$stop$2$1$stopped$1", f = "CallRuntime.kt", i = {1, 2, 2}, l = {374, 377, 378}, m = "invokeSuspend", n = {"savedSettings", "savedSettings", "cleanedAudio"}, s = {"Z$0", "Z$0", "Z$1"})
final class CallRuntime$stop$2$1$stopped$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends Boolean, ? extends Boolean, ? extends Boolean>>, Object> {
    final /* synthetic */ CallRuntime.Work $active;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ CallRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallRuntime$stop$2$1$stopped$1(CallRuntime callRuntime, CallRuntime.Work work, Continuation<? super CallRuntime$stop$2$1$stopped$1> continuation) {
        super(2, continuation);
        this.this$0 = callRuntime;
        this.$active = work;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallRuntime$stop$2$1$stopped$1(this.this$0, this.$active, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends Boolean, ? extends Boolean, ? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<Boolean, Boolean, Boolean>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<Boolean, Boolean, Boolean>> continuation) {
        return ((CallRuntime$stop$2$1$stopped$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x008b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        Object objAwaitCleanup;
        boolean zBooleanValue2;
        Object objWithContext;
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new CallRuntime$stop$2$1$stopped$1$savedSettings$1(this.this$0, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                boolean z3 = this.Z$0;
                ResultKt.throwOnFailure(obj);
                objAwaitCleanup = obj;
                zBooleanValue = z3;
                zBooleanValue2 = ((Boolean) objAwaitCleanup).booleanValue();
                this.Z$0 = zBooleanValue;
                this.Z$1 = zBooleanValue2;
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new CallRuntime$stop$2$1$stopped$1$restoredAccess$1(this.this$0, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zBooleanValue2;
                boolean z4 = zBooleanValue;
                obj = objWithContext;
                z2 = z4;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$1;
                z2 = this.Z$0;
                ResultKt.throwOnFailure(obj);
            }
            return new Triple(Boxing.boxBoolean(z2), Boxing.boxBoolean(z), Boxing.boxBoolean(((Boolean) obj).booleanValue()));
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        this.Z$0 = zBooleanValue;
        this.label = 2;
        objAwaitCleanup = CallWorkRunKt.awaitCleanup(this.this$0, this.$active, this);
        if (objAwaitCleanup == coroutine_suspended) {
            return coroutine_suspended;
        }
        zBooleanValue2 = ((Boolean) objAwaitCleanup).booleanValue();
        this.Z$0 = zBooleanValue;
        this.Z$1 = zBooleanValue2;
        this.label = 3;
        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new CallRuntime$stop$2$1$stopped$1$restoredAccess$1(this.this$0, null), this);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        z = zBooleanValue2;
        boolean z5 = zBooleanValue;
        obj = objWithContext;
        z2 = z5;
        return new Triple(Boxing.boxBoolean(z2), Boxing.boxBoolean(z), Boxing.boxBoolean(((Boolean) obj).booleanValue()));
    }
}
