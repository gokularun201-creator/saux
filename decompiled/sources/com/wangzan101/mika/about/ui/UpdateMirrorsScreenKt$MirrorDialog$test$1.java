package com.wangzan101.mika.about.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.about.UpdateMirrors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$test$1", f = "UpdateMirrorsScreen.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
final class UpdateMirrorsScreenKt$MirrorDialog$test$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $normalized;
    final /* synthetic */ MutableState<String> $prefix$delegate;
    final /* synthetic */ MutableState<Boolean> $testResult$delegate;
    final /* synthetic */ MutableState<Boolean> $testing$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateMirrorsScreenKt$MirrorDialog$test$1(String str, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super UpdateMirrorsScreenKt$MirrorDialog$test$1> continuation) {
        super(2, continuation);
        this.$normalized = str;
        this.$prefix$delegate = mutableState;
        this.$testResult$delegate = mutableState2;
        this.$testing$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateMirrorsScreenKt$MirrorDialog$test$1(this.$normalized, this.$prefix$delegate, this.$testResult$delegate, this.$testing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateMirrorsScreenKt$MirrorDialog$test$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new UpdateMirrorsScreenKt$MirrorDialog$test$1$found$1(this.$normalized, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ReleaseInfo releaseInfo = (ReleaseInfo) obj;
        if (Intrinsics.areEqual(UpdateMirrors.INSTANCE.normalizePrefix(UpdateMirrorsScreenKt.MirrorDialog$lambda$41(this.$prefix$delegate)), this.$normalized)) {
            UpdateMirrorsScreenKt.MirrorDialog$lambda$54(this.$testResult$delegate, Boxing.boxBoolean(releaseInfo != null));
        }
        UpdateMirrorsScreenKt.MirrorDialog$lambda$51(this.$testing$delegate, false);
        return Unit.INSTANCE;
    }
}
