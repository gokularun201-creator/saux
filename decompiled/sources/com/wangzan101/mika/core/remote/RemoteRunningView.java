package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RemoteCompanion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteRunningView;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/remote/RemoteRunning;", TerminalActivity.EXTRA_CONVERSATION, "", TaskService.EXTRA_GOAL, "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "runId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteRunningView {
    public static final RemoteRunningView INSTANCE = new RemoteRunningView();

    private RemoteRunningView() {
    }

    public static /* synthetic */ RemoteRunning of$default(RemoteRunningView remoteRunningView, String str, String str2, TaskState taskState, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return remoteRunningView.of(str, str2, taskState, str3);
    }

    public final RemoteRunning of(String conversationId, String goal, TaskState state, String runId) {
        String prompt;
        String str;
        Integer num;
        boolean needsYou;
        String app;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(state, "state");
        String strOf = RemoteStatus.INSTANCE.of(state);
        List<String> listEmptyList = CollectionsKt.emptyList();
        if (state instanceof TaskState.Running) {
            TaskState.Running running = (TaskState.Running) state;
            Integer numValueOf = Integer.valueOf(running.getStep());
            String narration = running.getNarration();
            if (narration == null && (narration = running.getReason()) == null) {
                narration = running.getNote();
            }
            listEmptyList = listEmptyList;
            prompt = null;
            needsYou = false;
            String str2 = narration;
            num = numValueOf;
            str = str2;
        } else {
            if (state instanceof TaskState.Held) {
                TaskState.Held held = (TaskState.Held) state;
                String why = held.getReason().getWhy();
                if (StringsKt.isBlank(why)) {
                    why = held.getReason().getCode();
                }
                app = why;
                needsYou = held.getReason().getNeedsYou();
            } else if (state instanceof TaskState.WaitingInput) {
                TaskState.WaitingInput waitingInput = (TaskState.WaitingInput) state;
                prompt = waitingInput.getPrompt();
                listEmptyList = waitingInput.getOptions();
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                needsYou = true;
                str = null;
                num = null;
            } else {
                if (state instanceof TaskState.WaitingConfirmation) {
                    app = ((TaskState.WaitingConfirmation) state).getRequest().getApp();
                } else if (state instanceof TaskState.WaitingTakeover) {
                    TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) state;
                    String message = waitingTakeover.getMessage();
                    if (StringsKt.isBlank(message)) {
                        message = waitingTakeover.getReason();
                    }
                    app = message;
                } else {
                    if (!Intrinsics.areEqual(state, TaskState.Idle.INSTANCE) && !(state instanceof TaskState.Terminal)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    listEmptyList = listEmptyList;
                    prompt = null;
                    str = null;
                    num = null;
                    needsYou = false;
                }
                needsYou = true;
            }
            prompt = null;
            str = app;
            num = null;
        }
        RemoteText.Clipped clippedClip = RemoteText.INSTANCE.clip(goal, 1000);
        RemoteText.Clipped clippedClip2 = str != null ? RemoteText.INSTANCE.clip(str, 500) : null;
        RemoteText.Clipped clippedClip3 = prompt != null ? RemoteText.INSTANCE.clip(prompt, 500) : null;
        return new RemoteRunning(conversationId, clippedClip.getText(), strOf, runId, num, clippedClip2 != null ? clippedClip2.getText() : null, clippedClip3 != null ? clippedClip3.getText() : null, CollectionsKt.take(listEmptyList, 10), needsYou, clippedClip.getTruncated() || (clippedClip2 != null && clippedClip2.getTruncated()) || (clippedClip3 != null && clippedClip3.getTruncated()));
    }
}
