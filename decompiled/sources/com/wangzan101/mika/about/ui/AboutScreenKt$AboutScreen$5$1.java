package com.wangzan101.mika.about.ui;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.about.CheckStatus;
import com.wangzan101.mika.about.UpdateState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AboutScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.AboutScreenKt$AboutScreen$5$1", f = "AboutScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AboutScreenKt$AboutScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<AboutSheet> $sheet$delegate;
    final /* synthetic */ UpdateState $update;
    final /* synthetic */ MutableIntState $waitingRound$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AboutScreenKt$AboutScreen$5$1(UpdateState updateState, Context context, MutableIntState mutableIntState, MutableState<AboutSheet> mutableState, Continuation<? super AboutScreenKt$AboutScreen$5$1> continuation) {
        super(2, continuation);
        this.$update = updateState;
        this.$context = context;
        this.$waitingRound$delegate = mutableIntState;
        this.$sheet$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AboutScreenKt$AboutScreen$5$1(this.$update, this.$context, this.$waitingRound$delegate, this.$sheet$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AboutScreenKt$AboutScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (AboutScreenKt.AboutScreen$lambda$13(this.$waitingRound$delegate) >= 0 && this.$update.getManualRounds() > AboutScreenKt.AboutScreen$lambda$13(this.$waitingRound$delegate)) {
                AboutScreenKt.AboutScreen$lambda$14(this.$waitingRound$delegate, -1);
                if (this.$update.getUpdate() != null) {
                    AboutScreenKt.AboutScreen$lambda$11(this.$sheet$delegate, AboutSheet.Update);
                } else if (this.$update.getStatus() == CheckStatus.Failed) {
                    Toast.makeText(this.$context, AboutCopy.INSTANCE.getOFFLINE_TOAST(), 0).show();
                } else {
                    Toast.makeText(this.$context, AboutCopy.INSTANCE.getUP_TO_DATE_TOAST(), 0).show();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
