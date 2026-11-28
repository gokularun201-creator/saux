package com.wangzan101.mika.settings.ui.models;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ListFailure;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.core.model.chatgpt.ChatGptSession;
import com.wangzan101.mika.core.model.oauth.AccountSession;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderAccountsKt;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderConnectionsKt;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.voice.model.VoiceAccountManager;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ModelSetupProviderOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u001a\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u001a\u001a\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004\u001a\u001a\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004\u001a\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0013"}, d2 = {"refresh", "", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;", "providerId", "", "ensureListed", "listable", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "changeKey", VoiceVendors.F_API_KEY, "addProviderKey", "removeProviderKey", "keyToRemove", "providerVoiceUsage", "", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "removeProvider", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupProviderOpsKt {

    /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderConfig.Kind.values().length];
            try {
                iArr[ProviderConfig.Kind.ChatGpt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProviderConfig.Kind.Xai.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void refresh(ModelSetupViewModel modelSetupViewModel, String providerId) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Provider provider = modelSetupViewModel.getStore().provider(providerId);
        if (provider == null) {
            return;
        }
        Job job = modelSetupViewModel.getRefreshJobs$app_release().get(providerId);
        if (job == null || !job.isActive()) {
            MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
            } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.plus(modelSetupUi.getListing(), TuplesKt.to(providerId, ListState.Running.INSTANCE)), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
            modelSetupViewModel.getRefreshJobs$app_release().put(providerId, BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new AnonymousClass2(modelSetupViewModel, provider, providerId, null), 3, null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$refresh$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$refresh$2", f = "ModelSetupProviderOps.kt", i = {1, 1}, l = {33, MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {"r", "models"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Provider $p;
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_refresh;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_refresh = modelSetupViewModel;
            this.$p = provider;
            this.$providerId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_refresh, this.$p, this.$providerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objListSafely;
            ModelListResult modelListResult;
            List<ListedModel> listEmptyList;
            List<ListedModel> list;
            ListState failed;
            ListState listState;
            MutableStateFlow<ModelSetupUi> mutableStateFlow;
            ModelSetupViewModel modelSetupViewModel;
            String str;
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objListSafely = ModelSetupFormOpsKt.listSafely(this.$this_refresh, new ModelSetupProviderOpsKt$refresh$2$r$1(this.$this_refresh, this.$p, null), this);
                if (objListSafely == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objListSafely = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) this.L$1;
                    modelListResult = (ModelListResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                listEmptyList = list;
                if ((modelListResult instanceof ModelListResult.Failed) || listEmptyList != null) {
                    failed = ListState.Idle.INSTANCE;
                } else {
                    failed = new ListState.Failed(ModelSetupFormOpsKt.listMessage(this.$this_refresh, (ModelListResult.Failed) modelListResult));
                }
                listState = failed;
                mutableStateFlow = this.$this_refresh.get_state$app_release();
                modelSetupViewModel = this.$this_refresh;
                str = this.$providerId;
                do {
                    value = mutableStateFlow.getValue();
                    modelSetupUi = value;
                } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.plus(modelSetupUi.getListing(), TuplesKt.to(str, listState)), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
                return Unit.INSTANCE;
            }
            modelListResult = (ModelListResult) objListSafely;
            if (modelListResult instanceof ModelListResult.Ok) {
                listEmptyList = ((ModelListResult.Ok) modelListResult).getModels();
            } else {
                if (!(modelListResult instanceof ModelListResult.Failed)) {
                    throw new NoWhenBranchMatchedException();
                }
                listEmptyList = ((ModelListResult.Failed) modelListResult).getReason() == ListFailure.NotSupported ? CollectionsKt.emptyList() : null;
            }
            if (listEmptyList != null) {
                this.L$0 = modelListResult;
                this.L$1 = listEmptyList;
                this.label = 2;
                if (BuildersKt.withContext(this.$this_refresh.getIo(), new AnonymousClass1(this.$this_refresh, this.$p, listEmptyList, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = listEmptyList;
                listEmptyList = list;
            }
            if (modelListResult instanceof ModelListResult.Failed) {
                failed = ListState.Idle.INSTANCE;
            } else {
                failed = ListState.Idle.INSTANCE;
            }
            listState = failed;
            mutableStateFlow = this.$this_refresh.get_state$app_release();
            modelSetupViewModel = this.$this_refresh;
            str = this.$providerId;
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
            } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.plus(modelSetupUi.getListing(), TuplesKt.to(str, listState)), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$refresh$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$refresh$2$1", f = "ModelSetupProviderOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<ListedModel> $models;
            final /* synthetic */ Provider $p;
            final /* synthetic */ ModelSetupViewModel $this_refresh;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ModelSetupViewModel modelSetupViewModel, Provider provider, List<ListedModel> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_refresh = modelSetupViewModel;
                this.$p = provider;
                this.$models = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_refresh, this.$p, this.$models, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProviderConnectionsKt.rememberModels(this.$this_refresh.getStore(), this.$p.getId(), this.$models);
                return Unit.INSTANCE;
            }
        }
    }

    public static final void ensureListed(ModelSetupViewModel modelSetupViewModel) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        List<Provider> providers = modelSetupViewModel.get_state$app_release().getValue().getProviders();
        ArrayList arrayList = new ArrayList();
        for (Object obj : providers) {
            Provider provider = (Provider) obj;
            if (provider.getModels() == null && modelSetupViewModel.get_state$app_release().getValue().getListing().get(provider.getId()) == null && listable(modelSetupViewModel, provider)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            refresh(modelSetupViewModel, ((Provider) it.next()).getId());
        }
    }

    public static final boolean listable(ModelSetupViewModel modelSetupViewModel, Provider p) {
        ChatGptSession chatGptSession;
        AccountSession accountSession;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        if (p.getSignIn() != null) {
            return ProviderKeysKt.hasKey(modelSetupViewModel.getStore(), p.getId());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[p.getKind().ordinal()];
        return i == 1 ? !((chatGptSession = ProviderAccountsKt.chatGptSession(modelSetupViewModel.getStore(), p.getId())) == null || !chatGptSession.getSignedIn()) : !(i == 2 && ((accountSession = ProviderAccountsKt.accountSession(modelSetupViewModel.getStore(), p.getId())) == null || !accountSession.getSignedIn()));
    }

    public static final void changeKey(ModelSetupViewModel modelSetupViewModel, String providerId, String apiKey) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        String strHeaderKey = ModelSetupFormOpsKt.headerKey(modelSetupViewModel, apiKey);
        if (strHeaderKey == null || strHeaderKey.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16791(modelSetupViewModel, providerId, strHeaderKey, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$changeKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$changeKey$1", f = "ModelSetupProviderOps.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    static final class C16791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $k;
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_changeKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16791(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super C16791> continuation) {
            super(2, continuation);
            this.$this_changeKey = modelSetupViewModel;
            this.$providerId = str;
            this.$k = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16791(this.$this_changeKey, this.$providerId, this.$k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BuildersKt.withContext(this.$this_changeKey.getIo(), new C02591(this.$this_changeKey, this.$providerId, this.$k, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Job jobRemove = this.$this_changeKey.getRefreshJobs$app_release().remove(this.$providerId);
                if (jobRemove != null) {
                    Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
                }
                ModelSetupProviderOpsKt.refresh(this.$this_changeKey, this.$providerId);
                this.$this_changeKey.sync$app_release();
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_changeKey.get_state$app_release();
                String str = this.$providerId;
                ModelSetupViewModel modelSetupViewModel = this.$this_changeKey;
                do {
                    value = mutableStateFlow.getValue();
                    modelSetupUi = value;
                } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.plus(modelSetupUi.getListing(), TuplesKt.to(str, new ListState.Failed(ModelSetupFormOpsKt.listFailureText(modelSetupViewModel, e2)))), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$changeKey$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$changeKey$1$1", f = "ModelSetupProviderOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $k;
            final /* synthetic */ String $providerId;
            final /* synthetic */ ModelSetupViewModel $this_changeKey;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02591(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super C02591> continuation) {
                super(2, continuation);
                this.$this_changeKey = modelSetupViewModel;
                this.$providerId = str;
                this.$k = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02591(this.$this_changeKey, this.$providerId, this.$k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProviderKeysKt.updateProviderKey(this.$this_changeKey.getStore(), this.$providerId, this.$k);
                return Unit.INSTANCE;
            }
        }
    }

    public static final void addProviderKey(ModelSetupViewModel modelSetupViewModel, String providerId, String apiKey) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        String strHeaderKey = ModelSetupFormOpsKt.headerKey(modelSetupViewModel, apiKey);
        if (strHeaderKey == null || strHeaderKey.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new AnonymousClass1(modelSetupViewModel, providerId, strHeaderKey, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$addProviderKey$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$addProviderKey$1", f = "ModelSetupProviderOps.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $k;
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_addProviderKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_addProviderKey = modelSetupViewModel;
            this.$providerId = str;
            this.$k = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_addProviderKey, this.$providerId, this.$k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BuildersKt.withContext(this.$this_addProviderKey.getIo(), new C02581(this.$this_addProviderKey, this.$providerId, this.$k, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Job jobRemove = this.$this_addProviderKey.getRefreshJobs$app_release().remove(this.$providerId);
                if (jobRemove != null) {
                    Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
                }
                ModelSetupProviderOpsKt.refresh(this.$this_addProviderKey, this.$providerId);
                this.$this_addProviderKey.sync$app_release();
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_addProviderKey.get_state$app_release();
                String str = this.$providerId;
                ModelSetupViewModel modelSetupViewModel = this.$this_addProviderKey;
                do {
                    value = mutableStateFlow.getValue();
                    modelSetupUi = value;
                } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.plus(modelSetupUi.getListing(), TuplesKt.to(str, new ListState.Failed(ModelSetupFormOpsKt.listFailureText(modelSetupViewModel, e2)))), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$addProviderKey$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$addProviderKey$1$1", f = "ModelSetupProviderOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $k;
            final /* synthetic */ String $providerId;
            final /* synthetic */ ModelSetupViewModel $this_addProviderKey;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02581(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super C02581> continuation) {
                super(2, continuation);
                this.$this_addProviderKey = modelSetupViewModel;
                this.$providerId = str;
                this.$k = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02581(this.$this_addProviderKey, this.$providerId, this.$k, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProviderKeysKt.addProviderKey(this.$this_addProviderKey.getStore(), this.$providerId, this.$k);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProviderKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProviderKey$1", f = "ModelSetupProviderOps.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    static final class C16811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keyToRemove;
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_removeProviderKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16811(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super C16811> continuation) {
            super(2, continuation);
            this.$this_removeProviderKey = modelSetupViewModel;
            this.$providerId = str;
            this.$keyToRemove = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16811(this.$this_removeProviderKey, this.$providerId, this.$keyToRemove, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BuildersKt.withContext(this.$this_removeProviderKey.getIo(), new C02611(this.$this_removeProviderKey, this.$providerId, this.$keyToRemove, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Job jobRemove = this.$this_removeProviderKey.getRefreshJobs$app_release().remove(this.$providerId);
                if (jobRemove != null) {
                    Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
                }
                ModelSetupProviderOpsKt.refresh(this.$this_removeProviderKey, this.$providerId);
                this.$this_removeProviderKey.sync$app_release();
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_removeProviderKey.get_state$app_release();
                String str = this.$providerId;
                ModelSetupViewModel modelSetupViewModel = this.$this_removeProviderKey;
                do {
                    value = mutableStateFlow.getValue();
                    modelSetupUi = value;
                } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.plus(modelSetupUi.getListing(), TuplesKt.to(str, new ListState.Failed(ModelSetupFormOpsKt.listFailureText(modelSetupViewModel, e2)))), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProviderKey$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProviderKey$1$1", f = "ModelSetupProviderOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $keyToRemove;
            final /* synthetic */ String $providerId;
            final /* synthetic */ ModelSetupViewModel $this_removeProviderKey;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02611(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super C02611> continuation) {
                super(2, continuation);
                this.$this_removeProviderKey = modelSetupViewModel;
                this.$providerId = str;
                this.$keyToRemove = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02611(this.$this_removeProviderKey, this.$providerId, this.$keyToRemove, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProviderKeysKt.removeProviderKey(this.$this_removeProviderKey.getStore(), this.$providerId, this.$keyToRemove);
                return Unit.INSTANCE;
            }
        }
    }

    public static final void removeProviderKey(ModelSetupViewModel modelSetupViewModel, String providerId, String keyToRemove) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(keyToRemove, "keyToRemove");
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16811(modelSetupViewModel, providerId, keyToRemove, null), 3, null);
    }

    public static final List<VoiceModelRef> providerVoiceUsage(ModelSetupViewModel modelSetupViewModel, String providerId) {
        List<VoiceModelRef> listProviderVoiceUsage;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        VoiceAccountManager voiceAccounts = modelSetupViewModel.getVoiceAccounts();
        return (voiceAccounts == null || (listProviderVoiceUsage = voiceAccounts.providerVoiceUsage(providerId)) == null) ? CollectionsKt.emptyList() : listProviderVoiceUsage;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProvider$1", f = "ModelSetupProviderOps.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    static final class C16801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_removeProvider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16801(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super C16801> continuation) {
            super(2, continuation);
            this.$this_removeProvider = modelSetupViewModel;
            this.$providerId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16801(this.$this_removeProvider, this.$providerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProvider$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProvider$1$1", f = "ModelSetupProviderOps.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
        static final class C02601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends VoiceModelRef>>, Object> {
            final /* synthetic */ String $providerId;
            final /* synthetic */ ModelSetupViewModel $this_removeProvider;
            int label;

            /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$removeProvider$1$1$WhenMappings */
            /* JADX INFO: compiled from: ModelSetupProviderOps.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ProviderConfig.Kind.values().length];
                    try {
                        iArr[ProviderConfig.Kind.ChatGpt.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ProviderConfig.Kind.Xai.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02601(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super C02601> continuation) {
                super(2, continuation);
                this.$this_removeProvider = modelSetupViewModel;
                this.$providerId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02601(this.$this_removeProvider, this.$providerId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends VoiceModelRef>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<VoiceModelRef>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<VoiceModelRef>> continuation) {
                return ((C02601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Provider provider = this.$this_removeProvider.getStore().provider(this.$providerId);
                    ProviderConfig.Kind kind = provider != null ? provider.getKind() : null;
                    int i2 = kind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
                    if (i2 == 1) {
                        this.label = 1;
                        if (ProviderAccountsKt.signOutChatGpt(this.$this_removeProvider.getStore(), this.$providerId, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i2 == 2) {
                        ProviderAccountsKt.signOutAccount(this.$this_removeProvider.getStore(), this.$providerId);
                        Unit unit = Unit.INSTANCE;
                    } else {
                        Unit unit2 = Unit.INSTANCE;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ProviderConnectionsKt.removeProvider(this.$this_removeProvider.getStore(), this.$providerId);
                VoiceAccountManager voiceAccounts = this.$this_removeProvider.getVoiceAccounts();
                if (voiceAccounts != null) {
                    return voiceAccounts.deleteProviderWithVoiceUsage(this.$providerId);
                }
                return null;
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
                if (BuildersKt.withContext(this.$this_removeProvider.getIo(), new C02601(this.$this_removeProvider, this.$providerId, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_removeProvider.get_state$app_release();
            ModelSetupViewModel modelSetupViewModel = this.$this_removeProvider;
            String str = this.$providerId;
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
            } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : MapsKt.minus(modelSetupUi.getListing(), str), (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
            return Unit.INSTANCE;
        }
    }

    public static final void removeProvider(ModelSetupViewModel modelSetupViewModel, String providerId) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16801(modelSetupViewModel, providerId, null), 3, null);
    }
}
