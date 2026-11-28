package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.ui.components.ReorderableRowsState;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1 implements Function4<Boolean, Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ MutableState<RecommendedTaskError> $deleteError$delegate;
    final /* synthetic */ MutableState<RecommendedTask> $deleting$delegate;
    final /* synthetic */ MutableState<RecommendedTask> $editing$delegate;
    final /* synthetic */ Function1<RecommendedTask, Unit> $onPick;
    final /* synthetic */ ReorderableRowsState $reorder;
    final /* synthetic */ RecommendedTask $task;

    /* JADX WARN: Multi-variable type inference failed */
    RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1(RecommendedTask recommendedTask, ReorderableRowsState reorderableRowsState, Function1<? super RecommendedTask, Unit> function1, MutableState<RecommendedTask> mutableState, MikaColors mikaColors, MutableState<RecommendedTaskError> mutableState2, MutableState<RecommendedTask> mutableState3) {
        this.$task = recommendedTask;
        this.$reorder = reorderableRowsState;
        this.$onPick = function1;
        this.$editing$delegate = mutableState;
        this.$c = mikaColors;
        this.$deleteError$delegate = mutableState2;
        this.$deleting$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Function2<? super Composer, ? super Integer, ? extends Unit> function2, Composer composer, Integer num) {
        invoke(bool.booleanValue(), (Function2<? super Composer, ? super Integer, Unit>) function2, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Function2<? super Composer, ? super Integer, Unit> dragHandle, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(dragHandle, "dragHandle");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composer.changedInstance(dragHandle) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-781546861, i3, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:120)");
        }
        String strPromptPreview = RecommendedTasksScreenKt.promptPreview(this.$task.getPrompt());
        ImageVector message = MikaIcons.INSTANCE.getMessage();
        String title = this.$task.getTitle();
        if (Intrinsics.areEqual(strPromptPreview, this.$task.getTitle())) {
            strPromptPreview = null;
        }
        String str = strPromptPreview;
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$reorder) | composer.changed(this.$onPick) | composer.changed(this.$task);
        final ReorderableRowsState reorderableRowsState = this.$reorder;
        final Function1<RecommendedTask, Unit> function1 = this.$onPick;
        final RecommendedTask recommendedTask = this.$task;
        final MutableState<RecommendedTask> mutableState = this.$editing$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1.invoke$lambda$2$lambda$1(reorderableRowsState, function1, recommendedTask, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(message, title, str, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-934986414, true, new AnonymousClass3(this.$onPick, this.$task, this.$reorder, dragHandle, this.$editing$delegate, this.$c, this.$deleteError$delegate, this.$deleting$delegate), composer, 54), composer, ((i3 << 9) & 7168) | 6, 3072, 7664);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(ReorderableRowsState reorderableRowsState, Function1 function1, RecommendedTask recommendedTask, MutableState mutableState) {
        if (!reorderableRowsState.getBusy()) {
            if (function1 != null) {
                function1.invoke(recommendedTask);
            } else {
                mutableState.setValue(recommendedTask);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: RecommendedTasksScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<RecommendedTaskError> $deleteError$delegate;
        final /* synthetic */ MutableState<RecommendedTask> $deleting$delegate;
        final /* synthetic */ Function2<Composer, Integer, Unit> $dragHandle;
        final /* synthetic */ MutableState<RecommendedTask> $editing$delegate;
        final /* synthetic */ Function1<RecommendedTask, Unit> $onPick;
        final /* synthetic */ ReorderableRowsState $reorder;
        final /* synthetic */ RecommendedTask $task;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super RecommendedTask, Unit> function1, RecommendedTask recommendedTask, ReorderableRowsState reorderableRowsState, Function2<? super Composer, ? super Integer, Unit> function2, MutableState<RecommendedTask> mutableState, MikaColors mikaColors, MutableState<RecommendedTaskError> mutableState2, MutableState<RecommendedTask> mutableState3) {
            this.$onPick = function1;
            this.$task = recommendedTask;
            this.$reorder = reorderableRowsState;
            this.$dragHandle = function2;
            this.$editing$delegate = mutableState;
            this.$c = mikaColors;
            this.$deleteError$delegate = mutableState2;
            this.$deleting$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(RecommendedTask recommendedTask, MutableState mutableState) {
            mutableState.setValue(recommendedTask);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(ReorderableRowsState reorderableRowsState, RecommendedTask recommendedTask, MutableState mutableState, MutableState mutableState2) {
            if (!reorderableRowsState.getBusy()) {
                mutableState.setValue(null);
                mutableState2.setValue(recommendedTask);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-934986414, i, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:127)");
            }
            composer.startReplaceGroup(-873777390);
            if (this.$onPick != null) {
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$task);
                final RecommendedTask recommendedTask = this.$task;
                final MutableState<RecommendedTask> mutableState = this.$editing$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1.AnonymousClass3.invoke$lambda$1$lambda$0(recommendedTask, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                boolean z = !this.$reorder.getBusy();
                final MikaColors mikaColors = this.$c;
                IconButtonKt.IconButton((Function0) objRememberedValue, null, z, null, null, ComposableLambdaKt.rememberComposableLambda(-404130726, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt.RecommendedTasksScreen.3.4.1.1.3.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i2) {
                        if ((i2 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-404130726, i2, -1, "com.wangzan101.mika.task.ui.RecommendedTasksScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecommendedTasksScreen.kt:130)");
                        }
                        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getEdit(), StringResources_androidKt.stringResource(R.string.recommendations_edit, composer2, 0), SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9239getIconD9Ej5fM()), mikaColors.getInk3(), composer2, 390, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$reorder) | composer.changed(this.$task);
            final ReorderableRowsState reorderableRowsState = this.$reorder;
            final RecommendedTask recommendedTask2 = this.$task;
            final MutableState<RecommendedTaskError> mutableState2 = this.$deleteError$delegate;
            final MutableState<RecommendedTask> mutableState3 = this.$deleting$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecommendedTasksScreenKt$RecommendedTasksScreen$3$4$1$1.AnonymousClass3.invoke$lambda$3$lambda$2(reorderableRowsState, recommendedTask2, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RecommendedTasksScreenKt.DeleteTaskButton((Function0) objRememberedValue2, composer, 0);
            if (this.$onPick == null) {
                this.$dragHandle.invoke(composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
