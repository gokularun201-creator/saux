package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallVoiceBriefingHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012 \u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR+\u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/calls/ui/VoiceBriefingLauncher;", "", "busy", "", RootControl.KEY_START, "Lkotlin/Function3;", "", "", "<init>", "(ZLkotlin/jvm/functions/Function3;)V", "getBusy", "()Z", "getStart", "()Lkotlin/jvm/functions/Function3;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceBriefingLauncher {
    public static final int $stable = 0;
    private final boolean busy;
    private final Function3<String, String, String, Unit> start;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceBriefingLauncher(boolean z, Function3<? super String, ? super String, ? super String, Unit> start) {
        Intrinsics.checkNotNullParameter(start, "start");
        this.busy = z;
        this.start = start;
    }

    public final boolean getBusy() {
        return this.busy;
    }

    public final Function3<String, String, String, Unit> getStart() {
        return this.start;
    }
}
