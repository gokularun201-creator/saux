package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.display.LazyDisplay;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\n0\tj\u0002`\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\b\u001a\f\u0012\u0004\u0012\u00020\n0\tj\u0002`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/task/PhoneSide;", "", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "a11y", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "display", "Lcom/wangzan101/mika/cap/phone/display/LazyDisplay;", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "Lcom/wangzan101/mika/cap/phone/display/LazyAgentDisplay;", AudioCapabilityKt.AUDIO, "Lcom/wangzan101/mika/task/AppMuter;", "<init>", "(Lcom/wangzan101/mika/shell/IMikaShell;Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;Lcom/wangzan101/mika/cap/phone/display/LazyDisplay;Lcom/wangzan101/mika/task/AppMuter;)V", "getShell", "()Lcom/wangzan101/mika/shell/IMikaShell;", "getA11y", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "getScreen", "()Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "getDisplay", "()Lcom/wangzan101/mika/cap/phone/display/LazyDisplay;", "getAudio", "()Lcom/wangzan101/mika/task/AppMuter;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneSide {
    public static final int $stable = 8;
    private final ScreenAccessibility a11y;
    private final AppMuter audio;
    private final LazyDisplay<AgentDisplay> display;
    private final AndroidScreen screen;
    private final IMikaShell shell;

    public PhoneSide(IMikaShell shell, ScreenAccessibility a11y, AndroidScreen screen, LazyDisplay<AgentDisplay> display, AppMuter audio) {
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(a11y, "a11y");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.shell = shell;
        this.a11y = a11y;
        this.screen = screen;
        this.display = display;
        this.audio = audio;
    }

    public final ScreenAccessibility getA11y() {
        return this.a11y;
    }

    public final AndroidScreen getScreen() {
        return this.screen;
    }

    public final IMikaShell getShell() {
        return this.shell;
    }

    public final AppMuter getAudio() {
        return this.audio;
    }

    public final LazyDisplay<AgentDisplay> getDisplay() {
        return this.display;
    }
}
