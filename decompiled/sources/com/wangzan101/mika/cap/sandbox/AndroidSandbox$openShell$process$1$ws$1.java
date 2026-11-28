package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.workspace.SandboxError;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$openShell$process$1$ws$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$openShell$process$1$ws$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ int $c;
    final /* synthetic */ boolean $network;
    final /* synthetic */ int $r;
    final /* synthetic */ File $sizeFile;
    final /* synthetic */ String $workspace;
    int label;
    final /* synthetic */ AndroidSandbox this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$openShell$process$1$ws$1(File file, int i, int i2, AndroidSandbox androidSandbox, String str, boolean z, Continuation<? super AndroidSandbox$openShell$process$1$ws$1> continuation) {
        super(2, continuation);
        this.$sizeFile = file;
        this.$c = i;
        this.$r = i2;
        this.this$0 = androidSandbox;
        this.$workspace = str;
        this.$network = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSandbox$openShell$process$1$ws$1(this.$sizeFile, this.$c, this.$r, this.this$0, this.$workspace, this.$network, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((AndroidSandbox$openShell$process$1$ws$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws SandboxError {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File parentFile = this.$sizeFile.getParentFile();
        if (parentFile != null) {
            Boxing.boxBoolean(parentFile.mkdirs());
        }
        FilesKt.writeText$default(this.$sizeFile, this.$c + StringUtils.SPACE + this.$r, null, 2, null);
        File fileDir = this.this$0.dir(this.$workspace);
        AndroidSandbox androidSandbox = this.this$0;
        boolean z = this.$network;
        androidSandbox.dirs.ensureBindSources(fileDir);
        androidSandbox.syncClientScript();
        if (z) {
            androidSandbox.writeResolvConf();
        }
        return fileDir;
    }
}
