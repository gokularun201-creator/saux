package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: WechatOwnerCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"GATE_PATTERNS", "", "Lcom/wangzan101/mika/core/cap/wechat/GatePattern;", "explicitWechatOwnerRequest", "", TaskService.EXTRA_GOAL, "", "wechatOwnerAgentTools", "Lcom/wangzan101/mika/core/tool/AgentTool;", "getWechatOwnerAgentTools", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatOwnerCapabilityKt {
    private static final List<GatePattern> GATE_PATTERNS = CollectionsKt.listOf((Object[]) new GatePattern[]{new GatePattern(new Regex("发送|发到|发给|推送|推给|推到|转发|传给|发"), new Regex("我的?微信"), new Regex("不|别|无需")), new GatePattern(new Regex("\\b(?:send|deliver|forward|push)\\b", RegexOption.IGNORE_CASE), new Regex("\\bmy wechat\\b", RegexOption.IGNORE_CASE), new Regex("\\b(?:don't|do not|never)\\b", RegexOption.IGNORE_CASE))});
    private static final List<AgentTool> wechatOwnerAgentTools = CollectionsKt.listOf(new WechatSendOwner());

    public static final boolean explicitWechatOwnerRequest(String goal) {
        MatchResult matchResultFind$default;
        Intrinsics.checkNotNullParameter(goal, "goal");
        List<GatePattern> list = GATE_PATTERNS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (GatePattern gatePattern : list) {
            String str = goal;
            MatchResult matchResultFind$default2 = Regex.find$default(gatePattern.getVerb(), str, 0, 2, null);
            if (matchResultFind$default2 != null && gatePattern.getTarget().containsMatchIn(str) && ((matchResultFind$default = Regex.find$default(gatePattern.getNegation(), str, 0, 2, null)) == null || matchResultFind$default.getRange().getFirst() >= matchResultFind$default2.getRange().getFirst())) {
                return true;
            }
        }
        return false;
    }

    public static final List<AgentTool> getWechatOwnerAgentTools() {
        return wechatOwnerAgentTools;
    }
}
