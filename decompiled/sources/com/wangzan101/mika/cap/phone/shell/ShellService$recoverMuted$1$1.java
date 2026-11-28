package com.wangzan101.mika.cap.phone.shell;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellService$recoverMuted$1$1 extends FunctionReferenceImpl implements Function2<String, String, Boolean> {
    ShellService$recoverMuted$1$1(Object obj) {
        super(2, obj, ShellAudioOpsKt.class, "writeRecorded", "writeRecorded(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;Ljava/lang/String;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(ShellAudioOpsKt.writeRecorded((ShellService) this.receiver, p0, p1));
    }
}
