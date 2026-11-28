package com.wangzan101.mika.cap.phone.a11y;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "points", "", "Lkotlin/Pair;", "", "slow"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$setWheel$2$driver$2", f = "AndroidScreen.kt", i = {}, l = {457}, m = "invokeSuspend", n = {}, s = {})
final class AndroidScreen$setWheel$2$driver$2 extends SuspendLambda implements Function3<List<? extends Pair<? extends Integer, ? extends Integer>>, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$setWheel$2$driver$2(AndroidScreen androidScreen, Continuation<? super AndroidScreen$setWheel$2$driver$2> continuation) {
        super(3, continuation);
        this.this$0 = androidScreen;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(List<? extends Pair<? extends Integer, ? extends Integer>> list, Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke((List<Pair<Integer, Integer>>) list, bool.booleanValue(), continuation);
    }

    public final Object invoke(List<Pair<Integer, Integer>> list, boolean z, Continuation<? super Boolean> continuation) {
        AndroidScreen$setWheel$2$driver$2 androidScreen$setWheel$2$driver$2 = new AndroidScreen$setWheel$2$driver$2(this.this$0, continuation);
        androidScreen$setWheel$2$driver$2.L$0 = list;
        androidScreen$setWheel$2$driver$2.Z$0 = z;
        return androidScreen$setWheel$2$driver$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<Pair<Integer, Integer>> list = (List) this.L$0;
            boolean z = this.Z$0;
            AndroidScreen androidScreen = this.this$0;
            long j = z ? 1000L : 400L;
            this.label = 1;
            obj = androidScreen.drag$app_release(list, j, false, this);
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
