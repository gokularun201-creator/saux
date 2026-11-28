package com.wangzan101.mika.calls;

import androidx.exifinterface.media.ExifInterface;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0080@¢\u0006\u0002\u0010\b\u001a \u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0000\u001a\"\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0007H\u0080H¢\u0006\u0002\u0010\b¨\u0006\u0011"}, d2 = {"callToolRoute", "Lcom/wangzan101/mika/calls/CallToolRoute;", "name", "", "commitDrainedFarewell", "", "commit", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callAudioHasStarted", "greeting", "downBytes", "", "upBytes", "callPipeIo", ExifInterface.GPS_DIRECTION_TRUE, "action", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallPcmBridgeKt {
    public static final CallToolRoute callToolRoute(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return Intrinsics.areEqual(name, VolcRealtimeProtocol.DTMF_FUNCTION) ? CallToolRoute.Dtmf : CallToolRoute.Desk;
    }

    public static final boolean callAudioHasStarted(String greeting, long j, long j2) {
        Intrinsics.checkNotNullParameter(greeting, "greeting");
        return j > 0 && (StringsKt.isBlank(greeting) || j2 > 0);
    }

    public static final Object commitDrainedFarewell(Function0<Boolean> function0, Continuation<? super Boolean> continuation) {
        JobKt.ensureActive(continuation.getContext());
        return function0.invoke();
    }

    public static final <T> Object callPipeIo(Function0<? extends T> function0, Continuation<? super T> continuation) throws IOException {
        CoroutineContext context = continuation.getContext();
        JobKt.ensureActive(context);
        try {
            T tInvoke = function0.invoke();
            JobKt.ensureActive(context);
            return tInvoke;
        } catch (IOException e) {
            JobKt.ensureActive(context);
            throw e;
        }
    }

    private static final <T> Object callPipeIo$$forInline(Function0<? extends T> function0, Continuation<? super T> continuation) {
        InlineMarker.mark(3);
        Continuation continuation2 = null;
        continuation2.getContext();
        throw null;
    }
}
