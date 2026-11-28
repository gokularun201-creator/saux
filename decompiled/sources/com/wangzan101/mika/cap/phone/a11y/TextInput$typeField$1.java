package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.plugin.PluginErrors;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: TextInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.TextInput", f = "TextInput.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {62, 121, 123, 142}, m = "typeField$app_release", n = {"found", "text", "field", "original", "focusUncertain", "replaced", "focusedBefore", "found", "text", "field", "focusUncertain", "replaced", "pasteUnavailable", PluginErrors.IO, "textsBefore", "found", "field", "focusUncertain", "replaced", "pasteUnavailable", "frozen"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
final class TextInput$typeField$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TextInput this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextInput$typeField$1(TextInput textInput, Continuation<? super TextInput$typeField$1> continuation) {
        super(continuation);
        this.this$0 = textInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.typeField$app_release(null, null, this);
    }
}
