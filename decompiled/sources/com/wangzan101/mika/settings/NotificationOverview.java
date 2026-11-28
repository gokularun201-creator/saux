package com.wangzan101.mika.settings;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationOverview.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/settings/NotificationOverview;", "", "appAllowed", "", "attention", "Lcom/wangzan101/mika/settings/ChannelRow;", "result", NotificationCompat.CATEGORY_PROGRESS, ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/settings/NotificationSummary;", "<init>", "(ZLcom/wangzan101/mika/settings/ChannelRow;Lcom/wangzan101/mika/settings/ChannelRow;Lcom/wangzan101/mika/settings/ChannelRow;Lcom/wangzan101/mika/settings/NotificationSummary;)V", "getAppAllowed", "()Z", "getAttention", "()Lcom/wangzan101/mika/settings/ChannelRow;", "getResult", "getProgress", "getSummary", "()Lcom/wangzan101/mika/settings/NotificationSummary;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NotificationOverview {
    private final boolean appAllowed;
    private final ChannelRow attention;
    private final ChannelRow progress;
    private final ChannelRow result;
    private final NotificationSummary summary;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ NotificationOverview copy$default(NotificationOverview notificationOverview, boolean z, ChannelRow channelRow, ChannelRow channelRow2, ChannelRow channelRow3, NotificationSummary notificationSummary, int i, Object obj) {
        if ((i & 1) != 0) {
            z = notificationOverview.appAllowed;
        }
        if ((i & 2) != 0) {
            channelRow = notificationOverview.attention;
        }
        ChannelRow channelRow4 = channelRow;
        if ((i & 4) != 0) {
            channelRow2 = notificationOverview.result;
        }
        ChannelRow channelRow5 = channelRow2;
        if ((i & 8) != 0) {
            channelRow3 = notificationOverview.progress;
        }
        ChannelRow channelRow6 = channelRow3;
        if ((i & 16) != 0) {
            notificationSummary = notificationOverview.summary;
        }
        return notificationOverview.copy(z, channelRow4, channelRow5, channelRow6, notificationSummary);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAppAllowed() {
        return this.appAllowed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChannelRow getAttention() {
        return this.attention;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChannelRow getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ChannelRow getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NotificationSummary getSummary() {
        return this.summary;
    }

    public final NotificationOverview copy(boolean appAllowed, ChannelRow attention, ChannelRow result, ChannelRow progress, NotificationSummary summary) {
        Intrinsics.checkNotNullParameter(attention, "attention");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(summary, "summary");
        return new NotificationOverview(appAllowed, attention, result, progress, summary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationOverview)) {
            return false;
        }
        NotificationOverview notificationOverview = (NotificationOverview) other;
        return this.appAllowed == notificationOverview.appAllowed && Intrinsics.areEqual(this.attention, notificationOverview.attention) && Intrinsics.areEqual(this.result, notificationOverview.result) && Intrinsics.areEqual(this.progress, notificationOverview.progress) && Intrinsics.areEqual(this.summary, notificationOverview.summary);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.appAllowed) * 31) + this.attention.hashCode()) * 31) + this.result.hashCode()) * 31) + this.progress.hashCode()) * 31) + this.summary.hashCode();
    }

    public String toString() {
        return "NotificationOverview(appAllowed=" + this.appAllowed + ", attention=" + this.attention + ", result=" + this.result + ", progress=" + this.progress + ", summary=" + this.summary + ")";
    }

    public NotificationOverview(boolean z, ChannelRow attention, ChannelRow result, ChannelRow progress, NotificationSummary summary) {
        Intrinsics.checkNotNullParameter(attention, "attention");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.appAllowed = z;
        this.attention = attention;
        this.result = result;
        this.progress = progress;
        this.summary = summary;
    }

    public final boolean getAppAllowed() {
        return this.appAllowed;
    }

    public final ChannelRow getAttention() {
        return this.attention;
    }

    public final ChannelRow getResult() {
        return this.result;
    }

    public final ChannelRow getProgress() {
        return this.progress;
    }

    public final NotificationSummary getSummary() {
        return this.summary;
    }

    /* JADX INFO: compiled from: NotificationOverview.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tJ\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/settings/NotificationOverview$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/settings/NotificationOverview;", "appAllowed", "", "attention", "", "result", NotificationCompat.CATEGORY_PROGRESS, "(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/wangzan101/mika/settings/NotificationOverview;", "levelOf", "Lcom/wangzan101/mika/settings/ChannelLevel;", "importance", "initialImportance", "id", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private static final ChannelRow of$row(boolean z, String str, Integer num, boolean z2) {
            ChannelLevel channelLevelLevelOf;
            if (z) {
                channelLevelLevelOf = NotificationOverview.INSTANCE.levelOf(num != null ? num.intValue() : NotificationOverview.INSTANCE.initialImportance(str));
            } else {
                channelLevelLevelOf = ChannelLevel.Off;
            }
            return new ChannelRow(str, channelLevelLevelOf, z && z2 && channelLevelLevelOf != ChannelLevel.HeadsUp);
        }

        public final NotificationOverview of(boolean appAllowed, Integer attention, Integer result, Integer progress) {
            NotificationSummary.Normal lowered;
            ChannelRow channelRowOf$row = of$row(appAllowed, TaskService.CHANNEL_ATTENTION, attention, true);
            ChannelRow channelRowOf$row2 = of$row(appAllowed, TaskService.CHANNEL_RESULT, result, true);
            int i = 0;
            ChannelRow channelRowOf$row3 = of$row(appAllowed, TaskService.CHANNEL_PROGRESS, progress, false);
            List listListOf = CollectionsKt.listOf((Object[]) new ChannelRow[]{channelRowOf$row, channelRowOf$row2, channelRowOf$row3});
            if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    if (((ChannelRow) it.next()).getWarn() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (!appAllowed) {
                lowered = NotificationSummary.AllOff.INSTANCE;
            } else if (i > 0) {
                lowered = new NotificationSummary.Lowered(i);
            } else {
                lowered = NotificationSummary.Normal.INSTANCE;
            }
            return new NotificationOverview(appAllowed, channelRowOf$row, channelRowOf$row2, channelRowOf$row3, lowered);
        }

        public final ChannelLevel levelOf(int importance) {
            if (importance == 0) {
                return ChannelLevel.Off;
            }
            if (importance >= 4) {
                return ChannelLevel.HeadsUp;
            }
            return ChannelLevel.Quiet;
        }

        private final int initialImportance(String id) {
            Integer num = TaskService.INSTANCE.getCHANNEL_IMPORTANCE$app_release().get(id);
            if (num != null) {
                return num.intValue();
            }
            return 3;
        }
    }
}
