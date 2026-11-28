package com.wangzan101.mika.cap.web;

import com.wangzan101.mika.core.cap.web.cdp.CdpGeometry;
import com.wangzan101.mika.core.cap.web.cdp.CdpInputKt;
import com.wangzan101.mika.core.cap.web.cdp.InputTrack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$idleScroll$wheeled$1", f = "WebScreen.kt", i = {0}, l = {394, 395}, m = "invokeSuspend", n = {"$this$cdp"}, s = {"L$0"})
final class WebScreen$idleScroll$wheeled$1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $distance;
    final /* synthetic */ boolean $down;
    final /* synthetic */ int $h;
    final /* synthetic */ WebTab $tab;
    final /* synthetic */ int $w;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$idleScroll$wheeled$1(WebScreen webScreen, WebTab webTab, int i, int i2, boolean z, int i3, Continuation<? super WebScreen$idleScroll$wheeled$1> continuation) {
        super(2, continuation);
        this.this$0 = webScreen;
        this.$tab = webTab;
        this.$w = i;
        this.$h = i2;
        this.$down = z;
        this.$distance = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebScreen$idleScroll$wheeled$1 webScreen$idleScroll$wheeled$1 = new WebScreen$idleScroll$wheeled$1(this.this$0, this.$tab, this.$w, this.$h, this.$down, this.$distance, continuation);
        webScreen$idleScroll$wheeled$1.L$0 = obj;
        return webScreen$idleScroll$wheeled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
        return ((WebScreen$idleScroll$wheeled$1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InputTrack inputTrack;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            inputTrack = (InputTrack) this.L$0;
            this.L$0 = inputTrack;
            this.label = 1;
            obj = this.this$0.cssScale$app_release(inputTrack, this.$tab, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                inputTrack = (InputTrack) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        InputTrack inputTrack2 = inputTrack;
        double dDoubleValue = ((Number) obj).doubleValue();
        double css = CdpGeometry.INSTANCE.toCss(this.$w / 2, dDoubleValue);
        double css2 = CdpGeometry.INSTANCE.toCss(this.$h / 2, dDoubleValue);
        int i2 = this.$down ? this.$distance : -this.$distance;
        this.L$0 = null;
        this.label = 2;
        if (CdpInputKt.wheelInPlace(inputTrack2, css, css2, ((double) i2) / dDoubleValue, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
