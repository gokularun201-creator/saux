package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/tool/ScriptResult;", "", "exitCode", "", "stdout", "", "stderr", "timedOut", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getExitCode", "()I", "getStdout", "()Ljava/lang/String;", "getStderr", "getTimedOut", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScriptResult {
    private final int exitCode;
    private final String stderr;
    private final String stdout;
    private final boolean timedOut;

    public static /* synthetic */ ScriptResult copy$default(ScriptResult scriptResult, int i, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = scriptResult.exitCode;
        }
        if ((i2 & 2) != 0) {
            str = scriptResult.stdout;
        }
        if ((i2 & 4) != 0) {
            str2 = scriptResult.stderr;
        }
        if ((i2 & 8) != 0) {
            z = scriptResult.timedOut;
        }
        return scriptResult.copy(i, str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getExitCode() {
        return this.exitCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStdout() {
        return this.stdout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStderr() {
        return this.stderr;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getTimedOut() {
        return this.timedOut;
    }

    public final ScriptResult copy(int exitCode, String stdout, String stderr, boolean timedOut) {
        Intrinsics.checkNotNullParameter(stdout, "stdout");
        Intrinsics.checkNotNullParameter(stderr, "stderr");
        return new ScriptResult(exitCode, stdout, stderr, timedOut);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScriptResult)) {
            return false;
        }
        ScriptResult scriptResult = (ScriptResult) other;
        return this.exitCode == scriptResult.exitCode && Intrinsics.areEqual(this.stdout, scriptResult.stdout) && Intrinsics.areEqual(this.stderr, scriptResult.stderr) && this.timedOut == scriptResult.timedOut;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.exitCode) * 31) + this.stdout.hashCode()) * 31) + this.stderr.hashCode()) * 31) + Boolean.hashCode(this.timedOut);
    }

    public String toString() {
        return "ScriptResult(exitCode=" + this.exitCode + ", stdout=" + this.stdout + ", stderr=" + this.stderr + ", timedOut=" + this.timedOut + ")";
    }

    public ScriptResult(int i, String stdout, String stderr, boolean z) {
        Intrinsics.checkNotNullParameter(stdout, "stdout");
        Intrinsics.checkNotNullParameter(stderr, "stderr");
        this.exitCode = i;
        this.stdout = stdout;
        this.stderr = stderr;
        this.timedOut = z;
    }

    public final int getExitCode() {
        return this.exitCode;
    }

    public final String getStderr() {
        return this.stderr;
    }

    public final String getStdout() {
        return this.stdout;
    }

    public final boolean getTimedOut() {
        return this.timedOut;
    }
}
