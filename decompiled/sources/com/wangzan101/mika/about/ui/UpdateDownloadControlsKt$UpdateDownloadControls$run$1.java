package com.wangzan101.mika.about.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.ApkRejected;
import com.wangzan101.mika.about.ReleaseInfo;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UpdateDownloadControls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$UpdateDownloadControls$run$1", f = "UpdateDownloadControls.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
final class UpdateDownloadControlsKt$UpdateDownloadControls$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $action;
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Integer> $error$delegate;
    final /* synthetic */ MutableIntState $refresh$delegate;
    final /* synthetic */ ReleaseInfo $release;
    int label;

    /* JADX INFO: compiled from: UpdateDownloadControls.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApkRejected.Reason.values().length];
            try {
                iArr[ApkRejected.Reason.Corrupt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApkRejected.Reason.NotNewer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApkRejected.Reason.Signer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    UpdateDownloadControlsKt$UpdateDownloadControls$run$1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, MikaApp mikaApp, ReleaseInfo releaseInfo, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2, MutableIntState mutableIntState, Continuation<? super UpdateDownloadControlsKt$UpdateDownloadControls$run$1> continuation) {
        super(2, continuation);
        this.$action = function1;
        this.$app = mikaApp;
        this.$release = releaseInfo;
        this.$error$delegate = mutableState;
        this.$busy$delegate = mutableState2;
        this.$refresh$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateDownloadControlsKt$UpdateDownloadControls$run$1(this.$action, this.$app, this.$release, this.$error$delegate, this.$busy$delegate, this.$refresh$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateDownloadControlsKt$UpdateDownloadControls$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            Function1<Continuation<? super Unit>, Object> function1 = this.$action;
                            this.label = 1;
                            if (function1.invoke(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (Exception unused) {
                        this.$error$delegate.setValue(Boxing.boxInt(R.string.about_update_error));
                    }
                } catch (ApkRejected e) {
                    this.$app.getAutomaticUpdates$app_release().dismiss(this.$release);
                    MutableState<Integer> mutableState = this.$error$delegate;
                    int i3 = WhenMappings.$EnumSwitchMapping$0[e.getReason().ordinal()];
                    if (i3 == 1) {
                        i = R.string.about_update_bad_file;
                    } else if (i3 == 2) {
                        i = R.string.about_update_not_newer;
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i = R.string.about_update_bad_signer;
                    }
                    mutableState.setValue(Boxing.boxInt(i));
                }
                UpdateDownloadControlsKt.UpdateDownloadControls$lambda$5(this.$busy$delegate, false);
                this.$refresh$delegate.setIntValue(UpdateDownloadControlsKt.UpdateDownloadControls$lambda$10(this.$refresh$delegate) + 1);
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            UpdateDownloadControlsKt.UpdateDownloadControls$lambda$5(this.$busy$delegate, false);
            this.$refresh$delegate.setIntValue(UpdateDownloadControlsKt.UpdateDownloadControls$lambda$10(this.$refresh$delegate) + 1);
            throw th;
        }
    }
}
