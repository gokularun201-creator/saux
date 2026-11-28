package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput", f = "TextInput.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3}, l = {326, 330, 341, 346, 348}, m = "typeUnseen$app_release", n = {"text", "ime", "atPoint", "text", "ime", "before", "pasted", "atPoint", "text", "ime", "before", "atPoint", "changed"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "Z$1"})
final class TextInput$typeUnseen$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$typeUnseen$1(TextInput textInput, Continuation<? super TextInput$typeUnseen$1> continuation) {
        super(continuation);
        this.this$0 = textInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.typeUnseen$app_release(null, false, this);
    }
}
