package com.wangzan101.mika;

import android.os.ParcelFileDescriptor;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$webDevtools$2$1 extends FunctionReferenceImpl implements Function1<String, ParcelFileDescriptor> {
    MikaApp$webDevtools$2$1(Object obj) {
        super(1, obj, HelperHub.class, "openDevtoolsSocket", "openDevtoolsSocket(Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ParcelFileDescriptor invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((HelperHub) this.receiver).openDevtoolsSocket(p0);
    }
}
