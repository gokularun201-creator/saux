package com.wangzan101.mika.pocket;

/* JADX INFO: loaded from: classes2.dex */
public final class GuardLifecycle {
    private boolean closed;
    private final Port port;
    private boolean running;

    public interface Port {
        boolean start();

        void stop();
    }

    public GuardLifecycle(Port port) {
        this.port = port;
    }

    public synchronized void update(boolean z, boolean z2) {
        if (this.closed) {
            return;
        }
        boolean z3 = z && z2;
        if (z3 == this.running) {
            return;
        }
        if (z3) {
            this.running = this.port.start();
        } else {
            this.running = false;
            this.port.stop();
        }
    }

    public synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        if (this.running) {
            this.running = false;
            this.port.stop();
        }
    }
}
