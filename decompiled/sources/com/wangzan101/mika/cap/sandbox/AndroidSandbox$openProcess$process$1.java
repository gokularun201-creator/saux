package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxTree;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.NonCancellable;
import okio.Utf8;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n"}, d2 = {"<anonymous>", "Ljava/lang/Process;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$openProcess$process$1", f = "AndroidSandbox.kt", i = {}, l = {230, 240}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$openProcess$process$1 extends SuspendLambda implements Function1<Continuation<? super Process>, Object> {
    final /* synthetic */ List<String> $argv;
    final /* synthetic */ Map<String, String> $environment;
    final /* synthetic */ SandboxTree.Lease $lease;
    final /* synthetic */ boolean $network;
    final /* synthetic */ String $rel;
    final /* synthetic */ AtomicReference<Process> $started;
    final /* synthetic */ String $workspace;
    int label;
    final /* synthetic */ AndroidSandbox this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$openProcess$process$1(AndroidSandbox androidSandbox, String str, boolean z, List<String> list, String str2, Map<String, String> map, AtomicReference<Process> atomicReference, SandboxTree.Lease lease, Continuation<? super AndroidSandbox$openProcess$process$1> continuation) {
        super(1, continuation);
        this.this$0 = androidSandbox;
        this.$rel = str;
        this.$network = z;
        this.$argv = list;
        this.$workspace = str2;
        this.$environment = map;
        this.$started = atomicReference;
        this.$lease = lease;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSandbox$openProcess$process$1(this.this$0, this.$rel, this.$network, this.$argv, this.$workspace, this.$environment, this.$started, this.$lease, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Process> continuation) {
        return ((AndroidSandbox$openProcess$process$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00cc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException, SandboxError {
        Object objWithContext;
        Object objWithContext2;
        Process process;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objWithContext2 = obj;
            }
            process = (Process) objWithContext2;
            this.$started.set(process);
            if (!this.$lease.getRevoked()) {
                return process;
            }
            Intrinsics.checkNotNull(process);
            AndroidSandboxKt.stopNow(process);
            throw new SandboxError("sandbox_busy", "The sandbox is being reset; try again later.", true);
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AndroidSandbox$openProcess$process$1$ws$1(this.this$0, this.$workspace, this.$rel, this.$network, null), this);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        List listArgv = ProcRunner.INSTANCE.argv(this.this$0.dirs, (File) objWithContext, this.$rel, 3600, this.$network, this.this$0.standIns(), this.$argv, (Utf8.MASK_2BYTES & 128) != 0 ? ProotDevices.bindArgs$default(ProotDevices.INSTANCE, null, 1, null) : null, (Utf8.MASK_2BYTES & 256) != 0 ? false : false, (Utf8.MASK_2BYTES & 512) != 0 ? 80 : 0, (Utf8.MASK_2BYTES & 1024) != 0 ? 24 : 0, (Utf8.MASK_2BYTES & 2048) != 0 ? null : null);
        Map mapEnv = ProcRunner.INSTANCE.env(this.this$0.dirs, null, null, this.$workspace, (96 & 16) != 0 ? "" : this.$network ? (String) this.this$0.proxy.invoke() : "", (96 & 32) != 0 ? false : false, (96 & 64) != 0 ? MapsKt.emptyMap() : this.$environment);
        this.label = 2;
        objWithContext2 = BuildersKt.withContext(AndroidSandboxKt.launcherThread.plus(NonCancellable.INSTANCE), new AndroidSandbox$openProcess$process$1$p$1(listArgv, mapEnv, null), this);
        if (objWithContext2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        process = (Process) objWithContext2;
        this.$started.set(process);
        if (!this.$lease.getRevoked()) {
            return process;
        }
        Intrinsics.checkNotNull(process);
        AndroidSandboxKt.stopNow(process);
        throw new SandboxError("sandbox_busy", "The sandbox is being reset; try again later.", true);
    }
}
