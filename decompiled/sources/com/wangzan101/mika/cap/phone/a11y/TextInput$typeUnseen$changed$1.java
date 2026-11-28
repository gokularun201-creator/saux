package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput$typeUnseen$changed$1", f = "TextInput.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {})
final class TextInput$typeUnseen$changed$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ int[] $beforeFrame;
    final /* synthetic */ long $beforeTree;
    final /* synthetic */ Ref.ObjectRef<Integer> $pasted;
    final /* synthetic */ String $text;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$typeUnseen$changed$1(TextInput textInput, Ref.ObjectRef<Integer> objectRef, String str, long j, int[] iArr, Continuation<? super TextInput$typeUnseen$changed$1> continuation) {
        super(2, continuation);
        this.this$0 = textInput;
        this.$pasted = objectRef;
        this.$text = str;
        this.$beforeTree = j;
        this.$beforeFrame = iArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TextInput$typeUnseen$changed$1 textInput$typeUnseen$changed$1 = new TextInput$typeUnseen$changed$1(this.this$0, this.$pasted, this.$text, this.$beforeTree, this.$beforeFrame, continuation);
        textInput$typeUnseen$changed$1.L$0 = obj;
        return textInput$typeUnseen$changed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((TextInput$typeUnseen$changed$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Integer] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AndroidScreen.EventClock eventClock = (AndroidScreen.EventClock) this.L$0;
            eventClock.mark();
            if (this.this$0.screen.blockedFocusedEditor$app_release()) {
                return null;
            }
            this.$pasted.element = this.this$0.pasteUnseen$app_release(this.$text);
            if (this.$pasted.element != null && ((num = this.$pasted.element) == null || num.intValue() != 0)) {
                this.label = 1;
                obj = AndroidScreen.awaitChange$app_release$default(this.this$0.screen, eventClock, this.$beforeTree, this.$beforeFrame, null, this, 8, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(z);
    }
}
