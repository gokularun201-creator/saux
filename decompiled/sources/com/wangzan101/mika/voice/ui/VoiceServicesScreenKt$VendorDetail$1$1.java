package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.voice.model.VoiceModelRefresher;
import com.wangzan101.mika.voice.model.VoiceService;
import com.wangzan101.mika.voice.model.VoiceVendor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorDetail$1$1", f = "VoiceServicesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VoiceServicesScreenKt$VendorDetail$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ListUi> $list$delegate;
    final /* synthetic */ VoiceModelRefresher $refresher;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ VoiceService $service;
    final /* synthetic */ VoiceVendor $vendor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceServicesScreenKt$VendorDetail$1$1(VoiceVendor voiceVendor, VoiceService voiceService, CoroutineScope coroutineScope, MutableState<ListUi> mutableState, VoiceModelRefresher voiceModelRefresher, Continuation<? super VoiceServicesScreenKt$VendorDetail$1$1> continuation) {
        super(2, continuation);
        this.$vendor = voiceVendor;
        this.$service = voiceService;
        this.$scope = coroutineScope;
        this.$list$delegate = mutableState;
        this.$refresher = voiceModelRefresher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceServicesScreenKt$VendorDetail$1$1(this.$vendor, this.$service, this.$scope, this.$list$delegate, this.$refresher, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceServicesScreenKt$VendorDetail$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VoiceVendor voiceVendor = this.$vendor;
        if ((voiceVendor != null ? voiceVendor.getLister() : null) != null && VoiceServicesScreenKt.listedThisRun.add(this.$service.getId())) {
            VoiceServicesScreenKt.VendorDetail$refresh(this.$scope, this.$list$delegate, this.$refresher, this.$service);
        }
        return Unit.INSTANCE;
    }
}
