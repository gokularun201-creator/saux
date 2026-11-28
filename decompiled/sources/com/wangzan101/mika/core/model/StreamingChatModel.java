package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ChatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/StreamingChatModel;", "Lcom/wangzan101/mika/core/model/ChatModel;", "completeStreaming", "Lcom/wangzan101/mika/core/model/ModelReply;", "system", "", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "tools", "Lcom/wangzan101/mika/core/model/ToolSpec;", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StreamingChatModel extends ChatModel {
    Object completeStreaming(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation);

    /* JADX INFO: compiled from: ChatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getName(StreamingChatModel streamingChatModel) {
            return ChatModel.DefaultImpls.getName(streamingChatModel);
        }
    }
}
