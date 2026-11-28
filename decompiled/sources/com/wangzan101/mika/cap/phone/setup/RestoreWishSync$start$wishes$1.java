package com.wangzan101.mika.cap.phone.setup;

import com.wangzan101.mika.capsule.CapsuleMode;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.RestoreWish;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: RestoreWishSync.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/shell/RestoreWish;", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "busy", "", "c", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", "on", "quit"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.RestoreWishSync$start$wishes$1", f = "RestoreWishSync.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RestoreWishSync$start$wishes$1 extends SuspendLambda implements Function6<CapsuleMode, Boolean, RecoveryConsent, Boolean, Boolean, Continuation<? super RestoreWish>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    RestoreWishSync$start$wishes$1(Continuation<? super RestoreWishSync$start$wishes$1> continuation) {
        super(6, continuation);
    }

    public final Object invoke(CapsuleMode capsuleMode, boolean z, RecoveryConsent recoveryConsent, boolean z2, boolean z3, Continuation<? super RestoreWish> continuation) {
        RestoreWishSync$start$wishes$1 restoreWishSync$start$wishes$1 = new RestoreWishSync$start$wishes$1(continuation);
        restoreWishSync$start$wishes$1.L$0 = capsuleMode;
        restoreWishSync$start$wishes$1.Z$0 = z;
        restoreWishSync$start$wishes$1.L$1 = recoveryConsent;
        restoreWishSync$start$wishes$1.Z$1 = z2;
        restoreWishSync$start$wishes$1.Z$2 = z3;
        return restoreWishSync$start$wishes$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Object invoke(CapsuleMode capsuleMode, Boolean bool, RecoveryConsent recoveryConsent, Boolean bool2, Boolean bool3, Continuation<? super RestoreWish> continuation) {
        return invoke(capsuleMode, bool.booleanValue(), recoveryConsent, bool2.booleanValue(), bool3.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CapsuleMode capsuleMode = (CapsuleMode) this.L$0;
        boolean z = this.Z$0;
        RecoveryConsent recoveryConsent = (RecoveryConsent) this.L$1;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        RestoreWish.Companion companion = RestoreWish.INSTANCE;
        boolean z4 = false;
        boolean z5 = capsuleMode == CapsuleMode.Always && !z3;
        if (z && !z3) {
            z4 = true;
        }
        return companion.of(z5, z4, recoveryConsent.wants(RecoveryCapability.Accessibility), z2, z3);
    }
}
