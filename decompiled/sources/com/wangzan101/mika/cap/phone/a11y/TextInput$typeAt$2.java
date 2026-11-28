package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import com.wangzan101.mika.cap.phone.shell.AsciiTextKeys;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.UnseenField;
import com.wangzan101.mika.ui.theme.MikaMotion;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput$typeAt$2", f = "TextInput.kt", i = {0, 0, 0, 0, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4}, l = {192, 207, 214, MikaMotion.PAGE_MS, 225}, m = "invokeSuspend", n = {"anchor", "target", "original", "keyTask", "anchor", "original", "tapped", "keyTask", "anchor", "original", "typed", "keyTask", "typed", "keyTask", "sameEditorFocused"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "I$0", "Z$0"})
final class TextInput$typeAt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
    final /* synthetic */ String $text;
    final /* synthetic */ int $x;
    final /* synthetic */ int $y;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$typeAt$2(TextInput textInput, int i, int i2, String str, Continuation<? super TextInput$typeAt$2> continuation) {
        super(2, continuation);
        this.this$0 = textInput;
        this.$x = i;
        this.$y = i2;
        this.$text = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TextInput$typeAt$2 textInput$typeAt$2 = new TextInput$typeAt$2(this.this$0, this.$x, this.$y, this.$text, continuation);
        textInput$typeAt$2.L$0 = obj;
        return textInput$typeAt$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
        return ((TextInput$typeAt$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0220 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x0221  */
    /* JADX WARN: Code duplicated, block: B:106:0x0231  */
    /* JADX WARN: Code duplicated, block: B:108:0x0251 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0252  */
    /* JADX WARN: Code duplicated, block: B:112:0x0257 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x0258  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:98:0x021a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x021b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        int iIntValue;
        Object objVerified$app_release$default;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AndroidScreen.FieldShape fieldShape;
        Object objM9749constructorimpl;
        AccessibilityNodeInfo node;
        ActionResult actionResult;
        Object objTypeUnseen$app_release;
        ActionResult actionResult2;
        AndroidScreen.FieldShape fieldShape2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        int i;
        ActionResult failed;
        AndroidScreen.FieldShape fieldShape3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        int i2;
        ActionResult.Failed failed2;
        Object objTypeWithKeys$app_release;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        boolean zPointEditorHasFocus$app_release;
        Object objPasteFromContextMenu$app_release;
        int i3;
        ActionResult actionResult3;
        ActionResult actionResult4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 != 0) {
            if (i4 == 1) {
                int i5 = this.I$0;
                fieldShape = (AndroidScreen.FieldShape) this.L$2;
                accessibilityNodeInfo = (AccessibilityNodeInfo) this.L$1;
                accessibilityNodeInfo2 = (AccessibilityNodeInfo) this.L$0;
                ResultKt.throwOnFailure(obj);
                iIntValue = i5;
                objVerified$app_release$default = obj;
            } else {
                if (i4 == 2) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                if (i4 == 3) {
                    i = this.I$0;
                    actionResult2 = (ActionResult) this.L$2;
                    fieldShape2 = (AndroidScreen.FieldShape) this.L$1;
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objTypeUnseen$app_release = obj;
                    failed = (ActionResult) objTypeUnseen$app_release;
                    i2 = i;
                    actionResult = actionResult2;
                    fieldShape3 = fieldShape2;
                    accessibilityNodeInfo4 = accessibilityNodeInfo3;
                    if ((failed instanceof ActionResult.Failed) && accessibilityNodeInfo4 != null && fieldShape3 != null && ((ActionResult.Ok) actionResult).getAppSwitched() == null) {
                        if (i2 >= 0) {
                            failed2 = (ActionResult.Failed) failed;
                            if (!Intrinsics.areEqual(failed2.getReason(), AndroidScreen.INPUT_NOT_SENT) || Intrinsics.areEqual(failed2.getReason(), AndroidScreen.PASTE_UNAVAILABLE)) {
                                this.L$0 = accessibilityNodeInfo4;
                                this.L$1 = fieldShape3;
                                this.L$2 = failed;
                                this.I$0 = i2;
                                this.label = 4;
                                objTypeWithKeys$app_release = this.this$0.typeWithKeys$app_release(accessibilityNodeInfo4, fieldShape3, i2, this.$text, this);
                                if (objTypeWithKeys$app_release == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                accessibilityNodeInfo5 = accessibilityNodeInfo4;
                                actionResult3 = (ActionResult) objTypeWithKeys$app_release;
                                if (actionResult3 != null) {
                                    return actionResult3;
                                }
                                accessibilityNodeInfo4 = accessibilityNodeInfo5;
                            }
                        }
                        if (ContextPastePolicy.INSTANCE.canRetry(((ActionResult.Failed) failed).getReason())) {
                            zPointEditorHasFocus$app_release = this.this$0.pointEditorHasFocus$app_release(accessibilityNodeInfo4, fieldShape3);
                            this.L$0 = failed;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.I$0 = i2;
                            this.Z$0 = zPointEditorHasFocus$app_release;
                            this.label = 5;
                            objPasteFromContextMenu$app_release = this.this$0.pasteFromContextMenu$app_release(accessibilityNodeInfo4, this.$text, this);
                            if (objPasteFromContextMenu$app_release == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i3 = i2;
                        }
                    }
                    return failed;
                }
                if (i4 == 4) {
                    int i6 = this.I$0;
                    failed = (ActionResult) this.L$2;
                    fieldShape3 = (AndroidScreen.FieldShape) this.L$1;
                    accessibilityNodeInfo5 = (AccessibilityNodeInfo) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i6;
                    objTypeWithKeys$app_release = obj;
                    actionResult3 = (ActionResult) objTypeWithKeys$app_release;
                    if (actionResult3 != null) {
                        return actionResult3;
                    }
                    accessibilityNodeInfo4 = accessibilityNodeInfo5;
                    if (ContextPastePolicy.INSTANCE.canRetry(((ActionResult.Failed) failed).getReason())) {
                        zPointEditorHasFocus$app_release = this.this$0.pointEditorHasFocus$app_release(accessibilityNodeInfo4, fieldShape3);
                        this.L$0 = failed;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.I$0 = i2;
                        this.Z$0 = zPointEditorHasFocus$app_release;
                        this.label = 5;
                        objPasteFromContextMenu$app_release = this.this$0.pasteFromContextMenu$app_release(accessibilityNodeInfo4, this.$text, this);
                        if (objPasteFromContextMenu$app_release == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i2;
                    }
                    return failed;
                }
                if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zPointEditorHasFocus$app_release = this.Z$0;
                i3 = this.I$0;
                ActionResult actionResult5 = (ActionResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                failed = actionResult5;
                objPasteFromContextMenu$app_release = obj;
            }
            actionResult4 = (ActionResult) objPasteFromContextMenu$app_release;
            if (actionResult4 != null) {
                return actionResult4;
            }
            if (zPointEditorHasFocus$app_release && i3 < 0) {
                return ActionResult.Failed.copy$default((ActionResult.Failed) failed, null, "The editor did not accept clipboard input. Call hand_to_user to enter the text.", 1, null);
            }
            return failed;
        }
        ResultKt.throwOnFailure(obj);
        if (!this.this$0.screen.getHasDisplay$app_release()) {
            return AndroidScreen.INSTANCE.getNO_APP_OPEN();
        }
        NodeEntry nodeEntryPointHit$app_release = this.this$0.pointHit$app_release(this.$x, this.$y);
        AccessibilityNodeInfo accessibilityNodeInfoContextPasteAnchor$app_release = nodeEntryPointHit$app_release != null ? this.this$0.contextPasteAnchor$app_release(nodeEntryPointHit$app_release) : null;
        if (nodeEntryPointHit$app_release == null || (node = nodeEntryPointHit$app_release.getNode()) == null) {
            accessibilityNodeInfo = accessibilityNodeInfoContextPasteAnchor$app_release;
        } else {
            if (!ScreenReader.INSTANCE.canSetText(node)) {
                node = null;
            }
            if (node == null) {
                accessibilityNodeInfo = accessibilityNodeInfoContextPasteAnchor$app_release;
            } else {
                accessibilityNodeInfo = node;
            }
        }
        AndroidScreen.FieldShape fieldShapeOf = accessibilityNodeInfoContextPasteAnchor$app_release != null ? AndroidScreen.FieldShape.INSTANCE.of(accessibilityNodeInfoContextPasteAnchor$app_release) : null;
        iIntValue = -1;
        if (accessibilityNodeInfoContextPasteAnchor$app_release != null && AsciiTextKeys.INSTANCE.supports(this.$text)) {
            TextInput textInput = this.this$0;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(textInput.screen.getShell().topTaskId(textInput.screen.getDisplayId$app_release())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Integer numBoxInt = Boxing.boxInt(-1);
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = numBoxInt;
            }
            iIntValue = ((Number) objM9749constructorimpl).intValue();
        }
        this.L$0 = accessibilityNodeInfoContextPasteAnchor$app_release;
        this.L$1 = accessibilityNodeInfo;
        this.L$2 = fieldShapeOf;
        this.I$0 = iIntValue;
        this.label = 1;
        objVerified$app_release$default = AndroidScreen.verified$app_release$default(this.this$0.screen, null, null, false, new TextInput$typeAt$2$tapped$1(this.this$0, this.$x, this.$y, null), this, 7, null);
        if (objVerified$app_release$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        AndroidScreen.FieldShape fieldShape4 = fieldShapeOf;
        accessibilityNodeInfo2 = accessibilityNodeInfoContextPasteAnchor$app_release;
        fieldShape = fieldShape4;
        actionResult = (ActionResult) objVerified$app_release$default;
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
        if (!(fieldFocusedField$app_release instanceof AndroidScreen.Field.Missing)) {
            if (!(fieldFocusedField$app_release instanceof AndroidScreen.Field.Found)) {
                throw new NoWhenBranchMatchedException();
            }
            if (accessibilityNodeInfo != null && !this.this$0.samePointFocus$app_release(accessibilityNodeInfo, ((AndroidScreen.Field.Found) fieldFocusedField$app_release).getNode())) {
                return new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The tapped editor did not take input focus; no text was sent.");
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            Object objTypeField$app_release = this.this$0.typeField$app_release((AndroidScreen.Field.Found) fieldFocusedField$app_release, this.$text, this);
            return objTypeField$app_release == coroutine_suspended ? coroutine_suspended : objTypeField$app_release;
        }
        if (Intrinsics.areEqual(((AndroidScreen.Field.Missing) fieldFocusedField$app_release).getReason(), AndroidScreen.EDITOR_NOT_VISIBLE)) {
            return new ActionResult.Failed(AndroidScreen.EDITOR_NOT_VISIBLE, null, 2, null);
        }
        if (accessibilityNodeInfo != null && this.this$0.pointEditorFocusMismatch$app_release(accessibilityNodeInfo)) {
            failed = new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The tapped editor did not take input focus; no text was sent.");
            fieldShape3 = fieldShape;
            accessibilityNodeInfo4 = accessibilityNodeInfo2;
            i2 = iIntValue;
        } else {
            this.L$0 = accessibilityNodeInfo2;
            this.L$1 = fieldShape;
            this.L$2 = actionResult;
            this.I$0 = iIntValue;
            this.label = 3;
            objTypeUnseen$app_release = this.this$0.typeUnseen$app_release(this.$text, true, this);
            if (objTypeUnseen$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionResult2 = actionResult;
            fieldShape2 = fieldShape;
            accessibilityNodeInfo3 = accessibilityNodeInfo2;
            i = iIntValue;
            failed = (ActionResult) objTypeUnseen$app_release;
            i2 = i;
            actionResult = actionResult2;
            fieldShape3 = fieldShape2;
            accessibilityNodeInfo4 = accessibilityNodeInfo3;
        }
        if (failed instanceof ActionResult.Failed) {
            if (i2 >= 0) {
                failed2 = (ActionResult.Failed) failed;
                if (!Intrinsics.areEqual(failed2.getReason(), AndroidScreen.INPUT_NOT_SENT)) {
                }
                this.L$0 = accessibilityNodeInfo4;
                this.L$1 = fieldShape3;
                this.L$2 = failed;
                this.I$0 = i2;
                this.label = 4;
                objTypeWithKeys$app_release = this.this$0.typeWithKeys$app_release(accessibilityNodeInfo4, fieldShape3, i2, this.$text, this);
                if (objTypeWithKeys$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                accessibilityNodeInfo5 = accessibilityNodeInfo4;
                actionResult3 = (ActionResult) objTypeWithKeys$app_release;
                if (actionResult3 != null) {
                    return actionResult3;
                }
                accessibilityNodeInfo4 = accessibilityNodeInfo5;
            }
            if (ContextPastePolicy.INSTANCE.canRetry(((ActionResult.Failed) failed).getReason())) {
                zPointEditorHasFocus$app_release = this.this$0.pointEditorHasFocus$app_release(accessibilityNodeInfo4, fieldShape3);
                this.L$0 = failed;
                this.L$1 = null;
                this.L$2 = null;
                this.I$0 = i2;
                this.Z$0 = zPointEditorHasFocus$app_release;
                this.label = 5;
                objPasteFromContextMenu$app_release = this.this$0.pasteFromContextMenu$app_release(accessibilityNodeInfo4, this.$text, this);
                if (objPasteFromContextMenu$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i2;
                actionResult4 = (ActionResult) objPasteFromContextMenu$app_release;
                if (actionResult4 != null) {
                    return actionResult4;
                }
                if (zPointEditorHasFocus$app_release) {
                    return ActionResult.Failed.copy$default((ActionResult.Failed) failed, null, "The editor did not accept clipboard input. Call hand_to_user to enter the text.", 1, null);
                }
            }
        }
        return failed;
    }
}
