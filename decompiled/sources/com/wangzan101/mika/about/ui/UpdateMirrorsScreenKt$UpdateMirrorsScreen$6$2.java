package com.wangzan101.mika.about.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.about.UpdateMirror;
import com.wangzan101.mika.about.UpdateMirrorError;
import com.wangzan101.mika.about.UpdateMirrorStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<UpdateMirrorError> $actionError$delegate;
    final /* synthetic */ MutableState<UpdateMirror> $deleting$delegate;
    final /* synthetic */ UpdateMirror $mirror;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ UpdateMirrorStore $store;

    UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2(CoroutineScope coroutineScope, UpdateMirrorStore updateMirrorStore, UpdateMirror updateMirror, MutableState<UpdateMirror> mutableState, MutableState<UpdateMirrorError> mutableState2) {
        this.$scope = coroutineScope;
        this.$store = updateMirrorStore;
        this.$mirror = updateMirror;
        this.$deleting$delegate = mutableState;
        this.$actionError$delegate = mutableState2;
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
            ComposerKt.traceEventStart(-1204481609, i, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous>.<anonymous> (UpdateMirrorsScreen.kt:183)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store) | composer.changed(this.$mirror);
        final CoroutineScope coroutineScope = this.$scope;
        final UpdateMirrorStore updateMirrorStore = this.$store;
        final UpdateMirror updateMirror = this.$mirror;
        final MutableState<UpdateMirror> mutableState = this.$deleting$delegate;
        final MutableState<UpdateMirrorError> mutableState2 = this.$actionError$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2.invoke$lambda$1$lambda$0(coroutineScope, updateMirrorStore, updateMirror, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "mirror-delete"), false, null, null, null, null, null, null, ComposableSingletons$UpdateMirrorsScreenKt.INSTANCE.m6663getLambda$1983437350$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, UpdateMirrorStore updateMirrorStore, UpdateMirror updateMirror, MutableState mutableState, MutableState mutableState2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1(updateMirrorStore, updateMirror, mutableState, mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }
}
