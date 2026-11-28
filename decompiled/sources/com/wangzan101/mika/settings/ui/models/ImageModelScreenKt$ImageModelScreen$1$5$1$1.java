package com.wangzan101.mika.settings.ui.models;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.ImageAspect;
import com.wangzan101.mika.core.model.ImageModel;
import com.wangzan101.mika.core.model.ImageRequest;
import com.wangzan101.mika.core.model.ImageResponse;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ImageModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ImageModelScreenKt$ImageModelScreen$1$5$1$1", f = "ImageModelScreen.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
final class ImageModelScreenKt$ImageModelScreen$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ImageModel $port;
    final /* synthetic */ MutableState<String> $test$delegate;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ImageModelScreenKt$ImageModelScreen$1$5$1$1(ImageModel imageModel, MutableState<String> mutableState, Continuation<? super ImageModelScreenKt$ImageModelScreen$1$5$1$1> continuation) {
        super(2, continuation);
        this.$port = imageModel;
        this.$test$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageModelScreenKt$ImageModelScreen$1$5$1$1(this.$port, this.$test$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageModelScreenKt$ImageModelScreen$1$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: Exception -> 0x0018, TryCatch #1 {Exception -> 0x0018, blocks: (B:6:0x0014, B:17:0x0058, B:19:0x0064, B:20:0x0071), top: B:32:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0071 A[Catch: Exception -> 0x0018, TRY_LEAVE, TryCatch #1 {Exception -> 0x0018, blocks: (B:6:0x0014, B:17:0x0058, B:19:0x0064, B:20:0x0071), top: B:32:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception e;
        MutableState<String> mutableState;
        MutableState<String> mutableState2;
        String message;
        String strTr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ImageModelScreenKt.ImageModelScreen$lambda$8(this.$test$delegate, UiTextKt.tr(R.string.image_testing, new Object[0]));
            MutableState<String> mutableState3 = this.$test$delegate;
            try {
                this.L$0 = mutableState3;
                this.L$1 = mutableState3;
                this.label = 1;
                Object objGenerate = this.$port.generate(new ImageRequest("A small red apple on a white table", ImageAspect.Square, 1, null, 8, null), this);
                if (objGenerate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState2 = mutableState3;
                obj = objGenerate;
                if (((ImageResponse) obj).getImages().isEmpty()) {
                    strTr = UiTextKt.tr(R.string.image_test_failed, "no image");
                } else {
                    strTr = UiTextKt.tr(R.string.image_test_ok, new Object[0]);
                }
            } catch (Exception e2) {
                e = e2;
                mutableState = mutableState3;
                int i2 = R.string.image_test_failed;
                message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                String strTr2 = UiTextKt.tr(i2, message);
                mutableState2 = mutableState;
                strTr = strTr2;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState2 = (MutableState) this.L$1;
            mutableState = (MutableState) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (((ImageResponse) obj).getImages().isEmpty()) {
                    strTr = UiTextKt.tr(R.string.image_test_failed, "no image");
                } else {
                    strTr = UiTextKt.tr(R.string.image_test_ok, new Object[0]);
                }
            } catch (Exception e3) {
                e = e3;
                int i3 = R.string.image_test_failed;
                message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                String strTr3 = UiTextKt.tr(i3, message);
                mutableState2 = mutableState;
                strTr = strTr3;
            }
        }
        ImageModelScreenKt.ImageModelScreen$lambda$8(mutableState2, strTr);
        return Unit.INSTANCE;
    }
}
