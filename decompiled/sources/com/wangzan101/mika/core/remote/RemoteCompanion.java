package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RemoteCompanion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\"\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H&¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteCompanion;", "", "conversations", "", "Lcom/wangzan101/mika/core/remote/RemoteConversation;", "limit", "", TaskService.EXTRA_CONVERSATION, "Lcom/wangzan101/mika/core/remote/RemoteConversationPage;", "id", "", MainScreenWatch.KEY_FROM, "running", "Lcom/wangzan101/mika/core/remote/RemoteRunning;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RemoteCompanion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int DEFAULT_LIST = 20;
    public static final int DEFAULT_PAGE = 8;
    public static final int MAX_GOAL = 1000;
    public static final int MAX_LIST = 50;
    public static final int MAX_NOTE = 500;
    public static final int MAX_OUTCOME = 4000;
    public static final int MAX_PAGE = 10;
    public static final int MAX_PROGRESS = 500;
    public static final int MAX_RUNNING = 20;
    public static final int MAX_STEER = 500;
    public static final int MAX_STEERS = 10;
    public static final int MAX_TITLE = 200;
    public static final int MAX_USER_TEXT = 2000;
    public static final int TAIL = -1;

    RemoteConversationPage conversation(String id, int from, int limit);

    List<RemoteConversation> conversations(int limit);

    List<RemoteRunning> running();

    /* JADX INFO: compiled from: RemoteCompanion.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteCompanion$Companion;", "", "<init>", "()V", "DEFAULT_LIST", "", "MAX_LIST", "DEFAULT_PAGE", "MAX_PAGE", "TAIL", "MAX_USER_TEXT", "MAX_OUTCOME", "MAX_NOTE", "MAX_STEER", "MAX_STEERS", "MAX_TITLE", "MAX_GOAL", "MAX_PROGRESS", "MAX_RUNNING", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DEFAULT_LIST = 20;
        public static final int DEFAULT_PAGE = 8;
        public static final int MAX_GOAL = 1000;
        public static final int MAX_LIST = 50;
        public static final int MAX_NOTE = 500;
        public static final int MAX_OUTCOME = 4000;
        public static final int MAX_PAGE = 10;
        public static final int MAX_PROGRESS = 500;
        public static final int MAX_RUNNING = 20;
        public static final int MAX_STEER = 500;
        public static final int MAX_STEERS = 10;
        public static final int MAX_TITLE = 200;
        public static final int MAX_USER_TEXT = 2000;
        public static final int TAIL = -1;

        private Companion() {
        }
    }
}
