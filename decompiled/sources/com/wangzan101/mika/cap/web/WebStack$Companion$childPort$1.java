package com.wangzan101.mika.cap.web;

import android.content.Context;
import androidx.webkit.WebViewAssetLoader;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.web.WebPort;
import com.wangzan101.mika.core.run.ResourceScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WebStack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/WebPort;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebStack$Companion$childPort$1", f = "WebStack.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
final class WebStack$Companion$childPort$1 extends SuspendLambda implements Function1<Continuation<? super WebPort>, Object> {
    final /* synthetic */ List<WebViewAssetLoader> $assetLoaders;
    final /* synthetic */ String $childId;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $densityDpi;
    final /* synthetic */ int $heightPx;
    final /* synthetic */ ResourceScope $resources;
    final /* synthetic */ int $widthPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebStack$Companion$childPort$1(ResourceScope resourceScope, Context context, String str, int i, int i2, int i3, List<WebViewAssetLoader> list, Continuation<? super WebStack$Companion$childPort$1> continuation) {
        super(1, continuation);
        this.$resources = resourceScope;
        this.$context = context;
        this.$childId = str;
        this.$widthPx = i;
        this.$heightPx = i2;
        this.$densityDpi = i3;
        this.$assetLoaders = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebStack$Companion$childPort$1(this.$resources, this.$context, this.$childId, this.$widthPx, this.$heightPx, this.$densityDpi, this.$assetLoaders, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super WebPort> continuation) {
        return ((WebStack$Companion$childPort$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebStack$Companion$childPort$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebStack.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<WebStack, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, WebStack.class, AppAfterTask.CLOSE, "close()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(WebStack webStack) {
            invoke2(webStack);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(WebStack p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            p0.close();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebStack$Companion$childPort$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebStack.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/web/WebStack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebStack$Companion$childPort$1$2", f = "WebStack.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super WebStack>, Object> {
        final /* synthetic */ List<WebViewAssetLoader> $assetLoaders;
        final /* synthetic */ String $childId;
        final /* synthetic */ Context $context;
        final /* synthetic */ int $densityDpi;
        final /* synthetic */ int $heightPx;
        final /* synthetic */ int $widthPx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, String str, int i, int i2, int i3, List<WebViewAssetLoader> list, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$childId = str;
            this.$widthPx = i;
            this.$heightPx = i2;
            this.$densityDpi = i3;
            this.$assetLoaders = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$childId, this.$widthPx, this.$heightPx, this.$densityDpi, this.$assetLoaders, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super WebStack> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebStack.Companion companion = WebStack.INSTANCE;
            Context context = this.$context;
            return companion.create(context, this.$childId, this.$widthPx, this.$heightPx, this.$densityDpi, (64 & 32) != 0 ? CollectionsKt.emptyList() : this.$assetLoaders, (64 & 64) != 0 ? null : null, (64 & 128) != 0 ? WebOwner.INSTANCE.of(context).getPageKeeper() : null);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$resources.acquire(Dispatchers.getMain(), AnonymousClass1.INSTANCE, new AnonymousClass2(this.$context, this.$childId, this.$widthPx, this.$heightPx, this.$densityDpi, this.$assetLoaders, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ((WebStack) obj).getScreen();
    }
}
