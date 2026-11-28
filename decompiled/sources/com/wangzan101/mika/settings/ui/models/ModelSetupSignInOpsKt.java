package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.chatgpt.ChatGptAuth;
import com.wangzan101.mika.core.model.chatgpt.ChatGptSession;
import com.wangzan101.mika.core.model.chatgpt.ChatGptSessionKt;
import com.wangzan101.mika.core.model.chatgpt.SignInException;
import com.wangzan101.mika.core.model.chatgpt.SignInFailure;
import com.wangzan101.mika.core.model.oauth.AccountSession;
import com.wangzan101.mika.core.model.oauth.AccountSignInException;
import com.wangzan101.mika.core.model.oauth.DeviceChallenge;
import com.wangzan101.mika.core.model.oauth.OpenRouterAuth;
import com.wangzan101.mika.core.model.oauth.OpenRouterAuthKt;
import com.wangzan101.mika.core.model.oauth.XaiAuth;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ChatGptSignIns;
import com.wangzan101.mika.settings.DevicePrompt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderAccountsKt;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderServicesKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ModelSetupSignInOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t*\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0080@¢\u0006\u0002\u0010\u000e\u001a&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t*\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0080@¢\u0006\u0002\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0014\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0015\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0016\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018\u001a\u0012\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0018¨\u0006\u001a"}, d2 = {"signInWithChatGpt", "", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;", "cancelChatGptSignIn", "dismissChatGptWelcome", "signInWithAccount", "provider", "Lcom/wangzan101/mika/settings/ui/models/AccountProvider;", "connectXai", "Lkotlin/Pair;", "Lcom/wangzan101/mika/settings/Provider;", "Lcom/wangzan101/mika/core/model/ModelListResult;", LazyWebPort.UNAVAILABLE, "Lcom/wangzan101/mika/settings/ui/models/SignInBrowser;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/settings/ui/models/SignInBrowser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectOpenRouter", "publishDevice", "c", "Lcom/wangzan101/mika/core/model/oauth/DeviceChallenge;", "cancelAccountSignIn", "dismissAccountFailure", "signedInShown", "signOutAccount", "providerId", "", "signOutChatGpt", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupSignInOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$connectOpenRouter$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt", f = "ModelSetupSignInOps.kt", i = {0, 1, 1, 1}, l = {150, 152}, m = "connectOpenRouter", n = {"$this$connectOpenRouter", "$this$connectOpenRouter", "key", "existing"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSetupSignInOpsKt.connectOpenRouter(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$connectXai$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt", f = "ModelSetupSignInOps.kt", i = {0, 1, 1, 1}, l = {142, 144}, m = "connectXai", n = {"$this$connectXai", "$this$connectXai", "session", "existing"}, s = {"L$0", "L$0", "L$1", "L$2"})
    static final class C16851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16851(Continuation<? super C16851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSetupSignInOpsKt.connectXai(null, null, this);
        }
    }

    public static final void signInWithChatGpt(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        SignInBrowser browser = modelSetupViewModel.getBrowser();
        if (browser == null || Intrinsics.areEqual(modelSetupViewModel.get_state$app_release().getValue().getChatGptSignIn(), ListState.Running.INSTANCE) || modelSetupViewModel.getSignIns().getRunning().getValue().booleanValue()) {
            return;
        }
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : ListState.Running.INSTANCE, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
        ChatGptSignIns.start$default(modelSetupViewModel.getSignIns(), null, null, null, new AnonymousClass2(modelSetupViewModel, browser, null), 7, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithChatGpt$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithChatGpt$2", f = "ModelSetupSignInOps.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SignInBrowser $browser;
        final /* synthetic */ ModelSetupViewModel $this_signInWithChatGpt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ModelSetupViewModel modelSetupViewModel, SignInBrowser signInBrowser, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_signInWithChatGpt = modelSetupViewModel;
            this.$browser = signInBrowser;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_signInWithChatGpt, this.$browser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Object objWithContext;
            ModelSetupUi value2;
            ModelSetupUi modelSetupUi2;
            ListState.Idle idle;
            Map mapMinus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(this.$this_signInWithChatGpt.getIo(), new AnonymousClass1(this.$this_signInWithChatGpt, this.$browser, null), this);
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
                String str = (String) pair.component1();
                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                this.$browser.returnToApp();
                Provider providerChatGptProvider = ProviderAccountsKt.chatGptProvider(this.$this_signInWithChatGpt.getStore());
                String id = providerChatGptProvider != null ? providerChatGptProvider.getId() : null;
                MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_signInWithChatGpt.get_state$app_release();
                ModelSetupViewModel modelSetupViewModel = this.$this_signInWithChatGpt;
                do {
                    value2 = mutableStateFlow.getValue();
                    modelSetupUi2 = value2;
                    idle = ListState.Idle.INSTANCE;
                    if (str == null || id == null) {
                        mapMinus = MapsKt.minus(modelSetupUi2.getListing(), id == null ? "" : id);
                    } else {
                        mapMinus = MapsKt.plus(modelSetupUi2.getListing(), TuplesKt.to(id, new ListState.Failed(str)));
                    }
                } while (!mutableStateFlow.compareAndSet(value2, modelSetupViewModel.snapshot$app_release(modelSetupUi2.copy((33423356 & 1) != 0 ? modelSetupUi2.form : null, (33423356 & 2) != 0 ? modelSetupUi2.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi2.providers : null, (33423356 & 8) != 0 ? modelSetupUi2.configs : null, (33423356 & 16) != 0 ? modelSetupUi2.roles : null, (33423356 & 32) != 0 ? modelSetupUi2.groups : null, (33423356 & 64) != 0 ? modelSetupUi2.keyed : null, (33423356 & 128) != 0 ? modelSetupUi2.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi2.listing : mapMinus, (33423356 & 512) != 0 ? modelSetupUi2.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi2.chatGptSignIn : idle, (33423356 & 2048) != 0 ? modelSetupUi2.chatGptWelcome : zBooleanValue, (33423356 & 4096) != 0 ? modelSetupUi2.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi2.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi2.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi2.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi2.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi2.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi2.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi2.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi2.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi2.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi2.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi2.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi2.speechTesting : null))));
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                SignInException signInException = e2 instanceof SignInException ? (SignInException) e2 : null;
                if (signInException == null) {
                    SignInFailure signInFailure = SignInFailure.Network;
                    String message = e2.getMessage();
                    signInException = new SignInException(signInFailure, message == null ? "" : message, e2, null, 8, null);
                }
                this.$this_signInWithChatGpt.getSignIns().recordFailure(signInException);
                this.$browser.returnToApp();
                MutableStateFlow<ModelSetupUi> mutableStateFlow2 = this.$this_signInWithChatGpt.get_state$app_release();
                do {
                    value = mutableStateFlow2.getValue();
                    modelSetupUi = value;
                } while (!mutableStateFlow2.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : new ListState.Failed(ModelsCopy.INSTANCE.chatGptFailure(signInException.getReason(), signInException.getCode())), (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithChatGpt$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithChatGpt$2$1", f = "ModelSetupSignInOps.kt", i = {0, 0, 1, 1, 1}, l = {55, 60}, m = "invokeSuspend", n = {"clientId", "existing", "clientId", "existing", "session"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Boolean>>, Object> {
            final /* synthetic */ SignInBrowser $browser;
            final /* synthetic */ ModelSetupViewModel $this_signInWithChatGpt;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ModelSetupViewModel modelSetupViewModel, SignInBrowser signInBrowser, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_signInWithChatGpt = modelSetupViewModel;
                this.$browser = signInBrowser;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_signInWithChatGpt, this.$browser, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Boolean>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<String, Boolean>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Boolean>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:24:0x00f0  */
            /* JADX WARN: Code duplicated, block: B:25:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:29:0x00fd A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:30:0x00ff  */
            /* JADX WARN: Code duplicated, block: B:31:0x0105  */
            /* JADX WARN: Code duplicated, block: B:33:0x0108  */
            /* JADX WARN: Code duplicated, block: B:36:0x0126  */
            /* JADX WARN: Code duplicated, block: B:38:0x0142  */
            /* JADX WARN: Code duplicated, block: B:40:0x014a  */
            /* JADX WARN: Code duplicated, block: B:41:0x014f  */
            /* JADX WARN: Code duplicated, block: B:43:0x0152  */
            /* JADX WARN: Code duplicated, block: B:46:0x0161  */
            /* JADX WARN: Code duplicated, block: B:47:0x0164  */
            /* JADX WARN: Code duplicated, block: B:49:0x0167  */
            /* JADX WARN: Code duplicated, block: B:52:0x016e  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                Object objSignInWithChatGpt;
                String str;
                Provider provider;
                Object objListModels$default;
                ChatGptSession chatGptSession;
                ModelListResult modelListResult;
                ModelListResult.Ok ok;
                List<ListedModel> listEmptyList;
                Provider providerConnectChatGpt;
                ModelListResult.Failed failed;
                List listOfProvider$default;
                String strDefaultMain$default;
                ModelOption modelOption;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        provider = (Provider) this.L$1;
                        str = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objSignInWithChatGpt = obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        chatGptSession = (ChatGptSession) this.L$2;
                        provider = (Provider) this.L$1;
                        str = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objListModels$default = obj;
                    }
                    modelListResult = (ModelListResult) objListModels$default;
                    ProviderStore store = this.$this_signInWithChatGpt.getStore();
                    if (modelListResult instanceof ModelListResult.Ok) {
                        ok = (ModelListResult.Ok) modelListResult;
                    } else {
                        ok = null;
                    }
                    if (ok != null || (listEmptyList = ok.getModels()) == null) {
                        if (provider != null) {
                            listEmptyList = provider.getModels();
                        } else {
                            listEmptyList = null;
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    }
                    providerConnectChatGpt = ProviderAccountsKt.connectChatGpt(store, chatGptSession, listEmptyList);
                    if (!this.$this_signInWithChatGpt.getStore().getRoles().getValue().getHasMain()) {
                        listOfProvider$default = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, providerConnectChatGpt, this.$this_signInWithChatGpt.getStore().list(), false, 4, null);
                        strDefaultMain$default = ModelOptions.defaultMain$default(ModelOptions.INSTANCE, listOfProvider$default, null, 2, null);
                        if (strDefaultMain$default == null) {
                            modelOption = (ModelOption) CollectionsKt.firstOrNull(listOfProvider$default);
                            if (modelOption != null) {
                                strDefaultMain$default = modelOption.getId();
                            } else {
                                strDefaultMain$default = null;
                            }
                        }
                        if (strDefaultMain$default != null) {
                            Boxing.boxBoolean(ModelSetupPickOpsKt.use(this.$this_signInWithChatGpt, ModelRole.Main, providerConnectChatGpt, strDefaultMain$default, listOfProvider$default));
                        }
                    }
                    if (modelListResult instanceof ModelListResult.Failed) {
                        failed = (ModelListResult.Failed) modelListResult;
                    } else {
                        failed = null;
                    }
                    return TuplesKt.to(failed != null ? failed.getMessage() : null, Boxing.boxBoolean(str == null));
                }
                ResultKt.throwOnFailure(obj);
                Pair<String, String> pairChatGptRegistration = ProviderAccountsKt.chatGptRegistration(this.$this_signInWithChatGpt.getStore());
                String strComponent1 = pairChatGptRegistration.component1();
                String strComponent2 = pairChatGptRegistration.component2();
                Provider providerChatGptProvider = ProviderAccountsKt.chatGptProvider(this.$this_signInWithChatGpt.getStore());
                ChatGptAuth chatGptAuth = this.$this_signInWithChatGpt.getStore().getChatGptAuth();
                ChatGptSession chatGptSession2 = providerChatGptProvider != null ? ProviderAccountsKt.chatGptSession(this.$this_signInWithChatGpt.getStore(), providerChatGptProvider.getId()) : null;
                ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$2 modelSetupSignInOpsKt$signInWithChatGpt$2$1$session$2 = new ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$2(this.$browser);
                ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$3 modelSetupSignInOpsKt$signInWithChatGpt$2$1$session$3 = new ModelSetupSignInOpsKt$signInWithChatGpt$2$1$session$3(this.$this_signInWithChatGpt.getStore());
                final SignInBrowser signInBrowser = this.$browser;
                this.L$0 = strComponent2;
                this.L$1 = providerChatGptProvider;
                this.label = 1;
                objSignInWithChatGpt = ChatGptSessionKt.signInWithChatGpt(chatGptAuth, strComponent1, strComponent2, chatGptSession2, modelSetupSignInOpsKt$signInWithChatGpt$2$1$session$2, modelSetupSignInOpsKt$signInWithChatGpt$2$1$session$3, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signInWithChatGpt$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ModelSetupSignInOpsKt.AnonymousClass2.AnonymousClass1.invokeSuspend$lambda$2(signInBrowser, (SignInException) obj2);
                    }
                }, (896 & 128) != 0 ? 300000L : 0L, (896 & 256) != 0 ? 20000L : 0L, (896 & 512) != 0 ? ChatGptSessionKt.C14002.INSTANCE : null, this);
                if (objSignInWithChatGpt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = strComponent2;
                provider = providerChatGptProvider;
                ChatGptSession chatGptSession3 = (ChatGptSession) objSignInWithChatGpt;
                this.L$0 = str;
                this.L$1 = provider;
                this.L$2 = chatGptSession3;
                this.label = 2;
                objListModels$default = ProviderServicesKt.listModels$default(this.$this_signInWithChatGpt.getStore(), ProviderConfig.Kind.ChatGpt, "https://api.openai.com/v1", chatGptSession3.getAccessToken(), null, this, 8, null);
                if (objListModels$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatGptSession = chatGptSession3;
                modelListResult = (ModelListResult) objListModels$default;
                ProviderStore store2 = this.$this_signInWithChatGpt.getStore();
                if (modelListResult instanceof ModelListResult.Ok) {
                    ok = (ModelListResult.Ok) modelListResult;
                } else {
                    ok = null;
                }
                if (ok != null) {
                    if (provider != null) {
                        listEmptyList = provider.getModels();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                } else {
                    if (provider != null) {
                        listEmptyList = provider.getModels();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                }
                providerConnectChatGpt = ProviderAccountsKt.connectChatGpt(store2, chatGptSession, listEmptyList);
                if (!this.$this_signInWithChatGpt.getStore().getRoles().getValue().getHasMain()) {
                    listOfProvider$default = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, providerConnectChatGpt, this.$this_signInWithChatGpt.getStore().list(), false, 4, null);
                    strDefaultMain$default = ModelOptions.defaultMain$default(ModelOptions.INSTANCE, listOfProvider$default, null, 2, null);
                    if (strDefaultMain$default == null) {
                        modelOption = (ModelOption) CollectionsKt.firstOrNull(listOfProvider$default);
                        if (modelOption != null) {
                            strDefaultMain$default = modelOption.getId();
                        } else {
                            strDefaultMain$default = null;
                        }
                    }
                    if (strDefaultMain$default != null) {
                        Boxing.boxBoolean(ModelSetupPickOpsKt.use(this.$this_signInWithChatGpt, ModelRole.Main, providerConnectChatGpt, strDefaultMain$default, listOfProvider$default));
                    }
                }
                if (modelListResult instanceof ModelListResult.Failed) {
                    failed = (ModelListResult.Failed) modelListResult;
                } else {
                    failed = null;
                }
                return TuplesKt.to(failed != null ? failed.getMessage() : null, Boxing.boxBoolean(str == null));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String invokeSuspend$lambda$2(SignInBrowser signInBrowser, SignInException signInException) {
                return signInBrowser.page(signInException != null ? ModelsCopy.INSTANCE.chatGptFailure(signInException.getReason(), signInException.getCode()) : null);
            }
        }
    }

    public static final void cancelChatGptSignIn(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        modelSetupViewModel.getSignIns().cancel();
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : ListState.Idle.INSTANCE, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void dismissChatGptWelcome(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void signInWithAccount(ModelSetupViewModel modelSetupViewModel, AccountProvider provider) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        ModelSetupUi value2;
        ModelSetupUi modelSetupUi2;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        SignInBrowser browser = modelSetupViewModel.getBrowser();
        if (browser == null || modelSetupViewModel.getSignIns().getRunning().getValue().booleanValue() || modelSetupViewModel.get_state$app_release().getValue().getAccountSignIn().getRunning() || Intrinsics.areEqual(modelSetupViewModel.get_state$app_release().getValue().getChatGptSignIn(), ListState.Running.INSTANCE)) {
            return;
        }
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : new AccountSignInUi(provider, true, null, null, 0L, null, 60, null), (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
        if (modelSetupViewModel.getSignIns().start(provider.getTarget(), UiTextKt.tr(R.string.account_signin_notif_title, new Object[0]), UiTextKt.tr(R.string.account_signin_notif_body, new Object[0]), new ModelSetupSignInOpsKt$signInWithAccount$started$1(modelSetupViewModel, browser, provider, null))) {
            return;
        }
        MutableStateFlow<ModelSetupUi> mutableStateFlow2 = modelSetupViewModel.get_state$app_release();
        do {
            value2 = mutableStateFlow2.getValue();
            modelSetupUi2 = value2;
        } while (!mutableStateFlow2.compareAndSet(value2, modelSetupUi2.copy((33423356 & 1) != 0 ? modelSetupUi2.form : null, (33423356 & 2) != 0 ? modelSetupUi2.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi2.providers : null, (33423356 & 8) != 0 ? modelSetupUi2.configs : null, (33423356 & 16) != 0 ? modelSetupUi2.roles : null, (33423356 & 32) != 0 ? modelSetupUi2.groups : null, (33423356 & 64) != 0 ? modelSetupUi2.keyed : null, (33423356 & 128) != 0 ? modelSetupUi2.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi2.listing : null, (33423356 & 512) != 0 ? modelSetupUi2.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi2.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi2.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi2.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi2.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi2.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi2.accountSignIn : new AccountSignInUi(null, false, null, null, 0L, null, 63, null), (33423356 & 65536) != 0 ? modelSetupUi2.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi2.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi2.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi2.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi2.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi2.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi2.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi2.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi2.speechTesting : null)));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object connectXai(ModelSetupViewModel modelSetupViewModel, SignInBrowser signInBrowser, Continuation<? super Pair<Provider, ? extends ModelListResult>> continuation) {
        C16851 c16851;
        AccountSession accountSession;
        ModelSetupViewModel modelSetupViewModel2;
        Provider provider;
        ModelListResult modelListResult;
        ModelListResult.Ok ok;
        List<ListedModel> models;
        List<ListedModel> listEmptyList;
        if (continuation instanceof C16851) {
            c16851 = (C16851) continuation;
            if ((c16851.label & Integer.MIN_VALUE) != 0) {
                c16851.label -= Integer.MIN_VALUE;
            } else {
                c16851 = new C16851(continuation);
            }
        } else {
            c16851 = new C16851(continuation);
        }
        Object objSignIn$default = c16851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16851.label;
        if (i != 0) {
            if (i == 1) {
                modelSetupViewModel = (ModelSetupViewModel) c16851.L$0;
                ResultKt.throwOnFailure(objSignIn$default);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                provider = (Provider) c16851.L$2;
                accountSession = (AccountSession) c16851.L$1;
                modelSetupViewModel2 = (ModelSetupViewModel) c16851.L$0;
                ResultKt.throwOnFailure(objSignIn$default);
            }
            modelListResult = (ModelListResult) objSignIn$default;
            ProviderStore store = modelSetupViewModel2.getStore();
            if (modelListResult instanceof ModelListResult.Ok) {
                ok = (ModelListResult.Ok) modelListResult;
            } else {
                ok = null;
            }
            if (ok != null || (listEmptyList = ok.getModels()) == null) {
                models = provider != null ? provider.getModels() : null;
                if (models == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = models;
                }
            }
            return TuplesKt.to(ProviderAccountsKt.connectAccount(store, accountSession, listEmptyList), modelListResult);
        }
        ResultKt.throwOnFailure(objSignIn$default);
        XaiAuth xaiAuth = modelSetupViewModel.getStore().getXaiAuth();
        ModelSetupSignInOpsKt$connectXai$session$1 modelSetupSignInOpsKt$connectXai$session$1 = new ModelSetupSignInOpsKt$connectXai$session$1(signInBrowser);
        ModelSetupSignInOpsKt$connectXai$session$2 modelSetupSignInOpsKt$connectXai$session$2 = new ModelSetupSignInOpsKt$connectXai$session$2(modelSetupViewModel);
        c16851.L$0 = modelSetupViewModel;
        c16851.label = 1;
        objSignIn$default = XaiAuth.signIn$default(xaiAuth, modelSetupSignInOpsKt$connectXai$session$1, modelSetupSignInOpsKt$connectXai$session$2, null, null, c16851, 12, null);
        if (objSignIn$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        accountSession = (AccountSession) objSignIn$default;
        Provider providerXaiProvider = ProviderAccountsKt.xaiProvider(modelSetupViewModel.getStore());
        ProviderStore store2 = modelSetupViewModel.getStore();
        ProviderConfig.Kind kind = ProviderConfig.Kind.Xai;
        String apiBase = accountSession.getApiBase();
        if (StringsKt.isBlank(apiBase)) {
            apiBase = XaiAuth.API_BASE;
        }
        String accessToken = accountSession.getAccessToken();
        c16851.L$0 = modelSetupViewModel;
        c16851.L$1 = accountSession;
        c16851.L$2 = providerXaiProvider;
        c16851.label = 2;
        Object objListModels$default = ProviderServicesKt.listModels$default(store2, kind, apiBase, accessToken, null, c16851, 8, null);
        if (objListModels$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        modelSetupViewModel2 = modelSetupViewModel;
        provider = providerXaiProvider;
        objSignIn$default = objListModels$default;
        modelListResult = (ModelListResult) objSignIn$default;
        ProviderStore store3 = modelSetupViewModel2.getStore();
        if (modelListResult instanceof ModelListResult.Ok) {
            ok = (ModelListResult.Ok) modelListResult;
        } else {
            ok = null;
        }
        if (ok != null) {
            if (provider != null) {
            }
            if (models == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = models;
            }
        } else {
            if (provider != null) {
            }
            if (models == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = models;
            }
        }
        return TuplesKt.to(ProviderAccountsKt.connectAccount(store3, accountSession, listEmptyList), modelListResult);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object connectOpenRouter(ModelSetupViewModel modelSetupViewModel, final SignInBrowser signInBrowser, Continuation<? super Pair<Provider, ? extends ModelListResult>> continuation) {
        AnonymousClass1 anonymousClass1;
        ModelSetupViewModel modelSetupViewModel2;
        String str;
        ModelSetupViewModel modelSetupViewModel3;
        Provider provider;
        ModelListResult modelListResult;
        ModelListResult.Ok ok;
        List<ListedModel> models;
        List<ListedModel> listEmptyList;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSignInWithOpenRouter = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                modelSetupViewModel2 = (ModelSetupViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSignInWithOpenRouter);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                provider = (Provider) anonymousClass1.L$2;
                str = (String) anonymousClass1.L$1;
                modelSetupViewModel3 = (ModelSetupViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSignInWithOpenRouter);
            }
            modelListResult = (ModelListResult) objSignInWithOpenRouter;
            ProviderStore store = modelSetupViewModel3.getStore();
            if (modelListResult instanceof ModelListResult.Ok) {
                ok = (ModelListResult.Ok) modelListResult;
            } else {
                ok = null;
            }
            if (ok != null || (listEmptyList = ok.getModels()) == null) {
                models = provider != null ? provider.getModels() : null;
                if (models == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = models;
                }
            }
            return TuplesKt.to(ProviderAccountsKt.connectOpenRouter(store, str, listEmptyList), modelListResult);
        }
        ResultKt.throwOnFailure(objSignInWithOpenRouter);
        OpenRouterAuth openRouterAuth = modelSetupViewModel.getStore().getOpenRouterAuth();
        ModelSetupSignInOpsKt$connectOpenRouter$key$1 modelSetupSignInOpsKt$connectOpenRouter$key$1 = new ModelSetupSignInOpsKt$connectOpenRouter$key$1(signInBrowser);
        Function1 function1 = new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupSignInOpsKt.connectOpenRouter$lambda$6(signInBrowser, (AccountSignInException) obj);
            }
        };
        modelSetupViewModel2 = modelSetupViewModel;
        anonymousClass1.L$0 = modelSetupViewModel2;
        anonymousClass1.label = 1;
        objSignInWithOpenRouter = OpenRouterAuthKt.signInWithOpenRouter(openRouterAuth, modelSetupSignInOpsKt$connectOpenRouter$key$1, function1, (24 & 8) != 0 ? 300000L : 0L, (24 & 16) != 0 ? 20000L : 0L, anonymousClass1);
        if (objSignInWithOpenRouter == coroutine_suspended) {
            return coroutine_suspended;
        }
        String str2 = (String) objSignInWithOpenRouter;
        Provider providerOpenRouterAccount = ProviderAccountsKt.openRouterAccount(modelSetupViewModel2.getStore());
        ProviderStore store2 = modelSetupViewModel2.getStore();
        ProviderConfig.Kind kind = ProviderConfig.Kind.OpenAiCompat;
        anonymousClass1.L$0 = modelSetupViewModel2;
        anonymousClass1.L$1 = str2;
        anonymousClass1.L$2 = providerOpenRouterAccount;
        anonymousClass1.label = 2;
        Object objListModels$default = ProviderServicesKt.listModels$default(store2, kind, OpenRouterAuth.API_BASE, str2, null, anonymousClass1, 8, null);
        if (objListModels$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = str2;
        objSignInWithOpenRouter = objListModels$default;
        modelSetupViewModel3 = modelSetupViewModel2;
        provider = providerOpenRouterAccount;
        modelListResult = (ModelListResult) objSignInWithOpenRouter;
        ProviderStore store3 = modelSetupViewModel3.getStore();
        if (modelListResult instanceof ModelListResult.Ok) {
            ok = (ModelListResult.Ok) modelListResult;
        } else {
            ok = null;
        }
        if (ok != null) {
            if (provider != null) {
            }
            if (models == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = models;
            }
        } else {
            if (provider != null) {
            }
            if (models == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = models;
            }
        }
        return TuplesKt.to(ProviderAccountsKt.connectOpenRouter(store3, str, listEmptyList), modelListResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String connectOpenRouter$lambda$6(SignInBrowser signInBrowser, AccountSignInException accountSignInException) {
        return signInBrowser.page(accountSignInException != null ? ModelsCopy.INSTANCE.accountFailure(accountSignInException) : null);
    }

    public static final void publishDevice(ModelSetupViewModel modelSetupViewModel, DeviceChallenge c) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        String verificationUriComplete = c.getVerificationUriComplete();
        if (verificationUriComplete == null) {
            verificationUriComplete = c.getVerificationUri();
        }
        modelSetupViewModel.getSignIns().showDevice(new DevicePrompt(c.getUserCode(), verificationUriComplete, System.currentTimeMillis() + (c.getExpiresInSec() * ((long) 1000))));
    }

    public static final void cancelAccountSignIn(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        modelSetupViewModel.getSignIns().cancel();
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : new AccountSignInUi(null, false, null, null, 0L, null, 63, null), (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void dismissAccountFailure(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : new AccountSignInUi(null, false, null, null, 0L, null, 63, null), (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void signedInShown(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signOutAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signOutAccount$1", f = "ModelSetupSignInOps.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    static final class C16861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_signOutAccount;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16861(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super C16861> continuation) {
            super(2, continuation);
            this.$this_signOutAccount = modelSetupViewModel;
            this.$providerId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16861(this.$this_signOutAccount, this.$providerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signOutAccount$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signOutAccount$1$1", f = "ModelSetupSignInOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $providerId;
            final /* synthetic */ ModelSetupViewModel $this_signOutAccount;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02621(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super C02621> continuation) {
                super(2, continuation);
                this.$this_signOutAccount = modelSetupViewModel;
                this.$providerId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02621(this.$this_signOutAccount, this.$providerId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Provider provider = this.$this_signOutAccount.getStore().provider(this.$providerId);
                if (provider == null) {
                    return Unit.INSTANCE;
                }
                if (provider.getKind() == ProviderConfig.Kind.Xai) {
                    ProviderAccountsKt.signOutAccount(this.$this_signOutAccount.getStore(), this.$providerId);
                } else {
                    ProviderAccountsKt.signOutOpenRouter(this.$this_signOutAccount.getStore(), this.$providerId);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(this.$this_signOutAccount.getIo(), new C02621(this.$this_signOutAccount, this.$providerId, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_signOutAccount.get_state$app_release();
            ModelSetupViewModel modelSetupViewModel = this.$this_signOutAccount;
            String str = this.$providerId;
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
            } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.minus(modelSetupUi.getListing(), str), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
            return Unit.INSTANCE;
        }
    }

    public static final void signOutAccount(ModelSetupViewModel modelSetupViewModel, String providerId) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16861(modelSetupViewModel, providerId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signOutChatGpt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupSignInOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signOutChatGpt$1", f = "ModelSetupSignInOps.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
    static final class C16871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_signOutChatGpt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16871(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super C16871> continuation) {
            super(2, continuation);
            this.$this_signOutChatGpt = modelSetupViewModel;
            this.$providerId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16871(this.$this_signOutChatGpt, this.$providerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objWithContext;
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objWithContext = BuildersKt.withContext(this.$this_signOutChatGpt.getIo(), new ModelSetupSignInOpsKt$signOutChatGpt$1$revoked$1(this.$this_signOutChatGpt, this.$providerId, null), this);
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
            boolean zBooleanValue = ((Boolean) objWithContext).booleanValue();
            MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_signOutChatGpt.get_state$app_release();
            ModelSetupViewModel modelSetupViewModel = this.$this_signOutChatGpt;
            String str = this.$providerId;
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
            } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.minus(modelSetupUi.getListing(), str), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : !zBooleanValue, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
            return Unit.INSTANCE;
        }
    }

    public static final void signOutChatGpt(ModelSetupViewModel modelSetupViewModel, String providerId) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16871(modelSetupViewModel, providerId, null), 3, null);
    }
}
