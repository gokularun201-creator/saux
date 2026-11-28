package com.wangzan101.mika.cap.phone.setup;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.device.shell.SuAnswer;
import com.wangzan101.mika.core.device.shell.SuProbe;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: RootShell.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0012J \u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\t¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/RootShell;", "", "<init>", "()V", "su", "", "ask", "Lcom/wangzan101/mika/core/device/shell/SuAnswer;", HelperHandoff.KEY_UID, "", "timeoutMs", "", RootControl.KEY_START, "Ljava/lang/Process;", "args", "", "readUid", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Ljava/lang/Process;J)Ljava/lang/Integer;", "onThread", "Ljava/util/concurrent/CompletableFuture;", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "collect", "stream", "Ljava/io/InputStream;", "max", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootShell {
    public static final int $stable = 0;
    public static final RootShell INSTANCE = new RootShell();

    private RootShell() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean su$lambda$1(String it) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(new File(it).exists()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final String su() {
        return SuProbe.INSTANCE.find(System.getenv("PATH"), new Function1() { // from class: com.wangzan101.mika.cap.phone.setup.RootShell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RootShell.su$lambda$1((String) obj));
            }
        });
    }

    public final SuAnswer ask(int uid, long timeoutMs) throws InterruptedException {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        String strSu = su();
        if (strSu == null) {
            return null;
        }
        SuProbe suProbe = SuProbe.INSTANCE;
        List<String> listRootArgs = uid == 0 ? suProbe.rootArgs(strSu, "id") : suProbe.shellArgs(strSu, "id");
        try {
            Result.Companion companion = Result.INSTANCE;
            RootShell rootShell = this;
            objM9749constructorimpl = Result.m9749constructorimpl(start(listRootArgs));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            return SuAnswer.Denied;
        }
        Process process = (Process) objM9749constructorimpl;
        InputStream inputStream = process.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        CompletableFuture completableFutureCollect$default = collect$default(this, inputStream, 0, 2, null);
        boolean zWaitFor = process.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
        if (!zWaitFor) {
            process.destroyForcibly();
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            RootShell rootShell2 = this;
            objM9749constructorimpl2 = Result.m9749constructorimpl((String) completableFutureCollect$default.get(1L, TimeUnit.SECONDS));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = "";
        }
        String str = (String) objM9749constructorimpl2;
        SuProbe suProbe2 = SuProbe.INSTANCE;
        Intrinsics.checkNotNull(str);
        return suProbe2.answer(str, !zWaitFor, uid);
    }

    public final Process start(List<String> args) throws IOException {
        Intrinsics.checkNotNullParameter(args, "args");
        validateArgs(args);
        Process processStart = new ProcessBuilder(args).redirectErrorStream(true).start();
        Intrinsics.checkNotNullExpressionValue(processStart, "start(...)");
        return processStart;
    }

    /**
     * Confines su access to pre-approved internal daemon/probe operations and blocks
     * shell metacharacter injection in ProcessBuilder arguments (#12).
     */
    public static void validateArgs(List<String> args) {
        if (args == null || args.isEmpty()) {
            throw new IllegalArgumentException("Process arguments must not be empty");
        }
        for (String arg : args) {
            if (arg == null || arg.isEmpty() || arg.indexOf('\0') >= 0) {
                throw new SecurityException("Invalid or null-byte process argument");
            }
        }
        String exeName = new File(args.get(0)).getName();
        if ("su".equals(exeName)) {
            if (!isApprovedInternalSuInvocation(args)) {
                Log.w("MikaRootShell", "Blocked unauthorized su invocation: " + args.get(0));
                throw new SecurityException("Unauthorized su invocation blocked by RootShell");
            }
            return;
        }
        for (int i = 1; i < args.size(); i++) {
            validateRawArg(args.get(i));
        }
    }

    public static void validateRawArg(String arg) {
        if (arg == null || arg.indexOf('\0') >= 0 || arg.indexOf('\n') >= 0 || arg.indexOf('\r') >= 0) {
            throw new SecurityException("Rejected control characters in command argument");
        }
        String[] forbidden = {";", "&&", "||", "`", "|", "$("};
        for (String token : forbidden) {
            if (arg.contains(token)) {
                Log.w("MikaRootShell", "Blocked dangerous shell operator in argument: " + token);
                throw new SecurityException("Shell injection operator blocked: " + token);
            }
        }
    }

    private static boolean isApprovedInternalSuInvocation(List<String> args) {
        int size = args.size();
        if (size >= 3 && "-c".equals(args.get(size - 2))) {
            String cmd = args.get(size - 1);
            if ("id".equals(cmd)) {
                return true;
            }
            if (cmd != null && cmd.contains("HelperHandoff") && cmd.indexOf('`') < 0 && !cmd.contains("$(")) {
                return true;
            }
        }
        return false;
    }

    public final Integer readUid(final Process p, long timeoutMs) {
        Intrinsics.checkNotNullParameter(p, "p");
        return (Integer) onThread(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.RootShell$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootShell.readUid$lambda$7(p);
            }
        }).get(timeoutMs, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer readUid$lambda$7(Process process) {
        InputStream inputStream = process.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
        final BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        Sequence sequenceGenerateSequence = SequencesKt.generateSequence(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.RootShell$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootShell.readUid$lambda$7$lambda$6(bufferedReader);
            }
        });
        SuProbe suProbe = SuProbe.INSTANCE;
        Iterator it = sequenceGenerateSequence.iterator();
        while (it.hasNext()) {
            Integer numUid = suProbe.uid((String) it.next());
            if (numUid != null) {
                return numUid;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String readUid$lambda$7$lambda$6(BufferedReader bufferedReader) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(bufferedReader.readLine());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (String) objM9749constructorimpl;
    }

    public final <T> CompletableFuture<T> onThread(final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.cap.phone.setup.RootShell$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                RootShell.onThread$lambda$12$lambda$10(block, completableFuture);
            }
        }, "mika-su");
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

    public static /* synthetic */ CompletableFuture collect$default(RootShell rootShell, InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 16384;
        }
        return rootShell.collect(inputStream, i);
    }

    public final CompletableFuture<String> collect(final InputStream stream, final int max) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        return onThread(new Function0() { // from class: com.wangzan101.mika.cap.phone.setup.RootShell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootShell.collect$lambda$14(stream, max);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String collect$lambda$14(InputStream inputStream, int i) throws UnsupportedEncodingException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        try {
            Result.Companion companion = Result.INSTANCE;
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 < 0) {
                    break;
                }
                if (byteArrayOutputStream.size() < i) {
                    byteArrayOutputStream.write(bArr, 0, Math.min(i2, i - byteArrayOutputStream.size()));
                }
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String string = byteArrayOutputStream.toString(Charsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
