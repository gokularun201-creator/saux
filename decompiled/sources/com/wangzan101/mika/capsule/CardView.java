package com.wangzan101.mika.capsule;

import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleCardModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/capsule/CardView;", "", "Detail", "Chat", "Kept", "Lcom/wangzan101/mika/capsule/CardView$Chat;", "Lcom/wangzan101/mika/capsule/CardView$Detail;", "Lcom/wangzan101/mika/capsule/CardView$Kept;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CardView {

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/capsule/CardView$Detail;", "Lcom/wangzan101/mika/capsule/CardView;", "run", "Lcom/wangzan101/mika/capsule/CardRun;", "content", "Lcom/wangzan101/mika/capsule/CardContent;", "<init>", "(Lcom/wangzan101/mika/capsule/CardRun;Lcom/wangzan101/mika/capsule/CardContent;)V", "getRun", "()Lcom/wangzan101/mika/capsule/CardRun;", "getContent", "()Lcom/wangzan101/mika/capsule/CardContent;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Detail implements CardView {
        public static final int $stable = 8;
        private final CardContent content;
        private final CardRun run;

        public static /* synthetic */ Detail copy$default(Detail detail, CardRun cardRun, CardContent cardContent, int i, Object obj) {
            if ((i & 1) != 0) {
                cardRun = detail.run;
            }
            if ((i & 2) != 0) {
                cardContent = detail.content;
            }
            return detail.copy(cardRun, cardContent);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CardRun getRun() {
            return this.run;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardContent getContent() {
            return this.content;
        }

        public final Detail copy(CardRun run, CardContent content) {
            Intrinsics.checkNotNullParameter(run, "run");
            Intrinsics.checkNotNullParameter(content, "content");
            return new Detail(run, content);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) other;
            return Intrinsics.areEqual(this.run, detail.run) && Intrinsics.areEqual(this.content, detail.content);
        }

        public int hashCode() {
            return (this.run.hashCode() * 31) + this.content.hashCode();
        }

        public String toString() {
            return "Detail(run=" + this.run + ", content=" + this.content + ")";
        }

        public Detail(CardRun run, CardContent content) {
            Intrinsics.checkNotNullParameter(run, "run");
            Intrinsics.checkNotNullParameter(content, "content");
            this.run = run;
            this.content = content;
        }

        public final CardContent getContent() {
            return this.content;
        }

        public final CardRun getRun() {
            return this.run;
        }
    }

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JM\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000f¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/capsule/CardView$Chat;", "Lcom/wangzan101/mika/capsule/CardView;", TerminalActivity.EXTRA_CONVERSATION, "", "run", "Lcom/wangzan101/mika/capsule/CardRun;", "content", "Lcom/wangzan101/mika/capsule/CardContent;", TerminalActivity.EXTRA_TITLE, "fresh", "", "current", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/capsule/CardRun;Lcom/wangzan101/mika/capsule/CardContent;Ljava/lang/String;ZZ)V", "getConversationId", "()Ljava/lang/String;", "getRun", "()Lcom/wangzan101/mika/capsule/CardRun;", "getContent", "()Lcom/wangzan101/mika/capsule/CardContent;", "getTitle", "getFresh", "()Z", "getCurrent", "target", "getTarget", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Chat implements CardView {
        public static final int $stable = 8;
        private final CardContent content;
        private final String conversationId;
        private final boolean current;
        private final boolean fresh;
        private final CardRun run;
        private final String title;

        public static /* synthetic */ Chat copy$default(Chat chat, String str, CardRun cardRun, CardContent cardContent, String str2, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chat.conversationId;
            }
            if ((i & 2) != 0) {
                cardRun = chat.run;
            }
            CardRun cardRun2 = cardRun;
            if ((i & 4) != 0) {
                cardContent = chat.content;
            }
            CardContent cardContent2 = cardContent;
            if ((i & 8) != 0) {
                str2 = chat.title;
            }
            String str3 = str2;
            if ((i & 16) != 0) {
                z = chat.fresh;
            }
            boolean z3 = z;
            if ((i & 32) != 0) {
                z2 = chat.current;
            }
            return chat.copy(str, cardRun2, cardContent2, str3, z3, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardRun getRun() {
            return this.run;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CardContent getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getFresh() {
            return this.fresh;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCurrent() {
            return this.current;
        }

        public final Chat copy(String conversationId, CardRun run, CardContent content, String title, boolean fresh, boolean current) {
            return new Chat(conversationId, run, content, title, fresh, current);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chat)) {
                return false;
            }
            Chat chat = (Chat) other;
            return Intrinsics.areEqual(this.conversationId, chat.conversationId) && Intrinsics.areEqual(this.run, chat.run) && Intrinsics.areEqual(this.content, chat.content) && Intrinsics.areEqual(this.title, chat.title) && this.fresh == chat.fresh && this.current == chat.current;
        }

        public int hashCode() {
            String str = this.conversationId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            CardRun cardRun = this.run;
            int iHashCode2 = (iHashCode + (cardRun == null ? 0 : cardRun.hashCode())) * 31;
            CardContent cardContent = this.content;
            int iHashCode3 = (iHashCode2 + (cardContent == null ? 0 : cardContent.hashCode())) * 31;
            String str2 = this.title;
            return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.fresh)) * 31) + Boolean.hashCode(this.current);
        }

        public String toString() {
            return "Chat(conversationId=" + this.conversationId + ", run=" + this.run + ", content=" + this.content + ", title=" + this.title + ", fresh=" + this.fresh + ", current=" + this.current + ")";
        }

        public Chat(String str, CardRun cardRun, CardContent cardContent, String str2, boolean z, boolean z2) {
            this.conversationId = str;
            this.run = cardRun;
            this.content = cardContent;
            this.title = str2;
            this.fresh = z;
            this.current = z2;
        }

        public /* synthetic */ Chat(String str, CardRun cardRun, CardContent cardContent, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : cardRun, (i & 4) != 0 ? null : cardContent, (i & 8) == 0 ? str2 : null, (i & 16) != 0 ? false : z, (i & 32) == 0 ? z2 : false);
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final CardRun getRun() {
            return this.run;
        }

        public final CardContent getContent() {
            return this.content;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getFresh() {
            return this.fresh;
        }

        public final boolean getCurrent() {
            return this.current;
        }

        public final String getTarget() {
            if (this.fresh) {
                return null;
            }
            return this.conversationId;
        }
    }

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/capsule/CardView$Kept;", "Lcom/wangzan101/mika/capsule/CardView;", "page", "Lcom/wangzan101/mika/cap/web/KeptPage;", "<init>", "(Lcom/wangzan101/mika/cap/web/KeptPage;)V", "getPage", "()Lcom/wangzan101/mika/cap/web/KeptPage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Kept implements CardView {
        public static final int $stable = 0;
        private final KeptPage page;

        public static /* synthetic */ Kept copy$default(Kept kept, KeptPage keptPage, int i, Object obj) {
            if ((i & 1) != 0) {
                keptPage = kept.page;
            }
            return kept.copy(keptPage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final KeptPage getPage() {
            return this.page;
        }

        public final Kept copy(KeptPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            return new Kept(page);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Kept) && Intrinsics.areEqual(this.page, ((Kept) other).page);
        }

        public int hashCode() {
            return this.page.hashCode();
        }

        public String toString() {
            return "Kept(page=" + this.page + ")";
        }

        public Kept(KeptPage page) {
            Intrinsics.checkNotNullParameter(page, "page");
            this.page = page;
        }

        public final KeptPage getPage() {
            return this.page;
        }
    }
}
