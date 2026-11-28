package com.wangzan101.mika;

import com.wangzan101.mika.about.MirrorSettings;
import com.wangzan101.mika.about.UpdateMirrorStore;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$apkUpdater$2$1 extends FunctionReferenceImpl implements Function0<MirrorSettings> {
    MikaApp$apkUpdater$2$1(Object obj) {
        super(0, obj, UpdateMirrorStore.class, "snapshot", "snapshot()Lcom/wangzan101/mika/about/MirrorSettings;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MirrorSettings invoke() {
        return ((UpdateMirrorStore) this.receiver).snapshot();
    }
}
