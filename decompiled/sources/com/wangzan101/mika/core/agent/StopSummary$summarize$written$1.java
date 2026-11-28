package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StopSummary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.StopSummary$summarize$written$1", f = "StopSummary.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
final class StopSummary$summarize$written$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ List<Message> $messages;
    final /* synthetic */ String $systemPrompt;
    Object L$0;
    int label;
    final /* synthetic */ StopSummary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StopSummary$summarize$written$1(StopSummary stopSummary, String str, List<Message> list, Continuation<? super StopSummary$summarize$written$1> continuation) {
        super(2, continuation);
        this.this$0 = stopSummary;
        this.$systemPrompt = str;
        this.$messages = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StopSummary$summarize$written$1(this.this$0, this.$systemPrompt, this.$messages, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((StopSummary$summarize$written$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0085 A[Catch: CancellationException -> 0x0014, Exception -> 0x00b6, TryCatch #2 {CancellationException -> 0x0014, Exception -> 0x00b6, blocks: (B:6:0x0010, B:24:0x006c, B:25:0x007f, B:27:0x0085, B:29:0x008d, B:30:0x0091, B:21:0x0056), top: B:42:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0069 -> B:24:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x006b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.StopSummary$summarize$written$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$1(Part.Text text) {
        return text.getText();
    }
}
