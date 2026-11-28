package com.wangzan101.mika.record;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.run.trace.RunTrace;
import com.wangzan101.mika.core.run.trace.TraceStore;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailedTraces.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nJ\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0017J\r\u0010\u001c\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u001dJ\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020!¢\u0006\u0002\u0010\"R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/record/DetailedTraces;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "limitMiB", "", "getLimitMiB", "()I", "store", "Lcom/wangzan101/mika/core/run/trace/TraceStore;", "getStore", "()Lcom/wangzan101/mika/core/run/trace/TraceStore;", "setLimitMiB", "", "limit", "generation", "", PocketGuardManager.ENABLED, "", "getEnabled", "()Z", "setEnabled", "on", "ticket", "()Ljava/lang/Long;", RootControl.KEY_START, "Lcom/wangzan101/mika/core/run/trace/RunTrace;", "runId", "", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/wangzan101/mika/core/run/trace/RunTrace;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DetailedTraces {
    private long generation;
    private final SharedPreferences prefs;
    private final TraceStore store;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final boolean supportedBuild = false;

    /* JADX INFO: compiled from: DetailedTraces.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/record/DetailedTraces$Companion;", "", "<init>", "()V", "supportedBuild", "", "getSupportedBuild", "()Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getSupportedBuild() {
            return DetailedTraces.supportedBuild;
        }
    }

    public DetailedTraces(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences("trace_settings", 0);
        this.store = new TraceStore(new File(context.getNoBackupFilesDir(), "harness-traces"), 0, ((long) getLimitMiB()) * 1048576, 2, null);
    }

    public final int getLimitMiB() {
        return this.prefs.getInt("limit_mib", 100);
    }

    public final TraceStore getStore() {
        return this.store;
    }

    public final synchronized void setLimitMiB(int limit) {
        try {
            if (limit <= 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.store.setStorageLimit(((long) limit) * 1048576);
            this.prefs.edit().putInt("limit_mib", limit).apply();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean getEnabled() {
        return supportedBuild && this.prefs.getBoolean(PocketGuardManager.ENABLED, false);
    }

    public final synchronized void setEnabled(boolean on) {
        if (supportedBuild && on != getEnabled()) {
            this.generation++;
            this.prefs.edit().putBoolean(PocketGuardManager.ENABLED, on).apply();
            if (!on) {
                this.store.stopAll();
            }
        }
    }

    public final synchronized Long ticket() {
        Long lValueOf;
        lValueOf = Long.valueOf(this.generation);
        lValueOf.longValue();
        if (!getEnabled()) {
            lValueOf = null;
        }
        return lValueOf;
    }

    public final synchronized RunTrace start(Long ticket, String runId) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        return (ticket != null && ticket.longValue() == this.generation && getEnabled()) ? this.store.start(runId) : null;
    }
}
