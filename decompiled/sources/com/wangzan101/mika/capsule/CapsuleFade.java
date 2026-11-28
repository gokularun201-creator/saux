package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleFade;", "", "<init>", "()V", "IDLE_MS", "", "BALL", "", "alpha", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "needCount", "", "pill", "", "idleFor", "idleAlpha", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleFade {
    public static final int $stable = 0;
    public static final float BALL = 0.4f;
    public static final long IDLE_MS = 3000;
    public static final CapsuleFade INSTANCE = new CapsuleFade();

    private CapsuleFade() {
    }

    public static /* synthetic */ float alpha$default(CapsuleFade capsuleFade, CapsuleKind capsuleKind, int i, boolean z, long j, float f, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            f = 0.4f;
        }
        return capsuleFade.alpha(capsuleKind, i, z, j, f);
    }

    public final float alpha(CapsuleKind kind, int needCount, boolean pill, long idleFor, float idleAlpha) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (pill || kind.getNeedsYou() || needCount > 0 || kind == CapsuleKind.HandedOver || idleFor < 3000) {
            return 1.0f;
        }
        return idleAlpha;
    }
}
