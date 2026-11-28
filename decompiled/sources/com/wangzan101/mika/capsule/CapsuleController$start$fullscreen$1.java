package com.wangzan101.mika.capsule;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", PocketGuardManager.ENABLED, "", NotificationCompat.CATEGORY_SERVICE, "m", "Lcom/wangzan101/mika/capsule/CapsuleMode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$fullscreen$1", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleController$start$fullscreen$1 extends SuspendLambda implements Function4<Boolean, ScreenAccessibility, CapsuleMode, Continuation<? super ScreenAccessibility>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    CapsuleController$start$fullscreen$1(Continuation<? super CapsuleController$start$fullscreen$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, ScreenAccessibility screenAccessibility, CapsuleMode capsuleMode, Continuation<? super ScreenAccessibility> continuation) {
        return invoke(bool.booleanValue(), screenAccessibility, capsuleMode, continuation);
    }

    public final Object invoke(boolean z, ScreenAccessibility screenAccessibility, CapsuleMode capsuleMode, Continuation<? super ScreenAccessibility> continuation) {
        CapsuleController$start$fullscreen$1 capsuleController$start$fullscreen$1 = new CapsuleController$start$fullscreen$1(continuation);
        capsuleController$start$fullscreen$1.Z$0 = z;
        capsuleController$start$fullscreen$1.L$0 = screenAccessibility;
        capsuleController$start$fullscreen$1.L$1 = capsuleMode;
        return capsuleController$start$fullscreen$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = this.Z$0;
        ScreenAccessibility screenAccessibility = (ScreenAccessibility) this.L$0;
        CapsuleMode capsuleMode = (CapsuleMode) this.L$1;
        if (!z || capsuleMode == CapsuleMode.Off) {
            return null;
        }
        return screenAccessibility;
    }
}
