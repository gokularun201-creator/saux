package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.settings.RoleChoice;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelsRolePicker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0004\b\u000e\u0010\u000fR#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/RolePickerActions;", "", "pick", "Lkotlin/Function2;", "", "", "pickManual", "choose", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/RoleChoice;", "chooseGroup", "manageGroups", "Lkotlin/Function0;", "addProvider", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getPick", "()Lkotlin/jvm/functions/Function2;", "getPickManual", "getChoose", "()Lkotlin/jvm/functions/Function1;", "getChooseGroup", "getManageGroups", "()Lkotlin/jvm/functions/Function0;", "getAddProvider", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RolePickerActions {
    public static final int $stable = 0;
    private final Function0<Unit> addProvider;
    private final Function1<RoleChoice, Unit> choose;
    private final Function1<String, Unit> chooseGroup;
    private final Function0<Unit> manageGroups;
    private final Function2<String, String, Unit> pick;
    private final Function2<String, String, Unit> pickManual;

    public RolePickerActions() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RolePickerActions(Function2<? super String, ? super String, Unit> pick, Function2<? super String, ? super String, Unit> pickManual, Function1<? super RoleChoice, Unit> choose, Function1<? super String, Unit> chooseGroup, Function0<Unit> manageGroups, Function0<Unit> addProvider) {
        Intrinsics.checkNotNullParameter(pick, "pick");
        Intrinsics.checkNotNullParameter(pickManual, "pickManual");
        Intrinsics.checkNotNullParameter(choose, "choose");
        Intrinsics.checkNotNullParameter(chooseGroup, "chooseGroup");
        Intrinsics.checkNotNullParameter(manageGroups, "manageGroups");
        Intrinsics.checkNotNullParameter(addProvider, "addProvider");
        this.pick = pick;
        this.pickManual = pickManual;
        this.choose = choose;
        this.chooseGroup = chooseGroup;
        this.manageGroups = manageGroups;
        this.addProvider = addProvider;
    }

    public /* synthetic */ RolePickerActions(Function2 function2, Function2 function3, Function1 function1, Function1 function4, Function0 function0, Function0 function5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.RolePickerActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RolePickerActions._init_$lambda$0((String) obj, (String) obj2);
            }
        } : function2, (i & 2) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ui.models.RolePickerActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RolePickerActions._init_$lambda$1((String) obj, (String) obj2);
            }
        } : function3, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.RolePickerActions$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RolePickerActions._init_$lambda$2((RoleChoice) obj);
            }
        } : function1, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.RolePickerActions$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RolePickerActions._init_$lambda$3((String) obj);
            }
        } : function4, (i & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.RolePickerActions$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.RolePickerActions$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, String, Unit> getPick() {
        return this.pick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, String, Unit> getPickManual() {
        return this.pickManual;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(RoleChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<RoleChoice, Unit> getChoose() {
        return this.choose;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getChooseGroup() {
        return this.chooseGroup;
    }

    public final Function0<Unit> getManageGroups() {
        return this.manageGroups;
    }

    public final Function0<Unit> getAddProvider() {
        return this.addProvider;
    }
}
