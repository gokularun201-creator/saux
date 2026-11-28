package com.wangzan101.mika.export;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.RadioButtonKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.AttachmentMessage;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import com.wangzan101.mika.core.export.ExportBlockId;
import com.wangzan101.mika.core.export.ExportContent;
import com.wangzan101.mika.core.export.ExportNames;
import com.wangzan101.mika.core.export.ExportPhase;
import com.wangzan101.mika.core.export.ExportProgress;
import com.wangzan101.mika.core.export.ExportRedactor;
import com.wangzan101.mika.core.export.ExportSelection;
import com.wangzan101.mika.core.export.RedactionLevel;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a1\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u000e\u001a+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0002\u0010\u0019\u001a\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0002\u001a0\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u000bH\u0002¨\u0006!²\u0006\f\u0010\"\u001a\u0004\u0018\u00010#X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010%X\u008a\u008e\u0002²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010-X\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u000100X\u008a\u008e\u0002"}, d2 = {"ExportConversationDialog", "", TerminalActivity.EXTRA_CONVERSATION, "", TerminalActivity.EXTRA_TITLE, "onDismiss", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OptionRow", "label", UiStates.CHECKED, "", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "toggle", "", "Lcom/wangzan101/mika/core/export/ExportBlockId;", UiStates.SELECTED, "id", "toggle-XoEVxS8", "(Ljava/util/Set;Ljava/lang/String;)Ljava/util/Set;", "progressText", NotificationCompat.CATEGORY_PROGRESS, "Lcom/wangzan101/mika/core/export/ExportProgress;", "(Lcom/wangzan101/mika/core/export/ExportProgress;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "preview", "text", "suggestedName", "bundle", "format", "fallback", "pii", "app_release", "exportPreview", "Lcom/wangzan101/mika/export/ExportPreview;", "pending", "Lcom/wangzan101/mika/export/ExportRequest;", "toolSteps", "attachments", "screens", "timestamps", ProviderStore.USE_MODEL, "running", "outcome", "Lcom/wangzan101/mika/export/ExportOutcome;", "failure", "job", "Lkotlinx/coroutines/Job;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExportConversationDialogKt {

    /* JADX INFO: compiled from: ExportConversationDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportPhase.values().length];
            try {
                iArr[ExportPhase.Preparing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportPhase.Rendering.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportPhase.Packaging.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExportPhase.Delivering.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExportConversationDialog$lambda$53(String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        ExportConversationDialog(str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionRow$lambda$57(String str, boolean z, Function1 function1, int i, Composer composer, int i2) {
        OptionRow(str, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$ExportConversationDialog$lambda$32(MutableState mutableState) {
        return ExportConversationDialog$lambda$32(mutableState);
    }

    public static final /* synthetic */ ExportOutcome access$ExportConversationDialog$lambda$38(MutableState mutableState) {
        return ExportConversationDialog$lambda$38(mutableState);
    }

    public static final /* synthetic */ String access$ExportConversationDialog$lambda$41(MutableState mutableState) {
        return ExportConversationDialog$lambda$41(mutableState);
    }

    public static final /* synthetic */ ExportRequest access$ExportConversationDialog$lambda$5(MutableState mutableState) {
        return ExportConversationDialog$lambda$5(mutableState);
    }

    public static final /* synthetic */ Set access$ExportConversationDialog$lambda$8(MutableState mutableState) {
        return ExportConversationDialog$lambda$8(mutableState);
    }

    public static final /* synthetic */ void access$ExportConversationDialog$start(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Context context, String str, Handler handler, MutableState mutableState6, Uri uri) {
        ExportConversationDialog$start(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, context, str, handler, mutableState6, uri);
    }

    public static final void ExportConversationDialog(final String conversationId, final String title, final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        Handler handler;
        int i5;
        final MutableState mutableState;
        Composer composer2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(1419223001);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(conversationId) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(title) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        int i6 = i2;
        if ((i6 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1419223001, i6, -1, "com.wangzan101.mika.export.ExportConversationDialog (ExportConversationDialog.kt:88)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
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
                objRememberedValue2 = new Handler(Looper.getMainLooper());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Handler handler2 = (Handler) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i7 = i6 & 14;
            boolean z3 = i7 == 4;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z4 = i7 == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("markdown", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                z = true;
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                z = true;
            }
            MutableState mutableState8 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            } else {
                z2 = false;
            }
            MutableState mutableState12 = (MutableState) objRememberedValue13;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            MutableState mutableState13 = (MutableState) objRememberedValue14;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            final MutableState mutableState14 = (MutableState) objRememberedValue15;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            final MutableState mutableState15 = (MutableState) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            MutableState mutableState16 = (MutableState) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | (i7 == 4 ? z : z2) | composerStartRestartGroup.changed(mutableState2);
            ExportConversationDialogKt$ExportConversationDialog$1$1 exportConversationDialogKt$ExportConversationDialog$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || exportConversationDialogKt$ExportConversationDialog$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                exportConversationDialogKt$ExportConversationDialog$1$1RememberedValue = new ExportConversationDialogKt$ExportConversationDialog$1$1(context, conversationId, mutableState2, mutableState4, null);
                composerStartRestartGroup.updateRememberedValue(exportConversationDialogKt$ExportConversationDialog$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(conversationId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) exportConversationDialogKt$ExportConversationDialog$1$1RememberedValue, composerStartRestartGroup, i7);
            ExportPreview exportPreviewExportConversationDialog$lambda$2 = ExportConversationDialog$lambda$2(mutableState2);
            List<ExportCandidate> candidates = exportPreviewExportConversationDialog$lambda$2 != null ? exportPreviewExportConversationDialog$lambda$2.getCandidates() : null;
            List<ExportCandidate> listEmptyList = candidates == null ? CollectionsKt.emptyList() : candidates;
            ExportPreview exportPreviewExportConversationDialog$lambda$3 = ExportConversationDialog$lambda$2(mutableState2);
            boolean z5 = (exportPreviewExportConversationDialog$lambda$3 == null || !((ExportConversationDialog$lambda$17(mutableState7) && exportPreviewExportConversationDialog$lambda$3.getFileAssets()) || (ExportConversationDialog$lambda$20(mutableState8) && exportPreviewExportConversationDialog$lambda$3.getScreenAssets()))) ? false : z;
            ActivityResultContracts.CreateDocument createDocument = new ActivityResultContracts.CreateDocument("text/markdown");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i8 = i6 & 112;
            boolean zChanged = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | (i8 == 32 ? z : false) | composerStartRestartGroup.changedInstance(r16);
            ExportConversationDialogKt$ExportConversationDialog$md$1$1 exportConversationDialogKt$ExportConversationDialog$md$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || exportConversationDialogKt$ExportConversationDialog$md$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                i3 = i8;
                i4 = 32;
                exportConversationDialogKt$ExportConversationDialog$md$1$1RememberedValue = new ExportConversationDialogKt$ExportConversationDialog$md$1$1(coroutineScope, mutableState3, mutableState12, r22, r23, mutableState13, context, title, r16, mutableState16);
                composerStartRestartGroup.updateRememberedValue(exportConversationDialogKt$ExportConversationDialog$md$1$1RememberedValue);
            } else {
                i3 = i8;
                i4 = 32;
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument, (Function1) ((KFunction) exportConversationDialogKt$ExportConversationDialog$md$1$1RememberedValue), composerStartRestartGroup, 0);
            ActivityResultContracts.CreateDocument createDocument2 = new ActivityResultContracts.CreateDocument("application/json");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            int i9 = i3;
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | (i9 == i4) | composerStartRestartGroup.changedInstance(handler2);
            ExportConversationDialogKt$ExportConversationDialog$json$1$1 exportConversationDialogKt$ExportConversationDialog$json$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || exportConversationDialogKt$ExportConversationDialog$json$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                handler = handler2;
                i5 = i9;
                exportConversationDialogKt$ExportConversationDialog$json$1$1RememberedValue = new ExportConversationDialogKt$ExportConversationDialog$json$1$1(coroutineScope, mutableState3, mutableState12, r22, r23, mutableState13, context, title, handler, mutableState16);
                composerStartRestartGroup.updateRememberedValue(exportConversationDialogKt$ExportConversationDialog$json$1$1RememberedValue);
            } else {
                handler = handler2;
                i5 = i9;
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument2, (Function1) ((KFunction) exportConversationDialogKt$ExportConversationDialog$json$1$1RememberedValue), composerStartRestartGroup, 0);
            ActivityResultContracts.CreateDocument createDocument3 = new ActivityResultContracts.CreateDocument("application/zip");
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged3 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(r9);
            Handler handler3 = handler;
            boolean zChangedInstance2 = zChanged3 | (i5 == 32) | composerStartRestartGroup.changedInstance(handler3);
            ExportConversationDialogKt$ExportConversationDialog$zip$1$1 exportConversationDialogKt$ExportConversationDialog$zip$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || exportConversationDialogKt$ExportConversationDialog$zip$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                exportConversationDialogKt$ExportConversationDialog$zip$1$1RememberedValue = new ExportConversationDialogKt$ExportConversationDialog$zip$1$1(coroutineScope, mutableState3, mutableState12, r22, r23, mutableState13, r9, title, handler3, mutableState16);
                composerStartRestartGroup.updateRememberedValue(exportConversationDialogKt$ExportConversationDialog$zip$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument3, (Function1) ((KFunction) exportConversationDialogKt$ExportConversationDialog$zip$1$1RememberedValue), composerStartRestartGroup, 0);
            String strExportConversationDialog$lambda$11 = ExportConversationDialog$lambda$11(mutableState5);
            String string = context.getString(R.string.export_filename_fallback);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            boolean z6 = z5;
            String strSuggestedName = suggestedName(title, z6, strExportConversationDialog$lambda$11, string, ExportConversationDialog$lambda$29(mutableState11));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z7 = (i6 & 896) == 256;
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (z7 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState12;
                objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ExportConversationDialogKt.ExportConversationDialog$lambda$52$lambda$51(onDismiss, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            } else {
                mutableState = mutableState12;
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState17 = mutableState;
            composer2 = composerStartRestartGroup;
            function0 = onDismiss;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue18, ComposableLambdaKt.rememberComposableLambda(437564561, true, new AnonymousClass3(onDismiss, listEmptyList, mutableState2, mutableState3, conversationId, z6, managedActivityResultLauncherRememberLauncherForActivityResult3, strSuggestedName, managedActivityResultLauncherRememberLauncherForActivityResult2, managedActivityResultLauncherRememberLauncherForActivityResult, r23, r22, mutableState17, mutableState16, mutableState4, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState5), composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(848174927, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt.ExportConversationDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(848174927, i10, -1, "com.wangzan101.mika.export.ExportConversationDialog.<anonymous> (ExportConversationDialog.kt:278)");
                    }
                    if (!ExportConversationDialogKt.ExportConversationDialog$lambda$32(mutableState17) && ExportConversationDialogKt.ExportConversationDialog$lambda$38(mutableState14) == null && ExportConversationDialogKt.ExportConversationDialog$lambda$41(mutableState15) == null) {
                        ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$ExportConversationDialogKt.INSTANCE.m7955getLambda$304887561$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), null, ComposableSingletons$ExportConversationDialogKt.INSTANCE.getLambda$1258785293$app_release(), ComposableLambdaKt.rememberComposableLambda(-683393172, true, new AnonymousClass5(z6, listEmptyList, mutableState17, mutableState13, mutableState14, mutableState15, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, mutableState4, mutableState2), composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            function0 = onDismiss;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExportConversationDialogKt.ExportConversationDialog$lambda$53(conversationId, title, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExportPreview ExportConversationDialog$lambda$2(MutableState<ExportPreview> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExportRequest ExportConversationDialog$lambda$5(MutableState<ExportRequest> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<ExportBlockId> ExportConversationDialog$lambda$8(MutableState<Set<ExportBlockId>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ExportConversationDialog$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ExportConversationDialog$lambda$14(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ExportConversationDialog$lambda$17(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ExportConversationDialog$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ExportConversationDialog$lambda$23(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ExportConversationDialog$lambda$26(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$27(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ExportConversationDialog$lambda$29(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ExportConversationDialog$lambda$32(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExportProgress ExportConversationDialog$lambda$35(MutableState<ExportProgress> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExportOutcome ExportConversationDialog$lambda$38(MutableState<ExportOutcome> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ExportConversationDialog$lambda$41(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job ExportConversationDialog$lambda$44(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$start(CoroutineScope coroutineScope, MutableState<ExportRequest> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<ExportOutcome> mutableState4, MutableState<ExportProgress> mutableState5, Context context, String str, Handler handler, MutableState<Job> mutableState6, Uri uri) {
        ExportRequest exportRequestExportConversationDialog$lambda$5 = ExportConversationDialog$lambda$5(mutableState);
        mutableState.setValue(null);
        if (uri == null || exportRequestExportConversationDialog$lambda$5 == null) {
            return;
        }
        ExportConversationDialog$lambda$33(mutableState2, true);
        mutableState3.setValue(null);
        mutableState4.setValue(null);
        mutableState5.setValue(null);
        mutableState6.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ExportConversationDialogKt$ExportConversationDialog$start$1(context, exportRequestExportConversationDialog$lambda$5, str, uri, handler, mutableState5, mutableState4, mutableState3, mutableState2, mutableState6, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExportConversationDialog$lambda$52$lambda$51(Function0 function0, MutableState mutableState) {
        if (!ExportConversationDialog$lambda$32(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5, reason: invalid class name */
    /* JADX INFO: compiled from: ExportConversationDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<ExportCandidate> $all;
        final /* synthetic */ MutableState<Boolean> $attachments$delegate;
        final /* synthetic */ boolean $bundle;
        final /* synthetic */ MutableState<ExportPreview> $exportPreview$delegate;
        final /* synthetic */ MutableState<String> $failure$delegate;
        final /* synthetic */ MutableState<String> $format$delegate;
        final /* synthetic */ MutableState<Boolean> $model$delegate;
        final /* synthetic */ MutableState<ExportOutcome> $outcome$delegate;
        final /* synthetic */ MutableState<Boolean> $pii$delegate;
        final /* synthetic */ MutableState<ExportProgress> $progress$delegate;
        final /* synthetic */ MutableState<Boolean> $running$delegate;
        final /* synthetic */ MutableState<Boolean> $screens$delegate;
        final /* synthetic */ MutableState<Set<ExportBlockId>> $selected$delegate;
        final /* synthetic */ MutableState<Boolean> $timestamps$delegate;
        final /* synthetic */ MutableState<Boolean> $toolSteps$delegate;

        AnonymousClass5(boolean z, List<ExportCandidate> list, MutableState<Boolean> mutableState, MutableState<ExportProgress> mutableState2, MutableState<ExportOutcome> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableState<Boolean> mutableState9, MutableState<Boolean> mutableState10, MutableState<Boolean> mutableState11, MutableState<Set<ExportBlockId>> mutableState12, MutableState<ExportPreview> mutableState13) {
            this.$bundle = z;
            this.$all = list;
            this.$running$delegate = mutableState;
            this.$progress$delegate = mutableState2;
            this.$outcome$delegate = mutableState3;
            this.$failure$delegate = mutableState4;
            this.$format$delegate = mutableState5;
            this.$toolSteps$delegate = mutableState6;
            this.$attachments$delegate = mutableState7;
            this.$screens$delegate = mutableState8;
            this.$timestamps$delegate = mutableState9;
            this.$model$delegate = mutableState10;
            this.$pii$delegate = mutableState11;
            this.$selected$delegate = mutableState12;
            this.$exportPreview$delegate = mutableState13;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$7$lambda$4$lambda$3(MutableState mutableState) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$12(mutableState, "markdown");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$7$lambda$6$lambda$5(MutableState mutableState) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$12(mutableState, "json");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$9$lambda$8(MutableState mutableState, boolean z) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$15(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$11$lambda$10(MutableState mutableState, boolean z) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$18(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$13$lambda$12(MutableState mutableState, boolean z) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$21(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$15$lambda$14(MutableState mutableState, boolean z) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$24(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$17$lambda$16(MutableState mutableState, boolean z) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$27(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$19$lambda$18(MutableState mutableState, boolean z) {
            ExportConversationDialogKt.ExportConversationDialog$lambda$30(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$23$lambda$22$lambda$21(List list, MutableState mutableState) {
            Set set;
            if (ExportConversationDialogKt.ExportConversationDialog$lambda$8(mutableState).size() == list.size()) {
                set = SetsKt.emptySet();
            } else {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(ExportBlockId.m7625boximpl(((ExportCandidate) it.next()).m7960getIdEqi0ijg()));
                }
                set = CollectionsKt.toSet(arrayList);
            }
            ExportConversationDialogKt.ExportConversationDialog$lambda$9(mutableState, set);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$33$lambda$32$lambda$31(final List list, final MutableState mutableState, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final Function1 function1 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$32$lambda$31$lambda$25((ExportCandidate) obj);
                }
            };
            final ExportConversationDialogKt$ExportConversationDialog$5$invoke$lambda$33$lambda$32$lambda$31$$inlined$items$default$1 exportConversationDialogKt$ExportConversationDialog$5$invoke$lambda$33$lambda$32$lambda$31$$inlined$items$default$1 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$invoke$lambda$33$lambda$32$lambda$31$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(ExportCandidate exportCandidate) {
                    return null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke((ExportCandidate) obj);
                }
            };
            LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$invoke$lambda$33$lambda$32$lambda$31$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return function1.invoke(list.get(i));
                }
            }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$invoke$lambda$33$lambda$32$lambda$31$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int i) {
                    return exportConversationDialogKt$ExportConversationDialog$5$invoke$lambda$33$lambda$32$lambda$31$$inlined$items$default$1.invoke(list.get(i));
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$invoke$lambda$33$lambda$32$lambda$31$$inlined$items$default$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer.changed(i) ? 32 : 16;
                    }
                    if ((i3 & 147) == 146 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    final ExportCandidate exportCandidate = (ExportCandidate) list.get(i);
                    composer.startReplaceGroup(530508269);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(exportCandidate);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState2 = mutableState;
                        objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$1$13$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                MutableState<Set<ExportBlockId>> mutableState3 = mutableState2;
                                ExportConversationDialogKt.ExportConversationDialog$lambda$9(mutableState3, ExportConversationDialogKt.m7963toggleXoEVxS8(ExportConversationDialogKt.ExportConversationDialog$lambda$8(mutableState3), exportCandidate.m7960getIdEqi0ijg()));
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue, 7, null), 0.0f, Dp.m6302constructorimpl(2), 1, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
                    boolean zContains = ExportConversationDialogKt.ExportConversationDialog$lambda$8(mutableState).contains(ExportBlockId.m7625boximpl(exportCandidate.m7960getIdEqi0ijg()));
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged2 = composer.changed(exportCandidate);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final MutableState mutableState3 = mutableState;
                        objRememberedValue2 = (Function1) new Function1<Boolean, Unit>() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$1$13$1$2$2$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                invoke(bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z) {
                                MutableState<Set<ExportBlockId>> mutableState4 = mutableState3;
                                ExportConversationDialogKt.ExportConversationDialog$lambda$9(mutableState4, ExportConversationDialogKt.m7963toggleXoEVxS8(ExportConversationDialogKt.ExportConversationDialog$lambda$8(mutableState4), exportCandidate.m7960getIdEqi0ijg()));
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    CheckboxKt.Checkbox(zContains, (Function1) objRememberedValue2, null, false, null, null, composer, 0, 60);
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                    ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
                    Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    TextKt.m2375Text4IGK_g(exportCandidate.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), composer, 0, 0, 65534);
                    TextKt.m2375Text4IGK_g(exportCandidate.getPreview(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 3120, 55294);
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
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$33$lambda$32$lambda$31$lambda$25(ExportCandidate it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m7960getIdEqi0ijg();
        }

        /* JADX WARN: Code duplicated, block: B:144:0x09d4  */
        /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
        public final void invoke(Composer composer, int i) {
            final MutableState<String> mutableState;
            final MutableState<Set<ExportBlockId>> mutableState2;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-683393172, i, -1, "com.wangzan101.mika.export.ExportConversationDialog.<anonymous> (ExportConversationDialog.kt:177)");
            }
            float f = 8;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            boolean z = this.$bundle;
            final List<ExportCandidate> list = this.$all;
            MutableState<Boolean> mutableState3 = this.$running$delegate;
            MutableState<ExportProgress> mutableState4 = this.$progress$delegate;
            MutableState<ExportOutcome> mutableState5 = this.$outcome$delegate;
            MutableState<String> mutableState6 = this.$failure$delegate;
            MutableState<String> mutableState7 = this.$format$delegate;
            final MutableState<Boolean> mutableState8 = this.$toolSteps$delegate;
            final MutableState<Boolean> mutableState9 = this.$attachments$delegate;
            final MutableState<Boolean> mutableState10 = this.$screens$delegate;
            final MutableState<Boolean> mutableState11 = this.$timestamps$delegate;
            final MutableState<Boolean> mutableState12 = this.$model$delegate;
            final MutableState<Boolean> mutableState13 = this.$pii$delegate;
            MutableState<Set<ExportBlockId>> mutableState14 = this.$selected$delegate;
            MutableState<ExportPreview> mutableState15 = this.$exportPreview$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            if (ExportConversationDialogKt.ExportConversationDialog$lambda$32(mutableState3)) {
                composer.startReplaceGroup(452109993);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, centerVertically, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion2);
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
                ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(24), 1, null), 0L, 0.0f, 0L, 0, composer, 6, 30);
                TextKt.m2375Text4IGK_g(ExportConversationDialogKt.progressText(ExportConversationDialogKt.ExportConversationDialog$lambda$35(mutableState4), composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
            } else {
                if (ExportConversationDialogKt.ExportConversationDialog$lambda$38(mutableState5) == null) {
                    if (ExportConversationDialogKt.ExportConversationDialog$lambda$41(mutableState6) != null) {
                        composer.startReplaceGroup(-262487307);
                        int i2 = R.string.export_failed;
                        String strExportConversationDialog$lambda$41 = ExportConversationDialogKt.ExportConversationDialog$lambda$41(mutableState6);
                        if (strExportConversationDialog$lambda$41 == null) {
                            strExportConversationDialog$lambda$41 = "";
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i2, new Object[]{strExportConversationDialog$lambda$41}, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                        composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        composer.startReplaceGroup(453034134);
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion3);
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
                        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        boolean zAreEqual = Intrinsics.areEqual(ExportConversationDialogKt.ExportConversationDialog$lambda$11(mutableState7), "markdown");
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            mutableState = mutableState7;
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$7$lambda$4$lambda$3(mutableState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        } else {
                            mutableState = mutableState7;
                        }
                        composer.endReplaceGroup();
                        final MutableState<String> mutableState16 = mutableState;
                        RadioButtonKt.RadioButton(zAreEqual, (Function0) objRememberedValue, null, false, null, null, composer, 48, 60);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_format_markdown, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                        boolean zAreEqual2 = Intrinsics.areEqual(ExportConversationDialogKt.ExportConversationDialog$lambda$11(mutableState16), "json");
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$7$lambda$6$lambda$5(mutableState16);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RadioButtonKt.RadioButton(zAreEqual2, (Function0) objRememberedValue2, null, false, null, null, composer, 48, 60);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_format_json, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        String strStringResource = StringResources_androidKt.stringResource(R.string.export_include_tool_steps, composer, 0);
                        boolean zExportConversationDialog$lambda$14 = ExportConversationDialogKt.ExportConversationDialog$lambda$14(mutableState8);
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$9$lambda$8(mutableState8, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        ExportConversationDialogKt.OptionRow(strStringResource, zExportConversationDialog$lambda$14, (Function1) objRememberedValue3, composer, 384);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.export_include_attachments, composer, 0);
                        boolean zExportConversationDialog$lambda$17 = ExportConversationDialogKt.ExportConversationDialog$lambda$17(mutableState9);
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue4 = composer.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$11$lambda$10(mutableState9, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue4);
                        }
                        composer.endReplaceGroup();
                        ExportConversationDialogKt.OptionRow(strStringResource2, zExportConversationDialog$lambda$17, (Function1) objRememberedValue4, composer, 384);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.export_include_screens, composer, 0);
                        boolean zExportConversationDialog$lambda$20 = ExportConversationDialogKt.ExportConversationDialog$lambda$20(mutableState10);
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue5 = composer.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$13$lambda$12(mutableState10, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue5);
                        }
                        composer.endReplaceGroup();
                        ExportConversationDialogKt.OptionRow(strStringResource3, zExportConversationDialog$lambda$20, (Function1) objRememberedValue5, composer, 384);
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.export_include_timestamps, composer, 0);
                        boolean zExportConversationDialog$lambda$23 = ExportConversationDialogKt.ExportConversationDialog$lambda$23(mutableState11);
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue6 = composer.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$15$lambda$14(mutableState11, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue6);
                        }
                        composer.endReplaceGroup();
                        ExportConversationDialogKt.OptionRow(strStringResource4, zExportConversationDialog$lambda$23, (Function1) objRememberedValue6, composer, 384);
                        String strStringResource5 = StringResources_androidKt.stringResource(R.string.export_include_model, composer, 0);
                        boolean zExportConversationDialog$lambda$26 = ExportConversationDialogKt.ExportConversationDialog$lambda$26(mutableState12);
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue7 = composer.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$17$lambda$16(mutableState12, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue7);
                        }
                        composer.endReplaceGroup();
                        ExportConversationDialogKt.OptionRow(strStringResource5, zExportConversationDialog$lambda$26, (Function1) objRememberedValue7, composer, 384);
                        String strStringResource6 = StringResources_androidKt.stringResource(R.string.export_redact_pii, composer, 0);
                        boolean zExportConversationDialog$lambda$29 = ExportConversationDialogKt.ExportConversationDialog$lambda$29(mutableState13);
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue8 = composer.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$19$lambda$18(mutableState13, ((Boolean) obj).booleanValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue8);
                        }
                        composer.endReplaceGroup();
                        ExportConversationDialogKt.OptionRow(strStringResource6, zExportConversationDialog$lambda$29, (Function1) objRememberedValue8, composer, 384);
                        composer.startReplaceGroup(-262447169);
                        if (z) {
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_bundle_note, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
                        }
                        composer.endReplaceGroup();
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer, 48);
                        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_messages, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelLarge(), composer, 0, 0, 65534);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance = composer.changedInstance(list);
                        Object objRememberedValue9 = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            mutableState2 = mutableState14;
                            objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$23$lambda$22$lambda$21(list, mutableState2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue9);
                        } else {
                            mutableState2 = mutableState14;
                        }
                        composer.endReplaceGroup();
                        final MutableState<Set<ExportBlockId>> mutableState17 = mutableState2;
                        ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$ExportConversationDialogKt.INSTANCE.getLambda$647841021$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_selected_count, new Object[]{Integer.valueOf(ExportConversationDialogKt.ExportConversationDialog$lambda$8(mutableState17).size()), Integer.valueOf(list.size())}, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 48, 0, 65532);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        if (ExportConversationDialogKt.ExportConversationDialog$lambda$2(mutableState15) == null) {
                            composer.startReplaceGroup(455049196);
                            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            Modifier.Companion companion4 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, centerVertically4, composer, 54);
                            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, companion4);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer.startReusableNode();
                            if (composer.getInserting()) {
                                composer.createNode(constructor5);
                            } else {
                                composer.useNode();
                            }
                            Composer composerM3335constructorimpl5 = Updater.m3335constructorimpl(composer);
                            Updater.m3342setimpl(composerM3335constructorimpl5, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl5.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                                composerM3335constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                                composerM3335constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                            ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), 0L, 0.0f, 0L, 0, composer, 6, 30);
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_preparing, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            composer.endReplaceGroup();
                        } else {
                            if (list.isEmpty()) {
                                composer.startReplaceGroup(455415523);
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_no_messages, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                                composer.endReplaceGroup();
                            } else {
                                composer.startReplaceGroup(455557038);
                                Modifier modifierM716heightInVpY3zN4$default = SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(260), 1, null);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance2 = composer.changedInstance(list);
                                Object objRememberedValue10 = composer.rememberedValue();
                                if (zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$5$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ExportConversationDialogKt.AnonymousClass5.invoke$lambda$33$lambda$32$lambda$31(list, mutableState17, (LazyListScope) obj);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue10);
                                }
                                composer.endReplaceGroup();
                                LazyDslKt.LazyColumn(modifierM716heightInVpY3zN4$default, null, null, false, null, null, null, false, (Function1) objRememberedValue10, composer, 6, 254);
                                composer.endReplaceGroup();
                            }
                            composer.endReplaceGroup();
                            Unit unit3 = Unit.INSTANCE;
                        }
                        composer.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composer.startReplaceGroup(452470275);
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_done, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                ExportOutcome exportOutcomeExportConversationDialog$lambda$38 = ExportConversationDialogKt.ExportConversationDialog$lambda$38(mutableState5);
                if (exportOutcomeExportConversationDialog$lambda$38 == null || exportOutcomeExportConversationDialog$lambda$38.getWarnings().isEmpty()) {
                    exportOutcomeExportConversationDialog$lambda$38 = null;
                }
                if (exportOutcomeExportConversationDialog$lambda$38 != null) {
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_warnings, new Object[]{Integer.valueOf(exportOutcomeExportConversationDialog$lambda$38.getWarnings().size())}, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
            }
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

    /* JADX INFO: renamed from: com.wangzan101.mika.export.ExportConversationDialogKt$ExportConversationDialog$3, reason: invalid class name */
    /* JADX INFO: compiled from: ExportConversationDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<ExportCandidate> $all;
        final /* synthetic */ MutableState<Boolean> $attachments$delegate;
        final /* synthetic */ boolean $bundle;
        final /* synthetic */ String $conversationId;
        final /* synthetic */ MutableState<ExportPreview> $exportPreview$delegate;
        final /* synthetic */ MutableState<String> $failure$delegate;
        final /* synthetic */ MutableState<String> $format$delegate;
        final /* synthetic */ MutableState<Job> $job$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $json;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $md;
        final /* synthetic */ MutableState<Boolean> $model$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<ExportOutcome> $outcome$delegate;
        final /* synthetic */ MutableState<ExportRequest> $pending$delegate;
        final /* synthetic */ MutableState<Boolean> $pii$delegate;
        final /* synthetic */ MutableState<Boolean> $running$delegate;
        final /* synthetic */ MutableState<Boolean> $screens$delegate;
        final /* synthetic */ MutableState<Set<ExportBlockId>> $selected$delegate;
        final /* synthetic */ String $suggested;
        final /* synthetic */ MutableState<Boolean> $timestamps$delegate;
        final /* synthetic */ MutableState<Boolean> $toolSteps$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $zip;

        AnonymousClass3(Function0<Unit> function0, List<ExportCandidate> list, MutableState<ExportPreview> mutableState, MutableState<ExportRequest> mutableState2, String str, boolean z, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, String str2, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher2, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher3, MutableState<ExportOutcome> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<Job> mutableState6, MutableState<Set<ExportBlockId>> mutableState7, MutableState<Boolean> mutableState8, MutableState<Boolean> mutableState9, MutableState<Boolean> mutableState10, MutableState<Boolean> mutableState11, MutableState<Boolean> mutableState12, MutableState<Boolean> mutableState13, MutableState<String> mutableState14) {
            this.$onDismiss = function0;
            this.$all = list;
            this.$exportPreview$delegate = mutableState;
            this.$pending$delegate = mutableState2;
            this.$conversationId = str;
            this.$bundle = z;
            this.$zip = managedActivityResultLauncher;
            this.$suggested = str2;
            this.$json = managedActivityResultLauncher2;
            this.$md = managedActivityResultLauncher3;
            this.$outcome$delegate = mutableState3;
            this.$failure$delegate = mutableState4;
            this.$running$delegate = mutableState5;
            this.$job$delegate = mutableState6;
            this.$selected$delegate = mutableState7;
            this.$toolSteps$delegate = mutableState8;
            this.$attachments$delegate = mutableState9;
            this.$screens$delegate = mutableState10;
            this.$timestamps$delegate = mutableState11;
            this.$model$delegate = mutableState12;
            this.$pii$delegate = mutableState13;
            this.$format$delegate = mutableState14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            Job jobExportConversationDialog$lambda$44 = ExportConversationDialogKt.ExportConversationDialog$lambda$44(mutableState);
            if (jobExportConversationDialog$lambda$44 != null) {
                Job.DefaultImpls.cancel$default(jobExportConversationDialog$lambda$44, (CancellationException) null, 1, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v28 ??, still in use, count: 1, list:
              (r1v28 ?? I:java.lang.Object) from 0x0153: INVOKE (r33v0 ?? I:androidx.compose.runtime.Composer), (r1v28 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:326)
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
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v28 ??, still in use, count: 1, list:
              (r1v28 ?? I:java.lang.Object) from 0x0153: INVOKE (r33v0 ?? I:androidx.compose.runtime.Composer), (r1v28 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:326)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r33v0 ??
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(String str, List list, boolean z, ManagedActivityResultLauncher managedActivityResultLauncher, String str2, ManagedActivityResultLauncher managedActivityResultLauncher2, ManagedActivityResultLauncher managedActivityResultLauncher3, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10) {
            ConversationExportSource source;
            ExportPreview exportPreviewExportConversationDialog$lambda$2 = ExportConversationDialogKt.ExportConversationDialog$lambda$2(mutableState);
            if (exportPreviewExportConversationDialog$lambda$2 != null && (source = exportPreviewExportConversationDialog$lambda$2.getSource()) != null) {
                ExportConversationDialogKt.ExportConversationDialog$lambda$6(mutableState10, new ExportRequest(source, new ExportSelection(str, ExportConversationDialogKt.ExportConversationDialog$lambda$8(mutableState2), ExportConversationDialogKt.ExportConversationDialog$lambda$8(mutableState2).size() == list.size()), new ExportContent(ExportConversationDialogKt.ExportConversationDialog$lambda$14(mutableState3), ExportConversationDialogKt.ExportConversationDialog$lambda$17(mutableState4), ExportConversationDialogKt.ExportConversationDialog$lambda$20(mutableState5), ExportConversationDialogKt.ExportConversationDialog$lambda$23(mutableState6), ExportConversationDialogKt.ExportConversationDialog$lambda$26(mutableState7), false, ExportConversationDialogKt.ExportConversationDialog$lambda$29(mutableState8) ? RedactionLevel.SecretsAndPii : RedactionLevel.Secrets, 32, null), ExportConversationDialogKt.ExportConversationDialog$lambda$11(mutableState9), z));
                if (!z) {
                    if (Intrinsics.areEqual(ExportConversationDialogKt.ExportConversationDialog$lambda$11(mutableState9), "json")) {
                        managedActivityResultLauncher2.launch(str2);
                    } else {
                        managedActivityResultLauncher3.launch(str2);
                    }
                } else {
                    managedActivityResultLauncher.launch(str2);
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OptionRow(final String str, final boolean z, final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(756200331);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(756200331, i3, -1, "com.wangzan101.mika.export.OptionRow (ExportConversationDialog.kt:286)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z2 = ((i3 & 896) == 256) | ((i3 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ExportConversationDialogKt.OptionRow$lambda$55$lambda$54(function1, z);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) objRememberedValue, 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM271clickableXHw0xAI$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            CheckboxKt.Checkbox(z, function1, null, false, null, null, composerStartRestartGroup, (i3 >> 3) & WebSocketProtocol.PAYLOAD_SHORT, 60);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium(), composer2, i3 & 14, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.export.ExportConversationDialogKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExportConversationDialogKt.OptionRow$lambda$57(str, z, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionRow$lambda$55$lambda$54(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toggle-XoEVxS8, reason: not valid java name */
    public static final Set<ExportBlockId> m7963toggleXoEVxS8(Set<ExportBlockId> set, String str) {
        boolean zContains = set.contains(ExportBlockId.m7625boximpl(str));
        ExportBlockId exportBlockIdM7625boximpl = ExportBlockId.m7625boximpl(str);
        return zContains ? SetsKt.minus(set, exportBlockIdM7625boximpl) : SetsKt.plus(set, exportBlockIdM7625boximpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String progressText(ExportProgress exportProgress, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(885445826);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(885445826, i, -1, "com.wangzan101.mika.export.progressText (ExportConversationDialog.kt:297)");
        }
        ExportPhase phase = exportProgress != null ? exportProgress.getPhase() : null;
        int i2 = phase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[phase.ordinal()];
        if (i2 == -1) {
            composer.startReplaceGroup(509926923);
            strStringResource = StringResources_androidKt.stringResource(R.string.export_preparing, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 == 1) {
            composer.startReplaceGroup(509918315);
            strStringResource = StringResources_androidKt.stringResource(R.string.export_preparing, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 == 2) {
            composer.startReplaceGroup(509920587);
            strStringResource = StringResources_androidKt.stringResource(R.string.export_rendering, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 == 3) {
            composer.startReplaceGroup(509922859);
            strStringResource = StringResources_androidKt.stringResource(R.string.export_packaging, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (i2 != 4) {
                composer.startReplaceGroup(509916912);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(509925164);
            strStringResource = StringResources_androidKt.stringResource(R.string.export_delivering, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String preview(String str) {
        return StringsKt.take(StringsKt.trim((CharSequence) StringsKt.replace$default(ScreenCopy.INSTANCE.plain(AttachmentMessage.INSTANCE.plain(str)), '\n', ' ', false, 4, (Object) null)).toString(), 120);
    }

    private static final String suggestedName(String str, boolean z, String str2, String str3, boolean z2) {
        String str4;
        String strApply = ExportRedactor.INSTANCE.apply(str, z2 ? RedactionLevel.SecretsAndPii : RedactionLevel.Secrets);
        ExportNames exportNames = ExportNames.INSTANCE;
        String str5 = strApply;
        if (StringsKt.isBlank(str5)) {
            str5 = str3;
        }
        String strSafeFileName = exportNames.safeFileName(str5, str3);
        String str6 = new SimpleDateFormat("yyyyMMdd-HHmm", Locale.US).format(new Date());
        if (z) {
            str4 = ArchiveStreamFactory.ZIP;
        } else {
            str4 = "json";
            if (!Intrinsics.areEqual(str2, "json")) {
                str4 = "md";
            }
        }
        return ExportNames.INSTANCE.fit(strSafeFileName + "-" + str6 + "." + str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$6(MutableState<ExportRequest> mutableState, ExportRequest exportRequest) {
        mutableState.setValue(exportRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$9(MutableState<Set<ExportBlockId>> mutableState, Set<ExportBlockId> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExportConversationDialog$lambda$12(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
