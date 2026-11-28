package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.voice.model.VoiceListRefresh;
import com.wangzan101.mika.voice.model.VoiceModelRefresher;
import com.wangzan101.mika.voice.model.VoiceService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorDetail$refresh$1", f = "VoiceServicesScreen.kt", i = {}, l = {BZip2Constants.MAX_ALPHA_SIZE}, m = "invokeSuspend", n = {}, s = {})
final class VoiceServicesScreenKt$VendorDetail$refresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ListUi> $list$delegate;
    final /* synthetic */ VoiceModelRefresher $refresher;
    final /* synthetic */ VoiceService $service;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceServicesScreenKt$VendorDetail$refresh$1(VoiceModelRefresher voiceModelRefresher, VoiceService voiceService, MutableState<ListUi> mutableState, Continuation<? super VoiceServicesScreenKt$VendorDetail$refresh$1> continuation) {
        super(2, continuation);
        this.$refresher = voiceModelRefresher;
        this.$service = voiceService;
        this.$list$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceServicesScreenKt$VendorDetail$refresh$1(this.$refresher, this.$service, this.$list$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceServicesScreenKt$VendorDetail$refresh$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<ListUi> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableState<ListUi> mutableState2 = this.$list$delegate;
            this.L$0 = mutableState2;
            this.label = 1;
            Object objRefresh = this.$refresher.refresh(this.$service.getId(), this);
            if (objRefresh == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objRefresh;
            mutableState = mutableState2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue(new ListUi.Result((VoiceListRefresh) obj));
        return Unit.INSTANCE;
    }
}
