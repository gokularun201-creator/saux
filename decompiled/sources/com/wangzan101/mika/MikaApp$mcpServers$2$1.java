package com.wangzan101.mika;

import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.core.cap.mcp.McpStdioLauncher;
import com.wangzan101.mika.core.cap.mcp.McpStdioProcess;
import com.wangzan101.mika.core.cap.sandbox.SandboxProcess;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MikaApp$mcpServers$2$1 implements McpStdioLauncher {
    final /* synthetic */ MikaApp this$0;

    MikaApp$mcpServers$2$1(MikaApp mikaApp) {
        this.this$0 = mikaApp;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.wangzan101.mika.core.cap.mcp.McpStdioLauncher
    public final Object launch(String str, List<String> list, Map<String, String> map, Continuation<? super McpStdioProcess> continuation) throws Throwable {
        MikaApp$mcpServers$2$1$launch$1 mikaApp$mcpServers$2$1$launch$1;
        if (continuation instanceof MikaApp$mcpServers$2$1$launch$1) {
            mikaApp$mcpServers$2$1$launch$1 = (MikaApp$mcpServers$2$1$launch$1) continuation;
            if ((mikaApp$mcpServers$2$1$launch$1.label & Integer.MIN_VALUE) != 0) {
                mikaApp$mcpServers$2$1$launch$1.label -= Integer.MIN_VALUE;
            } else {
                mikaApp$mcpServers$2$1$launch$1 = new MikaApp$mcpServers$2$1$launch$1(this, continuation);
            }
        } else {
            mikaApp$mcpServers$2$1$launch$1 = new MikaApp$mcpServers$2$1$launch$1(this, continuation);
        }
        MikaApp$mcpServers$2$1$launch$1 mikaApp$mcpServers$2$1$launch$2 = mikaApp$mcpServers$2$1$launch$1;
        Object objOpenProcess = mikaApp$mcpServers$2$1$launch$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mikaApp$mcpServers$2$1$launch$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOpenProcess);
            AndroidSandbox androidSandbox = new AndroidSandbox(this.this$0, SandboxState.INSTANCE.get(this.this$0), null, 4, null);
            mikaApp$mcpServers$2$1$launch$2.label = 1;
            objOpenProcess = androidSandbox.openProcess(str, list, null, map, mikaApp$mcpServers$2$1$launch$2);
            if (objOpenProcess == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOpenProcess);
        }
        final SandboxProcess sandboxProcess = (SandboxProcess) objOpenProcess;
        return new McpStdioProcess() { // from class: com.wangzan101.mika.MikaApp$mcpServers$2$1.1
            @Override // com.wangzan101.mika.core.cap.mcp.McpStdioProcess
            public OutputStream getStdin() {
                return sandboxProcess.getStdin();
            }

            @Override // com.wangzan101.mika.core.cap.mcp.McpStdioProcess
            public InputStream getStdout() {
                return sandboxProcess.getStdout();
            }

            @Override // com.wangzan101.mika.core.cap.mcp.McpStdioProcess
            public InputStream getStderr() {
                return sandboxProcess.getStderr();
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                sandboxProcess.close();
            }
        };
    }
}
