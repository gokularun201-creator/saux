package com.wangzan101.mika.calls.briefing;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceBriefingConversation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/VoiceBriefingAuthorization;", "", "<init>", "()V", "PHRASE", "", "matches", "", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$UserTranscript;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceBriefingAuthorization {
    public static final int $stable = 0;
    public static final VoiceBriefingAuthorization INSTANCE = new VoiceBriefingAuthorization();
    public static final String PHRASE = "我说完了，你去打";

    private VoiceBriefingAuthorization() {
    }

    public final boolean matches(VolcRealtimeEvent.UserTranscript event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isFinal() || !event.isCompleteFinal() || !event.isCurrentTurn()) {
            return false;
        }
        return new Regex("我说完了[，,、\\s]*你去打[。.!！]?").matches(StringsKt.trim((CharSequence) event.getText()).toString());
    }
}
