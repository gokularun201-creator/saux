package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AttachSources.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroidx/compose/ui/graphics/ImageBitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.AttachSourcesKt$rememberAttachImage$bmp$2$1", f = "AttachSources.kt", i = {}, l = {LZMA2Options.NICE_LEN_MAX}, m = "invokeSuspend", n = {}, s = {})
final class AttachSourcesKt$rememberAttachImage$bmp$2$1 extends SuspendLambda implements Function2<ProduceStateScope<ImageBitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AttachImage $image;
    final /* synthetic */ AttachImages $images;
    final /* synthetic */ int $px;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AttachSourcesKt$rememberAttachImage$bmp$2$1(AttachImages attachImages, AttachImage attachImage, int i, Continuation<? super AttachSourcesKt$rememberAttachImage$bmp$2$1> continuation) {
        super(2, continuation);
        this.$images = attachImages;
        this.$image = attachImage;
        this.$px = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AttachSourcesKt$rememberAttachImage$bmp$2$1 attachSourcesKt$rememberAttachImage$bmp$2$1 = new AttachSourcesKt$rememberAttachImage$bmp$2$1(this.$images, this.$image, this.$px, continuation);
        attachSourcesKt$rememberAttachImage$bmp$2$1.L$0 = obj;
        return attachSourcesKt$rememberAttachImage$bmp$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<ImageBitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((AttachSourcesKt$rememberAttachImage$bmp$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ProduceStateScope produceStateScope;
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            produceStateScope2.setValue(this.$images.cached(this.$image, this.$px));
            if (produceStateScope2.getValue() == 0) {
                AttachImages attachImages = this.$images;
                AttachImage attachImage = this.$image;
                int i2 = this.$px;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.L$0 = produceStateScope2;
                    this.label = 1;
                    Object objLoad = attachImages.load(attachImage, i2, this);
                    if (objLoad == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objLoad;
                    produceStateScope = produceStateScope2;
                } catch (Throwable th2) {
                    th = th2;
                    produceStateScope = produceStateScope2;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        produceStateScope = (ProduceStateScope) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th3) {
            th = th3;
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        objM9749constructorimpl = Result.m9749constructorimpl((ImageBitmap) obj);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        produceStateScope.setValue(objM9749constructorimpl);
        return Unit.INSTANCE;
    }
}
