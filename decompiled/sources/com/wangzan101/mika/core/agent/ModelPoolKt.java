package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¨\u0006\u0007"}, d2 = {"asPool", "Lcom/wangzan101/mika/core/agent/ModelPool;", "Lcom/wangzan101/mika/core/model/ChatModel;", "stripForeignPrivate", "", "Lcom/wangzan101/mika/core/model/Message;", "messages", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelPoolKt {
    public static final ModelPool asPool(ChatModel chatModel) {
        Intrinsics.checkNotNullParameter(chatModel, "<this>");
        return chatModel instanceof ModelPool ? (ModelPool) chatModel : new SingleMemberPool(chatModel);
    }

    public static final List<Message> stripForeignPrivate(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        List<Message> list = messages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Message messageCopy$default : list) {
            if (messageCopy$default.getRole() == Role.Assistant) {
                List<Part> parts = messageCopy$default.getParts();
                if (!(parts instanceof Collection) || !parts.isEmpty()) {
                    for (Part part : parts) {
                        if ((part instanceof Part.Thinking) || ((part instanceof Part.ToolCall) && ((Part.ToolCall) part).getOpaque() != null)) {
                            List<Part> parts2 = messageCopy$default.getParts();
                            ArrayList arrayList2 = new ArrayList();
                            for (Part.ToolCall toolCallCopy$default : parts2) {
                                if (toolCallCopy$default instanceof Part.Thinking) {
                                    toolCallCopy$default = null;
                                } else if (toolCallCopy$default instanceof Part.ToolCall) {
                                    Part.ToolCall toolCall = (Part.ToolCall) toolCallCopy$default;
                                    if (toolCall.getOpaque() != null) {
                                        toolCallCopy$default = Part.ToolCall.copy$default(toolCall, null, null, null, null, 7, null);
                                    }
                                }
                                if (toolCallCopy$default != null) {
                                    arrayList2.add(toolCallCopy$default);
                                }
                            }
                            messageCopy$default = Message.copy$default(messageCopy$default, null, arrayList2, null, false, 13, null);
                            break;
                        }
                    }
                }
            }
            arrayList.add(messageCopy$default);
        }
        return arrayList;
    }
}
