package com.wangzan101.mika.chat.ui;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.chat.ConversationCall;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatCallMarks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/CallMark;", "", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/chat/ConversationCall;", "getCall", "()Lcom/wangzan101/mika/chat/ConversationCall;", "Start", "End", "Silent", "Lcom/wangzan101/mika/chat/ui/CallMark$End;", "Lcom/wangzan101/mika/chat/ui/CallMark$Silent;", "Lcom/wangzan101/mika/chat/ui/CallMark$Start;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CallMark {
    ConversationCall getCall();

    /* JADX INFO: compiled from: ChatCallMarks.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/ui/CallMark$Start;", "Lcom/wangzan101/mika/chat/ui/CallMark;", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/chat/ConversationCall;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationCall;)V", "getCall", "()Lcom/wangzan101/mika/chat/ConversationCall;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Start implements CallMark {
        public static final int $stable = 0;
        private final ConversationCall call;

        public static /* synthetic */ Start copy$default(Start start, ConversationCall conversationCall, int i, Object obj) {
            if ((i & 1) != 0) {
                conversationCall = start.call;
            }
            return start.copy(conversationCall);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConversationCall getCall() {
            return this.call;
        }

        public final Start copy(ConversationCall call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return new Start(call);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Start) && Intrinsics.areEqual(this.call, ((Start) other).call);
        }

        public int hashCode() {
            return this.call.hashCode();
        }

        public String toString() {
            return "Start(call=" + this.call + ")";
        }

        public Start(ConversationCall call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
        }

        @Override // com.wangzan101.mika.chat.ui.CallMark
        public ConversationCall getCall() {
            return this.call;
        }
    }

    /* JADX INFO: compiled from: ChatCallMarks.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/ui/CallMark$End;", "Lcom/wangzan101/mika/chat/ui/CallMark;", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/chat/ConversationCall;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationCall;)V", "getCall", "()Lcom/wangzan101/mika/chat/ConversationCall;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class End implements CallMark {
        public static final int $stable = 0;
        private final ConversationCall call;

        public static /* synthetic */ End copy$default(End end, ConversationCall conversationCall, int i, Object obj) {
            if ((i & 1) != 0) {
                conversationCall = end.call;
            }
            return end.copy(conversationCall);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConversationCall getCall() {
            return this.call;
        }

        public final End copy(ConversationCall call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return new End(call);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof End) && Intrinsics.areEqual(this.call, ((End) other).call);
        }

        public int hashCode() {
            return this.call.hashCode();
        }

        public String toString() {
            return "End(call=" + this.call + ")";
        }

        public End(ConversationCall call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
        }

        @Override // com.wangzan101.mika.chat.ui.CallMark
        public ConversationCall getCall() {
            return this.call;
        }
    }

    /* JADX INFO: compiled from: ChatCallMarks.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/chat/ui/CallMark$Silent;", "Lcom/wangzan101/mika/chat/ui/CallMark;", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/chat/ConversationCall;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationCall;)V", "getCall", "()Lcom/wangzan101/mika/chat/ConversationCall;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Silent implements CallMark {
        public static final int $stable = 0;
        private final ConversationCall call;

        public static /* synthetic */ Silent copy$default(Silent silent, ConversationCall conversationCall, int i, Object obj) {
            if ((i & 1) != 0) {
                conversationCall = silent.call;
            }
            return silent.copy(conversationCall);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConversationCall getCall() {
            return this.call;
        }

        public final Silent copy(ConversationCall call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return new Silent(call);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Silent) && Intrinsics.areEqual(this.call, ((Silent) other).call);
        }

        public int hashCode() {
            return this.call.hashCode();
        }

        public String toString() {
            return "Silent(call=" + this.call + ")";
        }

        public Silent(ConversationCall call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
        }

        @Override // com.wangzan101.mika.chat.ui.CallMark
        public ConversationCall getCall() {
            return this.call;
        }
    }
}
