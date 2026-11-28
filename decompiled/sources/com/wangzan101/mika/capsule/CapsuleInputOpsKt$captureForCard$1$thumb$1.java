package com.wangzan101.mika.capsule;

import androidx.compose.ui.graphics.ImageBitmap;
import com.wangzan101.mika.chat.ui.ScreenMessageKt;
import com.wangzan101.mika.core.screen.user.CapturedScreen;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CapsuleInputOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/ImageBitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleInputOpsKt$captureForCard$1$thumb$1", f = "CapsuleInputOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleInputOpsKt$captureForCard$1$thumb$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImageBitmap>, Object> {
    final /* synthetic */ CapturedScreen $shot;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleInputOpsKt$captureForCard$1$thumb$1(CapturedScreen capturedScreen, Continuation<? super CapsuleInputOpsKt$captureForCard$1$thumb$1> continuation) {
        super(2, continuation);
        this.$shot = capturedScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleInputOpsKt$captureForCard$1$thumb$1(this.$shot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImageBitmap> continuation) {
        return ((CapsuleInputOpsKt$captureForCard$1$thumb$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        byte[] jpeg = this.$shot.getJpeg();
        if (jpeg != null) {
            return ScreenMessageKt.screenThumbnail(jpeg);
        }
        return null;
    }
}
