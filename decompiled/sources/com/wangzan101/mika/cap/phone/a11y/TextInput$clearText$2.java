package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.core.screen.uistate.ActionResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput$clearText$2", f = "TextInput.kt", i = {}, l = {147, 152, TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {}, s = {})
final class TextInput$clearText$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
    final /* synthetic */ String $ref;
    final /* synthetic */ String $snapshotId;
    int label;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$clearText$2(TextInput textInput, String str, String str2, Continuation<? super TextInput$clearText$2> continuation) {
        super(2, continuation);
        this.this$0 = textInput;
        this.$ref = str;
        this.$snapshotId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextInput$clearText$2(this.this$0, this.$ref, this.$snapshotId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
        return ((TextInput$clearText$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.screen.getHasDisplay$app_release()) {
                return AndroidScreen.INSTANCE.getNO_APP_OPEN();
            }
            this.label = 1;
            obj = this.this$0.screen.findField$app_release(this.$ref, this.$snapshotId, false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return (ActionResult) obj;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AndroidScreen.Field field = (AndroidScreen.Field) obj;
        if (!(field instanceof AndroidScreen.Field.Found)) {
            if (!(field instanceof AndroidScreen.Field.Missing)) {
                throw new NoWhenBranchMatchedException();
            }
            AndroidScreen.Field.Missing missing = (AndroidScreen.Field.Missing) field;
            if (!Intrinsics.areEqual(missing.getReason(), "no_focus")) {
                return new ActionResult.Failed(missing.getReason(), null, 2, null);
            }
            if (!this.this$0.screen.somethingHoldsInputFocus$app_release()) {
                return new ActionResult.Failed("no_focus", null, 2, null);
            }
            this.label = 2;
            obj = TextInput.clearUnseen$app_release$default(this.this$0, false, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (ActionResult) obj;
        }
        TextInput textInput = this.this$0;
        this.label = 3;
        obj = textInput.clearField$app_release((AndroidScreen.Field.Found) field, this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
