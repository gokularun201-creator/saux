package com.wangzan101.mika.cap.phone.setup;

import com.wangzan101.mika.core.device.shell.PermissionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/shell/PermissionResult;", "gap", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellRecovery$accessibilityRepair$1", f = "BuiltinShellRecovery.kt", i = {}, l = {76, 76}, m = "invokeSuspend", n = {}, s = {})
final class BuiltinShellRecovery$accessibilityRepair$1 extends SuspendLambda implements Function2<Long, Continuation<? super PermissionResult>, Object> {
    /* synthetic */ long J$0;
    int label;
    final /* synthetic */ BuiltinShellRecovery this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellRecovery$accessibilityRepair$1(BuiltinShellRecovery builtinShellRecovery, Continuation<? super BuiltinShellRecovery$accessibilityRepair$1> continuation) {
        super(2, continuation);
        this.this$0 = builtinShellRecovery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BuiltinShellRecovery$accessibilityRepair$1 builtinShellRecovery$accessibilityRepair$1 = new BuiltinShellRecovery$accessibilityRepair$1(this.this$0, continuation);
        builtinShellRecovery$accessibilityRepair$1.J$0 = ((Number) obj).longValue();
        return builtinShellRecovery$accessibilityRepair$1;
    }

    public final Object invoke(long j, Continuation<? super PermissionResult> continuation) {
        return ((BuiltinShellRecovery$accessibilityRepair$1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super PermissionResult> continuation) {
        return invoke(l.longValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.J$0;
            if (this.this$0.canWriteSecure()) {
                this.label = 1;
                obj = this.this$0.restartDirectly(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.label = 2;
                obj = this.this$0.getPermissions().restartAccessibility(j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (PermissionResult) obj;
    }
}
