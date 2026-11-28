package com.wangzan101.mika.files.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.settings.DeviceDirectory;
import com.wangzan101.mika.settings.DeviceDirectoryStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$3 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $authorizationInvalid$delegate;
    final /* synthetic */ DeviceDirectory $directory;
    final /* synthetic */ DeviceDirectoryStore $store;
    final /* synthetic */ MutableState<Boolean> $writeError$delegate;

    DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$3(DeviceDirectory deviceDirectory, DeviceDirectoryStore deviceDirectoryStore, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        this.$directory = deviceDirectory;
        this.$store = deviceDirectoryStore;
        this.$writeError$delegate = mutableState;
        this.$authorizationInvalid$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1822479921, i, -1, "com.wangzan101.mika.files.ui.DeviceDirectoriesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DeviceDirectoriesScreen.kt:89)");
        }
        boolean includeSubdirectories = this.$directory.getIncludeSubdirectories();
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$store) | composer.changed(this.$writeError$delegate) | composer.changed(this.$authorizationInvalid$delegate) | composer.changed(this.$directory);
        final DeviceDirectory deviceDirectory = this.$directory;
        final DeviceDirectoryStore deviceDirectoryStore = this.$store;
        final MutableState<Boolean> mutableState = this.$writeError$delegate;
        final MutableState<Boolean> mutableState2 = this.$authorizationInvalid$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.files.ui.DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$3$1$2$3.invoke$lambda$1$lambda$0(deviceDirectory, deviceDirectoryStore, mutableState, mutableState2, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(includeSubdirectories, (Function1) objRememberedValue, null, false, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(DeviceDirectory deviceDirectory, DeviceDirectoryStore deviceDirectoryStore, MutableState mutableState, MutableState mutableState2, boolean z) {
        DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$updateAuthorization(deviceDirectoryStore, mutableState, mutableState2, deviceDirectory, true, z);
        return Unit.INSTANCE;
    }
}
