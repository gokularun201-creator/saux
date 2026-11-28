package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\bA\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÇ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\"\u0010#J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\r0\tHÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00170\tHÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00190\tHÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u00109J\u0010\u0010U\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0002\u0010<J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÔ\u0002\u0010Z\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010[J\u0013\u0010\\\u001a\u00020\u001d2\b\u0010]\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010^\u001a\u00020_HÖ\u0001J\t\u0010`\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010+R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010+R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b6\u0010+R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010+R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010%R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010%R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b@\u0010+R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010%¨\u0006a"}, d2 = {"Lcom/wangzan101/mika/core/agent/Turn;", "", "userText", "", "outcome", NotificationCompat.CATEGORY_STATUS, AppsAfterTask.KEY_NOTE, "runId", "memoryNotes", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryNote;", "usedMemory", "skillNotes", "Lcom/wangzan101/mika/core/learn/skills/SkillNote;", "unconfirmed", "result", "steers", "interruptedReplies", "finishedReplies", "groups", "keptPage", "keptPageClosed", "audios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "photos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "atMs", "", "verified", "", "remoteTaskId", "outcomeSystemType", "deskTasks", "callId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getUserText", "()Ljava/lang/String;", "getOutcome", "getStatus", "getNote", "getRunId", "getMemoryNotes", "()Ljava/util/List;", "getUsedMemory", "getSkillNotes", "getUnconfirmed", "getResult", "getSteers", "getInterruptedReplies", "getFinishedReplies", "getGroups", "getKeptPage", "getKeptPageClosed", "getAudios", "getPhotos", "getAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVerified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRemoteTaskId", "getOutcomeSystemType", "getDeskTasks", "getCallId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/wangzan101/mika/core/agent/Turn;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Turn {
    private final Long atMs;
    private final List<GeneratedAudio> audios;
    private final String callId;
    private final List<String> deskTasks;
    private final List<String> finishedReplies;
    private final List<String> groups;
    private final List<String> interruptedReplies;
    private final String keptPage;
    private final String keptPageClosed;
    private final List<MemoryNote> memoryNotes;
    private final String note;
    private final String outcome;
    private final String outcomeSystemType;
    private final List<GeneratedPhoto> photos;
    private final String remoteTaskId;
    private final String result;
    private final String runId;
    private final List<SkillNote> skillNotes;
    private final String status;
    private final List<String> steers;
    private final List<String> unconfirmed;
    private final List<String> usedMemory;
    private final String userText;
    private final Boolean verified;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserText() {
        return this.userText;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final List<String> component11() {
        return this.steers;
    }

    public final List<String> component12() {
        return this.interruptedReplies;
    }

    public final List<String> component13() {
        return this.finishedReplies;
    }

    public final List<String> component14() {
        return this.groups;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getKeptPage() {
        return this.keptPage;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getKeptPageClosed() {
        return this.keptPageClosed;
    }

    public final List<GeneratedAudio> component17() {
        return this.audios;
    }

    public final List<GeneratedPhoto> component18() {
        return this.photos;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Boolean getVerified() {
        return this.verified;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getRemoteTaskId() {
        return this.remoteTaskId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getOutcomeSystemType() {
        return this.outcomeSystemType;
    }

    public final List<String> component23() {
        return this.deskTasks;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getCallId() {
        return this.callId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    public final List<MemoryNote> component6() {
        return this.memoryNotes;
    }

    public final List<String> component7() {
        return this.usedMemory;
    }

    public final List<SkillNote> component8() {
        return this.skillNotes;
    }

    public final List<String> component9() {
        return this.unconfirmed;
    }

    public final Turn copy(String userText, String outcome, String status, String note, String runId, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes, List<String> unconfirmed, String result, List<String> steers, List<String> interruptedReplies, List<String> finishedReplies, List<String> groups, String keptPage, String keptPageClosed, List<GeneratedAudio> audios, List<GeneratedPhoto> photos, Long atMs, Boolean verified, String remoteTaskId, String outcomeSystemType, List<String> deskTasks, String callId) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(interruptedReplies, "interruptedReplies");
        Intrinsics.checkNotNullParameter(finishedReplies, "finishedReplies");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(audios, "audios");
        Intrinsics.checkNotNullParameter(photos, "photos");
        Intrinsics.checkNotNullParameter(deskTasks, "deskTasks");
        return new Turn(userText, outcome, status, note, runId, memoryNotes, usedMemory, skillNotes, unconfirmed, result, steers, interruptedReplies, finishedReplies, groups, keptPage, keptPageClosed, audios, photos, atMs, verified, remoteTaskId, outcomeSystemType, deskTasks, callId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Turn)) {
            return false;
        }
        Turn turn = (Turn) other;
        return Intrinsics.areEqual(this.userText, turn.userText) && Intrinsics.areEqual(this.outcome, turn.outcome) && Intrinsics.areEqual(this.status, turn.status) && Intrinsics.areEqual(this.note, turn.note) && Intrinsics.areEqual(this.runId, turn.runId) && Intrinsics.areEqual(this.memoryNotes, turn.memoryNotes) && Intrinsics.areEqual(this.usedMemory, turn.usedMemory) && Intrinsics.areEqual(this.skillNotes, turn.skillNotes) && Intrinsics.areEqual(this.unconfirmed, turn.unconfirmed) && Intrinsics.areEqual(this.result, turn.result) && Intrinsics.areEqual(this.steers, turn.steers) && Intrinsics.areEqual(this.interruptedReplies, turn.interruptedReplies) && Intrinsics.areEqual(this.finishedReplies, turn.finishedReplies) && Intrinsics.areEqual(this.groups, turn.groups) && Intrinsics.areEqual(this.keptPage, turn.keptPage) && Intrinsics.areEqual(this.keptPageClosed, turn.keptPageClosed) && Intrinsics.areEqual(this.audios, turn.audios) && Intrinsics.areEqual(this.photos, turn.photos) && Intrinsics.areEqual(this.atMs, turn.atMs) && Intrinsics.areEqual(this.verified, turn.verified) && Intrinsics.areEqual(this.remoteTaskId, turn.remoteTaskId) && Intrinsics.areEqual(this.outcomeSystemType, turn.outcomeSystemType) && Intrinsics.areEqual(this.deskTasks, turn.deskTasks) && Intrinsics.areEqual(this.callId, turn.callId);
    }

    public int hashCode() {
        int iHashCode = ((((this.userText.hashCode() * 31) + this.outcome.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.note;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.runId;
        int iHashCode3 = (((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.memoryNotes.hashCode()) * 31) + this.usedMemory.hashCode()) * 31) + this.skillNotes.hashCode()) * 31) + this.unconfirmed.hashCode()) * 31;
        String str3 = this.result;
        int iHashCode4 = (((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.steers.hashCode()) * 31) + this.interruptedReplies.hashCode()) * 31) + this.finishedReplies.hashCode()) * 31) + this.groups.hashCode()) * 31;
        String str4 = this.keptPage;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.keptPageClosed;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.audios.hashCode()) * 31) + this.photos.hashCode()) * 31;
        Long l = this.atMs;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.verified;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.remoteTaskId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.outcomeSystemType;
        int iHashCode10 = (((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.deskTasks.hashCode()) * 31;
        String str8 = this.callId;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "Turn(userText=" + this.userText + ", outcome=" + this.outcome + ", status=" + this.status + ", note=" + this.note + ", runId=" + this.runId + ", memoryNotes=" + this.memoryNotes + ", usedMemory=" + this.usedMemory + ", skillNotes=" + this.skillNotes + ", unconfirmed=" + this.unconfirmed + ", result=" + this.result + ", steers=" + this.steers + ", interruptedReplies=" + this.interruptedReplies + ", finishedReplies=" + this.finishedReplies + ", groups=" + this.groups + ", keptPage=" + this.keptPage + ", keptPageClosed=" + this.keptPageClosed + ", audios=" + this.audios + ", photos=" + this.photos + ", atMs=" + this.atMs + ", verified=" + this.verified + ", remoteTaskId=" + this.remoteTaskId + ", outcomeSystemType=" + this.outcomeSystemType + ", deskTasks=" + this.deskTasks + ", callId=" + this.callId + ")";
    }

    public Turn(String userText, String outcome, String status, String str, String str2, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes, List<String> unconfirmed, String str3, List<String> steers, List<String> interruptedReplies, List<String> finishedReplies, List<String> groups, String str4, String str5, List<GeneratedAudio> audios, List<GeneratedPhoto> photos, Long l, Boolean bool, String str6, String str7, List<String> deskTasks, String str8) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(interruptedReplies, "interruptedReplies");
        Intrinsics.checkNotNullParameter(finishedReplies, "finishedReplies");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(audios, "audios");
        Intrinsics.checkNotNullParameter(photos, "photos");
        Intrinsics.checkNotNullParameter(deskTasks, "deskTasks");
        this.userText = userText;
        this.outcome = outcome;
        this.status = status;
        this.note = str;
        this.runId = str2;
        this.memoryNotes = memoryNotes;
        this.usedMemory = usedMemory;
        this.skillNotes = skillNotes;
        this.unconfirmed = unconfirmed;
        this.result = str3;
        this.steers = steers;
        this.interruptedReplies = interruptedReplies;
        this.finishedReplies = finishedReplies;
        this.groups = groups;
        this.keptPage = str4;
        this.keptPageClosed = str5;
        this.audios = audios;
        this.photos = photos;
        this.atMs = l;
        this.verified = bool;
        this.remoteTaskId = str6;
        this.outcomeSystemType = str7;
        this.deskTasks = deskTasks;
        this.callId = str8;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUserText() {
        return this.userText;
    }

    public /* synthetic */ Turn(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, List list4, String str6, List list5, List list6, List list7, List list8, String str7, String str8, List list9, List list10, Long l, Boolean bool, String str9, String str10, List list11, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? CollectionsKt.emptyList() : list2, (i & 128) != 0 ? CollectionsKt.emptyList() : list3, (i & 256) != 0 ? CollectionsKt.emptyList() : list4, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? CollectionsKt.emptyList() : list5, (i & 2048) != 0 ? CollectionsKt.emptyList() : list6, (i & 4096) != 0 ? CollectionsKt.emptyList() : list7, (i & 8192) != 0 ? CollectionsKt.emptyList() : list8, (i & 16384) != 0 ? null : str7, (32768 & i) != 0 ? null : str8, (65536 & i) != 0 ? CollectionsKt.emptyList() : list9, (131072 & i) != 0 ? CollectionsKt.emptyList() : list10, (262144 & i) != 0 ? null : l, (524288 & i) != 0 ? null : bool, (1048576 & i) != 0 ? null : str9, (2097152 & i) != 0 ? null : str10, (4194304 & i) != 0 ? CollectionsKt.emptyList() : list11, (i & 8388608) != 0 ? null : str11);
    }

    public final List<MemoryNote> getMemoryNotes() {
        return this.memoryNotes;
    }

    public final List<String> getUsedMemory() {
        return this.usedMemory;
    }

    public final List<SkillNote> getSkillNotes() {
        return this.skillNotes;
    }

    public final List<String> getUnconfirmed() {
        return this.unconfirmed;
    }

    public final String getResult() {
        return this.result;
    }

    public final List<String> getSteers() {
        return this.steers;
    }

    public final List<String> getInterruptedReplies() {
        return this.interruptedReplies;
    }

    public final List<String> getFinishedReplies() {
        return this.finishedReplies;
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final String getKeptPage() {
        return this.keptPage;
    }

    public final String getKeptPageClosed() {
        return this.keptPageClosed;
    }

    public final List<GeneratedAudio> getAudios() {
        return this.audios;
    }

    public final List<GeneratedPhoto> getPhotos() {
        return this.photos;
    }

    public final Long getAtMs() {
        return this.atMs;
    }

    public final Boolean getVerified() {
        return this.verified;
    }

    public final String getRemoteTaskId() {
        return this.remoteTaskId;
    }

    public final String getOutcomeSystemType() {
        return this.outcomeSystemType;
    }

    public final List<String> getDeskTasks() {
        return this.deskTasks;
    }

    public final String getCallId() {
        return this.callId;
    }
}
