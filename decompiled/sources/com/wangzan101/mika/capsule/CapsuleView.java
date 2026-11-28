package com.wangzan101.mika.capsule;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleView;", "", "Hidden", "Shown", "Lcom/wangzan101/mika/capsule/CapsuleView$Hidden;", "Lcom/wangzan101/mika/capsule/CapsuleView$Shown;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CapsuleView {

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleView$Hidden;", "Lcom/wangzan101/mika/capsule/CapsuleView;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Hidden implements CapsuleView {
        public static final int $stable = 0;
        public static final Hidden INSTANCE = new Hidden();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hidden)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -270733168;
        }

        public String toString() {
            return "Hidden";
        }

        private Hidden() {
        }
    }

    /* JADX INFO: compiled from: CapsuleModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\u0013\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\bHÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleView$Shown;", "Lcom/wangzan101/mika/capsule/CapsuleView;", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "text", "", "detail", "count", "", "needCount", "runKey", TerminalActivity.EXTRA_CONVERSATION, "pill", "", "widthEpoch", "<init>", "(Lcom/wangzan101/mika/capsule/CapsuleKind;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ZI)V", "getKind", "()Lcom/wangzan101/mika/capsule/CapsuleKind;", "getText", "()Ljava/lang/String;", "getDetail", "getCount", "()I", "getNeedCount", "getRunKey", "getConversationId", "getPill", "()Z", "getWidthEpoch", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Shown implements CapsuleView {
        public static final int $stable = 0;
        private final String conversationId;
        private final int count;
        private final String detail;
        private final CapsuleKind kind;
        private final int needCount;
        private final boolean pill;
        private final String runKey;
        private final String text;
        private final int widthEpoch;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CapsuleKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getNeedCount() {
            return this.needCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRunKey() {
            return this.runKey;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getPill() {
            return this.pill;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getWidthEpoch() {
            return this.widthEpoch;
        }

        public final Shown copy(CapsuleKind kind, String text, String detail, int count, int needCount, String runKey, String conversationId, boolean pill, int widthEpoch) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Shown(kind, text, detail, count, needCount, runKey, conversationId, pill, widthEpoch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Shown)) {
                return false;
            }
            Shown shown = (Shown) other;
            return this.kind == shown.kind && Intrinsics.areEqual(this.text, shown.text) && Intrinsics.areEqual(this.detail, shown.detail) && this.count == shown.count && this.needCount == shown.needCount && Intrinsics.areEqual(this.runKey, shown.runKey) && Intrinsics.areEqual(this.conversationId, shown.conversationId) && this.pill == shown.pill && this.widthEpoch == shown.widthEpoch;
        }

        public int hashCode() {
            int iHashCode = ((this.kind.hashCode() * 31) + this.text.hashCode()) * 31;
            String str = this.detail;
            int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.needCount)) * 31;
            String str2 = this.runKey;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.conversationId;
            return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.pill)) * 31) + Integer.hashCode(this.widthEpoch);
        }

        public String toString() {
            return "Shown(kind=" + this.kind + ", text=" + this.text + ", detail=" + this.detail + ", count=" + this.count + ", needCount=" + this.needCount + ", runKey=" + this.runKey + ", conversationId=" + this.conversationId + ", pill=" + this.pill + ", widthEpoch=" + this.widthEpoch + ")";
        }

        public Shown(CapsuleKind kind, String text, String str, int i, int i2, String str2, String str3, boolean z, int i3) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.kind = kind;
            this.text = text;
            this.detail = str;
            this.count = i;
            this.needCount = i2;
            this.runKey = str2;
            this.conversationId = str3;
            this.pill = z;
            this.widthEpoch = i3;
        }

        public /* synthetic */ Shown(CapsuleKind capsuleKind, String str, String str2, int i, int i2, String str3, String str4, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(capsuleKind, str, (i4 & 4) != 0 ? null : str2, (i4 & 8) != 0 ? 0 : i, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? null : str4, (i4 & 128) != 0 ? false : z, (i4 & 256) != 0 ? 0 : i3);
        }

        public final CapsuleKind getKind() {
            return this.kind;
        }

        public final String getText() {
            return this.text;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getNeedCount() {
            return this.needCount;
        }

        public final String getRunKey() {
            return this.runKey;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final boolean getPill() {
            return this.pill;
        }

        public final int getWidthEpoch() {
            return this.widthEpoch;
        }
    }
}
