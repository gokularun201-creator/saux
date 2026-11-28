package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.voice.model.VoiceModelRefresher;
import com.wangzan101.mika.voice.model.VoiceService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceServicesScreenKt$VendorDetail$2$1$2$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<ListUi> $list$delegate;
    final /* synthetic */ VoiceModelRefresher $refresher;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ VoiceService $service;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceServicesScreenKt$VendorDetail$2$1$2$1$1(CoroutineScope coroutineScope, MutableState<ListUi> mutableState, VoiceModelRefresher voiceModelRefresher, VoiceService voiceService) {
        super(0, Intrinsics.Kotlin.class, "refresh", "VendorDetail$refresh(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lcom/wangzan101/mika/voice/model/VoiceModelRefresher;Lcom/wangzan101/mika/voice/model/VoiceService;)V", 0);
        this.$scope = coroutineScope;
        this.$list$delegate = mutableState;
        this.$refresher = voiceModelRefresher;
        this.$service = voiceService;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        VoiceServicesScreenKt.VendorDetail$refresh(this.$scope, this.$list$delegate, this.$refresher, this.$service);
    }
}
