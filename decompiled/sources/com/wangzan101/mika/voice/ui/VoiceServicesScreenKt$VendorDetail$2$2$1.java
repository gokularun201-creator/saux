package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class VoiceServicesScreenKt$VendorDetail$2$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<VoiceCapability> $adding$delegate;
    final /* synthetic */ List<VoiceModel> $all;
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ VoiceCapability $cap;
    final /* synthetic */ List<VoiceModel> $known;
    final /* synthetic */ Function1<VoiceModelRef, Unit> $onTest;
    final /* synthetic */ SnapshotStateMap<VoiceCapability, Boolean> $open;
    final /* synthetic */ List<VoiceModel> $others;
    final /* synthetic */ VoiceCatalogSnapshot $snapshot;
    final /* synthetic */ Set<VoiceCapability> $templated;
    final /* synthetic */ VoiceModelEnvironment $voiceModels;

    /* JADX WARN: Multi-variable type inference failed */
    VoiceServicesScreenKt$VendorDetail$2$2$1(List<VoiceModel> list, List<VoiceModel> list2, SnapshotStateMap<VoiceCapability, Boolean> snapshotStateMap, VoiceCapability voiceCapability, Set<? extends VoiceCapability> set, List<VoiceModel> list3, MikaColors mikaColors, MutableState<VoiceCapability> mutableState, VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceModelEnvironment voiceModelEnvironment, Function1<? super VoiceModelRef, Unit> function1) {
        this.$known = list;
        this.$others = list2;
        this.$open = snapshotStateMap;
        this.$cap = voiceCapability;
        this.$templated = set;
        this.$all = list3;
        this.$c = mikaColors;
        this.$adding$delegate = mutableState;
        this.$snapshot = voiceCatalogSnapshot;
        this.$voiceModels = voiceModelEnvironment;
        this.$onTest = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(SnapshotStateMap snapshotStateMap, VoiceCapability voiceCapability, boolean z) {
        snapshotStateMap.put(voiceCapability, Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1879955155, i, -1, "com.wangzan101.mika.voice.ui.VendorDetail.<anonymous>.<anonymous>.<anonymous> (VoiceServicesScreen.kt:305)");
        }
        composer.startReplaceGroup(1544328533);
        List<VoiceModel> list = this.$known;
        VoiceCatalogSnapshot voiceCatalogSnapshot = this.$snapshot;
        VoiceCapability voiceCapability = this.$cap;
        VoiceModelEnvironment voiceModelEnvironment = this.$voiceModels;
        Function1<VoiceModelRef, Unit> function1 = this.$onTest;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            VoiceServicesScreenKt.VendorModelRow(voiceCatalogSnapshot, (VoiceModel) obj, voiceCapability, i2 == 0, voiceModelEnvironment, function1, composer, 0);
            i2 = i3;
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(1544332978);
        if (this.$others.isEmpty()) {
            str = "toLowerCase(...)";
        } else {
            final boolean zAreEqual = Intrinsics.areEqual((Object) this.$open.get(this.$cap), (Object) true);
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_other_models, new Object[]{Integer.valueOf(this.$others.size())}, composer, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_other_models_sub, composer, 0);
            boolean zIsEmpty = this.$known.isEmpty();
            Modifier.Companion companion = Modifier.INSTANCE;
            String lowerCase = this.$cap.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Modifier modifierTestTag = TestTagKt.testTag(companion, "vendor-others-" + lowerCase);
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(this.$open) | composer.changed(this.$cap.ordinal()) | composer.changed(zAreEqual);
            final SnapshotStateMap<VoiceCapability, Boolean> snapshotStateMap = this.$open;
            final VoiceCapability voiceCapability2 = this.$cap;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorDetail$2$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt$VendorDetail$2$2$1.invoke$lambda$2$lambda$1(snapshotStateMap, voiceCapability2, zAreEqual);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final MikaColors mikaColors = this.$c;
            str = "toLowerCase(...)";
            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, zIsEmpty, 0L, null, null, null, 0L, (Function0) objRememberedValue, modifierTestTag, 0, strStringResource2, ComposableLambdaKt.rememberComposableLambda(225511495, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorDetail$2$2$1.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i4) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(225511495, i4, -1, "com.wangzan101.mika.voice.ui.VendorDetail.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceServicesScreen.kt:312)");
                    }
                    IconKt.m1832Iconww6aTOc(zAreEqual ? MikaIcons.INSTANCE.getUp() : MikaIcons.INSTANCE.getDown(), (String) null, (Modifier) null, mikaColors.getInk3(), composer2, 48, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 6, 3072, 2548);
            if (zAreEqual) {
                List<VoiceModel> list2 = this.$others;
                VoiceCatalogSnapshot voiceCatalogSnapshot2 = this.$snapshot;
                VoiceCapability voiceCapability3 = this.$cap;
                VoiceModelEnvironment voiceModelEnvironment2 = this.$voiceModels;
                Function1<VoiceModelRef, Unit> function2 = this.$onTest;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    VoiceServicesScreenKt.VendorModelRow(voiceCatalogSnapshot2, (VoiceModel) it.next(), voiceCapability3, false, voiceModelEnvironment2, function2, composer, 3072);
                }
            }
        }
        composer.endReplaceGroup();
        if (this.$templated.contains(this.$cap)) {
            ImageVector plus = MikaIcons.INSTANCE.getPlus();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_add_model_id, composer, 0);
            boolean zIsEmpty2 = this.$all.isEmpty();
            long accent = this.$c.getAccent();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(this.$adding$delegate) | composer.changed(this.$cap.ordinal());
            final VoiceCapability voiceCapability4 = this.$cap;
            final MutableState<VoiceCapability> mutableState = this.$adding$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorDetail$2$2$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt$VendorDetail$2$2$1.invoke$lambda$5$lambda$4(voiceCapability4, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            String lowerCase2 = this.$cap.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, str);
            RowsKt.m9161ListRowkE2Emc(plus, strStringResource3, null, zIsEmpty2, accent, null, null, null, 0L, (Function0) objRememberedValue2, TestTagKt.testTag(companion2, "vendor-add-" + lowerCase2), 0, null, null, composer, 6, 0, 14820);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(VoiceCapability voiceCapability, MutableState mutableState) {
        mutableState.setValue(voiceCapability);
        return Unit.INSTANCE;
    }
}
