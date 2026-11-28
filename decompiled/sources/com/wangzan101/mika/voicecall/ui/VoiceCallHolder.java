package com.wangzan101.mika.voicecall.ui;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voicecall.VoiceCallAudioRoute;
import com.wangzan101.mika.voicecall.VoiceCallFeed;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import com.wangzan101.mika.voicecall.VoiceCallTranscript;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0005\u0012\u001e\b\u0002\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00050\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R'\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b&\u0010$R/\u0010(\u001a\u0004\u0018\u00010\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b)\u0010$\"\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/VoiceCallHolder;", "", "session", "Lcom/wangzan101/mika/voicecall/VoiceCallSession;", "busy", "Lkotlinx/coroutines/flow/StateFlow;", "", "audioRoute", "Lcom/wangzan101/mika/voicecall/VoiceCallAudioRoute;", "transcript", "Lcom/wangzan101/mika/voicecall/VoiceCallTranscript;", "feed", "Lcom/wangzan101/mika/voicecall/VoiceCallFeed;", "screens", "", "", "frames", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", TerminalActivity.EXTRA_CONVERSATION, "<init>", "(Lcom/wangzan101/mika/voicecall/VoiceCallSession;Lkotlinx/coroutines/flow/StateFlow;Lcom/wangzan101/mika/voicecall/VoiceCallAudioRoute;Lcom/wangzan101/mika/voicecall/VoiceCallTranscript;Lcom/wangzan101/mika/voicecall/VoiceCallFeed;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "getSession", "()Lcom/wangzan101/mika/voicecall/VoiceCallSession;", "getBusy", "()Lkotlinx/coroutines/flow/StateFlow;", "getAudioRoute", "()Lcom/wangzan101/mika/voicecall/VoiceCallAudioRoute;", "getTranscript", "()Lcom/wangzan101/mika/voicecall/VoiceCallTranscript;", "getFeed", "()Lcom/wangzan101/mika/voicecall/VoiceCallFeed;", "getScreens", "getFrames", "()Lkotlin/jvm/functions/Function1;", "getConversationId", "()Ljava/lang/String;", "callId", "getCallId", "<set-?>", "watching", "getWatching", "setWatching", "(Ljava/lang/String;)V", "watching$delegate", "Landroidx/compose/runtime/MutableState;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallHolder {
    public static final int $stable = 0;
    private final VoiceCallAudioRoute audioRoute;
    private final StateFlow<Boolean> busy;
    private final String conversationId;
    private final VoiceCallFeed feed;
    private final Function1<String, StateFlow<Bitmap>> frames;
    private final StateFlow<Set<String>> screens;
    private final VoiceCallSession session;
    private final VoiceCallTranscript transcript;

    /* JADX INFO: renamed from: watching$delegate, reason: from kotlin metadata */
    private final MutableState watching;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCallHolder(VoiceCallSession session, StateFlow<Boolean> busy, VoiceCallAudioRoute audioRoute, VoiceCallTranscript transcript, VoiceCallFeed feed, StateFlow<? extends Set<String>> screens, Function1<? super String, ? extends StateFlow<Bitmap>> frames, String conversationId) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(busy, "busy");
        Intrinsics.checkNotNullParameter(audioRoute, "audioRoute");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(feed, "feed");
        Intrinsics.checkNotNullParameter(screens, "screens");
        Intrinsics.checkNotNullParameter(frames, "frames");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.session = session;
        this.busy = busy;
        this.audioRoute = audioRoute;
        this.transcript = transcript;
        this.feed = feed;
        this.screens = screens;
        this.frames = frames;
        this.conversationId = conversationId;
        this.watching = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    public final VoiceCallSession getSession() {
        return this.session;
    }

    public final StateFlow<Boolean> getBusy() {
        return this.busy;
    }

    public final VoiceCallAudioRoute getAudioRoute() {
        return this.audioRoute;
    }

    public final VoiceCallTranscript getTranscript() {
        return this.transcript;
    }

    public final VoiceCallFeed getFeed() {
        return this.feed;
    }

    public /* synthetic */ VoiceCallHolder(VoiceCallSession voiceCallSession, StateFlow stateFlow, VoiceCallAudioRoute voiceCallAudioRoute, VoiceCallTranscript voiceCallTranscript, VoiceCallFeed voiceCallFeed, StateFlow stateFlow2, Function1 function1, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceCallSession, stateFlow, voiceCallAudioRoute, voiceCallTranscript, voiceCallFeed, (i & 32) != 0 ? StateFlowKt.MutableStateFlow(SetsKt.emptySet()) : stateFlow2, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallHolder.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function1, (i & 128) != 0 ? "" : str);
    }

    public final StateFlow<Set<String>> getScreens() {
        return this.screens;
    }

    public final Function1<String, StateFlow<Bitmap>> getFrames() {
        return this.frames;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getCallId() {
        return this.transcript.getCallId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getWatching() {
        return (String) this.watching.getValue();
    }

    public final void setWatching(String str) {
        this.watching.setValue(str);
    }
}
