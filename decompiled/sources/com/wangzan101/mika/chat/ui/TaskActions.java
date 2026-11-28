package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J*\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010$\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/chat/ui/TaskActions;", "", RootControl.KEY_START, "", TaskService.EXTRA_GOAL, "", TerminalActivity.EXTRA_CONVERSATION, "steer", "messageId", "text", "enqueueFollowUp", "", "startIfIdle", "cancelFollowUp", "drainFollowUps", "withdrawSteer", "cancel", "resume", "takeOver", "handBack", "finishedMyself", "skip", TaskService.EXTRA_ANSWER, "approve", "key", "", "decline", "show", "cancelIn", "resumeIn", "takeOverIn", "handBackIn", "finishedMyselfIn", "skipIn", "answerIn", "approveIn", "declineIn", "togglePipSoundIn", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TaskActions {
    void answer(String text);

    void answerIn(String conversationId, String text);

    void approve(int key);

    void approveIn(String conversationId, int key);

    void cancel();

    boolean cancelFollowUp(String conversationId, String messageId);

    void cancelIn(String conversationId);

    void decline(int key);

    void declineIn(String conversationId, int key);

    void drainFollowUps(String conversationId);

    boolean enqueueFollowUp(String conversationId, String messageId, String text, boolean startIfIdle);

    void finishedMyself();

    void finishedMyselfIn(String conversationId);

    void handBack();

    void handBackIn(String conversationId);

    void resume();

    void resumeIn(String conversationId);

    void show(String conversationId);

    void skip();

    void skipIn(String conversationId);

    void start(String goal, String conversationId);

    void steer(String conversationId, String messageId, String text);

    void takeOver();

    void takeOverIn(String conversationId);

    void togglePipSoundIn(String conversationId);

    boolean withdrawSteer(String conversationId, String messageId);

    /* JADX INFO: compiled from: ChatActions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean cancelFollowUp(TaskActions taskActions, String conversationId, String messageId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            return false;
        }

        public static void drainFollowUps(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        }

        public static void show(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        }

        public static void togglePipSoundIn(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        }

        public static boolean withdrawSteer(TaskActions taskActions, String conversationId, String messageId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            return false;
        }

        public static void steer(TaskActions taskActions, String conversationId, String messageId, String text) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            taskActions.start(text, conversationId);
        }

        public static /* synthetic */ boolean enqueueFollowUp$default(TaskActions taskActions, String str, String str2, String str3, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enqueueFollowUp");
            }
            if ((i & 8) != 0) {
                z = true;
            }
            return taskActions.enqueueFollowUp(str, str2, str3, z);
        }

        public static boolean enqueueFollowUp(TaskActions taskActions, String conversationId, String messageId, String text, boolean z) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            taskActions.start(text, conversationId);
            return true;
        }

        public static void cancelIn(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.cancel();
        }

        public static void resumeIn(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.resume();
        }

        public static void takeOverIn(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.takeOver();
        }

        public static void handBackIn(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.handBack();
        }

        public static void finishedMyselfIn(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.finishedMyself();
        }

        public static void skipIn(TaskActions taskActions, String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.skip();
        }

        public static void answerIn(TaskActions taskActions, String conversationId, String text) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(text, "text");
            taskActions.answer(text);
        }

        public static void approveIn(TaskActions taskActions, String conversationId, int i) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.approve(i);
        }

        public static void declineIn(TaskActions taskActions, String conversationId, int i) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            taskActions.decline(i);
        }
    }
}
