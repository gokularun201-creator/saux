package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.workspace.SandboxError;
import java.io.File;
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

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$openProcess$process$1$ws$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$openProcess$process$1$ws$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ boolean $network;
    final /* synthetic */ String $rel;
    final /* synthetic */ String $workspace;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidSandbox this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$openProcess$process$1$ws$1(AndroidSandbox androidSandbox, String str, String str2, boolean z, Continuation<? super AndroidSandbox$openProcess$process$1$ws$1> continuation) {
        super(2, continuation);
        this.this$0 = androidSandbox;
        this.$workspace = str;
        this.$rel = str2;
        this.$network = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidSandbox$openProcess$process$1$ws$1 androidSandbox$openProcess$process$1$ws$1 = new AndroidSandbox$openProcess$process$1$ws$1(this.this$0, this.$workspace, this.$rel, this.$network, continuation);
        androidSandbox$openProcess$process$1$ws$1.L$0 = obj;
        return androidSandbox$openProcess$process$1$ws$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((AndroidSandbox$openProcess$process$1$ws$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws SandboxError {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            File fileDir = this.this$0.dir(this.$workspace);
            AndroidSandbox androidSandbox = this.this$0;
            String str = this.$rel;
            boolean z = this.$network;
            androidSandbox.dirs.ensureBindSources(fileDir);
            androidSandbox.syncClientScript();
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    androidSandbox.getFiles().mkdirs(fileDir, str);
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Result.m9748boximpl(objM9749constructorimpl);
            }
            if (z) {
                androidSandbox.writeResolvConf();
            }
            return fileDir;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
