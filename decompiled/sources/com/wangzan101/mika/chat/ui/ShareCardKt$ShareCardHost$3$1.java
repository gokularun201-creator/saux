package com.wangzan101.mika.chat.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ShareCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ShareCardKt$ShareCardHost$3$1", f = "ShareCard.kt", i = {0, 0, 1, 1}, l = {123, 124, 128}, m = "invokeSuspend", n = {"image", "frames", "image", "frames"}, s = {"L$0", "I$0", "L$0", "I$0"})
final class ShareCardKt$ShareCardHost$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ GraphicsLayer $graphicsLayer;
    final /* synthetic */ Function0<Unit> $onDone;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShareCardKt$ShareCardHost$3$1(GraphicsLayer graphicsLayer, Context context, Function0<Unit> function0, Continuation<? super ShareCardKt$ShareCardHost$3$1> continuation) {
        super(2, continuation);
        this.$graphicsLayer = graphicsLayer;
        this.$context = context;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareCardKt$ShareCardHost$3$1(this.$graphicsLayer, this.$context, this.$onDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ShareCardKt$ShareCardHost$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0077 -> B:25:0x0078). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        int i;
        Ref.ObjectRef objectRef2;
        Object imageBitmap;
        Ref.ObjectRef objectRef3;
        Object objWithContext;
        T t;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            objectRef = new Ref.ObjectRef();
            i = 0;
            if (objectRef.element != 0) {
            }
            if (objectRef.element != 0) {
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new ShareCardKt$ShareCardHost$3$1$uri$1(this.$context, objectRef, null), this);
                obj2 = objWithContext;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$onDone.invoke();
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            i = this.I$0;
            objectRef2 = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = objectRef2;
            this.L$1 = objectRef2;
            this.I$0 = i;
            this.label = 2;
            imageBitmap = this.$graphicsLayer.toImageBitmap(this);
            if (imageBitmap == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef3 = objectRef2;
            t = imageBitmap;
            objectRef3.element = t;
            i++;
            objectRef = objectRef2;
            if (objectRef.element != 0) {
            }
            if (objectRef.element != 0) {
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new ShareCardKt$ShareCardHost$3$1$uri$1(this.$context, objectRef, null), this);
                obj2 = objWithContext;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$onDone.invoke();
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            i = this.I$0;
            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.L$1;
            Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            objectRef3 = objectRef4;
            objectRef2 = objectRef5;
            t = obj;
            objectRef3.element = t;
            i++;
            objectRef = objectRef2;
            if (objectRef.element != 0 && i < 12) {
                this.L$0 = objectRef;
                this.L$1 = null;
                this.I$0 = i;
                this.label = 1;
                if (MonotonicFrameClockKt.withFrameNanos(new Function1() { // from class: com.wangzan101.mika.chat.ui.ShareCardKt$ShareCardHost$3$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ShareCardKt$ShareCardHost$3$1.invokeSuspend$lambda$0(((Long) obj3).longValue());
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
                this.L$0 = objectRef2;
                this.L$1 = objectRef2;
                this.I$0 = i;
                this.label = 2;
                imageBitmap = this.$graphicsLayer.toImageBitmap(this);
                if (imageBitmap == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef3 = objectRef2;
                t = imageBitmap;
                objectRef3.element = t;
                i++;
                objectRef = objectRef2;
                if (objectRef.element != 0) {
                }
                if (objectRef.element != 0) {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 3;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new ShareCardKt$ShareCardHost$3$1$uri$1(this.$context, objectRef, null), this);
                    obj2 = objWithContext;
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (objectRef.element != 0) {
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new ShareCardKt$ShareCardHost$3$1$uri$1(this.$context, objectRef, null), this);
                obj2 = objWithContext;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$onDone.invoke();
            return Unit.INSTANCE;
        }
        if (i2 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        obj2 = obj;
        Uri uri = (Uri) obj2;
        if (uri != null) {
            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("image/png").putExtra("android.intent.extra.STREAM", uri).addFlags(1);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            Context context = this.$context;
            context.startActivity(Intent.createChooser(intentAddFlags, context.getString(R.string.share)));
        }
        this.$onDone.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long j) {
        return Unit.INSTANCE;
    }
}
