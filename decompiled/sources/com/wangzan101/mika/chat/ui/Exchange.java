package com.wangzan101.mika.chat.ui;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.GoalChecklist;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bO\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005\u0012\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00030\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\u001a\b\u0002\u0010&\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00050\u001f\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b/\u00100J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010X\u001a\u00020\bHÆ\u0003J\t\u0010Y\u001a\u00020\nHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010[\u001a\u00020\nHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005HÆ\u0003J\u000f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005HÆ\u0003J\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005HÆ\u0003J\u000f\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005HÆ\u0003J\u000f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005HÆ\u0003J\t\u0010c\u001a\u00020\u001aHÆ\u0003J\u0010\u0010d\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010EJ\u000f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005HÆ\u0003J\u0015\u0010f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00030\u001fHÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\u000f\u0010h\u001a\b\u0012\u0004\u0012\u00020#0\u0005HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010k\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00050\u001fHÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010)HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010q\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010EJ\u0094\u0003\u0010r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00052\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00052\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00030\u001f2\b\b\u0002\u0010!\u001a\u00020\u00032\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010&\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00050\u001f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001aHÆ\u0001¢\u0006\u0002\u0010sJ\u0013\u0010t\u001a\u00020\n2\b\u0010u\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010v\u001a\u00020 HÖ\u0001J\t\u0010w\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b:\u00108R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00102R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u00104R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u00104R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u00104R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u00104R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u00104R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u00104R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010ER\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u00104R\u001d\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00030\u001f¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u00102R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u00104R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u00102R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00102R#\u0010&\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00050\u001f¢\u0006\b\n\u0000\u001a\u0004\bN\u0010IR\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00102R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\bR\u00104R\u0013\u0010,\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00102R\u0013\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00102R\u0015\u0010.\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010F\u001a\u0004\bU\u0010E¨\u0006x"}, d2 = {"Lcom/wangzan101/mika/chat/ui/Exchange;", "", TaskService.EXTRA_GOAL, "", "steps", "", "Lcom/wangzan101/mika/chat/ui/StepRow;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "live", "", "runId", "waitingForModel", "draft", "memoryNotes", "Lcom/wangzan101/mika/core/learn/memory/MemoryNote;", "usedMemory", "skillNotes", "Lcom/wangzan101/mika/core/learn/skills/SkillNote;", "files", "Lcom/wangzan101/mika/chat/SharedFile;", "audios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "photos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "startedAt", "", "elapsedMs", "activities", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "notes", "", "", "line", "steers", "Lcom/wangzan101/mika/task/SteerNote;", "keptPage", "keptPageClosed", "stepActions", "Lcom/wangzan101/mika/chat/ui/StepAction;", "goals", "Lcom/wangzan101/mika/core/agent/GoalChecklist;", "deskReply", "deskTasks", "deskTool", "callId", "atMs", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/chat/ui/ExchangeStatus;ZLjava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;JLjava/lang/Long;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/wangzan101/mika/core/agent/GoalChecklist;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getGoal", "()Ljava/lang/String;", "getSteps", "()Ljava/util/List;", "getStatus", "()Lcom/wangzan101/mika/chat/ui/ExchangeStatus;", "getLive", "()Z", "getRunId", "getWaitingForModel", "getDraft", "getMemoryNotes", "getUsedMemory", "getSkillNotes", "getFiles", "getAudios", "getPhotos", "getStartedAt", "()J", "getElapsedMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getActivities", "getNotes", "()Ljava/util/Map;", "getLine", "getSteers", "getKeptPage", "getKeptPageClosed", "getStepActions", "getGoals", "()Lcom/wangzan101/mika/core/agent/GoalChecklist;", "getDeskReply", "getDeskTasks", "getDeskTool", "getCallId", "getAtMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/chat/ui/ExchangeStatus;ZLjava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;JLjava/lang/Long;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/wangzan101/mika/core/agent/GoalChecklist;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/wangzan101/mika/chat/ui/Exchange;", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Exchange {
    public static final int $stable = 8;
    private final List<RunEvent.Activity> activities;
    private final Long atMs;
    private final List<GeneratedAudio> audios;
    private final String callId;
    private final String deskReply;
    private final List<String> deskTasks;
    private final String deskTool;
    private final String draft;
    private final Long elapsedMs;
    private final List<SharedFile> files;
    private final String goal;
    private final GoalChecklist goals;
    private final String keptPage;
    private final String keptPageClosed;
    private final String line;
    private final boolean live;
    private final List<MemoryNote> memoryNotes;
    private final Map<Integer, String> notes;
    private final List<GeneratedPhoto> photos;
    private final String runId;
    private final List<SkillNote> skillNotes;
    private final long startedAt;
    private final ExchangeStatus status;
    private final List<SteerNote> steers;
    private final Map<Integer, List<StepAction>> stepActions;
    private final List<StepRow> steps;
    private final List<String> usedMemory;
    private final boolean waitingForModel;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final List<SkillNote> component10() {
        return this.skillNotes;
    }

    public final List<SharedFile> component11() {
        return this.files;
    }

    public final List<GeneratedAudio> component12() {
        return this.audios;
    }

    public final List<GeneratedPhoto> component13() {
        return this.photos;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getStartedAt() {
        return this.startedAt;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getElapsedMs() {
        return this.elapsedMs;
    }

    public final List<RunEvent.Activity> component16() {
        return this.activities;
    }

    public final Map<Integer, String> component17() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getLine() {
        return this.line;
    }

    public final List<SteerNote> component19() {
        return this.steers;
    }

    public final List<StepRow> component2() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getKeptPage() {
        return this.keptPage;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getKeptPageClosed() {
        return this.keptPageClosed;
    }

    public final Map<Integer, List<StepAction>> component22() {
        return this.stepActions;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final GoalChecklist getGoals() {
        return this.goals;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getDeskReply() {
        return this.deskReply;
    }

    public final List<String> component25() {
        return this.deskTasks;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getDeskTool() {
        return this.deskTool;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getCallId() {
        return this.callId;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExchangeStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getWaitingForModel() {
        return this.waitingForModel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDraft() {
        return this.draft;
    }

    public final List<MemoryNote> component8() {
        return this.memoryNotes;
    }

    public final List<String> component9() {
        return this.usedMemory;
    }

    public final Exchange copy(String goal, List<StepRow> steps, ExchangeStatus status, boolean live, String runId, boolean waitingForModel, String draft, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes, List<SharedFile> files, List<GeneratedAudio> audios, List<GeneratedPhoto> photos, long startedAt, Long elapsedMs, List<RunEvent.Activity> activities, Map<Integer, String> notes, String line, List<SteerNote> steers, String keptPage, String keptPageClosed, Map<Integer, ? extends List<StepAction>> stepActions, GoalChecklist goals, String deskReply, List<String> deskTasks, String deskTool, String callId, Long atMs) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(audios, "audios");
        Intrinsics.checkNotNullParameter(photos, "photos");
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(stepActions, "stepActions");
        Intrinsics.checkNotNullParameter(deskTasks, "deskTasks");
        return new Exchange(goal, steps, status, live, runId, waitingForModel, draft, memoryNotes, usedMemory, skillNotes, files, audios, photos, startedAt, elapsedMs, activities, notes, line, steers, keptPage, keptPageClosed, stepActions, goals, deskReply, deskTasks, deskTool, callId, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Exchange)) {
            return false;
        }
        Exchange exchange = (Exchange) other;
        return Intrinsics.areEqual(this.goal, exchange.goal) && Intrinsics.areEqual(this.steps, exchange.steps) && Intrinsics.areEqual(this.status, exchange.status) && this.live == exchange.live && Intrinsics.areEqual(this.runId, exchange.runId) && this.waitingForModel == exchange.waitingForModel && Intrinsics.areEqual(this.draft, exchange.draft) && Intrinsics.areEqual(this.memoryNotes, exchange.memoryNotes) && Intrinsics.areEqual(this.usedMemory, exchange.usedMemory) && Intrinsics.areEqual(this.skillNotes, exchange.skillNotes) && Intrinsics.areEqual(this.files, exchange.files) && Intrinsics.areEqual(this.audios, exchange.audios) && Intrinsics.areEqual(this.photos, exchange.photos) && this.startedAt == exchange.startedAt && Intrinsics.areEqual(this.elapsedMs, exchange.elapsedMs) && Intrinsics.areEqual(this.activities, exchange.activities) && Intrinsics.areEqual(this.notes, exchange.notes) && Intrinsics.areEqual(this.line, exchange.line) && Intrinsics.areEqual(this.steers, exchange.steers) && Intrinsics.areEqual(this.keptPage, exchange.keptPage) && Intrinsics.areEqual(this.keptPageClosed, exchange.keptPageClosed) && Intrinsics.areEqual(this.stepActions, exchange.stepActions) && Intrinsics.areEqual(this.goals, exchange.goals) && Intrinsics.areEqual(this.deskReply, exchange.deskReply) && Intrinsics.areEqual(this.deskTasks, exchange.deskTasks) && Intrinsics.areEqual(this.deskTool, exchange.deskTool) && Intrinsics.areEqual(this.callId, exchange.callId) && Intrinsics.areEqual(this.atMs, exchange.atMs);
    }

    public int hashCode() {
        int iHashCode = ((((((this.goal.hashCode() * 31) + this.steps.hashCode()) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.live)) * 31;
        String str = this.runId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.waitingForModel)) * 31;
        String str2 = this.draft;
        int iHashCode3 = (((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.memoryNotes.hashCode()) * 31) + this.usedMemory.hashCode()) * 31) + this.skillNotes.hashCode()) * 31) + this.files.hashCode()) * 31) + this.audios.hashCode()) * 31) + this.photos.hashCode()) * 31) + Long.hashCode(this.startedAt)) * 31;
        Long l = this.elapsedMs;
        int iHashCode4 = (((((((((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31) + this.activities.hashCode()) * 31) + this.notes.hashCode()) * 31) + this.line.hashCode()) * 31) + this.steers.hashCode()) * 31;
        String str3 = this.keptPage;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.keptPageClosed;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.stepActions.hashCode()) * 31;
        GoalChecklist goalChecklist = this.goals;
        int iHashCode7 = (iHashCode6 + (goalChecklist == null ? 0 : goalChecklist.hashCode())) * 31;
        String str5 = this.deskReply;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.deskTasks.hashCode()) * 31;
        String str6 = this.deskTool;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.callId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Long l2 = this.atMs;
        return iHashCode10 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "Exchange(goal=" + this.goal + ", steps=" + this.steps + ", status=" + this.status + ", live=" + this.live + ", runId=" + this.runId + ", waitingForModel=" + this.waitingForModel + ", draft=" + this.draft + ", memoryNotes=" + this.memoryNotes + ", usedMemory=" + this.usedMemory + ", skillNotes=" + this.skillNotes + ", files=" + this.files + ", audios=" + this.audios + ", photos=" + this.photos + ", startedAt=" + this.startedAt + ", elapsedMs=" + this.elapsedMs + ", activities=" + this.activities + ", notes=" + this.notes + ", line=" + this.line + ", steers=" + this.steers + ", keptPage=" + this.keptPage + ", keptPageClosed=" + this.keptPageClosed + ", stepActions=" + this.stepActions + ", goals=" + this.goals + ", deskReply=" + this.deskReply + ", deskTasks=" + this.deskTasks + ", deskTool=" + this.deskTool + ", callId=" + this.callId + ", atMs=" + this.atMs + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Exchange(String goal, List<StepRow> steps, ExchangeStatus status, boolean z, String str, boolean z2, String str2, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes, List<SharedFile> files, List<GeneratedAudio> audios, List<GeneratedPhoto> photos, long j, Long l, List<RunEvent.Activity> activities, Map<Integer, String> notes, String line, List<SteerNote> steers, String str3, String str4, Map<Integer, ? extends List<StepAction>> stepActions, GoalChecklist goalChecklist, String str5, List<String> deskTasks, String str6, String str7, Long l2) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(audios, "audios");
        Intrinsics.checkNotNullParameter(photos, "photos");
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(stepActions, "stepActions");
        Intrinsics.checkNotNullParameter(deskTasks, "deskTasks");
        this.goal = goal;
        this.steps = steps;
        this.status = status;
        this.live = z;
        this.runId = str;
        this.waitingForModel = z2;
        this.draft = str2;
        this.memoryNotes = memoryNotes;
        this.usedMemory = usedMemory;
        this.skillNotes = skillNotes;
        this.files = files;
        this.audios = audios;
        this.photos = photos;
        this.startedAt = j;
        this.elapsedMs = l;
        this.activities = activities;
        this.notes = notes;
        this.line = line;
        this.steers = steers;
        this.keptPage = str3;
        this.keptPageClosed = str4;
        this.stepActions = stepActions;
        this.goals = goalChecklist;
        this.deskReply = str5;
        this.deskTasks = deskTasks;
        this.deskTool = str6;
        this.callId = str7;
        this.atMs = l2;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final List<StepRow> getSteps() {
        return this.steps;
    }

    public final ExchangeStatus getStatus() {
        return this.status;
    }

    public final boolean getLive() {
        return this.live;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final boolean getWaitingForModel() {
        return this.waitingForModel;
    }

    public final String getDraft() {
        return this.draft;
    }

    public /* synthetic */ Exchange(String str, List list, ExchangeStatus exchangeStatus, boolean z, String str2, boolean z2, String str3, List list2, List list3, List list4, List list5, List list6, List list7, long j, Long l, List list8, Map map, String str4, List list9, String str5, String str6, Map map2, GoalChecklist goalChecklist, String str7, List list10, String str8, String str9, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, exchangeStatus, z, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? CollectionsKt.emptyList() : list2, (i & 256) != 0 ? CollectionsKt.emptyList() : list3, (i & 512) != 0 ? CollectionsKt.emptyList() : list4, (i & 1024) != 0 ? CollectionsKt.emptyList() : list5, (i & 2048) != 0 ? CollectionsKt.emptyList() : list6, (i & 4096) != 0 ? CollectionsKt.emptyList() : list7, (i & 8192) != 0 ? 0L : j, (i & 16384) != 0 ? null : l, (32768 & i) != 0 ? CollectionsKt.emptyList() : list8, (65536 & i) != 0 ? MapsKt.emptyMap() : map, (131072 & i) != 0 ? "" : str4, (262144 & i) != 0 ? CollectionsKt.emptyList() : list9, (524288 & i) != 0 ? null : str5, (1048576 & i) != 0 ? null : str6, (2097152 & i) != 0 ? MapsKt.emptyMap() : map2, (4194304 & i) != 0 ? null : goalChecklist, (8388608 & i) != 0 ? null : str7, (16777216 & i) != 0 ? CollectionsKt.emptyList() : list10, (33554432 & i) != 0 ? null : str8, (67108864 & i) != 0 ? null : str9, (i & 134217728) != 0 ? null : l2);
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

    public final List<SharedFile> getFiles() {
        return this.files;
    }

    public final List<GeneratedAudio> getAudios() {
        return this.audios;
    }

    public final List<GeneratedPhoto> getPhotos() {
        return this.photos;
    }

    public final long getStartedAt() {
        return this.startedAt;
    }

    public final Long getElapsedMs() {
        return this.elapsedMs;
    }

    public final List<RunEvent.Activity> getActivities() {
        return this.activities;
    }

    public final Map<Integer, String> getNotes() {
        return this.notes;
    }

    public final String getLine() {
        return this.line;
    }

    public final List<SteerNote> getSteers() {
        return this.steers;
    }

    public final String getKeptPage() {
        return this.keptPage;
    }

    public final String getKeptPageClosed() {
        return this.keptPageClosed;
    }

    public final Map<Integer, List<StepAction>> getStepActions() {
        return this.stepActions;
    }

    public final GoalChecklist getGoals() {
        return this.goals;
    }

    public final String getDeskReply() {
        return this.deskReply;
    }

    public final List<String> getDeskTasks() {
        return this.deskTasks;
    }

    public final String getDeskTool() {
        return this.deskTool;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final Long getAtMs() {
        return this.atMs;
    }
}
