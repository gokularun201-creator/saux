package com.wangzan101.mika.selfcheck.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.selfcheck.CheckOutcome;
import com.wangzan101.mika.selfcheck.AndroidSelfCheck;
import com.wangzan101.mika.settings.SystemStatus;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: SelfCheckScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$1$1$1", f = "SelfCheckScreen.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
final class SelfCheckScreenKt$SelfCheckScreen$5$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ Context $context;
    final /* synthetic */ State<SystemStatus> $current;
    final /* synthetic */ MutableStateFlow<List<Pair<Integer, CheckOutcome>>> $screenOffResults;
    final /* synthetic */ MutableState<Boolean> $screenOffRunning$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelfCheckScreenKt$SelfCheckScreen$5$1$1$1(Context context, State<SystemStatus> state, MikaApp mikaApp, MutableStateFlow<List<Pair<Integer, CheckOutcome>>> mutableStateFlow, MutableState<Boolean> mutableState, Continuation<? super SelfCheckScreenKt$SelfCheckScreen$5$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$current = state;
        this.$app = mikaApp;
        this.$screenOffResults = mutableStateFlow;
        this.$screenOffRunning$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelfCheckScreenKt$SelfCheckScreen$5$1$1$1(this.$context, this.$current, this.$app, this.$screenOffResults, this.$screenOffRunning$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SelfCheckScreenKt$SelfCheckScreen$5$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass1(this.$context, this.$current, this.$app, this.$screenOffResults, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SelfCheckScreenKt.SelfCheckScreen$lambda$12(this.$screenOffRunning$delegate, false);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            SelfCheckScreenKt.SelfCheckScreen$lambda$12(this.$screenOffRunning$delegate, false);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelfCheckScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$1$1$1$1", f = "SelfCheckScreen.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MikaApp $app;
        final /* synthetic */ Context $context;
        final /* synthetic */ State<SystemStatus> $current;
        final /* synthetic */ MutableStateFlow<List<Pair<Integer, CheckOutcome>>> $screenOffResults;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, State<SystemStatus> state, MikaApp mikaApp, MutableStateFlow<List<Pair<Integer, CheckOutcome>>> mutableStateFlow, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$current = state;
            this.$app = mikaApp;
            this.$screenOffResults = mutableStateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$current, this.$app, this.$screenOffResults, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.$context;
                final State<SystemStatus> state = this.$current;
                AndroidSelfCheck androidSelfCheck = new AndroidSelfCheck(context, new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$1$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SelfCheckScreenKt$SelfCheckScreen$5$1$1$1.AnonymousClass1.invokeSuspend$lambda$0(state);
                    }
                });
                final MikaApp mikaApp = this.$app;
                Function0<Boolean> function0 = new Function0() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$1$1$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(SelfCheckScreenKt$SelfCheckScreen$5$1$1$1.AnonymousClass1.invokeSuspend$lambda$1(mikaApp));
                    }
                };
                final MutableStateFlow<List<Pair<Integer, CheckOutcome>>> mutableStateFlow = this.$screenOffResults;
                this.label = 1;
                if (androidSelfCheck.checkScreenOff$app_release(function0, new Function2() { // from class: com.wangzan101.mika.selfcheck.ui.SelfCheckScreenKt$SelfCheckScreen$5$1$1$1$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return SelfCheckScreenKt$SelfCheckScreen$5$1$1$1.AnonymousClass1.invokeSuspend$lambda$3(mutableStateFlow, ((Integer) obj2).intValue(), (CheckOutcome) obj3);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SystemStatus invokeSuspend$lambda$0(State state) {
            return (SystemStatus) state.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(MikaApp mikaApp) {
            return mikaApp.getTaskState().getBusy().getValue().booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(MutableStateFlow mutableStateFlow, int i, CheckOutcome checkOutcome) {
            Object value;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, CollectionsKt.plus((Collection<? extends Pair>) value, TuplesKt.to(Integer.valueOf(i), checkOutcome))));
            return Unit.INSTANCE;
        }
    }
}
