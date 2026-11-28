package com.wangzan101.mika.capsule.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(Context context, MutableState<Boolean> mutableState) {
        super(1, Intrinsics.Kotlin.class, "setQuickSettings", "CapsuleScreen$setQuickSettings(Landroid/content/Context;Landroidx/compose/runtime/MutableState;Z)V", 0);
        this.$context = context;
        this.$quickSettings$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(this.$context, this.$quickSettings$delegate, z);
    }
}
