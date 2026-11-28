package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskCenterState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/task/SteerNote;", "", "id", "", "text", "state", "Lcom/wangzan101/mika/task/SteerState;", "interrupted", "finished", "remote", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/task/SteerState;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getText", "getState", "()Lcom/wangzan101/mika/task/SteerState;", "getInterrupted", "getFinished", "getRemote", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SteerNote {
    public static final int $stable = 0;
    private final String finished;
    private final String id;
    private final String interrupted;
    private final boolean remote;
    private final SteerState state;
    private final String text;

    public static /* synthetic */ SteerNote copy$default(SteerNote steerNote, String str, String str2, SteerState steerState, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = steerNote.id;
        }
        if ((i & 2) != 0) {
            str2 = steerNote.text;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            steerState = steerNote.state;
        }
        SteerState steerState2 = steerState;
        if ((i & 8) != 0) {
            str3 = steerNote.interrupted;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = steerNote.finished;
        }
        String str7 = str4;
        if ((i & 32) != 0) {
            z = steerNote.remote;
        }
        return steerNote.copy(str, str5, steerState2, str6, str7, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SteerState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInterrupted() {
        return this.interrupted;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFinished() {
        return this.finished;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getRemote() {
        return this.remote;
    }

    public final SteerNote copy(String id, String text, SteerState state, String interrupted, String finished, boolean remote) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(state, "state");
        return new SteerNote(id, text, state, interrupted, finished, remote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SteerNote)) {
            return false;
        }
        SteerNote steerNote = (SteerNote) other;
        return Intrinsics.areEqual(this.id, steerNote.id) && Intrinsics.areEqual(this.text, steerNote.text) && this.state == steerNote.state && Intrinsics.areEqual(this.interrupted, steerNote.interrupted) && Intrinsics.areEqual(this.finished, steerNote.finished) && this.remote == steerNote.remote;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + this.state.hashCode()) * 31;
        String str = this.interrupted;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.finished;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.remote);
    }

    public String toString() {
        return "SteerNote(id=" + this.id + ", text=" + this.text + ", state=" + this.state + ", interrupted=" + this.interrupted + ", finished=" + this.finished + ", remote=" + this.remote + ")";
    }

    public SteerNote(String id, String text, SteerState state, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(state, "state");
        this.id = id;
        this.text = text;
        this.state = state;
        this.interrupted = str;
        this.finished = str2;
        this.remote = z;
    }

    public /* synthetic */ SteerNote(String str, String str2, SteerState steerState, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, steerState, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z);
    }

    public final String getFinished() {
        return this.finished;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInterrupted() {
        return this.interrupted;
    }

    public final SteerState getState() {
        return this.state;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getRemote() {
        return this.remote;
    }
}
