package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"batchViewNote", "", "content", "cleanReplyParts", "", "Lcom/wangzan101/mika/core/model/Part;", "parts", "text", "MEMORY_WRITE_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "MEMORY_VERBS", "DISCUSSION_LOOKUP_VERBS", "WEB_CHANNEL_PREFIX", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentLoopKt {
    private static final String WEB_CHANNEL_PREFIX = "用网页";
    private static final Set<Verb> MEMORY_WRITE_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.MemorySave, Verb.MemoryEdit});
    private static final Set<Verb> MEMORY_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.MemorySearch, Verb.MemorySave, Verb.MemoryEdit});
    private static final Set<Verb> DISCUSSION_LOOKUP_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.MemorySearch, Verb.KnowledgeSearch, Verb.KnowledgeRead, Verb.SkillSearch, Verb.SkillRead, Verb.HistoryRead, Verb.NoticesRead});

    public static final String batchViewNote(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return Feedback.INSTANCE.format("batch_view_note", TuplesKt.to("screen", content));
    }

    public static final List<Part> cleanReplyParts(List<? extends Part> parts, String text) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(text, "text");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Part text2 : parts) {
            if (text2 instanceof Part.Text) {
                text2 = null;
                if (!z) {
                    text2 = text.length() > 0 ? new Part.Text(text) : null;
                    z = true;
                }
            }
            if (text2 != null) {
                arrayList.add(text2);
            }
        }
        return arrayList;
    }
}
