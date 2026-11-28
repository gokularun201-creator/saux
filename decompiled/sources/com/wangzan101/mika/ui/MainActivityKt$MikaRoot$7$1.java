package com.wangzan101.mika.ui;

import android.content.Context;
import androidx.compose.runtime.State;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.self.SelfUiRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$7$1", f = "MainActivity.kt", i = {0}, l = {642}, m = "invokeSuspend", n = {"r"}, s = {"L$0"})
final class MainActivityKt$MikaRoot$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ Context $context;
    final /* synthetic */ NavStack $nav;
    final /* synthetic */ State<SelfUiRequest> $selfRequest$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$MikaRoot$7$1(NavStack navStack, MikaApp mikaApp, State<SelfUiRequest> state, Context context, Continuation<? super MainActivityKt$MikaRoot$7$1> continuation) {
        super(2, continuation);
        this.$nav = navStack;
        this.$app = mikaApp;
        this.$selfRequest$delegate = state;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$MikaRoot$7$1(this.$nav, this.$app, this.$selfRequest$delegate, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$MikaRoot$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SelfUiRequest selfUiRequestMikaRoot$lambda$90;
        SelfUiRequest selfUiRequest;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            selfUiRequestMikaRoot$lambda$90 = MainActivityKt.MikaRoot$lambda$90(this.$selfRequest$delegate);
            if (selfUiRequestMikaRoot$lambda$90 == null) {
                return Unit.INSTANCE;
            }
            if (selfUiRequestMikaRoot$lambda$90.getUrl() != null) {
                MainActivityKt.MikaRoot$openSelfUrl(this.$nav, this.$context, selfUiRequestMikaRoot$lambda$90.getUrl(), selfUiRequestMikaRoot$lambda$90.getNewTab(), selfUiRequestMikaRoot$lambda$90.getShow());
            } else if (selfUiRequestMikaRoot$lambda$90.getLoginHost() != null) {
                MainActivityKt.MikaRoot$openSelfLogin(this.$nav, this.$context, selfUiRequestMikaRoot$lambda$90.getLoginHost());
            } else if (selfUiRequestMikaRoot$lambda$90.getFile() != null) {
                this.L$0 = selfUiRequestMikaRoot$lambda$90;
                this.label = 1;
                if (MainActivityKt.MikaRoot$openSelfFile(this.$context, selfUiRequestMikaRoot$lambda$90.getFile(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                selfUiRequest = selfUiRequestMikaRoot$lambda$90;
            } else if (selfUiRequestMikaRoot$lambda$90.getScreen() != null) {
                this.$nav.push(MainActivityKt.route(selfUiRequestMikaRoot$lambda$90.getScreen()));
            }
            this.$app.getSelfUi().consumed(selfUiRequestMikaRoot$lambda$90.getId());
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        selfUiRequest = (SelfUiRequest) this.L$0;
        ResultKt.throwOnFailure(obj);
        selfUiRequestMikaRoot$lambda$90 = selfUiRequest;
        this.$app.getSelfUi().consumed(selfUiRequestMikaRoot$lambda$90.getId());
        return Unit.INSTANCE;
    }
}
