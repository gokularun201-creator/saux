package com.wangzan101.mika.personal.ui;

import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ScreensScreenKt;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.personal.PersonalReplayFrame;
import com.wangzan101.mika.personal.PersonalRuntime;
import com.wangzan101.mika.ui.components.ActivitySizedDialogKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PersonalReplayDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u001a=\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001¢\u0006\u0002\u0010\f\u001a=\u0010\r\u001a\u00020\u00012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001¢\u0006\u0002\u0010\u0012\u001a\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0016²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\tX\u008a\u0084\u0002²\u0006\u0012\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\tX\u008a\u0084\u0002"}, d2 = {"PersonalReplayDialog", "", "runtime", "Lcom/wangzan101/mika/personal/PersonalRuntime;", TerminalActivity.EXTRA_CONVERSATION, "", "isLive", "", "initialFrame", "Landroid/graphics/Bitmap;", "onDismiss", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/personal/PersonalRuntime;Ljava/lang/String;ZLandroid/graphics/Bitmap;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PersonalPreviewPlayer", "frames", "", "Lcom/wangzan101/mika/personal/PersonalReplayFrame;", "liveFrame", "(Ljava/util/List;Landroid/graphics/Bitmap;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "replayTime", "ms", "", "app_release", "seekPosition", "playing", "recordedFrame"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PersonalReplayDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalPreviewPlayer$lambda$18(List list, Bitmap bitmap, boolean z, Function0 function0, int i, Composer composer, int i2) {
        PersonalPreviewPlayer(list, bitmap, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalReplayDialog$lambda$5(PersonalRuntime personalRuntime, String str, boolean z, Bitmap bitmap, Function0 function0, int i, Composer composer, int i2) {
        PersonalReplayDialog(personalRuntime, str, z, bitmap, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PersonalReplayDialog(final PersonalRuntime runtime, final String conversationId, final boolean z, final Bitmap bitmap, final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(1818855659);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(conversationId) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bitmap) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1818855659, i3, -1, "com.wangzan101.mika.personal.ui.PersonalReplayDialog (PersonalReplayDialog.kt:37)");
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i4 = i3 & 112;
            boolean zChanged = composerStartRestartGroup.changed(runtime) | (i4 == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = runtime.phonePreview$app_release(CollectionsKt.listOf(conversationId));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Flow flow = (Flow) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(z);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            int i5 = i3 & 896;
            boolean zChangedInstance = (i5 == 256) | composerStartRestartGroup.changedInstance(flow);
            PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1 personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1RememberedValue = new PersonalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1(z, flow, null);
                composerStartRestartGroup.updateRememberedValue(personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateProduceState = SnapshotStateKt.produceState(bitmap, flow, boolValueOf, (Function2) personalReplayDialogKt$PersonalReplayDialog$liveFrame$2$1RememberedValue, composerStartRestartGroup, ((i3 >> 9) & 14) | i5);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(runtime) | (i4 == 32) | (i5 == 256);
            PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1 personalReplayDialogKt$PersonalReplayDialog$frames$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || personalReplayDialogKt$PersonalReplayDialog$frames$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                personalReplayDialogKt$PersonalReplayDialog$frames$2$1RememberedValue = new PersonalReplayDialogKt$PersonalReplayDialog$frames$2$1(runtime, conversationId, z, null);
                composerStartRestartGroup.updateRememberedValue(personalReplayDialogKt$PersonalReplayDialog$frames$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i6 = i3 << 3;
            PersonalPreviewPlayer(PersonalReplayDialog$lambda$4(SnapshotStateKt.produceState(null, runtime, conversationId, boolValueOf2, (Function2) personalReplayDialogKt$PersonalReplayDialog$frames$2$1RememberedValue, composerStartRestartGroup, (i6 & 112) | 6 | (i6 & 896) | (i6 & 7168))), PersonalReplayDialog$lambda$2(stateProduceState), z, onDismiss, composerStartRestartGroup, i5 | ((i3 >> 3) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalReplayDialogKt.PersonalReplayDialog$lambda$5(runtime, conversationId, z, bitmap, onDismiss, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0165  */
    public static final void PersonalPreviewPlayer(final List<PersonalReplayFrame> list, final Bitmap bitmap, final boolean z, final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        File file;
        Object obj;
        PersonalReplayDialogKt$PersonalPreviewPlayer$recordedFrame$2$1 personalReplayDialogKt$PersonalPreviewPlayer$recordedFrame$2$1;
        Composer composer2;
        Bitmap bitmapPersonalPreviewPlayer$lambda$17;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2050792472);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(bitmap) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2050792472, i3, -1, "com.wangzan101.mika.personal.ui.PersonalPreviewPlayer (PersonalReplayDialog.kt:59)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            List<PersonalReplayFrame> listEmptyList = list == null ? CollectionsKt.emptyList() : list;
            PersonalReplayFrame personalReplayFrame = (PersonalReplayFrame) CollectionsKt.firstOrNull((List) listEmptyList);
            long atMs = personalReplayFrame != null ? personalReplayFrame.getAtMs() : 0L;
            PersonalReplayFrame personalReplayFrame2 = (PersonalReplayFrame) CollectionsKt.lastOrNull((List) listEmptyList);
            long atMs2 = personalReplayFrame2 != null ? personalReplayFrame2.getAtMs() - atMs : 0L;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Long lPersonalPreviewPlayer$lambda$8 = PersonalPreviewPlayer$lambda$8(mutableState);
            long jCoerceIn = lPersonalPreviewPlayer$lambda$8 != null ? RangesKt.coerceIn(lPersonalPreviewPlayer$lambda$8.longValue(), 0L, atMs2) : atMs2;
            Boolean boolValueOf = Boolean.valueOf(PersonalPreviewPlayer$lambda$11(mutableState2));
            Long lValueOf = Long.valueOf(atMs2);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged = composerStartRestartGroup.changed(atMs2);
            PersonalReplayDialogKt$PersonalPreviewPlayer$1$1 personalReplayDialogKt$PersonalPreviewPlayer$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || personalReplayDialogKt$PersonalPreviewPlayer$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                personalReplayDialogKt$PersonalPreviewPlayer$1$1RememberedValue = new PersonalReplayDialogKt$PersonalPreviewPlayer$1$1(atMs2, mutableState2, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(personalReplayDialogKt$PersonalPreviewPlayer$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, lValueOf, (Function2) personalReplayDialogKt$PersonalPreviewPlayer$1$1RememberedValue, composerStartRestartGroup, 0);
            Bitmap bitmap2 = (bitmap == null || bitmap.isRecycled()) ? null : bitmap;
            boolean z2 = z && PersonalPreviewPlayer$lambda$8(mutableState) == null && bitmap2 != null;
            if (z2) {
                file = null;
            } else {
                final Long lValueOf2 = Long.valueOf(atMs + jCoerceIn);
                int iBinarySearch = CollectionsKt.binarySearch(listEmptyList, 0, listEmptyList.size(), new Function1<PersonalReplayFrame, Integer>() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$$inlined$binarySearchBy$default$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Integer invoke(PersonalReplayFrame personalReplayFrame3) {
                        return Integer.valueOf(ComparisonsKt.compareValues(Long.valueOf(personalReplayFrame3.getAtMs()), lValueOf2));
                    }
                });
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 2;
                }
                PersonalReplayFrame personalReplayFrame3 = (PersonalReplayFrame) CollectionsKt.getOrNull(listEmptyList, iBinarySearch);
                if (personalReplayFrame3 != null) {
                    file = personalReplayFrame3.getFile();
                } else {
                    file = null;
                }
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(file);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                obj = null;
                personalReplayDialogKt$PersonalPreviewPlayer$recordedFrame$2$1 = new PersonalReplayDialogKt$PersonalPreviewPlayer$recordedFrame$2$1(file, null);
                composerStartRestartGroup.updateRememberedValue(personalReplayDialogKt$PersonalPreviewPlayer$recordedFrame$2$1);
            } else {
                personalReplayDialogKt$PersonalPreviewPlayer$recordedFrame$2$1 = objRememberedValue3;
                obj = null;
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ActivitySizedDialogKt.ActivitySizedDialog(onDismiss, false, ComposableLambdaKt.rememberComposableLambda(-1922478066, true, new AnonymousClass2(colors, atMs2, jCoerceIn, onDismiss, (z2 || (bitmapPersonalPreviewPlayer$lambda$17 = PersonalPreviewPlayer$lambda$17(SnapshotStateKt.produceState(obj, file, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) personalReplayDialogKt$PersonalPreviewPlayer$recordedFrame$2$1, composerStartRestartGroup, 6))) == null) ? bitmap2 : bitmapPersonalPreviewPlayer$lambda$17, z2, list, z, file, mutableState2, mutableState), composer2, 54), composer2, ((i3 >> 9) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$18(list, bitmap, z, onDismiss, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long PersonalPreviewPlayer$lambda$8(MutableState<Long> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PersonalPreviewPlayer$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PersonalPreviewPlayer$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$2, reason: invalid class name */
    /* JADX INFO: compiled from: PersonalReplayDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<Modifier, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ long $duration;
        final /* synthetic */ File $file;
        final /* synthetic */ List<PersonalReplayFrame> $frames;
        final /* synthetic */ Bitmap $image;
        final /* synthetic */ boolean $isLive;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<Boolean> $playing$delegate;
        final /* synthetic */ long $position;
        final /* synthetic */ MutableState<Long> $seekPosition$delegate;
        final /* synthetic */ boolean $showLive;

        AnonymousClass2(MikaColors mikaColors, long j, long j2, Function0<Unit> function0, Bitmap bitmap, boolean z, List<PersonalReplayFrame> list, boolean z2, File file, MutableState<Boolean> mutableState, MutableState<Long> mutableState2) {
            this.$c = mikaColors;
            this.$duration = j;
            this.$position = j2;
            this.$onDismiss = function0;
            this.$image = bitmap;
            this.$showLive = z;
            this.$frames = list;
            this.$isLive = z2;
            this.$file = file;
            this.$playing$delegate = mutableState;
            this.$seekPosition$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, Composer composer, Integer num) {
            invoke(modifier, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$3$lambda$2(long j, MutableState mutableState, MutableState mutableState2, float f) {
            PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$12(mutableState, false);
            PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$9(mutableState2, f >= ((float) j) ? null : Long.valueOf((long) f));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$5$lambda$4(long j, long j2, MutableState mutableState, MutableState mutableState2) {
            if (j >= j2) {
                PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$9(mutableState, 0L);
            }
            PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$12(mutableState2, !PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$11(mutableState2));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(MutableState mutableState, MutableState mutableState2) {
            PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$12(mutableState, false);
            PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$9(mutableState2, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Modifier safeArea, Composer composer, int i) {
            int i2;
            final MutableState<Long> mutableState;
            final MutableState<Boolean> mutableState2;
            final long j;
            final long j2;
            MutableState<Boolean> mutableState3;
            Intrinsics.checkNotNullParameter(safeArea, "safeArea");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(safeArea) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1922478066, i2, -1, "com.wangzan101.mika.personal.ui.PersonalPreviewPlayer.<anonymous> (PersonalReplayDialog.kt:91)");
            }
            float f = 12;
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m683padding3ABfNKs(BackgroundKt.m238backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), this.$c.getBg(), null, 2, null).then(safeArea), Dp.m6302constructorimpl(f)), "personal-replay-dialog");
            final long j3 = this.$duration;
            long j4 = this.$position;
            MikaColors mikaColors = this.$c;
            Function0<Unit> function0 = this.$onDismiss;
            Bitmap bitmap = this.$image;
            boolean z = this.$showLive;
            List<PersonalReplayFrame> list = this.$frames;
            boolean z2 = this.$isLive;
            File file = this.$file;
            MutableState<Boolean> mutableState4 = this.$playing$delegate;
            MutableState<Long> mutableState5 = this.$seekPosition$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_replay_title, composer, 0), (Modifier) null, mikaColors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getTitle(), composer, 0, 1572864, 65530);
            ControlsKt.BarIconButton(MikaIcons.INSTANCE.getClose(), StringResources_androidKt.stringResource(R.string.personal_replay_close, composer, 0), function0, false, false, false, composer, 6, 56);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierTestTag2 = TestTagKt.testTag(ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null)), "personal-preview-image");
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierTestTag2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (bitmap != null) {
                composer.startReplaceGroup(-213354998);
                ScreensScreenKt.ZoomableFrame(bitmap, StringResources_androidKt.stringResource(z ? R.string.personal_replay_live_screen : R.string.personal_replay_recorded_screen, composer, 0), SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 384, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-213151359);
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource((list == null || z2 || file != null) ? R.string.personal_replay_loading : R.string.personal_replay_empty, composer, 0), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65530);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            float f2 = j3 > 0 ? j4 : 1.0f;
            Modifier modifierTestTag3 = TestTagKt.testTag(Modifier.INSTANCE, "personal-preview-timeline");
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(j3, 1L));
            boolean z3 = j3 > 0;
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(j3);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState5;
                mutableState2 = mutableState4;
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalReplayDialogKt.AnonymousClass2.invoke$lambda$9$lambda$3$lambda$2(j3, mutableState2, mutableState, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            } else {
                mutableState = mutableState5;
                mutableState2 = mutableState4;
            }
            composer.endReplaceGroup();
            final MutableState<Long> mutableState6 = mutableState;
            final MutableState<Boolean> mutableState7 = mutableState2;
            SliderKt.Slider(f2, (Function1) objRememberedValue, modifierTestTag3, z3, closedFloatingPointRangeRangeTo, 0, null, null, null, composer, 384, 480);
            Modifier modifierM716heightInVpY3zN4$default = SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(48), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM716heightInVpY3zN4$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer);
            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            if (z2 && PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$8(mutableState6) == null) {
                composer.startReplaceGroup(-1082177381);
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_replay_live, composer, 0), PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, 2, null), mikaColors.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                composer.endReplaceGroup();
                mutableState3 = mutableState7;
                j = j4;
                j2 = j3;
            } else {
                composer.startReplaceGroup(-1081998015);
                boolean z4 = j3 > 0;
                composer.startReplaceGroup(-1224400529);
                j = j4;
                j2 = j3;
                boolean zChanged2 = composer.changed(j) | composer.changed(j2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalReplayDialogKt.AnonymousClass2.invoke$lambda$9$lambda$8$lambda$5$lambda$4(j, j2, mutableState6, mutableState7);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                mutableState3 = mutableState7;
                ButtonKt.TextButton((Function0) objRememberedValue2, null, z4, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-53015460, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$2$1$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer2, int i3) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-53015460, i3, -1, "com.wangzan101.mika.personal.ui.PersonalPreviewPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalReplayDialog.kt:122)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$11(mutableState7) ? R.string.personal_replay_pause : R.string.personal_replay_play, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, LZMA2Options.DICT_SIZE_MAX, 506);
                composer.endReplaceGroup();
            }
            TextKt.m2375Text4IGK_g(PersonalReplayDialogKt.replayTime(j) + LearnBuffer.LINE_BREAK + PersonalReplayDialogKt.replayTime(j2), (Modifier) null, mikaColors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
            composer.startReplaceGroup(-1281814746);
            if (z2 && PersonalReplayDialogKt.PersonalPreviewPlayer$lambda$8(mutableState6) != null) {
                composer.startReplaceGroup(-1633490746);
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    final MutableState<Boolean> mutableState8 = mutableState3;
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.personal.ui.PersonalReplayDialogKt$PersonalPreviewPlayer$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalReplayDialogKt.AnonymousClass2.invoke$lambda$9$lambda$8$lambda$7$lambda$6(mutableState8, mutableState6);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue3, null, false, null, null, null, null, null, null, ComposableSingletons$PersonalReplayDialogKt.INSTANCE.m8142getLambda$1897937554$app_release(), composer, 805306374, 510);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String replayTime(long j) {
        long j2 = j / ((long) 1000);
        long j3 = 60;
        return (j2 / j3) + ":" + StringsKt.padStart(String.valueOf(j2 % j3), 2, '0');
    }

    private static final Bitmap PersonalReplayDialog$lambda$2(State<Bitmap> state) {
        return state.getValue();
    }

    private static final List<PersonalReplayFrame> PersonalReplayDialog$lambda$4(State<? extends List<PersonalReplayFrame>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PersonalPreviewPlayer$lambda$9(MutableState<Long> mutableState, Long l) {
        mutableState.setValue(l);
    }

    private static final Bitmap PersonalPreviewPlayer$lambda$17(State<Bitmap> state) {
        return state.getValue();
    }
}
