package com.wangzan101.mika.mcp.ui;

import com.wangzan101.mika.core.cap.mcp.McpCatalog;
import com.wangzan101.mika.core.cap.mcp.McpPackageSpec;
import com.wangzan101.mika.core.cap.mcp.McpPreset;
import com.wangzan101.mika.core.cap.mcp.McpPresetField;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.settings.McpTestResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: McpConnectorState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0017J\u0006\u0010\u001c\u001a\u00020\u0017J\u001a\u0010\u001d\u001a\u00020\u00172\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u001fJ\u0006\u0010 \u001a\u00020\u0017J\"\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190%J\u0006\u0010&\u001a\u00020\u0017J\u0006\u0010'\u001a\u00020\u0017J3\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*2\u001c\u0010+\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fH\u0002¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006."}, d2 = {"Lcom/wangzan101/mika/mcp/ui/McpConnectorState;", "", "store", "Lcom/wangzan101/mika/settings/McpServerStore;", "catalog", "Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/wangzan101/mika/settings/McpServerStore;Lcom/wangzan101/mika/core/cap/mcp/McpCatalog;Lkotlinx/coroutines/CoroutineScope;)V", "_stage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage;", "stage", "Lkotlinx/coroutines/flow/StateFlow;", "getStage", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "Lkotlinx/coroutines/Job;", "inFlight", "getInFlight$app_release", "()Lkotlinx/coroutines/Job;", "openPreset", "", "id", "", "updateField", "confirmPackage", "connect", "authorize", "openBrowser", "Lkotlin/Function1;", "retry", "replaceSecrets", "config", "Lcom/wangzan101/mika/settings/McpServerConfig;", "secrets", "", "cancel", AppAfterTask.CLOSE, "launch", "form", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Form;", "block", "Lkotlin/coroutines/Continuation;", "(Lcom/wangzan101/mika/mcp/ui/McpConnectStage$Form;Lkotlin/jvm/functions/Function1;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpConnectorState {
    public static final int $stable = 8;
    private final MutableStateFlow<McpConnectStage> _stage;
    private final McpCatalog catalog;
    private Job inFlight;
    private final CoroutineScope scope;
    private final StateFlow<McpConnectStage> stage;
    private final McpServerStore store;

    public McpConnectorState(McpServerStore store, McpCatalog catalog, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.store = store;
        this.catalog = catalog;
        this.scope = scope;
        MutableStateFlow<McpConnectStage> MutableStateFlow = StateFlowKt.MutableStateFlow(McpConnectStage.Browsing.INSTANCE);
        this._stage = MutableStateFlow;
        this.stage = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<McpConnectStage> getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: getInFlight$app_release, reason: from getter */
    public final Job getInFlight() {
        return this.inFlight;
    }

    public final void openPreset(String id) {
        String id2;
        Object next;
        McpConnectStage.Form form;
        McpPreset preset;
        Intrinsics.checkNotNullParameter(id, "id");
        cancel();
        Iterator<T> it = this.catalog.getPresets().iterator();
        do {
            id2 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((McpPreset) next).getId(), id));
        McpPreset mcpPreset = (McpPreset) next;
        if (mcpPreset == null) {
            return;
        }
        McpPackageSpec packageSpec = mcpPreset.getPackageSpec();
        boolean z = packageSpec != null && (this.store.packageAccepted(packageSpec) ^ true);
        McpConnectStage value = this._stage.getValue();
        McpConnectStage.Form form2 = value instanceof McpConnectStage.Form ? (McpConnectStage.Form) value : null;
        MutableStateFlow<McpConnectStage> mutableStateFlow = this._stage;
        if (form2 != null && (preset = form2.getPreset()) != null) {
            id2 = preset.getId();
        }
        if (Intrinsics.areEqual(id2, id)) {
            form = McpConnectStage.Form.copy$default(form2, null, null, MapsKt.emptyMap(), false, z, null, 3, null);
        } else {
            form = new McpConnectStage.Form(mcpPreset, MapsKt.emptyMap(), MapsKt.emptyMap(), false, z, null);
        }
        mutableStateFlow.setValue(form);
    }

    public final void updateField(String id, String value) {
        McpConnectStage.Form formCopy$default;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        McpConnectStage value2 = this._stage.getValue();
        McpConnectStage.Form form = value2 instanceof McpConnectStage.Form ? (McpConnectStage.Form) value2 : null;
        if (form == null) {
            return;
        }
        List<McpPresetField> fields = form.getPreset().getFields();
        boolean z = false;
        if (!(fields instanceof Collection) || !fields.isEmpty()) {
            for (McpPresetField mcpPresetField : fields) {
                if (Intrinsics.areEqual(mcpPresetField.getId(), id) && mcpPresetField.getSecret()) {
                    z = true;
                    break;
                }
            }
        }
        MutableStateFlow<McpConnectStage> mutableStateFlow = this._stage;
        if (z) {
            formCopy$default = McpConnectStage.Form.copy$default(form, null, null, MapsKt.plus(form.getSecretValues(), TuplesKt.to(id, value)), false, false, null, 59, null);
        } else {
            formCopy$default = McpConnectStage.Form.copy$default(form, null, MapsKt.plus(form.getValues(), TuplesKt.to(id, value)), null, false, false, null, 61, null);
        }
        mutableStateFlow.setValue(formCopy$default);
    }

    public final void confirmPackage() {
        McpConnectStage value = this._stage.getValue();
        McpConnectStage.Form form = value instanceof McpConnectStage.Form ? (McpConnectStage.Form) value : null;
        if (form == null) {
            return;
        }
        McpPackageSpec packageSpec = form.getPreset().getPackageSpec();
        if (packageSpec != null) {
            this.store.acceptPackage(packageSpec);
        }
        connect();
    }

    public final void connect() {
        McpConnectStage value = this._stage.getValue();
        McpConnectStage.Form form = value instanceof McpConnectStage.Form ? (McpConnectStage.Form) value : null;
        if (form == null) {
            return;
        }
        McpPreset preset = form.getPreset();
        McpPackageSpec packageSpec = preset.getPackageSpec();
        if (packageSpec != null && !this.store.packageAccepted(packageSpec)) {
            this._stage.setValue(McpConnectStage.Form.copy$default(form, null, null, null, false, true, null, 15, null));
        } else {
            launch(form, new C15381(preset, form, null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpConnectorState$connect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpConnectorState.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.ui.McpConnectorState$connect$1", f = "McpConnectorState.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    static final class C15381 extends SuspendLambda implements Function1<Continuation<? super McpConnectStage>, Object> {
        final /* synthetic */ McpConnectStage.Form $form;
        final /* synthetic */ McpPreset $preset;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15381(McpPreset mcpPreset, McpConnectStage.Form form, Continuation<? super C15381> continuation) {
            super(1, continuation);
            this.$preset = mcpPreset;
            this.$form = form;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return McpConnectorState.this.new C15381(this.$preset, this.$form, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super McpConnectStage> continuation) {
            return ((C15381) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8338connectPresetBWLJW6A;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objM8338connectPresetBWLJW6A = McpConnectorState.this.store.m8338connectPresetBWLJW6A(this.$preset.getId(), this.$form.getValues(), this.$form.getSecretValues(), this);
                if (objM8338connectPresetBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8338connectPresetBWLJW6A = ((Result) obj).getValue();
            }
            McpConnectorState mcpConnectorState = McpConnectorState.this;
            McpPreset mcpPreset = this.$preset;
            McpConnectStage.Form form = this.$form;
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM8338connectPresetBWLJW6A);
            if (thM9752exceptionOrNullimpl == null) {
                McpTestResult mcpTestResult = (McpTestResult) objM8338connectPresetBWLJW6A;
                Object objM8339presetConfiggIAlus = mcpConnectorState.store.m8339presetConfiggIAlus(mcpPreset.getId(), form.getValues());
                Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM8339presetConfiggIAlus);
                if (thM9752exceptionOrNullimpl2 == null) {
                    return new McpConnectStage.Connected((McpServerConfig) objM8339presetConfiggIAlus, mcpTestResult.getTools());
                }
                return McpConnectStage.Form.copy$default(form, null, null, null, false, false, thM9752exceptionOrNullimpl2.getMessage(), 23, null);
            }
            return McpConnectStage.Form.copy$default(form, null, null, null, false, false, thM9752exceptionOrNullimpl.getMessage(), 23, null);
        }
    }

    public final void authorize(Function1<? super String, Unit> openBrowser) {
        Intrinsics.checkNotNullParameter(openBrowser, "openBrowser");
        McpConnectStage value = this._stage.getValue();
        McpConnectStage.Form form = value instanceof McpConnectStage.Form ? (McpConnectStage.Form) value : null;
        if (form == null) {
            return;
        }
        launch(form, new AnonymousClass1(form.getPreset(), form, openBrowser, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpConnectorState$authorize$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpConnectorState.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/mcp/ui/McpConnectStage;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.ui.McpConnectorState$authorize$1", f = "McpConnectorState.kt", i = {0, 1}, l = {121, 125}, m = "invokeSuspend", n = {"saved", "saved"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super McpConnectStage>, Object> {
        final /* synthetic */ McpConnectStage.Form $form;
        final /* synthetic */ Function1<String, Unit> $openBrowser;
        final /* synthetic */ McpPreset $preset;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(McpPreset mcpPreset, McpConnectStage.Form form, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$preset = mcpPreset;
            this.$form = form;
            this.$openBrowser = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return McpConnectorState.this.new AnonymousClass1(this.$preset, this.$form, this.$openBrowser, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super McpConnectStage> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            McpServerConfig mcpServerConfig;
            Object objM8337authorize0E7RQCE;
            McpServerConfig mcpServerConfig2;
            Object value;
            McpConnectorState mcpConnectorState;
            McpConnectStage.Form form;
            Throwable thM9752exceptionOrNullimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mcpServerConfig = (McpServerConfig) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objM8337authorize0E7RQCE = ((Result) obj).getValue();
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mcpServerConfig2 = (McpServerConfig) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    value = ((Result) obj).getValue();
                }
                mcpConnectorState = McpConnectorState.this;
                form = this.$form;
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(value);
                if (thM9752exceptionOrNullimpl == null) {
                    mcpConnectorState.store.setEnabled(mcpServerConfig2.getId(), false);
                    return McpConnectStage.Form.copy$default(form, null, null, null, false, false, thM9752exceptionOrNullimpl.getMessage(), 23, null);
                }
                return new McpConnectStage.Connected(mcpServerConfig2, ((McpTestResult) value).getTools());
            }
            ResultKt.throwOnFailure(obj);
            Object objM8339presetConfiggIAlus = McpConnectorState.this.store.m8339presetConfiggIAlus(this.$preset.getId(), this.$form.getValues());
            McpConnectStage.Form form2 = this.$form;
            Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM8339presetConfiggIAlus);
            if (thM9752exceptionOrNullimpl2 == null) {
                Object objM8340savePresetIoAF18A = McpConnectorState.this.store.m8340savePresetIoAF18A((McpServerConfig) objM8339presetConfiggIAlus);
                McpConnectStage.Form form3 = this.$form;
                Throwable thM9752exceptionOrNullimpl3 = Result.m9752exceptionOrNullimpl(objM8340savePresetIoAF18A);
                if (thM9752exceptionOrNullimpl3 == null) {
                    mcpServerConfig = (McpServerConfig) objM8340savePresetIoAF18A;
                    this.L$0 = mcpServerConfig;
                    this.label = 1;
                    objM8337authorize0E7RQCE = McpConnectorState.this.store.m8337authorize0E7RQCE(mcpServerConfig, this.$openBrowser, this);
                    if (objM8337authorize0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return McpConnectStage.Form.copy$default(form3, null, null, null, false, false, thM9752exceptionOrNullimpl3.getMessage(), 23, null);
                }
            } else {
                return McpConnectStage.Form.copy$default(form2, null, null, null, false, false, thM9752exceptionOrNullimpl2.getMessage(), 23, null);
            }
            McpConnectorState mcpConnectorState2 = McpConnectorState.this;
            McpConnectStage.Form form4 = this.$form;
            Throwable thM9752exceptionOrNullimpl4 = Result.m9752exceptionOrNullimpl(objM8337authorize0E7RQCE);
            if (thM9752exceptionOrNullimpl4 == null) {
                this.L$0 = mcpServerConfig;
                this.label = 2;
                Object objM8334test0E7RQCE$default = McpServerStore.m8334test0E7RQCE$default(McpConnectorState.this.store, mcpServerConfig, null, this, 2, null);
                if (objM8334test0E7RQCE$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mcpServerConfig2 = mcpServerConfig;
                value = objM8334test0E7RQCE$default;
                mcpConnectorState = McpConnectorState.this;
                form = this.$form;
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(value);
                if (thM9752exceptionOrNullimpl == null) {
                    mcpConnectorState.store.setEnabled(mcpServerConfig2.getId(), false);
                    return McpConnectStage.Form.copy$default(form, null, null, null, false, false, thM9752exceptionOrNullimpl.getMessage(), 23, null);
                }
                return new McpConnectStage.Connected(mcpServerConfig2, ((McpTestResult) value).getTools());
            }
            mcpConnectorState2.store.setEnabled(mcpServerConfig.getId(), false);
            return McpConnectStage.Form.copy$default(form4, null, null, null, false, false, thM9752exceptionOrNullimpl4.getMessage(), 23, null);
        }
    }

    public final void retry() {
        connect();
    }

    public final void replaceSecrets(McpServerConfig config, Map<String, String> secrets) {
        Set set;
        List<McpPresetField> fields;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(secrets, "secrets");
        McpPreset presetSnapshot = config.getPresetSnapshot();
        if (presetSnapshot == null || (fields = presetSnapshot.getFields()) == null) {
            set = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : fields) {
                if (((McpPresetField) obj).getSecret()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((McpPresetField) it.next()).getId());
            }
            set = CollectionsKt.toSet(arrayList3);
        }
        for (Map.Entry<String, String> entry : secrets.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!StringsKt.isBlank(value) && (set == null || set.contains(key))) {
                this.store.setSecret(config.getId(), key, value);
            }
        }
    }

    public final void cancel() {
        Job job = this.inFlight;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.inFlight = null;
        McpConnectStage value = this._stage.getValue();
        McpConnectStage.Form form = value instanceof McpConnectStage.Form ? (McpConnectStage.Form) value : null;
        if (form != null && form.getConnecting()) {
            this._stage.setValue(McpConnectStage.Form.copy$default(form, null, null, null, false, false, null, 55, null));
        }
    }

    public final void close() {
        cancel();
        this._stage.setValue(McpConnectStage.Browsing.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.ui.McpConnectorState$launch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpConnectorState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.ui.McpConnectorState$launch$1", f = "McpConnectorState.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    static final class C15391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super McpConnectStage>, Object> $block;
        final /* synthetic */ McpConnectStage.Form $form;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C15391(McpConnectStage.Form form, Function1<? super Continuation<? super McpConnectStage>, ? extends Object> function1, Continuation<? super C15391> continuation) {
            super(2, continuation);
            this.$form = form;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return McpConnectorState.this.new C15391(this.$form, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            McpConnectStage.Form formCopy$default;
            Map<String, String> values;
            Map<String, String> secretValues;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    McpConnectorState.this._stage.setValue(McpConnectStage.Form.copy$default(this.$form, null, null, null, true, false, null, 23, null));
                    Function1<Continuation<? super McpConnectStage>, Object> function1 = this.$block;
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
                formCopy$default = (McpConnectStage) obj;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                McpConnectStage.Form form = this.$form;
                String message = e2.getMessage();
                formCopy$default = McpConnectStage.Form.copy$default(form, null, null, null, false, false, message == null ? e2.getClass().getSimpleName() : message, 23, null);
            }
            MutableStateFlow mutableStateFlow = McpConnectorState.this._stage;
            if (formCopy$default instanceof McpConnectStage.Form) {
                Object value = McpConnectorState.this._stage.getValue();
                McpConnectStage.Form form2 = value instanceof McpConnectStage.Form ? (McpConnectStage.Form) value : null;
                McpConnectStage.Form form3 = (McpConnectStage.Form) formCopy$default;
                if (form2 == null || (values = form2.getValues()) == null) {
                    values = form3.getValues();
                }
                Map<String, String> map = values;
                if (form2 == null || (secretValues = form2.getSecretValues()) == null) {
                    secretValues = form3.getSecretValues();
                }
                formCopy$default = McpConnectStage.Form.copy$default(form3, null, map, secretValues, false, form2 != null ? form2.getNeedsPackageConsent() : form3.getNeedsPackageConsent(), null, 41, null);
            }
            mutableStateFlow.setValue(formCopy$default);
            return Unit.INSTANCE;
        }
    }

    private final void launch(McpConnectStage.Form form, Function1<? super Continuation<? super McpConnectStage>, ? extends Object> block) {
        this.inFlight = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15391(form, block, null), 3, null);
    }
}
