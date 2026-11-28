package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallVoiceStage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/calls/CallVoiceStage;", "", "<init>", "(Ljava/lang/String;I)V", "Listening", "Thinking", "Speaking", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CallVoiceStage {
    Listening,
    Thinking,
    Speaking;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<CallVoiceStage> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: CallVoiceStage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/calls/CallVoiceStage$Companion;", "", "<init>", "()V", "after", "Lcom/wangzan101/mika/calls/CallVoiceStage;", "stage", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CallVoiceStage after(CallVoiceStage stage, VolcRealtimeEvent event) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(event, "event");
            if (Intrinsics.areEqual(event, VolcRealtimeEvent.UserSpeaking.INSTANCE) || Intrinsics.areEqual(event, VolcRealtimeEvent.AssistantInterrupted.INSTANCE) || Intrinsics.areEqual(event, VolcRealtimeEvent.UserTranscriptionEmpty.INSTANCE) || Intrinsics.areEqual(event, VolcRealtimeEvent.UserTranscriptionFailed.INSTANCE) || Intrinsics.areEqual(event, VolcRealtimeEvent.AssistantAudioEnded.INSTANCE)) {
                return CallVoiceStage.Listening;
            }
            if (Intrinsics.areEqual(event, VolcRealtimeEvent.UserSpeechEnded.INSTANCE)) {
                return CallVoiceStage.Thinking;
            }
            if (!(event instanceof VolcRealtimeEvent.UserTranscript)) {
                return (Intrinsics.areEqual(event, VolcRealtimeEvent.AssistantAudioStarted.INSTANCE) || (event instanceof VolcRealtimeEvent.Audio)) ? CallVoiceStage.Speaking : stage;
            }
            VolcRealtimeEvent.UserTranscript userTranscript = (VolcRealtimeEvent.UserTranscript) event;
            return (userTranscript.isFinal() && userTranscript.isCurrentTurn()) ? CallVoiceStage.Thinking : stage;
        }
    }
}
