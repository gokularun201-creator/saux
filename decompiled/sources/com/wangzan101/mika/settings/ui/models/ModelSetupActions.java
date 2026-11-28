package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.settings.ModelContextSettings;
import com.wangzan101.mika.settings.ProviderConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001Bï\u0004\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u001a\u0012\u001a\b\u0002\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u001a\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u001c\b\u0002\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u001a\u0012\u001a\b\u0002\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0004\b+\u0010,R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010.R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010.R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010.R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010.R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b9\u00107R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b:\u00107R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010.R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010.R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010.R#\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R#\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\b\n\u0000\u001a\u0004\b@\u0010?R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\bA\u00107R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bB\u00107R\u0019\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bC\u00107R\u0019\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bD\u00107R\u0019\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bE\u00107R\u0019\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bF\u00107R\u0019\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bG\u00107R\u0019\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bH\u00107R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\bI\u00107R\u001d\u0010%\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010.R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\bK\u00107R%\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\b\n\u0000\u001a\u0004\bL\u0010?R#\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\b\n\u0000\u001a\u0004\bM\u0010?¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupActions;", "", "selectPreset", "Lkotlin/Function1;", "", "", "setKind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "setBaseUrl", "setAccountId", "setApiKey", "setModel", "setManual", "", "setName", "testAndSave", "Lkotlin/Function0;", "saveUntested", "openForm", "closeForm", "openProvider", "pickRole", "Lcom/wangzan101/mika/core/model/ModelRole;", "pickFallback", "", "pickRoleFallback", "Lkotlin/Function2;", "clearFallback", "openProviders", "openSpeech", "openVoice", "openImage", "openUsage", "openVoiceCatalog", "openCallMode", "openDecision", HelperHandoff.KEY_NEXT, "openSignIn", "Lcom/wangzan101/mika/settings/ui/models/SignInKind;", "openGroups", "setReasoningEffort", "setModelContext", "Lcom/wangzan101/mika/settings/ModelContextSettings;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getSelectPreset", "()Lkotlin/jvm/functions/Function1;", "getSetKind", "getSetBaseUrl", "getSetAccountId", "getSetApiKey", "getSetModel", "getSetManual", "getSetName", "getTestAndSave", "()Lkotlin/jvm/functions/Function0;", "getSaveUntested", "getOpenForm", "getCloseForm", "getOpenProvider", "getPickRole", "getPickFallback", "getPickRoleFallback", "()Lkotlin/jvm/functions/Function2;", "getClearFallback", "getOpenProviders", "getOpenSpeech", "getOpenVoice", "getOpenImage", "getOpenUsage", "getOpenVoiceCatalog", "getOpenCallMode", "getOpenDecision", "getNext", "getOpenSignIn", "getOpenGroups", "getSetReasoningEffort", "getSetModelContext", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupActions {
    public static final int $stable = 0;
    private final Function2<ModelRole, Integer, Unit> clearFallback;
    private final Function0<Unit> closeForm;
    private final Function0<Unit> next;
    private final Function0<Unit> openCallMode;
    private final Function0<Unit> openDecision;
    private final Function0<Unit> openForm;
    private final Function0<Unit> openGroups;
    private final Function0<Unit> openImage;
    private final Function1<String, Unit> openProvider;
    private final Function0<Unit> openProviders;
    private final Function1<SignInKind, Unit> openSignIn;
    private final Function0<Unit> openSpeech;
    private final Function0<Unit> openUsage;
    private final Function0<Unit> openVoice;
    private final Function0<Unit> openVoiceCatalog;
    private final Function1<Integer, Unit> pickFallback;
    private final Function1<ModelRole, Unit> pickRole;
    private final Function2<ModelRole, Integer, Unit> pickRoleFallback;
    private final Function0<Unit> saveUntested;
    private final Function1<String, Unit> selectPreset;
    private final Function1<String, Unit> setAccountId;
    private final Function1<String, Unit> setApiKey;
    private final Function1<String, Unit> setBaseUrl;
    private final Function1<ProviderConfig.Kind, Unit> setKind;
    private final Function1<Boolean, Unit> setManual;
    private final Function1<String, Unit> setModel;
    private final Function2<String, ModelContextSettings, Boolean> setModelContext;
    private final Function1<String, Unit> setName;
    private final Function2<ModelRole, String, Unit> setReasoningEffort;
    private final Function0<Unit> testAndSave;

    public ModelSetupActions() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LockFreeTaskQueueCore.MAX_CAPACITY_MASK, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$22(String str, ModelContextSettings modelContextSettings) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(modelContextSettings, "<unused var>");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelSetupActions(Function1<? super String, Unit> selectPreset, Function1<? super ProviderConfig.Kind, Unit> setKind, Function1<? super String, Unit> setBaseUrl, Function1<? super String, Unit> setAccountId, Function1<? super String, Unit> setApiKey, Function1<? super String, Unit> setModel, Function1<? super Boolean, Unit> setManual, Function1<? super String, Unit> setName, Function0<Unit> testAndSave, Function0<Unit> saveUntested, Function0<Unit> openForm, Function0<Unit> closeForm, Function1<? super String, Unit> openProvider, Function1<? super ModelRole, Unit> pickRole, Function1<? super Integer, Unit> pickFallback, Function2<? super ModelRole, ? super Integer, Unit> pickRoleFallback, Function2<? super ModelRole, ? super Integer, Unit> clearFallback, Function0<Unit> openProviders, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function0<Unit> next, Function1<? super SignInKind, Unit> openSignIn, Function0<Unit> openGroups, Function2<? super ModelRole, ? super String, Unit> setReasoningEffort, Function2<? super String, ? super ModelContextSettings, Boolean> setModelContext) {
        Intrinsics.checkNotNullParameter(selectPreset, "selectPreset");
        Intrinsics.checkNotNullParameter(setKind, "setKind");
        Intrinsics.checkNotNullParameter(setBaseUrl, "setBaseUrl");
        Intrinsics.checkNotNullParameter(setAccountId, "setAccountId");
        Intrinsics.checkNotNullParameter(setApiKey, "setApiKey");
        Intrinsics.checkNotNullParameter(setModel, "setModel");
        Intrinsics.checkNotNullParameter(setManual, "setManual");
        Intrinsics.checkNotNullParameter(setName, "setName");
        Intrinsics.checkNotNullParameter(testAndSave, "testAndSave");
        Intrinsics.checkNotNullParameter(saveUntested, "saveUntested");
        Intrinsics.checkNotNullParameter(openForm, "openForm");
        Intrinsics.checkNotNullParameter(closeForm, "closeForm");
        Intrinsics.checkNotNullParameter(openProvider, "openProvider");
        Intrinsics.checkNotNullParameter(pickRole, "pickRole");
        Intrinsics.checkNotNullParameter(pickFallback, "pickFallback");
        Intrinsics.checkNotNullParameter(pickRoleFallback, "pickRoleFallback");
        Intrinsics.checkNotNullParameter(clearFallback, "clearFallback");
        Intrinsics.checkNotNullParameter(openProviders, "openProviders");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(openSignIn, "openSignIn");
        Intrinsics.checkNotNullParameter(openGroups, "openGroups");
        Intrinsics.checkNotNullParameter(setReasoningEffort, "setReasoningEffort");
        Intrinsics.checkNotNullParameter(setModelContext, "setModelContext");
        this.selectPreset = selectPreset;
        this.setKind = setKind;
        this.setBaseUrl = setBaseUrl;
        this.setAccountId = setAccountId;
        this.setApiKey = setApiKey;
        this.setModel = setModel;
        this.setManual = setManual;
        this.setName = setName;
        this.testAndSave = testAndSave;
        this.saveUntested = saveUntested;
        this.openForm = openForm;
        this.closeForm = closeForm;
        this.openProvider = openProvider;
        this.pickRole = pickRole;
        this.pickFallback = pickFallback;
        this.pickRoleFallback = pickRoleFallback;
        this.clearFallback = clearFallback;
        this.openProviders = openProviders;
        this.openSpeech = function0;
        this.openVoice = function1;
        this.openImage = function2;
        this.openUsage = function3;
        this.openVoiceCatalog = function4;
        this.openCallMode = function5;
        this.openDecision = function6;
        this.next = next;
        this.openSignIn = openSignIn;
        this.openGroups = openGroups;
        this.setReasoningEffort = setReasoningEffort;
        this.setModelContext = setModelContext;
    }

    public /* synthetic */ ModelSetupActions(Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function0, Function0 function9, Function0 function10, Function0 function11, Function1 function12, Function1 function13, Function1 function14, Function2 function15, Function2 function16, Function0 function17, Function0 function18, Function0 function19, Function0 function20, Function0 function21, Function0 function22, Function0 function23, Function0 function24, Function0 function25, Function1 function26, Function0 function27, Function2 function28, Function2 function29, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$0((String) obj);
            }
        } : function1, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$1((ProviderConfig.Kind) obj);
            }
        } : function2, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$2((String) obj);
            }
        } : function3, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$3((String) obj);
            }
        } : function4, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$4((String) obj);
            }
        } : function5, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$5((String) obj);
            }
        } : function6, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$6(((Boolean) obj).booleanValue());
            }
        } : function7, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$7((String) obj);
            }
        } : function8, (i & 256) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 512) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function9, (i & 1024) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function10, (i & 2048) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function11, (i & 4096) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$12((String) obj);
            }
        } : function12, (i & 8192) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$13((ModelRole) obj);
            }
        } : function13, (i & 16384) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$14(((Integer) obj).intValue());
            }
        } : function14, (i & 32768) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ModelSetupActions._init_$lambda$15((ModelRole) obj, ((Integer) obj2).intValue());
            }
        } : function15, (i & 65536) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ModelSetupActions._init_$lambda$16((ModelRole) obj, ((Integer) obj2).intValue());
            }
        } : function16, (i & 131072) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function17, (i & 262144) != 0 ? null : function18, (i & 524288) != 0 ? null : function19, (i & 1048576) != 0 ? null : function20, (i & 2097152) != 0 ? null : function21, (i & 4194304) != 0 ? null : function22, (i & 8388608) != 0 ? null : function23, (i & 16777216) == 0 ? function24 : null, (i & 33554432) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function25, (i & 67108864) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelSetupActions._init_$lambda$19((SignInKind) obj);
            }
        } : function26, (i & 134217728) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function27, (i & 268435456) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ModelSetupActions._init_$lambda$21((ModelRole) obj, (String) obj2);
            }
        } : function28, (i & 536870912) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupActions$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ModelSetupActions._init_$lambda$22((String) obj, (ModelContextSettings) obj2));
            }
        } : function29);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getSelectPreset() {
        return this.selectPreset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(ProviderConfig.Kind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<ProviderConfig.Kind, Unit> getSetKind() {
        return this.setKind;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getSetBaseUrl() {
        return this.setBaseUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getSetAccountId() {
        return this.setAccountId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getSetApiKey() {
        return this.setApiKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getSetModel() {
        return this.setModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$6(boolean z) {
        return Unit.INSTANCE;
    }

    public final Function1<Boolean, Unit> getSetManual() {
        return this.setManual;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getSetName() {
        return this.setName;
    }

    public final Function0<Unit> getTestAndSave() {
        return this.testAndSave;
    }

    public final Function0<Unit> getSaveUntested() {
        return this.saveUntested;
    }

    public final Function0<Unit> getOpenForm() {
        return this.openForm;
    }

    public final Function0<Unit> getCloseForm() {
        return this.closeForm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$12(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getOpenProvider() {
        return this.openProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$13(ModelRole it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<ModelRole, Unit> getPickRole() {
        return this.pickRole;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$14(int i) {
        return Unit.INSTANCE;
    }

    public final Function1<Integer, Unit> getPickFallback() {
        return this.pickFallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$15(ModelRole modelRole, int i) {
        Intrinsics.checkNotNullParameter(modelRole, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<ModelRole, Integer, Unit> getPickRoleFallback() {
        return this.pickRoleFallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$16(ModelRole modelRole, int i) {
        Intrinsics.checkNotNullParameter(modelRole, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<ModelRole, Integer, Unit> getClearFallback() {
        return this.clearFallback;
    }

    public final Function0<Unit> getOpenProviders() {
        return this.openProviders;
    }

    public final Function0<Unit> getOpenSpeech() {
        return this.openSpeech;
    }

    public final Function0<Unit> getOpenVoice() {
        return this.openVoice;
    }

    public final Function0<Unit> getOpenImage() {
        return this.openImage;
    }

    public final Function0<Unit> getOpenUsage() {
        return this.openUsage;
    }

    public final Function0<Unit> getOpenVoiceCatalog() {
        return this.openVoiceCatalog;
    }

    public final Function0<Unit> getOpenCallMode() {
        return this.openCallMode;
    }

    public final Function0<Unit> getOpenDecision() {
        return this.openDecision;
    }

    public final Function0<Unit> getNext() {
        return this.next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$19(SignInKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<SignInKind, Unit> getOpenSignIn() {
        return this.openSignIn;
    }

    public final Function0<Unit> getOpenGroups() {
        return this.openGroups;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$21(ModelRole modelRole, String str) {
        Intrinsics.checkNotNullParameter(modelRole, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<ModelRole, String, Unit> getSetReasoningEffort() {
        return this.setReasoningEffort;
    }

    public final Function2<String, ModelContextSettings, Boolean> getSetModelContext() {
        return this.setModelContext;
    }
}
