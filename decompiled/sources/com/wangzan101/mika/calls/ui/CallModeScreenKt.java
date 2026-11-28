package com.wangzan101.mika.calls.ui;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.model.CallEngine;
import com.wangzan101.mika.voice.model.SttSelection;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.ThinkModel;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceCatalogStore;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceSelections;
import com.wangzan101.mika.voice.model.VoiceVoices;
import com.wangzan101.mika.voice.ui.VoiceSetupKt;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallModeScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\u0010\t\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\u0010\u000e\u001a\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0000\u001aE\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0007¢\u0006\u0002\u0010\u0018\u001a\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH\u0000\u001a\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u001e\u001a)\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120!H\u0003¢\u0006\u0002\u0010\"\u001a7\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u000b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120!H\u0003¢\u0006\u0002\u0010'¨\u0006(²\u0006\n\u0010\u0005\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020,X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0004X\u008a\u008e\u0002"}, d2 = {"listenUnusableForCalls", "", "Lcom/wangzan101/mika/voice/model/VoiceSelections;", "callModeLine", "", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "engine", "Lcom/wangzan101/mika/voice/model/CallEngine;", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Lcom/wangzan101/mika/voice/model/CallEngine;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "thinkFallbackHint", "", "think", "Lcom/wangzan101/mika/voice/model/ThinkModel;", "(Lcom/wangzan101/mika/voice/model/ThinkModel;)Ljava/lang/Integer;", "silenceSeconds", "ms", "CallModeScreen", "", "onBack", "Lkotlin/Function0;", "onOpenStt", "onOpenTts", "onOpenRealtime", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "idleChoiceOf", "Lcom/wangzan101/mika/calls/ui/IdleChoice;", "minutes", "customIdleMinutes", "text", "(Ljava/lang/String;)Ljava/lang/Integer;", "IdleHangup", "onChange", "Lkotlin/Function1;", "(ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "CustomIdleDialog", "initial", "onDismiss", "onSave", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "voice", "Lcom/wangzan101/mika/settings/VoiceSettingsState;", "dragging", "", "editing"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallModeScreenKt {

    /* JADX INFO: compiled from: CallModeScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CallEngine.values().length];
            try {
                iArr[CallEngine.Standard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallEngine.Realtime.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ThinkModel.values().length];
            try {
                iArr2[ThinkModel.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ThinkModel.Main.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallModeScreen$lambda$4(Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        CallModeScreen(function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CustomIdleDialog$lambda$19(int i, Function0 function0, Function1 function1, int i2, Composer composer, int i3) {
        CustomIdleDialog(i, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdleHangup$lambda$14(int i, Function1 function1, int i2, Composer composer, int i3) {
        IdleHangup(i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean listenUnusableForCalls(VoiceSelections voiceSelections) {
        Intrinsics.checkNotNullParameter(voiceSelections, "<this>");
        SttSelection stt = voiceSelections.getStt();
        if (stt instanceof SttSelection.Model) {
            return Intrinsics.areEqual(((SttSelection.Model) stt).getRef(), SttSelectionController.INSTANCE.getSYSTEM_STT_REF());
        }
        return true;
    }

    public static final String callModeLine(VoiceCatalogSnapshot snapshot, CallEngine engine, Composer composer, int i) {
        String strStringResource;
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(engine, "engine");
        composer.startReplaceGroup(-487843456);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-487843456, i, -1, "com.wangzan101.mika.calls.ui.callModeLine (CallModeScreen.kt:62)");
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[engine.ordinal()];
        if (i2 == 1) {
            composer.startReplaceGroup(-666121322);
            strStringResource = StringResources_androidKt.stringResource(R.string.voice_call_mode_standard_line, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (i2 != 2) {
                composer.startReplaceGroup(-666122458);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-666118585);
            int i3 = R.string.voice_call_mode_realtime_line;
            String strNameOf = VoiceSetupKt.nameOf(snapshot, snapshot.getSelections().getRealtime(), composer, i & 14);
            composer.startReplaceGroup(-666116360);
            if (strNameOf == null) {
                strNameOf = StringResources_androidKt.stringResource(R.string.voice_hub_none, composer, 0);
            }
            composer.endReplaceGroup();
            strStringResource = StringResources_androidKt.stringResource(i3, new Object[]{strNameOf}, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final Integer thinkFallbackHint(ThinkModel think) {
        Intrinsics.checkNotNullParameter(think, "think");
        int i = WhenMappings.$EnumSwitchMapping$1[think.ordinal()];
        if (i == 1) {
            return Integer.valueOf(R.string.call_mode_think_light_note);
        }
        if (i == 2) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String silenceSeconds(int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void CallModeScreen(final Function0<Unit> onBack, final Function0<Unit> onOpenStt, final Function0<Unit> onOpenTts, final Function0<Unit> onOpenRealtime, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenStt, "onOpenStt");
        Intrinsics.checkNotNullParameter(onOpenTts, "onOpenTts");
        Intrinsics.checkNotNullParameter(onOpenRealtime, "onOpenRealtime");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2107608192);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenStt) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenTts) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onOpenRealtime) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2107608192, i3, -1, "com.wangzan101.mika.calls.ui.CallModeScreen (CallModeScreen.kt:83)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = VoiceModelEnvironment.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            VoiceCatalogStore catalog = ((VoiceModelEnvironment) objRememberedValue).getCatalog();
            State stateCollectAsState = SnapshotStateKt.collectAsState(catalog.getState(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = VoiceSettings.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(((VoiceSettings) objRememberedValue2).getState(), null, composerStartRestartGroup, 0, 1);
            VoiceSelections selections = CallModeScreen$lambda$1(stateCollectAsState).getSelections();
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(StringResources_androidKt.stringResource(R.string.voice_hub_call_mode, composerStartRestartGroup, 0), onBack, ComposableLambdaKt.rememberComposableLambda(-616430818, true, new AnonymousClass1(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), selections.getResolvedEngine(), selections, catalog, onOpenStt, onOpenTts, stateCollectAsState, stateCollectAsState2, onOpenRealtime), composer2, 54), composer2, ((i3 << 3) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallModeScreenKt.CallModeScreen$lambda$4(onBack, onOpenStt, onOpenTts, onOpenRealtime, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallModeScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ VoiceCatalogStore $catalog;
        final /* synthetic */ CallEngine $engine;
        final /* synthetic */ Function0<Unit> $onOpenRealtime;
        final /* synthetic */ Function0<Unit> $onOpenStt;
        final /* synthetic */ Function0<Unit> $onOpenTts;
        final /* synthetic */ VoiceSelections $s;
        final /* synthetic */ State<VoiceCatalogSnapshot> $snapshot$delegate;
        final /* synthetic */ State<VoiceSettingsState> $voice$delegate;

        AnonymousClass1(MikaColors mikaColors, CallEngine callEngine, VoiceSelections voiceSelections, VoiceCatalogStore voiceCatalogStore, Function0<Unit> function0, Function0<Unit> function1, State<VoiceCatalogSnapshot> state, State<VoiceSettingsState> state2, Function0<Unit> function2) {
            this.$c = mikaColors;
            this.$engine = callEngine;
            this.$s = voiceSelections;
            this.$catalog = voiceCatalogStore;
            this.$onOpenStt = function0;
            this.$onOpenTts = function1;
            this.$snapshot$delegate = state;
            this.$voice$delegate = state2;
            this.$onOpenRealtime = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CallModeScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C01451 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ VoiceCatalogStore $catalog;
            final /* synthetic */ CallEngine $engine;

            C01451(CallEngine callEngine, VoiceCatalogStore voiceCatalogStore) {
                this.$engine = callEngine;
                this.$catalog = voiceCatalogStore;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(VoiceCatalogStore voiceCatalogStore) {
                VoiceCatalogStore.setCallStyle$default(voiceCatalogStore, CallEngine.Standard, null, null, null, null, 30, null);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1383371215, i, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous>.<anonymous> (CallModeScreen.kt:95)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.call_mode_standard, composer, 0);
                boolean z = this.$engine == CallEngine.Standard;
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.call_mode_standard_sub, composer, 0);
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-mode-standard");
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$catalog);
                final VoiceCatalogStore voiceCatalogStore = this.$catalog;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallModeScreenKt.AnonymousClass1.C01451.invoke$lambda$1$lambda$0(voiceCatalogStore);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strStringResource, z, (Function0) objRememberedValue, null, true, false, null, null, modifierTestTag, strStringResource2, ComposableSingletons$CallModeScreenKt.INSTANCE.m6977getLambda$701866442$app_release(), composer, 100687872, 6, 232);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.call_mode_realtime, composer, 0);
                boolean z2 = this.$engine == CallEngine.Realtime;
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.call_mode_realtime_sub, composer, 0);
                Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "call-mode-realtime");
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance2 = composer.changedInstance(this.$catalog);
                final VoiceCatalogStore voiceCatalogStore2 = this.$catalog;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallModeScreenKt.AnonymousClass1.C01451.invoke$lambda$3$lambda$2(voiceCatalogStore2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strStringResource3, z2, (Function0) objRememberedValue2, null, false, false, null, null, modifierTestTag2, strStringResource4, null, composer, 100663296, 0, 1272);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(VoiceCatalogStore voiceCatalogStore) {
                VoiceCatalogStore.setCallStyle$default(voiceCatalogStore, CallEngine.Realtime, null, null, null, null, 30, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: CallModeScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MikaColors $c;
            final /* synthetic */ VoiceCatalogStore $catalog;
            final /* synthetic */ boolean $listenBad;
            final /* synthetic */ Function0<Unit> $onOpenStt;
            final /* synthetic */ Function0<Unit> $onOpenTts;
            final /* synthetic */ VoiceSelections $s;
            final /* synthetic */ State<VoiceCatalogSnapshot> $snapshot$delegate;
            final /* synthetic */ State<VoiceSettingsState> $voice$delegate;

            AnonymousClass2(VoiceSelections voiceSelections, boolean z, MikaColors mikaColors, Function0<Unit> function0, VoiceCatalogStore voiceCatalogStore, Function0<Unit> function1, State<VoiceCatalogSnapshot> state, State<VoiceSettingsState> state2) {
                this.$s = voiceSelections;
                this.$listenBad = z;
                this.$c = mikaColors;
                this.$onOpenStt = function0;
                this.$catalog = voiceCatalogStore;
                this.$onOpenTts = function1;
                this.$snapshot$delegate = state;
                this.$voice$delegate = state2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(VoiceCatalogStore voiceCatalogStore, int i) {
                VoiceCatalogStore.setCallStyle$default(voiceCatalogStore, null, i == 0 ? ThinkModel.Light : ThinkModel.Main, null, null, null, 29, null);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-792273972, i, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous>.<anonymous> (CallModeScreen.kt:112)");
                }
                ImageVector mic = MikaIcons.INSTANCE.getMic();
                String strStringResource = StringResources_androidKt.stringResource(R.string.call_mode_listen, composer, 0);
                SttSelection stt = this.$s.getStt();
                SttSelection.Model model = stt instanceof SttSelection.Model ? (SttSelection.Model) stt : null;
                composer.startReplaceGroup(-1166070645);
                String strNameOf = model == null ? null : VoiceSetupKt.nameOf(CallModeScreenKt.CallModeScreen$lambda$1(this.$snapshot$delegate), model.getRef(), composer, 0);
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1166071589);
                if (strNameOf == null) {
                    strNameOf = StringResources_androidKt.stringResource(R.string.voice_source_device, composer, 0);
                }
                String str = strNameOf;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1166065323);
                String strStringResource2 = this.$listenBad ? StringResources_androidKt.stringResource(R.string.call_mode_listen_device, composer, 0) : null;
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(mic, strStringResource, str, true, 0L, null, null, strStringResource2, this.$c.getWarn(), this.$onOpenStt, TestTagKt.testTag(Modifier.INSTANCE, "call-mode-listen"), 0, null, ComposableSingletons$CallModeScreenKt.INSTANCE.getLambda$1341428525$app_release(), composer, 3078, 3078, 6256);
                ImageVector spark = MikaIcons.INSTANCE.getSpark();
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.call_mode_think, composer, 0);
                Integer numThinkFallbackHint = CallModeScreenKt.thinkFallbackHint(this.$s.getThink());
                composer.startReplaceGroup(-1166053786);
                String strStringResource4 = numThinkFallbackHint != null ? StringResources_androidKt.stringResource(numThinkFallbackHint.intValue(), composer, 0) : null;
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(spark, strStringResource3, null, false, 0L, null, null, strStringResource4, 0L, null, null, 0, null, ComposableSingletons$CallModeScreenKt.INSTANCE.m6974getLambda$1317209962$app_release(), composer, 6, 3072, 8060);
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.call_mode_think_light, composer, 0), StringResources_androidKt.stringResource(R.string.call_mode_think_main, composer, 0)});
                int i2 = this.$s.getThink() == ThinkModel.Light ? 0 : 1;
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$catalog);
                final VoiceCatalogStore voiceCatalogStore = this.$catalog;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallModeScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2(voiceCatalogStore, ((Integer) obj).intValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                float f = 16;
                ControlsKt.SegmentedControl(listListOf, i2, (Function1) objRememberedValue, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), CollectionsKt.listOf((Object[]) new String[]{"call-think-light", "call-think-main"}), composer, 27648, 0);
                String strNameOf2 = VoiceSetupKt.nameOf(CallModeScreenKt.CallModeScreen$lambda$1(this.$snapshot$delegate), this.$s.getTts(), composer, 0);
                composer.startReplaceGroup(-1166035795);
                if (strNameOf2 == null) {
                    strNameOf2 = StringResources_androidKt.stringResource(R.string.voice_hub_none, composer, 0);
                }
                composer.endReplaceGroup();
                ImageVector sound = MikaIcons.INSTANCE.getSound();
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.call_mode_speak, composer, 0);
                if (this.$s.getTts() != null && !StringsKt.isBlank(CallModeScreenKt.CallModeScreen$lambda$3(this.$voice$delegate).getVoice())) {
                    strNameOf2 = strNameOf2 + " · " + VoiceVoices.INSTANCE.label(CallModeScreenKt.CallModeScreen$lambda$3(this.$voice$delegate).getVoice());
                }
                Function0<Unit> function0 = this.$onOpenTts;
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-mode-speak");
                final VoiceSelections voiceSelections = this.$s;
                RowsKt.m9161ListRowkE2Emc(sound, strStringResource5, strNameOf2, false, 0L, null, null, null, 0L, function0, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(1373753461, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt.CallModeScreen.1.2.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1373753461, i3, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous>.<anonymous>.<anonymous> (CallModeScreen.kt:135)");
                        }
                        composer2.startReplaceGroup(1622116939);
                        if (voiceSelections.getTts() == null) {
                            ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_hub_setup, composer2, 0), PillTone.Warn, null, composer2, 48, 4);
                        }
                        composer2.endReplaceGroup();
                        RowsKt.RowChevron(composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3078, 6648);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: CallModeScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ VoiceCatalogStore $catalog;
            final /* synthetic */ VoiceSelections $s;

            AnonymousClass3(VoiceSelections voiceSelections, VoiceCatalogStore voiceCatalogStore) {
                this.$s = voiceSelections;
                this.$catalog = voiceCatalogStore;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            private static final float invoke$lambda$1(MutableFloatState mutableFloatState) {
                return mutableFloatState.getFloatValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$4$lambda$3(MutableFloatState mutableFloatState, float f) {
                mutableFloatState.setFloatValue(MathKt.roundToInt(f / 250.0f) * 250.0f);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6$lambda$5(VoiceCatalogStore voiceCatalogStore, MutableFloatState mutableFloatState) {
                VoiceCatalogStore.setCallStyle$default(voiceCatalogStore, null, null, Integer.valueOf(MathKt.roundToInt(invoke$lambda$1(mutableFloatState))), null, null, 27, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: CallModeScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
                final /* synthetic */ VoiceCatalogStore $catalog;
                final /* synthetic */ VoiceSelections $s;

                AnonymousClass2(VoiceSelections voiceSelections, VoiceCatalogStore voiceCatalogStore) {
                    this.$s = voiceSelections;
                    this.$catalog = voiceCatalogStore;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(VoiceCatalogStore voiceCatalogStore, boolean z) {
                    VoiceCatalogStore.setCallStyle$default(voiceCatalogStore, null, null, null, Boolean.valueOf(z), null, 23, null);
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-496193075, i, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous>.<anonymous>.<anonymous> (CallModeScreen.kt:155)");
                    }
                    boolean bargeIn = this.$s.getBargeIn();
                    composer.startReplaceGroup(5004770);
                    boolean zChangedInstance = composer.changedInstance(this.$catalog);
                    final VoiceCatalogStore voiceCatalogStore = this.$catalog;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$3$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CallModeScreenKt.AnonymousClass1.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(voiceCatalogStore, ((Boolean) obj).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    ControlsKt.MikaSwitch(bargeIn, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "call-barge-in"), false, composer, 384, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1456119683, i, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous>.<anonymous> (CallModeScreen.kt:142)");
                }
                int silenceMs = this.$s.getSilenceMs();
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(silenceMs);
                VoiceSelections voiceSelections = this.$s;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(voiceSelections.getSilenceMs());
                    composer.updateRememberedValue(objRememberedValue);
                }
                final MutableFloatState mutableFloatState = (MutableFloatState) objRememberedValue;
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.call_mode_silence, composer, 0), StringResources_androidKt.stringResource(R.string.call_mode_silence_sub, new Object[]{CallModeScreenKt.silenceSeconds(MathKt.roundToInt(invoke$lambda$1(mutableFloatState)))}, composer, 0), true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16368);
                Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), 0.0f, 2, null);
                final VoiceCatalogStore voiceCatalogStore = this.$catalog;
                ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM685paddingVpY3zN4$default);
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
                float fInvoke$lambda$1 = invoke$lambda$1(mutableFloatState);
                ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(500.0f, 4000.0f);
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-silence");
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(mutableFloatState);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallModeScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$7$lambda$4$lambda$3(mutableFloatState, ((Float) obj).floatValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(voiceCatalogStore) | composer.changed(mutableFloatState);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallModeScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5(voiceCatalogStore, mutableFloatState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                SliderKt.Slider(fInvoke$lambda$1, function1, modifierTestTag, false, closedFloatingPointRangeRangeTo, 0, (Function0) objRememberedValue3, null, null, composer, 384, 424);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.call_mode_barge, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, StringResources_androidKt.stringResource(R.string.call_mode_barge_sub, composer, 0), ComposableLambdaKt.rememberComposableLambda(-496193075, true, new AnonymousClass2(this.$s, this.$catalog), composer, 54), composer, 6, 3072, 4092);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(VoiceCatalogStore voiceCatalogStore, int i) {
            VoiceCatalogStore.setCallStyle$default(voiceCatalogStore, null, null, null, null, Integer.valueOf(i), 15, null);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            int i2;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-616430818, i, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous> (CallModeScreen.kt:93)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.call_mode_lead, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), this.$c.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1383371215, true, new C01451(this.$engine, this.$catalog), composer, 54), composer, 48, 1);
            if (this.$engine == CallEngine.Standard) {
                composer.startReplaceGroup(1190753797);
                boolean zListenUnusableForCalls = CallModeScreenKt.listenUnusableForCalls(this.$s);
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.call_mode_steps, composer, 0), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-792273972, true, new AnonymousClass2(this.$s, zListenUnusableForCalls, this.$c, this.$onOpenStt, this.$catalog, this.$onOpenTts, this.$snapshot$delegate, this.$voice$delegate), composer, 54), composer, 48, 1);
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.call_mode_rhythm, composer, 0), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1456119683, true, new AnonymousClass3(this.$s, this.$catalog), composer, 54), composer, 48, 1);
                composer.endReplaceGroup();
                i2 = 0;
            } else {
                composer.startReplaceGroup(1193917192);
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.call_mode_realtime_model, composer, 0), null, composer, 0, 2);
                final VoiceSelections voiceSelections = this.$s;
                final Function0<Unit> function0 = this.$onOpenRealtime;
                final State<VoiceCatalogSnapshot> state = this.$snapshot$delegate;
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2114442283, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt.CallModeScreen.1.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2114442283, i3, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous>.<anonymous> (CallModeScreen.kt:161)");
                        }
                        final String strNameOf = VoiceSetupKt.nameOf(CallModeScreenKt.CallModeScreen$lambda$1(state), voiceSelections.getRealtime(), composer2, 0);
                        ImageVector handset = MikaIcons.INSTANCE.getHandset();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.call_mode_realtime_model, composer2, 0);
                        composer2.startReplaceGroup(-459498076);
                        String strStringResource2 = strNameOf == null ? StringResources_androidKt.stringResource(R.string.voice_hub_none, composer2, 0) : strNameOf;
                        composer2.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(handset, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, function0, TestTagKt.testTag(Modifier.INSTANCE, "call-mode-realtime-model"), 0, null, ComposableLambdaKt.rememberComposableLambda(-96581770, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt.CallModeScreen.1.4.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-96581770, i4, -1, "com.wangzan101.mika.calls.ui.CallModeScreen.<anonymous>.<anonymous>.<anonymous> (CallModeScreen.kt:164)");
                                }
                                composer3.startReplaceGroup(1674200331);
                                if (strNameOf == null) {
                                    ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_hub_setup, composer3, 0), PillTone.Warn, null, composer3, 48, 4);
                                }
                                composer3.endReplaceGroup();
                                RowsKt.RowChevron(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3078, 3078, 6640);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 48, 1);
                i2 = 0;
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.call_mode_realtime_note, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
                composer.endReplaceGroup();
            }
            int idleMinutes = this.$s.getIdleMinutes();
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(this.$catalog);
            final VoiceCatalogStore voiceCatalogStore = this.$catalog;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CallModeScreen$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallModeScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(voiceCatalogStore, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            CallModeScreenKt.IdleHangup(idleMinutes, (Function1) objRememberedValue, composer, i2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final IdleChoice idleChoiceOf(int i) {
        if (i <= 0) {
            return IdleChoice.Never.INSTANCE;
        }
        return VoiceSelections.INSTANCE.getIDLE_PRESETS().contains(Integer.valueOf(i)) ? new IdleChoice.Preset(i) : new IdleChoice.Custom(i);
    }

    public static final Integer customIdleMinutes(String text) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(text, "text");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) text).toString());
        if (intOrNull == null || 1 > (iIntValue = intOrNull.intValue()) || iIntValue >= 121) {
            return null;
        }
        return intOrNull;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdleHangup(final int i, final Function1<? super Integer, Unit> function1, Composer composer, final int i2) {
        int i3;
        int minutes;
        Composer composerStartRestartGroup = composer.startRestartGroup(169627628);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(169627628, i4, -1, "com.wangzan101.mika.calls.ui.IdleHangup (CallModeScreen.kt:193)");
            }
            IdleChoice idleChoiceIdleChoiceOf = idleChoiceOf(i);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallModeScreenKt.IdleHangup$lambda$7$lambda$6();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.call_mode_idle, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1062360191, true, new C08761(idleChoiceIdleChoiceOf, mutableState, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.call_mode_idle_note, composerStartRestartGroup, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), 0L, composerStartRestartGroup, 48, 4);
            if (IdleHangup$lambda$8(mutableState)) {
                IdleChoice.Custom custom = idleChoiceIdleChoiceOf instanceof IdleChoice.Custom ? (IdleChoice.Custom) idleChoiceIdleChoiceOf : null;
                if (custom != null) {
                    minutes = custom.getMinutes();
                } else {
                    IdleChoice.Preset preset = idleChoiceIdleChoiceOf instanceof IdleChoice.Preset ? (IdleChoice.Preset) idleChoiceIdleChoiceOf : null;
                    minutes = preset != null ? preset.getMinutes() : 5;
                }
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged = composerStartRestartGroup.changed(mutableState);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallModeScreenKt.IdleHangup$lambda$11$lambda$10(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function0 function0 = (Function0) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                boolean zChanged2 = composerStartRestartGroup.changed(mutableState) | ((i4 & 112) == 32);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallModeScreenKt.IdleHangup$lambda$13$lambda$12(function1, mutableState, ((Integer) obj).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                CustomIdleDialog(minutes, function0, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallModeScreenKt.IdleHangup$lambda$14(i, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState IdleHangup$lambda$7$lambda$6() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean IdleHangup$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IdleHangup$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$IdleHangup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallModeScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08761 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ IdleChoice $choice;
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ Function1<Integer, Unit> $onChange;

        /* JADX WARN: Multi-variable type inference failed */
        C08761(IdleChoice idleChoice, MutableState<Boolean> mutableState, Function1<? super Integer, Unit> function1) {
            this.$choice = idleChoice;
            this.$editing$delegate = mutableState;
            this.$onChange = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, int i) {
            function1.invoke(Integer.valueOf(i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState) {
            CallModeScreenKt.IdleHangup$lambda$9(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Composer composer2 = composer;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1062360191, i, -1, "com.wangzan101.mika.calls.ui.IdleHangup.<anonymous> (CallModeScreen.kt:198)");
            }
            composer2.startReplaceGroup(-1274071350);
            List<Integer> idle_presets = VoiceSelections.INSTANCE.getIDLE_PRESETS();
            IdleChoice idleChoice = this.$choice;
            final Function1<Integer, Unit> function1 = this.$onChange;
            int i2 = 0;
            int i3 = 0;
            for (Object obj : idle_presets) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final int iIntValue = ((Number) obj).intValue();
                String strStringResource = StringResources_androidKt.stringResource(R.string.call_mode_idle_minutes, new Object[]{Integer.valueOf(iIntValue)}, composer2, i2);
                boolean zAreEqual = Intrinsics.areEqual(idleChoice, new IdleChoice.Preset(iIntValue));
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(function1) | composer2.changed(iIntValue);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$IdleHangup$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallModeScreenKt.C08761.invoke$lambda$2$lambda$1$lambda$0(function1, iIntValue);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                RowsKt.RadioRow(strStringResource, zAreEqual, function0, null, i3 == 0 ? 1 : i2, false, null, null, TestTagKt.testTag(Modifier.INSTANCE, "call-idle-" + iIntValue), null, null, composer, 0, 0, 1768);
                composer2 = composer2;
                i3 = i4;
                function1 = function1;
                idleChoice = idleChoice;
                i2 = 0;
            }
            Composer composer3 = composer2;
            composer.endReplaceGroup();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.call_mode_idle_custom, composer3, 0);
            boolean z = this.$choice instanceof IdleChoice.Custom;
            composer3.startReplaceGroup(5004770);
            boolean zChanged2 = composer3.changed(this.$editing$delegate);
            final MutableState<Boolean> mutableState = this.$editing$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$IdleHangup$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallModeScreenKt.C08761.invoke$lambda$4$lambda$3(mutableState);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue2);
            }
            Function0 function2 = (Function0) objRememberedValue2;
            composer.endReplaceGroup();
            IdleChoice idleChoice2 = this.$choice;
            IdleChoice.Custom custom = idleChoice2 instanceof IdleChoice.Custom ? (IdleChoice.Custom) idleChoice2 : null;
            composer3.startReplaceGroup(-1274055451);
            String strStringResource3 = custom == null ? null : StringResources_androidKt.stringResource(R.string.call_mode_idle_custom_sub, new Object[]{Integer.valueOf(custom.getMinutes())}, composer3, 0);
            composer.endReplaceGroup();
            RowsKt.RadioRow(strStringResource2, z, function2, strStringResource3, false, false, null, null, TestTagKt.testTag(Modifier.INSTANCE, "call-idle-custom"), null, ComposableSingletons$CallModeScreenKt.INSTANCE.m6975getLambda$140331260$app_release(), composer, 100663296, 6, 752);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.call_mode_idle_never, composer, 0);
            boolean zAreEqual2 = Intrinsics.areEqual(this.$choice, IdleChoice.Never.INSTANCE);
            composer.startReplaceGroup(5004770);
            boolean zChanged3 = composer.changed(this.$onChange);
            final Function1<Integer, Unit> function3 = this.$onChange;
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$IdleHangup$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallModeScreenKt.C08761.invoke$lambda$7$lambda$6(function3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            RowsKt.RadioRow(strStringResource4, zAreEqual2, (Function0) objRememberedValue3, null, false, false, null, null, TestTagKt.testTag(Modifier.INSTANCE, "call-idle-never"), null, null, composer, 100663296, 0, 1784);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(Function1 function1) {
            function1.invoke(0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdleHangup$lambda$11$lambda$10(MutableState mutableState) {
        IdleHangup$lambda$9(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IdleHangup$lambda$13$lambda$12(Function1 function1, MutableState mutableState, int i) {
        function1.invoke(Integer.valueOf(i));
        IdleHangup$lambda$9(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void CustomIdleDialog(final int i, final Function0<Unit> function0, final Function1<? super Integer, Unit> function1, Composer composer, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1767694764);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1767694764, i4, -1, "com.wangzan101.mika.calls.ui.CustomIdleDialog (CallModeScreen.kt:226)");
            }
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z = (i4 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallModeScreenKt.CustomIdleDialog$lambda$16$lambda$15(i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 0, 6);
            Integer numCustomIdleMinutes = customIdleMinutes(CustomIdleDialog$lambda$17(mutableState));
            DialogKt.MikaDialog(function0, null, ComposableSingletons$CallModeScreenKt.INSTANCE.getLambda$1823757181$app_release(), ComposableLambdaKt.rememberComposableLambda(-2040293314, true, new C08751(numCustomIdleMinutes, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1609376513, true, new AnonymousClass2(numCustomIdleMinutes, function1), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1178459712, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt.CustomIdleDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1178459712, i5, -1, "com.wangzan101.mika.calls.ui.CustomIdleDialog.<anonymous> (CallModeScreen.kt:247)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$CallModeScreenKt.INSTANCE.m6976getLambda$646347011$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i4 >> 3) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallModeScreenKt.CustomIdleDialog$lambda$19(i, function0, function1, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CustomIdleDialog$lambda$16$lambda$15(int i) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(i), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CustomIdleDialog$lambda$17(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$CustomIdleDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallModeScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C08751 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $text$delegate;
        final /* synthetic */ Integer $value;

        C08751(Integer num, MutableState<String> mutableState) {
            this.$value = num;
            this.$text$delegate = mutableState;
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
                ComposerKt.traceEventStart(-2040293314, i, -1, "com.wangzan101.mika.calls.ui.CustomIdleDialog.<anonymous> (CallModeScreen.kt:233)");
            }
            String strCustomIdleDialog$lambda$17 = CallModeScreenKt.CustomIdleDialog$lambda$17(this.$text$delegate);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-idle-custom-input");
            boolean z = CallModeScreenKt.CustomIdleDialog$lambda$17(this.$text$delegate).length() > 0 && this.$value == null;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6022getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$text$delegate);
            final MutableState<String> mutableState = this.$text$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CustomIdleDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallModeScreenKt.C08751.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCustomIdleDialog$lambda$17, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallModeScreenKt.INSTANCE.getLambda$831779285$app_release(), z, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 384, 12779904, 872440);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = it;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            CallModeScreenKt.CustomIdleDialog$lambda$18(mutableState, StringsKt.take(sb.toString(), 3));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallModeScreenKt$CustomIdleDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallModeScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<Integer, Unit> $onSave;
        final /* synthetic */ Integer $value;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Integer num, Function1<? super Integer, Unit> function1) {
            this.$value = num;
            this.$onSave = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Integer num, Function1 function1) {
            if (num != null) {
                function1.invoke(num);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1609376513, i, -1, "com.wangzan101.mika.calls.ui.CustomIdleDialog.<anonymous> (CallModeScreen.kt:243)");
            }
            boolean z = this.$value != null;
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-idle-custom-save");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$value) | composer.changed(this.$onSave);
            final Integer num = this.$value;
            final Function1<Integer, Unit> function1 = this.$onSave;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallModeScreenKt$CustomIdleDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallModeScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(num, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$CallModeScreenKt.INSTANCE.m6973getLambda$1077263812$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot CallModeScreen$lambda$1(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettingsState CallModeScreen$lambda$3(State<VoiceSettingsState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CustomIdleDialog$lambda$18(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
