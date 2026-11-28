package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleControls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleSetup;", "", "<init>", "()V", "needsAccessibility", "", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "serviceAvailable", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleSetup {
    public static final int $stable = 0;
    public static final CapsuleSetup INSTANCE = new CapsuleSetup();

    private CapsuleSetup() {
    }

    public final boolean needsAccessibility(CapsuleMode mode, boolean serviceAvailable) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return (mode == CapsuleMode.Off || serviceAvailable) ? false : true;
    }
}
