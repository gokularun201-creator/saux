package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.device.access.AppClassification;
import com.wangzan101.mika.core.device.access.AppClassifier;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "Lcom/wangzan101/mika/core/device/access/AppClassification;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$refresh$classified$1", f = "AppAccessScreen.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
final class AppAccessScreenKt$AppAccessScreen$refresh$classified$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends AppClassification>>, Object> {
    final /* synthetic */ List<Pair<String, String>> $batch;
    final /* synthetic */ AppClassifier $classifier;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppAccessScreenKt$AppAccessScreen$refresh$classified$1(AppClassifier appClassifier, List<Pair<String, String>> list, Continuation<? super AppAccessScreenKt$AppAccessScreen$refresh$classified$1> continuation) {
        super(2, continuation);
        this.$classifier = appClassifier;
        this.$batch = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppAccessScreenKt$AppAccessScreen$refresh$classified$1(this.$classifier, this.$batch, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends AppClassification>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, AppClassification>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, AppClassification>> continuation) {
        return ((AppAccessScreenKt$AppAccessScreen$refresh$classified$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$classifier.classify(this.$batch, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
