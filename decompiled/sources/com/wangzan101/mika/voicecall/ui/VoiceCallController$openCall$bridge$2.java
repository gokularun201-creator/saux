package com.wangzan101.mika.voicecall.ui;

import com.wangzan101.mika.core.frontdesk.DeskReport;
import com.wangzan101.mika.voicecall.VoiceCallCopyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceCallController$openCall$bridge$2 extends FunctionReferenceImpl implements Function1<DeskReport, String> {
    public static final VoiceCallController$openCall$bridge$2 INSTANCE = new VoiceCallController$openCall$bridge$2();

    VoiceCallController$openCall$bridge$2() {
        super(1, VoiceCallCopyKt.class, "deskReportSpeech", "deskReportSpeech(Lcom/wangzan101/mika/core/frontdesk/DeskReport;)Ljava/lang/String;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(DeskReport p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return VoiceCallCopyKt.deskReportSpeech(p0);
    }
}
