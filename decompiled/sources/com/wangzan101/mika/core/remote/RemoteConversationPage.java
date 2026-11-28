package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteCompanion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteConversationPage;", "", "id", "", TerminalActivity.EXTRA_TITLE, "total", "", MainScreenWatch.KEY_FROM, "turns", "", "Lcom/wangzan101/mika/core/remote/RemoteTurn;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getTotal", "()I", "getFrom", "getTurns", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteConversationPage {
    private final int from;
    private final String id;
    private final String title;
    private final int total;
    private final List<RemoteTurn> turns;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteConversationPage copy$default(RemoteConversationPage remoteConversationPage, String str, String str2, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = remoteConversationPage.id;
        }
        if ((i3 & 2) != 0) {
            str2 = remoteConversationPage.title;
        }
        String str3 = str2;
        if ((i3 & 4) != 0) {
            i = remoteConversationPage.total;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = remoteConversationPage.from;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            list = remoteConversationPage.turns;
        }
        return remoteConversationPage.copy(str, str3, i4, i5, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFrom() {
        return this.from;
    }

    public final List<RemoteTurn> component5() {
        return this.turns;
    }

    public final RemoteConversationPage copy(String id, String title, int total, int from, List<RemoteTurn> turns) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(turns, "turns");
        return new RemoteConversationPage(id, title, total, from, turns);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteConversationPage)) {
            return false;
        }
        RemoteConversationPage remoteConversationPage = (RemoteConversationPage) other;
        return Intrinsics.areEqual(this.id, remoteConversationPage.id) && Intrinsics.areEqual(this.title, remoteConversationPage.title) && this.total == remoteConversationPage.total && this.from == remoteConversationPage.from && Intrinsics.areEqual(this.turns, remoteConversationPage.turns);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.from)) * 31) + this.turns.hashCode();
    }

    public String toString() {
        return "RemoteConversationPage(id=" + this.id + ", title=" + this.title + ", total=" + this.total + ", from=" + this.from + ", turns=" + this.turns + ")";
    }

    public RemoteConversationPage(String id, String title, int i, int i2, List<RemoteTurn> turns) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(turns, "turns");
        this.id = id;
        this.title = title;
        this.total = i;
        this.from = i2;
        this.turns = turns;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getFrom() {
        return this.from;
    }

    public final List<RemoteTurn> getTurns() {
        return this.turns;
    }
}
