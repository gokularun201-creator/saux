package com.wangzan101.mika.settings.ui;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.compose.runtime.MutableState;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreenKt;
import com.wangzan101.mika.core.cap.phone.OperatingPace;
import com.wangzan101.mika.settings.FeatureFlags;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppPaceScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AppPaceScreenKt$AppPaceScreen$1$1", f = "AppPaceScreen.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
final class AppPaceScreenKt$AppPaceScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ FeatureFlags $flags;
    final /* synthetic */ MutableState<Map<String, OperatingPace>> $overrides$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppPaceScreenKt$AppPaceScreen$1$1(FeatureFlags featureFlags, MutableState<Map<String, OperatingPace>> mutableState, Context context, MutableState<List<Pair<String, String>>> mutableState2, Continuation<? super AppPaceScreenKt$AppPaceScreen$1$1> continuation) {
        super(2, continuation);
        this.$flags = featureFlags;
        this.$overrides$delegate = mutableState;
        this.$context = context;
        this.$apps$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppPaceScreenKt$AppPaceScreen$1$1(this.$flags, this.$overrides$delegate, this.$context, this.$apps$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppPaceScreenKt$AppPaceScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.AppPaceScreenKt$AppPaceScreen$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppPaceScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.AppPaceScreenKt$AppPaceScreen$1$1$1", f = "AppPaceScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ FeatureFlags $flags;
        final /* synthetic */ MutableState<Map<String, OperatingPace>> $overrides$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FeatureFlags featureFlags, MutableState<Map<String, OperatingPace>> mutableState, Context context, MutableState<List<Pair<String, String>>> mutableState2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$flags = featureFlags;
            this.$overrides$delegate = mutableState;
            this.$context = context;
            this.$apps$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$flags, this.$overrides$delegate, this.$context, this.$apps$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FeatureFlags featureFlags = this.$flags;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(featureFlags.appPaceOverrides());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                objM9749constructorimpl = MapsKt.emptyMap();
            }
            this.$overrides$delegate.setValue((Map) objM9749constructorimpl);
            MutableState<List<Pair<String, String>>> mutableState = this.$apps$delegate;
            Context context = this.$context;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                PackageManager packageManager = context.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                String packageName = context.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                objM9749constructorimpl2 = Result.m9749constructorimpl(AndroidScreenKt.launchableApps(packageManager, packageName));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl2) != null) {
                objM9749constructorimpl2 = CollectionsKt.emptyList();
            }
            mutableState.setValue((List) objM9749constructorimpl2);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$flags, this.$overrides$delegate, this.$context, this.$apps$delegate, null), this) == coroutine_suspended) {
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
}
