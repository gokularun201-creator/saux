package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.shell.AppAudioKey;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRecovery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/task/ShellAudio;", "Lcom/wangzan101/mika/task/AudioPort;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "<init>", "(Lcom/wangzan101/mika/shell/IMikaShell;)V", "mode", "", "packageName", "mute", "", "setMode", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellAudio implements AudioPort {
    public static final int $stable = 8;
    private final IMikaShell shell;

    public ShellAudio(IMikaShell shell) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        this.shell = shell;
    }

    @Override // com.wangzan101.mika.task.AudioPort
    public String mode(String packageName) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellAudio shellAudio = this;
            Pair<String, Integer> pair = AppAudioKey.INSTANCE.parse(packageName);
            if (pair == null) {
                return null;
            }
            String strComponent1 = pair.component1();
            Integer numComponent2 = pair.component2();
            objM9749constructorimpl = Result.m9749constructorimpl(numComponent2 == null ? this.shell.getAudioMode(strComponent1) : this.shell.getAudioModeInUser(strComponent1, numComponent2.intValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    @Override // com.wangzan101.mika.task.AudioPort
    public boolean mute(String packageName) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellAudio shellAudio = this;
            Pair<String, Integer> pair = AppAudioKey.INSTANCE.parse(packageName);
            if (pair == null) {
                return false;
            }
            String strComponent1 = pair.component1();
            Integer numComponent2 = pair.component2();
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(numComponent2 == null ? this.shell.setAudioMuted(strComponent1, true) : this.shell.setAudioMutedInUser(strComponent1, numComponent2.intValue(), true)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    @Override // com.wangzan101.mika.task.AudioPort
    public boolean setMode(String packageName, String mode) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellAudio shellAudio = this;
            Pair<String, Integer> pair = AppAudioKey.INSTANCE.parse(packageName);
            if (pair == null) {
                return true;
            }
            String strComponent1 = pair.component1();
            Integer numComponent2 = pair.component2();
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(numComponent2 == null ? this.shell.setAudioMode(strComponent1, mode) : this.shell.setAudioModeInUser(strComponent1, numComponent2.intValue(), mode)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }
}
