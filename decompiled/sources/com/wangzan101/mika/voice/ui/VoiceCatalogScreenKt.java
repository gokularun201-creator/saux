package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.voice.model.ChatInputAudioData;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.RealtimeProtocol;
import com.wangzan101.mika.voice.model.SttBinding;
import com.wangzan101.mika.voice.model.SttProtocol;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.TtsSelectionController;
import com.wangzan101.mika.voice.model.VoiceAccount;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelOrigin;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceService;
import com.wangzan101.mika.voice.model.VoiceVerification;
import com.wangzan101.mika.voice.model.VoiceVerificationRecord;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: VoiceCatalogScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u0003\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0007\u001a#\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0007¢\u0006\u0002\u0010\u000e\u001a#\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0001¢\u0006\u0002\u0010\u0012\u001a\u001e\u0010\u0013\u001a\u00020\t*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002\u001a\u0083\u0001\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0 2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0 2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\t0#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020%0 H\u0003¢\u0006\u0002\u0010&\u001ay\u0010'\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\t0#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020%0 H\u0003¢\u0006\u0002\u0010+\u001aS\u0010,\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020%2\u0006\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0002\u00103\u001a\u0014\u00100\u001a\u00020)*\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\u0015\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u000206H\u0003¢\u0006\u0002\u00107\u001a-\u00108\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u00010\u00032\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0003¢\u0006\u0002\u0010;\u001aW\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u00062\u001c\u0010>\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030@\u0012\u0004\u0012\u00020\u00060?0\u001c2\u0006\u0010A\u001a\u00020\u00062\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0 2\u0006\u00102\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010C\u001a\"\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010.\u001a\u00020G2\u0006\u0010H\u001a\u00020\u0006H\u0000\u001a\"\u0010I\u001a\u00020J2\b\u0010F\u001a\u0004\u0018\u00010J2\u0006\u0010.\u001a\u00020K2\u0006\u0010H\u001a\u00020\u0006H\u0000\u001a\"\u0010L\u001a\u00020M2\b\u0010F\u001a\u0004\u0018\u00010M2\u0006\u0010.\u001a\u00020N2\u0006\u0010H\u001a\u00020\u0006H\u0000\u001a<\u0010O\u001a\u00020)2\u0006\u0010P\u001a\u00020Q2\b\u00109\u001a\u0004\u0018\u00010\u00032\b\u0010R\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020)2\u0006\u0010S\u001a\u00020\u0006H\u0002\u001aC\u0010T\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u00062\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0 2\u0006\u00102\u001a\u00020\u00062\b\b\u0002\u0010W\u001a\u00020)H\u0003¢\u0006\u0002\u0010X\u001a\u0015\u0010Y\u001a\u00020\u00062\u0006\u0010.\u001a\u00020GH\u0003¢\u0006\u0002\u0010Z\u001a\u0015\u0010[\u001a\u00020\u00062\u0006\u0010.\u001a\u00020KH\u0003¢\u0006\u0002\u0010\\\u001a\u0012\u0010]\u001a\u0004\u0018\u00010\u00062\u0006\u0010^\u001a\u00020\u0006H\u0002\u001a\u0015\u0010_\u001a\u00020\u00062\u0006\u0010.\u001a\u00020NH\u0003¢\u0006\u0002\u0010`¨\u0006a²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\u0016\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020%0cX\u008a\u0084\u0002²\u0006\n\u0010d\u001a\u00020)X\u008a\u008e\u0002²\u0006\f\u00109\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010e\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010f\u001a\u00020)X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"systemModelDisplayNameRes", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "(Lcom/wangzan101/mika/voice/model/VoiceModel;)Ljava/lang/Integer;", "voiceModelDisplayName", "", "(Lcom/wangzan101/mika/voice/model/VoiceModel;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "VoiceCatalogScreen", "", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "VoiceCatalogContent", "viewModel", "Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;", "(Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "test", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "ServiceGroup", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", "models", "", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "onEdit", "Lkotlin/Function1;", "onDelete", "onTest", "Lkotlin/Function2;", "probeState", "Lcom/wangzan101/mika/voice/ui/VoiceProbeUi;", "(Lcom/wangzan101/mika/voice/model/VoiceService;Ljava/util/List;Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ModelRow", "first", "", "system", "(Lcom/wangzan101/mika/voice/model/VoiceModel;ZZLcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "CapabilityBadge", "label", "protocol", "ui", "verified", "testLabel", "tag", "(Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/ui/VoiceProbeUi;ZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "accountLabel", "account", "Lcom/wangzan101/mika/voice/model/VoiceAccount;", "(Lcom/wangzan101/mika/voice/model/VoiceAccount;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "VoiceCatalogSheet", "editing", "onDismiss", "(Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;Lcom/wangzan101/mika/voice/model/VoiceModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ProtocolBlock", TerminalActivity.EXTRA_TITLE, "options", "Lkotlin/Pair;", "", UiStates.SELECTED, "onSelect", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "editedSttBinding", "Lcom/wangzan101/mika/voice/model/SttBinding;", "saved", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "endpoint", "editedTtsBinding", "Lcom/wangzan101/mika/voice/model/TtsBinding;", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "editedRealtimeBinding", "Lcom/wangzan101/mika/voice/model/RealtimeBinding;", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "save", "form", "Lcom/wangzan101/mika/voice/ui/CatalogForm;", "existingService", "sampleText", "SheetField", "value", "onChange", "secret", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "sttProtocolLabel", "(Lcom/wangzan101/mika/voice/model/SttProtocol;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "ttsProtocolLabel", "(Lcom/wangzan101/mika/voice/model/TtsProtocol;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "vendorProtocolName", "name", "realtimeProtocolLabel", "(Lcom/wangzan101/mika/voice/model/RealtimeProtocol;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "probes", "", "sheetOpen", "deleting", "confirmingRepair"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCatalogScreenKt {

    /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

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
            int[] iArr2 = new int[AccountSource.values().length];
            try {
                iArr2[AccountSource.Existing.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AccountSource.Owned.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AccountSource.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SttProtocol.values().length];
            try {
                iArr3[SttProtocol.AndroidSystem.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[SttProtocol.AudioTranscriptions.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[SttProtocol.ChatInputAudio.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[SttProtocol.GeminiInline.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SttProtocol.DoubaoStreaming.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SttProtocol.FunAsrStreaming.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[SttProtocol.BailianStreaming.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TtsProtocol.values().length];
            try {
                iArr4[TtsProtocol.AndroidSystem.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[TtsProtocol.OpenAiSpeech.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[TtsProtocol.GeminiTts.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[RealtimeProtocol.values().length];
            try {
                iArr5[RealtimeProtocol.VolcDuplex.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[RealtimeProtocol.OpenAiRealtime.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapabilityBadge$lambda$34(VoiceModelRef voiceModelRef, String str, String str2, VoiceProbeUi voiceProbeUi, boolean z, String str3, String str4, Function0 function0, int i, Composer composer, int i2) {
        CapabilityBadge(voiceModelRef, str, str2, voiceProbeUi, z, str3, str4, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelRow$lambda$30(VoiceModel voiceModel, boolean z, boolean z2, VoiceCatalogSnapshot voiceCatalogSnapshot, Function0 function0, Function0 function1, Function2 function2, Function1 function3, int i, Composer composer, int i2) {
        ModelRow(voiceModel, z, z2, voiceCatalogSnapshot, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProtocolBlock$lambda$44(String str, List list, String str2, Function1 function1, String str3, int i, Composer composer, int i2) {
        ProtocolBlock(str, list, str2, function1, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServiceGroup$lambda$25(VoiceService voiceService, List list, VoiceCatalogSnapshot voiceCatalogSnapshot, Function1 function1, Function1 function2, Function2 function3, Function1 function4, int i, Composer composer, int i2) {
        ServiceGroup(voiceService, list, voiceCatalogSnapshot, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetField$lambda$49(String str, String str2, Function1 function1, String str3, boolean z, int i, int i2, Composer composer, int i3) {
        SheetField(str, str2, function1, str3, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogContent$lambda$23(VoiceCatalogViewModel voiceCatalogViewModel, Function0 function0, int i, Composer composer, int i2) {
        VoiceCatalogContent(voiceCatalogViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogScreen$lambda$1(VoiceModelEnvironment voiceModelEnvironment, Function0 function0, int i, Composer composer, int i2) {
        VoiceCatalogScreen(voiceModelEnvironment, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogSheet$lambda$43(VoiceCatalogViewModel voiceCatalogViewModel, VoiceModel voiceModel, Function0 function0, int i, Composer composer, int i2) {
        VoiceCatalogSheet(voiceCatalogViewModel, voiceModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$ProtocolBlock(String str, List list, String str2, Function1 function1, String str3, Composer composer, int i) {
        ProtocolBlock(str, list, str2, function1, str3, composer, i);
    }

    public static final /* synthetic */ void access$SheetField(String str, String str2, Function1 function1, String str3, boolean z, Composer composer, int i, int i2) {
        SheetField(str, str2, function1, str3, z, composer, i, i2);
    }

    public static final /* synthetic */ String access$realtimeProtocolLabel(RealtimeProtocol realtimeProtocol, Composer composer, int i) {
        return realtimeProtocolLabel(realtimeProtocol, composer, i);
    }

    public static final /* synthetic */ String access$sttProtocolLabel(SttProtocol sttProtocol, Composer composer, int i) {
        return sttProtocolLabel(sttProtocol, composer, i);
    }

    public static final /* synthetic */ String access$ttsProtocolLabel(TtsProtocol ttsProtocol, Composer composer, int i) {
        return ttsProtocolLabel(ttsProtocol, composer, i);
    }

    public static final Integer systemModelDisplayNameRes(VoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (Intrinsics.areEqual(model.getServiceId(), SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL().getServiceId()) && Intrinsics.areEqual(model.getId(), SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL().getId())) {
            return Integer.valueOf(R.string.voice_catalog_system_stt_name);
        }
        if (Intrinsics.areEqual(model.getServiceId(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL().getServiceId()) && Intrinsics.areEqual(model.getId(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL().getId())) {
            return Integer.valueOf(R.string.voice_catalog_system_tts_name);
        }
        return null;
    }

    public static final String voiceModelDisplayName(VoiceModel model, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        composer.startReplaceGroup(-628137092);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-628137092, i, -1, "com.wangzan101.mika.voice.ui.voiceModelDisplayName (VoiceCatalogScreen.kt:95)");
        }
        Integer numSystemModelDisplayNameRes = systemModelDisplayNameRes(model);
        String strStringResource = numSystemModelDisplayNameRes == null ? null : StringResources_androidKt.stringResource(numSystemModelDisplayNameRes.intValue(), composer, 0);
        if (strStringResource == null) {
            strStringResource = model.getDisplayName();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    public static final void VoiceCatalogScreen(final VoiceModelEnvironment voiceModels, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(voiceModels, "voiceModels");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1736108603);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(voiceModels) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1736108603, i2, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogScreen (VoiceCatalogScreen.kt:98)");
            }
            VoiceCatalogContent(VoiceSetupKt.rememberVoiceCatalogViewModel(voiceModels, composerStartRestartGroup, i2 & 14), onBack, composerStartRestartGroup, i2 & 112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCatalogScreenKt.VoiceCatalogScreen$lambda$1(voiceModels, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void VoiceCatalogContent(final VoiceCatalogViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        final MutableState mutableState;
        Composer composer2;
        final MutableState mutableState2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1538711103);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1538711103, i3, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogContent (VoiceCatalogScreen.kt:105)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSnapshot(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getProbes(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            PagePartsKt.SubPage(StringResources_androidKt.stringResource(R.string.voice_catalog_title, composerStartRestartGroup, 0), onBack, null, null, ComposableLambdaKt.rememberComposableLambda(-33921775, true, new C18221(viewModel, stateCollectAsState, mutableState6, mutableState4, mutableState3, stateCollectAsState2, mutableState5), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | CpioConstants.C_ISBLK, 12);
            composerStartRestartGroup.startReplaceGroup(-1232532179);
            if (VoiceCatalogContent$lambda$5(mutableState3)) {
                VoiceModel voiceModelVoiceCatalogContent$lambda$8 = VoiceCatalogContent$lambda$8(mutableState4);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCatalogScreenKt.VoiceCatalogContent$lambda$17$lambda$16(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                VoiceCatalogSheet(viewModel, voiceModelVoiceCatalogContent$lambda$8, (Function0) objRememberedValue6, composerStartRestartGroup, (i3 & 14) | 384);
            }
            composerStartRestartGroup.endReplaceGroup();
            final VoiceModel voiceModelVoiceCatalogContent$lambda$11 = VoiceCatalogContent$lambda$11(mutableState5);
            composerStartRestartGroup.startReplaceGroup(-1232525547);
            if (voiceModelVoiceCatalogContent$lambda$11 == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState5;
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCatalogScreenKt.VoiceCatalogContent$lambda$20$lambda$19$lambda$18(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    mutableState = mutableState5;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                DialogKt.MikaDialog((Function0) objRememberedValue7, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.getLambda$1687624802$app_release(), ComposableLambdaKt.rememberComposableLambda(-1600419805, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$3$2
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
                            ComposerKt.traceEventStart(-1600419805, i4, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogContent.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:180)");
                        }
                        TextKt.m2375Text4IGK_g(voiceModelVoiceCatalogContent$lambda$11.getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-593497116, true, new VoiceCatalogScreenKt$VoiceCatalogContent$3$3(viewModel, voiceModelVoiceCatalogContent$lambda$11, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(413425573, true, new VoiceCatalogScreenKt$VoiceCatalogContent$3$4(mutableState), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                Unit unit = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (VoiceCatalogContent$lambda$14(mutableState6)) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState6;
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCatalogScreenKt.VoiceCatalogContent$lambda$22$lambda$21(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                } else {
                    mutableState2 = mutableState6;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue8, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.m9333getLambda$55544858$app_release(), ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.getLambda$1630355077$app_release(), ComposableLambdaKt.rememberComposableLambda(-978712284, r14, new AnonymousClass5(coroutineScope, viewModel, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(707187651, true, new AnonymousClass6(mutableState2), composer2, 54), null, composer2, 224646, 66);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCatalogScreenKt.VoiceCatalogContent$lambda$23(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean VoiceCatalogContent$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceCatalogContent$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final VoiceModel VoiceCatalogContent$lambda$8(MutableState<VoiceModel> mutableState) {
        return mutableState.getValue();
    }

    private static final VoiceModel VoiceCatalogContent$lambda$11(MutableState<VoiceModel> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean VoiceCatalogContent$lambda$14(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceCatalogContent$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18221 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmingRepair$delegate;
        final /* synthetic */ MutableState<VoiceModel> $deleting$delegate;
        final /* synthetic */ MutableState<VoiceModel> $editing$delegate;
        final /* synthetic */ State<Map<String, VoiceProbeUi>> $probes$delegate;
        final /* synthetic */ MutableState<Boolean> $sheetOpen$delegate;
        final /* synthetic */ State<VoiceCatalogSnapshot> $snapshot$delegate;
        final /* synthetic */ VoiceCatalogViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        C18221(VoiceCatalogViewModel voiceCatalogViewModel, State<VoiceCatalogSnapshot> state, MutableState<Boolean> mutableState, MutableState<VoiceModel> mutableState2, MutableState<Boolean> mutableState3, State<? extends Map<String, ? extends VoiceProbeUi>> state2, MutableState<VoiceModel> mutableState4) {
            this.$viewModel = voiceCatalogViewModel;
            this.$snapshot$delegate = state;
            this.$confirmingRepair$delegate = mutableState;
            this.$editing$delegate = mutableState2;
            this.$sheetOpen$delegate = mutableState3;
            this.$probes$delegate = state2;
            this.$deleting$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState) {
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$15(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(MutableState mutableState, MutableState mutableState2) {
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$9(mutableState, null);
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$6(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$7$lambda$6(MutableState mutableState, MutableState mutableState2, VoiceModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$9(mutableState, model);
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$6(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$9$lambda$8(MutableState mutableState, VoiceModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$12(mutableState, model);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$15$lambda$11$lambda$10(VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelRef ref, TtsRequest ttsRequest) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
            Intrinsics.checkNotNullParameter(ref, "ref");
            VoiceCatalogScreenKt.test(voiceCatalogViewModel, ref, ttsRequest);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VoiceProbeUi invoke$lambda$15$lambda$14$lambda$13(VoiceCatalogViewModel voiceCatalogViewModel, State state, VoiceModelRef ref) {
            VoiceProbeUi voiceProbeUi;
            Intrinsics.checkNotNullParameter(ref, "ref");
            String strProbeFingerprint = voiceCatalogViewModel.probeFingerprint(ref);
            return (strProbeFingerprint == null || (voiceProbeUi = (VoiceProbeUi) VoiceCatalogScreenKt.VoiceCatalogContent$lambda$3(state).get(strProbeFingerprint)) == null) ? VoiceProbeUi.Idle.INSTANCE : voiceProbeUi;
        }

        public final void invoke(ColumnScope SubPage, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(SubPage, "$this$SubPage");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-33921775, i, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogContent.<anonymous> (VoiceCatalogScreen.kt:115)");
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_catalog_sub, composer, 0), null, 0L, composer, 0, 6);
            VoiceModelError migrationError = this.$viewModel.getMigrationError();
            composer.startReplaceGroup(1760916042);
            if (migrationError != null) {
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_catalog_migration_failed, composer, 0), PillTone.Warn, TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-migration-error"), composer, 432, 0);
                RowsKt.m9157FooterNoteFNF3uiM(migrationError.getDetail(), null, 0L, composer, 0, 6);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1760924610);
            int i2 = 5004770;
            if (VoiceCatalogScreenKt.VoiceCatalogContent$lambda$2(this.$snapshot$delegate).getError() != null) {
                float f = 12;
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_catalog_read_failed, composer, 0), PillTone.Warn, TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-read-failed"), composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer, 6);
                String strStringResource = StringResources_androidKt.stringResource(R.string.voice_catalog_repair, composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$confirmingRepair$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCatalogScreenKt.C18221.invoke$lambda$2$lambda$1(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "voice-catalog-repair"), null, null, false, composer, 432, 56);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return;
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(8)), composer, 6);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_catalog_add, composer, 0);
            int i3 = -1633490746;
            composer.startReplaceGroup(-1633490746);
            final MutableState<VoiceModel> mutableState2 = this.$editing$delegate;
            final MutableState<Boolean> mutableState3 = this.$sheetOpen$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCatalogScreenKt.C18221.invoke$lambda$4$lambda$3(mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue2, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "voice-catalog-add"), null, null, false, composer, 432, 56);
            List<VoiceModel> models = VoiceCatalogScreenKt.VoiceCatalogContent$lambda$2(this.$snapshot$delegate).getModels();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : models) {
                String serviceId = ((VoiceModel) obj).getServiceId();
                Object obj2 = linkedHashMap.get(serviceId);
                if (obj2 == null) {
                    obj2 = (List) new ArrayList();
                    linkedHashMap.put(serviceId, obj2);
                }
                ((List) obj2).add(obj);
            }
            composer.startReplaceGroup(1760953299);
            if (VoiceCatalogScreenKt.VoiceCatalogContent$lambda$2(this.$snapshot$delegate).getServices().isEmpty() && VoiceCatalogScreenKt.VoiceCatalogContent$lambda$2(this.$snapshot$delegate).getModels().isEmpty()) {
                SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), composer, 6);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.voice_catalog_empty, composer, 0), TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-empty"), 0L, composer, 48, 4);
            }
            composer.endReplaceGroup();
            List<VoiceService> services = VoiceCatalogScreenKt.VoiceCatalogContent$lambda$2(this.$snapshot$delegate).getServices();
            final VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
            final State<Map<String, VoiceProbeUi>> state = this.$probes$delegate;
            State<VoiceCatalogSnapshot> state2 = this.$snapshot$delegate;
            final MutableState<VoiceModel> mutableState4 = this.$editing$delegate;
            final MutableState<Boolean> mutableState5 = this.$sheetOpen$delegate;
            final MutableState<VoiceModel> mutableState6 = this.$deleting$delegate;
            for (VoiceService voiceService : services) {
                List listEmptyList = (List) linkedHashMap.get(voiceService.getId());
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                VoiceCatalogSnapshot voiceCatalogSnapshotVoiceCatalogContent$lambda$2 = VoiceCatalogScreenKt.VoiceCatalogContent$lambda$2(state2);
                composer.startReplaceGroup(i3);
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return VoiceCatalogScreenKt.C18221.invoke$lambda$15$lambda$7$lambda$6(mutableState4, mutableState5, (VoiceModel) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function1 function1 = (Function1) objRememberedValue3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(i2);
                Object objRememberedValue4 = composer.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$1$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return VoiceCatalogScreenKt.C18221.invoke$lambda$15$lambda$9$lambda$8(mutableState6, (VoiceModel) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function1 function2 = (Function1) objRememberedValue4;
                composer.endReplaceGroup();
                composer.startReplaceGroup(i2);
                boolean zChangedInstance = composer.changedInstance(voiceCatalogViewModel);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$1$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return VoiceCatalogScreenKt.C18221.invoke$lambda$15$lambda$11$lambda$10(voiceCatalogViewModel, (VoiceModelRef) obj3, (TtsRequest) obj4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                Function2 function3 = (Function2) objRememberedValue5;
                composer.endReplaceGroup();
                composer.startReplaceGroup(i3);
                boolean zChangedInstance2 = composer.changedInstance(voiceCatalogViewModel) | composer.changed(state);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$1$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return VoiceCatalogScreenKt.C18221.invoke$lambda$15$lambda$14$lambda$13(voiceCatalogViewModel, state, (VoiceModelRef) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                composer.endReplaceGroup();
                VoiceCatalogScreenKt.ServiceGroup(voiceService, listEmptyList, voiceCatalogSnapshotVoiceCatalogContent$lambda$2, function1, function2, function3, (Function1) objRememberedValue6, composer, 27648);
                mutableState5 = mutableState5;
                mutableState6 = mutableState6;
                mutableState4 = mutableState4;
                i2 = 5004770;
                i3 = -1633490746;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogContent$lambda$17$lambda$16(MutableState mutableState) {
        VoiceCatalogContent$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogContent$lambda$20$lambda$19$lambda$18(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCatalogContent$lambda$22$lambda$21(MutableState mutableState) {
        VoiceCatalogContent$lambda$15(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$6, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmingRepair$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$confirmingRepair$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$15(mutableState, false);
            return Unit.INSTANCE;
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
                ComposerKt.traceEventStart(707187651, i, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogContent.<anonymous> (VoiceCatalogScreen.kt:199)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmingRepair$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCatalogScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.m9334getLambda$909701018$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$5, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmingRepair$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ VoiceCatalogViewModel $viewModel;

        AnonymousClass5(CoroutineScope coroutineScope, VoiceCatalogViewModel voiceCatalogViewModel, MutableState<Boolean> mutableState) {
            this.$scope = coroutineScope;
            this.$viewModel = voiceCatalogViewModel;
            this.$confirmingRepair$delegate = mutableState;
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
                ComposerKt.traceEventStart(-978712284, i, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogContent.<anonymous> (VoiceCatalogScreen.kt:201)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$viewModel);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$confirmingRepair$delegate;
            final VoiceCatalogViewModel voiceCatalogViewModel = this.$viewModel;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogContent$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCatalogScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(coroutineScope, mutableState, voiceCatalogViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "voice-catalog-repair-confirm"), false, null, null, null, null, null, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.getLambda$1699366343$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, VoiceCatalogViewModel voiceCatalogViewModel) {
            VoiceCatalogScreenKt.VoiceCatalogContent$lambda$15(mutableState, false);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceCatalogScreenKt$VoiceCatalogContent$5$1$1$1(voiceCatalogViewModel, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void test(VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelRef voiceModelRef, TtsRequest ttsRequest) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        int i = WhenMappings.$EnumSwitchMapping$0[voiceModelRef.getCapability().ordinal()];
        if (i == 1) {
            voiceCatalogViewModel.verifyStt(voiceModelRef);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            voiceCatalogViewModel.verifyRealtime(voiceModelRef);
        } else {
            if (ttsRequest == null) {
                throw new IllegalArgumentException("TTS test requires sample text".toString());
            }
            voiceCatalogViewModel.verifyTts(voiceModelRef, ttsRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ServiceGroup(final VoiceService voiceService, final List<VoiceModel> list, final VoiceCatalogSnapshot voiceCatalogSnapshot, final Function1<? super VoiceModel, Unit> function1, final Function1<? super VoiceModel, Unit> function2, final Function2<? super VoiceModelRef, ? super TtsRequest, Unit> function3, final Function1<? super VoiceModelRef, ? extends VoiceProbeUi> function4, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1354044591);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(voiceService) : composerStartRestartGroup.changedInstance(voiceService) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceCatalogSnapshot) ? 256 : 128;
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
                ComposerKt.traceEventStart(-1354044591, i2, -1, "com.wangzan101.mika.voice.ui.ServiceGroup (VoiceCatalogScreen.kt:230)");
            }
            SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-49396898, true, new C18211(list, voiceService, Intrinsics.areEqual(voiceService.getId(), SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE().getId()), voiceCatalogSnapshot, function1, function2, function3, function4), composerStartRestartGroup, 54), composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCatalogScreenKt.ServiceGroup$lambda$25(voiceService, list, voiceCatalogSnapshot, function1, function2, function3, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ServiceGroup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18211 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ List<VoiceModel> $models;
        final /* synthetic */ Function1<VoiceModel, Unit> $onDelete;
        final /* synthetic */ Function1<VoiceModel, Unit> $onEdit;
        final /* synthetic */ Function2<VoiceModelRef, TtsRequest, Unit> $onTest;
        final /* synthetic */ Function1<VoiceModelRef, VoiceProbeUi> $probeState;
        final /* synthetic */ VoiceService $service;
        final /* synthetic */ VoiceCatalogSnapshot $snapshot;
        final /* synthetic */ boolean $system;

        /* JADX WARN: Multi-variable type inference failed */
        C18211(List<VoiceModel> list, VoiceService voiceService, boolean z, VoiceCatalogSnapshot voiceCatalogSnapshot, Function1<? super VoiceModel, Unit> function1, Function1<? super VoiceModel, Unit> function2, Function2<? super VoiceModelRef, ? super TtsRequest, Unit> function3, Function1<? super VoiceModelRef, ? extends VoiceProbeUi> function4) {
            this.$models = list;
            this.$service = voiceService;
            this.$system = z;
            this.$snapshot = voiceCatalogSnapshot;
            this.$onEdit = function1;
            this.$onDelete = function2;
            this.$onTest = function3;
            this.$probeState = function4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$2$lambda$1(Function1 function1, VoiceModel voiceModel) {
            function1.invoke(voiceModel);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4$lambda$3(Function1 function1, VoiceModel voiceModel) {
            function1.invoke(voiceModel);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-49396898, i, -1, "com.wangzan101.mika.voice.ui.ServiceGroup.<anonymous> (VoiceCatalogScreen.kt:233)");
            }
            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(10));
            VoiceService voiceService = this.$service;
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN4);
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
            String name = voiceService.getName();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            TextStyle body = MikaType.INSTANCE.getBody();
            TextKt.m2375Text4IGK_g(name, modifierWeight$default, MikaTheme.INSTANCE.getColors(composer, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), composer, 0, 0, 65528);
            TextKt.m2375Text4IGK_g(VoiceCatalogScreenKt.accountLabel(voiceService.getAccount(), composer, 0), TestTagKt.testTag(Modifier.INSTANCE, "voice-service-account-" + voiceService.getId()), MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            List<VoiceModel> list = this.$models;
            boolean z = this.$system;
            VoiceCatalogSnapshot voiceCatalogSnapshot = this.$snapshot;
            final Function1<VoiceModel, Unit> function1 = this.$onEdit;
            final Function1<VoiceModel, Unit> function2 = this.$onDelete;
            Function2<VoiceModelRef, TtsRequest, Unit> function3 = this.$onTest;
            Function1<VoiceModelRef, VoiceProbeUi> function4 = this.$probeState;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final VoiceModel voiceModel = (VoiceModel) obj;
                boolean z2 = i2 == 0;
                boolean z3 = z && (Intrinsics.areEqual(voiceModel.getId(), SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL().getId()) || Intrinsics.areEqual(voiceModel.getId(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL().getId()));
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(function1) | composer.changedInstance(voiceModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ServiceGroup$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCatalogScreenKt.C18211.invoke$lambda$5$lambda$2$lambda$1(function1, voiceModel);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(function2) | composer.changedInstance(voiceModel);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ServiceGroup$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCatalogScreenKt.C18211.invoke$lambda$5$lambda$4$lambda$3(function2, voiceModel);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                VoiceCatalogScreenKt.ModelRow(voiceModel, z2, z3, voiceCatalogSnapshot, function0, (Function0) objRememberedValue2, function3, function4, composer, 0);
                i2 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ModelRow(final VoiceModel voiceModel, final boolean z, final boolean z2, final VoiceCatalogSnapshot voiceCatalogSnapshot, final Function0<Unit> function0, final Function0<Unit> function1, final Function2<? super VoiceModelRef, ? super TtsRequest, Unit> function2, final Function1<? super VoiceModelRef, ? extends VoiceProbeUi> function3, Composer composer, final int i) {
        int i2;
        Composer composer2;
        boolean z3;
        Composer composerStartRestartGroup = composer.startRestartGroup(2123173972);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(voiceModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceCatalogSnapshot) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((4793475 & i2) == 4793474 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2123173972, i2, -1, "com.wangzan101.mika.voice.ui.ModelRow (VoiceCatalogScreen.kt:272)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_catalog_tts_sample, composerStartRestartGroup, 0);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12)), "voice-model-" + voiceModel.getId());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            String strVoiceModelDisplayName = voiceModelDisplayName(voiceModel, composerStartRestartGroup, i2 & 14);
            TextStyle body = MikaType.INSTANCE.getBody();
            TextKt.m2375Text4IGK_g(strVoiceModelDisplayName, (Modifier) null, colors.getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, 0, 0, 65530);
            TextKt.m2375Text4IGK_g(voiceModel.getId(), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 0, 1572864, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1438400296);
            if (!z2) {
                ButtonKt.TextButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "voice-model-edit-" + voiceModel.getId()), false, null, null, null, null, null, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.m9332getLambda$1443849082$app_release(), composerStartRestartGroup, ((i2 >> 12) & 14) | LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
                ButtonKt.TextButton(function1, TestTagKt.testTag(Modifier.INSTANCE, "voice-model-delete-" + voiceModel.getId()), false, null, null, null, null, null, null, ComposableSingletons$VoiceCatalogScreenKt.INSTANCE.m9331getLambda$1239076611$app_release(), composerStartRestartGroup, ((i2 >> 15) & 14) | LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float f = 6;
            composer2 = composerStartRestartGroup;
            FlowLayoutKt.FlowRow(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(2096061103, true, new VoiceCatalogScreenKt$ModelRow$1$2(voiceModel, function3, voiceCatalogSnapshot, function2, strStringResource), composerStartRestartGroup, 54), composer2, 1573302, 56);
            if (voiceModel.getCapabilities().isEmpty()) {
                z3 = false;
            } else {
                Set<VoiceCapability> capabilities = voiceModel.getCapabilities();
                if (!(capabilities instanceof Collection) || !capabilities.isEmpty()) {
                    Iterator<T> it = capabilities.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!verified(voiceCatalogSnapshot, new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), (VoiceCapability) it.next()))) {
                                z3 = false;
                            }
                        }
                    }
                }
                z3 = true;
            }
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(f)), composer2, 6);
            ControlsKt.StatusPill(StringResources_androidKt.stringResource(z3 ? R.string.voice_catalog_verified : R.string.voice_catalog_unverified, composer2, 0), z3 ? PillTone.Ok : PillTone.Warn, TestTagKt.testTag(Modifier.INSTANCE, "voice-status-" + voiceModel.getId()), composer2, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCatalogScreenKt.ModelRow$lambda$30(voiceModel, z, z2, voiceCatalogSnapshot, function0, function1, function2, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CapabilityBadge(final VoiceModelRef voiceModelRef, final String str, final String str2, final VoiceProbeUi voiceProbeUi, final boolean z, final String str3, final String str4, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-876545647);
        if ((i & 48) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? composerStartRestartGroup.changed(voiceProbeUi) : composerStartRestartGroup.changedInstance(voiceProbeUi) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(str4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((4793489 & i2) != 4793488 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-876545647, i2, -1, "com.wangzan101.mika.voice.ui.CapabilityBadge (VoiceCatalogScreen.kt:354)");
            }
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, str4);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(6));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextStyle hint = MikaType.INSTANCE.getHint();
            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, hint.m5813copyp1EtxEg((16777183 & 1) != 0 ? hint.spanStyle.m5737getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? hint.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? hint.spanStyle.getFontWeight() : FontWeight.INSTANCE.getSemiBold(), (16777183 & 8) != 0 ? hint.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? hint.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? hint.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? hint.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? hint.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? hint.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? hint.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? hint.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? hint.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? hint.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? hint.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? hint.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? hint.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? hint.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? hint.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? hint.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? hint.platformStyle : null, (16777183 & 1048576) != 0 ? hint.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? hint.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? hint.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? hint.paragraphStyle.getTextMotion() : null), composerStartRestartGroup, (i2 >> 3) & 14, 0, 65530);
            TextKt.m2375Text4IGK_g(str2, (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, (i2 >> 6) & 14, 1572864, 65530);
            composerStartRestartGroup.startReplaceGroup(522140915);
            if (!(voiceProbeUi instanceof VoiceProbeUi.Running)) {
                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(478468035, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$CapabilityBadge$1$1$1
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
                            ComposerKt.traceEventStart(478468035, i3, -1, "com.wangzan101.mika.voice.ui.CapabilityBadge.<anonymous>.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:361)");
                        }
                        TextKt.m2375Text4IGK_g(str3, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer2, 0, 1572864, 65534);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 21) & 14) | LZMA2Options.DICT_SIZE_MAX, 510);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Idle.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(-1314357173);
                composerStartRestartGroup.endReplaceGroup();
            } else if (Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Running.INSTANCE)) {
                composerStartRestartGroup.startReplaceGroup(-1314355792);
                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_catalog_testing, composerStartRestartGroup, 0), PillTone.Warn, null, composerStartRestartGroup, 48, 4);
                composerStartRestartGroup.endReplaceGroup();
            } else if (voiceProbeUi instanceof VoiceProbeUi.Listening) {
                composerStartRestartGroup.startReplaceGroup(-2090206923);
                composerStartRestartGroup.startReplaceGroup(-1314350973);
                String transcript = ((VoiceProbeUi.Listening) voiceProbeUi).getTranscript();
                if (StringsKt.isBlank(transcript)) {
                    transcript = StringResources_androidKt.stringResource(R.string.voice_catalog_listening, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m2375Text4IGK_g(transcript, (Modifier) null, colors.getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 0, 1572864, 65530);
                composerStartRestartGroup.endReplaceGroup();
            } else if (voiceProbeUi instanceof VoiceProbeUi.Failed) {
                composerStartRestartGroup.startReplaceGroup(-2090006880);
                TextKt.m2375Text4IGK_g(((VoiceProbeUi.Failed) voiceProbeUi).getError().getDetail(), (Modifier) null, colors.getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, 0, 1572864, 65530);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Verified.INSTANCE)) {
                    composerStartRestartGroup.startReplaceGroup(-1314358032);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-1314342449);
                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_catalog_verified, composerStartRestartGroup, 0), PillTone.Ok, null, composerStartRestartGroup, 48, 4);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.startReplaceGroup(-1314339472);
            if (Intrinsics.areEqual(voiceProbeUi, VoiceProbeUi.Idle.INSTANCE) && z) {
                ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_catalog_verified, composerStartRestartGroup, 0), PillTone.Ok, null, composerStartRestartGroup, 48, 4);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCatalogScreenKt.CapabilityBadge$lambda$34(voiceModelRef, str, str2, voiceProbeUi, z, str3, str4, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean verified(VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceModelRef voiceModelRef) {
        List<VoiceVerificationRecord> verifications = voiceCatalogSnapshot.getVerifications();
        if ((verifications instanceof Collection) && verifications.isEmpty()) {
            return false;
        }
        for (VoiceVerificationRecord voiceVerificationRecord : verifications) {
            if (Intrinsics.areEqual(voiceVerificationRecord.getRef(), voiceModelRef) && voiceVerificationRecord.getScope().length() == 0 && voiceVerificationRecord.getStatus() == VoiceVerification.Verified) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String accountLabel(VoiceAccount voiceAccount, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(1916607173);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1916607173, i, -1, "com.wangzan101.mika.voice.ui.accountLabel (VoiceCatalogScreen.kt:384)");
        }
        if (voiceAccount instanceof VoiceAccount.ExistingProvider) {
            strStringResource = ((VoiceAccount.ExistingProvider) voiceAccount).getProviderId();
        } else if (voiceAccount instanceof VoiceAccount.VoiceOwned) {
            strStringResource = ((VoiceAccount.VoiceOwned) voiceAccount).getSecretId();
        } else {
            if (!Intrinsics.areEqual(voiceAccount, VoiceAccount.None.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            strStringResource = StringResources_androidKt.stringResource(R.string.voice_catalog_account_none, composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0179  */
    /* JADX WARN: Code duplicated, block: B:107:0x0184  */
    /* JADX WARN: Code duplicated, block: B:108:0x0189  */
    /* JADX WARN: Code duplicated, block: B:110:0x018c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0196  */
    /* JADX WARN: Code duplicated, block: B:114:0x0198  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:71:0x010c  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0114  */
    /* JADX WARN: Code duplicated, block: B:76:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x011c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0124  */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    /* JADX WARN: Code duplicated, block: B:89:0x014a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0155  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a  */
    /* JADX WARN: Code duplicated, block: B:95:0x015d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0167  */
    /* JADX WARN: Code duplicated, block: B:99:0x0169  */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00b8, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void VoiceCatalogSheet(final VoiceCatalogViewModel voiceCatalogViewModel, final VoiceModel voiceModel, Function0<Unit> function0, Composer composer, int i) {
        int i2;
        VoiceService voiceService;
        CatalogForm catalogForm;
        boolean z;
        SttBinding stt;
        SttProtocol protocol;
        SttBinding stt2;
        String endpoint;
        boolean z2;
        TtsBinding tts;
        TtsProtocol protocol2;
        TtsBinding tts2;
        String endpoint2;
        boolean z3;
        RealtimeBinding realtime;
        RealtimeProtocol protocol3;
        RealtimeBinding realtime2;
        String endpoint3;
        VoiceAccount account;
        AccountSource accountSource;
        VoiceAccount account2;
        VoiceAccount.ExistingProvider existingProvider;
        String providerId;
        VoiceAccount account3;
        VoiceAccount.VoiceOwned voiceOwned;
        String secretId;
        Object obj;
        final int i3;
        final Function0<Unit> function1;
        Object next;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-739209994);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(voiceCatalogViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(voiceModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-739209994, i4, -1, "com.wangzan101.mika.voice.ui.VoiceCatalogSheet (VoiceCatalogScreen.kt:422)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(voiceCatalogViewModel.getSnapshot(), null, composerStartRestartGroup, 0, 1);
            if (voiceModel != null) {
                Iterator<T> it = VoiceCatalogSheet$lambda$36(stateCollectAsState).getServices().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((VoiceService) next).getId(), voiceModel.getServiceId()));
                voiceService = (VoiceService) next;
            } else {
                voiceService = null;
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(voiceModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                catalogForm = new CatalogForm();
                if (voiceService != null) {
                    account = voiceService.getAccount();
                    if (account instanceof VoiceAccount.ExistingProvider) {
                        accountSource = AccountSource.Existing;
                    } else if (account instanceof VoiceAccount.VoiceOwned) {
                        accountSource = AccountSource.Owned;
                    } else {
                        if (Intrinsics.areEqual(account, VoiceAccount.None.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        accountSource = AccountSource.None;
                    }
                    catalogForm.setAccountSource(accountSource);
                    catalogForm.setServiceName(voiceService.getName());
                    account2 = voiceService.getAccount();
                    if (account2 instanceof VoiceAccount.ExistingProvider) {
                        existingProvider = (VoiceAccount.ExistingProvider) account2;
                    } else {
                        existingProvider = null;
                    }
                    if (existingProvider != null) {
                        providerId = existingProvider.getProviderId();
                    } else {
                        providerId = null;
                    }
                    if (providerId == null) {
                        providerId = "";
                    }
                    catalogForm.setProviderId(providerId);
                    account3 = voiceService.getAccount();
                    if (account3 instanceof VoiceAccount.VoiceOwned) {
                        voiceOwned = (VoiceAccount.VoiceOwned) account3;
                    } else {
                        voiceOwned = null;
                    }
                    if (voiceOwned != null) {
                        secretId = voiceOwned.getSecretId();
                    } else {
                        secretId = null;
                    }
                    if (secretId == null) {
                        secretId = "";
                    }
                    catalogForm.setSecretId(secretId);
                }
                if (voiceModel != null) {
                    catalogForm.setModelId(voiceModel.getId());
                    catalogForm.setDisplayName(voiceModel.getDisplayName());
                    if (voiceModel.getStt() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    catalogForm.setSttOn(z);
                    stt = voiceModel.getStt();
                    if (stt != null) {
                        protocol = SttProtocol.AudioTranscriptions;
                    } else {
                        protocol = SttProtocol.AudioTranscriptions;
                    }
                    catalogForm.setSttProtocol(protocol);
                    stt2 = voiceModel.getStt();
                    if (stt2 != null) {
                        endpoint = stt2.getEndpoint();
                    } else {
                        endpoint = null;
                    }
                    if (endpoint == null) {
                        endpoint = "";
                    }
                    catalogForm.setSttEndpoint(endpoint);
                    if (voiceModel.getTts() != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    catalogForm.setTtsOn(z2);
                    tts = voiceModel.getTts();
                    if (tts != null) {
                        protocol2 = TtsProtocol.OpenAiSpeech;
                    } else {
                        protocol2 = TtsProtocol.OpenAiSpeech;
                    }
                    catalogForm.setTtsProtocol(protocol2);
                    tts2 = voiceModel.getTts();
                    if (tts2 != null) {
                        endpoint2 = tts2.getEndpoint();
                    } else {
                        endpoint2 = null;
                    }
                    if (endpoint2 == null) {
                        endpoint2 = "";
                    }
                    catalogForm.setTtsEndpoint(endpoint2);
                    if (voiceModel.getRealtime() != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    catalogForm.setRealtimeOn(z3);
                    realtime = voiceModel.getRealtime();
                    if (realtime != null) {
                        protocol3 = RealtimeProtocol.VolcDuplex;
                    } else {
                        protocol3 = RealtimeProtocol.VolcDuplex;
                    }
                    catalogForm.setRealtimeProtocol(protocol3);
                    realtime2 = voiceModel.getRealtime();
                    if (realtime2 != null) {
                        endpoint3 = realtime2.getEndpoint();
                    } else {
                        endpoint3 = null;
                    }
                    catalogForm.setRealtimeEndpoint(endpoint3 != null ? endpoint3 : "");
                }
                composerStartRestartGroup.updateRememberedValue(catalogForm);
                obj = catalogForm;
            } else {
                obj = objRememberedValue;
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    catalogForm = new CatalogForm();
                    if (voiceService != null) {
                        account = voiceService.getAccount();
                        if (account instanceof VoiceAccount.ExistingProvider) {
                            accountSource = AccountSource.Existing;
                        } else if (account instanceof VoiceAccount.VoiceOwned) {
                            accountSource = AccountSource.Owned;
                        } else {
                            if (Intrinsics.areEqual(account, VoiceAccount.None.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            accountSource = AccountSource.None;
                        }
                        catalogForm.setAccountSource(accountSource);
                        catalogForm.setServiceName(voiceService.getName());
                        account2 = voiceService.getAccount();
                        if (account2 instanceof VoiceAccount.ExistingProvider) {
                            existingProvider = (VoiceAccount.ExistingProvider) account2;
                        } else {
                            existingProvider = null;
                        }
                        if (existingProvider != null) {
                            providerId = existingProvider.getProviderId();
                        } else {
                            providerId = null;
                        }
                        if (providerId == null) {
                            providerId = "";
                        }
                        catalogForm.setProviderId(providerId);
                        account3 = voiceService.getAccount();
                        if (account3 instanceof VoiceAccount.VoiceOwned) {
                            voiceOwned = (VoiceAccount.VoiceOwned) account3;
                        } else {
                            voiceOwned = null;
                        }
                        if (voiceOwned != null) {
                            secretId = voiceOwned.getSecretId();
                        } else {
                            secretId = null;
                        }
                        if (secretId == null) {
                            secretId = "";
                        }
                        catalogForm.setSecretId(secretId);
                    }
                    if (voiceModel != null) {
                        catalogForm.setModelId(voiceModel.getId());
                        catalogForm.setDisplayName(voiceModel.getDisplayName());
                        if (voiceModel.getStt() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        catalogForm.setSttOn(z);
                        stt = voiceModel.getStt();
                        if (stt != null || (protocol = stt.getProtocol()) == null) {
                            protocol = SttProtocol.AudioTranscriptions;
                        }
                        catalogForm.setSttProtocol(protocol);
                        stt2 = voiceModel.getStt();
                        if (stt2 != null) {
                            endpoint = stt2.getEndpoint();
                        } else {
                            endpoint = null;
                        }
                        if (endpoint == null) {
                            endpoint = "";
                        }
                        catalogForm.setSttEndpoint(endpoint);
                        if (voiceModel.getTts() != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        catalogForm.setTtsOn(z2);
                        tts = voiceModel.getTts();
                        if (tts != null || (protocol2 = tts.getProtocol()) == null) {
                            protocol2 = TtsProtocol.OpenAiSpeech;
                        }
                        catalogForm.setTtsProtocol(protocol2);
                        tts2 = voiceModel.getTts();
                        if (tts2 != null) {
                            endpoint2 = tts2.getEndpoint();
                        } else {
                            endpoint2 = null;
                        }
                        if (endpoint2 == null) {
                            endpoint2 = "";
                        }
                        catalogForm.setTtsEndpoint(endpoint2);
                        if (voiceModel.getRealtime() != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        catalogForm.setRealtimeOn(z3);
                        realtime = voiceModel.getRealtime();
                        if (realtime != null || (protocol3 = realtime.getProtocol()) == null) {
                            protocol3 = RealtimeProtocol.VolcDuplex;
                        }
                        catalogForm.setRealtimeProtocol(protocol3);
                        realtime2 = voiceModel.getRealtime();
                        if (realtime2 != null) {
                            endpoint3 = realtime2.getEndpoint();
                        } else {
                            endpoint3 = null;
                        }
                        catalogForm.setRealtimeEndpoint(endpoint3 != null ? endpoint3 : "");
                    }
                    composerStartRestartGroup.updateRememberedValue(catalogForm);
                    obj = catalogForm;
                }
            }
            composerStartRestartGroup.endReplaceGroup();
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Composer composer3 = composerStartRestartGroup;
            i3 = i;
            function1 = function0;
            ModalBottomSheetKt.m1924ModalBottomSheetdYc4hso(function0, null, ModalBottomSheetKt.rememberModalBottomSheetState(true, null, composerStartRestartGroup, 6, 2), 0.0f, null, colors.getSurface(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-170511277, true, new C18231(voiceModel, colors, (CatalogForm) obj, voiceService, voiceCatalogViewModel, StringResources_androidKt.stringResource(R.string.voice_catalog_tts_sample, composerStartRestartGroup, 0), function0), composerStartRestartGroup, 54), composer3, (i4 >> 6) & 14, 384, 4058);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            function1 = function0;
            composer2 = composerStartRestartGroup;
            i3 = i;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return VoiceCatalogScreenKt.VoiceCatalogSheet$lambda$43(voiceCatalogViewModel, voiceModel, function1, i3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogSheet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18231 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MikaColors $c;
        final /* synthetic */ VoiceModel $editing;
        final /* synthetic */ VoiceService $existingService;
        final /* synthetic */ CatalogForm $form;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ String $ttsSampleText;
        final /* synthetic */ VoiceCatalogViewModel $viewModel;

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$VoiceCatalogSheet$1$WhenMappings */
        /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccountSource.values().length];
                try {
                    iArr[AccountSource.Existing.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AccountSource.Owned.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AccountSource.None.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C18231(VoiceModel voiceModel, MikaColors mikaColors, CatalogForm catalogForm, VoiceService voiceService, VoiceCatalogViewModel voiceCatalogViewModel, String str, Function0<Unit> function0) {
            this.$editing = voiceModel;
            this.$c = mikaColors;
            this.$form = catalogForm;
            this.$existingService = voiceService;
            this.$viewModel = voiceCatalogViewModel;
            this.$ttsSampleText = str;
            this.$onDismiss = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$1$lambda$0(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setProviderId(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$3$lambda$2(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setSecretId(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$5$lambda$4(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setApiKey(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$7$lambda$6(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setAppId(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$9$lambda$8(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setAccessKey(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$11$lambda$10(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setServiceName(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$13$lambda$12(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setModelId(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$15$lambda$14(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setDisplayName(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$18$lambda$17$lambda$16(CatalogForm catalogForm, boolean z) {
            catalogForm.setSttOn(z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$21$lambda$20(CatalogForm catalogForm, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            catalogForm.setSttProtocol(SttProtocol.valueOf(name));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$23$lambda$22(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setSttEndpoint(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$26$lambda$25$lambda$24(CatalogForm catalogForm, boolean z) {
            catalogForm.setTtsOn(z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$29$lambda$28(CatalogForm catalogForm, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            catalogForm.setTtsProtocol(TtsProtocol.valueOf(name));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$31$lambda$30(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setTtsEndpoint(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$34$lambda$33$lambda$32(CatalogForm catalogForm, boolean z) {
            catalogForm.setRealtimeOn(z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$37$lambda$36(CatalogForm catalogForm, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            catalogForm.setRealtimeProtocol(RealtimeProtocol.valueOf(name));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$39$lambda$38(CatalogForm catalogForm, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            catalogForm.setRealtimeEndpoint(it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$42$lambda$41$lambda$40(CatalogForm catalogForm, VoiceModel voiceModel, VoiceService voiceService, VoiceCatalogViewModel voiceCatalogViewModel, String str, Function0 function0) {
            if (VoiceCatalogScreenKt.save(catalogForm, voiceModel, voiceService, voiceCatalogViewModel, false, str)) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$45$lambda$44$lambda$43(CatalogForm catalogForm, VoiceModel voiceModel, VoiceService voiceService, VoiceCatalogViewModel voiceCatalogViewModel, String str, Function0 function0) {
            if (VoiceCatalogScreenKt.save(catalogForm, voiceModel, voiceService, voiceCatalogViewModel, true, str)) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v83 ??, still in use, count: 1, list:
              (r1v83 ?? I:java.lang.Object) from 0x0d3d: INVOKE (r9v12 ?? I:androidx.compose.runtime.Composer), (r1v83 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1091)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
            */
        public final void invoke(
        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v83 ??, still in use, count: 1, list:
              (r1v83 ?? I:java.lang.Object) from 0x0d3d: INVOKE (r9v12 ?? I:androidx.compose.runtime.Composer), (r1v83 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1091)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r54v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProtocolBlock(final String str, final List<? extends Pair<? extends Enum<?>, String>> list, final String str2, final Function1<? super String, Unit> function1, final String str3, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-436866629);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-436866629, i2, -1, "com.wangzan101.mika.voice.ui.ProtocolBlock (VoiceCatalogScreen.kt:596)");
            }
            RowsKt.GroupLabel(str, null, composerStartRestartGroup, i2 & 14, 2);
            float f = 8;
            composer2 = composerStartRestartGroup;
            FlowLayoutKt.FlowRow(null, Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f)), 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-704129546, true, new AnonymousClass1(list, str2, function1, str3), composerStartRestartGroup, 54), composerStartRestartGroup, 1573296, 57);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCatalogScreenKt.ProtocolBlock$lambda$44(str, list, str2, function1, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ProtocolBlock$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCatalogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onSelect;
        final /* synthetic */ List<Pair<Enum<?>, String>> $options;
        final /* synthetic */ String $selected;
        final /* synthetic */ String $tag;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends Pair<? extends Enum<?>, String>> list, String str, Function1<? super String, Unit> function1, String str2) {
            this.$options = list;
            this.$selected = str;
            this.$onSelect = function1;
            this.$tag = str2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
            invoke(flowRowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, Enum r1) {
            function1.invoke(r1.name());
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-704129546, i, -1, "com.wangzan101.mika.voice.ui.ProtocolBlock.<anonymous> (VoiceCatalogScreen.kt:599)");
            }
            List<Pair<Enum<?>, String>> list = this.$options;
            String str = this.$selected;
            final Function1<String, Unit> function1 = this.$onSelect;
            String str2 = this.$tag;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final Enum r2 = (Enum) pair.component1();
                String str3 = (String) pair.component2();
                boolean zAreEqual = Intrinsics.areEqual(r2.name(), str);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(function1) | composer.changedInstance(r2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$ProtocolBlock$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoiceCatalogScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, r2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.SelectChip(str3, zAreEqual, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, str2 + "-" + r2.name()), true, false, composer, CpioConstants.C_ISBLK, 32);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static final SttBinding editedSttBinding(SttBinding sttBinding, SttProtocol protocol, String endpoint) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return (sttBinding != null ? sttBinding.getProtocol() : null) == protocol ? sttBinding.copy((253 & 1) != 0 ? sttBinding.protocol : null, (253 & 2) != 0 ? sttBinding.endpoint : endpoint, (253 & 4) != 0 ? sttBinding.region : null, (253 & 8) != 0 ? sttBinding.resourceId : null, (253 & 16) != 0 ? sttBinding.businessSpace : null, (253 & 32) != 0 ? sttBinding.chatInputData : null, (253 & 64) != 0 ? sttBinding.includeTranscriptionInstruction : false, (253 & 128) != 0 ? sttBinding.language : null) : new SttBinding(protocol, endpoint, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null);
    }

    public static final TtsBinding editedTtsBinding(TtsBinding ttsBinding, TtsProtocol protocol, String endpoint) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return (ttsBinding != null ? ttsBinding.getProtocol() : null) == protocol ? TtsBinding.copy$default(ttsBinding, null, endpoint, null, null, null, null, 61, null) : new TtsBinding(protocol, endpoint, (String) null, (String) null, (List) null, (Map) null, 60, (DefaultConstructorMarker) null);
    }

    public static final RealtimeBinding editedRealtimeBinding(RealtimeBinding realtimeBinding, RealtimeProtocol protocol, String endpoint) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        return (realtimeBinding != null ? realtimeBinding.getProtocol() : null) == protocol ? RealtimeBinding.copy$default(realtimeBinding, null, endpoint, null, 5, null) : new RealtimeBinding(protocol, endpoint, (String) null, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x014c  */
    public static final boolean save(CatalogForm catalogForm, VoiceModel voiceModel, VoiceService voiceService, VoiceCatalogViewModel voiceCatalogViewModel, boolean z, String str) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        VoiceService voiceService2;
        VoiceCredentials voiceCredentials;
        RealtimeBinding realtimeBindingEditedRealtimeBinding;
        boolean zIsBlank;
        catalogForm.setError(false);
        if (voiceModel == null) {
            int i = WhenMappings.$EnumSwitchMapping$1[catalogForm.getAccountSource().ordinal()];
            if (i == 1) {
                zIsBlank = StringsKt.isBlank(catalogForm.getProviderId());
            } else if (i == 2) {
                zIsBlank = StringsKt.isBlank(catalogForm.getSecretId());
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zIsBlank = StringsKt.isBlank(catalogForm.getServiceName());
            }
            if (zIsBlank) {
                catalogForm.setError(true);
                return false;
            }
        }
        if (voiceService == null) {
            int i2 = WhenMappings.$EnumSwitchMapping$1[catalogForm.getAccountSource().ordinal()];
            if (i2 == 1) {
                voiceService2 = new VoiceService("provider:" + StringsKt.trim((CharSequence) catalogForm.getProviderId()).toString(), StringsKt.trim((CharSequence) catalogForm.getProviderId()).toString(), new VoiceAccount.ExistingProvider(StringsKt.trim((CharSequence) catalogForm.getProviderId()).toString()));
            } else if (i2 == 2) {
                voiceService2 = new VoiceService("owned:" + StringsKt.trim((CharSequence) catalogForm.getSecretId()).toString(), StringsKt.trim((CharSequence) catalogForm.getSecretId()).toString(), new VoiceAccount.VoiceOwned(StringsKt.trim((CharSequence) catalogForm.getSecretId()).toString()));
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                voiceService2 = new VoiceService("local:" + StringsKt.trim((CharSequence) catalogForm.getServiceName()).toString(), StringsKt.trim((CharSequence) catalogForm.getServiceName()).toString(), VoiceAccount.None.INSTANCE);
            }
        } else {
            voiceService2 = voiceService;
        }
        if (catalogForm.getAccountSource() == AccountSource.Owned && voiceModel == null) {
            voiceCredentials = new VoiceCredentials(catalogForm.getApiKey(), catalogForm.getAppId(), catalogForm.getAccessKey());
            if (!voiceCredentials.getConfigured()) {
                voiceCredentials = null;
            }
        } else {
            voiceCredentials = null;
        }
        String id = voiceService2.getId();
        String string = voiceModel == null ? StringsKt.trim((CharSequence) catalogForm.getModelId()).toString() : voiceModel.getId();
        String string2 = StringsKt.trim((CharSequence) catalogForm.getDisplayName()).toString();
        if (StringsKt.isBlank(string2)) {
            string2 = voiceModel == null ? StringsKt.trim((CharSequence) catalogForm.getModelId()).toString() : voiceModel.getDisplayName();
        }
        String str2 = string2;
        SttBinding sttBindingEditedSttBinding = catalogForm.getSttOn() ? editedSttBinding(voiceModel != null ? voiceModel.getStt() : null, catalogForm.getSttProtocol(), StringsKt.trim((CharSequence) catalogForm.getSttEndpoint()).toString()) : null;
        TtsBinding ttsBindingEditedTtsBinding = catalogForm.getTtsOn() ? editedTtsBinding(voiceModel != null ? voiceModel.getTts() : null, catalogForm.getTtsProtocol(), StringsKt.trim((CharSequence) catalogForm.getTtsEndpoint()).toString()) : null;
        if (catalogForm.getRealtimeOn()) {
            realtimeBindingEditedRealtimeBinding = editedRealtimeBinding(voiceModel != null ? voiceModel.getRealtime() : null, catalogForm.getRealtimeProtocol(), StringsKt.trim((CharSequence) catalogForm.getRealtimeEndpoint()).toString());
        } else {
            realtimeBindingEditedRealtimeBinding = null;
        }
        VoiceModel voiceModel2 = new VoiceModel(id, string, str2, sttBindingEditedSttBinding, ttsBindingEditedTtsBinding, realtimeBindingEditedRealtimeBinding, (VoiceModelOrigin) null, false, 192, (DefaultConstructorMarker) null);
        if (StringsKt.isBlank(voiceModel2.getDisplayName()) || StringsKt.isBlank(voiceModel2.getId())) {
            catalogForm.setError(true);
            return false;
        }
        voiceCatalogViewModel.saveService(voiceService2, voiceCredentials);
        voiceCatalogViewModel.saveUnverified(voiceModel2);
        if (z) {
            for (VoiceCapability voiceCapability : voiceModel2.getCapabilities()) {
                test(voiceCatalogViewModel, new VoiceModelRef(voiceService2.getId(), voiceModel2.getId(), voiceCapability), voiceCapability == VoiceCapability.TTS ? new TtsRequest(str, null, null, null, 14, null) : null);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    /* JADX WARN: Code duplicated, block: B:72:0x012c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0155  */
    /* JADX WARN: Code duplicated, block: B:78:0x0163  */
    /* JADX WARN: Code duplicated, block: B:81:0x0223  */
    /* JADX WARN: Code duplicated, block: B:82:0x022e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0289  */
    /* JADX WARN: Code duplicated, block: B:89:0x0294  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void SheetField(final String str, final String str2, final Function1<? super String, Unit> function1, final String str3, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        VisualTransformation none;
        Composer composer2;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-497516217);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(str3) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
            }
            if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-497516217, i3, -1, "com.wangzan101.mika.voice.ui.SheetField (VoiceCatalogScreen.kt:691)");
                }
                final MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                TextKt.m2375Text4IGK_g(str, (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i3 & 14, 1572864, 65530);
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), str3);
                TextStyle body = MikaType.INSTANCE.getBody();
                TextStyle textStyleM5813copyp1EtxEg = body.m5813copyp1EtxEg((16777183 & 1) != 0 ? body.spanStyle.m5737getColor0d7_KjU() : colors.getInk(), (16777183 & 2) != 0 ? body.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body.platformStyle : null, (16777183 & 1048576) != 0 ? body.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body.paragraphStyle.getTextMotion() : null);
                SolidColor solidColor = new SolidColor(colors.getAccent(), null);
                if (z3) {
                    none = new PasswordVisualTransformation((char) 0, 1, null);
                } else {
                    none = VisualTransformation.INSTANCE.getNone();
                }
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2138033228, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$SheetField$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function2, Composer composer3, Integer num) {
                        invoke((Function2<? super Composer, ? super Integer, Unit>) function2, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer composer3, int i5) {
                        int i6;
                        Intrinsics.checkNotNullParameter(inner, "inner");
                        if ((i5 & 6) == 0) {
                            i6 = i5 | (composer3.changedInstance(inner) ? 4 : 2);
                        } else {
                            i6 = i5;
                        }
                        if ((i6 & 19) == 18 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2138033228, i6, -1, "com.wangzan101.mika.voice.ui.SheetField.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:704)");
                        }
                        composer3.startReplaceGroup(-1655563638);
                        if (str2.length() == 0) {
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_model_id_hint, composer3, 0), (Modifier) null, colors.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 0, 1572864, 65530);
                        }
                        composer3.endReplaceGroup();
                        inner.invoke(composer3, Integer.valueOf(i6 & 14));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                int i5 = i3 >> 3;
                composer2 = composerStartRestartGroup;
                BasicTextFieldKt.BasicTextField(str2, function1, modifierTestTag, false, false, textStyleM5813copyp1EtxEg, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, none, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda, composer2, (i5 & 14) | 100663296 | (i5 & 112), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 14040);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceCatalogScreenKt.SheetField$lambda$49(str, str2, function1, str3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        z2 = z;
        if ((i3 & 9363) == 9362) {
            if (i4 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-497516217, i3, -1, "com.wangzan101.mika.voice.ui.SheetField (VoiceCatalogScreen.kt:691)");
            }
            final MikaColors colors2 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM687paddingqDBjuR0$default2 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i3 & 14, 1572864, 65530);
            Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), str3);
            TextStyle body2 = MikaType.INSTANCE.getBody();
            TextStyle textStyleM5813copyp1EtxEg2 = body2.m5813copyp1EtxEg((16777183 & 1) != 0 ? body2.spanStyle.m5737getColor0d7_KjU() : colors2.getInk(), (16777183 & 2) != 0 ? body2.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body2.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body2.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body2.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body2.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body2.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body2.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body2.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body2.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body2.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body2.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body2.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body2.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body2.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body2.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body2.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body2.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body2.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body2.platformStyle : null, (16777183 & 1048576) != 0 ? body2.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body2.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body2.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body2.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor2 = new SolidColor(colors2.getAccent(), null);
            if (z3) {
                none = new PasswordVisualTransformation((char) 0, 1, null);
            } else {
                none = VisualTransformation.INSTANCE.getNone();
            }
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2138033228, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$SheetField$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function2, Composer composer3, Integer num) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) function2, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer composer3, int i6) {
                    int i7;
                    Intrinsics.checkNotNullParameter(inner, "inner");
                    if ((i6 & 6) == 0) {
                        i7 = i6 | (composer3.changedInstance(inner) ? 4 : 2);
                    } else {
                        i7 = i6;
                    }
                    if ((i7 & 19) == 18 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2138033228, i7, -1, "com.wangzan101.mika.voice.ui.SheetField.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:704)");
                    }
                    composer3.startReplaceGroup(-1655563638);
                    if (str2.length() == 0) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_model_id_hint, composer3, 0), (Modifier) null, colors2.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 0, 1572864, 65530);
                    }
                    composer3.endReplaceGroup();
                    inner.invoke(composer3, Integer.valueOf(i7 & 14));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            int i6 = i3 >> 3;
            composer2 = composerStartRestartGroup;
            BasicTextFieldKt.BasicTextField(str2, function1, modifierTestTag2, false, false, textStyleM5813copyp1EtxEg2, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, none, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor2, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda2, composer2, (i6 & 14) | 100663296 | (i6 & 112), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 14040);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        } else {
            if (i4 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-497516217, i3, -1, "com.wangzan101.mika.voice.ui.SheetField (VoiceCatalogScreen.kt:691)");
            }
            final MikaColors colors3 = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierM687paddingqDBjuR0$default3 = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(12), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, colors3.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composerStartRestartGroup, i3 & 14, 1572864, 65530);
            Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(6), 0.0f, 0.0f, 13, null), str3);
            TextStyle body3 = MikaType.INSTANCE.getBody();
            TextStyle textStyleM5813copyp1EtxEg3 = body3.m5813copyp1EtxEg((16777183 & 1) != 0 ? body3.spanStyle.m5737getColor0d7_KjU() : colors3.getInk(), (16777183 & 2) != 0 ? body3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? body3.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? body3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? body3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? body3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? body3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? body3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? body3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? body3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? body3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? body3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? body3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? body3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? body3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? body3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? body3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? body3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? body3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? body3.platformStyle : null, (16777183 & 1048576) != 0 ? body3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? body3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? body3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? body3.paragraphStyle.getTextMotion() : null);
            SolidColor solidColor3 = new SolidColor(colors3.getAccent(), null);
            if (z3) {
                none = new PasswordVisualTransformation((char) 0, 1, null);
            } else {
                none = VisualTransformation.INSTANCE.getNone();
            }
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-2138033228, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$SheetField$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function2, Composer composer3, Integer num) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) function2, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> inner, Composer composer3, int i7) {
                    int i8;
                    Intrinsics.checkNotNullParameter(inner, "inner");
                    if ((i7 & 6) == 0) {
                        i8 = i7 | (composer3.changedInstance(inner) ? 4 : 2);
                    } else {
                        i8 = i7;
                    }
                    if ((i8 & 19) == 18 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2138033228, i8, -1, "com.wangzan101.mika.voice.ui.SheetField.<anonymous>.<anonymous> (VoiceCatalogScreen.kt:704)");
                    }
                    composer3.startReplaceGroup(-1655563638);
                    if (str2.length() == 0) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_catalog_model_id_hint, composer3, 0), (Modifier) null, colors3.getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 0, 1572864, 65530);
                    }
                    composer3.endReplaceGroup();
                    inner.invoke(composer3, Integer.valueOf(i8 & 14));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54);
            int i7 = i3 >> 3;
            composer2 = composerStartRestartGroup;
            BasicTextFieldKt.BasicTextField(str2, function1, modifierTestTag3, false, false, textStyleM5813copyp1EtxEg3, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, none, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor3, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) composableLambdaRememberComposableLambda3, composer2, (i7 & 14) | 100663296 | (i7 & 112), ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 14040);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCatalogScreenKt.SheetField$lambda$49(str, str2, function1, str3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sttProtocolLabel(SttProtocol sttProtocol, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-521753735);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-521753735, i, -1, "com.wangzan101.mika.voice.ui.sttProtocolLabel (VoiceCatalogScreen.kt:714)");
        }
        String strVendorProtocolName = vendorProtocolName(sttProtocol.name());
        if (strVendorProtocolName == null) {
            switch (WhenMappings.$EnumSwitchMapping$2[sttProtocol.ordinal()]) {
                case 1:
                    i2 = R.string.voice_catalog_protocol_stt_android_system;
                    break;
                case 2:
                    i2 = R.string.voice_catalog_protocol_stt_audio_transcriptions;
                    break;
                case 3:
                    i2 = R.string.voice_catalog_protocol_stt_chat_input_audio;
                    break;
                case 4:
                    i2 = R.string.voice_catalog_protocol_stt_gemini_inline;
                    break;
                case 5:
                    i2 = R.string.voice_catalog_protocol_stt_doubao_streaming;
                    break;
                case 6:
                    i2 = R.string.voice_catalog_protocol_stt_funasr_streaming;
                    break;
                case 7:
                    i2 = R.string.voice_catalog_protocol_stt_bailian_streaming;
                    break;
                default:
                    i2 = R.string.voice_catalog_protocol_stt_audio_transcriptions;
                    break;
            }
            strVendorProtocolName = StringResources_androidKt.stringResource(i2, composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strVendorProtocolName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ttsProtocolLabel(TtsProtocol ttsProtocol, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(-93604999);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-93604999, i, -1, "com.wangzan101.mika.voice.ui.ttsProtocolLabel (VoiceCatalogScreen.kt:728)");
        }
        String strVendorProtocolName = vendorProtocolName(ttsProtocol.name());
        if (strVendorProtocolName == null) {
            int i3 = WhenMappings.$EnumSwitchMapping$3[ttsProtocol.ordinal()];
            if (i3 == 1) {
                i2 = R.string.voice_catalog_protocol_tts_android_system;
            } else if (i3 != 2 && i3 == 3) {
                i2 = R.string.voice_catalog_protocol_tts_gemini_tts;
            } else {
                i2 = R.string.voice_catalog_protocol_tts_openai_speech;
            }
            strVendorProtocolName = StringResources_androidKt.stringResource(i2, composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strVendorProtocolName;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x004f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006d A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0079 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x008e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x009a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x009d A[ORIG_RETURN, RETURN] */
    private static final String vendorProtocolName(String str) {
        switch (str) {
            case "XfyunDictation":
                return "iFlytek";
            case "ElevenLabsSpeech":
            case "ElevenLabsUpload":
                return "ElevenLabs";
            case "AzureSpeech":
                return "Azure Speech";
            case "DeepgramSpeak":
                return "Deepgram";
            case "XfyunSynthesis":
                return "iFlytek";
            case "DeepgramUpload":
                return "Deepgram";
            case "TencentVoice":
                return "Tencent Cloud";
            case "BailianQwenTts":
                return "Qwen TTS";
            case "MiniMaxT2a":
                return "MiniMax T2A";
            case "VolcSpeech":
                return "Volcano Engine TTS";
            case "TencentSentence":
                return "Tencent Cloud";
            case "AzureShortAudio":
                return "Azure Speech";
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String realtimeProtocolLabel(RealtimeProtocol realtimeProtocol, Composer composer, int i) {
        int i2;
        composer.startReplaceGroup(817569579);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(817569579, i, -1, "com.wangzan101.mika.voice.ui.realtimeProtocolLabel (VoiceCatalogScreen.kt:751)");
        }
        int i3 = WhenMappings.$EnumSwitchMapping$4[realtimeProtocol.ordinal()];
        if (i3 == 1) {
            i2 = R.string.voice_catalog_protocol_realtime_volc_duplex;
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.string.voice_catalog_protocol_realtime_openai_realtime;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot VoiceCatalogContent$lambda$2(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, VoiceProbeUi> VoiceCatalogContent$lambda$3(State<? extends Map<String, ? extends VoiceProbeUi>> state) {
        return (Map) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceCatalogContent$lambda$9(MutableState<VoiceModel> mutableState, VoiceModel voiceModel) {
        mutableState.setValue(voiceModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceCatalogContent$lambda$12(MutableState<VoiceModel> mutableState, VoiceModel voiceModel) {
        mutableState.setValue(voiceModel);
    }

    private static final VoiceCatalogSnapshot VoiceCatalogSheet$lambda$36(State<VoiceCatalogSnapshot> state) {
        return state.getValue();
    }
}
