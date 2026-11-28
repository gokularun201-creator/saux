package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountSignIn.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/SignInSheetActions;", "", RootControl.KEY_START, "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/ui/models/SignInKind;", "", "cancel", "useApiKey", "dismiss", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getStart", "()Lkotlin/jvm/functions/Function1;", "getCancel", "getUseApiKey", "getDismiss", "()Lkotlin/jvm/functions/Function0;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignInSheetActions {
    public static final int $stable = 0;
    private final Function1<SignInKind, Unit> cancel;
    private final Function0<Unit> dismiss;
    private final Function1<SignInKind, Unit> start;
    private final Function1<SignInKind, Unit> useApiKey;

    public SignInSheetActions() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SignInSheetActions(Function1<? super SignInKind, Unit> start, Function1<? super SignInKind, Unit> cancel, Function1<? super SignInKind, Unit> useApiKey, Function0<Unit> dismiss) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(useApiKey, "useApiKey");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        this.start = start;
        this.cancel = cancel;
        this.useApiKey = useApiKey;
        this.dismiss = dismiss;
    }

    public /* synthetic */ SignInSheetActions(Function1 function1, Function1 function2, Function1 function3, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.SignInSheetActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SignInSheetActions._init_$lambda$0((SignInKind) obj);
            }
        } : function1, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.SignInSheetActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SignInSheetActions._init_$lambda$1((SignInKind) obj);
            }
        } : function2, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.ui.models.SignInSheetActions$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SignInSheetActions._init_$lambda$2((SignInKind) obj);
            }
        } : function3, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.SignInSheetActions$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(SignInKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<SignInKind, Unit> getStart() {
        return this.start;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(SignInKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<SignInKind, Unit> getCancel() {
        return this.cancel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(SignInKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<SignInKind, Unit> getUseApiKey() {
        return this.useApiKey;
    }

    public final Function0<Unit> getDismiss() {
        return this.dismiss;
    }
}
