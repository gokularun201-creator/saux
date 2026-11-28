package com.wangzan101.mika.calls;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: VolcRealtimeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0082\u0001\u000f\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "", "Audio", "UserSpeaking", "UserTranscript", "UserSpeechEnded", "InputAudioCommitted", "UserTranscriptionEmpty", "UserTranscriptionFailed", "AssistantAudioStarted", "AssistantAudioEnded", "AssistantInterrupted", "AssistantTranscript", "AssistantTextEnded", "FunctionCall", "Failed", "Closed", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantAudioEnded;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantAudioStarted;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantInterrupted;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantTextEnded;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantTranscript;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$Audio;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$Closed;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$Failed;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$FunctionCall;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$InputAudioCommitted;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserSpeaking;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserSpeechEnded;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscript;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscriptionEmpty;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscriptionFailed;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VolcRealtimeEvent {

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$Audio;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "pcm", "", "itemId", "", "contentIndex", "", "<init>", "([BLjava/lang/String;I)V", "getPcm", "()[B", "getItemId", "()Ljava/lang/String;", "getContentIndex", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Audio implements VolcRealtimeEvent {
        public static final int $stable = 8;
        private final int contentIndex;
        private final String itemId;
        private final byte[] pcm;

        public static /* synthetic */ Audio copy$default(Audio audio, byte[] bArr, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bArr = audio.pcm;
            }
            if ((i2 & 2) != 0) {
                str = audio.itemId;
            }
            if ((i2 & 4) != 0) {
                i = audio.contentIndex;
            }
            return audio.copy(bArr, str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getPcm() {
            return this.pcm;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getContentIndex() {
            return this.contentIndex;
        }

        public final Audio copy(byte[] pcm, String itemId, int contentIndex) {
            Intrinsics.checkNotNullParameter(pcm, "pcm");
            return new Audio(pcm, itemId, contentIndex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Audio)) {
                return false;
            }
            Audio audio = (Audio) other;
            return Intrinsics.areEqual(this.pcm, audio.pcm) && Intrinsics.areEqual(this.itemId, audio.itemId) && this.contentIndex == audio.contentIndex;
        }

        public int hashCode() {
            int iHashCode = Arrays.hashCode(this.pcm) * 31;
            String str = this.itemId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.contentIndex);
        }

        public String toString() {
            return "Audio(pcm=" + Arrays.toString(this.pcm) + ", itemId=" + this.itemId + ", contentIndex=" + this.contentIndex + ")";
        }

        public Audio(byte[] pcm, String str, int i) {
            Intrinsics.checkNotNullParameter(pcm, "pcm");
            this.pcm = pcm;
            this.itemId = str;
            this.contentIndex = i;
        }

        public /* synthetic */ Audio(byte[] bArr, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 0 : i);
        }

        public final int getContentIndex() {
            return this.contentIndex;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final byte[] getPcm() {
            return this.pcm;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserSpeaking;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserSpeaking implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final UserSpeaking INSTANCE = new UserSpeaking();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserSpeaking)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -177081364;
        }

        public String toString() {
            return "UserSpeaking";
        }

        private UserSpeaking() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscript;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "text", "", "isFinal", "", "isCompleteFinal", "isCurrentTurn", "hasUnresolvedPriorTurn", "<init>", "(Ljava/lang/String;ZZZZ)V", "getText", "()Ljava/lang/String;", "()Z", "getHasUnresolvedPriorTurn", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserTranscript implements VolcRealtimeEvent {
        public static final int $stable = 0;
        private final boolean hasUnresolvedPriorTurn;
        private final boolean isCompleteFinal;
        private final boolean isCurrentTurn;
        private final boolean isFinal;
        private final String text;

        public static /* synthetic */ UserTranscript copy$default(UserTranscript userTranscript, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userTranscript.text;
            }
            if ((i & 2) != 0) {
                z = userTranscript.isFinal;
            }
            boolean z5 = z;
            if ((i & 4) != 0) {
                z2 = userTranscript.isCompleteFinal;
            }
            boolean z6 = z2;
            if ((i & 8) != 0) {
                z3 = userTranscript.isCurrentTurn;
            }
            boolean z7 = z3;
            if ((i & 16) != 0) {
                z4 = userTranscript.hasUnresolvedPriorTurn;
            }
            return userTranscript.copy(str, z5, z6, z7, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsFinal() {
            return this.isFinal;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsCompleteFinal() {
            return this.isCompleteFinal;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsCurrentTurn() {
            return this.isCurrentTurn;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getHasUnresolvedPriorTurn() {
            return this.hasUnresolvedPriorTurn;
        }

        public final UserTranscript copy(String text, boolean isFinal, boolean isCompleteFinal, boolean isCurrentTurn, boolean hasUnresolvedPriorTurn) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new UserTranscript(text, isFinal, isCompleteFinal, isCurrentTurn, hasUnresolvedPriorTurn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserTranscript)) {
                return false;
            }
            UserTranscript userTranscript = (UserTranscript) other;
            return Intrinsics.areEqual(this.text, userTranscript.text) && this.isFinal == userTranscript.isFinal && this.isCompleteFinal == userTranscript.isCompleteFinal && this.isCurrentTurn == userTranscript.isCurrentTurn && this.hasUnresolvedPriorTurn == userTranscript.hasUnresolvedPriorTurn;
        }

        public int hashCode() {
            return (((((((this.text.hashCode() * 31) + Boolean.hashCode(this.isFinal)) * 31) + Boolean.hashCode(this.isCompleteFinal)) * 31) + Boolean.hashCode(this.isCurrentTurn)) * 31) + Boolean.hashCode(this.hasUnresolvedPriorTurn);
        }

        public String toString() {
            return "UserTranscript(text=" + this.text + ", isFinal=" + this.isFinal + ", isCompleteFinal=" + this.isCompleteFinal + ", isCurrentTurn=" + this.isCurrentTurn + ", hasUnresolvedPriorTurn=" + this.hasUnresolvedPriorTurn + ")";
        }

        public UserTranscript(String text, boolean z, boolean z2, boolean z3, boolean z4) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.isFinal = z;
            this.isCompleteFinal = z2;
            this.isCurrentTurn = z3;
            this.hasUnresolvedPriorTurn = z4;
        }

        public /* synthetic */ UserTranscript(String str, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? z : z2, (i & 8) != 0 ? true : z3, (i & 16) != 0 ? false : z4);
        }

        public final String getText() {
            return this.text;
        }

        public final boolean isFinal() {
            return this.isFinal;
        }

        public final boolean isCompleteFinal() {
            return this.isCompleteFinal;
        }

        public final boolean isCurrentTurn() {
            return this.isCurrentTurn;
        }

        public final boolean getHasUnresolvedPriorTurn() {
            return this.hasUnresolvedPriorTurn;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserSpeechEnded;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserSpeechEnded implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final UserSpeechEnded INSTANCE = new UserSpeechEnded();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserSpeechEnded)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1406049188;
        }

        public String toString() {
            return "UserSpeechEnded";
        }

        private UserSpeechEnded() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$InputAudioCommitted;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InputAudioCommitted implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final InputAudioCommitted INSTANCE = new InputAudioCommitted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputAudioCommitted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1507996321;
        }

        public String toString() {
            return "InputAudioCommitted";
        }

        private InputAudioCommitted() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscriptionEmpty;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserTranscriptionEmpty implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final UserTranscriptionEmpty INSTANCE = new UserTranscriptionEmpty();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserTranscriptionEmpty)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2129212919;
        }

        public String toString() {
            return "UserTranscriptionEmpty";
        }

        private UserTranscriptionEmpty() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscriptionFailed;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserTranscriptionFailed implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final UserTranscriptionFailed INSTANCE = new UserTranscriptionFailed();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserTranscriptionFailed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1598421203;
        }

        public String toString() {
            return "UserTranscriptionFailed";
        }

        private UserTranscriptionFailed() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantAudioStarted;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantAudioStarted implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final AssistantAudioStarted INSTANCE = new AssistantAudioStarted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantAudioStarted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1150320456;
        }

        public String toString() {
            return "AssistantAudioStarted";
        }

        private AssistantAudioStarted() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantAudioEnded;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantAudioEnded implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final AssistantAudioEnded INSTANCE = new AssistantAudioEnded();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantAudioEnded)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -336089935;
        }

        public String toString() {
            return "AssistantAudioEnded";
        }

        private AssistantAudioEnded() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantInterrupted;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantInterrupted implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final AssistantInterrupted INSTANCE = new AssistantInterrupted();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantInterrupted)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 482917301;
        }

        public String toString() {
            return "AssistantInterrupted";
        }

        private AssistantInterrupted() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantTranscript;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "delta", "", "<init>", "(Ljava/lang/String;)V", "getDelta", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantTranscript implements VolcRealtimeEvent {
        public static final int $stable = 0;
        private final String delta;

        public static /* synthetic */ AssistantTranscript copy$default(AssistantTranscript assistantTranscript, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = assistantTranscript.delta;
            }
            return assistantTranscript.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDelta() {
            return this.delta;
        }

        public final AssistantTranscript copy(String delta) {
            Intrinsics.checkNotNullParameter(delta, "delta");
            return new AssistantTranscript(delta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssistantTranscript) && Intrinsics.areEqual(this.delta, ((AssistantTranscript) other).delta);
        }

        public int hashCode() {
            return this.delta.hashCode();
        }

        public String toString() {
            return "AssistantTranscript(delta=" + this.delta + ")";
        }

        public AssistantTranscript(String delta) {
            Intrinsics.checkNotNullParameter(delta, "delta");
            this.delta = delta;
        }

        public final String getDelta() {
            return this.delta;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$AssistantTextEnded;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AssistantTextEnded implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final AssistantTextEnded INSTANCE = new AssistantTextEnded();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssistantTextEnded)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -151971904;
        }

        public String toString() {
            return "AssistantTextEnded";
        }

        private AssistantTextEnded() {
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$FunctionCall;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "callId", "", "name", "arguments", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getCallId", "()Ljava/lang/String;", "getName", "getArguments", "()Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FunctionCall implements VolcRealtimeEvent {
        public static final int $stable = 8;
        private final JsonObject arguments;
        private final String callId;
        private final String name;

        public static /* synthetic */ FunctionCall copy$default(FunctionCall functionCall, String str, String str2, JsonObject jsonObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = functionCall.callId;
            }
            if ((i & 2) != 0) {
                str2 = functionCall.name;
            }
            if ((i & 4) != 0) {
                jsonObject = functionCall.arguments;
            }
            return functionCall.copy(str, str2, jsonObject);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCallId() {
            return this.callId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonObject getArguments() {
            return this.arguments;
        }

        public final FunctionCall copy(String callId, String name, JsonObject arguments) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            return new FunctionCall(callId, name, arguments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FunctionCall)) {
                return false;
            }
            FunctionCall functionCall = (FunctionCall) other;
            return Intrinsics.areEqual(this.callId, functionCall.callId) && Intrinsics.areEqual(this.name, functionCall.name) && Intrinsics.areEqual(this.arguments, functionCall.arguments);
        }

        public int hashCode() {
            return (((this.callId.hashCode() * 31) + this.name.hashCode()) * 31) + this.arguments.hashCode();
        }

        public String toString() {
            return "FunctionCall(callId=" + this.callId + ", name=" + this.name + ", arguments=" + this.arguments + ")";
        }

        public FunctionCall(String callId, String name, JsonObject arguments) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(arguments, "arguments");
            this.callId = callId;
            this.name = name;
            this.arguments = arguments;
        }

        public final JsonObject getArguments() {
            return this.arguments;
        }

        public final String getCallId() {
            return this.callId;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$Failed;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "error", "Lcom/wangzan101/mika/calls/VolcRealtimeException;", "<init>", "(Lcom/wangzan101/mika/calls/VolcRealtimeException;)V", "getError", "()Lcom/wangzan101/mika/calls/VolcRealtimeException;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements VolcRealtimeEvent {
        public static final int $stable = 8;
        private final VolcRealtimeException error;

        public static /* synthetic */ Failed copy$default(Failed failed, VolcRealtimeException volcRealtimeException, int i, Object obj) {
            if ((i & 1) != 0) {
                volcRealtimeException = failed.error;
            }
            return failed.copy(volcRealtimeException);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VolcRealtimeException getError() {
            return this.error;
        }

        public final Failed copy(VolcRealtimeException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }

        public Failed(VolcRealtimeException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final VolcRealtimeException getError() {
            return this.error;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeEvent$Closed;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Closed implements VolcRealtimeEvent {
        public static final int $stable = 0;
        public static final Closed INSTANCE = new Closed();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Closed)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -225834403;
        }

        public String toString() {
            return "Closed";
        }

        private Closed() {
        }
    }
}
