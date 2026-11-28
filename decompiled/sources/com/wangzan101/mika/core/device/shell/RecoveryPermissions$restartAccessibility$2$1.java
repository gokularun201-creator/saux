package com.wangzan101.mika.core.device.shell;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/shell/PermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPermissions$restartAccessibility$2$1", f = "RecoveryPermissions.kt", i = {0, 1, 2, 3}, l = {217, 218, 219, 223}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "$this$withContext", "back"}, s = {"L$0", "L$0", "L$0", "L$0"})
final class RecoveryPermissions$restartAccessibility$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PermissionResult>, Object> {
    final /* synthetic */ String $current;
    final /* synthetic */ long $gapMs;
    final /* synthetic */ String $me;
    final /* synthetic */ ShellCommandRunner $shell;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RecoveryPermissions this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecoveryPermissions$restartAccessibility$2$1(long j, ShellCommandRunner shellCommandRunner, RecoveryPermissions recoveryPermissions, String str, String str2, Continuation<? super RecoveryPermissions$restartAccessibility$2$1> continuation) {
        super(2, continuation);
        this.$gapMs = j;
        this.$shell = shellCommandRunner;
        this.this$0 = recoveryPermissions;
        this.$me = str;
        this.$current = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecoveryPermissions$restartAccessibility$2$1 recoveryPermissions$restartAccessibility$2$1 = new RecoveryPermissions$restartAccessibility$2$1(this.$gapMs, this.$shell, this.this$0, this.$me, this.$current, continuation);
        recoveryPermissions$restartAccessibility$2$1.L$0 = obj;
        return recoveryPermissions$restartAccessibility$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PermissionResult> continuation) {
        return ((RecoveryPermissions$restartAccessibility$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        PermissionResult permissionResult;
        Throwable th;
        PermissionResult permissionResult2;
        Object objRunAll;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            this.L$0 = coroutineScope2;
            this.label = 1;
            if (DelayKt.delay(this.$gapMs, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope = coroutineScope2;
        } else if (i == 1) {
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                RecoveryPermissions recoveryPermissions = this.this$0;
                ShellCommandRunner shellCommandRunner = this.$shell;
                PermissionCommands permissionCommands = PermissionCommands.INSTANCE;
                AccessibilityList accessibilityList = AccessibilityList.INSTANCE;
                this.L$0 = coroutineScope;
                this.label = 3;
                obj = recoveryPermissions.runAll(shellCommandRunner, permissionCommands.writeAccessibility(accessibilityList.with((String) obj, this.$me)), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                permissionResult = (PermissionResult) obj;
                if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
                    return permissionResult;
                }
                RecoveryPermissions recoveryPermissions2 = this.this$0;
                ShellCommandRunner shellCommandRunner2 = this.$shell;
                String str = this.$current;
                String str2 = this.$me;
                Result.Companion companion = Result.INSTANCE;
                List<String> listWriteAccessibility = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str, str2));
                this.L$0 = permissionResult;
                this.label = 4;
                objRunAll = recoveryPermissions2.runAll(shellCommandRunner2, listWriteAccessibility, this);
                if (objRunAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRunAll;
                permissionResult2 = permissionResult;
                Result.m9749constructorimpl((PermissionResult) obj);
                return permissionResult2;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                permissionResult2 = (PermissionResult) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Result.m9749constructorimpl((PermissionResult) obj);
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                return permissionResult2;
            }
            ResultKt.throwOnFailure(obj);
            permissionResult = (PermissionResult) obj;
            if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
                return permissionResult;
            }
            RecoveryPermissions recoveryPermissions3 = this.this$0;
            ShellCommandRunner shellCommandRunner3 = this.$shell;
            String str3 = this.$current;
            String str4 = this.$me;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                List<String> listWriteAccessibility2 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str3, str4));
                this.L$0 = permissionResult;
                this.label = 4;
                objRunAll = recoveryPermissions3.runAll(shellCommandRunner3, listWriteAccessibility2, this);
                if (objRunAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRunAll;
                permissionResult2 = permissionResult;
                Result.m9749constructorimpl((PermissionResult) obj);
                return permissionResult2;
            } catch (Throwable th3) {
                th = th3;
                permissionResult2 = permissionResult;
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.L$0 = coroutineScope;
        this.label = 2;
        obj = this.$shell.exec(PermissionCommands.READ_ACCESSIBILITY, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        RecoveryPermissions recoveryPermissions4 = this.this$0;
        ShellCommandRunner shellCommandRunner4 = this.$shell;
        PermissionCommands permissionCommands2 = PermissionCommands.INSTANCE;
        AccessibilityList accessibilityList2 = AccessibilityList.INSTANCE;
        this.L$0 = coroutineScope;
        this.label = 3;
        obj = recoveryPermissions4.runAll(shellCommandRunner4, permissionCommands2.writeAccessibility(accessibilityList2.with((String) obj, this.$me)), this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        permissionResult = (PermissionResult) obj;
        if (Intrinsics.areEqual(permissionResult, PermissionResult.Done.INSTANCE)) {
            return permissionResult;
        }
        RecoveryPermissions recoveryPermissions5 = this.this$0;
        ShellCommandRunner shellCommandRunner5 = this.$shell;
        String str5 = this.$current;
        String str6 = this.$me;
        Result.Companion companion5 = Result.INSTANCE;
        List<String> listWriteAccessibility3 = PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(str5, str6));
        this.L$0 = permissionResult;
        this.label = 4;
        objRunAll = recoveryPermissions5.runAll(shellCommandRunner5, listWriteAccessibility3, this);
        if (objRunAll == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = objRunAll;
        permissionResult2 = permissionResult;
        Result.m9749constructorimpl((PermissionResult) obj);
        return permissionResult2;
    }
}
