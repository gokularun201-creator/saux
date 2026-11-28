package com.wangzan101.mika.voice;

import com.google.mlkit.common.MlKitException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0000\u001a\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0000\u001a>\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0080@¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"joinAsr", "", "parts", "", "pcmBytes", "", "pcm", "", "size", "", "probeLiveAsr", "", "protocol", "Lcom/wangzan101/mika/voice/LiveAsrProtocol;", "connect", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/voice/LiveAsrSocket;", "", "timeoutMs", "", "(Lcom/wangzan101/mika/voice/LiveAsrProtocol;Lkotlin/jvm/functions/Function1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LiveAsrKt {
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    public static final String joinAsr(List<String> parts) {
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(parts, "parts");
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : parts) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String string = "";
        for (String str : arrayList) {
            String str2 = string;
            if (str2.length() <= 0 || !Character.isLetterOrDigit(StringsKt.last(str2)) || StringsKt.last(str2) >= 128) {
                sbAppend = new StringBuilder().append(string);
            } else {
                String str3 = str;
                if (!Character.isLetterOrDigit(StringsKt.first(str3)) || StringsKt.first(str3) >= 128) {
                    sbAppend = new StringBuilder().append(string);
                } else {
                    sbAppend = new StringBuilder().append(string).append(StringUtils.SPACE);
                }
            }
            string = sbAppend.append(str).toString();
        }
        return string;
    }

    public static /* synthetic */ byte[] pcmBytes$default(short[] sArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = sArr.length;
        }
        return pcmBytes(sArr, i);
    }

    public static final byte[] pcmBytes(short[] pcm, int i) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i * 2).order(ByteOrder.LITTLE_ENDIAN);
        for (int i2 = 0; i2 < i; i2++) {
            byteBufferOrder.putShort(pcm[i2]);
        }
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.LiveAsrKt$probeLiveAsr$2, reason: invalid class name */
    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.LiveAsrKt$probeLiveAsr$2", f = "LiveAsr.kt", i = {0, 1, 1}, l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, 304}, m = "invokeSuspend", n = {"$this$withTimeout", "$this$withTimeout", "socket"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super LiveAsrSocket>, Object> $connect;
        final /* synthetic */ LiveAsrProtocol $protocol;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super LiveAsrSocket>, ? extends Object> function1, LiveAsrProtocol liveAsrProtocol, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$connect = function1;
            this.$protocol = liveAsrProtocol;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$connect, this.$protocol, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0080 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x0089 A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, all -> 0x00c1, blocks: (B:7:0x001a, B:26:0x0081, B:28:0x0089, B:30:0x009d, B:39:0x00cb, B:38:0x00c2, B:42:0x00d1, B:23:0x006f, B:45:0x00d6, B:46:0x00dd, B:47:0x00de, B:48:0x00e5, B:18:0x0049, B:19:0x0055, B:21:0x005b, B:22:0x0065, B:31:0x009f, B:32:0x00ab, B:34:0x00b1, B:35:0x00bb), top: B:53:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x00d1 A[Catch: all -> 0x001e, TRY_ENTER, TryCatch #1 {all -> 0x001e, all -> 0x00c1, blocks: (B:7:0x001a, B:26:0x0081, B:28:0x0089, B:30:0x009d, B:39:0x00cb, B:38:0x00c2, B:42:0x00d1, B:23:0x006f, B:45:0x00d6, B:46:0x00dd, B:47:0x00de, B:48:0x00e5, B:18:0x0049, B:19:0x0055, B:21:0x005b, B:22:0x0065, B:31:0x009f, B:32:0x00ab, B:34:0x00b1, B:35:0x00bb), top: B:53:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1, types: [com.wangzan101.mika.voice.LiveAsrSocket] */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v5, types: [com.wangzan101.mika.voice.LiveAsrSocket] */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007e -> B:26:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 234
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.LiveAsrKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static /* synthetic */ Object probeLiveAsr$default(LiveAsrProtocol liveAsrProtocol, Function1 function1, long j, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 8000;
        }
        return probeLiveAsr(liveAsrProtocol, function1, j, continuation);
    }

    public static final Object probeLiveAsr(LiveAsrProtocol liveAsrProtocol, Function1<? super Continuation<? super LiveAsrSocket>, ? extends Object> function1, long j, Continuation<? super Unit> continuation) {
        Object objWithTimeout = TimeoutKt.withTimeout(j, new AnonymousClass2(function1, liveAsrProtocol, null), continuation);
        return objWithTimeout == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithTimeout : Unit.INSTANCE;
    }
}
