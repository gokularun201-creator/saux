package com.wangzan101.mika.cap.sandbox;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/lang/Process;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$openShell$process$1$p$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$openShell$process$1$p$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Process>, Object> {
    final /* synthetic */ List<String> $cmd;
    final /* synthetic */ Map<String, String> $env;
    final /* synthetic */ AtomicReference<Process> $started;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$openShell$process$1$p$1(List<String> list, AtomicReference<Process> atomicReference, Map<String, String> map, Continuation<? super AndroidSandbox$openShell$process$1$p$1> continuation) {
        super(2, continuation);
        this.$cmd = list;
        this.$started = atomicReference;
        this.$env = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSandbox$openShell$process$1$p$1(this.$cmd, this.$started, this.$env, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Process> continuation) {
        return ((AndroidSandbox$openShell$process$1$p$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ProcessBuilder processBuilderRedirectErrorStream = new ProcessBuilder(this.$cmd).redirectErrorStream(true);
        Map<String, String> map = this.$env;
        processBuilderRedirectErrorStream.environment().clear();
        processBuilderRedirectErrorStream.environment().putAll(map);
        Process processStart = processBuilderRedirectErrorStream.start();
        this.$started.set(processStart);
        return processStart;
    }
}
