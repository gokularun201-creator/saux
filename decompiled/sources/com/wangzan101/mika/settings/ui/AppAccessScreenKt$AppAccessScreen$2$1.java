package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import java.util.List;
import java.util.concurrent.CancellationException;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AppAccessScreenKt$AppAccessScreen$2$1", f = "AppAccessScreen.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
final class AppAccessScreenKt$AppAccessScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
    final /* synthetic */ MutableState<Failure> $failure$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppAccessScreenKt$AppAccessScreen$2$1(MikaApp mikaApp, MutableState<List<Pair<String, String>>> mutableState, MutableState<Failure> mutableState2, Continuation<? super AppAccessScreenKt$AppAccessScreen$2$1> continuation) {
        super(2, continuation);
        this.$app = mikaApp;
        this.$apps$delegate = mutableState;
        this.$failure$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppAccessScreenKt$AppAccessScreen$2$1(this.$app, this.$apps$delegate, this.$failure$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppAccessScreenKt$AppAccessScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                Object objAppAccessScreen$loadApps = AppAccessScreenKt.AppAccessScreen$loadApps(this.$app, this.$apps$delegate, this);
                this = objAppAccessScreen$loadApps;
                if (objAppAccessScreen$loadApps == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.$failure$delegate.setValue(new Failure(R.string.appaccess_error_load, e2.getMessage()));
        }
        return Unit.INSTANCE;
    }
}
