package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ModelEndpoint;
import com.wangzan101.mika.settings.ProbeResult;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderServicesKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: ModelSetupFormOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/settings/ProbeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$probeModel$result$1", f = "ModelSetupFormOps.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupFormOpsKt$probeModel$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProbeResult>, Object> {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ Capabilities $caps;
    final /* synthetic */ ModelEndpoint $endpoint;
    final /* synthetic */ String $key;
    final /* synthetic */ ProviderConfig.Kind $kind;
    final /* synthetic */ String $model;
    final /* synthetic */ String $providerId;
    final /* synthetic */ String $sessionHeader;
    final /* synthetic */ ModelSetupViewModel $this_probeModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupFormOpsKt$probeModel$result$1(ModelSetupViewModel modelSetupViewModel, ProviderConfig.Kind kind, String str, String str2, String str3, String str4, ModelEndpoint modelEndpoint, Capabilities capabilities, String str5, Continuation<? super ModelSetupFormOpsKt$probeModel$result$1> continuation) {
        super(2, continuation);
        this.$this_probeModel = modelSetupViewModel;
        this.$kind = kind;
        this.$baseUrl = str;
        this.$key = str2;
        this.$sessionHeader = str3;
        this.$model = str4;
        this.$endpoint = modelEndpoint;
        this.$caps = capabilities;
        this.$providerId = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelSetupFormOpsKt$probeModel$result$1(this.$this_probeModel, this.$kind, this.$baseUrl, this.$key, this.$sessionHeader, this.$model, this.$endpoint, this.$caps, this.$providerId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProbeResult> continuation) {
        return ((ModelSetupFormOpsKt$probeModel$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$probeModel$result$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/settings/ProbeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$probeModel$result$1$1", f = "ModelSetupFormOps.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProbeResult>, Object> {
        final /* synthetic */ String $baseUrl;
        final /* synthetic */ Capabilities $caps;
        final /* synthetic */ ModelEndpoint $endpoint;
        final /* synthetic */ String $key;
        final /* synthetic */ ProviderConfig.Kind $kind;
        final /* synthetic */ String $model;
        final /* synthetic */ String $providerId;
        final /* synthetic */ String $sessionHeader;
        final /* synthetic */ ModelSetupViewModel $this_probeModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ModelSetupViewModel modelSetupViewModel, ProviderConfig.Kind kind, String str, String str2, String str3, String str4, ModelEndpoint modelEndpoint, Capabilities capabilities, String str5, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_probeModel = modelSetupViewModel;
            this.$kind = kind;
            this.$baseUrl = str;
            this.$key = str2;
            this.$sessionHeader = str3;
            this.$model = str4;
            this.$endpoint = modelEndpoint;
            this.$caps = capabilities;
            this.$providerId = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_probeModel, this.$kind, this.$baseUrl, this.$key, this.$sessionHeader, this.$model, this.$endpoint, this.$caps, this.$providerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProbeResult> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ProviderServicesKt.probe(this.$this_probeModel.getStore(), this.$kind, this.$baseUrl, this.$key, this.$sessionHeader, this.$model, this.$endpoint, this.$caps, this.$providerId, this);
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = TimeoutKt.withTimeout(20000L, new AnonymousClass1(this.$this_probeModel, this.$kind, this.$baseUrl, this.$key, this.$sessionHeader, this.$model, this.$endpoint, this.$caps, this.$providerId, null), this);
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
