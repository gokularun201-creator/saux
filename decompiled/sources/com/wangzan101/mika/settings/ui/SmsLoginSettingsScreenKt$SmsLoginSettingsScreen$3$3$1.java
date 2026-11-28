package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.cap.phone.sms.SmsLoginRuntime;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$3$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $editing$delegate;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ SmsLoginProfile $p;
    final /* synthetic */ SmsLoginRuntime $runtime;
    final /* synthetic */ MutableState<SmsLoginProfile> $selected$delegate;

    SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$3$1(SmsLoginProfile smsLoginProfile, SmsLoginRuntime smsLoginRuntime, MutableState<SmsLoginProfile> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
        this.$p = smsLoginProfile;
        this.$runtime = smsLoginRuntime;
        this.$selected$delegate = mutableState;
        this.$editing$delegate = mutableState2;
        this.$error$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(SmsLoginProfile smsLoginProfile, MutableState mutableState, MutableState mutableState2) {
        SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$17(mutableState, smsLoginProfile);
        SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$14(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(ColumnScope columnScope, SmsLoginRuntime smsLoginRuntime, SmsLoginProfile smsLoginProfile, MutableState mutableState) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            smsLoginRuntime.getSettings().removeProfile(smsLoginProfile.getApp());
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$20(mutableState, Result.m9755isFailureimpl(objM9749constructorimpl));
        return Unit.INSTANCE;
    }

    public final void invoke(final ColumnScope GroupCard, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(GroupCard) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1428626172, i2, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SmsLoginSettingsScreen.kt:72)");
        }
        ImageVector shield = MikaIcons.INSTANCE.getShield();
        String app = this.$p.getApp();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$p);
        final SmsLoginProfile smsLoginProfile = this.$p;
        final MutableState<SmsLoginProfile> mutableState = this.$selected$delegate;
        final MutableState<Boolean> mutableState2 = this.$editing$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$3$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$3$1.invoke$lambda$1$lambda$0(smsLoginProfile, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(shield, app, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.getLambda$668906627$app_release(), composer, 3078, 3072, 7668);
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance2 = ((i2 & 14) == 4) | composer.changedInstance(this.$runtime) | composer.changedInstance(this.$p);
        final SmsLoginRuntime smsLoginRuntime = this.$runtime;
        final SmsLoginProfile smsLoginProfile2 = this.$p;
        final MutableState<Boolean> mutableState3 = this.$error$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$3$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$3$1.invoke$lambda$4$lambda$3(GroupCard, smsLoginRuntime, smsLoginProfile2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.m8515getLambda$205555135$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
