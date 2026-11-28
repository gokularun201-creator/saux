package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModelHttpAttempts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B.\u0012%\b\u0002\u0010\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000f\u001a\u00020\bR+\u0010\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ModelHttpAttempts;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "beforeRetry", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "started", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "count", "Ljava/util/concurrent/atomic/AtomicInteger;", "getStarted", "()I", RootControl.KEY_START, "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelHttpAttempts extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<Integer, Unit> beforeRetry;
    private final AtomicInteger count;

    /* JADX WARN: Multi-variable type inference failed */
    public ModelHttpAttempts() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ ModelHttpAttempts(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.ModelHttpAttempts$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ModelHttpAttempts.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ModelHttpAttempts$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/model/usage/ModelHttpAttempts;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<ModelHttpAttempts> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelHttpAttempts(Function1<? super Integer, Unit> function1) {
        super(INSTANCE);
        this.beforeRetry = function1;
        this.count = new AtomicInteger();
    }

    public final int getStarted() {
        return this.count.get();
    }

    public final void start() {
        Function1<Integer, Unit> function1;
        int i = this.count.get();
        if (i > 0 && (function1 = this.beforeRetry) != null) {
            function1.invoke(Integer.valueOf(i));
        }
        this.count.incrementAndGet();
    }
}
