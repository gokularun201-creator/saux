package com.wangzan101.mika.core.calls;

import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: PhoneCallPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J:\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0011\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/calls/PhoneCallPort;", "", "state", "Lkotlinx/serialization/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dial", "number", "", "simId", "task", "Lcom/wangzan101/mika/core/calls/PhoneCallTask;", "ownerConversationId", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/calls/PhoneCallTask;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TaskService.EXTRA_ANSWER, "callId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ConversationCall.END_HANGUP, "takeover", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoneCallPort {
    Object answer(String str, Continuation<? super JsonObject> continuation);

    Object dial(String str, String str2, PhoneCallTask phoneCallTask, String str3, Continuation<? super JsonObject> continuation);

    Object hangup(String str, Continuation<? super JsonObject> continuation);

    Object state(Continuation<? super JsonObject> continuation);

    Object takeover(Continuation<? super JsonObject> continuation);

    /* JADX INFO: compiled from: PhoneCallPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object dial$default(PhoneCallPort phoneCallPort, String str, String str2, PhoneCallTask phoneCallTask, String str3, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return phoneCallPort.dial(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : phoneCallTask, (i & 8) != 0 ? null : str3, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dial");
        }
    }
}
