package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatJump.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatTarget;", "", "Message", "Reply", "Files", "Status", "Call", "Lcom/wangzan101/mika/chat/ui/ChatTarget$Call;", "Lcom/wangzan101/mika/chat/ui/ChatTarget$Files;", "Lcom/wangzan101/mika/chat/ui/ChatTarget$Message;", "Lcom/wangzan101/mika/chat/ui/ChatTarget$Reply;", "Lcom/wangzan101/mika/chat/ui/ChatTarget$Status;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ChatTarget {

    /* JADX INFO: compiled from: ChatJump.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatTarget$Message;", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "turnIndex", "", "steerIndex", "<init>", "(ILjava/lang/Integer;)V", "getTurnIndex", "()I", "getSteerIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ILjava/lang/Integer;)Lcom/wangzan101/mika/chat/ui/ChatTarget$Message;", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Message implements ChatTarget {
        public static final int $stable = 0;
        private final Integer steerIndex;
        private final int turnIndex;

        public static /* synthetic */ Message copy$default(Message message, int i, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = message.turnIndex;
            }
            if ((i2 & 2) != 0) {
                num = message.steerIndex;
            }
            return message.copy(i, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTurnIndex() {
            return this.turnIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getSteerIndex() {
            return this.steerIndex;
        }

        public final Message copy(int turnIndex, Integer steerIndex) {
            return new Message(turnIndex, steerIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return this.turnIndex == message.turnIndex && Intrinsics.areEqual(this.steerIndex, message.steerIndex);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.turnIndex) * 31;
            Integer num = this.steerIndex;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Message(turnIndex=" + this.turnIndex + ", steerIndex=" + this.steerIndex + ")";
        }

        public Message(int i, Integer num) {
            this.turnIndex = i;
            this.steerIndex = num;
        }

        public final Integer getSteerIndex() {
            return this.steerIndex;
        }

        public final int getTurnIndex() {
            return this.turnIndex;
        }
    }

    /* JADX INFO: compiled from: ChatJump.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatTarget$Reply;", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "turnIndex", "", "steerIndex", "interrupted", "", "<init>", "(IIZ)V", "getTurnIndex", "()I", "getSteerIndex", "getInterrupted", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Reply implements ChatTarget {
        public static final int $stable = 0;
        private final boolean interrupted;
        private final int steerIndex;
        private final int turnIndex;

        public static /* synthetic */ Reply copy$default(Reply reply, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = reply.turnIndex;
            }
            if ((i3 & 2) != 0) {
                i2 = reply.steerIndex;
            }
            if ((i3 & 4) != 0) {
                z = reply.interrupted;
            }
            return reply.copy(i, i2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTurnIndex() {
            return this.turnIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSteerIndex() {
            return this.steerIndex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getInterrupted() {
            return this.interrupted;
        }

        public final Reply copy(int turnIndex, int steerIndex, boolean interrupted) {
            return new Reply(turnIndex, steerIndex, interrupted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reply)) {
                return false;
            }
            Reply reply = (Reply) other;
            return this.turnIndex == reply.turnIndex && this.steerIndex == reply.steerIndex && this.interrupted == reply.interrupted;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.turnIndex) * 31) + Integer.hashCode(this.steerIndex)) * 31) + Boolean.hashCode(this.interrupted);
        }

        public String toString() {
            return "Reply(turnIndex=" + this.turnIndex + ", steerIndex=" + this.steerIndex + ", interrupted=" + this.interrupted + ")";
        }

        public Reply(int i, int i2, boolean z) {
            this.turnIndex = i;
            this.steerIndex = i2;
            this.interrupted = z;
        }

        public final boolean getInterrupted() {
            return this.interrupted;
        }

        public final int getSteerIndex() {
            return this.steerIndex;
        }

        public final int getTurnIndex() {
            return this.turnIndex;
        }
    }

    /* JADX INFO: compiled from: ChatJump.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatTarget$Files;", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "turnIndex", "", "<init>", "(I)V", "getTurnIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Files implements ChatTarget {
        public static final int $stable = 0;
        private final int turnIndex;

        public static /* synthetic */ Files copy$default(Files files, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = files.turnIndex;
            }
            return files.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTurnIndex() {
            return this.turnIndex;
        }

        public final Files copy(int turnIndex) {
            return new Files(turnIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Files) && this.turnIndex == ((Files) other).turnIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.turnIndex);
        }

        public String toString() {
            return "Files(turnIndex=" + this.turnIndex + ")";
        }

        public Files(int i) {
            this.turnIndex = i;
        }

        public final int getTurnIndex() {
            return this.turnIndex;
        }
    }

    /* JADX INFO: compiled from: ChatJump.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatTarget$Status;", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "turnIndex", "", "<init>", "(I)V", "getTurnIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Status implements ChatTarget {
        public static final int $stable = 0;
        private final int turnIndex;

        public static /* synthetic */ Status copy$default(Status status, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = status.turnIndex;
            }
            return status.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTurnIndex() {
            return this.turnIndex;
        }

        public final Status copy(int turnIndex) {
            return new Status(turnIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Status) && this.turnIndex == ((Status) other).turnIndex;
        }

        public int hashCode() {
            return Integer.hashCode(this.turnIndex);
        }

        public String toString() {
            return "Status(turnIndex=" + this.turnIndex + ")";
        }

        public Status(int i) {
            this.turnIndex = i;
        }

        public final int getTurnIndex() {
            return this.turnIndex;
        }
    }

    /* JADX INFO: compiled from: ChatJump.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatTarget$Call;", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "callId", "", "<init>", "(Ljava/lang/String;)V", "getCallId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Call implements ChatTarget {
        public static final int $stable = 0;
        private final String callId;

        public static /* synthetic */ Call copy$default(Call call, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = call.callId;
            }
            return call.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCallId() {
            return this.callId;
        }

        public final Call copy(String callId) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            return new Call(callId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Call) && Intrinsics.areEqual(this.callId, ((Call) other).callId);
        }

        public int hashCode() {
            return this.callId.hashCode();
        }

        public String toString() {
            return "Call(callId=" + this.callId + ")";
        }

        public Call(String callId) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            this.callId = callId;
        }

        public final String getCallId() {
            return this.callId;
        }
    }
}
