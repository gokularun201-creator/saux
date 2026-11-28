package com.wangzan101.mika.capsule;

import com.wangzan101.mika.chat.ui.FollowUpMode;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleCardContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\b\u0010\u0016\u001a\u00020\u0003H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0013H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016J\b\u0010\u001e\u001a\u00020\u0003H\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016J\b\u0010$\u001a\u00020\u0003H\u0016J\b\u0010%\u001a\u00020\u0003H\u0016¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/capsule/CardActions;", "", "collapse", "", "stop", "runKey", "", "takeOver", "resume", TaskService.EXTRA_ANSWER, "text", "approve", "requestKey", "", "decline", "openMika", TerminalActivity.EXTRA_CONVERSATION, "zoom", "on", "", "openInput", "draft", "send", "freshChat", "fresh", "loadEarlier", "captureScreen", "dropScreen", "closeKeptPage", "hideCapsule", "teach", "voiceChat", "setFollowUpMode", "mode", "Lcom/wangzan101/mika/chat/ui/FollowUpMode;", "askQuit", "cancelQuit", "quit", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CardActions {

    /* JADX INFO: compiled from: CapsuleCardContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void askQuit(CardActions cardActions) {
        }

        public static void cancelQuit(CardActions cardActions) {
        }

        public static void closeKeptPage(CardActions cardActions) {
        }

        public static void hideCapsule(CardActions cardActions) {
        }

        public static void quit(CardActions cardActions) {
        }

        public static void setFollowUpMode(CardActions cardActions, FollowUpMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
        }

        public static void teach(CardActions cardActions) {
        }

        public static void voiceChat(CardActions cardActions) {
        }
    }

    void answer(String runKey, String text);

    void approve(String runKey, int requestKey);

    void askQuit();

    void cancelQuit();

    void captureScreen();

    void closeKeptPage();

    void collapse();

    void decline(String runKey, int requestKey);

    void draft(String text);

    void dropScreen();

    void freshChat(boolean fresh);

    void hideCapsule();

    void loadEarlier();

    void openInput();

    void openMika(String conversationId);

    void quit();

    void resume(String runKey);

    void send();

    void setFollowUpMode(FollowUpMode mode);

    void stop(String runKey);

    void takeOver(String runKey);

    void teach();

    void voiceChat();

    void zoom(boolean on);
}
