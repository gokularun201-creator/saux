package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SandboxPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/SandboxShell;", "Ljava/io/Closeable;", "input", "Ljava/io/OutputStream;", "getInput", "()Ljava/io/OutputStream;", "output", "Ljava/io/InputStream;", "getOutput", "()Ljava/io/InputStream;", "exited", "Lkotlinx/coroutines/Deferred;", "", "getExited", "()Lkotlinx/coroutines/Deferred;", "revoked", "Lkotlinx/coroutines/flow/StateFlow;", "", "getRevoked", "()Lkotlinx/coroutines/flow/StateFlow;", "resize", "", "cols", "rows", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxShell extends Closeable {

    /* JADX INFO: compiled from: SandboxPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void resize(SandboxShell sandboxShell, int i, int i2) {
        }
    }

    Deferred<Integer> getExited();

    OutputStream getInput();

    InputStream getOutput();

    StateFlow<Boolean> getRevoked();

    void resize(int cols, int rows);
}
