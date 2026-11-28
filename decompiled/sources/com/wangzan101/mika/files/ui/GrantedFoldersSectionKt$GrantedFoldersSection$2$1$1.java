package com.wangzan101.mika.files.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.cap.sandbox.GrantedFolderFiles;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: GrantedFoldersSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class GrantedFoldersSectionKt$GrantedFoldersSection$2$1$1 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $error$delegate;
    final /* synthetic */ GrantedFolderFiles $folders;
    final /* synthetic */ GrantedFolderFiles.Grant $grant;
    final /* synthetic */ MutableState<List<GrantedFolderFiles.Grant>> $grants$delegate;
    final /* synthetic */ Mutex $refreshLock;
    final /* synthetic */ CoroutineScope $scope;

    GrantedFoldersSectionKt$GrantedFoldersSection$2$1$1(CoroutineScope coroutineScope, Mutex mutex, GrantedFolderFiles grantedFolderFiles, GrantedFolderFiles.Grant grant, MutableState<Boolean> mutableState, MutableState<List<GrantedFolderFiles.Grant>> mutableState2, MutableState<Boolean> mutableState3) {
        this.$scope = coroutineScope;
        this.$refreshLock = mutex;
        this.$folders = grantedFolderFiles;
        this.$grant = grant;
        this.$busy$delegate = mutableState;
        this.$grants$delegate = mutableState2;
        this.$error$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(final GrantedFolderFiles grantedFolderFiles, final GrantedFolderFiles.Grant grant, CoroutineScope coroutineScope, Mutex mutex, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        GrantedFoldersSectionKt.GrantedFoldersSection$refresh(coroutineScope, mutex, mutableState, grantedFolderFiles, mutableState2, mutableState3, new Function0() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$2$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GrantedFoldersSectionKt$GrantedFoldersSection$2$1$1.invoke$lambda$2$lambda$1$lambda$0(grantedFolderFiles, grant);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(GrantedFolderFiles grantedFolderFiles, GrantedFolderFiles.Grant grant) {
        grantedFolderFiles.revoke(grant.getUri());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1893550441, i, -1, "com.wangzan101.mika.files.ui.GrantedFoldersSection.<anonymous>.<anonymous>.<anonymous> (GrantedFoldersSection.kt:73)");
        }
        boolean z = !GrantedFoldersSectionKt.GrantedFoldersSection$lambda$6(this.$busy$delegate);
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$refreshLock) | composer.changedInstance(this.$folders) | composer.changedInstance(this.$grant);
        final GrantedFolderFiles grantedFolderFiles = this.$folders;
        final GrantedFolderFiles.Grant grant = this.$grant;
        final CoroutineScope coroutineScope = this.$scope;
        final Mutex mutex = this.$refreshLock;
        final MutableState<Boolean> mutableState = this.$busy$delegate;
        final MutableState<List<GrantedFolderFiles.Grant>> mutableState2 = this.$grants$delegate;
        final MutableState<Boolean> mutableState3 = this.$error$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.files.ui.GrantedFoldersSectionKt$GrantedFoldersSection$2$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GrantedFoldersSectionKt$GrantedFoldersSection$2$1$1.invoke$lambda$2$lambda$1(grantedFolderFiles, grant, coroutineScope, mutex, mutableState, mutableState2, mutableState3);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, z, null, null, null, null, null, null, ComposableSingletons$GrantedFoldersSectionKt.INSTANCE.getLambda$1427316518$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
