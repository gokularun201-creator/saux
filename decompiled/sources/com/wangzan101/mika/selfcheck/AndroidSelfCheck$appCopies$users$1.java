package com.wangzan101.mika.selfcheck;

import android.os.Bundle;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0015\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$appCopies$users$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$appCopies$users$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super int[]>, Object> {
    final /* synthetic */ IMikaShell $sh;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$appCopies$users$1(IMikaShell iMikaShell, Continuation<? super AndroidSelfCheck$appCopies$users$1> continuation) {
        super(2, continuation);
        this.$sh = iMikaShell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidSelfCheck$appCopies$users$1 androidSelfCheck$appCopies$users$1 = new AndroidSelfCheck$appCopies$users$1(this.$sh, continuation);
        androidSelfCheck$appCopies$users$1.L$0 = obj;
        return androidSelfCheck$appCopies$users$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super int[]> continuation) {
        return ((AndroidSelfCheck$appCopies$users$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        IMikaShell iMikaShell = this.$sh;
        try {
            Result.Companion companion = Result.INSTANCE;
            Bundle bundleAppCopyUsers = iMikaShell.appCopyUsers();
            objM9749constructorimpl = Result.m9749constructorimpl(bundleAppCopyUsers != null ? bundleAppCopyUsers.getIntArray(ShellService.KEY_COPY_USERS) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }
}
