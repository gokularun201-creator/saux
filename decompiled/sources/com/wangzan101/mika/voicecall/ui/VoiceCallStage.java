package com.wangzan101.mika.voicecall.ui;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage;", "", "Gate", "InCall", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage$Gate;", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage$InCall;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceCallStage {

    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage$Gate;", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage;", "stage", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallGateStage;", "<init>", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallGateStage;)V", "getStage", "()Lcom/wangzan101/mika/voicecall/ui/VoiceCallGateStage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Gate implements VoiceCallStage {
        public static final int $stable = 0;
        private final VoiceCallGateStage stage;

        public static /* synthetic */ Gate copy$default(Gate gate, VoiceCallGateStage voiceCallGateStage, int i, Object obj) {
            if ((i & 1) != 0) {
                voiceCallGateStage = gate.stage;
            }
            return gate.copy(voiceCallGateStage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VoiceCallGateStage getStage() {
            return this.stage;
        }

        public final Gate copy(VoiceCallGateStage stage) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            return new Gate(stage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Gate) && this.stage == ((Gate) other).stage;
        }

        public int hashCode() {
            return this.stage.hashCode();
        }

        public String toString() {
            return "Gate(stage=" + this.stage + ")";
        }

        public Gate(VoiceCallGateStage stage) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            this.stage = stage;
        }

        public final VoiceCallGateStage getStage() {
            return this.stage;
        }
    }

    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage$InCall;", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallStage;", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "<init>", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;)V", "getCall", "()Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InCall implements VoiceCallStage {
        public static final int $stable = 0;
        private final VoiceCallHolder call;

        public static /* synthetic */ InCall copy$default(InCall inCall, VoiceCallHolder voiceCallHolder, int i, Object obj) {
            if ((i & 1) != 0) {
                voiceCallHolder = inCall.call;
            }
            return inCall.copy(voiceCallHolder);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VoiceCallHolder getCall() {
            return this.call;
        }

        public final InCall copy(VoiceCallHolder call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return new InCall(call);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InCall) && Intrinsics.areEqual(this.call, ((InCall) other).call);
        }

        public int hashCode() {
            return this.call.hashCode();
        }

        public String toString() {
            return "InCall(call=" + this.call + ")";
        }

        public InCall(VoiceCallHolder call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
        }

        public final VoiceCallHolder getCall() {
            return this.call;
        }
    }
}
