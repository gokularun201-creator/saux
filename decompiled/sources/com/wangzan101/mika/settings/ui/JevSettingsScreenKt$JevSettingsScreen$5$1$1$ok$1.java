package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.model.decision.DecisionConfig;
import com.wangzan101.mika.settings.DecisionSettings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: JevSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.JevSettingsScreenKt$JevSettingsScreen$5$1$1$ok$1", f = "JevSettingsScreen.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
final class JevSettingsScreenKt$JevSettingsScreen$5$1$1$ok$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $apiKey;
    final /* synthetic */ DecisionConfig $next;
    final /* synthetic */ DecisionSettings $settings;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JevSettingsScreenKt$JevSettingsScreen$5$1$1$ok$1(DecisionSettings decisionSettings, DecisionConfig decisionConfig, String str, Continuation<? super JevSettingsScreenKt$JevSettingsScreen$5$1$1$ok$1> continuation) {
        super(2, continuation);
        this.$settings = decisionSettings;
        this.$next = decisionConfig;
        this.$apiKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JevSettingsScreenKt$JevSettingsScreen$5$1$1$ok$1(this.$settings, this.$next, this.$apiKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((JevSettingsScreenKt$JevSettingsScreen$5$1$1$ok$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = JevSettingsScreenKt.testDecisionConnection(this.$settings.testModel$app_release(this.$next, this.$apiKey), this);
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
