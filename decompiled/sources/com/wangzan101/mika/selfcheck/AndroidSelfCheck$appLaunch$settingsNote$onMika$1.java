package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$settingsNote$onMika$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$appLaunch$settingsNote$onMika$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ AgentDisplay $d;
    final /* synthetic */ IMikaShell $sh;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$appLaunch$settingsNote$onMika$1(AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super AndroidSelfCheck$appLaunch$settingsNote$onMika$1> continuation) {
        super(2, continuation);
        this.this$0 = androidSelfCheck;
        this.$sh = iMikaShell;
        this.$d = agentDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSelfCheck$appLaunch$settingsNote$onMika$1(this.this$0, this.$sh, this.$d, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((AndroidSelfCheck$appLaunch$settingsNote$onMika$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.topPackage(this.$sh, this.$d.getDisplayId());
    }
}
