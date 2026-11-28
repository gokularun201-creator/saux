package com.wangzan101.mika.about.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.about.UpdateMirror;
import com.wangzan101.mika.ui.components.ReorderableRowsState;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1 implements Function4<Boolean, Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<UpdateMirror> $deleting$delegate;
    final /* synthetic */ MutableState<UpdateMirror> $editing$delegate;
    final /* synthetic */ UpdateMirror $mirror;
    final /* synthetic */ ReorderableRowsState $reorder;

    UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1(UpdateMirror updateMirror, ReorderableRowsState reorderableRowsState, MutableState<UpdateMirror> mutableState, MutableState<UpdateMirror> mutableState2) {
        this.$mirror = updateMirror;
        this.$reorder = reorderableRowsState;
        this.$editing$delegate = mutableState;
        this.$deleting$delegate = mutableState2;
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
        if ((i2 & 147) == 146 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-888184410, i2, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateMirrorsScreen.kt:139)");
        }
        ImageVector link = MikaIcons.INSTANCE.getLink();
        String name = this.$mirror.getName();
        String prefix = this.$mirror.getPrefix();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$reorder) | composer.changed(this.$mirror);
        final ReorderableRowsState reorderableRowsState = this.$reorder;
        final UpdateMirror updateMirror = this.$mirror;
        final MutableState<UpdateMirror> mutableState = this.$editing$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1.invoke$lambda$1$lambda$0(reorderableRowsState, updateMirror, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(link, name, prefix, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1280937991, true, new AnonymousClass2(this.$reorder, this.$mirror, dragHandle, this.$deleting$delegate), composer, 54), composer, ((i2 << 9) & 7168) | 6, 3072, 7664);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<UpdateMirror> $deleting$delegate;
        final /* synthetic */ Function2<Composer, Integer, Unit> $dragHandle;
        final /* synthetic */ UpdateMirror $mirror;
        final /* synthetic */ ReorderableRowsState $reorder;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ReorderableRowsState reorderableRowsState, UpdateMirror updateMirror, Function2<? super Composer, ? super Integer, Unit> function2, MutableState<UpdateMirror> mutableState) {
            this.$reorder = reorderableRowsState;
            this.$mirror = updateMirror;
            this.$dragHandle = function2;
            this.$deleting$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ReorderableRowsState reorderableRowsState, UpdateMirror updateMirror, MutableState mutableState) {
            if (!reorderableRowsState.getBusy()) {
                mutableState.setValue(updateMirror);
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
                ComposerKt.traceEventStart(1280937991, i, -1, "com.wangzan101.mika.about.ui.UpdateMirrorsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UpdateMirrorsScreen.kt:143)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$reorder) | composer.changed(this.$mirror);
            final ReorderableRowsState reorderableRowsState = this.$reorder;
            final UpdateMirror updateMirror = this.$mirror;
            final MutableState<UpdateMirror> mutableState = this.$deleting$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UpdateMirrorsScreenKt$UpdateMirrorsScreen$4$3$1$1.AnonymousClass2.invoke$lambda$1$lambda$0(reorderableRowsState, updateMirror, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            UpdateMirrorsScreenKt.DeleteMirrorButton((Function0) objRememberedValue, composer, 0);
            this.$dragHandle.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ReorderableRowsState reorderableRowsState, UpdateMirror updateMirror, MutableState mutableState) {
        if (!reorderableRowsState.getBusy()) {
            mutableState.setValue(updateMirror);
        }
        return Unit.INSTANCE;
    }
}
