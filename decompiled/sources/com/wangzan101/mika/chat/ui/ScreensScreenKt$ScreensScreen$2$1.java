package com.wangzan101.mika.chat.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ScreensScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreensScreen$2$1", f = "ScreensScreen.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
final class ScreensScreenKt$ScreensScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Map<Integer, String>> $foreground$delegate;
    final /* synthetic */ List<Pair<Integer, Integer>> $probe;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreensScreenKt$ScreensScreen$2$1(Context context, List<Pair<Integer, Integer>> list, MutableState<Map<Integer, String>> mutableState, Continuation<? super ScreensScreenKt$ScreensScreen$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$probe = list;
        this.$foreground$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScreensScreenKt$ScreensScreen$2$1(this.$context, this.$probe, this.$foreground$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScreensScreenKt$ScreensScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Map<Integer, String>> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState<Map<Integer, String>> mutableState2 = this.$foreground$delegate;
            Context context = this.$context;
            List<Pair<Integer, Integer>> list = this.$probe;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Boxing.boxInt(((Number) ((Pair) it.next()).getFirst()).intValue()));
            }
            this.L$0 = mutableState2;
            this.label = 1;
            Object objForegroundOf = ScreensScreenKt.foregroundOf(context, arrayList, this);
            if (objForegroundOf == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objForegroundOf;
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue((Map) obj);
        return Unit.INSTANCE;
    }
}
