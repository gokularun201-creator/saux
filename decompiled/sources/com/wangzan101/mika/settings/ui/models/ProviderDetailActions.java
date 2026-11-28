package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelsProviderDetail.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001Bõ\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012&\b\u0002\u0010\u000b\u001a \u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u001a\b\u0002\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0006\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00110\u0006\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R/\u0010\u000b\u001a \u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R#\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R%\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R#\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u001f\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u00110\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"¨\u00066"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ProviderDetailActions;", "", "refresh", "Lkotlin/Function0;", "", "changeKey", "Lkotlin/Function1;", "", "addKey", "removeKey", "remove", "use", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/model/ModelRole;", "clearPick", "setVision", "Lkotlin/Function2;", "", "setServiceTier", "Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "showAll", "retestModel", "voiceUsage", "", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "signIn", "signOut", "manageUsage", "setDailyBudget", "", "useAsMain", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getRefresh", "()Lkotlin/jvm/functions/Function0;", "getChangeKey", "()Lkotlin/jvm/functions/Function1;", "getAddKey", "getRemoveKey", "getRemove", "getUse", "()Lkotlin/jvm/functions/Function3;", "getClearPick", "getSetVision", "()Lkotlin/jvm/functions/Function2;", "getSetServiceTier", "getShowAll", "getRetestModel", "getVoiceUsage", "getSignIn", "getSignOut", "getManageUsage", "getSetDailyBudget", "getUseAsMain", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderDetailActions {
    public static final int $stable = 0;
    private final Function1<String, Unit> addKey;
    private final Function1<String, Unit> changeKey;
    private final Function0<Unit> clearPick;
    private final Function0<Unit> manageUsage;
    private final Function0<Unit> refresh;
    private final Function0<Unit> remove;
    private final Function1<String, Unit> removeKey;
    private final Function1<String, Unit> retestModel;
    private final Function1<Long, Boolean> setDailyBudget;
    private final Function2<String, OpenAiServiceTier, Boolean> setServiceTier;
    private final Function2<String, Boolean, Unit> setVision;
    private final Function0<Unit> showAll;
    private final Function0<Unit> signIn;
    private final Function0<Unit> signOut;
    private final Function3<ModelRole, String, Function0<Unit>, Unit> use;
    private final Function0<Unit> useAsMain;
    private final Function1<String, List<VoiceModelRef>> voiceUsage;

    public ProviderDetailActions() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$15(Long l) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$8(String str, OpenAiServiceTier openAiServiceTier) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProviderDetailActions(Function0<Unit> refresh, Function1<? super String, Unit> changeKey, Function1<? super String, Unit> addKey, Function1<? super String, Unit> removeKey, Function0<Unit> remove, Function3<? super ModelRole, ? super String, ? super Function0<Unit>, Unit> use, Function0<Unit> clearPick, Function2<? super String, ? super Boolean, Unit> setVision, Function2<? super String, ? super OpenAiServiceTier, Boolean> setServiceTier, Function0<Unit> showAll, Function1<? super String, Unit> retestModel, Function1<? super String, ? extends List<VoiceModelRef>> voiceUsage, Function0<Unit> signIn, Function0<Unit> signOut, Function0<Unit> manageUsage, Function1<? super Long, Boolean> setDailyBudget, Function0<Unit> useAsMain) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(changeKey, "changeKey");
        Intrinsics.checkNotNullParameter(addKey, "addKey");
        Intrinsics.checkNotNullParameter(removeKey, "removeKey");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(use, "use");
        Intrinsics.checkNotNullParameter(clearPick, "clearPick");
        Intrinsics.checkNotNullParameter(setVision, "setVision");
        Intrinsics.checkNotNullParameter(setServiceTier, "setServiceTier");
        Intrinsics.checkNotNullParameter(showAll, "showAll");
        Intrinsics.checkNotNullParameter(retestModel, "retestModel");
        Intrinsics.checkNotNullParameter(voiceUsage, "voiceUsage");
        Intrinsics.checkNotNullParameter(signIn, "signIn");
        Intrinsics.checkNotNullParameter(signOut, "signOut");
        Intrinsics.checkNotNullParameter(manageUsage, "manageUsage");
        Intrinsics.checkNotNullParameter(setDailyBudget, "setDailyBudget");
        Intrinsics.checkNotNullParameter(useAsMain, "useAsMain");
        this.refresh = refresh;
        this.changeKey = changeKey;
        this.addKey = addKey;
        this.removeKey = removeKey;
        this.remove = remove;
        this.use = use;
        this.clearPick = clearPick;
        this.setVision = setVision;
        this.setServiceTier = setServiceTier;
        this.showAll = showAll;
        this.retestModel = retestModel;
        this.voiceUsage = voiceUsage;
        this.signIn = signIn;
        this.signOut = signOut;
        this.manageUsage = manageUsage;
        this.setDailyBudget = setDailyBudget;
        this.useAsMain = useAsMain;
    }

    public /* synthetic */ ProviderDetailActions(Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function0 function4, Function3 function5, Function0 function6, Function2 function7, Function2 function8, Function0 function9, Function1 function10, Function1 function11, Function0 function12, Function0 function13, Function0 function14, Function1 function15, Function0 function16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderDetailActions._init_$lambda$1((String) obj);
            }
        } : function1, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderDetailActions._init_$lambda$2((String) obj);
            }
        } : function2, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderDetailActions._init_$lambda$3((String) obj);
            }
        } : function3, (i & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function4, (i & 32) != 0 ? new Function3() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ProviderDetailActions._init_$lambda$5((ModelRole) obj, (String) obj2, (Function0) obj3);
            }
        } : function5, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function6, (i & 128) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ProviderDetailActions._init_$lambda$7((String) obj, ((Boolean) obj2).booleanValue());
            }
        } : function7, (i & 256) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ProviderDetailActions._init_$lambda$8((String) obj, (OpenAiServiceTier) obj2));
            }
        } : function8, (i & 512) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function9, (i & 1024) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderDetailActions._init_$lambda$10((String) obj);
            }
        } : function10, (i & 2048) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderDetailActions._init_$lambda$11((String) obj);
            }
        } : function11, (i & 4096) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function12, (i & 8192) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function13, (i & 16384) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function14, (i & 32768) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ProviderDetailActions._init_$lambda$15((Long) obj));
            }
        } : function15, (i & 65536) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ProviderDetailActions$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function16);
    }

    public final Function0<Unit> getRefresh() {
        return this.refresh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getChangeKey() {
        return this.changeKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getAddKey() {
        return this.addKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getRemoveKey() {
        return this.removeKey;
    }

    public final Function0<Unit> getRemove() {
        return this.remove;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(ModelRole modelRole, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(modelRole, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(function0, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function3<ModelRole, String, Function0<Unit>, Unit> getUse() {
        return this.use;
    }

    public final Function0<Unit> getClearPick() {
        return this.clearPick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$7(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, Boolean, Unit> getSetVision() {
        return this.setVision;
    }

    public final Function2<String, OpenAiServiceTier, Boolean> getSetServiceTier() {
        return this.setServiceTier;
    }

    public final Function0<Unit> getShowAll() {
        return this.showAll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getRetestModel() {
        return this.retestModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.emptyList();
    }

    public final Function1<String, List<VoiceModelRef>> getVoiceUsage() {
        return this.voiceUsage;
    }

    public final Function0<Unit> getSignIn() {
        return this.signIn;
    }

    public final Function0<Unit> getSignOut() {
        return this.signOut;
    }

    public final Function0<Unit> getManageUsage() {
        return this.manageUsage;
    }

    public final Function1<Long, Boolean> getSetDailyBudget() {
        return this.setDailyBudget;
    }

    public final Function0<Unit> getUseAsMain() {
        return this.useAsMain;
    }
}
