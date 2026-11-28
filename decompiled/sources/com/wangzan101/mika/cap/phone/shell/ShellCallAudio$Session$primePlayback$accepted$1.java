package com.wangzan101.mika.cap.phone.shell;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ShellCallAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellCallAudio$Session$primePlayback$accepted$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final ShellCallAudio$Session$primePlayback$accepted$1 INSTANCE = new ShellCallAudio$Session$primePlayback$accepted$1();

    ShellCallAudio$Session$primePlayback$accepted$1() {
        super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.elapsedRealtime());
    }
}
