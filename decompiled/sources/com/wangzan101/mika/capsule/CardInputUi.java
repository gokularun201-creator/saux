package com.wangzan101.mika.capsule;

import com.wangzan101.mika.chat.ui.FollowUpMode;
import com.wangzan101.mika.voice.HoldToTalk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: CapsuleCardContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0016\u001a\u00020\u0000J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0005J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J3\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/capsule/CardInputUi;", "", AbstractCircuitBreaker.PROPERTY_NAME, "", "draft", "", "screen", "Lcom/wangzan101/mika/capsule/PendingScreen;", "followUpMode", "Lcom/wangzan101/mika/chat/ui/FollowUpMode;", "<init>", "(ZLjava/lang/String;Lcom/wangzan101/mika/capsule/PendingScreen;Lcom/wangzan101/mika/chat/ui/FollowUpMode;)V", "getOpen", "()Z", "getDraft", "()Ljava/lang/String;", "getScreen", "()Lcom/wangzan101/mika/capsule/PendingScreen;", "getFollowUpMode", "()Lcom/wangzan101/mika/chat/ui/FollowUpMode;", "canSend", "getCanSend", "collapsed", "withSpoken", "text", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CardInputUi {
    public static final int $stable = 8;
    private final String draft;
    private final FollowUpMode followUpMode;
    private final boolean open;
    private final PendingScreen screen;

    public CardInputUi() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ CardInputUi copy$default(CardInputUi cardInputUi, boolean z, String str, PendingScreen pendingScreen, FollowUpMode followUpMode, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cardInputUi.open;
        }
        if ((i & 2) != 0) {
            str = cardInputUi.draft;
        }
        if ((i & 4) != 0) {
            pendingScreen = cardInputUi.screen;
        }
        if ((i & 8) != 0) {
            followUpMode = cardInputUi.followUpMode;
        }
        return cardInputUi.copy(z, str, pendingScreen, followUpMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDraft() {
        return this.draft;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PendingScreen getScreen() {
        return this.screen;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FollowUpMode getFollowUpMode() {
        return this.followUpMode;
    }

    public final CardInputUi copy(boolean open, String draft, PendingScreen screen, FollowUpMode followUpMode) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(followUpMode, "followUpMode");
        return new CardInputUi(open, draft, screen, followUpMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardInputUi)) {
            return false;
        }
        CardInputUi cardInputUi = (CardInputUi) other;
        return this.open == cardInputUi.open && Intrinsics.areEqual(this.draft, cardInputUi.draft) && Intrinsics.areEqual(this.screen, cardInputUi.screen) && this.followUpMode == cardInputUi.followUpMode;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.open) * 31) + this.draft.hashCode()) * 31;
        PendingScreen pendingScreen = this.screen;
        return ((iHashCode + (pendingScreen == null ? 0 : pendingScreen.hashCode())) * 31) + this.followUpMode.hashCode();
    }

    public String toString() {
        return "CardInputUi(open=" + this.open + ", draft=" + this.draft + ", screen=" + this.screen + ", followUpMode=" + this.followUpMode + ")";
    }

    public CardInputUi(boolean z, String draft, PendingScreen pendingScreen, FollowUpMode followUpMode) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(followUpMode, "followUpMode");
        this.open = z;
        this.draft = draft;
        this.screen = pendingScreen;
        this.followUpMode = followUpMode;
    }

    public /* synthetic */ CardInputUi(boolean z, String str, PendingScreen pendingScreen, FollowUpMode followUpMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : pendingScreen, (i & 8) != 0 ? FollowUpMode.Steer : followUpMode);
    }

    public final String getDraft() {
        return this.draft;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final PendingScreen getScreen() {
        return this.screen;
    }

    public final FollowUpMode getFollowUpMode() {
        return this.followUpMode;
    }

    public final boolean getCanSend() {
        return (StringsKt.isBlank(this.draft) && this.screen == null) ? false : true;
    }

    public final CardInputUi collapsed() {
        return new CardInputUi(false, this.draft, null, null, 13, null);
    }

    public final CardInputUi withSpoken(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return copy$default(this, false, HoldToTalk.INSTANCE.join(this.draft, text), null, null, 13, null);
    }
}
