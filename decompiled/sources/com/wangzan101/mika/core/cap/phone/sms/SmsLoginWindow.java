package com.wangzan101.mika.core.cap.phone.sms;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginWindow;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "scope", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;", "openedAtMs", "", "<init>", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;J)V", AppsAfterTask.KEY_CLOSED, "", "accept", "", "sender", "", "body", "sentAtMs", "receivedAtMs", AppAfterTask.CLOSE, "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginWindow implements AutoCloseable {
    private boolean closed;
    private final long openedAtMs;
    private final SmsLoginScope scope;

    public SmsLoginWindow(SmsLoginScope scope, long j) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.openedAtMs = j;
    }

    public final synchronized char[] accept(String sender, String body, long sentAtMs, long receivedAtMs) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(body, "body");
        if (!this.closed) {
            long j = this.openedAtMs;
            if (receivedAtMs >= j && receivedAtMs - j <= 90000) {
                long j2 = 1000;
                if (sentAtMs >= (j / j2) * j2 && sentAtMs <= receivedAtMs + j2) {
                    char[] cArrCode = SmsLoginMatcher.INSTANCE.code(this.scope, sender, body);
                    if (cArrCode == null) {
                        return null;
                    }
                    this.closed = true;
                    return cArrCode;
                }
            }
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        this.closed = true;
    }
}
