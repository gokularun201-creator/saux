package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.oauth.AccountSignInException;
import com.wangzan101.mika.core.model.oauth.AccountSignInFailure;
import com.wangzan101.mika.settings.AccountOutcome;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.Provider;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ModelSetupSignInOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithAccount$started$1", f = "ModelSetupSignInOps.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupSignInOpsKt$signInWithAccount$started$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SignInBrowser $browser;
    final /* synthetic */ AccountProvider $provider;
    final /* synthetic */ ModelSetupViewModel $this_signInWithAccount;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupSignInOpsKt$signInWithAccount$started$1(ModelSetupViewModel modelSetupViewModel, SignInBrowser signInBrowser, AccountProvider accountProvider, Continuation<? super ModelSetupSignInOpsKt$signInWithAccount$started$1> continuation) {
        super(2, continuation);
        this.$this_signInWithAccount = modelSetupViewModel;
        this.$browser = signInBrowser;
        this.$provider = accountProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelSetupSignInOpsKt$signInWithAccount$started$1(this.$this_signInWithAccount, this.$browser, this.$provider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ModelSetupSignInOpsKt$signInWithAccount$started$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext;
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objWithContext = BuildersKt.withContext(this.$this_signInWithAccount.getIo(), new AnonymousClass1(this.$provider, this.$this_signInWithAccount, this.$browser, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            }
            Pair pair = (Pair) objWithContext;
            Provider provider = (Provider) pair.component1();
            ModelListResult.Failed failed = (ModelListResult.Failed) pair.component2();
            this.$browser.returnToApp();
            MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_signInWithAccount.get_state$app_release();
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
            } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : failed != null ? MapsKt.plus(modelSetupUi.getListing(), TuplesKt.to(provider.getId(), new ListState.Failed(failed.getMessage()))) : MapsKt.minus(modelSetupUi.getListing(), provider.getId()), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
            this.$this_signInWithAccount.getSignIns().finishAccount(new AccountOutcome(this.$provider.getTarget(), provider.getId(), null, 4, null));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AccountSignInException accountSignInException = e2 instanceof AccountSignInException ? (AccountSignInException) e2 : null;
            if (accountSignInException == null) {
                accountSignInException = new AccountSignInException(AccountSignInFailure.Network, null, e2, 2, null);
            }
            this.$this_signInWithAccount.getSignIns().recordAccountFailure(this.$provider.name(), accountSignInException.getReason().name(), accountSignInException.getCode());
            this.$browser.returnToApp();
            this.$this_signInWithAccount.getSignIns().finishAccount(new AccountOutcome(this.$provider.getTarget(), null, ModelsCopy.INSTANCE.accountFailure(accountSignInException), 2, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithAccount$started$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/settings/Provider;", "Lcom/wangzan101/mika/core/model/ModelListResult$Failed;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithAccount$started$1$1", f = "ModelSetupSignInOps.kt", i = {}, l = {114, 115}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Provider, ? extends ModelListResult.Failed>>, Object> {
        final /* synthetic */ SignInBrowser $browser;
        final /* synthetic */ AccountProvider $provider;
        final /* synthetic */ ModelSetupViewModel $this_signInWithAccount;
        int label;

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithAccount$started$1$1$WhenMappings */
        /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccountProvider.values().length];
                try {
                    iArr[AccountProvider.Xai.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AccountProvider.OpenRouter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AccountProvider accountProvider, ModelSetupViewModel modelSetupViewModel, SignInBrowser signInBrowser, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$provider = accountProvider;
            this.$this_signInWithAccount = modelSetupViewModel;
            this.$browser = signInBrowser;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$provider, this.$this_signInWithAccount, this.$browser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Provider, ? extends ModelListResult.Failed>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Provider, ModelListResult.Failed>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Provider, ModelListResult.Failed>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.$provider.ordinal()];
                if (i2 == 1) {
                    this.label = 1;
                    obj = ModelSetupSignInOpsKt.connectXai(this.$this_signInWithAccount, this.$browser, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pair = (Pair) obj;
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.label = 2;
                    obj = ModelSetupSignInOpsKt.connectOpenRouter(this.$this_signInWithAccount, this.$browser, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pair = (Pair) obj;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                pair = (Pair) obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                pair = (Pair) obj;
            }
            Provider provider = (Provider) pair.component1();
            ModelListResult modelListResult = (ModelListResult) pair.component2();
            if (!this.$this_signInWithAccount.getStore().getRoles().getValue().getHasMain()) {
                List listOfProvider$default = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, this.$this_signInWithAccount.getStore().list(), false, 4, null);
                String strDefaultMain$default = ModelOptions.defaultMain$default(ModelOptions.INSTANCE, listOfProvider$default, null, 2, null);
                if (strDefaultMain$default == null) {
                    ModelOption modelOption = (ModelOption) CollectionsKt.firstOrNull(listOfProvider$default);
                    strDefaultMain$default = modelOption != null ? modelOption.getId() : null;
                }
                if (strDefaultMain$default != null) {
                    Boxing.boxBoolean(ModelSetupPickOpsKt.use(this.$this_signInWithAccount, ModelRole.Main, provider, strDefaultMain$default, listOfProvider$default));
                }
            }
            return TuplesKt.to(provider, modelListResult instanceof ModelListResult.Failed ? (ModelListResult.Failed) modelListResult : null);
        }
    }
}
