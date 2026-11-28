package com.wangzan101.mika;

import com.wangzan101.mika.task.RemoteTaskHub;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$mcp$2$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    MikaApp$mcp$2$3(Object obj) {
        super(1, obj, RemoteTaskHub.class, "migrateUsbOwner", "migrateUsbOwner$app_release(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((RemoteTaskHub) this.receiver).migrateUsbOwner$app_release(p0);
    }
}
