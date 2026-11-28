package com.wangzan101.mika.selfcheck;

import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$virtualDisplay$made$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$virtualDisplay$made$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends AgentDisplay>>, Object> {
    final /* synthetic */ DisplayMetrics $m;
    final /* synthetic */ IMikaShell $sh;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$virtualDisplay$made$1(IMikaShell iMikaShell, DisplayMetrics displayMetrics, AndroidSelfCheck androidSelfCheck, Continuation<? super AndroidSelfCheck$virtualDisplay$made$1> continuation) {
        super(2, continuation);
        this.$sh = iMikaShell;
        this.$m = displayMetrics;
        this.this$0 = androidSelfCheck;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidSelfCheck$virtualDisplay$made$1 androidSelfCheck$virtualDisplay$made$1 = new AndroidSelfCheck$virtualDisplay$made$1(this.$sh, this.$m, this.this$0, continuation);
        androidSelfCheck$virtualDisplay$made$1.L$0 = obj;
        return androidSelfCheck$virtualDisplay$made$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends AgentDisplay>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<AgentDisplay>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<AgentDisplay>> continuation) {
        return ((AndroidSelfCheck$virtualDisplay$made$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        IMikaShell iMikaShell = this.$sh;
        DisplayMetrics displayMetrics = this.$m;
        AndroidSelfCheck androidSelfCheck = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            int i3 = displayMetrics.densityDpi;
            Object systemService = androidSelfCheck.app.getSystemService((Class<Object>) DisplayManager.class);
            Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(new AgentDisplay(iMikaShell, i, i2, i3, (DisplayManager) systemService));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        AndroidSelfCheck androidSelfCheck2 = this.this$0;
        if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
            androidSelfCheck2.display = (AgentDisplay) objM9749constructorimpl;
        }
        return Result.m9748boximpl(objM9749constructorimpl);
    }
}
