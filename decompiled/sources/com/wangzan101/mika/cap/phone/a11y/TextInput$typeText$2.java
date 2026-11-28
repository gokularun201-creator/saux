package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.web.WebScreen;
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

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput$typeText$2", f = "TextInput.kt", i = {1}, l = {32, MotionEventCompat.AXIS_GENERIC_7, MotionEventCompat.AXIS_GENERIC_15, 49}, m = "invokeSuspend", n = {"f"}, s = {"L$0"})
final class TextInput$typeText$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
    final /* synthetic */ String $ref;
    final /* synthetic */ String $snapshotId;
    final /* synthetic */ String $text;
    Object L$0;
    int label;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$typeText$2(TextInput textInput, String str, String str2, String str3, Continuation<? super TextInput$typeText$2> continuation) {
        super(2, continuation);
        this.this$0 = textInput;
        this.$ref = str;
        this.$snapshotId = str2;
        this.$text = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextInput$typeText$2(this.this$0, this.$ref, this.$snapshotId, this.$text, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
        return ((TextInput$typeText$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AndroidScreen.Field field;
        String str;
        AccessibilityNodeInfo accessibilityNodeInfoContextPasteAnchor$app_release;
        AndroidScreen.Field field2;
        ActionResult actionResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.screen.getHasDisplay$app_release()) {
                return AndroidScreen.INSTANCE.getNO_APP_OPEN();
            }
            this.label = 1;
            obj = AndroidScreen.findField$app_release$default(this.this$0.screen, this.$ref, this.$snapshotId, false, this, 4, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return (ActionResult) obj;
                    }
                    if (i == 4) {
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                field2 = (AndroidScreen.Field) this.L$0;
                ResultKt.throwOnFailure(obj);
                actionResult = (ActionResult) obj;
                if (actionResult != null) {
                    return actionResult;
                }
                field = field2;
                return new ActionResult.Failed(((AndroidScreen.Field.Missing) field).getReason(), "The referenced control did not expose an editor or a verified Paste menu.");
            }
            ResultKt.throwOnFailure(obj);
        }
        field = (AndroidScreen.Field) obj;
        if (!(field instanceof AndroidScreen.Field.Found)) {
            if (!(field instanceof AndroidScreen.Field.Missing)) {
                throw new NoWhenBranchMatchedException();
            }
            AndroidScreen.Field.Missing missing = (AndroidScreen.Field.Missing) field;
            if (Intrinsics.areEqual(missing.getReason(), WebScreen.NOT_EDITABLE)) {
                String str2 = this.$ref;
                if (str2 != null && (str = this.$snapshotId) != null && (accessibilityNodeInfoContextPasteAnchor$app_release = this.this$0.contextPasteAnchor$app_release(str2, str)) != null) {
                    TextInput textInput = this.this$0;
                    String str3 = this.$text;
                    this.L$0 = field;
                    this.label = 2;
                    Object objPasteFromContextMenu$app_release = textInput.pasteFromContextMenu$app_release(accessibilityNodeInfoContextPasteAnchor$app_release, str3, this);
                    if (objPasteFromContextMenu$app_release == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objPasteFromContextMenu$app_release;
                    field2 = field;
                    actionResult = (ActionResult) obj;
                    if (actionResult != null) {
                        return actionResult;
                    }
                    field = field2;
                }
                return new ActionResult.Failed(((AndroidScreen.Field.Missing) field).getReason(), "The referenced control did not expose an editor or a verified Paste menu.");
            }
            if (!Intrinsics.areEqual(missing.getReason(), "no_focus")) {
                return new ActionResult.Failed(missing.getReason(), null, 2, null);
            }
            if (!this.this$0.screen.somethingHoldsInputFocus$app_release()) {
                return new ActionResult.Failed("no_focus", null, 2, null);
            }
            this.label = 3;
            obj = TextInput.typeUnseen$app_release$default(this.this$0, this.$text, false, this, 2, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (ActionResult) obj;
        }
        TextInput textInput2 = this.this$0;
        this.label = 4;
        obj = textInput2.typeField$app_release((AndroidScreen.Field.Found) field, this.$text, this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
