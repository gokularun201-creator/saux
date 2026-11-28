package com.wangzan101.mika.core.run;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010,\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b-\u0010\u0018J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00106\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J®\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b<\u0010=J\u0013\u0010>\u001a\u00020\f2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0018¨\u0006C"}, d2 = {"Lcom/wangzan101/mika/core/run/StoredRun;", "", "id", "Lcom/wangzan101/mika/core/run/RunId;", "threadId", "", TaskService.EXTRA_GOAL, "phase", "Lcom/wangzan101/mika/core/run/RunPhase;", TaskService.KEY_REPLY, "deliveryId", "roundInProgress", "", "triggerWindowKey", "runSucceeded", "channelPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "channelMessageId", "userText", "followUpId", "recordId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/run/RunPhase;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-a2qh2mg", "()Ljava/lang/String;", "Ljava/lang/String;", "getThreadId", "getGoal", "getPhase", "()Lcom/wangzan101/mika/core/run/RunPhase;", "getReply", "getDeliveryId", "getRoundInProgress", "()Z", "getTriggerWindowKey", "getRunSucceeded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getChannelPeer", "()Lcom/wangzan101/mika/core/run/ChannelPeer;", "getChannelMessageId", "getUserText", "getFollowUpId", "getRecordId", "component1", "component1-a2qh2mg", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "copy-ulYrBcw", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/run/RunPhase;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Boolean;Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/core/run/StoredRun;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StoredRun {
    private final String channelMessageId;
    private final ChannelPeer channelPeer;
    private final String deliveryId;
    private final String followUpId;
    private final String goal;
    private final String id;
    private final RunPhase phase;
    private final String recordId;
    private final String reply;
    private final boolean roundInProgress;
    private final Boolean runSucceeded;
    private final String threadId;
    private final String triggerWindowKey;
    private final String userText;

    public /* synthetic */ StoredRun(String str, String str2, String str3, RunPhase runPhase, String str4, String str5, boolean z, String str6, Boolean bool, ChannelPeer channelPeer, String str7, String str8, String str9, String str10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, runPhase, str4, str5, z, str6, bool, channelPeer, str7, str8, str9, str10);
    }

    /* JADX INFO: renamed from: component1-a2qh2mg, reason: not valid java name and from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ChannelPeer getChannelPeer() {
        return this.channelPeer;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getChannelMessageId() {
        return this.channelMessageId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUserText() {
        return this.userText;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFollowUpId() {
        return this.followUpId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRecordId() {
        return this.recordId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThreadId() {
        return this.threadId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RunPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReply() {
        return this.reply;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeliveryId() {
        return this.deliveryId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getRoundInProgress() {
        return this.roundInProgress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTriggerWindowKey() {
        return this.triggerWindowKey;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getRunSucceeded() {
        return this.runSucceeded;
    }

    /* JADX INFO: renamed from: copy-ulYrBcw, reason: not valid java name */
    public final StoredRun m7868copyulYrBcw(String id, String threadId, String goal, RunPhase phase, String reply, String deliveryId, boolean roundInProgress, String triggerWindowKey, Boolean runSucceeded, ChannelPeer channelPeer, String channelMessageId, String userText, String followUpId, String recordId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(phase, "phase");
        return new StoredRun(id, threadId, goal, phase, reply, deliveryId, roundInProgress, triggerWindowKey, runSucceeded, channelPeer, channelMessageId, userText, followUpId, recordId, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoredRun)) {
            return false;
        }
        StoredRun storedRun = (StoredRun) other;
        return RunId.m7856equalsimpl0(this.id, storedRun.id) && Intrinsics.areEqual(this.threadId, storedRun.threadId) && Intrinsics.areEqual(this.goal, storedRun.goal) && Intrinsics.areEqual(this.phase, storedRun.phase) && Intrinsics.areEqual(this.reply, storedRun.reply) && Intrinsics.areEqual(this.deliveryId, storedRun.deliveryId) && this.roundInProgress == storedRun.roundInProgress && Intrinsics.areEqual(this.triggerWindowKey, storedRun.triggerWindowKey) && Intrinsics.areEqual(this.runSucceeded, storedRun.runSucceeded) && Intrinsics.areEqual(this.channelPeer, storedRun.channelPeer) && Intrinsics.areEqual(this.channelMessageId, storedRun.channelMessageId) && Intrinsics.areEqual(this.userText, storedRun.userText) && Intrinsics.areEqual(this.followUpId, storedRun.followUpId) && Intrinsics.areEqual(this.recordId, storedRun.recordId);
    }

    public int hashCode() {
        int iM7857hashCodeimpl = ((((((RunId.m7857hashCodeimpl(this.id) * 31) + this.threadId.hashCode()) * 31) + this.goal.hashCode()) * 31) + this.phase.hashCode()) * 31;
        String str = this.reply;
        int iHashCode = (iM7857hashCodeimpl + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deliveryId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.roundInProgress)) * 31;
        String str3 = this.triggerWindowKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.runSucceeded;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        ChannelPeer channelPeer = this.channelPeer;
        int iHashCode5 = (iHashCode4 + (channelPeer == null ? 0 : channelPeer.hashCode())) * 31;
        String str4 = this.channelMessageId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.userText;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.followUpId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.recordId;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "StoredRun(id=" + RunId.m7858toStringimpl(this.id) + ", threadId=" + this.threadId + ", goal=" + this.goal + ", phase=" + this.phase + ", reply=" + this.reply + ", deliveryId=" + this.deliveryId + ", roundInProgress=" + this.roundInProgress + ", triggerWindowKey=" + this.triggerWindowKey + ", runSucceeded=" + this.runSucceeded + ", channelPeer=" + this.channelPeer + ", channelMessageId=" + this.channelMessageId + ", userText=" + this.userText + ", followUpId=" + this.followUpId + ", recordId=" + this.recordId + ")";
    }

    private StoredRun(String id, String threadId, String goal, RunPhase phase, String str, String str2, boolean z, String str3, Boolean bool, ChannelPeer channelPeer, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(phase, "phase");
        this.id = id;
        this.threadId = threadId;
        this.goal = goal;
        this.phase = phase;
        this.reply = str;
        this.deliveryId = str2;
        this.roundInProgress = z;
        this.triggerWindowKey = str3;
        this.runSucceeded = bool;
        this.channelPeer = channelPeer;
        this.channelMessageId = str4;
        this.userText = str5;
        this.followUpId = str6;
        this.recordId = str7;
    }

    public /* synthetic */ StoredRun(String str, String str2, String str3, RunPhase runPhase, String str4, String str5, boolean z, String str6, Boolean bool, ChannelPeer channelPeer, String str7, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, runPhase, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : channelPeer, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, (i & 4096) != 0 ? null : str9, (i & 8192) != 0 ? null : str10, null);
    }

    /* JADX INFO: renamed from: getId-a2qh2mg, reason: not valid java name */
    public final String m7869getIda2qh2mg() {
        return this.id;
    }

    public final String getThreadId() {
        return this.threadId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final RunPhase getPhase() {
        return this.phase;
    }

    public final String getReply() {
        return this.reply;
    }

    public final String getDeliveryId() {
        return this.deliveryId;
    }

    public final boolean getRoundInProgress() {
        return this.roundInProgress;
    }

    public final String getTriggerWindowKey() {
        return this.triggerWindowKey;
    }

    public final Boolean getRunSucceeded() {
        return this.runSucceeded;
    }

    public final ChannelPeer getChannelPeer() {
        return this.channelPeer;
    }

    public final String getChannelMessageId() {
        return this.channelMessageId;
    }

    public final String getUserText() {
        return this.userText;
    }

    public final String getFollowUpId() {
        return this.followUpId;
    }

    public final String getRecordId() {
        return this.recordId;
    }
}
