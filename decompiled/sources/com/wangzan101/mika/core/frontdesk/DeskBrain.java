package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: DeskBrain.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ&\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0005H&J\u0016\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H&¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskBrain;", "", TaskService.KEY_REPLY, "", "userText", "", "ctx", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;", "(Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/ReplyContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lateResult", "name", "result", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/frontdesk/ReplyContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HistoryRead.NOTICE, "text", "remember", "assistantText", "seed", "prior", "", "Lcom/wangzan101/mika/core/agent/Turn;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeskBrain {
    Object lateResult(String str, JsonObject jsonObject, ReplyContext replyContext, Continuation<? super Unit> continuation);

    Object notice(String str, ReplyContext replyContext, Continuation<? super Unit> continuation);

    void remember(String assistantText);

    Object reply(String str, ReplyContext replyContext, Continuation<? super Unit> continuation);

    void seed(List<Turn> prior);
}
