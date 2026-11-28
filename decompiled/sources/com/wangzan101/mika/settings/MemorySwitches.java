package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MemorySettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/settings/MemorySwitches;", "", "useMemory", "", "autoRemember", "learnSkills", "rememberTasks", "inferMemories", "<init>", "(ZZZZZ)V", "getUseMemory", "()Z", "getAutoRemember", "getLearnSkills", "getRememberTasks", "getInferMemories", "taskMemoryEnabled", "getTaskMemoryEnabled", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemorySwitches {
    public static final int $stable = 0;
    private final boolean autoRemember;
    private final boolean inferMemories;
    private final boolean learnSkills;
    private final boolean rememberTasks;
    private final boolean useMemory;

    public MemorySwitches() {
        this(false, false, false, false, false, 31, null);
    }

    public static /* synthetic */ MemorySwitches copy$default(MemorySwitches memorySwitches, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 1) != 0) {
            z = memorySwitches.useMemory;
        }
        if ((i & 2) != 0) {
            z2 = memorySwitches.autoRemember;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = memorySwitches.learnSkills;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = memorySwitches.rememberTasks;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            z5 = memorySwitches.inferMemories;
        }
        return memorySwitches.copy(z, z6, z7, z8, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUseMemory() {
        return this.useMemory;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAutoRemember() {
        return this.autoRemember;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLearnSkills() {
        return this.learnSkills;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRememberTasks() {
        return this.rememberTasks;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getInferMemories() {
        return this.inferMemories;
    }

    public final MemorySwitches copy(boolean useMemory, boolean autoRemember, boolean learnSkills, boolean rememberTasks, boolean inferMemories) {
        return new MemorySwitches(useMemory, autoRemember, learnSkills, rememberTasks, inferMemories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemorySwitches)) {
            return false;
        }
        MemorySwitches memorySwitches = (MemorySwitches) other;
        return this.useMemory == memorySwitches.useMemory && this.autoRemember == memorySwitches.autoRemember && this.learnSkills == memorySwitches.learnSkills && this.rememberTasks == memorySwitches.rememberTasks && this.inferMemories == memorySwitches.inferMemories;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.useMemory) * 31) + Boolean.hashCode(this.autoRemember)) * 31) + Boolean.hashCode(this.learnSkills)) * 31) + Boolean.hashCode(this.rememberTasks)) * 31) + Boolean.hashCode(this.inferMemories);
    }

    public String toString() {
        return "MemorySwitches(useMemory=" + this.useMemory + ", autoRemember=" + this.autoRemember + ", learnSkills=" + this.learnSkills + ", rememberTasks=" + this.rememberTasks + ", inferMemories=" + this.inferMemories + ")";
    }

    public MemorySwitches(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.useMemory = z;
        this.autoRemember = z2;
        this.learnSkills = z3;
        this.rememberTasks = z4;
        this.inferMemories = z5;
    }

    public /* synthetic */ MemorySwitches(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4, (i & 16) != 0 ? false : z5);
    }

    public final boolean getUseMemory() {
        return this.useMemory;
    }

    public final boolean getAutoRemember() {
        return this.autoRemember;
    }

    public final boolean getLearnSkills() {
        return this.learnSkills;
    }

    public final boolean getRememberTasks() {
        return this.rememberTasks;
    }

    public final boolean getInferMemories() {
        return this.inferMemories;
    }

    public final boolean getTaskMemoryEnabled() {
        return this.useMemory && this.rememberTasks;
    }
}
