package com.wangzan101.mika.takeover;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.tool.HandBack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Takeover.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\rH&J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H&J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017H¦@¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0010H&J\u0016\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH¦@¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0010H&J \u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u0004\u0018\u00010\u00172\u0006\u0010#\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\rH\u0016¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/takeover/TakeoverPort;", "", "agentTopTask", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetTask", "targetPackage", "", "packageOf", "taskId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayOf", "moveToMain", "", "moveBack", "setSound", "", "packageName", "on", "unmute", "muteAgain", "watchInput", "handoverActivity", "Lcom/wangzan101/mika/takeover/HandoverActivity;", "stopWatching", "resume", "result", "Lcom/wangzan101/mika/core/tool/HandBack;", "(Lcom/wangzan101/mika/core/tool/HandBack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "showWeb", HelperHandoff.KEY_REASON, "key", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "returnWeb", "loggedIn", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webBusy", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TakeoverPort {
    Object agentTopTask(Continuation<? super Integer> continuation);

    void cancel();

    Object displayOf(int i, Continuation<? super Integer> continuation);

    Object handoverActivity(Continuation<? super HandoverActivity> continuation);

    Object moveBack(int i, Continuation<? super Boolean> continuation);

    Object moveToMain(int i, Continuation<? super Boolean> continuation);

    void muteAgain(String packageName);

    Object packageOf(int i, Continuation<? super String> continuation);

    Object resume(HandBack handBack, Continuation<? super Unit> continuation);

    Object returnWeb(boolean z, Continuation<? super HandoverActivity> continuation);

    void setSound(String packageName, boolean on);

    Object showWeb(String str, int i, Continuation<? super Boolean> continuation);

    void stopWatching();

    String targetPackage();

    Object targetTask(Continuation<? super Integer> continuation);

    void unmute(String packageName);

    void watchInput(String packageName);

    boolean webBusy();

    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object returnWeb(TakeoverPort takeoverPort, boolean z, Continuation<? super HandoverActivity> continuation) {
            return null;
        }

        public static Object showWeb(TakeoverPort takeoverPort, String str, int i, Continuation<? super Boolean> continuation) {
            return null;
        }

        public static boolean webBusy(TakeoverPort takeoverPort) {
            return false;
        }

        public static void unmute(TakeoverPort takeoverPort, String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            takeoverPort.setSound(packageName, true);
        }

        public static void muteAgain(TakeoverPort takeoverPort, String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            takeoverPort.setSound(packageName, false);
        }
    }
}
