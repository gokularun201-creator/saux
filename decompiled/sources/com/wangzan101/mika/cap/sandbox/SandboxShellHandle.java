package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.sandbox.SandboxShell;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxShellHandle;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxShell;", "process", "Ljava/lang/Process;", "exited", "Lkotlinx/coroutines/Deferred;", "", "revoked", "Lkotlinx/coroutines/flow/StateFlow;", "", "sizeFile", "Ljava/io/File;", "<init>", "(Ljava/lang/Process;Lkotlinx/coroutines/Deferred;Lkotlinx/coroutines/flow/StateFlow;Ljava/io/File;)V", "getExited", "()Lkotlinx/coroutines/Deferred;", "getRevoked", "()Lkotlinx/coroutines/flow/StateFlow;", "input", "Ljava/io/OutputStream;", "getInput", "()Ljava/io/OutputStream;", "output", "Ljava/io/InputStream;", "getOutput", "()Ljava/io/InputStream;", "resize", "", "cols", "rows", AppAfterTask.CLOSE, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class SandboxShellHandle implements SandboxShell {
    private final Deferred<Integer> exited;
    private final Process process;
    private final StateFlow<Boolean> revoked;
    private final File sizeFile;

    public SandboxShellHandle(Process process, Deferred<Integer> exited, StateFlow<Boolean> revoked, File sizeFile) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(exited, "exited");
        Intrinsics.checkNotNullParameter(revoked, "revoked");
        Intrinsics.checkNotNullParameter(sizeFile, "sizeFile");
        this.process = process;
        this.exited = exited;
        this.revoked = revoked;
        this.sizeFile = sizeFile;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxShell
    public Deferred<Integer> getExited() {
        return this.exited;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxShell
    public StateFlow<Boolean> getRevoked() {
        return this.revoked;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxShell
    public OutputStream getInput() {
        OutputStream outputStream = this.process.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        return outputStream;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxShell
    public InputStream getOutput() {
        InputStream inputStream = this.process.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return inputStream;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxShell
    public void resize(int cols, int rows) {
        if (1 > cols || cols >= 1001 || 1 > rows || rows >= 1001) {
            return;
        }
        synchronized (this.sizeFile) {
            if (this.process.isAlive()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SandboxShellHandle sandboxShellHandle = this;
                    FilesKt.writeText$default(this.sizeFile, cols + StringUtils.SPACE + rows, null, 2, null);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ThreadsKt.thread$default(false, true, null, "mika-terminal-reaper", 0, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SandboxShellHandle$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SandboxShellHandle.close$lambda$2(this.f$0);
            }
        }, 21, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            SandboxShellHandle sandboxShellHandle = this;
            this.process.destroy();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SandboxShellHandle sandboxShellHandle2 = this;
            this.process.getOutputStream().close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            SandboxShellHandle sandboxShellHandle3 = this;
            this.process.getInputStream().close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit close$lambda$2(SandboxShellHandle sandboxShellHandle) {
        if (!sandboxShellHandle.process.waitFor(3000L, TimeUnit.MILLISECONDS)) {
            sandboxShellHandle.process.destroyForcibly();
        }
        return Unit.INSTANCE;
    }
}
