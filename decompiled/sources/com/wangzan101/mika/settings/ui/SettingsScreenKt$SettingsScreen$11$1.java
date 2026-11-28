package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.web.WebProxy;
import com.wangzan101.mika.settings.NetProxyStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.SettingsScreenKt$SettingsScreen$11$1", f = "SettingsScreen.kt", i = {}, l = {210, 211}, m = "invokeSuspend", n = {}, s = {})
final class SettingsScreenKt$SettingsScreen$11$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<WebProxy.Mode> $browserProxy$delegate;
    final /* synthetic */ NetProxyStore $proxies;
    final /* synthetic */ MutableState<String> $proxy$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsScreenKt$SettingsScreen$11$1(MutableState<String> mutableState, NetProxyStore netProxyStore, MutableState<WebProxy.Mode> mutableState2, Continuation<? super SettingsScreenKt$SettingsScreen$11$1> continuation) {
        super(2, continuation);
        this.$proxy$delegate = mutableState;
        this.$proxies = netProxyStore;
        this.$browserProxy$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsScreenKt$SettingsScreen$11$1(this.$proxy$delegate, this.$proxies, this.$browserProxy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsScreenKt$SettingsScreen$11$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SettingsScreenKt$SettingsScreen$11$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.SettingsScreenKt$SettingsScreen$11$1$1", f = "SettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ NetProxyStore $proxies;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NetProxyStore netProxyStore, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$proxies = netProxyStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$proxies, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$proxies.get();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<String> mutableState;
        MutableState<WebProxy.Mode> mutableState2;
        Object objWithContext;
        MutableState<WebProxy.Mode> mutableState3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (SettingsScreenKt.SettingsScreen$lambda$125(this.$proxy$delegate) == null) {
                mutableState = this.$proxy$delegate;
                this.L$0 = mutableState;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$proxies, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            mutableState2 = this.$browserProxy$delegate;
            this.L$0 = mutableState2;
            this.label = 2;
            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            mutableState3 = mutableState2;
            mutableState3.setValue((WebProxy.Mode) obj);
            return Unit.INSTANCE;
        }
        if (i == 1) {
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState3 = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState3.setValue((WebProxy.Mode) obj);
        return Unit.INSTANCE;
        mutableState.setValue((String) obj);
        mutableState2 = this.$browserProxy$delegate;
        this.L$0 = mutableState2;
        this.label = 2;
        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), this);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = objWithContext;
        mutableState3 = mutableState2;
        mutableState3.setValue((WebProxy.Mode) obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SettingsScreenKt$SettingsScreen$11$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/web/WebProxy$Mode;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.SettingsScreenKt$SettingsScreen$11$1$2", f = "SettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebProxy.Mode>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebProxy.Mode> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return WebProxy.INSTANCE.mode();
        }
    }
}
