package com.wangzan101.mika.files.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class FileLibraryScreenKt$FileLibraryScreen$14$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<LibraryBatchResult> $batchResult$delegate;
    final /* synthetic */ MutableState<List<String>> $selectedList$delegate;
    final /* synthetic */ MutableState<Boolean> $selecting$delegate;

    FileLibraryScreenKt$FileLibraryScreen$14$3(MutableState<List<String>> mutableState, MutableState<Boolean> mutableState2, MutableState<LibraryBatchResult> mutableState3) {
        this.$selectedList$delegate = mutableState;
        this.$selecting$delegate = mutableState2;
        this.$batchResult$delegate = mutableState3;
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
            ComposerKt.traceEventStart(-667491899, i, -1, "com.wangzan101.mika.files.ui.FileLibraryScreen.<anonymous>.<anonymous> (FileLibraryScreen.kt:618)");
        }
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(this.$selectedList$delegate) | composer.changed(this.$selecting$delegate);
        final MutableState<LibraryBatchResult> mutableState = this.$batchResult$delegate;
        final MutableState<List<String>> mutableState2 = this.$selectedList$delegate;
        final MutableState<Boolean> mutableState3 = this.$selecting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$14$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileLibraryScreenKt$FileLibraryScreen$14$3.invoke$lambda$1$lambda$0(mutableState, mutableState2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "file-library-batch-continue"), false, null, null, null, null, null, null, ComposableSingletons$FileLibraryScreenKt.INSTANCE.getLambda$2067588328$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        mutableState.setValue(null);
        FileLibraryScreenKt.FileLibraryScreen$lambda$85(mutableState2, CollectionsKt.emptyList());
        FileLibraryScreenKt.FileLibraryScreen$lambda$81(mutableState3, true);
        return Unit.INSTANCE;
    }
}
