package com.wangzan101.mika.cap.phone.setup;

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

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.BuiltinShellManager$AndroidPlatform$stopHelper$1", f = "BuiltinShellManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BuiltinShellManager$AndroidPlatform$stopHelper$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IMikaShell $remaining;
    final /* synthetic */ boolean $unbind;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BuiltinShellManager.AndroidPlatform this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BuiltinShellManager$AndroidPlatform$stopHelper$1(boolean z, BuiltinShellManager.AndroidPlatform androidPlatform, IMikaShell iMikaShell, Continuation<? super BuiltinShellManager$AndroidPlatform$stopHelper$1> continuation) {
        super(2, continuation);
        this.$unbind = z;
        this.this$0 = androidPlatform;
        this.$remaining = iMikaShell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BuiltinShellManager$AndroidPlatform$stopHelper$1 builtinShellManager$AndroidPlatform$stopHelper$1 = new BuiltinShellManager$AndroidPlatform$stopHelper$1(this.$unbind, this.this$0, this.$remaining, continuation);
        builtinShellManager$AndroidPlatform$stopHelper$1.L$0 = obj;
        return builtinShellManager$AndroidPlatform$stopHelper$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BuiltinShellManager$AndroidPlatform$stopHelper$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$unbind) {
            this.this$0.shizuku.unbindService();
        }
        IMikaShell iMikaShell = this.$remaining;
        if (iMikaShell != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                iMikaShell.destroy();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }
}
