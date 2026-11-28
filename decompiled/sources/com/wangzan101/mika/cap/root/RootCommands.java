package com.wangzan101.mika.cap.root;

import android.os.SystemClock;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.root.RootCommandClass;
import com.wangzan101.mika.core.cap.root.RootPort;
import com.wangzan101.mika.core.cap.root.RootRun;
import com.wangzan101.mika.core.device.shell.RootCommandSession;
import com.wangzan101.mika.core.device.shell.SuAnswer;
import com.wangzan101.mika.core.device.shell.SuProbe;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RootCommands.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B;\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00182\u0018\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00180\u001aH\u0002J\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001a\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u0003H\u0002J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/cap/root/RootCommands;", "Lcom/wangzan101/mika/core/cap/root/RootPort;", "su", "Lkotlin/Function0;", "", "allowed", "", "refused", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/device/shell/SuAnswer;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "run", "Lcom/wangzan101/mika/core/cap/root/RootRun;", "command", "timeoutMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Ljava/lang/Process;", "script", "awaitOutput", "Lkotlin/Pair;", "output", "Ljava/util/concurrent/CompletableFuture;", "onThread", ExifInterface.GPS_DIRECTION_TRUE, "block", "drain", "stream", "Ljava/io/InputStream;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootCommands implements RootPort {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String MARK = "__mika_root_ok__";

    @Deprecated
    public static final int MAX_BYTES = 1048576;

    @Deprecated
    public static final long STOP_GRACE_MS = 2000;
    private final Function0<Boolean> allowed;
    private final Function1<SuAnswer, Unit> refused;
    private final Function0<String> su;

    /* JADX WARN: Multi-variable type inference failed */
    public RootCommands(Function0<String> su, Function0<Boolean> allowed, Function1<? super SuAnswer, Unit> refused) {
        Intrinsics.checkNotNullParameter(su, "su");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        Intrinsics.checkNotNullParameter(refused, "refused");
        this.su = su;
        this.allowed = allowed;
        this.refused = refused;
    }

    @Override // com.wangzan101.mika.core.cap.root.RootPort
    public Object run(final String str, final long j, Continuation<? super RootRun> continuation) {
        return InterruptibleKt.runInterruptible(Dispatchers.getIO(), new Function0() { // from class: com.wangzan101.mika.cap.root.RootCommands$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootCommands.run$lambda$6(this.f$0, j, str);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RootRun run$lambda$6(final RootCommands rootCommands, long j, String str) throws InterruptedException {
        Object objM9749constructorimpl;
        if (!rootCommands.allowed.invoke().booleanValue()) {
            return RootRun.Denied.INSTANCE;
        }
        String strInvoke = rootCommands.su.invoke();
        if (strInvoke == null) {
            RootRun.Unavailable unavailable = RootRun.Unavailable.INSTANCE;
            rootCommands.refused.invoke(null);
            return unavailable;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(new ProcessBuilder(SuProbe.INSTANCE.rootArgs(strInvoke, rootCommands.script(str))).start());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            RootRun.Denied denied = RootRun.Denied.INSTANCE;
            rootCommands.refused.invoke(SuAnswer.Denied);
            return denied;
        }
        final Process process = (Process) objM9749constructorimpl;
        CompletableFuture<Pair<String, Long>> completableFutureOnThread = rootCommands.onThread(new Function0() { // from class: com.wangzan101.mika.cap.root.RootCommands$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootCommands.run$lambda$6$lambda$4(this.f$0, process);
            }
        });
        CompletableFuture<Pair<String, Long>> completableFutureOnThread2 = rootCommands.onThread(new Function0() { // from class: com.wangzan101.mika.cap.root.RootCommands$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootCommands.run$lambda$6$lambda$5(this.f$0, process);
            }
        });
        try {
            boolean zWaitFor = process.waitFor(j, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNull(process);
            rootCommands.stop(process);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            Pair<String, Long> pairAwaitOutput = rootCommands.awaitOutput(completableFutureOnThread);
            String strComponent1 = pairAwaitOutput.component1();
            long jLongValue = pairAwaitOutput.component2().longValue();
            Pair<String, Long> pairAwaitOutput2 = rootCommands.awaitOutput(completableFutureOnThread2);
            String strComponent2 = pairAwaitOutput2.component1();
            long jLongValue2 = pairAwaitOutput2.component2().longValue();
            if (!StringsKt.startsWith$default(strComponent1, MARK, false, 2, (Object) null)) {
                SuAnswer suAnswer = !zWaitFor ? SuAnswer.NoAnswer : SuAnswer.Denied;
                rootCommands.refused.invoke(suAnswer);
                return suAnswer == SuAnswer.NoAnswer ? RootRun.NoAnswer.INSTANCE : RootRun.Denied.INSTANCE;
            }
            return new RootRun.Done(zWaitFor ? process.exitValue() : -1, !zWaitFor, StringsKt.removePrefix(StringsKt.removePrefix(strComponent1, (CharSequence) MARK), (CharSequence) StringUtils.LF), strComponent2, jLongValue + jLongValue2, jElapsedRealtime2);
        } catch (Throwable th2) {
            Intrinsics.checkNotNull(process);
            rootCommands.stop(process);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair run$lambda$6$lambda$4(RootCommands rootCommands, Process process) {
        InputStream inputStream = process.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return rootCommands.drain(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair run$lambda$6$lambda$5(RootCommands rootCommands, Process process) {
        InputStream errorStream = process.getErrorStream();
        Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
        return rootCommands.drain(errorStream);
    }

    private final void stop(Process p) {
        try {
            Result.Companion companion = Result.INSTANCE;
            RootCommands rootCommands = this;
            p.getOutputStream().close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        long jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(2000L);
        boolean z = false;
        while (p.isAlive()) {
            try {
                long jNanoTime2 = jNanoTime - System.nanoTime();
                if (jNanoTime2 <= 0) {
                    p.destroyForcibly();
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
                try {
                    if (p.waitFor(jNanoTime2, TimeUnit.NANOSECONDS)) {
                        if (z) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                        return;
                    }
                } catch (InterruptedException unused) {
                    z = true;
                }
            } catch (Throwable th2) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final String script(String command) {
        String str;
        byte[] bytes = command.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        if (RootCommandClass.INSTANCE.classify(command) == RootCommandClass.Kind.ReadOnly) {
            str = "export PATH=/system/bin; ";
        } else {
            str = "";
        }
        return str + "echo __mika_root_ok__; c=\"$(echo " + strEncodeToString + " | base64 -d)\"; " + RootCommandSession.INSTANCE.getAndroidScript();
    }

    private final Pair<String, Long> awaitOutput(CompletableFuture<Pair<String, Long>> output) throws InterruptedException {
        try {
            Pair<String, Long> pair = output.get(2L, TimeUnit.SECONDS);
            Intrinsics.checkNotNull(pair);
            return pair;
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception unused) {
            return TuplesKt.to("", 0L);
        }
    }

    private final <T> CompletableFuture<T> onThread(final Function0<? extends T> block) {
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.cap.root.RootCommands$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RootCommands.onThread$lambda$12$lambda$10(block, completableFuture);
            }
        }, "mika-root");
        thread.setDaemon(true);
        thread.start();
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onThread$lambda$12$lambda$10(Function0 function0, CompletableFuture completableFuture) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl == null) {
            completableFuture.complete(objM9749constructorimpl);
        } else {
            completableFuture.completeExceptionally(thM9752exceptionOrNullimpl);
        }
    }

    private final Pair<String, Long> drain(InputStream stream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        long j = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            RootCommands rootCommands = this;
            while (true) {
                int i = stream.read(bArr);
                if (i < 0) {
                    break;
                }
                int iMin = Math.min(i, 1048576 - byteArrayOutputStream.size());
                if (iMin > 0) {
                    byteArrayOutputStream.write(bArr, 0, iMin);
                }
                j += (long) (i - iMin);
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return TuplesKt.to(byteArrayOutputStream.toString(Charsets.UTF_8.name()), Long.valueOf(j));
    }

    /* JADX INFO: compiled from: RootCommands.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/cap/root/RootCommands$Companion;", "", "<init>", "()V", "MARK", "", "MAX_BYTES", "", "STOP_GRACE_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
