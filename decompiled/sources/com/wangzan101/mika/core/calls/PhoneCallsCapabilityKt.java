package com.wangzan101.mika.core.calls;

import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PhoneCallsCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"callAgentTools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "getCallAgentTools", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneCallsCapabilityKt {
    private static final List<AgentTool> callAgentTools = CollectionsKt.listOf((Object[]) new CallAgentTool[]{new CallAgentTool("state", Verb.CallState), new CallAgentTool("dial", Verb.CallDial), new CallAgentTool(TaskService.EXTRA_ANSWER, Verb.CallAnswer), new CallAgentTool(ConversationCall.END_HANGUP, Verb.CallHangup), new CallAgentTool("takeover", Verb.CallTakeover)});

    public static final List<AgentTool> getCallAgentTools() {
        return callAgentTools;
    }
}
