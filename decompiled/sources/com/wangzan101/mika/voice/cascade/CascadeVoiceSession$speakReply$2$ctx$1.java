package com.wangzan101.mika.voice.cascade;

import com.wangzan101.mika.calls.VolcRealtimeEvent;
import com.wangzan101.mika.core.frontdesk.ReplyContext;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: CascadeVoiceSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"com/wangzan101/mika/voice/cascade/CascadeVoiceSession$speakReply$2$ctx$1", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;", "say", "", "delta", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callTool", "Lkotlinx/serialization/json/JsonObject;", "name", "arguments", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CascadeVoiceSession$speakReply$2$ctx$1 implements ReplyContext {
    final /* synthetic */ Channel<String> $pieces;
    final /* synthetic */ SentenceSplitter $splitter;
    final /* synthetic */ CascadeVoiceSession this$0;

    CascadeVoiceSession$speakReply$2$ctx$1(SentenceSplitter sentenceSplitter, Channel<String> channel, CascadeVoiceSession cascadeVoiceSession) {
        this.$splitter = sentenceSplitter;
        this.$pieces = channel;
        this.this$0 = cascadeVoiceSession;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.frontdesk.ReplyContext
    public Object say(String str, Continuation<? super Unit> continuation) {
        CascadeVoiceSession$speakReply$2$ctx$1$say$1 cascadeVoiceSession$speakReply$2$ctx$1$say$1;
        Channel<String> channel;
        Iterator it;
        if (continuation instanceof CascadeVoiceSession$speakReply$2$ctx$1$say$1) {
            cascadeVoiceSession$speakReply$2$ctx$1$say$1 = (CascadeVoiceSession$speakReply$2$ctx$1$say$1) continuation;
            if ((cascadeVoiceSession$speakReply$2$ctx$1$say$1.label & Integer.MIN_VALUE) != 0) {
                cascadeVoiceSession$speakReply$2$ctx$1$say$1.label -= Integer.MIN_VALUE;
            } else {
                cascadeVoiceSession$speakReply$2$ctx$1$say$1 = new CascadeVoiceSession$speakReply$2$ctx$1$say$1(this, continuation);
            }
        } else {
            cascadeVoiceSession$speakReply$2$ctx$1$say$1 = new CascadeVoiceSession$speakReply$2$ctx$1$say$1(this, continuation);
        }
        Object obj = cascadeVoiceSession$speakReply$2$ctx$1$say$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cascadeVoiceSession$speakReply$2$ctx$1$say$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<String> listPush = this.$splitter.push(str);
            Channel<String> channel2 = this.$pieces;
            Iterator it2 = listPush.iterator();
            channel = channel2;
            it = it2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) cascadeVoiceSession$speakReply$2$ctx$1$say$1.L$1;
            channel = (Channel) cascadeVoiceSession$speakReply$2$ctx$1$say$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            String str2 = (String) it.next();
            cascadeVoiceSession$speakReply$2$ctx$1$say$1.L$0 = channel;
            cascadeVoiceSession$speakReply$2$ctx$1$say$1.L$1 = it;
            cascadeVoiceSession$speakReply$2$ctx$1$say$1.label = 1;
            if (channel.send(str2, cascadeVoiceSession$speakReply$2$ctx$1$say$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.frontdesk.ReplyContext
    public Object callTool(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        CascadeVoiceSession$speakReply$2$ctx$1$callTool$1 cascadeVoiceSession$speakReply$2$ctx$1$callTool$1;
        String str2;
        Object objAwait;
        CancellationException e;
        String str3;
        String str4;
        if (continuation instanceof CascadeVoiceSession$speakReply$2$ctx$1$callTool$1) {
            cascadeVoiceSession$speakReply$2$ctx$1$callTool$1 = (CascadeVoiceSession$speakReply$2$ctx$1$callTool$1) continuation;
            if ((cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.label & Integer.MIN_VALUE) != 0) {
                cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.label -= Integer.MIN_VALUE;
            } else {
                cascadeVoiceSession$speakReply$2$ctx$1$callTool$1 = new CascadeVoiceSession$speakReply$2$ctx$1$callTool$1(this, continuation);
            }
        } else {
            cascadeVoiceSession$speakReply$2$ctx$1$callTool$1 = new CascadeVoiceSession$speakReply$2$ctx$1$callTool$1(this, continuation);
        }
        Object obj = cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            str2 = "cascade_" + this.this$0.sessionTag + "_" + this.this$0.callIds.incrementAndGet();
            CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            this.this$0.pendingTools.put(str2, completableDeferredCompletableDeferred$default);
            this.this$0.emit(new VolcRealtimeEvent.FunctionCall(str2, str, jsonObject));
            try {
                cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.L$0 = str;
                cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.L$1 = str2;
                cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.label = 1;
                objAwait = completableDeferredCompletableDeferred$default.await(cascadeVoiceSession$speakReply$2$ctx$1$callTool$1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancellationException e2) {
                str3 = str;
                str4 = str2;
                e = e2;
                if (this.this$0.pendingTools.remove(str4) != null) {
                    this.this$0.orphanedTools.put(str4, str3);
                }
                throw e;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.L$1;
            str3 = (String) cascadeVoiceSession$speakReply$2$ctx$1$callTool$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                str2 = str4;
                str = str3;
                objAwait = obj;
            } catch (CancellationException e3) {
                e = e3;
                if (this.this$0.pendingTools.remove(str4) != null) {
                    this.this$0.orphanedTools.put(str4, str3);
                }
                throw e;
            }
        }
        return (JsonObject) objAwait;
    }
}
