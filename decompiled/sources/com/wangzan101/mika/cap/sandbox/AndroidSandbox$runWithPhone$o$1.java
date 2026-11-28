package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.cap.sandbox.PhoneCommandHandler;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import okio.Utf8;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/sandbox/ProcOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$runWithPhone$o$1", f = "AndroidSandbox.kt", i = {1}, l = {175, 188}, m = "invokeSuspend", n = {"session"}, s = {"L$0"})
final class AndroidSandbox$runWithPhone$o$1 extends SuspendLambda implements Function1<Continuation<? super ProcOutcome>, Object> {
    final /* synthetic */ List<String> $argv;
    final /* synthetic */ boolean $network;
    final /* synthetic */ Function1<String, Unit> $onProgress;
    final /* synthetic */ PhoneCommandHandler $phone;
    final /* synthetic */ String $rel;
    final /* synthetic */ int $timeoutSec;
    final /* synthetic */ String $workspace;
    Object L$0;
    int label;
    final /* synthetic */ AndroidSandbox this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidSandbox$runWithPhone$o$1(AndroidSandbox androidSandbox, String str, int i, boolean z, List<String> list, String str2, Function1<? super String, Unit> function1, PhoneCommandHandler phoneCommandHandler, Continuation<? super AndroidSandbox$runWithPhone$o$1> continuation) {
        super(1, continuation);
        this.this$0 = androidSandbox;
        this.$rel = str;
        this.$timeoutSec = i;
        this.$network = z;
        this.$argv = list;
        this.$workspace = str2;
        this.$onProgress = function1;
        this.$phone = phoneCommandHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSandbox$runWithPhone$o$1(this.this$0, this.$rel, this.$timeoutSec, this.$network, this.$argv, this.$workspace, this.$onProgress, this.$phone, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ProcOutcome> continuation) {
        return ((AndroidSandbox$runWithPhone$o$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objWithContext;
        List listArgv;
        SandboxBridge.Session sessionOpen;
        SandboxBridge.Session session;
        Object objLaunch$app_release$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AndroidSandbox$runWithPhone$o$1$ws$1(this.this$0, this.$workspace, this.$rel, this.$network, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    session = (SandboxBridge.Session) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objLaunch$app_release$default = obj;
                        ProcOutcome procOutcome = (ProcOutcome) objLaunch$app_release$default;
                        if (session != null) {
                            session.close();
                        }
                        return procOutcome;
                    } catch (Throwable th) {
                        th = th;
                        if (session != null) {
                            session.close();
                        }
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            }
            AndroidSandbox.Companion companion = AndroidSandbox.INSTANCE;
            ProcRunner procRunner = ProcRunner.INSTANCE;
            SandboxDirs sandboxDirs = this.this$0.dirs;
            String name = sessionOpen != null ? sessionOpen.getName() : null;
            String token = sessionOpen != null ? sessionOpen.getToken() : null;
            String str = this.$workspace;
            String str2 = this.$network ? (String) this.this$0.proxy.invoke() : "";
            this.L$0 = sessionOpen;
            this.label = 2;
            objLaunch$app_release$default = AndroidSandbox.Companion.launch$app_release$default(companion, listArgv, procRunner.env(sandboxDirs, name, token, str, (96 & 16) != 0 ? "" : str2, (96 & 32) != 0 ? false : false, (96 & 64) != 0 ? MapsKt.emptyMap() : null), (((long) this.$timeoutSec) * 1000) + 10000, null, this, 8, null);
            if (objLaunch$app_release$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            session = sessionOpen;
            ProcOutcome procOutcome2 = (ProcOutcome) objLaunch$app_release$default;
            if (session != null) {
                session.close();
            }
            return procOutcome2;
        } catch (Throwable th2) {
            th = th2;
            session = sessionOpen;
            if (session != null) {
                session.close();
            }
            throw th;
        }
        listArgv = ProcRunner.INSTANCE.argv(this.this$0.dirs, (File) objWithContext, this.$rel, this.$timeoutSec, this.$network, this.this$0.standIns(), this.$argv, (Utf8.MASK_2BYTES & 128) != 0 ? ProotDevices.bindArgs$default(ProotDevices.INSTANCE, null, 1, null) : null, (Utf8.MASK_2BYTES & 256) != 0 ? false : false, (Utf8.MASK_2BYTES & 512) != 0 ? 80 : 0, (Utf8.MASK_2BYTES & 1024) != 0 ? 24 : 0, (Utf8.MASK_2BYTES & 2048) != 0 ? null : null);
        sessionOpen = this.this$0.bridges ? this.this$0.bridgeFor(this.$workspace, this.$network, this.$onProgress, this.$phone).open() : null;
    }
}
