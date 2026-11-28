package com.wangzan101.mika.core.run;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunEventBus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\t\u001a\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/run/RunEventBus;", "Lcom/wangzan101/mika/core/run/record/RunSink;", "<init>", "()V", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "subscribe", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, NotificationCompat.CATEGORY_EVENT, "", "e", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "media", "mediaId", "", "png", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunEventBus implements RunSink {
    private final CopyOnWriteArrayList<RunSink> listeners = new CopyOnWriteArrayList<>();

    public final AutoCloseable subscribe(final RunSink listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
        return new AutoCloseable() { // from class: com.wangzan101.mika.core.run.RunEventBus$$ExternalSyntheticLambda0
            @Override // java.lang.AutoCloseable
            public final void close() {
                RunEventBus.subscribe$lambda$0(this.f$0, listener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribe$lambda$0(RunEventBus runEventBus, RunSink runSink) {
        runEventBus.listeners.remove(runSink);
    }

    @Override // com.wangzan101.mika.core.run.record.RunSink
    public void event(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                ((RunSink) it.next()).event(e);
            } catch (CancellationException e2) {
                throw e2;
            }
        }
    }

    @Override // com.wangzan101.mika.core.run.record.RunSink
    public void media(int mediaId, byte[] png) {
        Intrinsics.checkNotNullParameter(png, "png");
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                ((RunSink) it.next()).media(mediaId, png);
            } catch (CancellationException e) {
                throw e;
            }
        }
    }
}
