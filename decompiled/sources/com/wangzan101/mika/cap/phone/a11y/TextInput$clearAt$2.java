package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.UnseenField;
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
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput$clearAt$2", f = "TextInput.kt", i = {0}, l = {291, 306, 314}, m = "invokeSuspend", n = {"target"}, s = {"L$0"})
final class TextInput$clearAt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
    final /* synthetic */ int $x;
    final /* synthetic */ int $y;
    Object L$0;
    int label;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$clearAt$2(TextInput textInput, int i, int i2, Continuation<? super TextInput$clearAt$2> continuation) {
        super(2, continuation);
        this.this$0 = textInput;
        this.$x = i;
        this.$y = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextInput$clearAt$2(this.this$0, this.$x, this.$y, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
        return ((TextInput$clearAt$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AccessibilityNodeInfo accessibilityNodeInfoContextPasteAnchor$app_release;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.screen.getHasDisplay$app_release()) {
                return AndroidScreen.INSTANCE.getNO_APP_OPEN();
            }
            NodeEntry nodeEntryPointHit$app_release = this.this$0.pointHit$app_release(this.$x, this.$y);
            if (nodeEntryPointHit$app_release != null && (accessibilityNodeInfoContextPasteAnchor$app_release = nodeEntryPointHit$app_release.getNode()) != null) {
                if (!ScreenReader.INSTANCE.canSetText(accessibilityNodeInfoContextPasteAnchor$app_release)) {
                    accessibilityNodeInfoContextPasteAnchor$app_release = null;
                }
                if (accessibilityNodeInfoContextPasteAnchor$app_release == null) {
                    if (nodeEntryPointHit$app_release != null) {
                        accessibilityNodeInfoContextPasteAnchor$app_release = this.this$0.contextPasteAnchor$app_release(nodeEntryPointHit$app_release);
                    } else {
                        accessibilityNodeInfoContextPasteAnchor$app_release = null;
                    }
                }
            } else if (nodeEntryPointHit$app_release != null) {
                accessibilityNodeInfoContextPasteAnchor$app_release = this.this$0.contextPasteAnchor$app_release(nodeEntryPointHit$app_release);
            } else {
                accessibilityNodeInfoContextPasteAnchor$app_release = null;
            }
            this.L$0 = accessibilityNodeInfoContextPasteAnchor$app_release;
            this.label = 1;
            obj = AndroidScreen.verified$app_release$default(this.this$0.screen, null, null, false, new TextInput$clearAt$2$tapped$1(this.this$0, this.$x, this.$y, null), this, 7, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            accessibilityNodeInfoContextPasteAnchor$app_release = (AccessibilityNodeInfo) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ActionResult actionResult = (ActionResult) obj;
        if (!(actionResult instanceof ActionResult.Ok)) {
            return actionResult;
        }
        ActionResult.Ok ok = (ActionResult.Ok) actionResult;
        if (ok.getOpened() != null) {
            return actionResult;
        }
        String appSwitched = ok.getAppSwitched();
        if (appSwitched != null) {
            if (ok.getSwitchedByTarget()) {
                appSwitched = null;
            }
            if (appSwitched != null) {
                return UnseenField.INSTANCE.tapSwitched(appSwitched);
            }
        }
        AndroidScreen.Field fieldFocusedField$app_release = this.this$0.screen.focusedField$app_release();
        if (fieldFocusedField$app_release instanceof AndroidScreen.Field.Missing) {
            if (Intrinsics.areEqual(((AndroidScreen.Field.Missing) fieldFocusedField$app_release).getReason(), AndroidScreen.EDITOR_NOT_VISIBLE)) {
                return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, 2, null);
            }
            if (accessibilityNodeInfoContextPasteAnchor$app_release != null && this.this$0.pointEditorFocusMismatch$app_release(accessibilityNodeInfoContextPasteAnchor$app_release)) {
                return new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The tapped editor did not take input focus; no text was cleared.");
            }
            this.L$0 = null;
            this.label = 3;
            obj = this.this$0.clearUnseen$app_release(true, this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }
        if (!(fieldFocusedField$app_release instanceof AndroidScreen.Field.Found)) {
            throw new NoWhenBranchMatchedException();
        }
        if (accessibilityNodeInfoContextPasteAnchor$app_release != null && !this.this$0.samePointFocus$app_release(accessibilityNodeInfoContextPasteAnchor$app_release, ((AndroidScreen.Field.Found) fieldFocusedField$app_release).getNode())) {
            return new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The tapped editor did not take input focus; no text was cleared.");
        }
        this.L$0 = null;
        this.label = 2;
        obj = this.this$0.clearField$app_release((AndroidScreen.Field.Found) fieldFocusedField$app_release, this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
