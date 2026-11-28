package com.wangzan101.mika.cap.sandbox;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.sandbox.SandboxService;
import com.wangzan101.mika.settings.FeatureFlags;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: RuntimePreparer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000bJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011J/\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\f\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/RuntimePreparer;", "", "<init>", "()V", "TAG", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "job", "Lkotlinx/coroutines/Job;", "failed", "", "current", "getCurrent", "()Lkotlinx/coroutines/Job;", "ensure", "context", "Landroid/content/Context;", "retryFailed", "stop", "", "needsWork", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "installed", "bundled", "skipBroken", "needsWork$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RuntimePreparer {
    private static final String TAG = "RuntimePreparer";
    private static volatile boolean failed;
    private static volatile Job job;
    public static final RuntimePreparer INSTANCE = new RuntimePreparer();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    public static final int $stable = 8;

    private RuntimePreparer() {
    }

    public final Job getCurrent() {
        Job job2 = job;
        if (job2 == null || !job2.isActive()) {
            return null;
        }
        return job2;
    }

    public static /* synthetic */ Job ensure$default(RuntimePreparer runtimePreparer, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return runtimePreparer.ensure(context, z);
    }

    public final synchronized Job ensure(Context context, boolean retryFailed) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
            return null;
        }
        Job current = getCurrent();
        if (current != null) {
            return current;
        }
        Context applicationContext = context.getApplicationContext();
        SandboxState.Companion companion = SandboxState.INSTANCE;
        Intrinsics.checkNotNull(applicationContext);
        SandboxState sandboxState = companion.get(applicationContext);
        if (!needsWork$app_release(sandboxState.getStatus().getValue(), sandboxState.getInstalledVersion(), BundledRuntime.VERSION, failed && !retryFailed)) {
            return null;
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new RuntimePreparer$ensure$j$1(applicationContext, null), 3, null);
        job = jobLaunch$default;
        try {
            SandboxForeground.INSTANCE.start$app_release(applicationContext);
        } catch (Exception e) {
            Log.i(TAG, "preparing without the foreground notification: " + e);
        }
        return jobLaunch$default;
    }

    public final synchronized void stop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Job job2 = job;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        job = null;
        context.getApplicationContext().stopService(new Intent(context.getApplicationContext(), (Class<?>) SandboxService.class));
    }

    public final boolean needsWork$app_release(SandboxStatus status, String installed, String bundled, boolean skipBroken) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(bundled, "bundled");
        if ((status instanceof SandboxStatus.Unsupported) || (status instanceof SandboxStatus.Installing)) {
            return false;
        }
        if (status instanceof SandboxStatus.Ready) {
            if (Intrinsics.areEqual(installed, bundled)) {
                return false;
            }
        } else if (!Intrinsics.areEqual(status, SandboxStatus.NotInstalled.INSTANCE)) {
            if (!(status instanceof SandboxStatus.Broken)) {
                throw new NoWhenBranchMatchedException();
            }
            if (skipBroken) {
                return false;
            }
        }
        return true;
    }
}
