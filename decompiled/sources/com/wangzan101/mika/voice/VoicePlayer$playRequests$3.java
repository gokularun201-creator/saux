package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VoicePlayer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "ticket", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$playRequests$3", f = "VoicePlayer.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4}, l = {79, 80, 87, 90, 91}, m = "invokeSuspend", n = {"ticket", "response", "ticket", "fallback", "ticket", "index", "fallback", "completion", "ticket", "index", "fallback", "ticket", "index"}, s = {"J$0", "L$0", "J$0", "L$0", "J$0", "I$0", "L$0", "L$1", "J$0", "I$0", "L$0", "J$0", "I$0"})
final class VoicePlayer$playRequests$3 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
    final /* synthetic */ TtsModel $model;
    final /* synthetic */ Function0<Unit> $onStarted;
    final /* synthetic */ List<TtsRequest> $requests;
    final /* synthetic */ boolean $streaming;
    int I$0;
    int I$1;
    /* synthetic */ long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VoicePlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoicePlayer$playRequests$3(boolean z, TtsModel ttsModel, VoicePlayer voicePlayer, List<TtsRequest> list, Function0<Unit> function0, Continuation<? super VoicePlayer$playRequests$3> continuation) {
        super(2, continuation);
        this.$streaming = z;
        this.$model = ttsModel;
        this.this$0 = voicePlayer;
        this.$requests = list;
        this.$onStarted = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VoicePlayer$playRequests$3 voicePlayer$playRequests$3 = new VoicePlayer$playRequests$3(this.$streaming, this.$model, this.this$0, this.$requests, this.$onStarted, continuation);
        voicePlayer$playRequests$3.J$0 = ((Number) obj).longValue();
        return voicePlayer$playRequests$3;
    }

    public final Object invoke(long j, Continuation<? super Unit> continuation) {
        return ((VoicePlayer$playRequests$3) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
        return invoke(l.longValue(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x015a  */
    /* JADX WARN: Code duplicated, block: B:59:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0173  */
    /* JADX WARN: Code duplicated, block: B:64:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:66:0x017f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x016d -> B:60:0x0170). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0173 -> B:62:0x0174). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.VoicePlayer$playRequests$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(int i, Function0 function0) {
        if (i == 0) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
