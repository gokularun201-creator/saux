package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: HoldToTalk.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002)*B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0014J\u0016\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014J\u0006\u0010\"\u001a\u00020\u0018J\u0006\u0010#\u001a\u00020\u0018J\u000e\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk;", "", "clock", "Lkotlin/Function0;", "", "maxMs", "minMs", "<init>", "(Lkotlin/jvm/functions/Function0;JJ)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "session", "Lcom/wangzan101/mika/voice/SpeechSession;", "startedAt", "released", "", "pending", "sendOnFinal", "press", "", "drag", "upPx", "", "thresholdPx", "armCancel", "armed", "aim", "cancel", "send", "release", "tick", "onEvent", "e", "Lcom/wangzan101/mika/voice/SpeechEvent;", "dispose", "reset", "State", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HoldToTalk {
    private final MutableStateFlow<State> _state;
    private final Function0<Long> clock;
    private final long maxMs;
    private final long minMs;
    private State pending;
    private boolean released;
    private boolean sendOnFinal;
    private SpeechSession session;
    private long startedAt;
    private final StateFlow<State> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: HoldToTalk.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk$State;", "", "Idle", "Listening", "Converting", "Done", "Problem", "Lcom/wangzan101/mika/voice/HoldToTalk$State$Converting;", "Lcom/wangzan101/mika/voice/HoldToTalk$State$Done;", "Lcom/wangzan101/mika/voice/HoldToTalk$State$Idle;", "Lcom/wangzan101/mika/voice/HoldToTalk$State$Listening;", "Lcom/wangzan101/mika/voice/HoldToTalk$State$Problem;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface State {

        /* JADX INFO: compiled from: HoldToTalk.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk$State$Idle;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Idle implements State {
            public static final int $stable = 0;
            public static final Idle INSTANCE = new Idle();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Idle)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 2078782932;
            }

            public String toString() {
                return "Idle";
            }

            private Idle() {
            }
        }

        /* JADX INFO: compiled from: HoldToTalk.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\u0013\u0010(\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019¨\u0006."}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk$State$Listening;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "stable", "", "tail", "level", "", "elapsedMs", "", "cancelArmed", "", "live", "ended", "sendArmed", "unlimited", "<init>", "(Ljava/lang/String;Ljava/lang/String;FJZZZZZ)V", "getStable", "()Ljava/lang/String;", "getTail", "getLevel", "()F", "getElapsedMs", "()J", "getCancelArmed", "()Z", "getLive", "getEnded", "getSendArmed", "getUnlimited", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Listening implements State {
            public static final int $stable = 0;
            private final boolean cancelArmed;
            private final long elapsedMs;
            private final boolean ended;
            private final float level;
            private final boolean live;
            private final boolean sendArmed;
            private final String stable;
            private final String tail;
            private final boolean unlimited;

            public static /* synthetic */ Listening copy$default(Listening listening, String str, String str2, float f, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
                return listening.copy((i & 1) != 0 ? listening.stable : str, (i & 2) != 0 ? listening.tail : str2, (i & 4) != 0 ? listening.level : f, (i & 8) != 0 ? listening.elapsedMs : j, (i & 16) != 0 ? listening.cancelArmed : z, (i & 32) != 0 ? listening.live : z2, (i & 64) != 0 ? listening.ended : z3, (i & 128) != 0 ? listening.sendArmed : z4, (i & 256) != 0 ? listening.unlimited : z5);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getStable() {
                return this.stable;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTail() {
                return this.tail;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final float getLevel() {
                return this.level;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final long getElapsedMs() {
                return this.elapsedMs;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getCancelArmed() {
                return this.cancelArmed;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getLive() {
                return this.live;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getEnded() {
                return this.ended;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final boolean getSendArmed() {
                return this.sendArmed;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final boolean getUnlimited() {
                return this.unlimited;
            }

            public final Listening copy(String stable, String tail, float level, long elapsedMs, boolean cancelArmed, boolean live, boolean ended, boolean sendArmed, boolean unlimited) {
                Intrinsics.checkNotNullParameter(stable, "stable");
                Intrinsics.checkNotNullParameter(tail, "tail");
                return new Listening(stable, tail, level, elapsedMs, cancelArmed, live, ended, sendArmed, unlimited);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Listening)) {
                    return false;
                }
                Listening listening = (Listening) other;
                return Intrinsics.areEqual(this.stable, listening.stable) && Intrinsics.areEqual(this.tail, listening.tail) && Float.compare(this.level, listening.level) == 0 && this.elapsedMs == listening.elapsedMs && this.cancelArmed == listening.cancelArmed && this.live == listening.live && this.ended == listening.ended && this.sendArmed == listening.sendArmed && this.unlimited == listening.unlimited;
            }

            public int hashCode() {
                return (((((((((((((((this.stable.hashCode() * 31) + this.tail.hashCode()) * 31) + Float.hashCode(this.level)) * 31) + Long.hashCode(this.elapsedMs)) * 31) + Boolean.hashCode(this.cancelArmed)) * 31) + Boolean.hashCode(this.live)) * 31) + Boolean.hashCode(this.ended)) * 31) + Boolean.hashCode(this.sendArmed)) * 31) + Boolean.hashCode(this.unlimited);
            }

            public String toString() {
                return "Listening(stable=" + this.stable + ", tail=" + this.tail + ", level=" + this.level + ", elapsedMs=" + this.elapsedMs + ", cancelArmed=" + this.cancelArmed + ", live=" + this.live + ", ended=" + this.ended + ", sendArmed=" + this.sendArmed + ", unlimited=" + this.unlimited + ")";
            }

            public Listening(String stable, String tail, float f, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
                Intrinsics.checkNotNullParameter(stable, "stable");
                Intrinsics.checkNotNullParameter(tail, "tail");
                this.stable = stable;
                this.tail = tail;
                this.level = f;
                this.elapsedMs = j;
                this.cancelArmed = z;
                this.live = z2;
                this.ended = z3;
                this.sendArmed = z4;
                this.unlimited = z5;
            }

            public /* synthetic */ Listening(String str, String str2, float f, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, f, j, z, z2, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? false : z4, (i & 256) != 0 ? false : z5);
            }

            public final String getStable() {
                return this.stable;
            }

            public final String getTail() {
                return this.tail;
            }

            public final float getLevel() {
                return this.level;
            }

            public final long getElapsedMs() {
                return this.elapsedMs;
            }

            public final boolean getCancelArmed() {
                return this.cancelArmed;
            }

            public final boolean getLive() {
                return this.live;
            }

            public final boolean getEnded() {
                return this.ended;
            }

            public final boolean getSendArmed() {
                return this.sendArmed;
            }

            public final boolean getUnlimited() {
                return this.unlimited;
            }
        }

        /* JADX INFO: compiled from: HoldToTalk.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk$State$Converting;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Converting implements State {
            public static final int $stable = 0;
            public static final Converting INSTANCE = new Converting();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Converting)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -196104369;
            }

            public String toString() {
                return "Converting";
            }

            private Converting() {
            }
        }

        /* JADX INFO: compiled from: HoldToTalk.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk$State$Done;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "text", "", "send", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getSend", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done implements State {
            public static final int $stable = 0;
            private final boolean send;
            private final String text;

            public static /* synthetic */ Done copy$default(Done done, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = done.text;
                }
                if ((i & 2) != 0) {
                    z = done.send;
                }
                return done.copy(str, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getSend() {
                return this.send;
            }

            public final Done copy(String text, boolean send) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new Done(text, send);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Done)) {
                    return false;
                }
                Done done = (Done) other;
                return Intrinsics.areEqual(this.text, done.text) && this.send == done.send;
            }

            public int hashCode() {
                return (this.text.hashCode() * 31) + Boolean.hashCode(this.send);
            }

            public String toString() {
                return "Done(text=" + this.text + ", send=" + this.send + ")";
            }

            public Done(String text, boolean z) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
                this.send = z;
            }

            public /* synthetic */ Done(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }

            public final boolean getSend() {
                return this.send;
            }

            public final String getText() {
                return this.text;
            }
        }

        /* JADX INFO: compiled from: HoldToTalk.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk$State$Problem;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "why", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechFailure;)V", "getWhy", "()Lcom/wangzan101/mika/voice/SpeechFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Problem implements State {
            public static final int $stable = 8;
            private final SpeechFailure why;

            public static /* synthetic */ Problem copy$default(Problem problem, SpeechFailure speechFailure, int i, Object obj) {
                if ((i & 1) != 0) {
                    speechFailure = problem.why;
                }
                return problem.copy(speechFailure);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SpeechFailure getWhy() {
                return this.why;
            }

            public final Problem copy(SpeechFailure why) {
                return new Problem(why);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Problem) && Intrinsics.areEqual(this.why, ((Problem) other).why);
            }

            public int hashCode() {
                SpeechFailure speechFailure = this.why;
                if (speechFailure == null) {
                    return 0;
                }
                return speechFailure.hashCode();
            }

            public String toString() {
                return "Problem(why=" + this.why + ")";
            }

            public Problem(SpeechFailure speechFailure) {
                this.why = speechFailure;
            }

            public final SpeechFailure getWhy() {
                return this.why;
            }
        }
    }

    public HoldToTalk(Function0<Long> clock, long j, long j2) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.maxMs = j;
        this.minMs = j2;
        MutableStateFlow<State> MutableStateFlow = StateFlowKt.MutableStateFlow(State.Idle.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ HoldToTalk(Function0 function0, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? 60000L : j, (i & 4) != 0 ? 500L : j2);
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    public final void press(SpeechSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        SpeechSession speechSession = this.session;
        if (speechSession != null) {
            speechSession.cancel();
        }
        this.session = session;
        this.startedAt = this.clock.invoke().longValue();
        this.released = false;
        this.pending = null;
        this.sendOnFinal = false;
        this._state.setValue(new State.Listening("", "", 0.0f, 0L, false, session.getLive(), false, false, session.getUnlimited(), 192, null));
    }

    public final void drag(float upPx, float thresholdPx) {
        armCancel(upPx > thresholdPx);
    }

    public final void armCancel(boolean armed) {
        aim(armed, false);
    }

    public final void aim(boolean cancel, boolean send) {
        State value = this._state.getValue();
        State.Listening listening = value instanceof State.Listening ? (State.Listening) value : null;
        if (listening == null || this.released) {
            return;
        }
        boolean z = send && !cancel;
        if (cancel == listening.getCancelArmed() && z == listening.getSendArmed()) {
            return;
        }
        this._state.setValue(State.Listening.copy$default(listening, null, null, 0.0f, 0L, cancel, false, false, z, false, 367, null));
    }

    public final void release() {
        State value = this._state.getValue();
        State.Listening listening = value instanceof State.Listening ? (State.Listening) value : null;
        if (listening == null || this.released) {
            return;
        }
        State.Done doneCopy$default = this.pending;
        SpeechSession speechSession = this.session;
        if (speechSession == null && doneCopy$default == null) {
            return;
        }
        if (listening.getCancelArmed()) {
            if (speechSession != null) {
                speechSession.cancel();
            }
            this.session = null;
            this.pending = null;
            this._state.setValue(State.Idle.INSTANCE);
            return;
        }
        if (this.clock.invoke().longValue() - this.startedAt < this.minMs) {
            if (speechSession != null) {
                speechSession.cancel();
            }
            this.session = null;
            this.pending = null;
            this._state.setValue(new State.Problem(null));
            return;
        }
        if (doneCopy$default != null) {
            this.pending = null;
            MutableStateFlow<State> mutableStateFlow = this._state;
            if (doneCopy$default instanceof State.Done) {
                doneCopy$default = State.Done.copy$default((State.Done) doneCopy$default, null, listening.getSendArmed(), 1, null);
            }
            mutableStateFlow.setValue(doneCopy$default);
            return;
        }
        if (speechSession != null) {
            this.released = true;
            this.sendOnFinal = listening.getSendArmed();
            speechSession.release();
            if (listening.getLive()) {
                return;
            }
            this._state.setValue(State.Converting.INSTANCE);
        }
    }

    public final void tick() {
        State value = this._state.getValue();
        State.Listening listening = value instanceof State.Listening ? (State.Listening) value : null;
        if (listening == null || this.released) {
            return;
        }
        if (this.session == null && this.pending == null) {
            return;
        }
        long jLongValue = this.clock.invoke().longValue() - this.startedAt;
        if (!listening.getUnlimited()) {
            long j = this.maxMs;
            if (jLongValue >= j) {
                this._state.setValue(State.Listening.copy$default(listening, null, null, 0.0f, j, false, false, false, false, false, 503, null));
                release();
                return;
            }
        }
        if (jLongValue != listening.getElapsedMs()) {
            this._state.setValue(State.Listening.copy$default(listening, null, null, 0.0f, jLongValue, false, false, false, false, false, 503, null));
        }
    }

    public final void onEvent(SpeechEvent e) {
        State done;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.session == null) {
            return;
        }
        State value = this._state.getValue();
        if (e instanceof SpeechEvent.Level) {
            if (value instanceof State.Listening) {
                this._state.setValue(State.Listening.copy$default((State.Listening) value, null, null, ((SpeechEvent.Level) e).getValue(), 0L, false, false, false, false, false, 507, null));
                return;
            }
            return;
        }
        if (e instanceof SpeechEvent.Partial) {
            if (value instanceof State.Listening) {
                SpeechEvent.Partial partial = (SpeechEvent.Partial) e;
                this._state.setValue(State.Listening.copy$default((State.Listening) value, partial.getStable(), partial.getTail(), 0.0f, 0L, false, false, false, false, false, TarConstants.XSTAR_MAGIC_OFFSET, null));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(e, SpeechEvent.Converting.INSTANCE)) {
            this._state.setValue(State.Converting.INSTANCE);
            return;
        }
        if (e instanceof SpeechEvent.Final) {
            this.session = null;
            String string = StringsKt.trim((CharSequence) ((SpeechEvent.Final) e).getText()).toString();
            if (string.length() == 0) {
                done = new State.Problem(null);
            } else {
                done = new State.Done(string, this.released && this.sendOnFinal);
            }
            State state = done;
            if (this.released || !(value instanceof State.Listening)) {
                this._state.setValue(state);
                return;
            } else {
                this.pending = state;
                this._state.setValue(State.Listening.copy$default((State.Listening) value, string, "", 0.0f, 0L, false, false, true, false, false, 440, null));
                return;
            }
        }
        if (!(e instanceof SpeechEvent.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        this.session = null;
        State.Problem problem = new State.Problem(((SpeechEvent.Failed) e).getWhy());
        if (!this.released && (value instanceof State.Listening)) {
            State.Listening listening = (State.Listening) value;
            if (listening.getCancelArmed()) {
                this.pending = problem;
                this._state.setValue(State.Listening.copy$default(listening, null, null, 0.0f, 0L, false, false, true, false, false, 443, null));
                return;
            }
        }
        this._state.setValue(problem);
    }

    public final void dispose() {
        SpeechSession speechSession = this.session;
        if (speechSession != null) {
            speechSession.cancel();
        }
        this.session = null;
        this.released = false;
        this.pending = null;
        this.sendOnFinal = false;
        this._state.setValue(State.Idle.INSTANCE);
    }

    public final void reset() {
        State value = this._state.getValue();
        if ((value instanceof State.Done) || (value instanceof State.Problem)) {
            this._state.setValue(State.Idle.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: HoldToTalk.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/HoldToTalk$Companion;", "", "<init>", "()V", "join", "", "existing", "spoken", "isCjk", "", "ch", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: HoldToTalk.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Character.UnicodeScript.values().length];
                try {
                    iArr[Character.UnicodeScript.HAN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Character.UnicodeScript.HIRAGANA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Character.UnicodeScript.KATAKANA.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Character.UnicodeScript.HANGUL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Character.UnicodeScript.BOPOMOFO.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String join(String existing, String spoken) {
            StringBuilder sbAppend;
            Intrinsics.checkNotNullParameter(existing, "existing");
            Intrinsics.checkNotNullParameter(spoken, "spoken");
            String str = existing;
            if (str.length() == 0) {
                return spoken;
            }
            String str2 = spoken;
            if (str2.length() == 0) {
                return existing;
            }
            char cLast = StringsKt.last(str);
            if (CharsKt.isWhitespace(cLast)) {
                return existing + spoken;
            }
            if (isCjk(cLast) && isCjk(StringsKt.first(str2))) {
                sbAppend = new StringBuilder();
            } else {
                sbAppend = new StringBuilder().append(existing);
                existing = StringUtils.SPACE;
            }
            return sbAppend.append(existing).append(spoken).toString();
        }

        private final boolean isCjk(char ch) {
            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(ch);
            if (Intrinsics.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION) || Intrinsics.areEqual(unicodeBlockOf, Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS)) {
                return true;
            }
            Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(ch);
            int i = unicodeScriptOf == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unicodeScriptOf.ordinal()];
            return i == 1 || i == 2 || i == 3 || i == 4 || i == 5;
        }
    }
}
