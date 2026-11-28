package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DeskTaskPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&JK\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u000523\u0010\t\u001a/\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0096@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0005H&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0005H&¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;", "", "dispatch", "Lcom/wangzan101/mika/core/frontdesk/DispatchOutcome;", "words", "", AppsAfterTask.KEY_NOTE, "parentConversation", "dispatchWithFiles", "prepare", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "child", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "taskId", "followedTaskOf", "runKey", "queuePosition", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "steer", "", TaskService.EXTRA_ANSWER, "cancel", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeskTaskPort {
    boolean answer(String taskId, String words);

    boolean cancel(String taskId);

    DispatchOutcome dispatch(String words, String note, String parentConversation);

    Object dispatchWithFiles(String str, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super DispatchOutcome> continuation);

    String followedTaskOf(String runKey);

    Integer queuePosition(String taskId);

    StateFlow<TaskState> state(String taskId);

    boolean steer(String taskId, String words);

    /* JADX INFO: compiled from: DeskTaskPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String followedTaskOf(DeskTaskPort deskTaskPort, String runKey) {
            Intrinsics.checkNotNullParameter(runKey, "runKey");
            return null;
        }

        public static Object dispatchWithFiles(DeskTaskPort deskTaskPort, String str, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super DispatchOutcome> continuation) {
            return new DispatchOutcome.Failed("files_unsupported");
        }
    }
}
