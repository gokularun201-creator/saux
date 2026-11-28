package com.wangzan101.mika.calls.briefing;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VoiceBriefingConversation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0003H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/VoiceBriefingConversation;", "", "initialBrief", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "<init>", "(Lcom/wangzan101/mika/calls/CallTaskBrief;)V", "initial", "turns", "", "", "terminal", "", "ownerTranscript", "getOwnerTranscript", "()Ljava/lang/String;", "accept", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscript;", "cancel", "", "snapshot", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceBriefingConversation {
    public static final String GREETING = "请交代这通电话要办的事，我在听。";
    public static final String PROMPT = "你是电话助理 Mika。现在只和手机主人进行拨号前的任务交代对话，还没有拨号。简洁询问任务目标、必要问题、背景和不能承诺的事项；一次只问一个真正缺失的问题。主人的修改覆盖之前说法，任何你提出的建议都必须说明是建议，不把猜测说成事实。主人可能分多次说话、停顿后继续或修改交代；停顿、没有识别到内容、你已理解任务或你自己的总结都不代表交代结束。在主人明确授权前持续听取，不说‘交代完毕’‘已经结束’或催促主人结束，不替主人决定已经说完。不得自称已拨号或已办妥，不执行任何电话控制。主人只有单独说出‘我说完了，你去打’才会授权，不要替主人说这句，也不要让主人用别的确认词代替。先说：请交代这通电话要办的事，我在听。";
    private final CallTaskBrief initial;
    private boolean terminal;
    private final List<String> turns;
    public static final int $stable = 8;

    public VoiceBriefingConversation(CallTaskBrief callTaskBrief) {
        this.initial = callTaskBrief != null ? callTaskBrief.validatedSnapshot() : null;
        this.turns = new ArrayList();
    }

    public final String getOwnerTranscript() {
        return CollectionsKt.joinToString$default(this.turns, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    public final CallTaskBrief accept(VolcRealtimeEvent.UserTranscript event) throws VoiceBriefingFailure {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.terminal || !event.isFinal()) {
            return null;
        }
        if (!event.isCompleteFinal()) {
            throw new VoiceBriefingFailure("这句话未完整识别，请重新交代");
        }
        if (!event.isCurrentTurn()) {
            throw new VoiceBriefingFailure("口述定稿顺序发生变化，未拨号；请重新完整交代");
        }
        if (VoiceBriefingAuthorization.INSTANCE.matches(event)) {
            if (event.getHasUnresolvedPriorTurn()) {
                throw new VoiceBriefingFailure("之前的交代尚未完整识别，未拨号；请重新完整交代");
            }
            CallTaskBrief callTaskBriefSnapshot = snapshot();
            this.terminal = true;
            return callTaskBriefSnapshot;
        }
        if (!StringsKt.isBlank(event.getText()) && !Intrinsics.areEqual(StringsKt.trim((CharSequence) event.getText()).toString(), CollectionsKt.lastOrNull((List) this.turns))) {
            this.turns.add(StringsKt.trim((CharSequence) event.getText()).toString());
        }
        if (getOwnerTranscript().length() <= 1000) {
            return null;
        }
        throw new VoiceBriefingFailure("交代超过可完整保存的长度，请精简后重新开始；本次不会拨号");
    }

    public final void cancel() {
        this.terminal = true;
    }

    private final CallTaskBrief snapshot() throws VoiceBriefingFailure {
        String string;
        if (this.turns.isEmpty()) {
            CallTaskBrief callTaskBrief = this.initial;
            if (callTaskBrief != null) {
                return callTaskBrief;
            }
            throw new VoiceBriefingFailure("还没有听到本次任务，请先交代要办的事");
        }
        CallTaskBrief callTaskBrief2 = this.initial;
        if (callTaskBrief2 != null) {
            StringBuilder sb = new StringBuilder("原有交代：\n目标：");
            sb.append(callTaskBrief2.getGoal());
            if (!callTaskBrief2.getQuestions().isEmpty()) {
                sb.append("\n必问：\n").append(CollectionsKt.joinToString$default(callTaskBrief2.getQuestions(), StringUtils.LF, null, null, 0, null, null, 62, null));
            }
            if (callTaskBrief2.getContext().length() > 0) {
                sb.append("\n背景：").append(callTaskBrief2.getContext());
            }
            if (callTaskBrief2.getConstraints().length() > 0) {
                sb.append("\n限制：").append(callTaskBrief2.getConstraints());
            }
            sb.append("\n追加口述（有冲突以主人后述为准）：\n");
            string = sb.toString();
        } else {
            string = null;
        }
        if (string == null) {
            string = "";
        }
        String str = string + getOwnerTranscript();
        if (str.length() > 1000) {
            throw new VoiceBriefingFailure("交代超过可完整保存的长度，请精简后重新开始；本次不会拨号");
        }
        return new CallTaskBrief("依照主人完整口述交代办理本次电话任务", (List) null, str, (String) null, 10, (DefaultConstructorMarker) null).validatedSnapshot();
    }
}
