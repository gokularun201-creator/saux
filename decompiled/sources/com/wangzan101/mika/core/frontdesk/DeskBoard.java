package com.wangzan101.mika.core.frontdesk;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DeskBoard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0002¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskBoard;", "", "<init>", "()V", "render", "", "views", "", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", NotificationCompat.CATEGORY_PROGRESS, "view", "word", "phase", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPhase;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskBoard {
    public static final DeskBoard INSTANCE = new DeskBoard();

    /* JADX INFO: compiled from: DeskBoard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeskTaskPhase.values().length];
            try {
                iArr[DeskTaskPhase.Queued.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeskTaskPhase.Running.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeskTaskPhase.NeedsYou.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeskTaskPhase.Done.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DeskTaskPhase.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DeskTaskPhase.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DeskBoard() {
    }

    public final String render(List<DeskTaskView> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.isEmpty()) {
            views = null;
        }
        if (views != null) {
            return CollectionsKt.joinToString$default(views, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskBoard$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeskBoard.render$lambda$2((DeskTaskView) obj);
                }
            }, 30, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$2(DeskTaskView view) {
        String strWord;
        Intrinsics.checkNotNullParameter(view, "view");
        if (WhenMappings.$EnumSwitchMapping$0[view.getState().ordinal()] == 1) {
            Integer position = view.getPosition();
            if (position == null || (strWord = "queued (position " + position.intValue() + ")") == null) {
                strWord = "queued";
            }
        } else {
            strWord = INSTANCE.word(view.getState());
        }
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{"- task_id " + view.getTaskId(), view.getTitle(), strWord, INSTANCE.progress(view)}), " · ", null, null, 0, null, null, 62, null);
    }

    private final String progress(DeskTaskView view) {
        String strJoinToString$default;
        int i = WhenMappings.$EnumSwitchMapping$0[view.getState().ordinal()];
        if (i == 2 || i == 3) {
            List<String> recent = view.getRecent();
            if (recent.isEmpty()) {
                recent = null;
            }
            return (recent == null || (strJoinToString$default = CollectionsKt.joinToString$default(recent, " → ", null, null, 0, null, null, 62, null)) == null) ? view.getLine() : strJoinToString$default;
        }
        return view.getLine();
    }

    private final String word(DeskTaskPhase phase) {
        switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
            case 1:
                return "queued";
            case 2:
                return "running";
            case 3:
                return "needs_you";
            case 4:
                return "done";
            case 5:
                return "failed";
            case 6:
                return RemoteStatus.CANCELLED;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
