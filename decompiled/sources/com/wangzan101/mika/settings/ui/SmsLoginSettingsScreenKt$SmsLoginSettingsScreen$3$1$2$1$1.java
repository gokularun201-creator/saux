package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.phone.sms.SmsLoginRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    final /* synthetic */ MutableState<Boolean> $disclosure$delegate;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ SmsLoginRuntime $runtime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1(MutableState<Boolean> mutableState, SmsLoginRuntime smsLoginRuntime, MutableState<Boolean> mutableState2) {
        super(1, Intrinsics.Kotlin.class, "toggle", "SmsLoginSettingsScreen$toggle(Landroidx/compose/runtime/MutableState;Lcom/wangzan101/mika/cap/phone/sms/SmsLoginRuntime;Landroidx/compose/runtime/MutableState;Z)V", 0);
        this.$disclosure$delegate = mutableState;
        this.$runtime = smsLoginRuntime;
        this.$error$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$toggle(this.$disclosure$delegate, this.$runtime, this.$error$delegate, z);
    }
}
