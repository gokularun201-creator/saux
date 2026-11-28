package com.wangzan101.mika.core.remote;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: RemoteTasks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteStatus;", "", "<init>", "()V", "STARTING", "", DebugCoroutineInfoImplKt.RUNNING, "QUEUED", "PAUSED", "WAITING_FOR_ANSWER", "WAITING_ON_PHONE", "DONE", "FAILED", "CANCELLED", "ON_PHONE_NOTE", "of", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "finished", "", NotificationCompat.CATEGORY_STATUS, "describe", "Lkotlinx/serialization/json/JsonObject;", "t", "Lcom/wangzan101/mika/core/remote/RemoteTask;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteStatus {
    public static final String CANCELLED = "cancelled";
    public static final String DONE = "done";
    public static final String FAILED = "failed";
    public static final RemoteStatus INSTANCE = new RemoteStatus();
    public static final String ON_PHONE_NOTE = "This step needs the user on the phone and cannot be answered remotely. Mika has shown its usual notification there; keep waiting or cancel the task.";
    public static final String PAUSED = "paused";
    public static final String QUEUED = "queued";
    public static final String RUNNING = "running";
    public static final String STARTING = "starting";
    public static final String WAITING_FOR_ANSWER = "waiting_for_answer";
    public static final String WAITING_ON_PHONE = "waiting_on_phone";

    private RemoteStatus() {
    }

    public final String of(TaskState state) {
        if (state == null || Intrinsics.areEqual(state, TaskState.Idle.INSTANCE)) {
            return STARTING;
        }
        if (state instanceof TaskState.Running) {
            return "running";
        }
        if (state instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) state;
            if (!held.getReason().getNeedsYou()) {
                return held.getReason().getQueued() ? "queued" : PAUSED;
            }
        } else {
            if (state instanceof TaskState.WaitingInput) {
                return WAITING_FOR_ANSWER;
            }
            if (!(state instanceof TaskState.WaitingConfirmation) && !(state instanceof TaskState.WaitingTakeover)) {
                if (state instanceof TaskState.Succeeded) {
                    return "done";
                }
                if (state instanceof TaskState.Failed) {
                    return "failed";
                }
                if (Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
                    return CANCELLED;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return WAITING_ON_PHONE;
    }

    public final boolean finished(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return Intrinsics.areEqual(status, "done") || Intrinsics.areEqual(status, "failed") || Intrinsics.areEqual(status, CANCELLED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$8$lambda$7(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$11(TaskState taskState, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = ((TaskState.Succeeded) taskState).getUnconfirmed().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$15(RemoteTask remoteTask, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (TaskFile taskFile : remoteTask.getFiles()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", taskFile.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", taskFile.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder, "size", Long.valueOf(taskFile.getSize()));
            String sha256 = taskFile.getSha256();
            if (sha256 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "sha256", sha256);
            }
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$18(RemoteTask remoteTask, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (RemoteSteer remoteSteer : remoteTask.getSteers()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_MESSAGE_ID, remoteSteer.getMessageId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "state", remoteSteer.getState());
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    public final JsonObject describe(final RemoteTask t) {
        Intrinsics.checkNotNullParameter(t, "t");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        final TaskState state = t.getState();
        String strOf = INSTANCE.of(state);
        JsonElementBuildersKt.put(jsonObjectBuilder, "task_id", t.getId());
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, strOf);
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_CONVERSATION, t.getConversation());
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, t.getGoal());
        JsonElementBuildersKt.put(jsonObjectBuilder, "started_at_ms", Long.valueOf(t.getCreatedAtMs()));
        String runId = t.getRunId();
        if (runId != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "run_id", runId);
        }
        if (state instanceof TaskState.Running) {
            TaskState.Running running = (TaskState.Running) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, "step", Integer.valueOf(running.getStep()));
            String narration = running.getNarration();
            if (narration == null && (narration = running.getReason()) == null) {
                narration = running.getNote();
            }
            String str = StringsKt.isBlank(narration) ? null : narration;
            if (str != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_PROGRESS, str);
            }
        } else if (state instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, "waiting_for", held.getReason().getCode());
            String why = held.getReason().getWhy();
            String str2 = StringsKt.isBlank(why) ? null : why;
            if (str2 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_PROGRESS, str2);
            }
            if (held.getReason().getNeedsYou()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
            }
            Unit unit = Unit.INSTANCE;
        } else if (state instanceof TaskState.WaitingInput) {
            TaskState.WaitingInput waitingInput = (TaskState.WaitingInput) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, "question", waitingInput.getPrompt());
            List<String> options = waitingInput.getOptions();
            if (options != null) {
                final List<String> list = options.isEmpty() ? null : options;
                if (list != null) {
                    JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "options", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteStatus$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RemoteStatus.describe$lambda$19$lambda$8$lambda$7(list, (JsonArrayBuilder) obj);
                        }
                    });
                }
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, "Mika is asking a question. Answer this question remotely or on the phone.");
        } else if (state instanceof TaskState.WaitingConfirmation) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "waiting_for", "confirmation");
            JsonElementBuildersKt.put(jsonObjectBuilder, KnowledgeIndex.APP, ((TaskState.WaitingConfirmation) state).getRequest().getApp());
            JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
        } else if (state instanceof TaskState.WaitingTakeover) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "waiting_for", "hand_to_user");
            TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, waitingTakeover.getReason());
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", waitingTakeover.getMessage());
            JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
        } else if (state instanceof TaskState.Succeeded) {
            TaskState.Succeeded succeeded = (TaskState.Succeeded) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_ANSWER, succeeded.getAnswer());
            if (succeeded.getReviewed()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "verified", Boolean.valueOf(succeeded.getVerified()));
            }
            String note = succeeded.getNote();
            if (note != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "verification_note", note);
            }
            if (!succeeded.getUnconfirmed().isEmpty()) {
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "unconfirmed", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteStatus$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RemoteStatus.describe$lambda$19$lambda$11(state, (JsonArrayBuilder) obj);
                    }
                });
            }
            Unit unit2 = Unit.INSTANCE;
        } else if (state instanceof TaskState.Failed) {
            TaskState.Failed failed = (TaskState.Failed) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, failed.getReason());
            String lowerCase = failed.getKind().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            JsonElementBuildersKt.put(jsonObjectBuilder, "failure_kind", lowerCase);
        } else {
            if (state != null && !Intrinsics.areEqual(state, TaskState.Idle.INSTANCE) && !Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Unit unit3 = Unit.INSTANCE;
        }
        if (!t.getFiles().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "files", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteStatus$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteStatus.describe$lambda$19$lambda$15(t, (JsonArrayBuilder) obj);
                }
            });
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "answerable", Boolean.valueOf(state instanceof TaskState.WaitingInput));
        if (!t.getSteers().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "steers", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteStatus$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteStatus.describe$lambda$19$lambda$18(t, (JsonArrayBuilder) obj);
                }
            });
        }
        return jsonObjectBuilder.build();
    }
}
