package com.wangzan101.mika.cap.phone.shell;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ShellCallAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellCallAudio$Session$establishRoute$2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public static final ShellCallAudio$Session$establishRoute$2 INSTANCE = new ShellCallAudio$Session$establishRoute$2();

    ShellCallAudio$Session$establishRoute$2() {
        super(1, SystemClock.class, "sleep", "sleep(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        SystemClock.sleep(j);
    }
}
