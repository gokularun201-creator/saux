package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput", f = "TextInput.kt", i = {2, 2}, l = {526, 532, 536}, m = "clearUnseen$app_release", n = {"atPoint", "keyboardUp"}, s = {"Z$0", "I$0"})
final class TextInput$clearUnseen$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$clearUnseen$1(TextInput textInput, Continuation<? super TextInput$clearUnseen$1> continuation) {
        super(continuation);
        this.this$0 = textInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.clearUnseen$app_release(false, this);
    }
}
