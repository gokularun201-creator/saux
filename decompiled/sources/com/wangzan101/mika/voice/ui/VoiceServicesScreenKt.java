package com.wangzan101.mika.voice.ui;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.MapSaverKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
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
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.OpenAiCallProtocol;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.ui.models.ModelsCopy;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.model.ProviderVoiceOffers;
import com.wangzan101.mika.voice.model.SttSelection;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.TtsSelectionController;
import com.wangzan101.mika.voice.model.VendorField;
import com.wangzan101.mika.voice.model.VoiceAccount;
import com.wangzan101.mika.voice.model.VoiceAccountManager;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceCatalogStore;
import com.wangzan101.mika.voice.model.VoiceCredentialStore;
import com.wangzan101.mika.voice.model.VoiceListRefresh;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelLists;
import com.wangzan101.mika.voice.model.VoiceModelOrigin;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceModelRefresher;
import com.wangzan101.mika.voice.model.VoicePreset;
import com.wangzan101.mika.voice.model.VoicePresetPlan;
import com.wangzan101.mika.voice.model.VoicePresets;
import com.wangzan101.mika.voice.model.VoiceService;
import com.wangzan101.mika.voice.model.VoiceVendor;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\tH\u0002\u001a\u001b\u0010\u000e\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0003¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0003¢\u0006\u0002\u0010\u0017\u001a{\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00152\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00010\u001e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010#\u001aU\u0010&\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u001eH\u0003¢\u0006\u0002\u0010-\u001aI\u0010.\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u0002022\u0006\u0010)\u001a\u00020*2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\u001eH\u0003¢\u0006\u0002\u00103\u001aG\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\t2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u001e2\u0006\u00109\u001a\u00020\tH\u0001¢\u0006\u0002\u0010:\u001a\u0015\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0003¢\u0006\u0002\u0010=\u001a\u0015\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tH\u0003¢\u0006\u0002\u0010=\u001a7\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u001f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00010\u001eH\u0003¢\u0006\u0002\u0010D\u001a7\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\"2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00010\u001eH\u0003¢\u0006\u0002\u0010G\u001aA\u0010H\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010J\u001a\u00020K2\u0006\u0010)\u001a\u00020*2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010M\"\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\u0010\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0015X\u008a\u0084\u0002²\u0006\f\u0010O\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010P\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010Q\u001a\u0004\u0018\u00010\"X\u008a\u008e\u0002²\u0006\u0012\u0010R\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020TX\u008a\u008e\u0002²\u0006\f\u0010U\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\tX\u008a\u008e\u0002²\u0006\f\u0010V\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\\\u001a\u00020\tX\u008a\u008e\u0002²\u0006\f\u0010V\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\u0016\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020_0^X\u008a\u0084\u0002"}, d2 = {"VoiceServicesScreen", "", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "onBack", "Lkotlin/Function0;", "onOpenCustom", "(Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "encodeRef", "", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "decodeRef", "text", "capabilityLine", "caps", "", "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "(Ljava/util/Collection;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "modelCountLine", "models", "", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "ServiceList", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "providers", "Lcom/wangzan101/mika/settings/Provider;", "onVendor", "Lkotlin/Function1;", "Lcom/wangzan101/mika/voice/model/VoiceVendor;", "onService", "onPreset", "Lcom/wangzan101/mika/voice/ui/PresetKind;", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "listedThisRun", "", "VendorDetail", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "onChangeKey", "onTest", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Lcom/wangzan101/mika/voice/model/VoiceService;Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "VendorModelRow", ProviderStore.USE_MODEL, "cap", "first", "", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Lcom/wangzan101/mika/voice/model/VoiceModel;Lcom/wangzan101/mika/voice/model/VoiceCapability;ZLcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "TextEntryDialog", TerminalActivity.EXTRA_TITLE, "label", "onDismiss", "onConfirm", "tag", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "vendorFieldLabel", "key", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "regionLabel", "choice", "VendorForm", "vendor", "onSave", "Lcom/wangzan101/mika/voice/model/VoicePresetPlan;", "(Lcom/wangzan101/mika/voice/model/VoiceVendor;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PresetForm", "kind", "(Lcom/wangzan101/mika/voice/ui/PresetKind;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PresetResult", "refs", "viewModel", "Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;", "onDone", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Ljava/util/List;Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "vendorForm", "detail", "preset", "saved", "list", "Lcom/wangzan101/mika/voice/ui/ListUi;", "adding", "error", VoiceVendors.F_API_KEY, "name", ImagesContract.URL, "sttModel", "ttsModel", "rtModel", "probes", "", "Lcom/wangzan101/mika/voice/ui/VoiceProbeUi;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceServicesScreenKt {
    private static final Set<String> listedThisRun = new LinkedHashSet();

    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VoiceCapability.values().length];
            try {
                iArr[VoiceCapability.STT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VoiceCapability.TTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VoiceCapability.REALTIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PresetKind.values().length];
            try {
                iArr2[PresetKind.Compatible.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PresetKind.SelfHosted.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetForm$lambda$119(PresetKind presetKind, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        PresetForm(presetKind, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PresetResult$lambda$121(VoiceCatalogSnapshot voiceCatalogSnapshot, List list, VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelEnvironment voiceModelEnvironment, Function0 function0, int i, Composer composer, int i2) {
        PresetResult(voiceCatalogSnapshot, list, voiceCatalogViewModel, voiceModelEnvironment, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceList$lambda$53(VoiceCatalogSnapshot voiceCatalogSnapshot, List list, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function0 function4, int i, Composer composer, int i2) {
        ServiceList(voiceCatalogSnapshot, list, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextEntryDialog$lambda$76(String str, String str2, Function0 function0, Function1 function1, String str3, int i, Composer composer, int i2) {
        TextEntryDialog(str, str2, function0, function1, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorDetail$lambda$69(VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceService voiceService, VoiceModelEnvironment voiceModelEnvironment, Function0 function0, Function0 function1, Function1 function2, int i, Composer composer, int i2) {
        VendorDetail(voiceCatalogSnapshot, voiceService, voiceModelEnvironment, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorForm$lambda$91(VoiceVendor voiceVendor, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        VendorForm(voiceVendor, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorModelRow$lambda$71(VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceModel voiceModel, VoiceCapability voiceCapability, boolean z, VoiceModelEnvironment voiceModelEnvironment, Function1 function1, int i, Composer composer, int i2) {
        VendorModelRow(voiceCatalogSnapshot, voiceModel, voiceCapability, z, voiceModelEnvironment, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$42(ProviderStore providerStore, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        VoiceServicesScreen(providerStore, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:180:0x050e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r1v29, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v40, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [com.wangzan101.mika.voice.model.VoiceVendor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v23 */
    public static final void VoiceServicesScreen(final ProviderStore store, final Function0<Unit> onBack, Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        ArrayList arrayList;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableState mutableState3;
        boolean z;
        Function0<Unit> function1;
        Object next;
        Function0<Unit> function2;
        Object obj;
        ?? r1;
        ?? r2;
        final Function0<Unit> onOpenCustom = function0;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onOpenCustom, "onOpenCustom");
        ?? StartRestartGroup = composer.startRestartGroup(-160496473);
        if ((i & 6) == 0) {
            i2 = (StartRestartGroup.changedInstance(store) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= StartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= StartRestartGroup.changedInstance(onOpenCustom) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && StartRestartGroup.getSkipping()) {
            StartRestartGroup.skipToGroupEnd();
            r2 = StartRestartGroup;
            i = i;
            onOpenCustom = onOpenCustom;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-160496473, i3, -1, "com.wangzan101.mika.voice.ui.VoiceServicesScreen (VoiceServicesScreen.kt:85)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(StartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = StartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(StartRestartGroup);
            Context context = (Context) objConsume;
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = StartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = VoiceModelEnvironment.INSTANCE.get(context);
                StartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            VoiceModelEnvironment voiceModelEnvironment = (VoiceModelEnvironment) objRememberedValue;
            StartRestartGroup.endReplaceGroup();
            VoiceCatalogViewModel voiceCatalogViewModelRememberVoiceCatalogViewModel = VoiceSetupKt.rememberVoiceCatalogViewModel(voiceModelEnvironment, StartRestartGroup, 0);
            State stateCollectAsState = SnapshotStateKt.collectAsState(voiceModelEnvironment.getCatalog().getState(), null, StartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(store.getProviders(), null, StartRestartGroup, 0, 1);
            Object[] objArr = new Object[0];
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = StartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.VoiceServicesScreen$lambda$4$lambda$3();
                    }
                };
                StartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            StartRestartGroup.endReplaceGroup();
            MutableState mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, (Composer) StartRestartGroup, 3072, 6);
            Object[] objArr2 = new Object[0];
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = StartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.VoiceServicesScreen$lambda$8$lambda$7();
                    }
                };
                StartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            StartRestartGroup.endReplaceGroup();
            MutableState mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue3, (Composer) StartRestartGroup, 3072, 6);
            Object[] objArr3 = new Object[0];
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = StartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.VoiceServicesScreen$lambda$12$lambda$11();
                    }
                };
                StartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            StartRestartGroup.endReplaceGroup();
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue4, (Composer) StartRestartGroup, 3072, 6);
            Object[] objArr4 = new Object[0];
            StartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = StartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.VoiceServicesScreen$lambda$16$lambda$15();
                    }
                };
                StartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            StartRestartGroup.endReplaceGroup();
            MutableState mutableState7 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue5, (Composer) StartRestartGroup, 3072, 6);
            List<String> listVoiceServicesScreen$lambda$17 = VoiceServicesScreen$lambda$17(mutableState7);
            if (listVoiceServicesScreen$lambda$17 != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listVoiceServicesScreen$lambda$17.iterator();
                while (it.hasNext()) {
                    VoiceModelRef voiceModelRefDecodeRef = decodeRef((String) it.next());
                    if (voiceModelRefDecodeRef != null) {
                        arrayList2.add(voiceModelRefDecodeRef);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            StartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = StartRestartGroup.changedInstance(arrayList) | StartRestartGroup.changed(mutableState7) | StartRestartGroup.changed(mutableState6) | StartRestartGroup.changed(mutableState4) | StartRestartGroup.changed(mutableState5) | ((i3 & 112) == 32);
            Object objRememberedValue6 = StartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                final ArrayList arrayList3 = arrayList;
                mutableState = mutableState7;
                mutableState2 = mutableState4;
                mutableState3 = mutableState5;
                z = true;
                function1 = null;
                Function0 function3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.VoiceServicesScreen$lambda$20$lambda$19(arrayList3, onBack, mutableState, mutableState6, mutableState2, mutableState3);
                    }
                };
                StartRestartGroup.updateRememberedValue(function3);
                objRememberedValue6 = function3;
            } else {
                mutableState = mutableState7;
                mutableState2 = mutableState4;
                mutableState3 = mutableState5;
                z = true;
                function1 = null;
            }
            final Function0 function4 = (Function0) objRememberedValue6;
            StartRestartGroup.endReplaceGroup();
            boolean z2 = (VoiceServicesScreen$lambda$5(mutableState2) == null && VoiceServicesScreen$lambda$9(mutableState3) == null && VoiceServicesScreen$lambda$13(mutableState6) == null && arrayList == null) ? false : z;
            StartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = StartRestartGroup.changed(function4);
            Object objRememberedValue7 = StartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.VoiceServicesScreen$lambda$23$lambda$22(function4);
                    }
                };
                StartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            StartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(z2, (Function0) objRememberedValue7, StartRestartGroup, 0, 0);
            if (arrayList != null) {
                StartRestartGroup.startReplaceGroup(381760949);
                VoiceCatalogSnapshot voiceCatalogSnapshotVoiceServicesScreen$lambda$1 = VoiceServicesScreen$lambda$1(stateCollectAsState);
                StartRestartGroup.startReplaceGroup(-1224400529);
                final MutableState mutableState8 = mutableState3;
                final MutableState mutableState9 = mutableState;
                final MutableState mutableState10 = mutableState2;
                boolean zChanged2 = StartRestartGroup.changed(mutableState8) | StartRestartGroup.changedInstance(arrayList) | StartRestartGroup.changed(mutableState9) | StartRestartGroup.changed(mutableState6) | StartRestartGroup.changed(mutableState10);
                Object objRememberedValue8 = StartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    final ArrayList arrayList4 = arrayList;
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceServicesScreenKt.VoiceServicesScreen$lambda$25$lambda$24(arrayList4, mutableState8, mutableState9, mutableState6, mutableState10);
                        }
                    };
                    StartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                StartRestartGroup.endReplaceGroup();
                PresetResult(voiceCatalogSnapshotVoiceServicesScreen$lambda$1, arrayList, voiceCatalogViewModelRememberVoiceCatalogViewModel, voiceModelEnvironment, (Function0) objRememberedValue8, StartRestartGroup, 0);
                StartRestartGroup.endReplaceGroup();
            } else {
                final MutableState mutableState11 = mutableState3;
                final MutableState mutableState12 = mutableState;
                final MutableState mutableState13 = mutableState2;
                if (VoiceServicesScreen$lambda$13(mutableState6) != null) {
                    StartRestartGroup.startReplaceGroup(381769240);
                    PresetKind presetKindVoiceServicesScreen$lambda$13 = VoiceServicesScreen$lambda$13(mutableState6);
                    if (presetKindVoiceServicesScreen$lambda$13 == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    StartRestartGroup.startReplaceGroup(-1633490746);
                    boolean zChangedInstance2 = StartRestartGroup.changedInstance(voiceModelEnvironment) | StartRestartGroup.changed(mutableState12);
                    VoiceServicesScreenKt$VoiceServicesScreen$3$1 voiceServicesScreenKt$VoiceServicesScreen$3$1RememberedValue = StartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || voiceServicesScreenKt$VoiceServicesScreen$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        voiceServicesScreenKt$VoiceServicesScreen$3$1RememberedValue = new VoiceServicesScreenKt$VoiceServicesScreen$3$1(voiceModelEnvironment, mutableState12);
                        StartRestartGroup.updateRememberedValue(voiceServicesScreenKt$VoiceServicesScreen$3$1RememberedValue);
                    }
                    StartRestartGroup.endReplaceGroup();
                    PresetForm(presetKindVoiceServicesScreen$lambda$13, function4, (Function1) ((KFunction) voiceServicesScreenKt$VoiceServicesScreen$3$1RememberedValue), StartRestartGroup, 0);
                    StartRestartGroup.endReplaceGroup();
                } else if (VoiceServicesScreen$lambda$5(mutableState13) != null) {
                    StartRestartGroup.startReplaceGroup(-1049974691);
                    VoiceVendors voiceVendors = VoiceVendors.INSTANCE;
                    String strVoiceServicesScreen$lambda$5 = VoiceServicesScreen$lambda$5(mutableState13);
                    if (strVoiceServicesScreen$lambda$5 == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    VoiceVendor voiceVendorById = voiceVendors.byId(strVoiceServicesScreen$lambda$5);
                    if (voiceVendorById == null) {
                        obj = function1;
                    } else {
                        StartRestartGroup.startReplaceGroup(-1633490746);
                        boolean zChangedInstance3 = StartRestartGroup.changedInstance(voiceModelEnvironment) | StartRestartGroup.changed(mutableState12);
                        VoiceServicesScreenKt$VoiceServicesScreen$4$1$1 voiceServicesScreenKt$VoiceServicesScreen$4$1$1RememberedValue = StartRestartGroup.rememberedValue();
                        if (zChangedInstance3 || voiceServicesScreenKt$VoiceServicesScreen$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            voiceServicesScreenKt$VoiceServicesScreen$4$1$1RememberedValue = new VoiceServicesScreenKt$VoiceServicesScreen$4$1$1(voiceModelEnvironment, mutableState12);
                            StartRestartGroup.updateRememberedValue(voiceServicesScreenKt$VoiceServicesScreen$4$1$1RememberedValue);
                        }
                        StartRestartGroup.endReplaceGroup();
                        VendorForm(voiceVendorById, function4, (Function1) ((KFunction) voiceServicesScreenKt$VoiceServicesScreen$4$1$1RememberedValue), StartRestartGroup, 0);
                        Unit unit = Unit.INSTANCE;
                        obj = Unit.INSTANCE;
                    }
                    if (obj == null) {
                        function4.invoke();
                    }
                    StartRestartGroup.endReplaceGroup();
                } else {
                    if (VoiceServicesScreen$lambda$9(mutableState11) != null) {
                        StartRestartGroup.startReplaceGroup(-1049844615);
                        Iterator it2 = VoiceServicesScreen$lambda$1(stateCollectAsState).getServices().iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = function1;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((VoiceService) next).getId(), VoiceServicesScreen$lambda$9(mutableState11)));
                        VoiceService voiceService = (VoiceService) next;
                        if (voiceService == null) {
                            function4.invoke();
                        } else {
                            VoiceCatalogSnapshot voiceCatalogSnapshotVoiceServicesScreen$lambda$2 = VoiceServicesScreen$lambda$1(stateCollectAsState);
                            VoiceVendor voiceVendorForService = VoiceVendors.INSTANCE.forService(voiceService.getId());
                            final ?? r7 = (voiceVendorForService == null || !voiceVendorForService.builds(voiceService.getId())) ? function1 : voiceVendorForService;
                            StartRestartGroup.startReplaceGroup(381784851);
                            if (r7 == 0) {
                                function2 = function1;
                            } else {
                                StartRestartGroup.startReplaceGroup(-1633490746);
                                boolean zChanged3 = StartRestartGroup.changed(mutableState13) | StartRestartGroup.changedInstance(r7);
                                Object objRememberedValue9 = StartRestartGroup.rememberedValue();
                                if (zChanged3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return VoiceServicesScreenKt.VoiceServicesScreen$lambda$33$lambda$32$lambda$31(r7, mutableState13);
                                        }
                                    };
                                    StartRestartGroup.updateRememberedValue(objRememberedValue9);
                                }
                                function2 = (Function0) objRememberedValue9;
                                StartRestartGroup.endReplaceGroup();
                            }
                            StartRestartGroup.endReplaceGroup();
                            Function0<Unit> function5 = function2 == null ? onOpenCustom : function2;
                            StartRestartGroup.startReplaceGroup(5004770);
                            boolean zChanged4 = StartRestartGroup.changed(mutableState12);
                            Object objRememberedValue10 = StartRestartGroup.rememberedValue();
                            if (zChanged4 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return VoiceServicesScreenKt.VoiceServicesScreen$lambda$35$lambda$34(mutableState12, (VoiceModelRef) obj2);
                                    }
                                };
                                StartRestartGroup.updateRememberedValue(objRememberedValue10);
                            }
                            StartRestartGroup.endReplaceGroup();
                            VendorDetail(voiceCatalogSnapshotVoiceServicesScreen$lambda$2, voiceService, voiceModelEnvironment, function4, function5, (Function1) objRememberedValue10, StartRestartGroup, 0);
                        }
                        StartRestartGroup.endReplaceGroup();
                    } else {
                        StartRestartGroup.startReplaceGroup(381789737);
                        VoiceCatalogSnapshot voiceCatalogSnapshotVoiceServicesScreen$lambda$3 = VoiceServicesScreen$lambda$1(stateCollectAsState);
                        List<Provider> listVoiceServicesScreen$lambda$2 = VoiceServicesScreen$lambda$2(stateCollectAsState2);
                        StartRestartGroup.startReplaceGroup(5004770);
                        boolean zChanged5 = StartRestartGroup.changed(mutableState13);
                        Object objRememberedValue11 = StartRestartGroup.rememberedValue();
                        if (zChanged5 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return VoiceServicesScreenKt.VoiceServicesScreen$lambda$37$lambda$36(mutableState13, (VoiceVendor) obj2);
                                }
                            };
                            StartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        Function1 function6 = (Function1) objRememberedValue11;
                        StartRestartGroup.endReplaceGroup();
                        StartRestartGroup.startReplaceGroup(5004770);
                        boolean zChanged6 = StartRestartGroup.changed(mutableState11);
                        Object objRememberedValue12 = StartRestartGroup.rememberedValue();
                        if (zChanged6 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return VoiceServicesScreenKt.VoiceServicesScreen$lambda$39$lambda$38(mutableState11, (String) obj2);
                                }
                            };
                            StartRestartGroup.updateRememberedValue(objRememberedValue12);
                        }
                        Function1 function7 = (Function1) objRememberedValue12;
                        StartRestartGroup.endReplaceGroup();
                        StartRestartGroup.startReplaceGroup(5004770);
                        boolean zChanged7 = StartRestartGroup.changed(mutableState6);
                        Object objRememberedValue13 = StartRestartGroup.rememberedValue();
                        if (zChanged7 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue13 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda22
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return VoiceServicesScreenKt.VoiceServicesScreen$lambda$41$lambda$40(mutableState6, (PresetKind) obj2);
                                }
                            };
                            StartRestartGroup.updateRememberedValue(objRememberedValue13);
                        }
                        StartRestartGroup.endReplaceGroup();
                        ?? r3 = StartRestartGroup;
                        ServiceList(voiceCatalogSnapshotVoiceServicesScreen$lambda$3, listVoiceServicesScreen$lambda$2, function4, function6, function7, (Function1) objRememberedValue13, function0, r3, (i3 << 12) & 3670016);
                        r3.endReplaceGroup();
                        r1 = r3;
                    }
                    r2 = r1;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        r2 = r1;
                    }
                }
            }
            r1 = StartRestartGroup;
            r2 = r1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                r2 = r1;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = r2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return VoiceServicesScreenKt.VoiceServicesScreen$lambda$42(store, onBack, onOpenCustom, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState VoiceServicesScreen$lambda$4$lambda$3() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String VoiceServicesScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState VoiceServicesScreen$lambda$8$lambda$7() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String VoiceServicesScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState VoiceServicesScreen$lambda$12$lambda$11() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final PresetKind VoiceServicesScreen$lambda$13(MutableState<PresetKind> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState VoiceServicesScreen$lambda$16$lambda$15() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final List<String> VoiceServicesScreen$lambda$17(MutableState<List<String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$20$lambda$19(List list, Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        if (list == null) {
            if (VoiceServicesScreen$lambda$13(mutableState2) == null) {
                if (VoiceServicesScreen$lambda$5(mutableState3) == null) {
                    if (VoiceServicesScreen$lambda$9(mutableState4) == null) {
                        function0.invoke();
                    } else {
                        mutableState4.setValue(null);
                    }
                } else {
                    mutableState3.setValue(null);
                }
            } else {
                mutableState2.setValue(null);
            }
        } else {
            mutableState.setValue(null);
            mutableState2.setValue(null);
            mutableState3.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceServicesScreen$apply(VoiceModelEnvironment voiceModelEnvironment, MutableState<List<String>> mutableState, VoicePresetPlan voicePresetPlan) {
        VoiceCatalogStore catalog = voiceModelEnvironment.getCatalog();
        VoiceCredentialStore credentialStore = voiceModelEnvironment.getCredentialStore();
        if (credentialStore != null) {
            List<VoiceModelRef> listApply = VoicePresets.INSTANCE.apply(new VoiceAccountManager(catalog, credentialStore), voiceModelEnvironment.getCatalog(), voicePresetPlan);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listApply, 10));
            Iterator<T> it = listApply.iterator();
            while (it.hasNext()) {
                arrayList.add(encodeRef((VoiceModelRef) it.next()));
            }
            mutableState.setValue(arrayList);
            listedThisRun.remove(voicePresetPlan.getService().getId());
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$23$lambda$22(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$25$lambda$24(List list, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        String strVoiceServicesScreen$lambda$9;
        VoiceModelRef voiceModelRef = (VoiceModelRef) CollectionsKt.firstOrNull(list);
        if (voiceModelRef == null || (strVoiceServicesScreen$lambda$9 = voiceModelRef.getServiceId()) == null) {
            strVoiceServicesScreen$lambda$9 = VoiceServicesScreen$lambda$9(mutableState);
        }
        mutableState.setValue(strVoiceServicesScreen$lambda$9);
        mutableState2.setValue(null);
        mutableState3.setValue(null);
        mutableState4.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$33$lambda$32$lambda$31(VoiceVendor voiceVendor, MutableState mutableState) {
        mutableState.setValue(voiceVendor.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$35$lambda$34(MutableState mutableState, VoiceModelRef it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(CollectionsKt.listOf(encodeRef(it)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$37$lambda$36(MutableState mutableState, VoiceVendor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$39$lambda$38(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceServicesScreen$lambda$41$lambda$40(MutableState mutableState, PresetKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    private static final String encodeRef(VoiceModelRef voiceModelRef) {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{voiceModelRef.getServiceId(), voiceModelRef.getModelId(), voiceModelRef.getCapability().name()}), "\u0001", null, null, 0, null, null, 62, null);
    }

    private static final VoiceModelRef decodeRef(String str) {
        Object objM9749constructorimpl;
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"\u0001"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 3) {
            listSplit$default = null;
        }
        if (listSplit$default == null) {
            return null;
        }
        String str2 = (String) listSplit$default.get(0);
        String str3 = (String) listSplit$default.get(1);
        String str4 = (String) listSplit$default.get(2);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(new VoiceModelRef(str2, str3, VoiceCapability.valueOf(str4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (VoiceModelRef) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String capabilityLine(Collection<? extends VoiceCapability> collection, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-454578472);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-454578472, i, -1, "com.wangzan101.mika.voice.ui.capabilityLine (VoiceServicesScreen.kt:141)");
        }
        EnumEntries<VoiceCapability> entries = VoiceCapability.getEntries();
        ArrayList arrayList = new ArrayList();
        for (VoiceCapability voiceCapability : entries) {
            if (collection.contains(voiceCapability)) {
                arrayList.add(voiceCapability);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[((VoiceCapability) it.next()).ordinal()];
            if (i3 == 1) {
                i2 = R.string.voice_cap_stt;
            } else if (i3 == 2) {
                i2 = R.string.voice_cap_tts;
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = R.string.voice_cap_realtime;
            }
            arrayList3.add(StringResources_androidKt.stringResource(i2, composer, 0));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, " · ", null, null, 0, null, null, 62, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String modelCountLine(List<VoiceModel> list, Composer composer, int i) {
        int i2;
        int i3;
        String strStringResource;
        composer.startReplaceGroup(-1164021814);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1164021814, i, -1, "com.wangzan101.mika.voice.ui.modelCountLine (VoiceServicesScreen.kt:153)");
        }
        EnumEntries<VoiceCapability> entries = VoiceCapability.getEntries();
        ArrayList arrayList = new ArrayList();
        for (VoiceCapability voiceCapability : entries) {
            List<VoiceModel> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it = list2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (((VoiceModel) it.next()).getCapabilities().contains(voiceCapability) && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            composer.startReplaceGroup(-1933460345);
            if (i2 == 0) {
                strStringResource = null;
            } else {
                int i4 = WhenMappings.$EnumSwitchMapping$0[voiceCapability.ordinal()];
                if (i4 == 1) {
                    i3 = R.string.voice_vendor_cap_stt;
                } else if (i4 == 2) {
                    i3 = R.string.voice_vendor_cap_tts;
                } else {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i3 = R.string.voice_vendor_cap_rt;
                }
                strStringResource = StringResources_androidKt.stringResource(i3, new Object[]{Integer.valueOf(i2)}, composer, 0);
            }
            composer.endReplaceGroup();
            if (strStringResource != null) {
                arrayList.add(strStringResource);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " · ", null, null, 0, null, null, 62, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strJoinToString$default;
    }

    private static final void ServiceList(final VoiceCatalogSnapshot voiceCatalogSnapshot, final List<Provider> list, final Function0<Unit> function0, final Function1<? super VoiceVendor, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super PresetKind, Unit> function3, final Function0<Unit> function4, Composer composer, final int i) {
        int i2;
        Iterator it;
        Composer composerStartRestartGroup = composer.startRestartGroup(-289467788);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(voiceCatalogSnapshot) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 1048576 : 524288;
        }
        if ((599187 & i2) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-289467788, i2, -1, "com.wangzan101.mika.voice.ui.ServiceList (VoiceServicesScreen.kt:169)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            List<VoiceService> services = voiceCatalogSnapshot.getServices();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = services.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                VoiceService voiceService = (VoiceService) next;
                if (voiceService.getAccount() instanceof VoiceAccount.ExistingProvider) {
                    it = it2;
                } else {
                    it = it2;
                    if (!Intrinsics.areEqual(voiceService.getId(), SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE().getId()) && !Intrinsics.areEqual(voiceService.getId(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_REF().getServiceId())) {
                        arrayList.add(next);
                    }
                }
                it2 = it;
            }
            final ArrayList arrayList2 = arrayList;
            List<VoiceVendor> all = VoiceVendors.INSTANCE.getAll();
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = all.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                VoiceVendor voiceVendor = (VoiceVendor) next2;
                Iterator it4 = it3;
                ArrayList arrayList4 = arrayList2;
                if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                    arrayList3.add(next2);
                    break;
                    break;
                } else {
                    Iterator it5 = arrayList4.iterator();
                    do {
                        if (!it5.hasNext()) {
                            arrayList3.add(next2);
                            break;
                        }
                    } while (!voiceVendor.owns(((VoiceService) it5.next()).getId()));
                }
                it3 = it4;
            }
            final ArrayList arrayList5 = arrayList3;
            ModelsScreenKt.Page(StringResources_androidKt.stringResource(R.string.voice_hub_services, composerStartRestartGroup, 0), function0, ComposableLambdaKt.rememberComposableLambda(798358418, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.ServiceList.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: VoiceServicesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C03071 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<String, Unit> $onService;
                    final /* synthetic */ List<VoiceService> $own;
                    final /* synthetic */ VoiceCatalogSnapshot $snapshot;

                    /* JADX WARN: Multi-variable type inference failed */
                    C03071(List<VoiceService> list, VoiceCatalogSnapshot voiceCatalogSnapshot, Function1<? super String, Unit> function1) {
                        this.$own = list;
                        this.$snapshot = voiceCatalogSnapshot;
                        this.$onService = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, VoiceService voiceService) {
                        function1.invoke(voiceService.getId());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1435074661, i, -1, "com.wangzan101.mika.voice.ui.ServiceList.<anonymous>.<anonymous> (VoiceServicesScreen.kt:180)");
                        }
                        RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getMic(), StringResources_androidKt.stringResource(R.string.voice_source_device, composer, 0), VoiceServicesScreenKt.capabilityLine(SetsKt.setOf((Object[]) new VoiceCapability[]{VoiceCapability.STT, VoiceCapability.TTS}), composer, 6), true, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.getLambda$1121209414$app_release(), composer, 3078, 3072, 8176);
                        List<VoiceService> list = this.$own;
                        VoiceCatalogSnapshot voiceCatalogSnapshot = this.$snapshot;
                        final Function1<String, Unit> function1 = this.$onService;
                        for (final VoiceService voiceService : list) {
                            List<VoiceModel> models = voiceCatalogSnapshot.getModels();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : models) {
                                if (Intrinsics.areEqual(((VoiceModel) obj).getServiceId(), voiceService.getId())) {
                                    arrayList.add(obj);
                                }
                            }
                            ImageVector key = MikaIcons.INSTANCE.getKey();
                            String name = voiceService.getName();
                            String strModelCountLine = VoiceServicesScreenKt.modelCountLine(arrayList, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(function1) | composer.changedInstance(voiceService);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return VoiceServicesScreenKt.C18281.C03071.invoke$lambda$3$lambda$2$lambda$1(function1, voiceService);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(key, name, strModelCountLine, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "voice-service-" + voiceService.getId()), 0, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.m9338getLambda$175568190$app_release(), composer, 6, 3072, 6648);
                            voiceCatalogSnapshot = voiceCatalogSnapshot;
                            function1 = function1;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: VoiceServicesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<VoiceVendor, Unit> $onVendor;
                    final /* synthetic */ List<VoiceVendor> $unconnected;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass3(List<VoiceVendor> list, Function1<? super VoiceVendor, Unit> function1) {
                        this.$unconnected = list;
                        this.$onVendor = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, VoiceVendor voiceVendor) {
                        function1.invoke(voiceVendor);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1337692727, i, -1, "com.wangzan101.mika.voice.ui.ServiceList.<anonymous>.<anonymous> (VoiceServicesScreen.kt:207)");
                        }
                        List<VoiceVendor> list = this.$unconnected;
                        final Function1<VoiceVendor, Unit> function1 = this.$onVendor;
                        int i2 = 0;
                        int i3 = 0;
                        for (Object obj : list) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final VoiceVendor voiceVendor = (VoiceVendor) obj;
                            ImageVector plus = MikaIcons.INSTANCE.getPlus();
                            String name = voiceVendor.getName();
                            String strModelCountLine = VoiceServicesScreenKt.modelCountLine(voiceVendor.getPreview(), composer, i2);
                            int i5 = i3 == 0 ? 1 : i2;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(function1) | composer.changedInstance(voiceVendor);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return VoiceServicesScreenKt.C18281.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(function1, voiceVendor);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(plus, name, strModelCountLine, i5, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "vendor-" + voiceVendor.getId()), 0, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.m9337getLambda$1504509335$app_release(), composer, 6, 3072, 6640);
                            i3 = i4;
                            function1 = function1;
                            i2 = i2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: VoiceServicesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function0<Unit> $onOpenCustom;
                    final /* synthetic */ Function1<PresetKind, Unit> $onPreset;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass4(Function1<? super PresetKind, Unit> function1, Function0<Unit> function0) {
                        this.$onPreset = function1;
                        this.$onOpenCustom = function0;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(Function1 function1) {
                        function1.invoke(PresetKind.Compatible);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(Function1 function1) {
                        function1.invoke(PresetKind.SelfHosted);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-331932772, i, -1, "com.wangzan101.mika.voice.ui.ServiceList.<anonymous>.<anonymous> (VoiceServicesScreen.kt:215)");
                        }
                        ImageVector key = MikaIcons.INSTANCE.getKey();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.voice_preset_compat, composer, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_preset_compat_sub, composer, 0);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(this.$onPreset);
                        final Function1<PresetKind, Unit> function1 = this.$onPreset;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return VoiceServicesScreenKt.C18281.AnonymousClass4.invoke$lambda$1$lambda$0(function1);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(key, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "preset-compat"), 0, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.m9335getLambda$1308724419$app_release(), composer, 3078, 3078, 6640);
                        ImageVector key2 = MikaIcons.INSTANCE.getKey();
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_preset_selfhosted, composer, 0);
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.voice_preset_selfhosted_sub, composer, 0);
                        composer.startReplaceGroup(5004770);
                        boolean zChanged2 = composer.changed(this.$onPreset);
                        final Function1<PresetKind, Unit> function2 = this.$onPreset;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$4$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return VoiceServicesScreenKt.C18281.AnonymousClass4.invoke$lambda$3$lambda$2(function2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(key2, strStringResource3, strStringResource4, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "preset-selfhosted"), 0, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.getLambda$537017062$app_release(), composer, 6, 3078, 6648);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.voice_add_custom, composer, 0), null, false, 0L, null, null, null, 0L, this.$onOpenCustom, TestTagKt.testTag(Modifier.INSTANCE, "voice-service-add"), 0, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.m9336getLambda$1336196475$app_release(), composer, 6, 3078, 6652);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(798358418, i3, -1, "com.wangzan101.mika.voice.ui.ServiceList.<anonymous> (VoiceServicesScreen.kt:177)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_vendors_lead, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_vendors_connected, composer2, 0), null, composer2, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1435074661, true, new C03071(arrayList2, voiceCatalogSnapshot, function2), composer2, 54), composer2, 48, 1);
                    composer2.startReplaceGroup(-1576677072);
                    if (!list.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_services_from_chat, composer2, 0), null, composer2, 0, 2);
                        final List<Provider> list2 = list;
                        final VoiceCatalogSnapshot voiceCatalogSnapshot2 = voiceCatalogSnapshot;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1365303744, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.ServiceList.1.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i4) {
                                String strCapabilityLine;
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1365303744, i4, -1, "com.wangzan101.mika.voice.ui.ServiceList.<anonymous>.<anonymous> (VoiceServicesScreen.kt:193)");
                                }
                                List<Provider> list3 = list2;
                                VoiceCatalogSnapshot voiceCatalogSnapshot3 = voiceCatalogSnapshot2;
                                int i5 = 0;
                                int i6 = 0;
                                for (Object obj : list3) {
                                    int i7 = i6 + 1;
                                    if (i6 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Provider provider = (Provider) obj;
                                    List<VoiceModel> models = voiceCatalogSnapshot3.getModels();
                                    ArrayList arrayList6 = new ArrayList();
                                    for (Object obj2 : models) {
                                        if (Intrinsics.areEqual(((VoiceModel) obj2).getServiceId(), ProviderVoiceOffers.INSTANCE.serviceId(provider.getId()))) {
                                            arrayList6.add(obj2);
                                        }
                                    }
                                    List listPlus = CollectionsKt.plus((Collection) ProviderVoiceOffers.INSTANCE.offers(provider), (Iterable) arrayList6);
                                    ArrayList arrayList7 = new ArrayList();
                                    Iterator it6 = listPlus.iterator();
                                    while (it6.hasNext()) {
                                        CollectionsKt.addAll(arrayList7, ((VoiceModel) it6.next()).getCapabilities());
                                    }
                                    final Set set = CollectionsKt.toSet(arrayList7);
                                    ImageVector key = MikaIcons.INSTANCE.getKey();
                                    String strProviderName = ModelsCopy.INSTANCE.providerName(provider);
                                    if (set.isEmpty()) {
                                        composer3.startReplaceGroup(1238493482);
                                        strCapabilityLine = StringResources_androidKt.stringResource(R.string.voice_services_no_voice, composer3, i5);
                                    } else {
                                        composer3.startReplaceGroup(1238495182);
                                        strCapabilityLine = VoiceServicesScreenKt.capabilityLine(set, composer3, i5);
                                    }
                                    composer3.endReplaceGroup();
                                    RowsKt.m9161ListRowkE2Emc(key, strProviderName, strCapabilityLine, i6 == 0 ? 1 : i5, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1664222107, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$ServiceList$1$2$1$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                            invoke(rowScope, composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(RowScope ListRow, Composer composer4, int i8) {
                                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                            if ((i8 & 17) == 16 && composer4.getSkipping()) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1664222107, i8, -1, "com.wangzan101.mika.voice.ui.ServiceList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceServicesScreen.kt:200)");
                                            }
                                            if (!set.isEmpty()) {
                                                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_services_auto, composer4, 0), PillTone.Neutral, null, composer4, 48, 4);
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 6, 3072, 8176);
                                    i6 = i7;
                                    voiceCatalogSnapshot3 = voiceCatalogSnapshot3;
                                    i5 = i5;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1576649598);
                    if (!arrayList5.isEmpty()) {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_vendors_builtin, composer2, 0), null, composer2, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1337692727, true, new AnonymousClass3(arrayList5, function1), composer2, 54), composer2, 48, 1);
                    }
                    composer2.endReplaceGroup();
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_add_advanced, composer2, 0), null, composer2, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-331932772, true, new AnonymousClass4(function3, function4), composer2, 54), composer2, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_services_footer, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), 0L, composer2, 48, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceServicesScreenKt.ServiceList$lambda$53(voiceCatalogSnapshot, list, function0, function1, function2, function3, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void VendorDetail(final VoiceCatalogSnapshot voiceCatalogSnapshot, final VoiceService voiceService, final VoiceModelEnvironment voiceModelEnvironment, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super VoiceModelRef, Unit> function2, Composer composer, final int i) {
        CoroutineScope coroutineScope;
        VoiceModelRefresher voiceModelRefresher;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1448977487);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(voiceCatalogSnapshot) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(voiceService) : composerStartRestartGroup.changedInstance(voiceService) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceModelEnvironment) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1448977487, i3, -1, "com.wangzan101.mika.voice.ui.VendorDetail (VoiceServicesScreen.kt:245)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            List<VoiceModel> models = voiceCatalogSnapshot.getModels();
            ArrayList arrayList = new ArrayList();
            for (Object obj : models) {
                if (Intrinsics.areEqual(((VoiceModel) obj).getServiceId(), voiceService.getId())) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            final VoiceVendor voiceVendorForService = VoiceVendors.INSTANCE.forService(voiceService.getId());
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new VoiceModelRefresher(voiceModelEnvironment.getCatalog(), voiceModelEnvironment.getAccountResolver());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            VoiceModelRefresher voiceModelRefresher2 = (VoiceModelRefresher) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue2 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue2).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String id = voiceService.getId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(id);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ListUi.Idle.INSTANCE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            String id2 = voiceService.getId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(id2);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            String id3 = voiceService.getId();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(id3);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateMapOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            String id4 = voiceService.getId();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i4 = i3 & 112;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(voiceVendorForService) | (i4 == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(voiceService))) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changedInstance(voiceModelRefresher2);
            VoiceServicesScreenKt$VendorDetail$1$1 voiceServicesScreenKt$VendorDetail$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || voiceServicesScreenKt$VendorDetail$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                coroutineScope = coroutineScope2;
                voiceModelRefresher = voiceModelRefresher2;
                voiceServicesScreenKt$VendorDetail$1$1RememberedValue = new VoiceServicesScreenKt$VendorDetail$1$1(voiceVendorForService, voiceService, coroutineScope, mutableState, voiceModelRefresher, null);
                composerStartRestartGroup.updateRememberedValue(voiceServicesScreenKt$VendorDetail$1$1RememberedValue);
            } else {
                coroutineScope = coroutineScope2;
                voiceModelRefresher = voiceModelRefresher2;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(id4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceServicesScreenKt$VendorDetail$1$1RememberedValue, composerStartRestartGroup, 0);
            final CoroutineScope coroutineScope3 = coroutineScope;
            final VoiceModelRefresher voiceModelRefresher3 = voiceModelRefresher;
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(voiceService.getName(), function0, ComposableLambdaKt.rememberComposableLambda(1029780435, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.VendorDetail.2

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorDetail$2$WhenMappings */
                /* JADX INFO: compiled from: VoiceServicesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[VoiceCapability.values().length];
                        try {
                            iArr[VoiceCapability.STT.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[VoiceCapability.TTS.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[VoiceCapability.REALTIME.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i5) {
                    int i6;
                    boolean z;
                    char c;
                    VoiceModelEnvironment voiceModelEnvironment2;
                    char c2;
                    int i7;
                    Object obj2;
                    char c3 = 2;
                    if ((i5 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1029780435, i5, -1, "com.wangzan101.mika.voice.ui.VendorDetail.<anonymous> (VoiceServicesScreen.kt:263)");
                    }
                    Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null);
                    final VoiceService voiceService2 = voiceService;
                    final VoiceVendor voiceVendor = voiceVendorForService;
                    final Function0<Unit> function3 = function1;
                    final MutableState<ListUi> mutableState3 = mutableState;
                    final CoroutineScope coroutineScope4 = coroutineScope3;
                    final VoiceModelRefresher voiceModelRefresher4 = voiceModelRefresher3;
                    int i8 = 1;
                    SurfacesKt.GroupCard(modifierM687paddingqDBjuR0$default, ComposableLambdaKt.rememberComposableLambda(-499221216, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.VendorDetail.2.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer4, Integer num) {
                            invoke(columnScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer4, int i9) {
                            Composer composer5;
                            int i10;
                            String strStringResource;
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-499221216, i9, -1, "com.wangzan101.mika.voice.ui.VendorDetail.<anonymous>.<anonymous> (VoiceServicesScreen.kt:264)");
                            }
                            ImageVector key = MikaIcons.INSTANCE.getKey();
                            String name = voiceService2.getName();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_vendor_key_saved, composer4, 0);
                            final Function0<Unit> function4 = function3;
                            RowsKt.m9161ListRowkE2Emc(key, name, strStringResource2, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1140402847, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.VendorDetail.2.1.1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer6, Integer num) {
                                    invoke(rowScope, composer6, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer6, int i11) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i11 & 17) == 16 && composer6.getSkipping()) {
                                        composer6.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1140402847, i11, -1, "com.wangzan101.mika.voice.ui.VendorDetail.<anonymous>.<anonymous>.<anonymous> (VoiceServicesScreen.kt:265)");
                                    }
                                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_vendor_change_key, composer6, 0);
                                    ButtonKind buttonKind = ButtonKind.Secondary;
                                    ButtonSize buttonSize = ButtonSize.Small;
                                    ControlsKt.MikaButton(strStringResource3, function4, TestTagKt.testTag(Modifier.INSTANCE, "vendor-change-key"), buttonKind, buttonSize, false, composer6, 28032, 32);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer4, 54), composer4, 3078, 3072, 8176);
                            VoiceVendor voiceVendor2 = voiceVendor;
                            if ((voiceVendor2 != null ? voiceVendor2.getLister() : null) == null) {
                                composer5 = composer4;
                                composer5.startReplaceGroup(1284761640);
                                i10 = 0;
                                strStringResource = StringResources_androidKt.stringResource(R.string.voice_list_none, composer5, 0);
                            } else {
                                composer5 = composer4;
                                i10 = 0;
                                composer5.startReplaceGroup(1172970805);
                                ListUi listUiVendorDetail$lambda$57 = VoiceServicesScreenKt.VendorDetail$lambda$57(mutableState3);
                                if (Intrinsics.areEqual(listUiVendorDetail$lambda$57, ListUi.Idle.INSTANCE)) {
                                    composer5.startReplaceGroup(1284764936);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_list_idle, composer5, 0);
                                    composer4.endReplaceGroup();
                                } else if (Intrinsics.areEqual(listUiVendorDetail$lambda$57, ListUi.Running.INSTANCE)) {
                                    composer5.startReplaceGroup(1284767339);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_list_running, composer5, 0);
                                    composer4.endReplaceGroup();
                                } else {
                                    if (!(listUiVendorDetail$lambda$57 instanceof ListUi.Result)) {
                                        composer5.startReplaceGroup(1284763757);
                                        composer4.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    composer5.startReplaceGroup(1173174103);
                                    VoiceListRefresh outcome = ((ListUi.Result) listUiVendorDetail$lambda$57).getOutcome();
                                    if (Intrinsics.areEqual(outcome, VoiceListRefresh.NoList.INSTANCE)) {
                                        composer5.startReplaceGroup(1284772392);
                                        strStringResource = StringResources_androidKt.stringResource(R.string.voice_list_none, composer5, 0);
                                        composer4.endReplaceGroup();
                                    } else if (outcome instanceof VoiceListRefresh.Done) {
                                        composer5.startReplaceGroup(1284775365);
                                        VoiceListRefresh.Done done = (VoiceListRefresh.Done) outcome;
                                        if (done.getVoices() > 0) {
                                            composer5.startReplaceGroup(1284775843);
                                            strStringResource = StringResources_androidKt.stringResource(R.string.voice_list_done_voices, new Object[]{Integer.valueOf(done.getModels()), Integer.valueOf(done.getVoices())}, composer5, 0);
                                            composer4.endReplaceGroup();
                                        } else {
                                            composer5.startReplaceGroup(1284778930);
                                            strStringResource = StringResources_androidKt.stringResource(R.string.voice_list_done, new Object[]{Integer.valueOf(done.getModels())}, composer5, 0);
                                            composer4.endReplaceGroup();
                                        }
                                        composer4.endReplaceGroup();
                                    } else {
                                        if (!(outcome instanceof VoiceListRefresh.Failed)) {
                                            composer5.startReplaceGroup(1284770315);
                                            composer4.endReplaceGroup();
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        composer5.startReplaceGroup(1284782170);
                                        strStringResource = StringResources_androidKt.stringResource(R.string.voice_list_failed, new Object[]{((VoiceListRefresh.Failed) outcome).getError().getDetail()}, composer5, 0);
                                        composer4.endReplaceGroup();
                                    }
                                    composer4.endReplaceGroup();
                                }
                            }
                            composer4.endReplaceGroup();
                            String str = strStringResource;
                            ImageVector refresh = MikaIcons.INSTANCE.getRefresh();
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_list_title, composer5, i10);
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "vendor-list-status");
                            final VoiceVendor voiceVendor3 = voiceVendor;
                            final MutableState<ListUi> mutableState4 = mutableState3;
                            final CoroutineScope coroutineScope5 = coroutineScope4;
                            final VoiceModelRefresher voiceModelRefresher5 = voiceModelRefresher4;
                            final VoiceService voiceService3 = voiceService2;
                            RowsKt.m9161ListRowkE2Emc(refresh, strStringResource3, str, false, 0L, null, null, null, 0L, null, modifierTestTag, 0, null, ComposableLambdaKt.rememberComposableLambda(1153495318, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.VendorDetail.2.1.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer6, Integer num) {
                                    invoke(rowScope, composer6, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer6, int i11) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i11 & 17) == 16 && composer6.getSkipping()) {
                                        composer6.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1153495318, i11, -1, "com.wangzan101.mika.voice.ui.VendorDetail.<anonymous>.<anonymous>.<anonymous> (VoiceServicesScreen.kt:280)");
                                    }
                                    VoiceVendor voiceVendor4 = voiceVendor3;
                                    if ((voiceVendor4 != null ? voiceVendor4.getLister() : null) != null) {
                                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.voice_list_refresh, composer6, 0);
                                        ButtonKind buttonKind = ButtonKind.Tonal;
                                        ButtonSize buttonSize = ButtonSize.Small;
                                        boolean z2 = !Intrinsics.areEqual(VoiceServicesScreenKt.VendorDetail$lambda$57(mutableState4), ListUi.Running.INSTANCE);
                                        Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "vendor-list-refresh");
                                        composer6.startReplaceGroup(-1224400529);
                                        boolean zChanged4 = composer6.changed(mutableState4) | composer6.changedInstance(coroutineScope5) | composer6.changedInstance(voiceModelRefresher5) | composer6.changedInstance(voiceService3);
                                        CoroutineScope coroutineScope6 = coroutineScope5;
                                        MutableState<ListUi> mutableState5 = mutableState4;
                                        VoiceModelRefresher voiceModelRefresher6 = voiceModelRefresher5;
                                        VoiceService voiceService4 = voiceService3;
                                        VoiceServicesScreenKt$VendorDetail$2$1$2$1$1 voiceServicesScreenKt$VendorDetail$2$1$2$1$1RememberedValue = composer6.rememberedValue();
                                        if (zChanged4 || voiceServicesScreenKt$VendorDetail$2$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                            voiceServicesScreenKt$VendorDetail$2$1$2$1$1RememberedValue = new VoiceServicesScreenKt$VendorDetail$2$1$2$1$1(coroutineScope6, mutableState5, voiceModelRefresher6, voiceService4);
                                            composer6.updateRememberedValue(voiceServicesScreenKt$VendorDetail$2$1$2$1$1RememberedValue);
                                        }
                                        composer6.endReplaceGroup();
                                        ControlsKt.MikaButton(strStringResource4, (Function0) ((KFunction) voiceServicesScreenKt$VendorDetail$2$1$2$1$1RememberedValue), modifierTestTag2, buttonKind, buttonSize, z2, composer6, 28032, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer5, 54), composer4, 6, 3078, 7160);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 54, 0);
                    composer3.startReplaceGroup(1776575016);
                    ListUi listUiVendorDetail$lambda$57 = VoiceServicesScreenKt.VendorDetail$lambda$57(mutableState);
                    ListUi.Result result = listUiVendorDetail$lambda$57 instanceof ListUi.Result ? (ListUi.Result) listUiVendorDetail$lambda$57 : null;
                    if ((result != null ? result.getOutcome() : null) instanceof VoiceListRefresh.Failed) {
                        RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_list_failed_note, composer3, 0), null, 0L, composer3, 0, 6);
                    }
                    composer3.endReplaceGroup();
                    Set setTemplated$default = VoiceModelLists.templated$default(VoiceModelLists.INSTANCE, arrayList2, null, 2, null);
                    EnumEntries<VoiceCapability> entries = VoiceCapability.getEntries();
                    List<VoiceModel> list = arrayList2;
                    SnapshotStateMap<VoiceCapability, Boolean> snapshotStateMap2 = snapshotStateMap;
                    MikaColors mikaColors = colors;
                    MutableState<VoiceCapability> mutableState4 = mutableState2;
                    VoiceCatalogSnapshot voiceCatalogSnapshot2 = voiceCatalogSnapshot;
                    VoiceModelEnvironment voiceModelEnvironment3 = voiceModelEnvironment;
                    Function1<VoiceModelRef, Unit> function4 = function2;
                    for (VoiceCapability voiceCapability : entries) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : list) {
                            if (((VoiceModel) obj3).getCapabilities().contains(voiceCapability)) {
                                arrayList3.add(obj3);
                            }
                        }
                        ArrayList arrayList4 = arrayList3;
                        if (!arrayList4.isEmpty() || setTemplated$default.contains(voiceCapability)) {
                            ArrayList arrayList5 = arrayList4;
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj4 : arrayList5) {
                                if (!((VoiceModel) obj4).getGuessed()) {
                                    arrayList6.add(obj4);
                                }
                            }
                            ArrayList arrayList7 = arrayList6;
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj5 : arrayList5) {
                                if (((VoiceModel) obj5).getGuessed()) {
                                    arrayList8.add(obj5);
                                }
                            }
                            ArrayList arrayList9 = arrayList8;
                            int i9 = WhenMappings.$EnumSwitchMapping$0[voiceCapability.ordinal()];
                            if (i9 == i8) {
                                i6 = R.string.voice_vendor_stt_models;
                            } else if (i9 == 2) {
                                i6 = R.string.voice_vendor_tts_models;
                            } else {
                                if (i9 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i6 = R.string.voice_vendor_rt_models;
                            }
                            z = false;
                            c = 2;
                            RowsKt.GroupLabel(StringResources_androidKt.stringResource(i6, new Object[]{Integer.valueOf(arrayList7.size())}, composer3, 0), null, composer3, 0, 2);
                            voiceModelEnvironment2 = voiceModelEnvironment3;
                            VoiceServicesScreenKt$VendorDetail$2$2$1 voiceServicesScreenKt$VendorDetail$2$2$1 = new VoiceServicesScreenKt$VendorDetail$2$2$1(arrayList7, arrayList9, snapshotStateMap2, voiceCapability, setTemplated$default, arrayList4, mikaColors, mutableState4, voiceCatalogSnapshot2, voiceModelEnvironment2, function4);
                            c2 = '6';
                            i7 = 1;
                            obj2 = null;
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1879955155, true, voiceServicesScreenKt$VendorDetail$2$2$1, composer3, 54), composer3, 48, 1);
                        } else {
                            i7 = i8;
                            voiceModelEnvironment2 = voiceModelEnvironment3;
                            c2 = '6';
                            z = false;
                            obj2 = null;
                            c = c3;
                        }
                        c3 = c;
                        i8 = i7;
                        voiceModelEnvironment3 = voiceModelEnvironment2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i3 >> 6) & 112) | 384);
            final VoiceCapability voiceCapabilityVendorDetail$lambda$60 = VendorDetail$lambda$60(mutableState2);
            if (voiceCapabilityVendorDetail$lambda$60 != null) {
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_add_model_id, composer2, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_model_id, composer2, 0);
                composer2.startReplaceGroup(5004770);
                boolean zChanged4 = composer2.changed(mutableState2);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceServicesScreenKt.VendorDetail$lambda$68$lambda$65$lambda$64(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                Function0 function3 = (Function0) objRememberedValue6;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1224400529);
                final VoiceModelRefresher voiceModelRefresher4 = voiceModelRefresher;
                boolean zChanged5 = composer2.changed(mutableState2) | composer2.changedInstance(voiceModelRefresher4) | (i4 == 32 || ((i3 & 64) != 0 && composer2.changedInstance(voiceService))) | composer2.changed(voiceCapabilityVendorDetail$lambda$60.ordinal()) | ((i3 & 458752) == 131072);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (zChanged5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    Function1 function4 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VoiceServicesScreenKt.VendorDetail$lambda$68$lambda$67$lambda$66(voiceModelRefresher4, voiceService, voiceCapabilityVendorDetail$lambda$60, function2, mutableState2, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(function4);
                    objRememberedValue7 = function4;
                }
                composer2.endReplaceGroup();
                TextEntryDialog(strStringResource, strStringResource2, function3, (Function1) objRememberedValue7, "vendor-add-input", composer2, CpioConstants.C_ISBLK);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return VoiceServicesScreenKt.VendorDetail$lambda$69(voiceCatalogSnapshot, voiceService, voiceModelEnvironment, function0, function1, function2, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListUi VendorDetail$lambda$57(MutableState<ListUi> mutableState) {
        return mutableState.getValue();
    }

    private static final VoiceCapability VendorDetail$lambda$60(MutableState<VoiceCapability> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VendorDetail$refresh(CoroutineScope coroutineScope, MutableState<ListUi> mutableState, VoiceModelRefresher voiceModelRefresher, VoiceService voiceService) {
        if (Intrinsics.areEqual(VendorDetail$lambda$57(mutableState), ListUi.Running.INSTANCE)) {
            return;
        }
        mutableState.setValue(ListUi.Running.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceServicesScreenKt$VendorDetail$refresh$1(voiceModelRefresher, voiceService, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorDetail$lambda$68$lambda$65$lambda$64(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VendorDetail$lambda$68$lambda$67$lambda$66(VoiceModelRefresher voiceModelRefresher, VoiceService voiceService, VoiceCapability voiceCapability, Function1 function1, MutableState mutableState, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        mutableState.setValue(null);
        VoiceModelRef voiceModelRefAddManual = voiceModelRefresher.addManual(voiceService.getId(), id, voiceCapability);
        if (voiceModelRefAddManual != null) {
            function1.invoke(voiceModelRefAddManual);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VendorModelRow(final VoiceCatalogSnapshot voiceCatalogSnapshot, final VoiceModel voiceModel, final VoiceCapability voiceCapability, final boolean z, final VoiceModelEnvironment voiceModelEnvironment, final Function1<? super VoiceModelRef, Unit> function1, Composer composer, final int i) {
        int i2;
        boolean zAreEqual;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1706499289);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(voiceCatalogSnapshot) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(voiceCapability.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceModelEnvironment) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1706499289, i3, -1, "com.wangzan101.mika.voice.ui.VendorModelRow (VoiceServicesScreen.kt:341)");
            }
            VoiceModelRef voiceModelRef = new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), voiceCapability);
            int i4 = WhenMappings.$EnumSwitchMapping$0[voiceCapability.ordinal()];
            if (i4 == 1) {
                zAreEqual = Intrinsics.areEqual(voiceCatalogSnapshot.getSelections().getStt(), new SttSelection.Model(voiceModelRef));
            } else if (i4 == 2) {
                zAreEqual = Intrinsics.areEqual(voiceCatalogSnapshot.getSelections().getTts(), voiceModelRef);
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zAreEqual = Intrinsics.areEqual(voiceCatalogSnapshot.getSelections().getRealtime(), voiceModelRef);
            }
            boolean z2 = zAreEqual;
            int i5 = (i3 >> 3) & 14;
            String strVoiceModelDisplayName = VoiceCatalogScreenKt.voiceModelDisplayName(voiceModel, composerStartRestartGroup, i5);
            composerStartRestartGroup.startReplaceGroup(731708884);
            String id = voiceModel.getId();
            String str = !Intrinsics.areEqual(id, VoiceCatalogScreenKt.voiceModelDisplayName(voiceModel, composerStartRestartGroup, i5)) ? id : null;
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(null, strVoiceModelDisplayName, str, z, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-118807352, true, new C18322(z2, voiceCapability, voiceModel, voiceModelEnvironment, voiceModelRef, function1), composerStartRestartGroup, 54), composer2, (i3 & 7168) | 6, 3072, 8176);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceServicesScreenKt.VendorModelRow$lambda$71(voiceCatalogSnapshot, voiceModel, voiceCapability, z, voiceModelEnvironment, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorModelRow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18322 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ VoiceCapability $cap;
        final /* synthetic */ boolean $inUse;
        final /* synthetic */ VoiceModel $model;
        final /* synthetic */ Function1<VoiceModelRef, Unit> $onTest;
        final /* synthetic */ VoiceModelRef $ref;
        final /* synthetic */ VoiceModelEnvironment $voiceModels;

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorModelRow$2$WhenMappings */
        /* JADX INFO: compiled from: VoiceServicesScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VoiceCapability.values().length];
                try {
                    iArr[VoiceCapability.STT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VoiceCapability.TTS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VoiceCapability.REALTIME.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        C18322(boolean z, VoiceCapability voiceCapability, VoiceModel voiceModel, VoiceModelEnvironment voiceModelEnvironment, VoiceModelRef voiceModelRef, Function1<? super VoiceModelRef, Unit> function1) {
            this.$inUse = z;
            this.$cap = voiceCapability;
            this.$model = voiceModel;
            this.$voiceModels = voiceModelEnvironment;
            this.$ref = voiceModelRef;
            this.$onTest = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-118807352, i, -1, "com.wangzan101.mika.voice.ui.VendorModelRow.<anonymous> (VoiceServicesScreen.kt:349)");
            }
            if (this.$inUse) {
                composer.startReplaceGroup(1790252465);
                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_result_in_use, composer, 0), PillTone.Accent, null, composer, 48, 4);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-336635994);
                int i3 = WhenMappings.$EnumSwitchMapping$0[this.$cap.ordinal()];
                if (i3 == 1) {
                    i2 = R.string.voice_vendor_set_stt;
                } else if (i3 == 2) {
                    i2 = R.string.voice_vendor_set_tts;
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i2 = R.string.voice_vendor_set_rt;
                }
                String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
                ButtonKind buttonKind = ButtonKind.Tonal;
                ButtonSize buttonSize = ButtonSize.Small;
                Modifier.Companion companion = Modifier.INSTANCE;
                String lowerCase = this.$cap.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                Modifier modifierTestTag = TestTagKt.testTag(companion, "vendor-use-" + lowerCase + "-" + this.$model.getId());
                composer.startReplaceGroup(-1224400529);
                boolean zChanged = composer.changed(this.$cap.ordinal()) | composer.changedInstance(this.$voiceModels) | composer.changed(this.$ref) | composer.changedInstance(this.$model) | composer.changed(this.$onTest);
                final VoiceCapability voiceCapability = this.$cap;
                final VoiceModelEnvironment voiceModelEnvironment = this.$voiceModels;
                final VoiceModelRef voiceModelRef = this.$ref;
                final VoiceModel voiceModel = this.$model;
                final Function1<VoiceModelRef, Unit> function1 = this.$onTest;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorModelRow$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceServicesScreenKt.C18322.invoke$lambda$1$lambda$0(voiceCapability, voiceModelEnvironment, voiceModelRef, voiceModel, function1);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, modifierTestTag, buttonKind, buttonSize, false, composer, 27648, 32);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(VoiceCapability voiceCapability, VoiceModelEnvironment voiceModelEnvironment, VoiceModelRef voiceModelRef, VoiceModel voiceModel, Function1 function1) {
            int i = WhenMappings.$EnumSwitchMapping$0[voiceCapability.ordinal()];
            if (i == 1) {
                voiceModelEnvironment.getStt().select(voiceModelRef);
            } else if (i == 2) {
                voiceModelEnvironment.getTts().select(voiceModelRef);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                voiceModelEnvironment.getRealtime().select(voiceModelRef);
            }
            if (voiceModel.getOrigin() != VoiceModelOrigin.Builtin) {
                function1.invoke(voiceModelRef);
            }
            return Unit.INSTANCE;
        }
    }

    public static final void TextEntryDialog(final String title, final String label, final Function0<Unit> onDismiss, final Function1<? super String, Unit> onConfirm, final String tag, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Composer composerStartRestartGroup = composer.startRestartGroup(-429081478);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(label) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onConfirm) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(tag) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-429081478, i3, -1, "com.wangzan101.mika.voice.ui.TextEntryDialog (VoiceServicesScreen.kt:375)");
            }
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.TextEntryDialog$lambda$73$lambda$72();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            composer2 = composerStartRestartGroup;
            DialogKt.MikaDialog(onDismiss, null, ComposableLambdaKt.rememberComposableLambda(1879673585, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.TextEntryDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1879673585, i4, -1, "com.wangzan101.mika.voice.ui.TextEntryDialog.<anonymous> (VoiceServicesScreen.kt:379)");
                    }
                    TextKt.m2375Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2048817360, true, new AnonymousClass2(tag, mutableState, label), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2077006161, true, new AnonymousClass3(tag, onConfirm, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1907862386, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.TextEntryDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1907862386, i4, -1, "com.wangzan101.mika.voice.ui.TextEntryDialog.<anonymous> (VoiceServicesScreen.kt:391)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.getLambda$124749681$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i3 >> 6) & 14) | 224640, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceServicesScreenKt.TextEntryDialog$lambda$76(title, label, onDismiss, onConfirm, tag, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TextEntryDialog$lambda$73$lambda$72() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TextEntryDialog$lambda$74(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$TextEntryDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $label;
        final /* synthetic */ String $tag;
        final /* synthetic */ MutableState<String> $text$delegate;

        AnonymousClass2(String str, MutableState<String> mutableState, String str2) {
            this.$tag = str;
            this.$text$delegate = mutableState;
            this.$label = str2;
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
                ComposerKt.traceEventStart(2048817360, i, -1, "com.wangzan101.mika.voice.ui.TextEntryDialog.<anonymous> (VoiceServicesScreen.kt:381)");
            }
            String strTextEntryDialog$lambda$74 = VoiceServicesScreenKt.TextEntryDialog$lambda$74(this.$text$delegate);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), this.$tag);
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$text$delegate);
            final MutableState<String> mutableState = this.$text$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$TextEntryDialog$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceServicesScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            final String str = this.$label;
            TextFieldsKt.MikaTextField(strTextEntryDialog$lambda$74, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1415306618, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.TextEntryDialog.2.2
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
                        ComposerKt.traceEventStart(-1415306618, i2, -1, "com.wangzan101.mika.voice.ui.TextEntryDialog.<anonymous>.<anonymous> (VoiceServicesScreen.kt:383)");
                    }
                    TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1572864, 12582912, 917432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            VoiceServicesScreenKt.TextEntryDialog$lambda$75(mutableState, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$TextEntryDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onConfirm;
        final /* synthetic */ String $tag;
        final /* synthetic */ MutableState<String> $text$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(String str, Function1<? super String, Unit> function1, MutableState<String> mutableState) {
            this.$tag = str;
            this.$onConfirm = function1;
            this.$text$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, MutableState mutableState) {
            function1.invoke(StringsKt.trim((CharSequence) VoiceServicesScreenKt.TextEntryDialog$lambda$74(mutableState)).toString());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2077006161, i, -1, "com.wangzan101.mika.voice.ui.TextEntryDialog.<anonymous> (VoiceServicesScreen.kt:387)");
            }
            boolean z = !StringsKt.isBlank(VoiceServicesScreenKt.TextEntryDialog$lambda$74(this.$text$delegate));
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, this.$tag + "-ok");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onConfirm) | composer.changed(this.$text$delegate);
            final Function1<String, Unit> function1 = this.$onConfirm;
            final MutableState<String> mutableState = this.$text$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$TextEntryDialog$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$VoiceServicesScreenKt.INSTANCE.m9339getLambda$44394094$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    public static final String vendorFieldLabel(String str, Composer composer, int i) {
        composer.startReplaceGroup(199598901);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(199598901, i, -1, "com.wangzan101.mika.voice.ui.vendorFieldLabel (VoiceServicesScreen.kt:396)");
        }
        switch (str) {
            case "apiKey":
                composer.startReplaceGroup(-1458980991);
                str = StringResources_androidKt.stringResource(R.string.voice_field_api_key, composer, 0);
                composer.endReplaceGroup();
                break;
            case "accessToken":
                composer.startReplaceGroup(-1458976090);
                str = StringResources_androidKt.stringResource(R.string.voice_field_access_token, composer, 0);
                composer.endReplaceGroup();
                break;
            case "region":
                composer.startReplaceGroup(-1458965856);
                str = StringResources_androidKt.stringResource(R.string.voice_field_region, composer, 0);
                composer.endReplaceGroup();
                break;
            case "secretKey":
                composer.startReplaceGroup(-1458970908);
                str = StringResources_androidKt.stringResource(R.string.voice_field_secret_key, composer, 0);
                composer.endReplaceGroup();
                break;
            case "apiSecret":
                composer.startReplaceGroup(-1458968316);
                str = StringResources_androidKt.stringResource(R.string.voice_field_api_secret, composer, 0);
                composer.endReplaceGroup();
                break;
            case "appId":
                composer.startReplaceGroup(-1458978624);
                str = StringResources_androidKt.stringResource(R.string.voice_field_app_id, composer, 0);
                composer.endReplaceGroup();
                break;
            case "secretId":
                composer.startReplaceGroup(-1458973469);
                str = StringResources_androidKt.stringResource(R.string.voice_field_secret_id, composer, 0);
                composer.endReplaceGroup();
                break;
            case "workspace":
                composer.startReplaceGroup(-1458963419);
                str = StringResources_androidKt.stringResource(R.string.voice_bailian_workspace, composer, 0);
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(-1458961512);
                composer.endReplaceGroup();
                break;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    public static final String regionLabel(String str, Composer composer, int i) {
        composer.startReplaceGroup(-1068258061);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1068258061, i, -1, "com.wangzan101.mika.voice.ui.regionLabel (VoiceServicesScreen.kt:409)");
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1504353500) {
            if (iHashCode != -227176258) {
                if (iHashCode != 3179) {
                    if (iHashCode == 3237469 && str.equals(VoiceVendors.REGION_INTL)) {
                        composer.startReplaceGroup(-98801731);
                        str = StringResources_androidKt.stringResource(R.string.voice_region_intl, composer, 0);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-98800007);
                        composer.endReplaceGroup();
                    }
                } else if (str.equals(VoiceVendors.REGION_CN)) {
                    composer.startReplaceGroup(-98804069);
                    str = StringResources_androidKt.stringResource(R.string.voice_region_cn, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-98800007);
                    composer.endReplaceGroup();
                }
            } else if (str.equals(VoiceVendors.REGION_BEIJING)) {
                composer.startReplaceGroup(-98809216);
                str = StringResources_androidKt.stringResource(R.string.voice_region_beijing, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-98800007);
                composer.endReplaceGroup();
            }
        } else if (str.equals(VoiceVendors.REGION_SINGAPORE)) {
            composer.startReplaceGroup(-98806558);
            str = StringResources_androidKt.stringResource(R.string.voice_region_singapore, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-98800007);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    private static final void VendorForm(final VoiceVendor voiceVendor, final Function0<Unit> function0, final Function1<? super VoicePresetPlan, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-756040802);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(voiceVendor) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-756040802, i3, -1, "com.wangzan101.mika.voice.ui.VendorForm (VoiceServicesScreen.kt:419)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = {voiceVendor.getId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceServicesScreenKt.VendorForm$lambda$78$lambda$77((SaverScope) obj, (SnapshotStateMap) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function2 function2 = (Function2) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceServicesScreenKt.VendorForm$lambda$82$lambda$81((Map) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Saver saverMapSaver = MapSaverKt.mapSaver(function2, (Function1) objRememberedValue2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(voiceVendor);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.VendorForm$lambda$87$lambda$86(voiceVendor);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            SnapshotStateMap snapshotStateMap = (SnapshotStateMap) RememberSaveableKt.m3428rememberSaveable(objArr, saverMapSaver, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 4);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(voiceVendor.getName(), function0, ComposableLambdaKt.rememberComposableLambda(875520448, true, new C18311(voiceVendor, colors, function1, snapshotStateMap, StringResources_androidKt.stringResource(R.string.voice_field_optional, composerStartRestartGroup, 0), (MutableState) objRememberedValue4), composer2, 54), composer2, (i3 & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceServicesScreenKt.VendorForm$lambda$91(voiceVendor, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map VendorForm$lambda$78$lambda$77(SaverScope mapSaver, SnapshotStateMap it) {
        Intrinsics.checkNotNullParameter(mapSaver, "$this$mapSaver");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnapshotStateMap VendorForm$lambda$82$lambda$81(Map saved) {
        Intrinsics.checkNotNullParameter(saved, "saved");
        SnapshotStateMap snapshotStateMapMutableStateMapOf = SnapshotStateKt.mutableStateMapOf();
        for (Map.Entry entry : saved.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            snapshotStateMapMutableStateMapOf.put(str, (String) value);
        }
        return snapshotStateMapMutableStateMapOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SnapshotStateMap VendorForm$lambda$87$lambda$86(VoiceVendor voiceVendor) {
        SnapshotStateMap snapshotStateMapMutableStateMapOf = SnapshotStateKt.mutableStateMapOf();
        for (VendorField vendorField : voiceVendor.getFields()) {
            String str = (String) CollectionsKt.firstOrNull((List) vendorField.getChoices());
            if (str != null) {
                snapshotStateMapMutableStateMapOf.put(vendorField.getKey(), str);
            }
        }
        return snapshotStateMapMutableStateMapOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VendorForm$lambda$89(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorForm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18311 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ Function1<VoicePresetPlan, Unit> $onSave;
        final /* synthetic */ String $optional;
        final /* synthetic */ SnapshotStateMap<String, String> $values;
        final /* synthetic */ VoiceVendor $vendor;

        /* JADX WARN: Multi-variable type inference failed */
        C18311(VoiceVendor voiceVendor, MikaColors mikaColors, Function1<? super VoicePresetPlan, Unit> function1, SnapshotStateMap<String, String> snapshotStateMap, String str, MutableState<String> mutableState) {
            this.$vendor = voiceVendor;
            this.$c = mikaColors;
            this.$onSave = function1;
            this.$values = snapshotStateMap;
            this.$optional = str;
            this.$error$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorForm$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceServicesScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C03111 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ String $optional;
            final /* synthetic */ List<VendorField> $text;
            final /* synthetic */ SnapshotStateMap<String, String> $values;

            C03111(List<VendorField> list, SnapshotStateMap<String, String> snapshotStateMap, String str) {
                this.$text = list;
                this.$values = snapshotStateMap;
                this.$optional = str;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(SnapshotStateMap snapshotStateMap, VendorField vendorField, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                snapshotStateMap.put(vendorField.getKey(), it);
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
                    ComposerKt.traceEventStart(-1001261555, i, -1, "com.wangzan101.mika.voice.ui.VendorForm.<anonymous>.<anonymous> (VoiceServicesScreen.kt:432)");
                }
                List<VendorField> list = this.$text;
                final SnapshotStateMap<String, String> snapshotStateMap = this.$values;
                String str = this.$optional;
                int i2 = 0;
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final VendorField vendorField = (VendorField) obj;
                    String strVendorFieldLabel = VoiceServicesScreenKt.vendorFieldLabel(vendorField.getKey(), composer2, i2);
                    String str2 = snapshotStateMap.get(vendorField.getKey());
                    String str3 = str2 == null ? "" : str2;
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged = composer2.changed(snapshotStateMap) | composer2.changedInstance(vendorField);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorForm$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return VoiceServicesScreenKt.C18311.C03111.invoke$lambda$2$lambda$1$lambda$0(snapshotStateMap, vendorField, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    Function1 function1 = (Function1) objRememberedValue;
                    composer.endReplaceGroup();
                    composer2 = composer;
                    RowsKt.m9160InputRowzpcZPOU(strVendorFieldLabel, str3, function1, vendorField.getOptional() ? str : Intrinsics.areEqual(vendorField.getKey(), VoiceVendors.F_REGION) ? "eastasia" : "", i3 == 0 ? 1 : i2, 0, vendorField.getSecret(), Dp.m6302constructorimpl(LocationRequestCompat.QUALITY_LOW_POWER), TestTagKt.testTag(Modifier.INSTANCE, "vendor-field-" + vendorField.getKey()), null, null, null, null, composer2, 12582912, 0, 7712);
                    i3 = i4;
                    i2 = i2;
                    str = str;
                    snapshotStateMap = snapshotStateMap;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(SnapshotStateMap snapshotStateMap, VendorField vendorField, int i) {
            snapshotStateMap.put(vendorField.getKey(), vendorField.getChoices().get(i));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(Function1 function1, VoiceVendor voiceVendor, SnapshotStateMap snapshotStateMap, MutableState mutableState) {
            try {
                function1.invoke(voiceVendor.plan(snapshotStateMap.toMap()));
            } catch (VoiceModelError e) {
                VoiceServicesScreenKt.VendorForm$lambda$90(mutableState, e.getDetail());
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(875520448, i, -1, "com.wangzan101.mika.voice.ui.VendorForm.<anonymous> (VoiceServicesScreen.kt:428)");
            }
            float f = 4;
            float f2 = 12;
            TextKt.m2375Text4IGK_g(VoiceServicesScreenKt.modelCountLine(this.$vendor.getPreview(), composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f2), 5, null), this.$c.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_vendor_fields, composer, 0), null, composer, 0, 2);
            List<VendorField> fields = this.$vendor.getFields();
            ArrayList arrayList = new ArrayList();
            for (Object obj : fields) {
                if (((VendorField) obj).getChoices().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1001261555, true, new C03111(arrayList, this.$values, this.$optional), composer, 54), composer, 48, 1);
            composer.startReplaceGroup(-438412309);
            List<VendorField> fields2 = this.$vendor.getFields();
            ArrayList<VendorField> arrayList2 = new ArrayList();
            for (Object obj2 : fields2) {
                if (!((VendorField) obj2).getChoices().isEmpty()) {
                    arrayList2.add(obj2);
                }
            }
            final SnapshotStateMap<String, String> snapshotStateMap = this.$values;
            for (final VendorField vendorField : arrayList2) {
                RowsKt.GroupLabel(VoiceServicesScreenKt.vendorFieldLabel(vendorField.getKey(), composer, 0), null, composer, 0, 2);
                composer.startReplaceGroup(-438408425);
                List<String> choices = vendorField.getChoices();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(choices, 10));
                Iterator<T> it = choices.iterator();
                while (it.hasNext()) {
                    arrayList3.add(VoiceServicesScreenKt.regionLabel((String) it.next(), composer, 0));
                }
                ArrayList arrayList4 = arrayList3;
                composer.endReplaceGroup();
                int iCoerceAtLeast = RangesKt.coerceAtLeast(CollectionsKt.indexOf((List<? extends String>) vendorField.getChoices(), snapshotStateMap.get(vendorField.getKey())), 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(snapshotStateMap) | composer.changedInstance(vendorField);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorForm$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return VoiceServicesScreenKt.C18311.invoke$lambda$5$lambda$4$lambda$3(snapshotStateMap, vendorField, ((Integer) obj3).intValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.SegmentedControl(arrayList4, iCoerceAtLeast, (Function1) objRememberedValue, PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(f2), 7, null), null, composer, 3072, 16);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-438401659);
            if (Intrinsics.areEqual(this.$vendor.getId(), VoicePresets.VOLC_SERVICE)) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_volc_auth_note, composer, 0), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            String strVendorForm$lambda$89 = VoiceServicesScreenKt.VendorForm$lambda$89(this.$error$delegate);
            composer.startReplaceGroup(-438397907);
            if (strVendorForm$lambda$89 != null) {
                TextKt.m2375Text4IGK_g(strVendorForm$lambda$89, PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f)), this.$c.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_save_and_test, composer, 0);
            composer.startReplaceGroup(-1224400529);
            boolean zChanged2 = composer.changed(this.$onSave) | composer.changedInstance(this.$vendor) | composer.changed(this.$values);
            final Function1<VoicePresetPlan, Unit> function1 = this.$onSave;
            final VoiceVendor voiceVendor = this.$vendor;
            final SnapshotStateMap<String, String> snapshotStateMap2 = this.$values;
            final MutableState<String> mutableState = this.$error$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$VendorForm$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.C18311.invoke$lambda$8$lambda$7(function1, voiceVendor, snapshotStateMap2, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            float f3 = 8;
            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue2, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f3), 0.0f, 0.0f, 13, null), "vendor-save"), null, null, false, composer, 384, 56);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_vendor_form_note, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f3), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void PresetForm(final PresetKind presetKind, final Function0<Unit> function0, final Function1<? super VoicePresetPlan, Unit> function1, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-639254468);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(presetKind.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-639254468, i4, -1, "com.wangzan101.mika.voice.ui.PresetForm (VoiceServicesScreen.kt:466)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.PresetForm$lambda$93$lambda$92();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.PresetForm$lambda$97$lambda$96();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.PresetForm$lambda$101$lambda$100();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            Object[] objArr4 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.PresetForm$lambda$105$lambda$104();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr5 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.PresetForm$lambda$109$lambda$108();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            Object[] objArr6 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.PresetForm$lambda$113$lambda$112();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            int i5 = WhenMappings.$EnumSwitchMapping$1[presetKind.ordinal()];
            if (i5 == 1) {
                i3 = R.string.voice_preset_compat;
            } else {
                if (i5 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = R.string.voice_preset_selfhosted;
            }
            composer2 = composerStartRestartGroup;
            ModelsScreenKt.Page(StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0), function0, ComposableLambdaKt.rememberComposableLambda(1491586522, true, new AnonymousClass1(presetKind, colors, mutableState2, mutableState3, mutableState, mutableState4, mutableState5, mutableState6, function1, StringResources_androidKt.stringResource(R.string.voice_field_optional, composerStartRestartGroup, 0), mutableState7), composer2, 54), composer2, (i4 & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceServicesScreenKt.PresetForm$lambda$119(presetKind, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PresetForm$lambda$93$lambda$92() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PresetForm$lambda$94(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PresetForm$lambda$97$lambda$96() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PresetForm$lambda$98(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PresetForm$lambda$101$lambda$100() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PresetForm$lambda$102(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PresetForm$lambda$105$lambda$104() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PresetForm$lambda$106(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PresetForm$lambda$109$lambda$108() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PresetForm$lambda$110(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState PresetForm$lambda$113$lambda$112() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PresetForm$lambda$114(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PresetForm$lambda$117(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $apiKey$delegate;
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ PresetKind $kind;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function1<VoicePresetPlan, Unit> $onSave;
        final /* synthetic */ String $optional;
        final /* synthetic */ MutableState<String> $rtModel$delegate;
        final /* synthetic */ MutableState<String> $sttModel$delegate;
        final /* synthetic */ MutableState<String> $ttsModel$delegate;
        final /* synthetic */ MutableState<String> $url$delegate;

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$WhenMappings */
        /* JADX INFO: compiled from: VoiceServicesScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PresetKind.values().length];
                try {
                    iArr[PresetKind.Compatible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PresetKind.SelfHosted.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(PresetKind presetKind, MikaColors mikaColors, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<String> mutableState6, Function1<? super VoicePresetPlan, Unit> function1, String str, MutableState<String> mutableState7) {
            this.$kind = presetKind;
            this.$c = mikaColors;
            this.$name$delegate = mutableState;
            this.$url$delegate = mutableState2;
            this.$apiKey$delegate = mutableState3;
            this.$sttModel$delegate = mutableState4;
            this.$ttsModel$delegate = mutableState5;
            this.$rtModel$delegate = mutableState6;
            this.$onSave = function1;
            this.$optional = str;
            this.$error$delegate = mutableState7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceServicesScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C03051 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $apiKey$delegate;
            final /* synthetic */ MutableState<String> $name$delegate;
            final /* synthetic */ String $optional;
            final /* synthetic */ MutableState<String> $url$delegate;

            C03051(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, String str) {
                this.$url$delegate = mutableState;
                this.$apiKey$delegate = mutableState2;
                this.$name$delegate = mutableState3;
                this.$optional = str;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceServicesScreenKt.PresetForm$lambda$103(mutableState, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceServicesScreenKt.PresetForm$lambda$95(mutableState, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceServicesScreenKt.PresetForm$lambda$99(mutableState, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(896128741, i, -1, "com.wangzan101.mika.voice.ui.PresetForm.<anonymous>.<anonymous> (VoiceServicesScreen.kt:495)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_field_url, composer, 0);
                String strPresetForm$lambda$102 = VoiceServicesScreenKt.PresetForm$lambda$102(this.$url$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$url$delegate);
                final MutableState<String> mutableState = this.$url$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceServicesScreenKt.AnonymousClass1.C03051.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource, strPresetForm$lambda$102, (Function1) objRememberedValue, "https://…/v1", true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, null, null, null, null, null, composer, 224256, 0, 8128);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_field_api_key, composer, 0);
                String strPresetForm$lambda$94 = VoiceServicesScreenKt.PresetForm$lambda$94(this.$apiKey$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$apiKey$delegate);
                final MutableState<String> mutableState2 = this.$apiKey$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceServicesScreenKt.AnonymousClass1.C03051.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource2, strPresetForm$lambda$94, (Function1) objRememberedValue2, "sk-…", false, 0, true, 0.0f, null, null, null, null, null, composer, 1575936, 0, 8112);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_field_name, composer, 0);
                String strPresetForm$lambda$98 = VoiceServicesScreenKt.PresetForm$lambda$98(this.$name$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged3 = composer.changed(this.$name$delegate);
                final MutableState<String> mutableState3 = this.$name$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceServicesScreenKt.AnonymousClass1.C03051.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource3, strPresetForm$lambda$98, (Function1) objRememberedValue3, this.$optional, false, 0, false, 0.0f, null, null, null, null, null, composer, 0, 0, 8176);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceServicesScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $rtModel$delegate;
            final /* synthetic */ MutableState<String> $sttModel$delegate;
            final /* synthetic */ MutableState<String> $ttsModel$delegate;

            AnonymousClass2(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3) {
                this.$sttModel$delegate = mutableState;
                this.$ttsModel$delegate = mutableState2;
                this.$rtModel$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceServicesScreenKt.PresetForm$lambda$107(mutableState, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceServicesScreenKt.PresetForm$lambda$111(mutableState, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceServicesScreenKt.PresetForm$lambda$115(mutableState, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-342069284, i, -1, "com.wangzan101.mika.voice.ui.PresetForm.<anonymous>.<anonymous> (VoiceServicesScreen.kt:501)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_cap_stt, composer, 0);
                String strPresetForm$lambda$106 = VoiceServicesScreenKt.PresetForm$lambda$106(this.$sttModel$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$sttModel$delegate);
                final MutableState<String> mutableState = this.$sttModel$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceServicesScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource, strPresetForm$lambda$106, (Function1) objRememberedValue, "gpt-4o-transcribe", true, 0, false, 0.0f, null, null, null, null, null, composer, 27648, 0, 8160);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_cap_tts, composer, 0);
                String strPresetForm$lambda$110 = VoiceServicesScreenKt.PresetForm$lambda$110(this.$ttsModel$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$ttsModel$delegate);
                final MutableState<String> mutableState2 = this.$ttsModel$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceServicesScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource2, strPresetForm$lambda$110, (Function1) objRememberedValue2, "gpt-4o-mini-tts", false, 0, false, 0.0f, null, null, null, null, null, composer, 3072, 0, 8176);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_cap_realtime, composer, 0);
                String strPresetForm$lambda$114 = VoiceServicesScreenKt.PresetForm$lambda$114(this.$rtModel$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged3 = composer.changed(this.$rtModel$delegate);
                final MutableState<String> mutableState3 = this.$rtModel$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceServicesScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4(mutableState3, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource3, strPresetForm$lambda$114, (Function1) objRememberedValue3, OpenAiCallProtocol.MODEL, false, 0, false, 0.0f, null, null, null, null, null, composer, 3072, 0, 8176);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceServicesScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<String> $url$delegate;

            AnonymousClass3(MutableState<String> mutableState) {
                this.$url$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                VoiceServicesScreenKt.PresetForm$lambda$103(mutableState, it);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-492466930, i, -1, "com.wangzan101.mika.voice.ui.PresetForm.<anonymous>.<anonymous> (VoiceServicesScreen.kt:509)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_field_url, composer, 0);
                String strPresetForm$lambda$102 = VoiceServicesScreenKt.PresetForm$lambda$102(this.$url$delegate);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$url$delegate);
                final MutableState<String> mutableState = this.$url$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceServicesScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9160InputRowzpcZPOU(strStringResource, strPresetForm$lambda$102, (Function1) objRememberedValue, "192.168.1.5:10095", true, KeyboardType.INSTANCE.m6028getUriPjHm6EE(), false, 0.0f, null, null, null, null, null, composer, 224256, 0, 8128);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(PresetKind presetKind, Function1 function1, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7) {
            VoicePreset.OpenAiCompatible openAiCompatible;
            int i = WhenMappings.$EnumSwitchMapping$0[presetKind.ordinal()];
            if (i == 1) {
                openAiCompatible = new VoicePreset.OpenAiCompatible(VoiceServicesScreenKt.PresetForm$lambda$98(mutableState), VoiceServicesScreenKt.PresetForm$lambda$102(mutableState2), VoiceServicesScreenKt.PresetForm$lambda$94(mutableState3), VoiceServicesScreenKt.PresetForm$lambda$106(mutableState4), VoiceServicesScreenKt.PresetForm$lambda$110(mutableState5), VoiceServicesScreenKt.PresetForm$lambda$114(mutableState6));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                openAiCompatible = new VoicePreset.SelfHostedStt(VoiceServicesScreenKt.PresetForm$lambda$102(mutableState2));
            }
            try {
                function1.invoke(VoicePresets.INSTANCE.plan(openAiCompatible));
            } catch (VoiceModelError e) {
                VoiceServicesScreenKt.PresetForm$lambda$118(mutableState7, e.getDetail());
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            int i2;
            Composer composer2;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1491586522, i, -1, "com.wangzan101.mika.voice.ui.PresetForm.<anonymous> (VoiceServicesScreen.kt:483)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[this.$kind.ordinal()];
            if (i3 == 1) {
                i2 = R.string.voice_compat_lead;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = R.string.voice_selfhosted_lead;
            }
            float f = 4;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i2, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(12), 5, null), this.$c.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer, 48, 1572864, 65528);
            int i4 = WhenMappings.$EnumSwitchMapping$0[this.$kind.ordinal()];
            if (i4 == 1) {
                composer2 = composer;
                composer2.startReplaceGroup(122882112);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(896128741, true, new C03051(this.$url$delegate, this.$apiKey$delegate, this.$name$delegate, this.$optional), composer2, 54), composer2, 48, 1);
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.voice_compat_models, composer2, 0), null, composer2, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-342069284, true, new AnonymousClass2(this.$sttModel$delegate, this.$ttsModel$delegate, this.$rtModel$delegate), composer2, 54), composer2, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_compat_models_note, composer2, 0), null, 0L, composer, 0, 6);
                composer.endReplaceGroup();
            } else {
                if (i4 != 2) {
                    composer.startReplaceGroup(-1104416036);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer2 = composer;
                composer2.startReplaceGroup(123887473);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-492466930, true, new AnonymousClass3(this.$url$delegate), composer2, 54), composer2, 48, 1);
                composer.endReplaceGroup();
            }
            String strPresetForm$lambda$117 = VoiceServicesScreenKt.PresetForm$lambda$117(this.$error$delegate);
            composer2.startReplaceGroup(-1104374681);
            if (strPresetForm$lambda$117 != null) {
                TextKt.m2375Text4IGK_g(strPresetForm$lambda$117, PaddingKt.m684paddingVpY3zN4(Modifier.INSTANCE, Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(f)), this.$c.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_save_and_test, composer, 0);
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$kind.ordinal()) | composer.changed(this.$name$delegate) | composer.changed(this.$url$delegate) | composer.changed(this.$apiKey$delegate) | composer.changed(this.$sttModel$delegate) | composer.changed(this.$ttsModel$delegate) | composer.changed(this.$rtModel$delegate) | composer.changed(this.$onSave);
            final PresetKind presetKind = this.$kind;
            final Function1<VoicePresetPlan, Unit> function1 = this.$onSave;
            final MutableState<String> mutableState = this.$name$delegate;
            final MutableState<String> mutableState2 = this.$url$delegate;
            final MutableState<String> mutableState3 = this.$apiKey$delegate;
            final MutableState<String> mutableState4 = this.$sttModel$delegate;
            final MutableState<String> mutableState5 = this.$ttsModel$delegate;
            final MutableState<String> mutableState6 = this.$rtModel$delegate;
            final MutableState<String> mutableState7 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetForm$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceServicesScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1(presetKind, function1, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableState6, mutableState7);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            float f2 = 8;
            ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), "preset-save"), null, null, false, composer, 384, 56);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_preset_cred_note, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(f2), 0.0f, 0.0f, 13, null), 0L, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void PresetResult(final VoiceCatalogSnapshot voiceCatalogSnapshot, final List<VoiceModelRef> list, final VoiceCatalogViewModel voiceCatalogViewModel, final VoiceModelEnvironment voiceModelEnvironment, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1882068825);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(voiceCatalogSnapshot) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceCatalogViewModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceModelEnvironment) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1882068825, i3, -1, "com.wangzan101.mika.voice.ui.PresetResult (VoiceServicesScreen.kt:538)");
            }
            final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(voiceCatalogViewModel.getProbes(), null, composerStartRestartGroup, 0, 1);
            final String strStringResource = StringResources_androidKt.stringResource(R.string.voice_try_sample, composerStartRestartGroup, 0);
            ModelsScreenKt.Page(StringResources_androidKt.stringResource(R.string.voice_result_title, composerStartRestartGroup, 0), function0, ComposableLambdaKt.rememberComposableLambda(823525961, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt.PresetResult.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetResult$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: VoiceServicesScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C03061 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MikaColors $c;
                    final /* synthetic */ State<Map<String, VoiceProbeUi>> $probes$delegate;
                    final /* synthetic */ List<VoiceModelRef> $refs;
                    final /* synthetic */ String $sample;
                    final /* synthetic */ VoiceCatalogSnapshot $snapshot;
                    final /* synthetic */ VoiceCatalogViewModel $viewModel;
                    final /* synthetic */ VoiceModelEnvironment $voiceModels;

                    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetResult$1$1$WhenMappings */
                    /* JADX INFO: compiled from: VoiceServicesScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[VoiceCapability.values().length];
                            try {
                                iArr[VoiceCapability.STT.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[VoiceCapability.TTS.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[VoiceCapability.REALTIME.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    C03061(List<VoiceModelRef> list, VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceCatalogViewModel voiceCatalogViewModel, State<? extends Map<String, ? extends VoiceProbeUi>> state, String str, MikaColors mikaColors, VoiceModelEnvironment voiceModelEnvironment) {
                        this.$refs = list;
                        this.$snapshot = voiceCatalogSnapshot;
                        this.$viewModel = voiceCatalogViewModel;
                        this.$probes$delegate = state;
                        this.$sample = str;
                        this.$c = mikaColors;
                        this.$voiceModels = voiceModelEnvironment;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(VoiceModelRef voiceModelRef, VoiceModelEnvironment voiceModelEnvironment) {
                        int i = WhenMappings.$EnumSwitchMapping$0[voiceModelRef.getCapability().ordinal()];
                        if (i == 1) {
                            voiceModelEnvironment.getStt().select(voiceModelRef);
                        } else if (i == 2) {
                            voiceModelEnvironment.getTts().select(voiceModelRef);
                        } else {
                            if (i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            voiceModelEnvironment.getRealtime().select(voiceModelRef);
                        }
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        VoiceProbeUi.Idle idle;
                        boolean zAreEqual;
                        MikaColors mikaColors;
                        char c;
                        int i2;
                        Composer composer2;
                        int i3;
                        final VoiceModelEnvironment voiceModelEnvironment;
                        Composer composer3 = composer;
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        char c2 = 16;
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1925417302, i, -1, "com.wangzan101.mika.voice.ui.PresetResult.<anonymous>.<anonymous> (VoiceServicesScreen.kt:545)");
                        }
                        List<VoiceModelRef> list = this.$refs;
                        VoiceCatalogSnapshot voiceCatalogSnapshot = this.$snapshot;
                        VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
                        State<Map<String, VoiceProbeUi>> state = this.$probes$delegate;
                        String str = this.$sample;
                        MikaColors mikaColors2 = this.$c;
                        VoiceModelEnvironment voiceModelEnvironment2 = this.$voiceModels;
                        int i4 = 0;
                        int i5 = 0;
                        for (Object obj : list) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final VoiceModelRef voiceModelRef = (VoiceModelRef) obj;
                            VoiceModel voiceModelModelOf = VoiceSetupKt.modelOf(voiceCatalogSnapshot, voiceModelRef);
                            if (voiceModelModelOf == null) {
                                mikaColors = mikaColors2;
                                c = c2;
                                composer2 = composer3;
                                voiceModelEnvironment = voiceModelEnvironment2;
                                i3 = i4;
                            } else {
                                String strProbeFingerprint = voiceCatalogViewModel.probeFingerprint(voiceModelRef);
                                if (strProbeFingerprint == null || (idle = (VoiceProbeUi) VoiceServicesScreenKt.PresetResult$lambda$120(state).get(strProbeFingerprint)) == null) {
                                    idle = VoiceProbeUi.Idle.INSTANCE;
                                }
                                VoiceProbeUi voiceProbeUi = idle;
                                int i7 = WhenMappings.$EnumSwitchMapping$0[voiceModelRef.getCapability().ordinal()];
                                if (i7 == 1) {
                                    zAreEqual = Intrinsics.areEqual(voiceCatalogSnapshot.getSelections().getStt(), new SttSelection.Model(voiceModelRef));
                                } else if (i7 == 2) {
                                    zAreEqual = Intrinsics.areEqual(voiceCatalogSnapshot.getSelections().getTts(), voiceModelRef);
                                } else {
                                    if (i7 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    zAreEqual = Intrinsics.areEqual(voiceCatalogSnapshot.getSelections().getRealtime(), voiceModelRef);
                                }
                                boolean z = zAreEqual;
                                mikaColors = mikaColors2;
                                VoiceModelEnvironment voiceModelEnvironment3 = voiceModelEnvironment2;
                                RowsKt.m9161ListRowkE2Emc(null, VoiceCatalogScreenKt.voiceModelDisplayName(voiceModelModelOf, composer3, i4), VoiceServicesScreenKt.capabilityLine(SetsKt.setOf(voiceModelRef.getCapability()), composer3, i4), i5 == 0 ? 1 : i4, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(948103170, true, new VoiceServicesScreenKt$PresetResult$1$1$1$1(voiceModelRef, voiceCatalogViewModel, str, voiceProbeUi), composer3, 54), composer, 6, 3072, 8176);
                                String strStringResource = null;
                                float f = 16;
                                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null);
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
                                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                if (Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Idle.INSTANCE)) {
                                    composer.startReplaceGroup(-257832000);
                                    composer.endReplaceGroup();
                                } else if (Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Running.INSTANCE)) {
                                    composer.startReplaceGroup(-1809430741);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_catalog_testing, composer, 0);
                                    composer.endReplaceGroup();
                                } else if (voiceProbeUi instanceof VoiceProbeUi.Listening) {
                                    composer.startReplaceGroup(-257661623);
                                    String transcript = ((VoiceProbeUi.Listening) voiceProbeUi).getTranscript();
                                    if (StringsKt.isBlank(transcript)) {
                                        transcript = StringResources_androidKt.stringResource(R.string.voice_catalog_listening, composer, 0);
                                    }
                                    strStringResource = transcript;
                                    composer.endReplaceGroup();
                                } else if (voiceProbeUi instanceof VoiceProbeUi.Failed) {
                                    composer.startReplaceGroup(-1809423101);
                                    composer.endReplaceGroup();
                                    strStringResource = ((VoiceProbeUi.Failed) voiceProbeUi).getError().getDetail();
                                } else {
                                    if (!Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Verified.INSTANCE)) {
                                        composer.startReplaceGroup(-1809433925);
                                        composer.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    composer.startReplaceGroup(-1809421268);
                                    strStringResource = StringResources_androidKt.stringResource(R.string.voice_catalog_verified, composer, 0);
                                    composer.endReplaceGroup();
                                }
                                String str2 = strStringResource == null ? "" : strStringResource;
                                Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null);
                                TextStyle hint = MikaType.INSTANCE.getHint();
                                c = 16;
                                TextKt.m2375Text4IGK_g(str2, modifierM687paddingqDBjuR0$default2, voiceProbeUi instanceof VoiceProbeUi.Failed ? mikaColors.getBad() : Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Verified.INSTANCE) ? mikaColors.getOk() : mikaColors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint, composer, 0, 1572864, 65528);
                                if (z) {
                                    i2 = R.string.voice_result_in_use;
                                } else {
                                    int i8 = WhenMappings.$EnumSwitchMapping$0[voiceModelRef.getCapability().ordinal()];
                                    if (i8 == 1) {
                                        i2 = R.string.voice_use_for_stt;
                                    } else if (i8 == 2) {
                                        i2 = R.string.voice_use_for_tts;
                                    } else {
                                        if (i8 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        i2 = R.string.voice_use_for_realtime;
                                    }
                                }
                                composer2 = composer;
                                i3 = 0;
                                String strStringResource2 = StringResources_androidKt.stringResource(i2, composer2, 0);
                                ButtonKind buttonKind = ButtonKind.Secondary;
                                ButtonSize buttonSize = ButtonSize.Small;
                                boolean z2 = !z;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                String lowerCase = voiceModelRef.getCapability().name().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                Modifier modifierTestTag = TestTagKt.testTag(companion, "use-" + lowerCase);
                                composer2.startReplaceGroup(-1633490746);
                                voiceModelEnvironment = voiceModelEnvironment3;
                                boolean zChanged = composer2.changed(voiceModelRef) | composer2.changedInstance(voiceModelEnvironment);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$PresetResult$1$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return VoiceServicesScreenKt.C18271.C03061.invoke$lambda$5$lambda$4$lambda$3$lambda$2(voiceModelRef, voiceModelEnvironment);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue, modifierTestTag, buttonKind, buttonSize, z2, composer, 27648, 0);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerEnd(composer);
                            }
                            composer3 = composer2;
                            i4 = i3;
                            voiceModelEnvironment2 = voiceModelEnvironment;
                            i5 = i6;
                            c2 = c;
                            mikaColors2 = mikaColors;
                            str = str;
                            state = state;
                            voiceCatalogViewModel = voiceCatalogViewModel;
                            voiceCatalogSnapshot = voiceCatalogSnapshot;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(Composer composer2, int i4) {
                    if ((i4 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(823525961, i4, -1, "com.wangzan101.mika.voice.ui.PresetResult.<anonymous> (VoiceServicesScreen.kt:543)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_result_lead, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(4), 0.0f, Dp.m6302constructorimpl(12), 5, null), colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer2, 48, 1572864, 65528);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1925417302, true, new C03061(list, voiceCatalogSnapshot, voiceCatalogViewModel, stateCollectAsState, strStringResource, colors, voiceModelEnvironment), composer2, 54), composer2, 48, 1);
                    ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.voice_result_done, composer2, 0), function0, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ButtonKind.Secondary, null, false, composer2, 3456, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 9) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceServicesScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceServicesScreenKt.PresetResult$lambda$121(voiceCatalogSnapshot, list, voiceCatalogViewModel, voiceModelEnvironment, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final VoiceCatalogSnapshot VoiceServicesScreen$lambda$1(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }

    private static final List<Provider> VoiceServicesScreen$lambda$2(State<? extends List<Provider>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TextEntryDialog$lambda$75(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VendorForm$lambda$90(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetForm$lambda$95(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetForm$lambda$99(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetForm$lambda$103(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetForm$lambda$107(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetForm$lambda$111(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetForm$lambda$115(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PresetForm$lambda$118(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, VoiceProbeUi> PresetResult$lambda$120(State<? extends Map<String, ? extends VoiceProbeUi>> state) {
        return (Map) state.getValue();
    }
}
