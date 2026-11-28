package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: CallRealtimeProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\rH&J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015H&J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0016J5\u0010\"\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020(0$H\u0016J5\u0010)\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020(0$H\u0016J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010+\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010,\u001a\u00020(H&R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/calls/CallRealtimeSession;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "playbackTruncation", "Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "getPlaybackTruncation", "()Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "inputSampleRate", "", "getInputSampleRate", "()I", "outputSampleRate", "getOutputSampleRate", "inputChunkBytes", "getInputChunkBytes", "sendPcm16", "", "bytes", "", "byteCount", "sendGreeting", "text", "", "setMuted", "muted", "sendToolResult", "callId", "result", "Lkotlinx/serialization/json/JsonObject;", "sendNotice", "ended", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "spoken", "", "sendCue", "sendContext", "sendUserText", AppAfterTask.CLOSE, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CallRealtimeSession extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    Flow<VolcRealtimeEvent> getEvents();

    int getInputChunkBytes();

    int getInputSampleRate();

    int getOutputSampleRate();

    CallPlaybackTruncation getPlaybackTruncation();

    boolean sendContext(String text);

    boolean sendCue(String text, Function1<? super Boolean, Unit> ended);

    boolean sendGreeting(String text);

    boolean sendNotice(String text, Function1<? super Boolean, Unit> ended);

    boolean sendPcm16(byte[] bytes, int byteCount);

    boolean sendToolResult(String callId, JsonObject result);

    boolean sendUserText(String text);

    boolean setMuted(boolean muted);

    /* JADX INFO: compiled from: CallRealtimeProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static int getInputChunkBytes(CallRealtimeSession callRealtimeSession) {
            return 640;
        }

        public static int getInputSampleRate(CallRealtimeSession callRealtimeSession) {
            return 16000;
        }

        public static int getOutputSampleRate(CallRealtimeSession callRealtimeSession) {
            return 24000;
        }

        public static CallPlaybackTruncation getPlaybackTruncation(CallRealtimeSession callRealtimeSession) {
            return null;
        }

        public static boolean sendContext(CallRealtimeSession callRealtimeSession, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return false;
        }

        public static boolean sendCue(CallRealtimeSession callRealtimeSession, String text, Function1<? super Boolean, Unit> ended) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(ended, "ended");
            return false;
        }

        public static boolean sendNotice(CallRealtimeSession callRealtimeSession, String text, Function1<? super Boolean, Unit> ended) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(ended, "ended");
            return false;
        }

        public static boolean sendToolResult(CallRealtimeSession callRealtimeSession, String callId, JsonObject result) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(result, "result");
            return false;
        }

        public static boolean sendUserText(CallRealtimeSession callRealtimeSession, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return false;
        }

        public static /* synthetic */ boolean sendPcm16$default(CallRealtimeSession callRealtimeSession, byte[] bArr, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPcm16");
            }
            if ((i2 & 2) != 0) {
                i = bArr.length;
            }
            return callRealtimeSession.sendPcm16(bArr, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean sendNotice$default(CallRealtimeSession callRealtimeSession, String str, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendNotice");
            }
            if ((i & 2) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.calls.CallRealtimeSession$DefaultImpls$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CallRealtimeSession.DefaultImpls.sendNotice$lambda$0(((Boolean) obj2).booleanValue());
                    }
                };
            }
            return callRealtimeSession.sendNotice(str, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit sendNotice$lambda$0(boolean z) {
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean sendCue$default(CallRealtimeSession callRealtimeSession, String str, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCue");
            }
            if ((i & 2) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.calls.CallRealtimeSession$DefaultImpls$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return CallRealtimeSession.DefaultImpls.sendCue$lambda$1(((Boolean) obj2).booleanValue());
                    }
                };
            }
            return callRealtimeSession.sendCue(str, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit sendCue$lambda$1(boolean z) {
            return Unit.INSTANCE;
        }
    }
}
