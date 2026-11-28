package com.wangzan101.mika.voicecall;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.frontdesk.DeskWords;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceCallRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0006\u0010\u0013\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallRequest;", "Lcom/wangzan101/mika/core/frontdesk/DeskWords;", "echoWindow", "Lcom/wangzan101/mika/voicecall/RingBuffer;", "", "<init>", "(Lcom/wangzan101/mika/voicecall/RingBuffer;)V", "seenCallIds", "", "currentTranscript", HelperHandoff.KEY_ACCEPTED, "Lkotlin/collections/ArrayDeque;", "said", "fragment", "saidNow", "acceptTyped", "", "text", "remember", "onUserTurnStart", "onUserTranscript", "offer", "Lcom/wangzan101/mika/voicecall/VoiceCallDecision;", "callId", "utterance", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallRequest implements DeskWords {

    @Deprecated
    public static final int ACCEPTED_KEPT = 16;
    private final ArrayDeque<String> accepted;
    private String currentTranscript;
    private final RingBuffer<String> echoWindow;
    private final Set<String> seenCallIds;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCallRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public VoiceCallRequest(RingBuffer<String> echoWindow) {
        Intrinsics.checkNotNullParameter(echoWindow, "echoWindow");
        this.echoWindow = echoWindow;
        this.seenCallIds = new LinkedHashSet();
        this.accepted = new ArrayDeque<>();
    }

    public /* synthetic */ VoiceCallRequest(RingBuffer ringBuffer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new RingBuffer(500) : ringBuffer);
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskWords
    public synchronized String said(String fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!this.accepted.contains(fragment)) {
            fragment = null;
        }
        return fragment;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskWords
    public synchronized String saidNow(String fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!Intrinsics.areEqual(fragment, this.accepted.lastOrNull())) {
            fragment = null;
        }
        return fragment;
    }

    public final synchronized void acceptTyped(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        remember(text);
    }

    private final void remember(String text) {
        if (Intrinsics.areEqual(this.accepted.lastOrNull(), text)) {
            return;
        }
        this.accepted.addLast(text);
        while (this.accepted.size() > 16) {
            this.accepted.removeFirst();
        }
    }

    public final synchronized void onUserTurnStart() {
        this.currentTranscript = null;
    }

    public final synchronized void onUserTranscript(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.currentTranscript = text;
    }

    public final synchronized VoiceCallDecision offer(String callId, String utterance) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(utterance, "utterance");
        if (!this.seenCallIds.add(callId)) {
            return VoiceCallDecision.Reject.INSTANCE;
        }
        String str = this.currentTranscript;
        if (str == null) {
            return VoiceCallDecision.Reject.INSTANCE;
        }
        String strNormalizeForMatch = VoiceCallRequestKt.normalizeForMatch(utterance);
        String strNormalizeForMatch2 = VoiceCallRequestKt.normalizeForMatch(str);
        if (strNormalizeForMatch.length() != 0 && strNormalizeForMatch2.length() != 0) {
            if (StringsKt.contains$default((CharSequence) strNormalizeForMatch2, (CharSequence) strNormalizeForMatch, false, 2, (Object) null)) {
                if (VoiceCallRequestKt.isMostlyEcho(strNormalizeForMatch2, VoiceCallRequestKt.normalizeForMatch(CollectionsKt.joinToString$default(this.echoWindow.snapshot(), "", null, null, 0, null, null, 62, null)))) {
                    return VoiceCallDecision.Reject.INSTANCE;
                }
                remember(str);
                return new VoiceCallDecision.Accept(str);
            }
            return VoiceCallDecision.Reject.INSTANCE;
        }
        return VoiceCallDecision.Reject.INSTANCE;
    }

    /* JADX INFO: compiled from: VoiceCallRequest.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallRequest$Companion;", "", "<init>", "()V", "ACCEPTED_KEPT", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
