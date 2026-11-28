package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.decision.DecisionConfig;
import com.wangzan101.mika.settings.DecisionSettings;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: JevSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsScreen$5$1$1", f = "JevSettingsScreen.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
final class JevSettingsScreenKt$JevSettingsScreen$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ DecisionConfig $next;
    final /* synthetic */ MutableState<Integer> $notice$delegate;
    final /* synthetic */ DecisionSettings $settings;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JevSettingsScreenKt$JevSettingsScreen$5$1$1(DecisionSettings decisionSettings, DecisionConfig decisionConfig, String str, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2, Continuation<? super JevSettingsScreenKt$JevSettingsScreen$5$1$1> continuation) {
        super(2, continuation);
        this.$settings = decisionSettings;
        this.$next = decisionConfig;
        this.$apiKey = str;
        this.$notice$delegate = mutableState;
        this.$busy$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JevSettingsScreenKt$JevSettingsScreen$5$1$1(this.$settings, this.$next, this.$apiKey, this.$notice$delegate, this.$busy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((JevSettingsScreenKt$JevSettingsScreen$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        obj = BuildersKt.withContext(Dispatchers.getIO(), new JevSettingsScreenKt$JevSettingsScreen$5$1$1$ok$1(this.$settings, this.$next, this.$apiKey, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.$notice$delegate.setValue(Boxing.boxInt(((Boolean) obj).booleanValue() ? R.string.jev_test_success : R.string.jev_test_failed));
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                this.$notice$delegate.setValue(Boxing.boxInt(R.string.jev_test_failed));
            }
            JevSettingsScreenKt.JevSettingsScreen$lambda$12(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            JevSettingsScreenKt.JevSettingsScreen$lambda$12(this.$busy$delegate, false);
            throw th;
        }
    }
}
