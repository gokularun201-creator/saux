package com.wangzan101.mika.settings.ui.models;

import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ApiKeyText;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.KeyPoolManager;
import com.wangzan101.mika.core.model.ListFailure;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelEndpoint;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.ProbeResult;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderConnectionsKt;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderPreset;
import com.wangzan101.mika.settings.ProviderPresets;
import com.wangzan101.mika.settings.ProviderRoleOpsKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ModelSetupFormOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0006\u001a\u0012\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0006\u001a\u0012\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006\u001a\u0012\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0006\u001a\u0012\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u0012\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0006\u001a \u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000\u001a\n\u0010\u001b\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u001c\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0006H\u0000\u001a\f\u0010\u001f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a0\u0010 \u001a\u00020!*\u00020\u00022\u001c\u0010\"\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0#\u0012\u0006\u0012\u0004\u0018\u00010$0\u0019H\u0080@¢\u0006\u0002\u0010%\u001a\u0018\u0010&\u001a\u00020'*\u00020\u00022\n\u0010(\u001a\u00060)j\u0002`*H\u0000\u001a\u0014\u0010+\u001a\u00020\u0006*\u00020\u00022\u0006\u0010,\u001a\u00020'H\u0000\u001a\u0018\u0010-\u001a\u00020\u0006*\u00020\u00022\n\u0010(\u001a\u00060)j\u0002`*H\u0000\u001ab\u0010.\u001a\u00020/*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u00100\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\t2\b\b\u0002\u00107\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u00108\u001a\"\u00109\u001a\u00020/*\u00020\u00022\u0006\u0010:\u001a\u00020;2\u0006\u0010\u0011\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010<\u001a$\u0010=\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010:\u001a\u00020;2\u0006\u0010\u0011\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010<\u001a,\u0010>\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010:\u001a\u00020;2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010?\u001a\u00020@H\u0080@¢\u0006\u0002\u0010A¨\u0006B"}, d2 = {"openForm", "", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;", "closeForm", "selectPreset", "label", "", "setKind", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "setBaseUrl", ImagesContract.URL, "setAccountId", "input", "setApiKey", "key", "setModel", ProviderStore.USE_MODEL, "setManual", "on", "", "setName", "name", "edit", "change", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/ui/models/AddForm;", "testAndSave", "saveWithoutTest", "headerKey", "raw", "rejectKey", "listSafely", "Lcom/wangzan101/mika/core/model/ModelListResult;", "block", "Lkotlin/coroutines/Continuation;", "", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listFailure", "Lcom/wangzan101/mika/core/model/ModelListResult$Failed;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "listMessage", "r", "listFailureText", "probeModel", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome;", "baseUrl", "sessionHeader", "endpoint", "Lcom/wangzan101/mika/core/model/ModelEndpoint;", "caps", "Lcom/wangzan101/mika/core/model/Capabilities;", "exampleKind", "providerId", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ModelEndpoint;Lcom/wangzan101/mika/core/model/Capabilities;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeSaved", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/settings/Provider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyMain", "verifyTyped", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/settings/Provider;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ModelRole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupFormOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$listSafely$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt", f = "ModelSetupFormOps.kt", i = {0}, l = {218}, m = "listSafely", n = {"$this$listSafely"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSetupFormOpsKt.listSafely(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$probeModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt", f = "ModelSetupFormOps.kt", i = {0, 0, 0}, l = {250}, m = "probeModel", n = {"$this$probeModel", ProviderStore.USE_MODEL, "exampleKind"}, s = {"L$0", "L$1", "L$2"})
    static final class C16611 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16611(Continuation<? super C16611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSetupFormOpsKt.probeModel(null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyMain$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt", f = "ModelSetupFormOps.kt", i = {0, 0, 0}, l = {302, 304}, m = "verifyMain", n = {"$this$verifyMain", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ProviderStore.USE_MODEL}, s = {"L$0", "L$1", "L$2"})
    static final class C16641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16641(Continuation<? super C16641> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSetupFormOpsKt.verifyMain(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyTyped$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt", f = "ModelSetupFormOps.kt", i = {0, 0, 0, 0}, l = {317, 319, 323}, m = "verifyTyped", n = {"$this$verifyTyped", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ProviderStore.USE_MODEL, InterfacesKt.DESCRIBED_ROLE}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C16661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C16661(Continuation<? super C16661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelSetupFormOpsKt.verifyTyped(null, null, null, null, this);
        }
    }

    public static final void openForm(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : true, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void closeForm(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Job testJob$app_release = modelSetupViewModel.getTestJob();
        if (testJob$app_release != null) {
            Job.DefaultImpls.cancel$default(testJob$app_release, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : AddForm.INSTANCE.of((ProviderPreset) CollectionsKt.first((List) ProviderPresets.INSTANCE.getAll())), (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void selectPreset(ModelSetupViewModel modelSetupViewModel, String label) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(label, "label");
        final ProviderPreset providerPresetPresetFor = AddForm.INSTANCE.presetFor(label);
        if (Intrinsics.areEqual(providerPresetPresetFor.getLabel(), modelSetupViewModel.get_state$app_release().getValue().getForm().getPreset())) {
            return;
        }
        final AddForm form = modelSetupViewModel.get_state$app_release().getValue().getForm();
        edit(modelSetupViewModel, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupFormOpsKt.selectPreset$lambda$2(providerPresetPresetFor, form, (AddForm) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddForm selectPreset$lambda$2(ProviderPreset providerPreset, AddForm addForm, AddForm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AddForm addFormOf = AddForm.INSTANCE.of(providerPreset);
        return addFormOf.copy((991 & 1) != 0 ? addFormOf.preset : null, (991 & 2) != 0 ? addFormOf.kind : null, (991 & 4) != 0 ? addFormOf.baseUrl : null, (991 & 8) != 0 ? addFormOf.apiKey : addForm.getApiKey(), (991 & 16) != 0 ? addFormOf.keyNotice : addForm.getKeyNotice(), (991 & 32) != 0 ? addFormOf.test : null, (991 & 64) != 0 ? addFormOf.model : null, (991 & 128) != 0 ? addFormOf.noList : false, (991 & 256) != 0 ? addFormOf.name : null, (991 & 512) != 0 ? addFormOf.manual : false);
    }

    public static final void setKind(ModelSetupViewModel modelSetupViewModel, final ProviderConfig.Kind kind) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(kind, "kind");
        edit(modelSetupViewModel, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupFormOpsKt.setKind$lambda$3(kind, (AddForm) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddForm setKind$lambda$3(ProviderConfig.Kind kind, AddForm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((991 & 1) != 0 ? it.preset : null, (991 & 2) != 0 ? it.kind : kind, (991 & 4) != 0 ? it.baseUrl : null, (991 & 8) != 0 ? it.apiKey : null, (991 & 16) != 0 ? it.keyNotice : null, (991 & 32) != 0 ? it.test : null, (991 & 64) != 0 ? it.model : null, (991 & 128) != 0 ? it.noList : false, (991 & 256) != 0 ? it.name : null, (991 & 512) != 0 ? it.manual : false);
    }

    public static final void setBaseUrl(ModelSetupViewModel modelSetupViewModel, final String url) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        edit(modelSetupViewModel, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupFormOpsKt.setBaseUrl$lambda$4(url, (AddForm) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddForm setBaseUrl$lambda$4(String str, AddForm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((991 & 1) != 0 ? it.preset : null, (991 & 2) != 0 ? it.kind : null, (991 & 4) != 0 ? it.baseUrl : str, (991 & 8) != 0 ? it.apiKey : null, (991 & 16) != 0 ? it.keyNotice : null, (991 & 32) != 0 ? it.test : null, (991 & 64) != 0 ? it.model : null, (991 & 128) != 0 ? it.noList : false, (991 & 256) != 0 ? it.name : null, (991 & 512) != 0 ? it.manual : false);
    }

    public static final void setAccountId(ModelSetupViewModel modelSetupViewModel, String input) {
        String str;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        String string = StringsKt.trim((CharSequence) input).toString();
        String str2 = string;
        if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "/accounts/", false, 2, (Object) null)) {
            string = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringAfter$default(string, "/accounts/", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null)).toString();
        } else if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "dash.cloudflare.com/", false, 2, (Object) null)) {
            string = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringAfter$default(string, "dash.cloudflare.com/", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null)).toString();
        }
        if (StringsKt.isBlank(string)) {
            str = "https://api.cloudflare.com/client/v4/accounts/{account_id}/ai/v1";
        } else {
            str = "https://api.cloudflare.com/client/v4/accounts/" + string + "/ai/v1";
        }
        setBaseUrl(modelSetupViewModel, str);
    }

    public static final void setApiKey(ModelSetupViewModel modelSetupViewModel, String key) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        final ApiKeyText.Accepted acceptedAccept = ApiKeyText.INSTANCE.accept(key);
        edit(modelSetupViewModel, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupFormOpsKt.setApiKey$lambda$5(acceptedAccept, (AddForm) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddForm setApiKey$lambda$5(ApiKeyText.Accepted accepted, AddForm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((991 & 1) != 0 ? it.preset : null, (991 & 2) != 0 ? it.kind : null, (991 & 4) != 0 ? it.baseUrl : null, (991 & 8) != 0 ? it.apiKey : accepted.getText(), (991 & 16) != 0 ? it.keyNotice : accepted.getNotice(), (991 & 32) != 0 ? it.test : null, (991 & 64) != 0 ? it.model : null, (991 & 128) != 0 ? it.noList : false, (991 & 256) != 0 ? it.name : null, (991 & 512) != 0 ? it.manual : false);
    }

    public static final void setModel(ModelSetupViewModel modelSetupViewModel, final String model) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        edit(modelSetupViewModel, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupFormOpsKt.setModel$lambda$6(model, (AddForm) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddForm setModel$lambda$6(String str, AddForm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((991 & 1) != 0 ? it.preset : null, (991 & 2) != 0 ? it.kind : null, (991 & 4) != 0 ? it.baseUrl : null, (991 & 8) != 0 ? it.apiKey : null, (991 & 16) != 0 ? it.keyNotice : null, (991 & 32) != 0 ? it.test : null, (991 & 64) != 0 ? it.model : str, (991 & 128) != 0 ? it.noList : false, (991 & 256) != 0 ? it.name : null, (991 & 512) != 0 ? it.manual : false);
    }

    public static final void setManual(ModelSetupViewModel modelSetupViewModel, final boolean z) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        edit(modelSetupViewModel, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupFormOpsKt.setManual$lambda$7(z, (AddForm) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddForm setManual$lambda$7(boolean z, AddForm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((991 & 1) != 0 ? it.preset : null, (991 & 2) != 0 ? it.kind : null, (991 & 4) != 0 ? it.baseUrl : null, (991 & 8) != 0 ? it.apiKey : null, (991 & 16) != 0 ? it.keyNotice : null, (991 & 32) != 0 ? it.test : null, (991 & 64) != 0 ? it.model : (z || it.getNoList()) ? it.getModel() : "", (991 & 128) != 0 ? it.noList : false, (991 & 256) != 0 ? it.name : null, (991 & 512) != 0 ? it.manual : z);
    }

    public static final void setName(ModelSetupViewModel modelSetupViewModel, final String name) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        edit(modelSetupViewModel, new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupFormOpsKt.setName$lambda$8(name, (AddForm) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddForm setName$lambda$8(String str, AddForm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (str.codePointCount(0, str.length()) > 32) {
            str = str.substring(0, str.offsetByCodePoints(0, 32));
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        }
        return it.copy((991 & 1) != 0 ? it.preset : null, (991 & 2) != 0 ? it.kind : null, (991 & 4) != 0 ? it.baseUrl : null, (991 & 8) != 0 ? it.apiKey : null, (991 & 16) != 0 ? it.keyNotice : null, (991 & 32) != 0 ? it.test : null, (991 & 64) != 0 ? it.model : null, (991 & 128) != 0 ? it.noList : false, (991 & 256) != 0 ? it.name : str, (991 & 512) != 0 ? it.manual : false);
    }

    public static final void edit(ModelSetupViewModel modelSetupViewModel, Function1<? super AddForm, AddForm> change) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        AddForm addFormInvoke;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(change, "change");
        Job testJob$app_release = modelSetupViewModel.getTestJob();
        if (testJob$app_release != null) {
            Job.DefaultImpls.cancel$default(testJob$app_release, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
            addFormInvoke = change.invoke(modelSetupUi.getForm());
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : addFormInvoke.copy((991 & 1) != 0 ? addFormInvoke.preset : null, (991 & 2) != 0 ? addFormInvoke.kind : null, (991 & 4) != 0 ? addFormInvoke.baseUrl : null, (991 & 8) != 0 ? addFormInvoke.apiKey : null, (991 & 16) != 0 ? addFormInvoke.keyNotice : null, (991 & 32) != 0 ? addFormInvoke.test : ListState.Idle.INSTANCE, (991 & 64) != 0 ? addFormInvoke.model : null, (991 & 128) != 0 ? addFormInvoke.noList : false, (991 & 256) != 0 ? addFormInvoke.name : null, (991 & 512) != 0 ? addFormInvoke.manual : false), (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void testAndSave(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        AddForm form;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        AddForm form2 = modelSetupViewModel.get_state$app_release().getValue().getForm();
        if (form2.getCanTest()) {
            String strHeaderKey = headerKey(modelSetupViewModel, form2.getApiKey());
            if (strHeaderKey == null) {
                rejectKey(modelSetupViewModel);
                return;
            }
            Job testJob$app_release = modelSetupViewModel.getTestJob();
            if (testJob$app_release != null) {
                Job.DefaultImpls.cancel$default(testJob$app_release, (CancellationException) null, 1, (Object) null);
            }
            MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
                form = modelSetupUi.getForm();
            } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : form.copy((991 & 1) != 0 ? form.preset : null, (991 & 2) != 0 ? form.kind : null, (991 & 4) != 0 ? form.baseUrl : null, (991 & 8) != 0 ? form.apiKey : null, (991 & 16) != 0 ? form.keyNotice : null, (991 & 32) != 0 ? form.test : ListState.Running.INSTANCE, (991 & 64) != 0 ? form.model : null, (991 & 128) != 0 ? form.noList : false, (991 & 256) != 0 ? form.name : null, (991 & 512) != 0 ? form.manual : false), (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
            modelSetupViewModel.setTestJob$app_release(BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16632(form2, modelSetupViewModel, strHeaderKey, null), 3, null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$testAndSave$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$testAndSave$2", f = "ModelSetupFormOps.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 3, 3}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 123, 142, 144}, m = "invokeSuspend", n = {"baseUrl", "typed", "typed", "models", "saved", AppsAfterTask.KEY_NOTE, "options", "candidate", "saved", AppsAfterTask.KEY_NOTE}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class C16632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AddForm $f;
        final /* synthetic */ String $key;
        final /* synthetic */ ModelSetupViewModel $this_testAndSave;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16632(AddForm addForm, ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super C16632> continuation) {
            super(2, continuation);
            this.$f = addForm;
            this.$this_testAndSave = modelSetupViewModel;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16632(this.$f, this.$this_testAndSave, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x030e  */
        /* JADX WARN: Code duplicated, block: B:101:0x0310  */
        /* JADX WARN: Code duplicated, block: B:103:0x0313  */
        /* JADX WARN: Code duplicated, block: B:104:0x0316  */
        /* JADX WARN: Code duplicated, block: B:122:0x0237 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:123:? A[LOOP:1: B:59:0x0221->B:123:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:0x0263 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:51:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:53:0x020d  */
        /* JADX WARN: Code duplicated, block: B:58:0x021d  */
        /* JADX WARN: Code duplicated, block: B:61:0x0227  */
        /* JADX WARN: Code duplicated, block: B:65:0x023e  */
        /* JADX WARN: Code duplicated, block: B:68:0x0248  */
        /* JADX WARN: Code duplicated, block: B:71:0x0252  */
        /* JADX WARN: Code duplicated, block: B:74:0x0263 A[EDGE_INSN: B:74:0x0263->B:75:0x0264 BREAK  A[LOOP:1: B:59:0x0221->B:123:?]] */
        /* JADX WARN: Code duplicated, block: B:76:0x0266  */
        /* JADX WARN: Code duplicated, block: B:78:0x0274  */
        /* JADX WARN: Code duplicated, block: B:80:0x027c  */
        /* JADX WARN: Code duplicated, block: B:81:0x0281  */
        /* JADX WARN: Code duplicated, block: B:82:0x0283  */
        /* JADX WARN: Code duplicated, block: B:84:0x0286  */
        /* JADX WARN: Code duplicated, block: B:86:0x029b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:87:0x029c  */
        /* JADX WARN: Code duplicated, block: B:90:0x02a3  */
        /* JADX WARN: Code duplicated, block: B:92:0x02ca A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:93:0x02cb  */
        /* JADX WARN: Code duplicated, block: B:96:0x02cf  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            AddForm form;
            Object objListSafely;
            String str;
            String str2;
            List<ListedModel> listEmptyList;
            ModelSetupUi value2;
            ModelSetupUi modelSetupUi2;
            AddForm form2;
            Object objWithContext;
            String str3;
            List<ListedModel> list;
            ModelSetupUi value3;
            ModelSetupUi modelSetupUi3;
            AddForm form3;
            Provider provider;
            Ref.ObjectRef objectRef;
            List<ModelOption> listOfProvider$default;
            String strDefaultMain;
            Object objVerifyMain;
            String str4;
            Provider provider2;
            List<ModelOption> list2;
            ModelOption modelOption;
            List<ListedModel> list3;
            Iterator<T> it;
            List<ModelOption> list4;
            Iterator<T> it2;
            String str5;
            Ref.ObjectRef objectRef2;
            MutableStateFlow<ModelSetupUi> mutableStateFlow;
            ModelSetupViewModel modelSetupViewModel;
            ModelSetupUi value4;
            ModelSetupUi modelSetupUi4;
            AddForm addFormOf;
            String str6;
            String id;
            boolean z;
            String str7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String string = StringsKt.trim((CharSequence) this.$f.getBaseUrl()).toString();
                    String typedModel = this.$f.getTypedModel();
                    this.L$0 = string;
                    this.L$1 = typedModel;
                    this.label = 1;
                    objListSafely = ModelSetupFormOpsKt.listSafely(this.$this_testAndSave, new ModelSetupFormOpsKt$testAndSave$2$models$r$1(this.$this_testAndSave, this.$f, string, this.$key, null), this);
                    if (objListSafely == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = string;
                    str2 = typedModel;
                } else {
                    if (i == 1) {
                        str2 = (String) this.L$1;
                        String str8 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str8;
                        objListSafely = obj;
                    } else {
                        if (i == 2) {
                            list = (List) this.L$1;
                            String str9 = (String) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            str3 = str9;
                            objWithContext = obj;
                            provider = (Provider) objWithContext;
                            objectRef = new Ref.ObjectRef();
                            if (!this.$this_testAndSave.getStore().getRoles().getValue().getHasMain()) {
                                listOfProvider$default = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, this.$this_testAndSave.getStore().list(), false, 4, null);
                                if (!StringsKt.isBlank(str3)) {
                                    str3 = null;
                                    break;
                                }
                                list3 = list;
                                if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                    it = list3.iterator();
                                    while (it.hasNext()) {
                                        if (Intrinsics.areEqual(((ListedModel) it.next()).getId(), str3)) {
                                            list4 = listOfProvider$default;
                                            if (!(list4 instanceof Collection) && list4.isEmpty()) {
                                                str3 = null;
                                                break;
                                            }
                                            it2 = list4.iterator();
                                            do {
                                                if (!it2.hasNext()) {
                                                    str3 = null;
                                                    break;
                                                }
                                            } while (!Intrinsics.areEqual(((ModelOption) it2.next()).getId(), str3));
                                        }
                                    }
                                }
                                if (str3 == null) {
                                    strDefaultMain = ModelOptions.INSTANCE.defaultMain(listOfProvider$default, this.$f.getFamilyTokens());
                                    if (strDefaultMain == null) {
                                        modelOption = (ModelOption) CollectionsKt.firstOrNull((List) listOfProvider$default);
                                        if (modelOption != null) {
                                            strDefaultMain = modelOption.getId();
                                        } else {
                                            strDefaultMain = null;
                                        }
                                    }
                                } else {
                                    strDefaultMain = str3;
                                }
                                if (strDefaultMain != null) {
                                    this.L$0 = provider;
                                    this.L$1 = objectRef;
                                    this.L$2 = listOfProvider$default;
                                    this.L$3 = strDefaultMain;
                                    this.label = 3;
                                    objVerifyMain = ModelSetupFormOpsKt.verifyMain(this.$this_testAndSave, provider, strDefaultMain, this);
                                    if (objVerifyMain == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str4 = strDefaultMain;
                                    provider2 = provider;
                                    list2 = listOfProvider$default;
                                    str5 = (String) objVerifyMain;
                                    if (str5 == null) {
                                        this.L$0 = provider2;
                                        this.L$1 = objectRef;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.label = 4;
                                        if (BuildersKt.withContext(this.$this_testAndSave.getIo(), new C02542(this.$this_testAndSave, provider2, str4, list2, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        objectRef2 = objectRef;
                                    } else {
                                        objectRef.element = UiTextKt.tr(R.string.model_saved_no_main, str5);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    provider = provider2;
                                }
                            }
                            mutableStateFlow = this.$this_testAndSave.get_state$app_release();
                            modelSetupViewModel = this.$this_testAndSave;
                            do {
                                value4 = mutableStateFlow.getValue();
                                modelSetupUi4 = value4;
                                addFormOf = AddForm.INSTANCE.of((ProviderPreset) CollectionsKt.first((List) ProviderPresets.INSTANCE.getAll()));
                                str6 = (String) objectRef.element;
                                id = provider.getId();
                                if (objectRef.element != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    str7 = id;
                                } else {
                                    str7 = null;
                                }
                            } while (!mutableStateFlow.compareAndSet(value4, modelSetupViewModel.snapshot$app_release(modelSetupUi4.copy((33423356 & 1) != 0 ? modelSetupUi4.form : addFormOf, (33423356 & 2) != 0 ? modelSetupUi4.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi4.providers : null, (33423356 & 8) != 0 ? modelSetupUi4.configs : null, (33423356 & 16) != 0 ? modelSetupUi4.roles : null, (33423356 & 32) != 0 ? modelSetupUi4.groups : null, (33423356 & 64) != 0 ? modelSetupUi4.keyed : null, (33423356 & 128) != 0 ? modelSetupUi4.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi4.listing : null, (33423356 & 512) != 0 ? modelSetupUi4.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi4.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi4.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi4.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi4.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi4.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi4.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi4.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi4.probeNote : str6, (33423356 & 262144) != 0 ? modelSetupUi4.pickToProbe : str7, (33423356 & 524288) != 0 ? modelSetupUi4.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi4.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi4.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi4.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi4.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi4.speechTesting : null))));
                            return Unit.INSTANCE;
                        }
                        if (i == 3) {
                            String str10 = (String) this.L$3;
                            List<ModelOption> list5 = (List) this.L$2;
                            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$1;
                            Provider provider3 = (Provider) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            str4 = str10;
                            list2 = list5;
                            objectRef = objectRef3;
                            provider2 = provider3;
                            objVerifyMain = obj;
                            str5 = (String) objVerifyMain;
                            if (str5 == null) {
                                this.L$0 = provider2;
                                this.L$1 = objectRef;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 4;
                                if (BuildersKt.withContext(this.$this_testAndSave.getIo(), new C02542(this.$this_testAndSave, provider2, str4, list2, null), this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                objectRef2 = objectRef;
                            } else {
                                objectRef.element = UiTextKt.tr(R.string.model_saved_no_main, str5);
                                Unit unit2 = Unit.INSTANCE;
                            }
                            provider = provider2;
                            mutableStateFlow = this.$this_testAndSave.get_state$app_release();
                            modelSetupViewModel = this.$this_testAndSave;
                            do {
                                value4 = mutableStateFlow.getValue();
                                modelSetupUi4 = value4;
                                addFormOf = AddForm.INSTANCE.of((ProviderPreset) CollectionsKt.first((List) ProviderPresets.INSTANCE.getAll()));
                                str6 = (String) objectRef.element;
                                id = provider.getId();
                                if (objectRef.element != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    str7 = id;
                                } else {
                                    str7 = null;
                                }
                            } while (!mutableStateFlow.compareAndSet(value4, modelSetupViewModel.snapshot$app_release(modelSetupUi4.copy((33423356 & 1) != 0 ? modelSetupUi4.form : addFormOf, (33423356 & 2) != 0 ? modelSetupUi4.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi4.providers : null, (33423356 & 8) != 0 ? modelSetupUi4.configs : null, (33423356 & 16) != 0 ? modelSetupUi4.roles : null, (33423356 & 32) != 0 ? modelSetupUi4.groups : null, (33423356 & 64) != 0 ? modelSetupUi4.keyed : null, (33423356 & 128) != 0 ? modelSetupUi4.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi4.listing : null, (33423356 & 512) != 0 ? modelSetupUi4.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi4.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi4.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi4.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi4.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi4.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi4.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi4.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi4.probeNote : str6, (33423356 & 262144) != 0 ? modelSetupUi4.pickToProbe : str7, (33423356 & 524288) != 0 ? modelSetupUi4.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi4.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi4.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi4.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi4.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi4.speechTesting : null))));
                            return Unit.INSTANCE;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        objectRef2 = (Ref.ObjectRef) this.L$1;
                        provider2 = (Provider) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    objectRef = objectRef2;
                    provider = provider2;
                    mutableStateFlow = this.$this_testAndSave.get_state$app_release();
                    modelSetupViewModel = this.$this_testAndSave;
                    do {
                        value4 = mutableStateFlow.getValue();
                        modelSetupUi4 = value4;
                        addFormOf = AddForm.INSTANCE.of((ProviderPreset) CollectionsKt.first((List) ProviderPresets.INSTANCE.getAll()));
                        str6 = (String) objectRef.element;
                        id = provider.getId();
                        if (objectRef.element != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str7 = id;
                        } else {
                            str7 = null;
                        }
                    } while (!mutableStateFlow.compareAndSet(value4, modelSetupViewModel.snapshot$app_release(modelSetupUi4.copy((33423356 & 1) != 0 ? modelSetupUi4.form : addFormOf, (33423356 & 2) != 0 ? modelSetupUi4.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi4.providers : null, (33423356 & 8) != 0 ? modelSetupUi4.configs : null, (33423356 & 16) != 0 ? modelSetupUi4.roles : null, (33423356 & 32) != 0 ? modelSetupUi4.groups : null, (33423356 & 64) != 0 ? modelSetupUi4.keyed : null, (33423356 & 128) != 0 ? modelSetupUi4.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi4.listing : null, (33423356 & 512) != 0 ? modelSetupUi4.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi4.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi4.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi4.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi4.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi4.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi4.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi4.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi4.probeNote : str6, (33423356 & 262144) != 0 ? modelSetupUi4.pickToProbe : str7, (33423356 & 524288) != 0 ? modelSetupUi4.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi4.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi4.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi4.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi4.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi4.speechTesting : null))));
                    return Unit.INSTANCE;
                }
                ModelListResult modelListResult = (ModelListResult) objListSafely;
                if (modelListResult instanceof ModelListResult.Ok) {
                    listEmptyList = ((ModelListResult.Ok) modelListResult).getModels();
                } else {
                    if (!(modelListResult instanceof ModelListResult.Failed)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ModelListResult.Failed failed = (ModelListResult.Failed) modelListResult;
                    if (failed.getReason() != ListFailure.NotSupported) {
                        MutableStateFlow<ModelSetupUi> mutableStateFlow2 = this.$this_testAndSave.get_state$app_release();
                        ModelSetupViewModel modelSetupViewModel2 = this.$this_testAndSave;
                        do {
                            value2 = mutableStateFlow2.getValue();
                            modelSetupUi2 = value2;
                            form2 = modelSetupUi2.getForm();
                        } while (!mutableStateFlow2.compareAndSet(value2, modelSetupUi2.copy((33423356 & 1) != 0 ? modelSetupUi2.form : form2.copy((991 & 1) != 0 ? form2.preset : null, (991 & 2) != 0 ? form2.kind : null, (991 & 4) != 0 ? form2.baseUrl : null, (991 & 8) != 0 ? form2.apiKey : null, (991 & 16) != 0 ? form2.keyNotice : null, (991 & 32) != 0 ? form2.test : new ListState.Failed(ModelSetupFormOpsKt.listMessage(modelSetupViewModel2, failed)), (991 & 64) != 0 ? form2.model : null, (991 & 128) != 0 ? form2.noList : false, (991 & 256) != 0 ? form2.name : null, (991 & 512) != 0 ? form2.manual : true), (33423356 & 2) != 0 ? modelSetupUi2.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi2.providers : null, (33423356 & 8) != 0 ? modelSetupUi2.configs : null, (33423356 & 16) != 0 ? modelSetupUi2.roles : null, (33423356 & 32) != 0 ? modelSetupUi2.groups : null, (33423356 & 64) != 0 ? modelSetupUi2.keyed : null, (33423356 & 128) != 0 ? modelSetupUi2.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi2.listing : null, (33423356 & 512) != 0 ? modelSetupUi2.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi2.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi2.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi2.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi2.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi2.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi2.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi2.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi2.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi2.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi2.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi2.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi2.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi2.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi2.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi2.speechTesting : null)));
                        return Unit.INSTANCE;
                    }
                    listEmptyList = CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty()) {
                    MutableStateFlow<ModelSetupUi> mutableStateFlow3 = this.$this_testAndSave.get_state$app_release();
                    do {
                        value3 = mutableStateFlow3.getValue();
                        modelSetupUi3 = value3;
                        form3 = modelSetupUi3.getForm();
                    } while (!mutableStateFlow3.compareAndSet(value3, modelSetupUi3.copy((33423356 & 1) != 0 ? modelSetupUi3.form : form3.copy((991 & 1) != 0 ? form3.preset : null, (991 & 2) != 0 ? form3.kind : null, (991 & 4) != 0 ? form3.baseUrl : null, (991 & 8) != 0 ? form3.apiKey : null, (991 & 16) != 0 ? form3.keyNotice : null, (991 & 32) != 0 ? form3.test : ListState.Idle.INSTANCE, (991 & 64) != 0 ? form3.model : null, (991 & 128) != 0 ? form3.noList : true, (991 & 256) != 0 ? form3.name : null, (991 & 512) != 0 ? form3.manual : false), (33423356 & 2) != 0 ? modelSetupUi3.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi3.providers : null, (33423356 & 8) != 0 ? modelSetupUi3.configs : null, (33423356 & 16) != 0 ? modelSetupUi3.roles : null, (33423356 & 32) != 0 ? modelSetupUi3.groups : null, (33423356 & 64) != 0 ? modelSetupUi3.keyed : null, (33423356 & 128) != 0 ? modelSetupUi3.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi3.listing : null, (33423356 & 512) != 0 ? modelSetupUi3.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi3.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi3.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi3.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi3.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi3.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi3.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi3.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi3.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi3.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi3.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi3.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi3.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi3.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi3.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi3.speechTesting : null)));
                    return Unit.INSTANCE;
                }
                this.L$0 = str2;
                this.L$1 = listEmptyList;
                this.label = 2;
                objWithContext = BuildersKt.withContext(this.$this_testAndSave.getIo(), new ModelSetupFormOpsKt$testAndSave$2$saved$1(this.$this_testAndSave, this.$f, str, this.$key, listEmptyList, str2, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                list = listEmptyList;
                provider = (Provider) objWithContext;
                objectRef = new Ref.ObjectRef();
                if (!this.$this_testAndSave.getStore().getRoles().getValue().getHasMain()) {
                    listOfProvider$default = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, this.$this_testAndSave.getStore().list(), false, 4, null);
                    if (!StringsKt.isBlank(str3)) {
                        str3 = null;
                        break;
                    }
                    list3 = list;
                    if (list3 instanceof Collection) {
                        it = list3.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((ListedModel) it.next()).getId(), str3)) {
                                list4 = listOfProvider$default;
                                if (!(list4 instanceof Collection)) {
                                    it2 = list4.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            str3 = null;
                                            break;
                                        }
                                    } while (!Intrinsics.areEqual(((ModelOption) it2.next()).getId(), str3));
                                } else {
                                    it2 = list4.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            str3 = null;
                                            break;
                                        }
                                    } while (!Intrinsics.areEqual(((ModelOption) it2.next()).getId(), str3));
                                }
                            }
                        }
                    } else {
                        it = list3.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((ListedModel) it.next()).getId(), str3)) {
                                list4 = listOfProvider$default;
                                if (!(list4 instanceof Collection)) {
                                    it2 = list4.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            str3 = null;
                                            break;
                                        }
                                    } while (!Intrinsics.areEqual(((ModelOption) it2.next()).getId(), str3));
                                } else {
                                    it2 = list4.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            str3 = null;
                                            break;
                                        }
                                    } while (!Intrinsics.areEqual(((ModelOption) it2.next()).getId(), str3));
                                }
                            }
                        }
                    }
                    if (str3 == null) {
                        strDefaultMain = ModelOptions.INSTANCE.defaultMain(listOfProvider$default, this.$f.getFamilyTokens());
                        if (strDefaultMain == null) {
                            modelOption = (ModelOption) CollectionsKt.firstOrNull((List) listOfProvider$default);
                            if (modelOption != null) {
                                strDefaultMain = modelOption.getId();
                            } else {
                                strDefaultMain = null;
                            }
                        }
                    } else {
                        strDefaultMain = str3;
                    }
                    if (strDefaultMain != null) {
                        this.L$0 = provider;
                        this.L$1 = objectRef;
                        this.L$2 = listOfProvider$default;
                        this.L$3 = strDefaultMain;
                        this.label = 3;
                        objVerifyMain = ModelSetupFormOpsKt.verifyMain(this.$this_testAndSave, provider, strDefaultMain, this);
                        if (objVerifyMain == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = strDefaultMain;
                        provider2 = provider;
                        list2 = listOfProvider$default;
                        str5 = (String) objVerifyMain;
                        if (str5 == null) {
                            this.L$0 = provider2;
                            this.L$1 = objectRef;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                            if (BuildersKt.withContext(this.$this_testAndSave.getIo(), new C02542(this.$this_testAndSave, provider2, str4, list2, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef2 = objectRef;
                            objectRef = objectRef2;
                        } else {
                            objectRef.element = UiTextKt.tr(R.string.model_saved_no_main, str5);
                            Unit unit3 = Unit.INSTANCE;
                        }
                        provider = provider2;
                    }
                }
                mutableStateFlow = this.$this_testAndSave.get_state$app_release();
                modelSetupViewModel = this.$this_testAndSave;
                do {
                    value4 = mutableStateFlow.getValue();
                    modelSetupUi4 = value4;
                    addFormOf = AddForm.INSTANCE.of((ProviderPreset) CollectionsKt.first((List) ProviderPresets.INSTANCE.getAll()));
                    str6 = (String) objectRef.element;
                    id = provider.getId();
                    if (objectRef.element != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str7 = id;
                    } else {
                        str7 = null;
                    }
                } while (!mutableStateFlow.compareAndSet(value4, modelSetupViewModel.snapshot$app_release(modelSetupUi4.copy((33423356 & 1) != 0 ? modelSetupUi4.form : addFormOf, (33423356 & 2) != 0 ? modelSetupUi4.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi4.providers : null, (33423356 & 8) != 0 ? modelSetupUi4.configs : null, (33423356 & 16) != 0 ? modelSetupUi4.roles : null, (33423356 & 32) != 0 ? modelSetupUi4.groups : null, (33423356 & 64) != 0 ? modelSetupUi4.keyed : null, (33423356 & 128) != 0 ? modelSetupUi4.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi4.listing : null, (33423356 & 512) != 0 ? modelSetupUi4.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi4.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi4.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi4.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi4.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi4.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi4.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi4.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi4.probeNote : str6, (33423356 & 262144) != 0 ? modelSetupUi4.pickToProbe : str7, (33423356 & 524288) != 0 ? modelSetupUi4.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi4.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi4.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi4.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi4.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi4.speechTesting : null))));
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow<ModelSetupUi> mutableStateFlow4 = this.$this_testAndSave.get_state$app_release();
                ModelSetupViewModel modelSetupViewModel3 = this.$this_testAndSave;
                do {
                    value = mutableStateFlow4.getValue();
                    modelSetupUi = value;
                    form = modelSetupUi.getForm();
                } while (!mutableStateFlow4.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : form.copy((991 & 1) != 0 ? form.preset : null, (991 & 2) != 0 ? form.kind : null, (991 & 4) != 0 ? form.baseUrl : null, (991 & 8) != 0 ? form.apiKey : null, (991 & 16) != 0 ? form.keyNotice : null, (991 & 32) != 0 ? form.test : new ListState.Failed(ModelSetupFormOpsKt.listFailureText(modelSetupViewModel3, e2)), (991 & 64) != 0 ? form.model : null, (991 & 128) != 0 ? form.noList : false, (991 & 256) != 0 ? form.name : null, (991 & 512) != 0 ? form.manual : false), (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$testAndSave$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupFormOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$testAndSave$2$2", f = "ModelSetupFormOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $candidate;
            final /* synthetic */ List<ModelOption> $options;
            final /* synthetic */ Provider $saved;
            final /* synthetic */ ModelSetupViewModel $this_testAndSave;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02542(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, List<ModelOption> list, Continuation<? super C02542> continuation) {
                super(2, continuation);
                this.$this_testAndSave = modelSetupViewModel;
                this.$saved = provider;
                this.$candidate = str;
                this.$options = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02542(this.$this_testAndSave, this.$saved, this.$candidate, this.$options, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C02542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Provider provider = this.$this_testAndSave.getStore().provider(this.$saved.getId());
                if (provider == null) {
                    return null;
                }
                return Boxing.boxBoolean(ModelSetupPickOpsKt.use(this.$this_testAndSave, ModelRole.Main, provider, this.$candidate, this.$options));
            }
        }
    }

    public static final void saveWithoutTest(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        AddForm form;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        AddForm form2 = modelSetupViewModel.get_state$app_release().getValue().getForm();
        if (form2.getCanSaveUntested()) {
            String strHeaderKey = headerKey(modelSetupViewModel, form2.getApiKey());
            if (strHeaderKey == null) {
                rejectKey(modelSetupViewModel);
                return;
            }
            Job testJob$app_release = modelSetupViewModel.getTestJob();
            if (testJob$app_release != null) {
                Job.DefaultImpls.cancel$default(testJob$app_release, (CancellationException) null, 1, (Object) null);
            }
            MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
                form = modelSetupUi.getForm();
            } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : form.copy((991 & 1) != 0 ? form.preset : null, (991 & 2) != 0 ? form.kind : null, (991 & 4) != 0 ? form.baseUrl : null, (991 & 8) != 0 ? form.apiKey : null, (991 & 16) != 0 ? form.keyNotice : null, (991 & 32) != 0 ? form.test : ListState.Running.INSTANCE, (991 & 64) != 0 ? form.model : null, (991 & 128) != 0 ? form.noList : false, (991 & 256) != 0 ? form.name : null, (991 & 512) != 0 ? form.manual : false), (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
            modelSetupViewModel.setTestJob$app_release(BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16622(form2, modelSetupViewModel, strHeaderKey, null), 3, null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$saveWithoutTest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$saveWithoutTest$2", f = "ModelSetupFormOps.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    static final class C16622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AddForm $f;
        final /* synthetic */ String $key;
        final /* synthetic */ ModelSetupViewModel $this_saveWithoutTest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16622(AddForm addForm, ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super C16622> continuation) {
            super(2, continuation);
            this.$f = addForm;
            this.$this_saveWithoutTest = modelSetupViewModel;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16622(this.$f, this.$this_saveWithoutTest, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            AddForm form;
            Object objWithContext;
            ModelSetupUi value2;
            ModelSetupUi modelSetupUi2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String string = StringsKt.trim((CharSequence) this.$f.getBaseUrl()).toString();
                    String typedModel = this.$f.getTypedModel();
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(this.$this_saveWithoutTest.getIo(), new AnonymousClass1(this.$this_saveWithoutTest, this.$f, string, this.$key, typedModel, null), this);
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
                MutableStateFlow<ModelSetupUi> mutableStateFlow = this.$this_saveWithoutTest.get_state$app_release();
                ModelSetupViewModel modelSetupViewModel = this.$this_saveWithoutTest;
                AddForm addForm = this.$f;
                do {
                    value2 = mutableStateFlow.getValue();
                    modelSetupUi2 = value2;
                } while (!mutableStateFlow.compareAndSet(value2, modelSetupViewModel.snapshot$app_release(modelSetupUi2.copy((33423356 & 1) != 0 ? modelSetupUi2.form : AddForm.INSTANCE.of((ProviderPreset) CollectionsKt.first((List) ProviderPresets.INSTANCE.getAll())), (33423356 & 2) != 0 ? modelSetupUi2.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi2.providers : null, (33423356 & 8) != 0 ? modelSetupUi2.configs : null, (33423356 & 16) != 0 ? modelSetupUi2.roles : null, (33423356 & 32) != 0 ? modelSetupUi2.groups : null, (33423356 & 64) != 0 ? modelSetupUi2.keyed : null, (33423356 & 128) != 0 ? modelSetupUi2.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi2.listing : null, (33423356 & 512) != 0 ? modelSetupUi2.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi2.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi2.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi2.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi2.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi2.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi2.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi2.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi2.probeNote : UiTextKt.tr(R.string.model_saved_untested, addForm.getProviderName()), (33423356 & 262144) != 0 ? modelSetupUi2.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi2.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi2.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi2.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi2.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi2.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi2.speechTesting : null))));
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow<ModelSetupUi> mutableStateFlow2 = this.$this_saveWithoutTest.get_state$app_release();
                ModelSetupViewModel modelSetupViewModel2 = this.$this_saveWithoutTest;
                do {
                    value = mutableStateFlow2.getValue();
                    modelSetupUi = value;
                    form = modelSetupUi.getForm();
                } while (!mutableStateFlow2.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : form.copy((991 & 1) != 0 ? form.preset : null, (991 & 2) != 0 ? form.kind : null, (991 & 4) != 0 ? form.baseUrl : null, (991 & 8) != 0 ? form.apiKey : null, (991 & 16) != 0 ? form.keyNotice : null, (991 & 32) != 0 ? form.test : new ListState.Failed(ModelSetupFormOpsKt.listFailureText(modelSetupViewModel2, e2)), (991 & 64) != 0 ? form.model : null, (991 & 128) != 0 ? form.noList : false, (991 & 256) != 0 ? form.name : null, (991 & 512) != 0 ? form.manual : false), (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$saveWithoutTest$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ModelSetupFormOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/settings/Provider;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$saveWithoutTest$2$1", f = "ModelSetupFormOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Provider>, Object> {
            final /* synthetic */ String $baseUrl;
            final /* synthetic */ AddForm $f;
            final /* synthetic */ String $key;
            final /* synthetic */ ModelSetupViewModel $this_saveWithoutTest;
            final /* synthetic */ String $typed;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ModelSetupViewModel modelSetupViewModel, AddForm addForm, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_saveWithoutTest = modelSetupViewModel;
                this.$f = addForm;
                this.$baseUrl = str;
                this.$key = str2;
                this.$typed = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_saveWithoutTest, this.$f, this.$baseUrl, this.$key, this.$typed, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Provider> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProviderStore store$app_release = this.$this_saveWithoutTest.getStore();
                String providerName = this.$f.getProviderName();
                ProviderConfig.Kind kind = this.$f.getKind();
                String str = this.$baseUrl;
                String str2 = this.$key;
                if (str2.length() == 0) {
                    str2 = null;
                }
                Provider providerConnect$default = ProviderConnectionsKt.connect$default(store$app_release, providerName, kind, str, str2, CollectionsKt.emptyList(), this.$f.getSessionHeader(), null, null, null, true, 448, null);
                String str3 = this.$typed;
                ModelSetupViewModel modelSetupViewModel = this.$this_saveWithoutTest;
                if (str3.length() > 0) {
                    ProviderConnectionsKt.markTyped(modelSetupViewModel.getStore(), providerConnect$default.getId(), str3);
                }
                return providerConnect$default;
            }
        }
    }

    public static final String headerKey(ModelSetupViewModel modelSetupViewModel, String raw) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(raw, "raw");
        ApiKeyText.Accepted acceptedAccept = ApiKeyText.INSTANCE.accept(raw);
        if (acceptedAccept.getNotice() == ApiKeyText.Notice.IllegalCharacters) {
            return null;
        }
        String string = StringsKt.trim((CharSequence) acceptedAccept.getText()).toString();
        if (string.length() == 0) {
            return "";
        }
        List<String> keys = KeyPoolManager.INSTANCE.getShared().parseKeys(string);
        if (keys.isEmpty()) {
            return null;
        }
        List<String> list = keys;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!ApiKeyText.INSTANCE.isHeaderLegal((String) it.next())) {
                    return null;
                }
            }
        }
        return string;
    }

    public static final void rejectKey(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        AddForm form;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
            form = modelSetupUi.getForm();
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : form.copy((991 & 1) != 0 ? form.preset : null, (991 & 2) != 0 ? form.kind : null, (991 & 4) != 0 ? form.baseUrl : null, (991 & 8) != 0 ? form.apiKey : null, (991 & 16) != 0 ? form.keyNotice : ApiKeyText.Notice.IllegalCharacters, (991 & 32) != 0 ? form.test : ListState.Idle.INSTANCE, (991 & 64) != 0 ? form.model : null, (991 & 128) != 0 ? form.noList : false, (991 & 256) != 0 ? form.name : null, (991 & 512) != 0 ? form.manual : false), (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$listSafely$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ModelListResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$listSafely$2", f = "ModelSetupFormOps.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ModelListResult>, Object> {
        final /* synthetic */ Function1<Continuation<? super ModelListResult>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super ModelListResult>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ModelListResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super ModelListResult>, Object> function1 = this.$block;
                this.label = 1;
                obj = function1.invoke(this);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object listSafely(ModelSetupViewModel modelSetupViewModel, Function1<? super Continuation<? super ModelListResult>, ? extends Object> function1, Continuation<? super ModelListResult> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                CoroutineDispatcher io$app_release = modelSetupViewModel.getIo();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(function1, null);
                anonymousClass1.L$0 = modelSetupViewModel;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io$app_release, anonymousClass2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                modelSetupViewModel = (ModelSetupViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            return (ModelListResult) objWithContext;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return listFailure(modelSetupViewModel, e2);
        }
    }

    public static final ModelListResult.Failed listFailure(ModelSetupViewModel modelSetupViewModel, Exception e) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof ModelError.IllegalHeader) || (e instanceof IllegalArgumentException)) {
            return new ModelListResult.Failed(ListFailure.IllegalKey, null, 2, null);
        }
        ListFailure listFailureOf = ListFailure.INSTANCE.of(e);
        String message = e.getMessage();
        if (message == null) {
            message = "";
        }
        return new ModelListResult.Failed(listFailureOf, message);
    }

    public static final String listMessage(ModelSetupViewModel modelSetupViewModel, ModelListResult.Failed r) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(r, "r");
        return r.getReason() == ListFailure.IllegalKey ? UiTextKt.tr(R.string.model_key_illegal_chars, new Object[0]) : r.getMessage();
    }

    public static final String listFailureText(ModelSetupViewModel modelSetupViewModel, Exception e) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof ModelError.IllegalHeader) || (e instanceof IllegalArgumentException)) {
            return UiTextKt.tr(R.string.model_key_illegal_chars, new Object[0]);
        }
        String message = e.getMessage();
        return message == null ? "" : message;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0124  */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:55:0x0137  */
    /* JADX WARN: Code duplicated, block: B:58:0x0142  */
    /* JADX WARN: Code duplicated, block: B:62:0x0152  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00a4, please report this as an issue */
    public static final Object probeModel(ModelSetupViewModel modelSetupViewModel, ProviderConfig.Kind kind, String str, String str2, String str3, String str4, ModelEndpoint modelEndpoint, Capabilities capabilities, ProviderConfig.Kind kind2, String str5, Continuation<? super ModelSetupViewModel.ProbeOutcome> continuation) {
        C16611 c16611;
        String str6;
        ModelSetupViewModel modelSetupViewModel2;
        ProviderConfig.Kind kind3;
        ProbeResult probeResult;
        ModelError error;
        ModelSetupViewModel.ProbeOutcome.Failed failed;
        ModelSetupViewModel.ProbeOutcome.Failed failed2;
        String detail;
        if (continuation instanceof C16611) {
            c16611 = (C16611) continuation;
            if ((c16611.label & Integer.MIN_VALUE) != 0) {
                c16611.label -= Integer.MIN_VALUE;
            } else {
                c16611 = new C16611(continuation);
            }
        } else {
            c16611 = new C16611(continuation);
        }
        Object objWithContext = c16611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16611.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ProviderConfig.Kind kind4 = (ProviderConfig.Kind) c16611.L$2;
            String str7 = (String) c16611.L$1;
            ModelSetupViewModel modelSetupViewModel3 = (ModelSetupViewModel) c16611.L$0;
            try {
                ResultKt.throwOnFailure(objWithContext);
                modelSetupViewModel2 = modelSetupViewModel3;
                kind3 = kind4;
                str6 = str7;
                probeResult = (ProbeResult) objWithContext;
                if (Intrinsics.areEqual(probeResult, ProbeResult.ToolCalled.INSTANCE)) {
                    return ModelSetupViewModel.ProbeOutcome.Passed.INSTANCE;
                }
                if (Intrinsics.areEqual(probeResult, ProbeResult.NoToolCall.INSTANCE)) {
                    return new ModelSetupViewModel.ProbeOutcome.NoToolCall(str6);
                }
                if (probeResult instanceof ProbeResult.Failed) {
                    throw new NoWhenBranchMatchedException();
                }
                error = ((ProbeResult.Failed) probeResult).getError();
                if (error instanceof ModelError.ModelNotAvailable) {
                    detail = ((ModelError.ModelNotAvailable) error).getDetail();
                    if (detail.length() == 0) {
                        String message = error.getMessage();
                        detail = message != null ? message : "";
                    }
                    failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_not_available, str6, detail));
                } else if (error instanceof ModelError.ToolsUnsupported) {
                    failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_no_tools_pick, str6));
                } else if (error instanceof ModelError.ModelNotFound) {
                    failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_not_found, str6, ModelSetupCopy.INSTANCE.modelExample(kind3)));
                } else {
                    if (error instanceof ModelError.Proxy) {
                        failed = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_failed, str6, ModelSetupPickOpsKt.proxyReason(modelSetupViewModel2, (ModelError.Proxy) error)));
                    } else if (error instanceof ModelError.IllegalHeader) {
                        failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_key_illegal_chars, new Object[0]));
                    } else {
                        int i2 = R.string.model_probe_failed;
                        String message2 = error.getMessage();
                        failed = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(i2, str6, message2 != null ? message2 : ""));
                    }
                    failed2 = failed;
                }
                return failed2;
            } catch (TimeoutCancellationException unused) {
                str6 = str7;
                return new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_timeout, str6, Boxing.boxInt(20)));
            }
        }
        ResultKt.throwOnFailure(objWithContext);
        try {
            CoroutineDispatcher io$app_release = modelSetupViewModel.getIo();
            ModelSetupFormOpsKt$probeModel$result$1 modelSetupFormOpsKt$probeModel$result$1 = new ModelSetupFormOpsKt$probeModel$result$1(modelSetupViewModel, kind, str, str2, str3, str4, modelEndpoint, capabilities, str5, null);
            modelSetupViewModel2 = modelSetupViewModel;
            c16611.L$0 = modelSetupViewModel2;
            str6 = str4;
            try {
                c16611.L$1 = str6;
                kind3 = kind2;
                c16611.L$2 = kind3;
                c16611.label = 1;
                objWithContext = BuildersKt.withContext(io$app_release, modelSetupFormOpsKt$probeModel$result$1, c16611);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                probeResult = (ProbeResult) objWithContext;
                if (Intrinsics.areEqual(probeResult, ProbeResult.ToolCalled.INSTANCE)) {
                    return ModelSetupViewModel.ProbeOutcome.Passed.INSTANCE;
                }
                if (Intrinsics.areEqual(probeResult, ProbeResult.NoToolCall.INSTANCE)) {
                    return new ModelSetupViewModel.ProbeOutcome.NoToolCall(str6);
                }
                if (probeResult instanceof ProbeResult.Failed) {
                    throw new NoWhenBranchMatchedException();
                }
                error = ((ProbeResult.Failed) probeResult).getError();
                if (error instanceof ModelError.ModelNotAvailable) {
                    detail = ((ModelError.ModelNotAvailable) error).getDetail();
                    if (detail.length() == 0) {
                        String message3 = error.getMessage();
                        detail = message3 != null ? message3 : "";
                    }
                    failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_not_available, str6, detail));
                } else if (error instanceof ModelError.ToolsUnsupported) {
                    failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_no_tools_pick, str6));
                } else if (error instanceof ModelError.ModelNotFound) {
                    failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_not_found, str6, ModelSetupCopy.INSTANCE.modelExample(kind3)));
                } else {
                    if (error instanceof ModelError.Proxy) {
                        failed = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_failed, str6, ModelSetupPickOpsKt.proxyReason(modelSetupViewModel2, (ModelError.Proxy) error)));
                    } else if (error instanceof ModelError.IllegalHeader) {
                        failed2 = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_key_illegal_chars, new Object[0]));
                    } else {
                        int i3 = R.string.model_probe_failed;
                        String message4 = error.getMessage();
                        failed = new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(i3, str6, message4 != null ? message4 : ""));
                    }
                    failed2 = failed;
                }
                return failed2;
            } catch (TimeoutCancellationException unused2) {
                return new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_timeout, str6, Boxing.boxInt(20)));
            }
        } catch (TimeoutCancellationException unused3) {
            str6 = str4;
            return new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_timeout, str6, Boxing.boxInt(20)));
        }
    }

    public static final Object probeSaved(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, Continuation<? super ModelSetupViewModel.ProbeOutcome> continuation) {
        Object next;
        Capabilities capabilitiesBaseOf;
        ListedModel listedModel;
        ProviderConfig.Kind kind;
        Object next2;
        Provider provider2 = modelSetupViewModel.getStore().provider(provider.getId());
        if (provider2 == null) {
            return new ModelSetupViewModel.ProbeOutcome.Failed(UiTextKt.tr(R.string.model_probe_not_found, str, ModelSetupCopy.INSTANCE.modelExample(provider.getKind())));
        }
        Iterator it = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider2, modelSetupViewModel.getStore().list(), false, 4, null).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ModelOption) next).getId(), str));
        ModelOption modelOption = (ModelOption) next;
        if (modelOption == null || (capabilitiesBaseOf = modelOption.getCapabilities()) == null) {
            capabilitiesBaseOf = ModelOptions.INSTANCE.baseOf(provider2);
        }
        Capabilities capabilities = capabilitiesBaseOf;
        List<ListedModel> models = provider2.getModels();
        if (models != null) {
            Iterator<T> it2 = models.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((ListedModel) next2).getId(), str));
            listedModel = (ListedModel) next2;
        } else {
            listedModel = null;
        }
        ProviderPreset providerPresetForHost = ProviderPresets.INSTANCE.forHost(provider2.getBaseUrl());
        if (providerPresetForHost == null || (kind = providerPresetForHost.getKind()) == null) {
            kind = provider2.getKind();
        }
        return probeModel(modelSetupViewModel, provider2.getKind(), provider2.getBaseUrl(), ProviderKeysKt.providerKey(modelSetupViewModel.getStore(), provider.getId()), provider2.getSessionHeader(), str, listedModel != null ? listedModel.getEndpoint() : null, capabilities, kind, provider2.getId(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object verifyMain(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, Continuation<? super String> continuation) {
        C16641 c16641;
        if (continuation instanceof C16641) {
            c16641 = (C16641) continuation;
            if ((c16641.label & Integer.MIN_VALUE) != 0) {
                c16641.label -= Integer.MIN_VALUE;
            } else {
                c16641 = new C16641(continuation);
            }
        } else {
            c16641 = new C16641(continuation);
        }
        Object objProbeSaved = c16641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16641.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProbeSaved);
            if (ProviderRoleOpsKt.isMainModel(modelSetupViewModel.getStore(), provider.getId(), str)) {
                return null;
            }
            c16641.L$0 = modelSetupViewModel;
            c16641.L$1 = provider;
            c16641.L$2 = str;
            c16641.label = 1;
            objProbeSaved = probeSaved(modelSetupViewModel, provider, str, c16641);
            if (objProbeSaved == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objProbeSaved);
                return null;
            }
            str = (String) c16641.L$2;
            provider = (Provider) c16641.L$1;
            modelSetupViewModel = (ModelSetupViewModel) c16641.L$0;
            ResultKt.throwOnFailure(objProbeSaved);
        }
        ModelSetupViewModel.ProbeOutcome probeOutcome = (ModelSetupViewModel.ProbeOutcome) objProbeSaved;
        if (Intrinsics.areEqual(probeOutcome, ModelSetupViewModel.ProbeOutcome.Passed.INSTANCE)) {
            CoroutineDispatcher io$app_release = modelSetupViewModel.getIo();
            C16652 c16652 = new C16652(modelSetupViewModel, provider, str, null);
            c16641.L$0 = null;
            c16641.L$1 = null;
            c16641.L$2 = null;
            c16641.label = 2;
            if (BuildersKt.withContext(io$app_release, c16652, c16641) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
        if (probeOutcome instanceof ModelSetupViewModel.ProbeOutcome.NoToolCall) {
            return UiTextKt.tr(R.string.model_probe_no_tools_pick, str);
        }
        if (probeOutcome instanceof ModelSetupViewModel.ProbeOutcome.Failed) {
            return ((ModelSetupViewModel.ProbeOutcome.Failed) probeOutcome).getMessage();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyMain$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyMain$2", f = "ModelSetupFormOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16652 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $model;
        final /* synthetic */ Provider $p;
        final /* synthetic */ ModelSetupViewModel $this_verifyMain;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16652(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, Continuation<? super C16652> continuation) {
            super(2, continuation);
            this.$this_verifyMain = modelSetupViewModel;
            this.$p = provider;
            this.$model = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16652(this.$this_verifyMain, this.$p, this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16652) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProviderConnectionsKt.markVerified(this.$this_verifyMain.getStore(), this.$p.getId(), this.$model);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object verifyTyped(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, ModelRole modelRole, Continuation<? super String> continuation) {
        C16661 c16661;
        if (continuation instanceof C16661) {
            c16661 = (C16661) continuation;
            if ((c16661.label & Integer.MIN_VALUE) != 0) {
                c16661.label -= Integer.MIN_VALUE;
            } else {
                c16661 = new C16661(continuation);
            }
        } else {
            c16661 = new C16661(continuation);
        }
        Object objProbeSaved = c16661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16661.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProbeSaved);
            c16661.L$0 = modelSetupViewModel;
            c16661.L$1 = provider;
            c16661.L$2 = str;
            c16661.L$3 = modelRole;
            c16661.label = 1;
            objProbeSaved = probeSaved(modelSetupViewModel, provider, str, c16661);
            if (objProbeSaved == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objProbeSaved);
                return null;
            }
            modelRole = (ModelRole) c16661.L$3;
            str = (String) c16661.L$2;
            provider = (Provider) c16661.L$1;
            modelSetupViewModel = (ModelSetupViewModel) c16661.L$0;
            ResultKt.throwOnFailure(objProbeSaved);
        }
        ModelSetupViewModel.ProbeOutcome probeOutcome = (ModelSetupViewModel.ProbeOutcome) objProbeSaved;
        if (Intrinsics.areEqual(probeOutcome, ModelSetupViewModel.ProbeOutcome.Passed.INSTANCE)) {
            CoroutineDispatcher io$app_release = modelSetupViewModel.getIo();
            C16672 c16672 = new C16672(modelSetupViewModel, provider, str, null);
            c16661.L$0 = null;
            c16661.L$1 = null;
            c16661.L$2 = null;
            c16661.L$3 = null;
            c16661.label = 2;
            if (BuildersKt.withContext(io$app_release, c16672, c16661) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
        if (!(probeOutcome instanceof ModelSetupViewModel.ProbeOutcome.NoToolCall)) {
            if (probeOutcome instanceof ModelSetupViewModel.ProbeOutcome.Failed) {
                return ((ModelSetupViewModel.ProbeOutcome.Failed) probeOutcome).getMessage();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (modelRole == ModelRole.Vision) {
            CoroutineDispatcher io$app_release2 = modelSetupViewModel.getIo();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(modelSetupViewModel, provider, str, null);
            c16661.L$0 = null;
            c16661.L$1 = null;
            c16661.L$2 = null;
            c16661.L$3 = null;
            c16661.label = 3;
            if (BuildersKt.withContext(io$app_release2, anonymousClass3, c16661) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
        return UiTextKt.tr(R.string.model_probe_no_tools_pick, str);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyTyped$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyTyped$2", f = "ModelSetupFormOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $model;
        final /* synthetic */ Provider $p;
        final /* synthetic */ ModelSetupViewModel $this_verifyTyped;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16672(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, Continuation<? super C16672> continuation) {
            super(2, continuation);
            this.$this_verifyTyped = modelSetupViewModel;
            this.$p = provider;
            this.$model = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16672(this.$this_verifyTyped, this.$p, this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16672) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProviderConnectionsKt.markVerified(this.$this_verifyTyped.getStore(), this.$p.getId(), this.$model);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyTyped$3, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupFormOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$verifyTyped$3", f = "ModelSetupFormOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $model;
        final /* synthetic */ Provider $p;
        final /* synthetic */ ModelSetupViewModel $this_verifyTyped;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$this_verifyTyped = modelSetupViewModel;
            this.$p = provider;
            this.$model = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$this_verifyTyped, this.$p, this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProviderConnectionsKt.markVerified(this.$this_verifyTyped.getStore(), this.$p.getId(), this.$model);
            return Unit.INSTANCE;
        }
    }
}
