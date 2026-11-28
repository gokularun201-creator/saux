package com.wangzan101.mika.voicecall.ui;

import android.graphics.Bitmap;
import com.wangzan101.mika.capsule.CapsulePreviewKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallPage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceCallPageKt$WatchedScreen$frames$1$1 extends FunctionReferenceImpl implements Function2<Bitmap, Bitmap, Boolean> {
    public static final VoiceCallPageKt$WatchedScreen$frames$1$1 INSTANCE = new VoiceCallPageKt$WatchedScreen$frames$1$1();

    VoiceCallPageKt$WatchedScreen$frames$1$1() {
        super(2, CapsulePreviewKt.class, "sameFrame", "sameFrame(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(Bitmap p0, Bitmap p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(CapsulePreviewKt.sameFrame(p0, p1));
    }
}
