package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$verified$changed$1", f = "AndroidScreen.kt", i = {0, 2}, l = {554, 562, 564, 564}, m = "invokeSuspend", n = {"clock", "clock"}, s = {"L$0", "L$0"})
final class AndroidScreen$verified$changed$1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $action;
    final /* synthetic */ Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> $backup;
    final /* synthetic */ int[] $beforeFrame;
    final /* synthetic */ Rect $beforeIme;
    final /* synthetic */ String $beforePkg;
    final /* synthetic */ long $beforeTree;
    final /* synthetic */ Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> $fallback;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AndroidScreen$verified$changed$1(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function2<? super AndroidScreen.EventClock, ? super Continuation<? super Boolean>, ? extends Object> function2, AndroidScreen androidScreen, long j, int[] iArr, Function2<? super AndroidScreen.EventClock, ? super Continuation<? super Boolean>, ? extends Object> function3, String str, Rect rect, Continuation<? super AndroidScreen$verified$changed$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$backup = function2;
        this.this$0 = androidScreen;
        this.$beforeTree = j;
        this.$beforeFrame = iArr;
        this.$fallback = function3;
        this.$beforePkg = str;
        this.$beforeIme = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidScreen$verified$changed$1 androidScreen$verified$changed$1 = new AndroidScreen$verified$changed$1(this.$action, this.$backup, this.this$0, this.$beforeTree, this.$beforeFrame, this.$fallback, this.$beforePkg, this.$beforeIme, continuation);
        androidScreen$verified$changed$1.L$0 = obj;
        return androidScreen$verified$changed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
        return ((AndroidScreen$verified$changed$1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AndroidScreen.EventClock eventClock;
        Object objInvoke;
        Object objInvoke2;
        Object objAwaitChange$app_release;
        AndroidScreen.EventClock eventClock2;
        Object objAwaitChange$app_release$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            eventClock = (AndroidScreen.EventClock) this.L$0;
            eventClock.mark();
            Function1<Continuation<? super Boolean>, Object> function1 = this.$action;
            this.L$0 = eventClock;
            this.label = 1;
            objInvoke = function1.invoke(this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    objAwaitChange$app_release = obj;
                    return (Boolean) objAwaitChange$app_release;
                }
                if (i == 3) {
                    eventClock = (AndroidScreen.EventClock) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInvoke2 = obj;
                    eventClock2 = eventClock;
                    if (((Boolean) objInvoke2).booleanValue()) {
                        return null;
                    }
                    this.L$0 = null;
                    this.label = 4;
                    objAwaitChange$app_release$default = AndroidScreen.awaitChange$app_release$default(this.this$0, eventClock2, this.$beforeTree, this.$beforeFrame, null, this, 8, null);
                    if (objAwaitChange$app_release$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objAwaitChange$app_release$default = obj;
                }
                return (Boolean) objAwaitChange$app_release$default;
            }
            eventClock = (AndroidScreen.EventClock) this.L$0;
            ResultKt.throwOnFailure(obj);
            objInvoke = obj;
        }
        if (((Boolean) objInvoke).booleanValue()) {
            AndroidScreen$verified$changed$1$retry$1 androidScreen$verified$changed$1$retry$1 = this.$backup != null ? new AndroidScreen$verified$changed$1$retry$1(this.this$0, this.$beforePkg, this.$beforeIme, this.$backup, eventClock, null) : null;
            this.L$0 = null;
            this.label = 2;
            objAwaitChange$app_release = this.this$0.awaitChange$app_release(eventClock, this.$beforeTree, this.$beforeFrame, androidScreen$verified$changed$1$retry$1, this);
            if (objAwaitChange$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (Boolean) objAwaitChange$app_release;
        }
        Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> function2 = this.$fallback;
        if (function2 == null) {
            return null;
        }
        this.L$0 = eventClock;
        this.label = 3;
        objInvoke2 = function2.invoke(eventClock, this);
        if (objInvoke2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        eventClock2 = eventClock;
        if (((Boolean) objInvoke2).booleanValue()) {
            return null;
        }
        this.L$0 = null;
        this.label = 4;
        objAwaitChange$app_release$default = AndroidScreen.awaitChange$app_release$default(this.this$0, eventClock2, this.$beforeTree, this.$beforeFrame, null, this, 8, null);
        if (objAwaitChange$app_release$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (Boolean) objAwaitChange$app_release$default;
    }
}
