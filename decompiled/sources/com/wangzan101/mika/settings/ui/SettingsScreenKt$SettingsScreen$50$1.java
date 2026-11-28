package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class SettingsScreenKt$SettingsScreen$50$1 extends FunctionReferenceImpl implements Function1<Fix, Unit> {
    final /* synthetic */ Function1<Fix, Unit> $onFix;
    final /* synthetic */ Function0<Unit> $onOpenModels;
    final /* synthetic */ MutableState<SettingsPage> $page$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SettingsScreenKt$SettingsScreen$50$1(Function0<Unit> function0, Function1<? super Fix, Unit> function1, MutableState<SettingsPage> mutableState) {
        super(1, Intrinsics.Kotlin.class, "fix", "SettingsScreen$fix(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;Lcom/wangzan101/mika/settings/ui/Fix;)V", 0);
        this.$onOpenModels = function0;
        this.$onFix = function1;
        this.$page$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Fix fix) {
        invoke2(fix);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Fix p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        SettingsScreenKt.SettingsScreen$fix(this.$onOpenModels, this.$onFix, this.$page$delegate, p0);
    }
}
