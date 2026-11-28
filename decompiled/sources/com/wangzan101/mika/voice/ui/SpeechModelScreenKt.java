package com.wangzan101.mika.voice.ui;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.ui.models.ModelSetupCopy;
import com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt;
import com.wangzan101.mika.settings.ui.models.ModelSetupUi;
import com.wangzan101.mika.settings.ui.models.ModelSetupViewModel;
import com.wangzan101.mika.settings.ui.models.ModelsCopy;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaShapes;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.AsrLanguage;
import com.wangzan101.mika.voice.BailianProtocol;
import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.DoubaoCredentials;
import com.wangzan101.mika.voice.DoubaoProtocol;
import com.wangzan101.mika.voice.FunAsrProtocol;
import com.wangzan101.mika.voice.LiveAsrProtocol;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechOptions;
import com.wangzan101.mika.voice.SpeechSettings;
import com.wangzan101.mika.voice.SystemCapability;
import com.wangzan101.mika.voice.SystemSpeech;
import com.wangzan101.mika.voice.model.SttSelection;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: SpeechModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a;\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003¢\u0006\u0002\u0010\r\u001aS\u0010\u000e\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0015\u001a-\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0011H\u0002\u001a3\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010!¨\u0006\"²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u008e\u0002²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\u0016\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"SpeechModelScreen", "", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "onBack", "Lkotlin/Function0;", "onOpenServices", "(Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MigratedSpeechModelContent", "ui", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "actions", "Lcom/wangzan101/mika/voice/ui/SpeechPickActions;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Lcom/wangzan101/mika/voice/ui/SpeechPickActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SpeechModelContent", ProviderStore.PROBE_ID, "", "", "doubaoConfigured", "", "funAsrConfigured", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;Ljava/util/Map;Lcom/wangzan101/mika/voice/ui/SpeechPickActions;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/Composer;II)V", "LiveRows", "choice", "Lcom/wangzan101/mika/voice/SpeechChoice;", "doubao", "funAsr", "(Lcom/wangzan101/mika/voice/SpeechChoice;ZZLcom/wangzan101/mika/voice/ui/SpeechPickActions;Landroidx/compose/runtime/Composer;I)V", "planName", "", "resource", "DoubaoSetupPage", "configured", "(Lcom/wangzan101/mika/voice/SpeechChoice;ZLcom/wangzan101/mika/voice/ui/SpeechPickActions;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "doubaoOpen", "funAsrSaved", "Lcom/wangzan101/mika/voice/ui/FunAsrSaved;", "funAsrLast", "funAsrOpen", "liveProbe", "Lcom/wangzan101/mika/voice/ui/LiveProbeUi;", "legacy", "key", VoiceVendors.F_APP_ID, HelperHandoff.KEY_TOKEN, "failed"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SpeechModelScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DoubaoSetupPage$lambda$91(SpeechChoice speechChoice, boolean z, SpeechPickActions speechPickActions, Function0 function0, int i, Composer composer, int i2) {
        DoubaoSetupPage(speechChoice, z, speechPickActions, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LiveRows$lambda$72(SpeechChoice speechChoice, boolean z, boolean z2, SpeechPickActions speechPickActions, int i, Composer composer, int i2) {
        LiveRows(speechChoice, z, z2, speechPickActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MigratedSpeechModelContent$lambda$70(ModelSetupUi modelSetupUi, SpeechPickActions speechPickActions, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        MigratedSpeechModelContent(modelSetupUi, speechPickActions, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelContent$lambda$71(ModelSetupUi modelSetupUi, Map map, SpeechPickActions speechPickActions, Function0 function0, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        SpeechModelContent(modelSetupUi, map, speechPickActions, function0, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$68(ProviderStore providerStore, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        SpeechModelScreen(providerStore, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r17v5 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void SpeechModelScreen(final com.wangzan101.mika.settings.ProviderStore r45, final kotlin.jvm.functions.Function0<kotlin.Unit> r46, kotlin.jvm.functions.Function0<kotlin.Unit> r47, androidx.compose.runtime.Composer r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 1626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelScreen(com.wangzan101.mika.settings.ProviderStore, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final boolean SpeechModelScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SpeechModelScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SpeechModelScreen$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SpeechModelScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final FunAsrSaved SpeechModelScreen$funAsrSaved(SpeechSettings speechSettings) {
        if (speechSettings == null) {
            return new FunAsrSaved(null, null, null, null, null, null, 63, null);
        }
        String funAsrUrl = speechSettings.getFunAsrUrl();
        EnumEntries<BailianRegion> entries = BailianRegion.getEntries();
        ArrayList arrayList = new ArrayList();
        for (BailianRegion bailianRegion : entries) {
            if (speechSettings.hasBailianKey(bailianRegion)) {
                arrayList.add(bailianRegion);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        EnumEntries<BailianRegion> entries2 = BailianRegion.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries2, 10)), 16));
        for (BailianRegion bailianRegion2 : entries2) {
            linkedHashMap.put(bailianRegion2, speechSettings.bailianModel(bailianRegion2));
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        EnumEntries<BailianRegion> entries3 = BailianRegion.getEntries();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries3, 10)), 16));
        for (BailianRegion bailianRegion3 : entries3) {
            linkedHashMap3.put(bailianRegion3, speechSettings.bailianWorkspace(bailianRegion3));
        }
        LinkedHashMap linkedHashMap4 = linkedHashMap3;
        AsrLanguage funAsrLanguage = speechSettings.getFunAsrLanguage();
        EnumEntries<BailianRegion> entries4 = BailianRegion.getEntries();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries4, 10)), 16));
        for (BailianRegion bailianRegion4 : entries4) {
            linkedHashMap5.put(bailianRegion4, speechSettings.bailianLanguage(bailianRegion4));
        }
        return new FunAsrSaved(funAsrUrl, set, linkedHashMap2, linkedHashMap4, funAsrLanguage, linkedHashMap5);
    }

    private static final FunAsrSaved SpeechModelScreen$lambda$12(MutableState<FunAsrSaved> mutableState) {
        return mutableState.getValue();
    }

    private static final SpeechChoice SpeechModelScreen$lambda$15(MutableState<SpeechChoice> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SpeechModelScreen$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void SpeechModelScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final LiveProbeUi SpeechModelScreen$lambda$21(MutableState<LiveProbeUi> mutableState) {
        return mutableState.getValue();
    }

    private static final void SpeechModelScreen$probeThen(CoroutineScope coroutineScope, MutableState<LiveProbeUi> mutableState, LiveAsrProtocol liveAsrProtocol, String str, Map<String, String> map, Function0<Unit> function0) {
        if (SpeechModelScreen$lambda$21(mutableState).getTesting()) {
            return;
        }
        mutableState.setValue(new LiveProbeUi(true, null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SpeechModelScreenKt$SpeechModelScreen$probeThen$1(function0, liveAsrProtocol, str, map, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemCapability SpeechModelScreen$lambda$24$lambda$23(SpeechSettings speechSettings, Context context) {
        StateFlow<Boolean> systemSilent;
        boolean zBooleanValue = (speechSettings == null || (systemSilent = speechSettings.getSystemSilent()) == null) ? false : systemSilent.getValue().booleanValue();
        SystemSpeech systemSpeech = SystemSpeech.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return systemSpeech.capability(applicationContext, zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$29$lambda$28(ModelSetupViewModel modelSetupViewModel, Function0 function0, SpeechChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ModelSetupPickOpsKt.pickSpeech(modelSetupViewModel, it);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$31$lambda$30(ModelSetupViewModel modelSetupViewModel, VoiceModelRef it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ModelSetupPickOpsKt.pickSttModel$default(modelSetupViewModel, it, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$33$lambda$32(ModelSetupViewModel modelSetupViewModel, Function0 function0, String pid, String model) {
        Intrinsics.checkNotNullParameter(pid, "pid");
        Intrinsics.checkNotNullParameter(model, "model");
        ModelSetupPickOpsKt.pickSpeechModel(modelSetupViewModel, pid, model, function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$35$lambda$34(MutableState mutableState) {
        SpeechModelScreen$lambda$6(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$37$lambda$36(SpeechSettings speechSettings, ModelSetupViewModel modelSetupViewModel, MutableState mutableState, MutableState mutableState2, String key, String appId, String token, String resource) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (speechSettings != null) {
            speechSettings.saveDoubao$app_release(new DoubaoCredentials(key, appId, token), resource);
            SpeechModelScreen$lambda$3(mutableState, true);
            ModelSetupPickOpsKt.pickSpeech(modelSetupViewModel, new SpeechChoice.Doubao(resource));
            SpeechModelScreen$lambda$6(mutableState2, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$39$lambda$38(ModelSetupViewModel modelSetupViewModel, MutableState mutableState, String resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        ModelSetupPickOpsKt.pickSpeech(modelSetupViewModel, new SpeechChoice.Doubao(resource));
        SpeechModelScreen$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$42$lambda$41(SpeechSettings speechSettings, MutableState mutableState, ModelSetupViewModel modelSetupViewModel, MutableState mutableState2) {
        if (speechSettings != null) {
            speechSettings.clearDoubao();
        }
        SpeechModelScreen$lambda$3(mutableState, false);
        if (speechSettings != null) {
            ModelSetupPickOpsKt.pickSpeech(modelSetupViewModel, speechSettings.getChoice().getValue());
        }
        SpeechModelScreen$lambda$6(mutableState2, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$44$lambda$43(MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(new LiveProbeUi(false, null, 3, null));
        SpeechModelScreen$lambda$19(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$46$lambda$45(SpeechSettings speechSettings, ModelSetupViewModel modelSetupViewModel, MutableState mutableState, MutableState mutableState2) {
        SpeechChoice lastLive = speechSettings != null ? speechSettings.getLastLive() : null;
        if (lastLive instanceof SpeechChoice.FunAsr) {
            SpeechChoice.FunAsr funAsr = (SpeechChoice.FunAsr) lastLive;
            speechSettings.saveFunAsr(funAsr.getUrl(), funAsr.getLanguage());
            ModelSetupPickOpsKt.pickSpeech(modelSetupViewModel, speechSettings.getChoice().getValue());
        } else if (lastLive instanceof SpeechChoice.Bailian) {
            speechSettings.saveBailian$app_release("", (SpeechChoice.Bailian) lastLive);
            ModelSetupPickOpsKt.pickSpeech(modelSetupViewModel, speechSettings.getChoice().getValue());
        } else {
            mutableState.setValue(new LiveProbeUi(false, null, 3, null));
            SpeechModelScreen$lambda$19(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    private static final void SpeechModelScreen$funAsrDone(SpeechSettings speechSettings, MutableState<FunAsrSaved> mutableState, MutableState<SpeechChoice> mutableState2, ModelSetupViewModel modelSetupViewModel) {
        mutableState.setValue(SpeechModelScreen$funAsrSaved(speechSettings));
        mutableState2.setValue(speechSettings != null ? speechSettings.getLastLive() : null);
        if (speechSettings != null) {
            ModelSetupPickOpsKt.pickSpeech(modelSetupViewModel, speechSettings.getChoice().getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$49$lambda$48(MutableState mutableState) {
        SpeechModelScreen$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$51$lambda$50(MutableState mutableState) {
        SpeechModelScreen$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$53$lambda$52(MutableState mutableState) {
        SpeechModelScreen$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$56$lambda$55(MutableState mutableState) {
        if (!SpeechModelScreen$lambda$21(mutableState).getTesting()) {
            mutableState.setValue(new LiveProbeUi(false, null, 3, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$59$lambda$58(final SpeechSettings speechSettings, final MutableState mutableState, final MutableState mutableState2, final ModelSetupViewModel modelSetupViewModel, final MutableState mutableState3, CoroutineScope coroutineScope, MutableState mutableState4, final String url, final AsrLanguage language) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(language, "language");
        SpeechModelScreen$probeThen(coroutineScope, mutableState4, new FunAsrProtocol(language), url, MapsKt.emptyMap(), new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SpeechModelScreenKt.SpeechModelScreen$lambda$59$lambda$58$lambda$57(speechSettings, url, language, mutableState, mutableState2, modelSetupViewModel, mutableState3);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$59$lambda$58$lambda$57(SpeechSettings speechSettings, String str, AsrLanguage asrLanguage, MutableState mutableState, MutableState mutableState2, ModelSetupViewModel modelSetupViewModel, MutableState mutableState3) {
        if (speechSettings != null) {
            speechSettings.saveFunAsr(str, asrLanguage);
            SpeechModelScreen$funAsrDone(speechSettings, mutableState, mutableState2, modelSetupViewModel);
            SpeechModelScreen$lambda$19(mutableState3, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$63$lambda$62(final SpeechSettings speechSettings, MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final ModelSetupViewModel modelSetupViewModel, final MutableState mutableState4, CoroutineScope coroutineScope, final BailianInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String key = input.getKey();
        if (StringsKt.isBlank(key)) {
            key = speechSettings != null ? speechSettings.bailianKey$app_release(input.getRegion()) : null;
            if (key == null) {
                key = "";
            }
        }
        String str = key;
        if (!StringsKt.isBlank(str)) {
            SpeechModelScreen$probeThen(coroutineScope, mutableState, new BailianProtocol(input.getModel(), input.getLanguage()), input.getRegion().endpoint(input.getWorkspace()), MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + str)), new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SpeechModelScreenKt.SpeechModelScreen$lambda$63$lambda$62$lambda$61(speechSettings, input, mutableState2, mutableState3, modelSetupViewModel, mutableState4);
                }
            });
        } else {
            mutableState.setValue(new LiveProbeUi(false, UiTextKt.tr(R.string.speech_live_auth, new Object[0]), 1, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$63$lambda$62$lambda$61(SpeechSettings speechSettings, BailianInput bailianInput, MutableState mutableState, MutableState mutableState2, ModelSetupViewModel modelSetupViewModel, MutableState mutableState3) {
        if (speechSettings != null) {
            speechSettings.saveBailian$app_release(bailianInput.getKey(), new SpeechChoice.Bailian(bailianInput.getModel(), bailianInput.getRegion(), bailianInput.getWorkspace(), bailianInput.getLanguage()));
            SpeechModelScreen$funAsrDone(speechSettings, mutableState, mutableState2, modelSetupViewModel);
            SpeechModelScreen$lambda$19(mutableState3, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$65$lambda$64(SpeechSettings speechSettings, MutableState mutableState, MutableState mutableState2, ModelSetupViewModel modelSetupViewModel, BailianRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        if (speechSettings != null) {
            speechSettings.clearBailian(region);
        }
        SpeechModelScreen$funAsrDone(speechSettings, mutableState, mutableState2, modelSetupViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechModelScreen$lambda$67$lambda$66(MutableState mutableState) {
        SpeechModelScreen$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final void MigratedSpeechModelContent(final ModelSetupUi modelSetupUi, final SpeechPickActions speechPickActions, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-904948769);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(modelSetupUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(speechPickActions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-904948769, i2, -1, "com.wangzan101.mika.voice.ui.MigratedSpeechModelContent (SpeechModelScreen.kt:225)");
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
            VoiceCatalogViewModel voiceCatalogViewModelRememberVoiceCatalogViewModel = VoiceSetupKt.rememberVoiceCatalogViewModel((VoiceModelEnvironment) objRememberedValue, composerStartRestartGroup, 0);
            VoiceCatalogSnapshot sttCatalog = modelSetupUi.getSttCatalog();
            if (sttCatalog == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            SystemCapability systemSpeech = modelSetupUi.getSystemSpeech();
            SttSelection stt = sttCatalog.getSelections().getStt();
            ModelsScreenKt.Page(UiTextKt.tr(R.string.voice_hub_stt, new Object[0]), function0, ComposableLambdaKt.rememberComposableLambda(-2079016451, true, new C18191(MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6), sttCatalog, modelSetupUi, stt, voiceCatalogViewModelRememberVoiceCatalogViewModel, speechPickActions, function1, systemSpeech, systemSpeech.getUsable() && (Intrinsics.areEqual(stt, new SttSelection.Model(SttSelectionController.INSTANCE.getSYSTEM_STT_REF())) || Intrinsics.areEqual(stt, SttSelection.Auto.INSTANCE))), composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechModelScreenKt.MigratedSpeechModelContent$lambda$70(modelSetupUi, speechPickActions, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$MigratedSpeechModelContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SpeechModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18191 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ SpeechPickActions $actions;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ VoiceCatalogSnapshot $catalog;
        final /* synthetic */ Function0<Unit> $onOpenServices;
        final /* synthetic */ SttSelection $selection;
        final /* synthetic */ SystemCapability $system;
        final /* synthetic */ boolean $systemSelected;
        final /* synthetic */ ModelSetupUi $ui;
        final /* synthetic */ VoiceCatalogViewModel $voiceVm;

        C18191(MikaColors mikaColors, VoiceCatalogSnapshot voiceCatalogSnapshot, ModelSetupUi modelSetupUi, SttSelection sttSelection, VoiceCatalogViewModel voiceCatalogViewModel, SpeechPickActions speechPickActions, Function0<Unit> function0, SystemCapability systemCapability, boolean z) {
            this.$c = mikaColors;
            this.$catalog = voiceCatalogSnapshot;
            this.$ui = modelSetupUi;
            this.$selection = sttSelection;
            this.$voiceVm = voiceCatalogViewModel;
            this.$actions = speechPickActions;
            this.$onOpenServices = function0;
            this.$system = systemCapability;
            this.$systemSelected = z;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$MigratedSpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SpeechModelScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02941 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ SpeechPickActions $actions;
            final /* synthetic */ SttSelection $selection;
            final /* synthetic */ SystemCapability $system;
            final /* synthetic */ boolean $systemSelected;

            C02941(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SttSelection sttSelection) {
                this.$system = systemCapability;
                this.$systemSelected = z;
                this.$actions = speechPickActions;
                this.$selection = sttSelection;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                int i2;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071471792, i, -1, "com.wangzan101.mika.voice.ui.MigratedSpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:239)");
                }
                String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                boolean available = this.$system.getAvailable();
                if (!this.$system.getAvailable()) {
                    i2 = R.string.speech_system_none_note;
                } else if (this.$system.getResponsive()) {
                    i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                } else {
                    i2 = R.string.speech_system_silent_note;
                }
                String strTr2 = UiTextKt.tr(i2, new Object[0]);
                boolean z = this.$systemSelected;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$actions);
                final SpeechPickActions speechPickActions = this.$actions;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$MigratedSpeechModelContent$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SpeechModelScreenKt.C18191.C02941.invoke$lambda$1$lambda$0(speechPickActions);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                final SystemCapability systemCapability = this.$system;
                RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1569384213, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.MigratedSpeechModelContent.1.1.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                        Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1569384213, i3, -1, "com.wangzan101.mika.voice.ui.MigratedSpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:251)");
                        }
                        if (systemCapability.getUsable()) {
                            composer2.startReplaceGroup(644710088);
                            ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                            composer2.endReplaceGroup();
                        } else if (systemCapability.getAvailable()) {
                            composer2.startReplaceGroup(644713169);
                            ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(644716143);
                            ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                            composer2.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                boolean zAreEqual = Intrinsics.areEqual(this.$selection, SttSelection.Off.INSTANCE);
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$actions);
                final SpeechPickActions speechPickActions2 = this.$actions;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$MigratedSpeechModelContent$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SpeechModelScreenKt.C18191.C02941.invoke$lambda$3$lambda$2(speechPickActions2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(SpeechPickActions speechPickActions, VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption choice) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            speechPickActions.getPickRef().invoke(VoiceSetupKt.ensureInCatalog(voiceCatalogViewModel, choice));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(VoiceCatalogViewModel voiceCatalogViewModel, VoiceOption choice) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
            Intrinsics.checkNotNullParameter(choice, "choice");
            VoiceSetupKt.tryChoice(voiceCatalogViewModel, choice, "");
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            int i2;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2079016451, i, -1, "com.wangzan101.mika.voice.ui.MigratedSpeechModelContent.<anonymous> (SpeechModelScreen.kt:235)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), this.$c.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1071471792, true, new C02941(this.$system, this.$systemSelected, this.$actions, this.$selection), composer, 54), composer, 48, 1);
            List<VoiceOption> listVoiceOptions = VoiceOptionsKt.voiceOptions(VoiceCapability.STT, this.$catalog, this.$ui.getProviders());
            ArrayList arrayList = new ArrayList();
            for (Object obj : listVoiceOptions) {
                if (!Intrinsics.areEqual(((VoiceOption) obj).getSource(), VoiceSource.Device.INSTANCE)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            composer.startReplaceGroup(-774967604);
            if (arrayList2.isEmpty()) {
                i2 = 0;
            } else {
                i2 = 0;
                RowsKt.GroupLabel(UiTextKt.tr(R.string.voice_choices_label, new Object[0]), null, composer, 0, 2);
                SttSelection sttSelection = this.$selection;
                SttSelection.Model model = sttSelection instanceof SttSelection.Model ? (SttSelection.Model) sttSelection : null;
                VoiceModelRef ref = model != null ? model.getRef() : null;
                String strTr = UiTextKt.tr(R.string.voice_try_stt, new Object[0]);
                VoiceCatalogViewModel voiceCatalogViewModel = this.$voiceVm;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$actions) | composer.changedInstance(this.$voiceVm);
                final SpeechPickActions speechPickActions = this.$actions;
                final VoiceCatalogViewModel voiceCatalogViewModel2 = this.$voiceVm;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$MigratedSpeechModelContent$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SpeechModelScreenKt.C18191.invoke$lambda$2$lambda$1(speechPickActions, voiceCatalogViewModel2, (VoiceOption) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$voiceVm);
                final VoiceCatalogViewModel voiceCatalogViewModel3 = this.$voiceVm;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$MigratedSpeechModelContent$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SpeechModelScreenKt.C18191.invoke$lambda$4$lambda$3(voiceCatalogViewModel3, (VoiceOption) obj2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                VoiceSetupKt.VoiceOptionList(arrayList2, ref, strTr, voiceCatalogViewModel, function1, (Function1) objRememberedValue2, null, null, composer, 0, 192);
            }
            composer.endReplaceGroup();
            Function0<Unit> function0 = this.$onOpenServices;
            composer.startReplaceGroup(-774954406);
            if (function0 != null) {
                VoiceSetupKt.VoiceMoreServices(function0, composer, i2);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.voice_stt_footer, new Object[i2]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x00de  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x0105  */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:91:0x0157  */
    /* JADX WARN: Code duplicated, block: B:95:0x0164  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void SpeechModelContent(final ModelSetupUi ui, final Map<String, String> probe, final SpeechPickActions actions, final Function0<Unit> onBack, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        boolean z5;
        boolean z6;
        final SystemCapability systemSpeech;
        boolean z7;
        final boolean z8;
        final boolean z9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(probe, "probe");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-27843404);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(ui) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(probe) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                z3 = z;
                i3 |= composerStartRestartGroup.changed(z3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((74899 & i6) == 74898 || !composerStartRestartGroup.getSkipping()) {
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z3;
                    }
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-27843404, i6, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent (SpeechModelScreen.kt:283)");
                    }
                    final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                    systemSpeech = ui.getSystemSpeech();
                    final SpeechChoice speech = ui.getSpeech();
                    if (systemSpeech.getUsable() || !(Intrinsics.areEqual(speech, SpeechChoice.System.INSTANCE) || Intrinsics.areEqual(speech, SpeechChoice.Auto.INSTANCE))) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    final boolean z10 = z5;
                    final boolean z11 = z6;
                    final boolean z12 = z7;
                    ModelsScreenKt.Page(UiTextKt.tr(R.string.role_speech, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1269513042, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: SpeechModelScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class C02951 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ SpeechPickActions $actions;
                            final /* synthetic */ SpeechChoice $choice;
                            final /* synthetic */ SystemCapability $system;
                            final /* synthetic */ boolean $systemSelected;

                            C02951(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SpeechChoice speechChoice) {
                                this.$system = systemCapability;
                                this.$systemSelected = z;
                                this.$actions = speechPickActions;
                                this.$choice = speechChoice;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                                speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                int i2;
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1142678555, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:295)");
                                }
                                String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                                boolean available = this.$system.getAvailable();
                                if (!this.$system.getAvailable()) {
                                    i2 = R.string.speech_system_none_note;
                                } else if (this.$system.getResponsive()) {
                                    i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                                } else {
                                    i2 = R.string.speech_system_silent_note;
                                }
                                String strTr2 = UiTextKt.tr(i2, new Object[0]);
                                boolean z = this.$systemSelected;
                                composer.startReplaceGroup(5004770);
                                boolean zChanged = composer.changed(this.$actions);
                                final SpeechPickActions speechPickActions = this.$actions;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SpeechModelScreenKt.C18201.C02951.invoke$lambda$1$lambda$0(speechPickActions);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                Function0 function0 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                final SystemCapability systemCapability = this.$system;
                                RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1605729686, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1.1.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                                        Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1605729686, i3, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:307)");
                                        }
                                        if (systemCapability.getUsable()) {
                                            composer2.startReplaceGroup(-1212966691);
                                            ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                                            composer2.endReplaceGroup();
                                        } else if (systemCapability.getAvailable()) {
                                            composer2.startReplaceGroup(-1212963610);
                                            ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                            composer2.endReplaceGroup();
                                        } else {
                                            composer2.startReplaceGroup(-1212960636);
                                            ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                            composer2.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                                String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                                boolean zAreEqual = Intrinsics.areEqual(this.$choice, SpeechChoice.Off.INSTANCE);
                                composer.startReplaceGroup(5004770);
                                boolean zChanged2 = composer.changed(this.$actions);
                                final SpeechPickActions speechPickActions2 = this.$actions;
                                Object objRememberedValue2 = composer.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return SpeechModelScreenKt.C18201.C02951.invoke$lambda$3$lambda$2(speechPickActions2);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                composer.endReplaceGroup();
                                RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                                speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:25:0x0115  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r7v2 */
                        /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r7v7 */
                        public final void invoke(Composer composer2, int i8) {
                            Object model;
                            MikaColors mikaColors;
                            SpeechPickActions speechPickActions;
                            Map<String, String> map;
                            ModelSetupUi modelSetupUi;
                            SpeechChoice speechChoice;
                            Modifier modifier;
                            Object obj;
                            if ((i8 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1269513042, i8, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous> (SpeechModelScreen.kt:291)");
                            }
                            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                            ?? r7 = 1;
                            Modifier modifier2 = null;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1142678555, true, new C02951(systemSpeech, z12, actions, speech), composer2, 54), composer2, 48, 1);
                            SpeechModelScreenKt.LiveRows(speech, z10, z11, actions, composer2, 0);
                            composer2.startReplaceGroup(231371121);
                            List<SpeechOptions.Group> listGroups = SpeechOptions.INSTANCE.groups(ui.getProviders());
                            ModelSetupUi modelSetupUi2 = ui;
                            SpeechChoice speechChoice2 = speech;
                            Map<String, String> map2 = probe;
                            MikaColors mikaColors2 = colors;
                            SpeechPickActions speechPickActions2 = actions;
                            for (SpeechOptions.Group group : listGroups) {
                                Provider provider = group.getProvider();
                                boolean zAreEqual = Intrinsics.areEqual(modelSetupUi2.getSpeechTesting(), provider.getId());
                                RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), modifier2, composer2, 0, 2);
                                SpeechChoice.Provider provider2 = speechChoice2 instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) speechChoice2 : modifier2;
                                if (provider2 != 0) {
                                    boolean zAreEqual2 = Intrinsics.areEqual(provider2.getProviderId(), provider.getId());
                                    SpeechChoice.Provider provider3 = provider2;
                                    if (!zAreEqual2) {
                                        provider3 = modifier2;
                                    }
                                    if (provider3 != 0) {
                                        model = provider3.getModel();
                                    } else {
                                        model = modifier2;
                                    }
                                } else {
                                    model = modifier2;
                                }
                                List<String> models = (model == null || group.getModels().contains(model)) ? group.getModels() : CollectionsKt.plus((Collection<? extends Object>) group.getModels(), model);
                                SpeechChoice speechChoice3 = speechChoice2;
                                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(910335757, r7, new SpeechModelScreenKt$SpeechModelContent$1$2$1(models, provider, model, modelSetupUi2, speechPickActions2, zAreEqual), composer2, 54), composer2, 48, r7);
                                if (map2.get(provider.getId()) != null) {
                                    composer2.startReplaceGroup(911159793);
                                    String str = (String) MapsKt.getValue(map2, provider.getId());
                                    composer2.startReplaceGroup(1849434622);
                                    Object objRememberedValue = composer2.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                                        composer2.updateRememberedValue(objRememberedValue);
                                    }
                                    BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
                                    composer2.endReplaceGroup();
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance = composer2.changedInstance(bringIntoViewRequester);
                                    Object objRememberedValue2 = composer2.rememberedValue();
                                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        modifier = null;
                                        obj = (Function2) new SpeechModelScreenKt$SpeechModelContent$1$2$2$1(bringIntoViewRequester, null);
                                        composer2.updateRememberedValue(obj);
                                    } else {
                                        obj = objRememberedValue2;
                                        modifier = null;
                                    }
                                    composer2.endReplaceGroup();
                                    EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer2, 0);
                                    mikaColors = mikaColors2;
                                    speechPickActions = speechPickActions2;
                                    map = map2;
                                    speechChoice = speechChoice3;
                                    modelSetupUi = modelSetupUi2;
                                    RowsKt.m9157FooterNoteFNF3uiM(str, TestTagKt.testTag(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester), "speech-pick-failed"), mikaColors2.getBad(), composer2, 0, 0);
                                    composer2.endReplaceGroup();
                                } else {
                                    mikaColors = mikaColors2;
                                    speechPickActions = speechPickActions2;
                                    map = map2;
                                    modelSetupUi = modelSetupUi2;
                                    speechChoice = speechChoice3;
                                    modifier = null;
                                    if (!zAreEqual || models.isEmpty()) {
                                        composer2.startReplaceGroup(911657064);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(1830520837);
                                        RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "speech-pick-running"), 0L, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    }
                                }
                                modelSetupUi2 = modelSetupUi;
                                modifier2 = modifier;
                                map2 = map;
                                speechChoice2 = speechChoice;
                                mikaColors2 = mikaColors;
                                speechPickActions2 = speechPickActions;
                                r7 = 1;
                            }
                            composer2.endReplaceGroup();
                            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i6 >> 6) & 112) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z8 = z5;
                    z9 = z6;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    z9 = z4;
                    z8 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SpeechModelScreenKt.SpeechModelContent$lambda$71(ui, probe, actions, onBack, z8, z9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z4 = z2;
            i6 = i3;
            if ((74899 & i6) == 74898) {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-27843404, i6, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent (SpeechModelScreen.kt:283)");
                }
                final MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                systemSpeech = ui.getSystemSpeech();
                final SpeechChoice speech2 = ui.getSpeech();
                if (systemSpeech.getUsable()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                final boolean z13 = z5;
                final boolean z14 = z6;
                final boolean z15 = z7;
                ModelsScreenKt.Page(UiTextKt.tr(R.string.role_speech, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1269513042, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: SpeechModelScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C02951 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ SpeechPickActions $actions;
                        final /* synthetic */ SpeechChoice $choice;
                        final /* synthetic */ SystemCapability $system;
                        final /* synthetic */ boolean $systemSelected;

                        C02951(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SpeechChoice speechChoice) {
                            this.$system = systemCapability;
                            this.$systemSelected = z;
                            this.$actions = speechPickActions;
                            this.$choice = speechChoice;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            int i2;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1142678555, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:295)");
                            }
                            String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                            boolean available = this.$system.getAvailable();
                            if (!this.$system.getAvailable()) {
                                i2 = R.string.speech_system_none_note;
                            } else if (this.$system.getResponsive()) {
                                i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                            } else {
                                i2 = R.string.speech_system_silent_note;
                            }
                            String strTr2 = UiTextKt.tr(i2, new Object[0]);
                            boolean z = this.$systemSelected;
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions = this.$actions;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$1$lambda$0(speechPickActions);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function0 function0 = (Function0) objRememberedValue;
                            composer.endReplaceGroup();
                            final SystemCapability systemCapability = this.$system;
                            RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1605729686, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1605729686, i3, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:307)");
                                    }
                                    if (systemCapability.getUsable()) {
                                        composer2.startReplaceGroup(-1212966691);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else if (systemCapability.getAvailable()) {
                                        composer2.startReplaceGroup(-1212963610);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1212960636);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                            String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                            boolean zAreEqual = Intrinsics.areEqual(this.$choice, SpeechChoice.Off.INSTANCE);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged2 = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions2 = this.$actions;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$3$lambda$2(speechPickActions2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: Code duplicated, block: B:25:0x0115  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r7v2 */
                    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r7v7 */
                    public final void invoke(Composer composer2, int i8) {
                        Object model;
                        MikaColors mikaColors;
                        SpeechPickActions speechPickActions;
                        Map<String, String> map;
                        ModelSetupUi modelSetupUi;
                        SpeechChoice speechChoice;
                        Modifier modifier;
                        Object obj;
                        if ((i8 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1269513042, i8, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous> (SpeechModelScreen.kt:291)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors2.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                        ?? r7 = 1;
                        Modifier modifier2 = null;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1142678555, true, new C02951(systemSpeech, z15, actions, speech2), composer2, 54), composer2, 48, 1);
                        SpeechModelScreenKt.LiveRows(speech2, z13, z14, actions, composer2, 0);
                        composer2.startReplaceGroup(231371121);
                        List<SpeechOptions.Group> listGroups = SpeechOptions.INSTANCE.groups(ui.getProviders());
                        ModelSetupUi modelSetupUi2 = ui;
                        SpeechChoice speechChoice2 = speech2;
                        Map<String, String> map2 = probe;
                        MikaColors mikaColors2 = colors2;
                        SpeechPickActions speechPickActions2 = actions;
                        for (SpeechOptions.Group group : listGroups) {
                            Provider provider = group.getProvider();
                            boolean zAreEqual = Intrinsics.areEqual(modelSetupUi2.getSpeechTesting(), provider.getId());
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), modifier2, composer2, 0, 2);
                            SpeechChoice.Provider provider2 = speechChoice2 instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) speechChoice2 : modifier2;
                            if (provider2 != 0) {
                                boolean zAreEqual2 = Intrinsics.areEqual(provider2.getProviderId(), provider.getId());
                                SpeechChoice.Provider provider3 = provider2;
                                if (!zAreEqual2) {
                                    provider3 = modifier2;
                                }
                                if (provider3 != 0) {
                                    model = provider3.getModel();
                                } else {
                                    model = modifier2;
                                }
                            } else {
                                model = modifier2;
                            }
                            List<String> models = (model == null || group.getModels().contains(model)) ? group.getModels() : CollectionsKt.plus((Collection<? extends Object>) group.getModels(), model);
                            SpeechChoice speechChoice3 = speechChoice2;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(910335757, r7, new SpeechModelScreenKt$SpeechModelContent$1$2$1(models, provider, model, modelSetupUi2, speechPickActions2, zAreEqual), composer2, 54), composer2, 48, r7);
                            if (map2.get(provider.getId()) != null) {
                                composer2.startReplaceGroup(911159793);
                                String str = (String) MapsKt.getValue(map2, provider.getId());
                                composer2.startReplaceGroup(1849434622);
                                Object objRememberedValue = composer2.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
                                composer2.endReplaceGroup();
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance = composer2.changedInstance(bringIntoViewRequester);
                                Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    modifier = null;
                                    obj = (Function2) new SpeechModelScreenKt$SpeechModelContent$1$2$2$1(bringIntoViewRequester, null);
                                    composer2.updateRememberedValue(obj);
                                } else {
                                    obj = objRememberedValue2;
                                    modifier = null;
                                }
                                composer2.endReplaceGroup();
                                EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer2, 0);
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                speechChoice = speechChoice3;
                                modelSetupUi = modelSetupUi2;
                                RowsKt.m9157FooterNoteFNF3uiM(str, TestTagKt.testTag(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester), "speech-pick-failed"), mikaColors2.getBad(), composer2, 0, 0);
                                composer2.endReplaceGroup();
                            } else {
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                modelSetupUi = modelSetupUi2;
                                speechChoice = speechChoice3;
                                modifier = null;
                                if (!zAreEqual || models.isEmpty()) {
                                    composer2.startReplaceGroup(911657064);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(1830520837);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "speech-pick-running"), 0L, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                }
                            }
                            modelSetupUi2 = modelSetupUi;
                            modifier2 = modifier;
                            map2 = map;
                            speechChoice2 = speechChoice;
                            mikaColors2 = mikaColors;
                            speechPickActions2 = speechPickActions;
                            r7 = 1;
                        }
                        composer2.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i6 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z5;
                z9 = z6;
            } else {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-27843404, i6, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent (SpeechModelScreen.kt:283)");
                }
                final MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                systemSpeech = ui.getSystemSpeech();
                final SpeechChoice speech3 = ui.getSpeech();
                if (systemSpeech.getUsable()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                final boolean z16 = z5;
                final boolean z17 = z6;
                final boolean z18 = z7;
                ModelsScreenKt.Page(UiTextKt.tr(R.string.role_speech, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1269513042, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: SpeechModelScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C02951 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ SpeechPickActions $actions;
                        final /* synthetic */ SpeechChoice $choice;
                        final /* synthetic */ SystemCapability $system;
                        final /* synthetic */ boolean $systemSelected;

                        C02951(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SpeechChoice speechChoice) {
                            this.$system = systemCapability;
                            this.$systemSelected = z;
                            this.$actions = speechPickActions;
                            this.$choice = speechChoice;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            int i2;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1142678555, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:295)");
                            }
                            String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                            boolean available = this.$system.getAvailable();
                            if (!this.$system.getAvailable()) {
                                i2 = R.string.speech_system_none_note;
                            } else if (this.$system.getResponsive()) {
                                i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                            } else {
                                i2 = R.string.speech_system_silent_note;
                            }
                            String strTr2 = UiTextKt.tr(i2, new Object[0]);
                            boolean z = this.$systemSelected;
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions = this.$actions;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$1$lambda$0(speechPickActions);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function0 function0 = (Function0) objRememberedValue;
                            composer.endReplaceGroup();
                            final SystemCapability systemCapability = this.$system;
                            RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1605729686, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1605729686, i3, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:307)");
                                    }
                                    if (systemCapability.getUsable()) {
                                        composer2.startReplaceGroup(-1212966691);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else if (systemCapability.getAvailable()) {
                                        composer2.startReplaceGroup(-1212963610);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1212960636);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                            String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                            boolean zAreEqual = Intrinsics.areEqual(this.$choice, SpeechChoice.Off.INSTANCE);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged2 = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions2 = this.$actions;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$3$lambda$2(speechPickActions2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: Code duplicated, block: B:25:0x0115  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r7v2 */
                    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r7v7 */
                    public final void invoke(Composer composer2, int i8) {
                        Object model;
                        MikaColors mikaColors;
                        SpeechPickActions speechPickActions;
                        Map<String, String> map;
                        ModelSetupUi modelSetupUi;
                        SpeechChoice speechChoice;
                        Modifier modifier;
                        Object obj;
                        if ((i8 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1269513042, i8, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous> (SpeechModelScreen.kt:291)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors3.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                        ?? r7 = 1;
                        Modifier modifier2 = null;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1142678555, true, new C02951(systemSpeech, z18, actions, speech3), composer2, 54), composer2, 48, 1);
                        SpeechModelScreenKt.LiveRows(speech3, z16, z17, actions, composer2, 0);
                        composer2.startReplaceGroup(231371121);
                        List<SpeechOptions.Group> listGroups = SpeechOptions.INSTANCE.groups(ui.getProviders());
                        ModelSetupUi modelSetupUi2 = ui;
                        SpeechChoice speechChoice2 = speech3;
                        Map<String, String> map2 = probe;
                        MikaColors mikaColors2 = colors3;
                        SpeechPickActions speechPickActions2 = actions;
                        for (SpeechOptions.Group group : listGroups) {
                            Provider provider = group.getProvider();
                            boolean zAreEqual = Intrinsics.areEqual(modelSetupUi2.getSpeechTesting(), provider.getId());
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), modifier2, composer2, 0, 2);
                            SpeechChoice.Provider provider2 = speechChoice2 instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) speechChoice2 : modifier2;
                            if (provider2 != 0) {
                                boolean zAreEqual2 = Intrinsics.areEqual(provider2.getProviderId(), provider.getId());
                                SpeechChoice.Provider provider3 = provider2;
                                if (!zAreEqual2) {
                                    provider3 = modifier2;
                                }
                                if (provider3 != 0) {
                                    model = provider3.getModel();
                                } else {
                                    model = modifier2;
                                }
                            } else {
                                model = modifier2;
                            }
                            List<String> models = (model == null || group.getModels().contains(model)) ? group.getModels() : CollectionsKt.plus((Collection<? extends Object>) group.getModels(), model);
                            SpeechChoice speechChoice3 = speechChoice2;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(910335757, r7, new SpeechModelScreenKt$SpeechModelContent$1$2$1(models, provider, model, modelSetupUi2, speechPickActions2, zAreEqual), composer2, 54), composer2, 48, r7);
                            if (map2.get(provider.getId()) != null) {
                                composer2.startReplaceGroup(911159793);
                                String str = (String) MapsKt.getValue(map2, provider.getId());
                                composer2.startReplaceGroup(1849434622);
                                Object objRememberedValue = composer2.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
                                composer2.endReplaceGroup();
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance = composer2.changedInstance(bringIntoViewRequester);
                                Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    modifier = null;
                                    obj = (Function2) new SpeechModelScreenKt$SpeechModelContent$1$2$2$1(bringIntoViewRequester, null);
                                    composer2.updateRememberedValue(obj);
                                } else {
                                    obj = objRememberedValue2;
                                    modifier = null;
                                }
                                composer2.endReplaceGroup();
                                EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer2, 0);
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                speechChoice = speechChoice3;
                                modelSetupUi = modelSetupUi2;
                                RowsKt.m9157FooterNoteFNF3uiM(str, TestTagKt.testTag(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester), "speech-pick-failed"), mikaColors2.getBad(), composer2, 0, 0);
                                composer2.endReplaceGroup();
                            } else {
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                modelSetupUi = modelSetupUi2;
                                speechChoice = speechChoice3;
                                modifier = null;
                                if (!zAreEqual || models.isEmpty()) {
                                    composer2.startReplaceGroup(911657064);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(1830520837);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "speech-pick-running"), 0L, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                }
                            }
                            modelSetupUi2 = modelSetupUi;
                            modifier2 = modifier;
                            map2 = map;
                            speechChoice2 = speechChoice;
                            mikaColors2 = mikaColors;
                            speechPickActions2 = speechPickActions;
                            r7 = 1;
                        }
                        composer2.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i6 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z5;
                z9 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SpeechModelScreenKt.SpeechModelContent$lambda$71(ui, probe, actions, onBack, z8, z9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        z3 = z;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((74899 & i6) == 74898) {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-27843404, i6, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent (SpeechModelScreen.kt:283)");
                }
                final MikaColors colors4 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                systemSpeech = ui.getSystemSpeech();
                final SpeechChoice speech4 = ui.getSpeech();
                if (systemSpeech.getUsable()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                final boolean z19 = z5;
                final boolean z110 = z6;
                final boolean z111 = z7;
                ModelsScreenKt.Page(UiTextKt.tr(R.string.role_speech, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1269513042, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: SpeechModelScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C02951 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ SpeechPickActions $actions;
                        final /* synthetic */ SpeechChoice $choice;
                        final /* synthetic */ SystemCapability $system;
                        final /* synthetic */ boolean $systemSelected;

                        C02951(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SpeechChoice speechChoice) {
                            this.$system = systemCapability;
                            this.$systemSelected = z;
                            this.$actions = speechPickActions;
                            this.$choice = speechChoice;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            int i2;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1142678555, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:295)");
                            }
                            String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                            boolean available = this.$system.getAvailable();
                            if (!this.$system.getAvailable()) {
                                i2 = R.string.speech_system_none_note;
                            } else if (this.$system.getResponsive()) {
                                i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                            } else {
                                i2 = R.string.speech_system_silent_note;
                            }
                            String strTr2 = UiTextKt.tr(i2, new Object[0]);
                            boolean z = this.$systemSelected;
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions = this.$actions;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$1$lambda$0(speechPickActions);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function0 function0 = (Function0) objRememberedValue;
                            composer.endReplaceGroup();
                            final SystemCapability systemCapability = this.$system;
                            RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1605729686, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1605729686, i3, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:307)");
                                    }
                                    if (systemCapability.getUsable()) {
                                        composer2.startReplaceGroup(-1212966691);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else if (systemCapability.getAvailable()) {
                                        composer2.startReplaceGroup(-1212963610);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1212960636);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                            String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                            boolean zAreEqual = Intrinsics.areEqual(this.$choice, SpeechChoice.Off.INSTANCE);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged2 = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions2 = this.$actions;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$3$lambda$2(speechPickActions2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: Code duplicated, block: B:25:0x0115  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r7v2 */
                    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r7v7 */
                    public final void invoke(Composer composer2, int i8) {
                        Object model;
                        MikaColors mikaColors;
                        SpeechPickActions speechPickActions;
                        Map<String, String> map;
                        ModelSetupUi modelSetupUi;
                        SpeechChoice speechChoice;
                        Modifier modifier;
                        Object obj;
                        if ((i8 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1269513042, i8, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous> (SpeechModelScreen.kt:291)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors4.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                        ?? r7 = 1;
                        Modifier modifier2 = null;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1142678555, true, new C02951(systemSpeech, z111, actions, speech4), composer2, 54), composer2, 48, 1);
                        SpeechModelScreenKt.LiveRows(speech4, z19, z110, actions, composer2, 0);
                        composer2.startReplaceGroup(231371121);
                        List<SpeechOptions.Group> listGroups = SpeechOptions.INSTANCE.groups(ui.getProviders());
                        ModelSetupUi modelSetupUi2 = ui;
                        SpeechChoice speechChoice2 = speech4;
                        Map<String, String> map2 = probe;
                        MikaColors mikaColors2 = colors4;
                        SpeechPickActions speechPickActions2 = actions;
                        for (SpeechOptions.Group group : listGroups) {
                            Provider provider = group.getProvider();
                            boolean zAreEqual = Intrinsics.areEqual(modelSetupUi2.getSpeechTesting(), provider.getId());
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), modifier2, composer2, 0, 2);
                            SpeechChoice.Provider provider2 = speechChoice2 instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) speechChoice2 : modifier2;
                            if (provider2 != 0) {
                                boolean zAreEqual2 = Intrinsics.areEqual(provider2.getProviderId(), provider.getId());
                                SpeechChoice.Provider provider3 = provider2;
                                if (!zAreEqual2) {
                                    provider3 = modifier2;
                                }
                                if (provider3 != 0) {
                                    model = provider3.getModel();
                                } else {
                                    model = modifier2;
                                }
                            } else {
                                model = modifier2;
                            }
                            List<String> models = (model == null || group.getModels().contains(model)) ? group.getModels() : CollectionsKt.plus((Collection<? extends Object>) group.getModels(), model);
                            SpeechChoice speechChoice3 = speechChoice2;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(910335757, r7, new SpeechModelScreenKt$SpeechModelContent$1$2$1(models, provider, model, modelSetupUi2, speechPickActions2, zAreEqual), composer2, 54), composer2, 48, r7);
                            if (map2.get(provider.getId()) != null) {
                                composer2.startReplaceGroup(911159793);
                                String str = (String) MapsKt.getValue(map2, provider.getId());
                                composer2.startReplaceGroup(1849434622);
                                Object objRememberedValue = composer2.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
                                composer2.endReplaceGroup();
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance = composer2.changedInstance(bringIntoViewRequester);
                                Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    modifier = null;
                                    obj = (Function2) new SpeechModelScreenKt$SpeechModelContent$1$2$2$1(bringIntoViewRequester, null);
                                    composer2.updateRememberedValue(obj);
                                } else {
                                    obj = objRememberedValue2;
                                    modifier = null;
                                }
                                composer2.endReplaceGroup();
                                EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer2, 0);
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                speechChoice = speechChoice3;
                                modelSetupUi = modelSetupUi2;
                                RowsKt.m9157FooterNoteFNF3uiM(str, TestTagKt.testTag(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester), "speech-pick-failed"), mikaColors2.getBad(), composer2, 0, 0);
                                composer2.endReplaceGroup();
                            } else {
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                modelSetupUi = modelSetupUi2;
                                speechChoice = speechChoice3;
                                modifier = null;
                                if (!zAreEqual || models.isEmpty()) {
                                    composer2.startReplaceGroup(911657064);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(1830520837);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "speech-pick-running"), 0L, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                }
                            }
                            modelSetupUi2 = modelSetupUi;
                            modifier2 = modifier;
                            map2 = map;
                            speechChoice2 = speechChoice;
                            mikaColors2 = mikaColors;
                            speechPickActions2 = speechPickActions;
                            r7 = 1;
                        }
                        composer2.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i6 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z5;
                z9 = z6;
            } else {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z3;
                }
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-27843404, i6, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent (SpeechModelScreen.kt:283)");
                }
                final MikaColors colors5 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                systemSpeech = ui.getSystemSpeech();
                final SpeechChoice speech5 = ui.getSpeech();
                if (systemSpeech.getUsable()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                final boolean z112 = z5;
                final boolean z113 = z6;
                final boolean z114 = z7;
                ModelsScreenKt.Page(UiTextKt.tr(R.string.role_speech, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1269513042, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: SpeechModelScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C02951 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ SpeechPickActions $actions;
                        final /* synthetic */ SpeechChoice $choice;
                        final /* synthetic */ SystemCapability $system;
                        final /* synthetic */ boolean $systemSelected;

                        C02951(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SpeechChoice speechChoice) {
                            this.$system = systemCapability;
                            this.$systemSelected = z;
                            this.$actions = speechPickActions;
                            this.$choice = speechChoice;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            int i2;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1142678555, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:295)");
                            }
                            String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                            boolean available = this.$system.getAvailable();
                            if (!this.$system.getAvailable()) {
                                i2 = R.string.speech_system_none_note;
                            } else if (this.$system.getResponsive()) {
                                i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                            } else {
                                i2 = R.string.speech_system_silent_note;
                            }
                            String strTr2 = UiTextKt.tr(i2, new Object[0]);
                            boolean z = this.$systemSelected;
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions = this.$actions;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$1$lambda$0(speechPickActions);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function0 function0 = (Function0) objRememberedValue;
                            composer.endReplaceGroup();
                            final SystemCapability systemCapability = this.$system;
                            RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1605729686, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                                    Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1605729686, i3, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:307)");
                                    }
                                    if (systemCapability.getUsable()) {
                                        composer2.startReplaceGroup(-1212966691);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else if (systemCapability.getAvailable()) {
                                        composer2.startReplaceGroup(-1212963610);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    } else {
                                        composer2.startReplaceGroup(-1212960636);
                                        ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                            String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                            boolean zAreEqual = Intrinsics.areEqual(this.$choice, SpeechChoice.Off.INSTANCE);
                            composer.startReplaceGroup(5004770);
                            boolean zChanged2 = composer.changed(this.$actions);
                            final SpeechPickActions speechPickActions2 = this.$actions;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SpeechModelScreenKt.C18201.C02951.invoke$lambda$3$lambda$2(speechPickActions2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                            speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: Code duplicated, block: B:25:0x0115  */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r7v2 */
                    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r7v7 */
                    public final void invoke(Composer composer2, int i8) {
                        Object model;
                        MikaColors mikaColors;
                        SpeechPickActions speechPickActions;
                        Map<String, String> map;
                        ModelSetupUi modelSetupUi;
                        SpeechChoice speechChoice;
                        Modifier modifier;
                        Object obj;
                        if ((i8 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1269513042, i8, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous> (SpeechModelScreen.kt:291)");
                        }
                        TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors5.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                        ?? r7 = 1;
                        Modifier modifier2 = null;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1142678555, true, new C02951(systemSpeech, z114, actions, speech5), composer2, 54), composer2, 48, 1);
                        SpeechModelScreenKt.LiveRows(speech5, z112, z113, actions, composer2, 0);
                        composer2.startReplaceGroup(231371121);
                        List<SpeechOptions.Group> listGroups = SpeechOptions.INSTANCE.groups(ui.getProviders());
                        ModelSetupUi modelSetupUi2 = ui;
                        SpeechChoice speechChoice2 = speech5;
                        Map<String, String> map2 = probe;
                        MikaColors mikaColors2 = colors5;
                        SpeechPickActions speechPickActions2 = actions;
                        for (SpeechOptions.Group group : listGroups) {
                            Provider provider = group.getProvider();
                            boolean zAreEqual = Intrinsics.areEqual(modelSetupUi2.getSpeechTesting(), provider.getId());
                            RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), modifier2, composer2, 0, 2);
                            SpeechChoice.Provider provider2 = speechChoice2 instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) speechChoice2 : modifier2;
                            if (provider2 != 0) {
                                boolean zAreEqual2 = Intrinsics.areEqual(provider2.getProviderId(), provider.getId());
                                SpeechChoice.Provider provider3 = provider2;
                                if (!zAreEqual2) {
                                    provider3 = modifier2;
                                }
                                if (provider3 != 0) {
                                    model = provider3.getModel();
                                } else {
                                    model = modifier2;
                                }
                            } else {
                                model = modifier2;
                            }
                            List<String> models = (model == null || group.getModels().contains(model)) ? group.getModels() : CollectionsKt.plus((Collection<? extends Object>) group.getModels(), model);
                            SpeechChoice speechChoice3 = speechChoice2;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(910335757, r7, new SpeechModelScreenKt$SpeechModelContent$1$2$1(models, provider, model, modelSetupUi2, speechPickActions2, zAreEqual), composer2, 54), composer2, 48, r7);
                            if (map2.get(provider.getId()) != null) {
                                composer2.startReplaceGroup(911159793);
                                String str = (String) MapsKt.getValue(map2, provider.getId());
                                composer2.startReplaceGroup(1849434622);
                                Object objRememberedValue = composer2.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
                                composer2.endReplaceGroup();
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance = composer2.changedInstance(bringIntoViewRequester);
                                Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    modifier = null;
                                    obj = (Function2) new SpeechModelScreenKt$SpeechModelContent$1$2$2$1(bringIntoViewRequester, null);
                                    composer2.updateRememberedValue(obj);
                                } else {
                                    obj = objRememberedValue2;
                                    modifier = null;
                                }
                                composer2.endReplaceGroup();
                                EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer2, 0);
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                speechChoice = speechChoice3;
                                modelSetupUi = modelSetupUi2;
                                RowsKt.m9157FooterNoteFNF3uiM(str, TestTagKt.testTag(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester), "speech-pick-failed"), mikaColors2.getBad(), composer2, 0, 0);
                                composer2.endReplaceGroup();
                            } else {
                                mikaColors = mikaColors2;
                                speechPickActions = speechPickActions2;
                                map = map2;
                                modelSetupUi = modelSetupUi2;
                                speechChoice = speechChoice3;
                                modifier = null;
                                if (!zAreEqual || models.isEmpty()) {
                                    composer2.startReplaceGroup(911657064);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(1830520837);
                                    RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "speech-pick-running"), 0L, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                }
                            }
                            modelSetupUi2 = modelSetupUi;
                            modifier2 = modifier;
                            map2 = map;
                            speechChoice2 = speechChoice;
                            mikaColors2 = mikaColors;
                            speechPickActions2 = speechPickActions;
                            r7 = 1;
                        }
                        composer2.endReplaceGroup();
                        RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i6 >> 6) & 112) | 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z8 = z5;
                z9 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SpeechModelScreenKt.SpeechModelContent$lambda$71(ui, probe, actions, onBack, z8, z9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z4 = z2;
        i6 = i3;
        if ((74899 & i6) == 74898) {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-27843404, i6, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent (SpeechModelScreen.kt:283)");
            }
            final MikaColors colors6 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            systemSpeech = ui.getSystemSpeech();
            final SpeechChoice speech6 = ui.getSpeech();
            if (systemSpeech.getUsable()) {
                z7 = false;
            } else {
                z7 = false;
            }
            final boolean z115 = z5;
            final boolean z116 = z6;
            final boolean z117 = z7;
            ModelsScreenKt.Page(UiTextKt.tr(R.string.role_speech, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1269513042, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: SpeechModelScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02951 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ SpeechPickActions $actions;
                    final /* synthetic */ SpeechChoice $choice;
                    final /* synthetic */ SystemCapability $system;
                    final /* synthetic */ boolean $systemSelected;

                    C02951(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SpeechChoice speechChoice) {
                        this.$system = systemCapability;
                        this.$systemSelected = z;
                        this.$actions = speechPickActions;
                        this.$choice = speechChoice;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                        speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        int i2;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1142678555, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:295)");
                        }
                        String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                        boolean available = this.$system.getAvailable();
                        if (!this.$system.getAvailable()) {
                            i2 = R.string.speech_system_none_note;
                        } else if (this.$system.getResponsive()) {
                            i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                        } else {
                            i2 = R.string.speech_system_silent_note;
                        }
                        String strTr2 = UiTextKt.tr(i2, new Object[0]);
                        boolean z = this.$systemSelected;
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(this.$actions);
                        final SpeechPickActions speechPickActions = this.$actions;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SpeechModelScreenKt.C18201.C02951.invoke$lambda$1$lambda$0(speechPickActions);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        Function0 function0 = (Function0) objRememberedValue;
                        composer.endReplaceGroup();
                        final SystemCapability systemCapability = this.$system;
                        RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1605729686, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                                Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1605729686, i3, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:307)");
                                }
                                if (systemCapability.getUsable()) {
                                    composer2.startReplaceGroup(-1212966691);
                                    ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                } else if (systemCapability.getAvailable()) {
                                    composer2.startReplaceGroup(-1212963610);
                                    ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1212960636);
                                    ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                        String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                        boolean zAreEqual = Intrinsics.areEqual(this.$choice, SpeechChoice.Off.INSTANCE);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged2 = composer.changed(this.$actions);
                        final SpeechPickActions speechPickActions2 = this.$actions;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SpeechModelScreenKt.C18201.C02951.invoke$lambda$3$lambda$2(speechPickActions2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                        speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:25:0x0115  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v2 */
                /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r7v7 */
                public final void invoke(Composer composer2, int i8) {
                    Object model;
                    MikaColors mikaColors;
                    SpeechPickActions speechPickActions;
                    Map<String, String> map;
                    ModelSetupUi modelSetupUi;
                    SpeechChoice speechChoice;
                    Modifier modifier;
                    Object obj;
                    if ((i8 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1269513042, i8, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous> (SpeechModelScreen.kt:291)");
                    }
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors6.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                    ?? r7 = 1;
                    Modifier modifier2 = null;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1142678555, true, new C02951(systemSpeech, z117, actions, speech6), composer2, 54), composer2, 48, 1);
                    SpeechModelScreenKt.LiveRows(speech6, z115, z116, actions, composer2, 0);
                    composer2.startReplaceGroup(231371121);
                    List<SpeechOptions.Group> listGroups = SpeechOptions.INSTANCE.groups(ui.getProviders());
                    ModelSetupUi modelSetupUi2 = ui;
                    SpeechChoice speechChoice2 = speech6;
                    Map<String, String> map2 = probe;
                    MikaColors mikaColors2 = colors6;
                    SpeechPickActions speechPickActions2 = actions;
                    for (SpeechOptions.Group group : listGroups) {
                        Provider provider = group.getProvider();
                        boolean zAreEqual = Intrinsics.areEqual(modelSetupUi2.getSpeechTesting(), provider.getId());
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), modifier2, composer2, 0, 2);
                        SpeechChoice.Provider provider2 = speechChoice2 instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) speechChoice2 : modifier2;
                        if (provider2 != 0) {
                            boolean zAreEqual2 = Intrinsics.areEqual(provider2.getProviderId(), provider.getId());
                            SpeechChoice.Provider provider3 = provider2;
                            if (!zAreEqual2) {
                                provider3 = modifier2;
                            }
                            if (provider3 != 0) {
                                model = provider3.getModel();
                            } else {
                                model = modifier2;
                            }
                        } else {
                            model = modifier2;
                        }
                        List<String> models = (model == null || group.getModels().contains(model)) ? group.getModels() : CollectionsKt.plus((Collection<? extends Object>) group.getModels(), model);
                        SpeechChoice speechChoice3 = speechChoice2;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(910335757, r7, new SpeechModelScreenKt$SpeechModelContent$1$2$1(models, provider, model, modelSetupUi2, speechPickActions2, zAreEqual), composer2, 54), composer2, 48, r7);
                        if (map2.get(provider.getId()) != null) {
                            composer2.startReplaceGroup(911159793);
                            String str = (String) MapsKt.getValue(map2, provider.getId());
                            composer2.startReplaceGroup(1849434622);
                            Object objRememberedValue = composer2.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
                            composer2.endReplaceGroup();
                            composer2.startReplaceGroup(5004770);
                            boolean zChangedInstance = composer2.changedInstance(bringIntoViewRequester);
                            Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                modifier = null;
                                obj = (Function2) new SpeechModelScreenKt$SpeechModelContent$1$2$2$1(bringIntoViewRequester, null);
                                composer2.updateRememberedValue(obj);
                            } else {
                                obj = objRememberedValue2;
                                modifier = null;
                            }
                            composer2.endReplaceGroup();
                            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer2, 0);
                            mikaColors = mikaColors2;
                            speechPickActions = speechPickActions2;
                            map = map2;
                            speechChoice = speechChoice3;
                            modelSetupUi = modelSetupUi2;
                            RowsKt.m9157FooterNoteFNF3uiM(str, TestTagKt.testTag(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester), "speech-pick-failed"), mikaColors2.getBad(), composer2, 0, 0);
                            composer2.endReplaceGroup();
                        } else {
                            mikaColors = mikaColors2;
                            speechPickActions = speechPickActions2;
                            map = map2;
                            modelSetupUi = modelSetupUi2;
                            speechChoice = speechChoice3;
                            modifier = null;
                            if (!zAreEqual || models.isEmpty()) {
                                composer2.startReplaceGroup(911657064);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(1830520837);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "speech-pick-running"), 0L, composer2, 48, 4);
                                composer2.endReplaceGroup();
                            }
                        }
                        modelSetupUi2 = modelSetupUi;
                        modifier2 = modifier;
                        map2 = map;
                        speechChoice2 = speechChoice;
                        mikaColors2 = mikaColors;
                        speechPickActions2 = speechPickActions;
                        r7 = 1;
                    }
                    composer2.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i6 >> 6) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z8 = z5;
            z9 = z6;
        } else {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z3;
            }
            if (i4 != 0) {
                z6 = false;
            } else {
                z6 = z4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-27843404, i6, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent (SpeechModelScreen.kt:283)");
            }
            final MikaColors colors7 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            systemSpeech = ui.getSystemSpeech();
            final SpeechChoice speech7 = ui.getSpeech();
            if (systemSpeech.getUsable()) {
                z7 = false;
            } else {
                z7 = false;
            }
            final boolean z118 = z5;
            final boolean z119 = z6;
            final boolean z1110 = z7;
            ModelsScreenKt.Page(UiTextKt.tr(R.string.role_speech, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(1269513042, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: SpeechModelScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02951 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ SpeechPickActions $actions;
                    final /* synthetic */ SpeechChoice $choice;
                    final /* synthetic */ SystemCapability $system;
                    final /* synthetic */ boolean $systemSelected;

                    C02951(SystemCapability systemCapability, boolean z, SpeechPickActions speechPickActions, SpeechChoice speechChoice) {
                        this.$system = systemCapability;
                        this.$systemSelected = z;
                        this.$actions = speechPickActions;
                        this.$choice = speechChoice;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions) {
                        speechPickActions.getPick().invoke(SpeechChoice.System.INSTANCE);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        int i2;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1142678555, i, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous> (SpeechModelScreen.kt:295)");
                        }
                        String strTr = UiTextKt.tr(R.string.speech_system, new Object[0]);
                        boolean available = this.$system.getAvailable();
                        if (!this.$system.getAvailable()) {
                            i2 = R.string.speech_system_none_note;
                        } else if (this.$system.getResponsive()) {
                            i2 = this.$system.getOnDevice() ? R.string.speech_system_note : R.string.speech_system_note_online;
                        } else {
                            i2 = R.string.speech_system_silent_note;
                        }
                        String strTr2 = UiTextKt.tr(i2, new Object[0]);
                        boolean z = this.$systemSelected;
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(this.$actions);
                        final SpeechPickActions speechPickActions = this.$actions;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SpeechModelScreenKt.C18201.C02951.invoke$lambda$1$lambda$0(speechPickActions);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        Function0 function0 = (Function0) objRememberedValue;
                        composer.endReplaceGroup();
                        final SystemCapability systemCapability = this.$system;
                        RowsKt.RadioRow(strTr, z, function0, strTr2, true, available, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1605729686, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt.SpeechModelContent.1.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope RadioRow, Composer composer2, int i3) {
                                Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
                                if ((i3 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1605729686, i3, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous>.<anonymous>.<anonymous> (SpeechModelScreen.kt:307)");
                                }
                                if (systemCapability.getUsable()) {
                                    composer2.startReplaceGroup(-1212966691);
                                    ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_ok, new Object[0]), PillTone.Ok, null, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                } else if (systemCapability.getAvailable()) {
                                    composer2.startReplaceGroup(-1212963610);
                                    ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_silent, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1212960636);
                                    ControlsKt.StatusPill(UiTextKt.tr(R.string.speech_tag_none, new Object[0]), PillTone.Neutral, null, composer2, 48, 4);
                                    composer2.endReplaceGroup();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, CpioConstants.C_ISBLK, 6, 960);
                        String strTr3 = UiTextKt.tr(R.string.models_off, new Object[0]);
                        boolean zAreEqual = Intrinsics.areEqual(this.$choice, SpeechChoice.Off.INSTANCE);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged2 = composer.changed(this.$actions);
                        final SpeechPickActions speechPickActions2 = this.$actions;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$SpeechModelContent$1$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SpeechModelScreenKt.C18201.C02951.invoke$lambda$3$lambda$2(speechPickActions2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.RadioRow(strTr3, zAreEqual, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_off_note, new Object[0]), null, composer, 0, 0, 1528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(SpeechPickActions speechPickActions) {
                        speechPickActions.getPick().invoke(SpeechChoice.Off.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:25:0x0115  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v2 */
                /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r7v7 */
                public final void invoke(Composer composer2, int i8) {
                    Object model;
                    MikaColors mikaColors;
                    SpeechPickActions speechPickActions;
                    Map<String, String> map;
                    ModelSetupUi modelSetupUi;
                    SpeechChoice speechChoice;
                    Modifier modifier;
                    Object obj;
                    if ((i8 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1269513042, i8, -1, "com.wangzan101.mika.voice.ui.SpeechModelContent.<anonymous> (SpeechModelScreen.kt:291)");
                    }
                    TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors7.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                    ?? r7 = 1;
                    Modifier modifier2 = null;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1142678555, true, new C02951(systemSpeech, z1110, actions, speech7), composer2, 54), composer2, 48, 1);
                    SpeechModelScreenKt.LiveRows(speech7, z118, z119, actions, composer2, 0);
                    composer2.startReplaceGroup(231371121);
                    List<SpeechOptions.Group> listGroups = SpeechOptions.INSTANCE.groups(ui.getProviders());
                    ModelSetupUi modelSetupUi2 = ui;
                    SpeechChoice speechChoice2 = speech7;
                    Map<String, String> map2 = probe;
                    MikaColors mikaColors2 = colors7;
                    SpeechPickActions speechPickActions2 = actions;
                    for (SpeechOptions.Group group : listGroups) {
                        Provider provider = group.getProvider();
                        boolean zAreEqual = Intrinsics.areEqual(modelSetupUi2.getSpeechTesting(), provider.getId());
                        RowsKt.GroupLabel(ModelsCopy.INSTANCE.providerName(provider), modifier2, composer2, 0, 2);
                        SpeechChoice.Provider provider2 = speechChoice2 instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) speechChoice2 : modifier2;
                        if (provider2 != 0) {
                            boolean zAreEqual2 = Intrinsics.areEqual(provider2.getProviderId(), provider.getId());
                            SpeechChoice.Provider provider3 = provider2;
                            if (!zAreEqual2) {
                                provider3 = modifier2;
                            }
                            if (provider3 != 0) {
                                model = provider3.getModel();
                            } else {
                                model = modifier2;
                            }
                        } else {
                            model = modifier2;
                        }
                        List<String> models = (model == null || group.getModels().contains(model)) ? group.getModels() : CollectionsKt.plus((Collection<? extends Object>) group.getModels(), model);
                        SpeechChoice speechChoice3 = speechChoice2;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(910335757, r7, new SpeechModelScreenKt$SpeechModelContent$1$2$1(models, provider, model, modelSetupUi2, speechPickActions2, zAreEqual), composer2, 54), composer2, 48, r7);
                        if (map2.get(provider.getId()) != null) {
                            composer2.startReplaceGroup(911159793);
                            String str = (String) MapsKt.getValue(map2, provider.getId());
                            composer2.startReplaceGroup(1849434622);
                            Object objRememberedValue = composer2.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue;
                            composer2.endReplaceGroup();
                            composer2.startReplaceGroup(5004770);
                            boolean zChangedInstance = composer2.changedInstance(bringIntoViewRequester);
                            Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                modifier = null;
                                obj = (Function2) new SpeechModelScreenKt$SpeechModelContent$1$2$2$1(bringIntoViewRequester, null);
                                composer2.updateRememberedValue(obj);
                            } else {
                                obj = objRememberedValue2;
                                modifier = null;
                            }
                            composer2.endReplaceGroup();
                            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer2, 0);
                            mikaColors = mikaColors2;
                            speechPickActions = speechPickActions2;
                            map = map2;
                            speechChoice = speechChoice3;
                            modelSetupUi = modelSetupUi2;
                            RowsKt.m9157FooterNoteFNF3uiM(str, TestTagKt.testTag(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester), "speech-pick-failed"), mikaColors2.getBad(), composer2, 0, 0);
                            composer2.endReplaceGroup();
                        } else {
                            mikaColors = mikaColors2;
                            speechPickActions = speechPickActions2;
                            map = map2;
                            modelSetupUi = modelSetupUi2;
                            speechChoice = speechChoice3;
                            modifier = null;
                            if (!zAreEqual || models.isEmpty()) {
                                composer2.startReplaceGroup(911657064);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(1830520837);
                                RowsKt.m9157FooterNoteFNF3uiM(ModelSetupCopy.INSTANCE.getTESTING(), TestTagKt.testTag(Modifier.INSTANCE, "speech-pick-running"), 0L, composer2, 48, 4);
                                composer2.endReplaceGroup();
                            }
                        }
                        modelSetupUi2 = modelSetupUi;
                        modifier2 = modifier;
                        map2 = map;
                        speechChoice2 = speechChoice;
                        mikaColors2 = mikaColors;
                        speechPickActions2 = speechPickActions;
                        r7 = 1;
                    }
                    composer2.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_footer, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i6 >> 6) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z8 = z5;
            z9 = z6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechModelScreenKt.SpeechModelContent$lambda$71(ui, probe, actions, onBack, z8, z9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LiveRows(final SpeechChoice speechChoice, final boolean z, final boolean z2, final SpeechPickActions speechPickActions, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1386309056);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(speechChoice) : composerStartRestartGroup.changedInstance(speechChoice) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(speechPickActions) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1386309056, i2, -1, "com.wangzan101.mika.voice.ui.LiveRows (SpeechModelScreen.kt:362)");
            }
            RowsKt.GroupLabel(UiTextKt.tr(R.string.speech_doubao_group, new Object[0]), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2037794285, true, new C18181(speechChoice, z, speechPickActions, z2), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechModelScreenKt.LiveRows$lambda$72(speechChoice, z, z2, speechPickActions, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$LiveRows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SpeechModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18181 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ SpeechPickActions $actions;
        final /* synthetic */ SpeechChoice $choice;
        final /* synthetic */ boolean $doubao;
        final /* synthetic */ boolean $funAsr;

        C18181(SpeechChoice speechChoice, boolean z, SpeechPickActions speechPickActions, boolean z2) {
            this.$choice = speechChoice;
            this.$doubao = z;
            this.$actions = speechPickActions;
            this.$funAsr = z2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SpeechPickActions speechPickActions, String str) {
            speechPickActions.getPick().invoke(new SpeechChoice.Doubao(str));
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            final String resourceId;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2037794285, i, -1, "com.wangzan101.mika.voice.ui.LiveRows.<anonymous> (SpeechModelScreen.kt:365)");
            }
            SpeechChoice speechChoice = this.$choice;
            String str = null;
            SpeechChoice.Doubao doubao = speechChoice instanceof SpeechChoice.Doubao ? (SpeechChoice.Doubao) speechChoice : null;
            if (doubao == null || (resourceId = doubao.getResourceId()) == null) {
                resourceId = DoubaoProtocol.DURATION;
            }
            boolean z = this.$doubao && (this.$choice instanceof SpeechChoice.Doubao);
            String strTr = UiTextKt.tr(R.string.speech_doubao_model, new Object[0]);
            String strTr2 = z ? UiTextKt.tr(R.string.speech_doubao_configured, UiTextKt.tr(SpeechModelScreenKt.planName(resourceId), new Object[0])) : UiTextKt.tr(R.string.speech_doubao_note, new Object[0]);
            boolean z2 = this.$doubao;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$actions) | composer.changed(resourceId);
            final SpeechPickActions speechPickActions = this.$actions;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$LiveRows$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SpeechModelScreenKt.C18181.invoke$lambda$1$lambda$0(speechPickActions, resourceId);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            LiveSpeechSetupKt.LiveServiceRow(strTr, strTr2, z, z2, true, "speech-doubao-edit", (Function0) objRememberedValue, this.$actions.getOpenDoubao(), composer, 221184);
            SpeechChoice speechChoice2 = this.$choice;
            if (speechChoice2 instanceof SpeechChoice.FunAsr) {
                str = LiveSpeechSetupKt.funAsrTabName(FunAsrTab.Local) + " · " + FunAsrProtocol.INSTANCE.hostOf(((SpeechChoice.FunAsr) this.$choice).getUrl());
            } else if (speechChoice2 instanceof SpeechChoice.Bailian) {
                str = LiveSpeechSetupKt.funAsrTabName(FunAsrTab.INSTANCE.of(this.$choice)) + " · " + ((SpeechChoice.Bailian) this.$choice).getModel();
            }
            LiveSpeechSetupKt.LiveServiceRow(UiTextKt.tr(R.string.speech_funasr_service, new Object[0]), str == null ? UiTextKt.tr(R.string.speech_funasr_choose_note, new Object[0]) : str, str != null, this.$funAsr, false, "speech-funasr-edit", this.$actions.getUseFunAsr(), this.$actions.getOpenFunAsr(), composer, 221184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int planName(String str) {
        return Intrinsics.areEqual(str, DoubaoProtocol.CONCURRENT) ? R.string.speech_doubao_concurrent : R.string.speech_doubao_duration;
    }

    public static final void DoubaoSetupPage(final SpeechChoice choice, final boolean z, final SpeechPickActions actions, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        String resourceId;
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1530322229);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(choice) : composerStartRestartGroup.changedInstance(choice) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(actions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1530322229, i3, -1, "com.wangzan101.mika.voice.ui.DoubaoSetupPage (SpeechModelScreen.kt:394)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                SpeechChoice.Doubao doubao = choice instanceof SpeechChoice.Doubao ? (SpeechChoice.Doubao) choice : null;
                if (doubao == null || (resourceId = doubao.getResourceId()) == null) {
                    resourceId = DoubaoProtocol.DURATION;
                }
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(resourceId, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(UiTextKt.tr(R.string.speech_doubao_model, new Object[0]), onBack, ComposableLambdaKt.rememberComposableLambda(-871734291, true, new AnonymousClass1(colors, z, StringsKt.isBlank(DoubaoSetupPage$lambda$77(mutableState2)) && StringsKt.isBlank(DoubaoSetupPage$lambda$80(mutableState3)) && StringsKt.isBlank(DoubaoSetupPage$lambda$83(mutableState4)), actions, new DoubaoCredentials(DoubaoSetupPage$lambda$74(mutableState) ? "" : StringsKt.trim((CharSequence) DoubaoSetupPage$lambda$77(mutableState2)).toString(), DoubaoSetupPage$lambda$74(mutableState) ? StringsKt.trim((CharSequence) DoubaoSetupPage$lambda$80(mutableState3)).toString() : "", DoubaoSetupPage$lambda$74(mutableState) ? StringsKt.trim((CharSequence) DoubaoSetupPage$lambda$83(mutableState4)).toString() : ""), mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6), composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechModelScreenKt.DoubaoSetupPage$lambda$91(choice, z, actions, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DoubaoSetupPage$lambda$74(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DoubaoSetupPage$lambda$75(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DoubaoSetupPage$lambda$77(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DoubaoSetupPage$lambda$80(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DoubaoSetupPage$lambda$83(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DoubaoSetupPage$lambda$86(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DoubaoSetupPage$lambda$89(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DoubaoSetupPage$lambda$90(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechModelScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ SpeechPickActions $actions;
        final /* synthetic */ MutableState<String> $appId$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ boolean $configured;
        final /* synthetic */ DoubaoCredentials $credentials;
        final /* synthetic */ MutableState<Boolean> $failed$delegate;
        final /* synthetic */ MutableState<String> $key$delegate;
        final /* synthetic */ MutableState<Boolean> $legacy$delegate;
        final /* synthetic */ MutableState<String> $resource$delegate;
        final /* synthetic */ MutableState<String> $token$delegate;
        final /* synthetic */ boolean $unchanged;

        AnonymousClass1(MikaColors mikaColors, boolean z, boolean z2, SpeechPickActions speechPickActions, DoubaoCredentials doubaoCredentials, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6) {
            this.$c = mikaColors;
            this.$configured = z;
            this.$unchanged = z2;
            this.$actions = speechPickActions;
            this.$credentials = doubaoCredentials;
            this.$legacy$delegate = mutableState;
            this.$key$delegate = mutableState2;
            this.$appId$delegate = mutableState3;
            this.$token$delegate = mutableState4;
            this.$resource$delegate = mutableState5;
            this.$failed$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, int i) {
            SpeechModelScreenKt.DoubaoSetupPage$lambda$75(mutableState, i == 1);
            SpeechModelScreenKt.DoubaoSetupPage$lambda$78(mutableState2, "");
            SpeechModelScreenKt.DoubaoSetupPage$lambda$81(mutableState3, "");
            SpeechModelScreenKt.DoubaoSetupPage$lambda$84(mutableState4, "");
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SpeechModelScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $appId$delegate;
            final /* synthetic */ MutableState<String> $key$delegate;
            final /* synthetic */ MutableState<Boolean> $legacy$delegate;
            final /* synthetic */ MutableState<String> $token$delegate;

            AnonymousClass2(MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4) {
                this.$legacy$delegate = mutableState;
                this.$appId$delegate = mutableState2;
                this.$token$delegate = mutableState3;
                this.$key$delegate = mutableState4;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SpeechModelScreenKt.DoubaoSetupPage$lambda$81(mutableState, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SpeechModelScreenKt.DoubaoSetupPage$lambda$84(mutableState, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(790417338, i, -1, "com.wangzan101.mika.voice.ui.DoubaoSetupPage.<anonymous>.<anonymous> (SpeechModelScreen.kt:413)");
                }
                if (SpeechModelScreenKt.DoubaoSetupPage$lambda$74(this.$legacy$delegate)) {
                    composer.startReplaceGroup(-1982733012);
                    String strDoubaoSetupPage$lambda$80 = SpeechModelScreenKt.DoubaoSetupPage$lambda$80(this.$appId$delegate);
                    composer.startReplaceGroup(5004770);
                    final MutableState<String> mutableState = this.$appId$delegate;
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SpeechModelScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    float f = 110;
                    RowsKt.m9160InputRowzpcZPOU("App ID", strDoubaoSetupPage$lambda$80, (Function1) objRememberedValue, UiTextKt.tr(R.string.speech_doubao_enter_app, new Object[0]), true, 0, false, Dp.m6302constructorimpl(f), null, null, null, null, null, composer, 12607878, 0, 8032);
                    String strDoubaoSetupPage$lambda$83 = SpeechModelScreenKt.DoubaoSetupPage$lambda$83(this.$token$delegate);
                    composer.startReplaceGroup(5004770);
                    final MutableState<String> mutableState2 = this.$token$delegate;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SpeechModelScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9160InputRowzpcZPOU("Access Token", strDoubaoSetupPage$lambda$83, (Function1) objRememberedValue2, UiTextKt.tr(R.string.speech_doubao_enter_key, new Object[0]), false, 0, true, Dp.m6302constructorimpl(f), null, null, null, null, null, composer, 14156166, 0, 7984);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1982449238);
                    String strDoubaoSetupPage$lambda$77 = SpeechModelScreenKt.DoubaoSetupPage$lambda$77(this.$key$delegate);
                    composer.startReplaceGroup(5004770);
                    final MutableState<String> mutableState3 = this.$key$delegate;
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SpeechModelScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9160InputRowzpcZPOU("API Key", strDoubaoSetupPage$lambda$77, (Function1) objRememberedValue3, UiTextKt.tr(R.string.speech_doubao_enter_key, new Object[0]), true, 0, true, Dp.m6302constructorimpl(110), null, null, null, null, null, composer, 14180742, 0, 7968);
                    composer.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SpeechModelScreenKt.DoubaoSetupPage$lambda$78(mutableState, it);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: SpeechModelScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $resource$delegate;

            AnonymousClass3(MutableState<String> mutableState) {
                this.$resource$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                SpeechModelScreenKt.DoubaoSetupPage$lambda$87(mutableState, DoubaoProtocol.DURATION);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1624154973, i, -1, "com.wangzan101.mika.voice.ui.DoubaoSetupPage.<anonymous>.<anonymous> (SpeechModelScreen.kt:422)");
                }
                String strTr = UiTextKt.tr(R.string.speech_doubao_duration, new Object[0]);
                boolean zAreEqual = Intrinsics.areEqual(SpeechModelScreenKt.DoubaoSetupPage$lambda$86(this.$resource$delegate), DoubaoProtocol.DURATION);
                String strTr2 = UiTextKt.tr(R.string.speech_doubao_duration_note, new Object[0]);
                composer.startReplaceGroup(5004770);
                final MutableState<String> mutableState = this.$resource$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SpeechModelScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strTr, zAreEqual, (Function0) objRememberedValue, null, true, false, null, null, null, strTr2, null, composer, 24960, 0, 1512);
                String strTr3 = UiTextKt.tr(R.string.speech_doubao_concurrent, new Object[0]);
                boolean zAreEqual2 = Intrinsics.areEqual(SpeechModelScreenKt.DoubaoSetupPage$lambda$86(this.$resource$delegate), DoubaoProtocol.CONCURRENT);
                composer.startReplaceGroup(5004770);
                final MutableState<String> mutableState2 = this.$resource$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SpeechModelScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$3$lambda$2(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strTr3, zAreEqual2, (Function0) objRememberedValue2, null, false, false, null, null, null, UiTextKt.tr(R.string.speech_doubao_concurrent_note, new Object[0]), null, composer, 384, 0, 1528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
                SpeechModelScreenKt.DoubaoSetupPage$lambda$87(mutableState, DoubaoProtocol.CONCURRENT);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(boolean z, boolean z2, SpeechPickActions speechPickActions, DoubaoCredentials doubaoCredentials, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (!z || !z2) {
                    speechPickActions.getSaveDoubao().invoke(doubaoCredentials.getApiKey(), doubaoCredentials.getAppId(), doubaoCredentials.getAccessKey(), SpeechModelScreenKt.DoubaoSetupPage$lambda$86(mutableState));
                } else {
                    speechPickActions.getUseDoubao().invoke(SpeechModelScreenKt.DoubaoSetupPage$lambda$86(mutableState));
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            SpeechModelScreenKt.DoubaoSetupPage$lambda$90(mutableState2, Result.m9755isFailureimpl(objM9749constructorimpl));
            SpeechModelScreenKt.DoubaoSetupPage$lambda$78(mutableState3, "");
            SpeechModelScreenKt.DoubaoSetupPage$lambda$81(mutableState4, "");
            SpeechModelScreenKt.DoubaoSetupPage$lambda$84(mutableState5, "");
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-871734291, i, -1, "com.wangzan101.mika.voice.ui.DoubaoSetupPage.<anonymous> (SpeechModelScreen.kt:405)");
            }
            float f = 4;
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_doubao_setup_hint, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), 5, null), this.$c.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            RowsKt.GroupLabel(UiTextKt.tr(R.string.speech_doubao_credentials, new Object[0]), null, composer, 0, 2);
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.speech_doubao_new, new Object[0]), UiTextKt.tr(R.string.speech_doubao_legacy, new Object[0])});
            boolean zDoubaoSetupPage$lambda$74 = SpeechModelScreenKt.DoubaoSetupPage$lambda$74(this.$legacy$delegate);
            composer.startReplaceGroup(-1224400529);
            final MutableState<Boolean> mutableState = this.$legacy$delegate;
            final MutableState<String> mutableState2 = this.$key$delegate;
            final MutableState<String> mutableState3 = this.$appId$delegate;
            final MutableState<String> mutableState4 = this.$token$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeechModelScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState, mutableState2, mutableState3, mutableState4, ((Integer) obj).intValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            float f2 = 8;
            ControlsKt.SegmentedControl(listListOf, zDoubaoSetupPage$lambda$74 ? 1 : 0, (Function1) objRememberedValue, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f2), 7, null), null, composer, 3456, 16);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(790417338, true, new AnonymousClass2(this.$legacy$delegate, this.$appId$delegate, this.$token$delegate, this.$key$delegate), composer, 54), composer, 48, 1);
            RowsKt.GroupLabel(UiTextKt.tr(R.string.speech_doubao_plan, new Object[0]), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1624154973, true, new AnonymousClass3(this.$resource$delegate), composer, 54), composer, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_doubao_privacy, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            String strTr = UiTextKt.tr(R.string.speech_doubao_save, new Object[0]);
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$configured) | composer.changed(this.$unchanged) | composer.changed(this.$actions) | composer.changed(this.$credentials);
            final boolean z = this.$configured;
            final boolean z2 = this.$unchanged;
            final SpeechPickActions speechPickActions = this.$actions;
            final DoubaoCredentials doubaoCredentials = this.$credentials;
            final MutableState<String> mutableState5 = this.$resource$delegate;
            final MutableState<Boolean> mutableState6 = this.$failed$delegate;
            final MutableState<String> mutableState7 = this.$key$delegate;
            final MutableState<String> mutableState8 = this.$appId$delegate;
            final MutableState<String> mutableState9 = this.$token$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.SpeechModelScreenKt$DoubaoSetupPage$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SpeechModelScreenKt.AnonymousClass1.invoke$lambda$4$lambda$3(z, z2, speechPickActions, doubaoCredentials, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strTr, function0, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), "speech-doubao-save"), null, null, this.$credentials.getValid() || (this.$configured && this.$unchanged), composer, 384, 24);
            composer.startReplaceGroup(-217958888);
            if (SpeechModelScreenKt.DoubaoSetupPage$lambda$89(this.$failed$delegate)) {
                RowsKt.m9157FooterNoteFNF3uiM(UiTextKt.tr(R.string.speech_doubao_save_failed, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), this.$c.getBad(), composer, 48, 0);
            }
            composer.endReplaceGroup();
            if (this.$configured) {
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                SpeechPickActions speechPickActions2 = this.$actions;
                MikaColors mikaColors = this.$c;
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM687paddingqDBjuR0$default);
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
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.speech_doubao_remove, new Object[0]), TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(ClickableKt.m271clickableXHw0xAI$default(ClipKt.clip(Modifier.INSTANCE, MikaShapes.INSTANCE.getPill()), false, null, null, speechPickActions2.getClearDoubao(), 7, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12)), "speech-doubao-remove"), mikaColors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 0, 1572864, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelSetupUi SpeechModelScreen$lambda$25(State<ModelSetupUi> state) {
        return state.getValue();
    }

    private static final Map<String, String> SpeechModelScreen$lambda$26(State<? extends Map<String, String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DoubaoSetupPage$lambda$78(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DoubaoSetupPage$lambda$81(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DoubaoSetupPage$lambda$84(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DoubaoSetupPage$lambda$87(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
