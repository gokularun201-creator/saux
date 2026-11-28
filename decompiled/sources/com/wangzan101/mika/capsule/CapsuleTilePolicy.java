package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleControls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTilePolicy;", "", "<init>", "()V", "action", "Lcom/wangzan101/mika/capsule/CapsuleTileAction;", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "accessibility", "", "quit", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleTilePolicy {
    public static final int $stable = 0;
    public static final CapsuleTilePolicy INSTANCE = new CapsuleTilePolicy();

    private CapsuleTilePolicy() {
    }

    public final CapsuleTileAction action(CapsuleMode mode, boolean accessibility, boolean quit) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode != CapsuleMode.Off) {
            return CapsuleTileAction.TurnOff;
        }
        if (!accessibility || quit) {
            return CapsuleTileAction.OpenApp;
        }
        return CapsuleTileAction.TurnOn;
    }
}
