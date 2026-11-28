package com.wangzan101.mika.cap.phone.shell;

import android.os.Bundle;
import android.util.Log;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ShellExecOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a#\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\u0010\n\u001a%\u0010\u0007\u001a\u00020\u0004*\u00020\u00022\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\f\"\u00020\u0006H\u0000¢\u0006\u0002\u0010\r\u001a1\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f*\u00020\u00022\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\f\"\u00020\u0006H\u0000¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"commandResult", "Landroid/os/Bundle;", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "code", "", "output", "", "exec", "command", "displayId", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;Ljava/lang/Integer;)Landroid/os/Bundle;", "cmd", "", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;[Ljava/lang/String;)I", "sh", "Lkotlin/Pair;", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;[Ljava/lang/String;)Lkotlin/Pair;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShellExecOpsKt {
    public static final Bundle commandResult(ShellService shellService, int i, String output) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(output, "output");
        Bundle bundle = new Bundle();
        bundle.putInt("exitCode", i);
        bundle.putString("output", output);
        return bundle;
    }

    public static final Bundle exec(final ShellService shellService, String command, Integer num) throws InterruptedException, UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(command, "command");
        if (StringsKt.isBlank(command) || command.length() > 4000) {
            return commandResult(shellService, -1, "Invalid command length.");
        }
        try {
            ProcessBuilder processBuilderRedirectErrorStream = new ProcessBuilder("/system/bin/sh", "-c", command).redirectErrorStream(true);
            if (num != null) {
                Map<String, String> mapEnvironment = processBuilderRedirectErrorStream.environment();
                Intrinsics.checkNotNullExpressionValue(mapEnvironment, "environment(...)");
                mapEnvironment.put("MIKA_DISPLAY_ID", num.toString());
            }
            final Process processStart = processBuilderRedirectErrorStream.start();
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.ShellExecOpsKt$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ShellExecOpsKt.exec$lambda$4(shellService, processStart, byteArrayOutputStream);
                }
            });
            thread.setDaemon(true);
            thread.start();
            boolean zWaitFor = processStart.waitFor(10L, TimeUnit.SECONDS);
            if (!zWaitFor) {
                processStart.destroyForcibly();
            }
            thread.join(1000L);
            return commandResult(shellService, zWaitFor ? processStart.exitValue() : -1, byteArrayOutputStream.toString(Charsets.UTF_8.name()) + (byteArrayOutputStream.size() >= 65536 ? "\n[output truncated]" : ""));
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Command could not start.";
            }
            return commandResult(shellService, -1, message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void exec$lambda$4(ShellService shellService, Process process, ByteArrayOutputStream byteArrayOutputStream) {
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStream = process.getInputStream();
            try {
                InputStream inputStream2 = inputStream;
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStream2.read(bArr);
                    if (i >= 0) {
                        if (byteArrayOutputStream.size() < 65536) {
                            byteArrayOutputStream.write(bArr, 0, Math.min(i, 65536 - byteArrayOutputStream.size()));
                        }
                    } else {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, null);
                        Result.m9749constructorimpl(Unit.INSTANCE);
                        return;
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
    }

    public static final int exec(ShellService shellService, String... cmd) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        return sh(shellService, (String[]) Arrays.copyOf(cmd, cmd.length)).getFirst().intValue();
    }

    public static final Pair<Integer, String> sh(final ShellService shellService, String... cmd) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        try {
            final Process processStart = new ProcessBuilder((String[]) Arrays.copyOf(cmd, cmd.length)).redirectErrorStream(true).start();
            final AtomicReference atomicReference = new AtomicReference("");
            Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.ShellExecOpsKt$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ShellExecOpsKt.sh$lambda$7(atomicReference, shellService, processStart);
                }
            });
            thread.setDaemon(true);
            thread.start();
            if (!processStart.waitFor(10L, TimeUnit.SECONDS)) {
                processStart.destroyForcibly();
                Log.w(ShellService.TAG, "exec " + ArraysKt.joinToString$default(cmd, StringUtils.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " timed out");
                return TuplesKt.to(-1, "");
            }
            thread.join(1000L);
            return TuplesKt.to(Integer.valueOf(processStart.exitValue()), atomicReference.get());
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "exec " + ArraysKt.joinToString$default(cmd, StringUtils.SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + " failed", th);
            return TuplesKt.to(-1, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh$lambda$7(AtomicReference atomicReference, ShellService shellService, Process process) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStream = process.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            objM9749constructorimpl = Result.m9749constructorimpl(TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = "";
        }
        atomicReference.set(objM9749constructorimpl);
    }
}
