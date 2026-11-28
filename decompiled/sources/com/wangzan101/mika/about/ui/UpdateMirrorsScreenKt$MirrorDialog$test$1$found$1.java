package com.wangzan101.mika.about.ui;

import com.wangzan101.mika.about.MikaLinks;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.about.UpdateProbe;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/about/ReleaseInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$test$1$found$1", f = "UpdateMirrorsScreen.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
final class UpdateMirrorsScreenKt$MirrorDialog$test$1$found$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReleaseInfo>, Object> {
    final /* synthetic */ String $normalized;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateMirrorsScreenKt$MirrorDialog$test$1$found$1(String str, Continuation<? super UpdateMirrorsScreenKt$MirrorDialog$test$1$found$1> continuation) {
        super(2, continuation);
        this.$normalized = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateMirrorsScreenKt$MirrorDialog$test$1$found$1(this.$normalized, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReleaseInfo> continuation) {
        return ((UpdateMirrorsScreenKt$MirrorDialog$test$1$found$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UpdateProbe updateProbe = UpdateProbe.INSTANCE;
            this.label = 1;
            obj = updateProbe.test(this.$normalized, (30 & 2) != 0 ? updateProbe.getTestClient() : null, (30 & 4) != 0 ? MikaLinks.LATEST_RELEASE_API : null, (30 & 8) != 0 ? MikaLinks.RELEASES : null, (30 & 16) != 0 ? 12000L : 0L, this);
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
