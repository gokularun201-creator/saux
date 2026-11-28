package com.wangzan101.mika.backup.ui;

import android.content.Context;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.MikaQuit;
import com.wangzan101.mika.backup.BackupManifest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BackupScreenKt$BackupScreen$5$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<BackupManifest> $importedManifest$delegate;

    BackupScreenKt$BackupScreen$5$3(Context context, MutableState<BackupManifest> mutableState) {
        this.$context = context;
        this.$importedManifest$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1079620952, i, -1, "com.wangzan101.mika.backup.ui.BackupScreen.<anonymous>.<anonymous> (BackupScreen.kt:220)");
        }
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$context);
        final Context context = this.$context;
        final MutableState<BackupManifest> mutableState = this.$importedManifest$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.backup.ui.BackupScreenKt$BackupScreen$5$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BackupScreenKt$BackupScreen$5$3.invoke$lambda$1$lambda$0(context, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$BackupScreenKt.INSTANCE.m6698getLambda$1142500443$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context context, MutableState mutableState) {
        mutableState.setValue(null);
        MikaQuit.INSTANCE.quit(context);
        return Unit.INSTANCE;
    }
}
