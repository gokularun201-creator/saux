package com.wangzan101.mika.calls.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallAudioReport;
import com.wangzan101.mika.calls.CallDirection;
import com.wangzan101.mika.calls.CallFollowUp;
import com.wangzan101.mika.calls.CallRecord;
import com.wangzan101.mika.calls.CallSummary;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.calls.CallTranscriptLine;
import com.wangzan101.mika.calls.SummaryStatus;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallHistorySection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u008b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062(\u0010\u0007\u001a$\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e2\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e2\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2,\b\u0002\u0010\u0015\u001a&\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\bH\u0001¢\u0006\u0002\u0010\u0016\u001a\u009b\u0001\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001d2$\u0010\u0015\u001a \b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000eH\u0003¢\u0006\u0002\u0010\u001f\u001a\u0015\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\u0010#\u001a\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\tH\u0001\u001a\u0018\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0000¨\u0006,²\u0006\n\u0010-\u001a\u00020.X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u00103\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"CallHistorySection", "", "history", "", "Lcom/wangzan101/mika/calls/CallRecord;", "historyWriteFailed", "", "onMark", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/calls/CallActionResult;", "", "onDelete", "Lkotlin/Function2;", "onRetrySummary", "onClear", "Lkotlin/Function1;", "focusRecordId", "onReuseTask", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "onSaveDraft", "(Ljava/util/List;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "CallHistoryItem", "record", UiStates.EXPANDED, "first", "busy", "onExpand", "Lkotlin/Function0;", "onReuse", "(Lcom/wangzan101/mika/calls/CallRecord;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "CallTranscriptText", "line", "Lcom/wangzan101/mika/calls/CallTranscriptLine;", "(Lcom/wangzan101/mika/calls/CallTranscriptLine;Landroidx/compose/runtime/Composer;I)V", "callTranscriptSpeakerLabel", "", InterfacesKt.DESCRIBED_ROLE, "callShortTime", MainScreenWatch.KEY_AT, "", "locale", "Ljava/util/Locale;", "app_release", "filter", "Lcom/wangzan101/mika/calls/ui/HistoryFilter;", SearchIntents.EXTRA_QUERY, "showAll", "pendingDelete", "pendingClear", "feedback", "showTask", "showTranscript"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallHistorySectionKt {

    /* JADX INFO: compiled from: CallHistorySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HistoryFilter.values().length];
            try {
                iArr[HistoryFilter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HistoryFilter.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HistoryFilter.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CallFollowUp.Status.values().length];
            try {
                iArr2[CallFollowUp.Status.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CallFollowUp.Status.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CallFollowUp.Status.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistoryItem$lambda$87(CallRecord callRecord, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function2 function5, int i, Composer composer, int i2) {
        CallHistoryItem(callRecord, z, z2, z3, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistorySection$lambda$54(List list, boolean z, Function3 function3, Function2 function2, Function2 function4, Function1 function1, String str, Function2 function5, Function3 function6, int i, int i2, Composer composer, int i3) throws IOException {
        CallHistorySection(list, z, function3, function2, function4, function1, str, function5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallTranscriptText$lambda$89(CallTranscriptLine callTranscriptLine, int i, Composer composer, int i2) {
        CallTranscriptText(callTranscriptLine, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$CallHistoryItem(CallRecord callRecord, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function2 function5, Composer composer, int i) {
        CallHistoryItem(callRecord, z, z2, z3, function0, function1, function2, function3, function4, function5, composer, i);
    }

    public static final /* synthetic */ boolean access$CallHistorySection$lambda$10(MutableState mutableState) {
        return CallHistorySection$lambda$10(mutableState);
    }

    public static final /* synthetic */ String access$CallHistorySection$lambda$14(MutableState mutableState) {
        return CallHistorySection$lambda$14(mutableState);
    }

    public static final /* synthetic */ boolean access$CallHistorySection$lambda$25(MutableState mutableState) {
        return CallHistorySection$lambda$25(mutableState);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0134  */
    /* JADX WARN: Code duplicated, block: B:102:0x0136  */
    /* JADX WARN: Code duplicated, block: B:104:0x013a  */
    /* JADX WARN: Code duplicated, block: B:105:0x013d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0141  */
    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x014c  */
    /* JADX WARN: Code duplicated, block: B:114:0x016a  */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:123:0x0223  */
    /* JADX WARN: Code duplicated, block: B:126:0x025d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0297  */
    /* JADX WARN: Code duplicated, block: B:132:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x02db  */
    /* JADX WARN: Code duplicated, block: B:136:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:139:0x0321  */
    /* JADX WARN: Code duplicated, block: B:142:0x034e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0350  */
    /* JADX WARN: Code duplicated, block: B:146:0x037c  */
    /* JADX WARN: Code duplicated, block: B:150:0x038f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0437  */
    /* JADX WARN: Code duplicated, block: B:157:0x0445  */
    /* JADX WARN: Code duplicated, block: B:159:0x0463  */
    /* JADX WARN: Code duplicated, block: B:161:0x046d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0483  */
    /* JADX WARN: Code duplicated, block: B:168:0x048a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0494  */
    /* JADX WARN: Code duplicated, block: B:173:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:176:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:181:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:183:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:185:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:187:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:190:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:193:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:197:0x0508  */
    /* JADX WARN: Code duplicated, block: B:198:0x050b  */
    /* JADX WARN: Code duplicated, block: B:200:0x050e  */
    /* JADX WARN: Code duplicated, block: B:202:0x0514  */
    /* JADX WARN: Code duplicated, block: B:205:0x051d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0523  */
    /* JADX WARN: Code duplicated, block: B:210:0x052e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x0530  */
    /* JADX WARN: Code duplicated, block: B:213:0x0536  */
    /* JADX WARN: Code duplicated, block: B:216:0x054c  */
    /* JADX WARN: Code duplicated, block: B:218:0x0558  */
    /* JADX WARN: Code duplicated, block: B:223:0x0576  */
    /* JADX WARN: Code duplicated, block: B:226:0x0583  */
    /* JADX WARN: Code duplicated, block: B:228:0x058f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0599  */
    /* JADX WARN: Code duplicated, block: B:233:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:236:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:241:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:244:0x061b A[LOOP:5: B:242:0x0615->B:244:0x061b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x0637  */
    /* JADX WARN: Code duplicated, block: B:250:0x0641  */
    /* JADX WARN: Code duplicated, block: B:253:0x064b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0663  */
    /* JADX WARN: Code duplicated, block: B:260:0x0690  */
    /* JADX WARN: Code duplicated, block: B:263:0x069b  */
    /* JADX WARN: Code duplicated, block: B:266:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:269:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:272:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:278:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:279:0x0706  */
    /* JADX WARN: Code duplicated, block: B:283:0x0719  */
    /* JADX WARN: Code duplicated, block: B:285:0x0733  */
    /* JADX WARN: Code duplicated, block: B:288:0x074c  */
    /* JADX WARN: Code duplicated, block: B:289:0x075e  */
    /* JADX WARN: Code duplicated, block: B:293:0x078e  */
    /* JADX WARN: Code duplicated, block: B:294:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:296:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:298:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:301:0x084b  */
    /* JADX WARN: Code duplicated, block: B:302:0x0861  */
    /* JADX WARN: Code duplicated, block: B:306:0x08ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:309:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:311:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:313:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:317:0x0926  */
    /* JADX WARN: Code duplicated, block: B:319:0x0933  */
    /* JADX WARN: Code duplicated, block: B:321:0x093b  */
    /* JADX WARN: Code duplicated, block: B:326:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:331:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:333:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:335:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:339:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:343:0x0a67  */
    /* JADX WARN: Code duplicated, block: B:346:0x09c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:? A[LOOP:0: B:324:0x09ad->B:347:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x04b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x04a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x055b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x065c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0518 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:? A[LOOP:6: B:251:0x0645->B:366:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0699 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x06b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[LOOP:7: B:264:0x069f->B:369:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x05a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x06b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:? A[LOOP:8: B:234:0x05a8->B:372:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Type inference failed for: r7v59, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v68 */
    public static final void CallHistorySection(final List<CallRecord> history, final boolean z, final Function3<? super String, ? super Boolean, ? super Continuation<? super CallActionResult>, ? extends Object> onMark, final Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> onDelete, final Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> onRetrySummary, final Function1<? super Continuation<? super CallActionResult>, ? extends Object> onClear, String str, Function2<? super String, ? super CallTaskBrief, Unit> function2, Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function3, Composer composer, final int i, final int i2) throws IOException {
        int i3;
        int i4;
        Function2<? super String, ? super CallTaskBrief, Unit> function4;
        int i5;
        int i6;
        int i7;
        String str2;
        Function2<? super String, ? super CallTaskBrief, Unit> function5;
        Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function6;
        Object objRememberedValue;
        int i8;
        String str3;
        MutableState mutableState;
        Object objRememberedValue2;
        final MutableState mutableState2;
        Object objRememberedValue3;
        final MutableState mutableState3;
        Object objRememberedValue4;
        MutableState mutableState4;
        Object objRememberedValue5;
        final MutableState mutableState5;
        Object objRememberedValue6;
        Object objRememberedValue7;
        boolean z2;
        SnapshotMutationPolicy snapshotMutationPolicy;
        int i9;
        MutableState mutableState6;
        Object objRememberedValue8;
        MutableState mutableState7;
        Object objRememberedValue9;
        CoroutineScope coroutineScope;
        boolean z3;
        boolean zChangedInstance;
        CallHistorySectionKt$CallHistorySection$1$1 callHistorySectionKt$CallHistorySection$1$1RememberedValue;
        Composer composer2;
        SnapshotMutationPolicy snapshotMutationPolicy2;
        String str4;
        String strStringResource;
        String strStringResource2;
        String strStringResource3;
        String strStringResource4;
        String strStringResource5;
        String strStringResource6;
        String strStringResource7;
        String strDirectionLabel;
        String strDirectionLabel2;
        boolean zChanged;
        ArrayList arrayListRememberedValue;
        String string;
        StringBuilder sb;
        int length;
        int i10;
        String string2;
        String str5;
        Object obj;
        ArrayList arrayList;
        Iterator it;
        String str6;
        boolean z4;
        Object next;
        CallRecord callRecord;
        int i11;
        boolean handled;
        String str7;
        Iterator it2;
        String str8;
        String number;
        List<CallTranscriptLine> transcript;
        Iterator<T> it3;
        CallSummary summary;
        CallTaskBrief task;
        List listPlus;
        Iterator it4;
        ArrayList arrayList2;
        Iterator<T> it5;
        List listPlus2;
        Iterator it6;
        String number2;
        String str9;
        StringBuilder sb2;
        int length2;
        int i12;
        char cCharAt;
        int i13;
        char cCharAt2;
        char cCharAt3;
        List list;
        CallActionResult callActionResultCallHistorySection$lambda$28;
        boolean zChanged2;
        Object objRememberedValue10;
        Object obj2;
        Composer composer3;
        boolean z5;
        ?? r7;
        final MutableState mutableState8;
        boolean zChanged3;
        Object objRememberedValue11;
        final CallRecord callRecord2;
        final String str10;
        boolean zChanged4;
        Object objRememberedValue12;
        boolean zChanged5;
        Object objRememberedValue13;
        Object objRememberedValue14;
        long error;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(onMark, "onMark");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Intrinsics.checkNotNullParameter(onRetrySummary, "onRetrySummary");
        Intrinsics.checkNotNullParameter(onClear, "onClear");
        Composer composerStartRestartGroup = composer.startRestartGroup(1022294091);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(history) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onMark) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDelete) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onRetrySummary) ? 16384 : 8192;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClear) ? 131072 : 65536;
        }
        int i14 = i2 & 64;
        if (i14 == 0) {
            if ((1572864 & i) == 0) {
                i3 |= composerStartRestartGroup.changed(str) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                i3 |= 12582912;
                function4 = function2;
            } else {
                function4 = function2;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i3 |= i5;
                }
            }
            i6 = i2 & 256;
            if (i6 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i3 |= i7;
            }
            if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                if (i14 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function4;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1022294091, i3, -1, "com.wangzan101.mika.calls.ui.CallHistorySection (CallHistorySection.kt:54)");
                }
                Object[] objArr = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$1$lambda$0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                i8 = i3;
                str3 = str2;
                mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
                Object[] objArr2 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$5$lambda$4();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
                Object[] objArr3 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$9$lambda$8();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
                Object[] objArr4 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$13$lambda$12();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
                Object[] objArr5 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$17$lambda$16();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
                Object[] objArr6 = new Object[0];
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$21$lambda$20();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                MutableState mutableState9 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 3072, 6);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    z2 = false;
                    snapshotMutationPolicy = null;
                    i9 = 2;
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    z2 = false;
                    snapshotMutationPolicy = null;
                    i9 = 2;
                }
                mutableState6 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i9, snapshotMutationPolicy);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                mutableState7 = (MutableState) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue9 = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue9).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                if ((i8 & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                zChangedInstance = z3 | composerStartRestartGroup.changedInstance(history) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4);
                callHistorySectionKt$CallHistorySection$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || callHistorySectionKt$CallHistorySection$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    composer2 = composerStartRestartGroup;
                    snapshotMutationPolicy2 = snapshotMutationPolicy;
                    callHistorySectionKt$CallHistorySection$1$1RememberedValue = new CallHistorySectionKt$CallHistorySection$1$1(str3, history, mutableState, mutableState2, mutableState3, mutableState4, null);
                    composer2.updateRememberedValue(callHistorySectionKt$CallHistorySection$1$1RememberedValue);
                } else {
                    composer2 = composerStartRestartGroup;
                    snapshotMutationPolicy2 = snapshotMutationPolicy;
                }
                composer2.endReplaceGroup();
                str4 = str3;
                EffectsKt.LaunchedEffect(str4, history, (Function2) callHistorySectionKt$CallHistorySection$1$1RememberedValue, composer2, ((i8 >> 18) & 14) | ((i8 << 3) & 112));
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_action_failed, composer2, 0);
                strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_history_clear_failed, composer2, 0);
                strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_summary_failed, composer2, 0);
                strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_history_cleared, composer2, 0);
                strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_history_deleted, composer2, 0);
                strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_history_done, composer2, 0);
                strStringResource7 = StringResources_androidKt.stringResource(R.string.calls_history_open, composer2, 0);
                strDirectionLabel = CallSettingsScreenKt.directionLabel(CallDirection.INCOMING, composer2, 6);
                strDirectionLabel2 = CallSettingsScreenKt.directionLabel(CallDirection.OUTGOING, composer2, 6);
                HistoryFilter historyFilterCallHistorySection$lambda$2 = CallHistorySection$lambda$2(r5);
                String strCallHistorySection$lambda$6 = CallHistorySection$lambda$6(r7);
                composer2.startReplaceGroup(-1224400529);
                zChanged = composer2.changed(historyFilterCallHistorySection$lambda$2.ordinal()) | composer2.changed(history) | composer2.changed(strCallHistorySection$lambda$6) | composer2.changed(strDirectionLabel) | composer2.changed(strDirectionLabel2);
                arrayListRememberedValue = composer2.rememberedValue();
                if (!zChanged || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                    string = StringsKt.trim((CharSequence) CallHistorySection$lambda$6(r7)).toString();
                    sb = new StringBuilder();
                    length = string.length();
                    for (i10 = 0; i10 < length; i10++) {
                        cCharAt3 = string.charAt(i10);
                        if (Character.isDigit(cCharAt3)) {
                            sb.append(cCharAt3);
                        }
                    }
                    string2 = sb.toString();
                    if (string2.length() > 0) {
                        i13 = 0;
                        while (true) {
                            if (i13 >= string.length()) {
                                str5 = strDirectionLabel;
                                obj = string2;
                                break;
                            }
                            cCharAt2 = string.charAt(i13);
                            if (Character.isDigit(cCharAt2)) {
                                str5 = strDirectionLabel;
                            } else {
                                str5 = strDirectionLabel;
                                if (StringsKt.contains$default((CharSequence) "+ ().-", cCharAt2, false, 2, (Object) snapshotMutationPolicy2)) {
                                }
                            }
                            i13++;
                            strDirectionLabel = str5;
                            string2 = string2;
                        }
                        arrayList = new ArrayList();
                        it = history.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            callRecord = (CallRecord) next;
                            i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                            String str11 = str4;
                            if (i11 == 1) {
                                handled = true;
                            } else if (i11 != 2) {
                                if (i11 == 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                handled = callRecord.getHandled();
                            } else if (callRecord.getHandled()) {
                                handled = false;
                            } else {
                                handled = true;
                            }
                            if (callRecord.getDirection() == CallDirection.INCOMING) {
                                str7 = str5;
                            } else {
                                str7 = strDirectionLabel2;
                            }
                            if (handled) {
                                if (string.length() != 0) {
                                    number = callRecord.getNumber();
                                    if (number == null) {
                                        number = "";
                                    }
                                    if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                        it2 = it;
                                        str8 = strDirectionLabel2;
                                    } else {
                                        if (obj != null) {
                                            number2 = callRecord.getNumber();
                                            if (number2 == null) {
                                                number2 = "";
                                            }
                                            str9 = number2;
                                            sb2 = new StringBuilder();
                                            it2 = it;
                                            length2 = str9.length();
                                            str8 = strDirectionLabel2;
                                            i12 = 0;
                                            while (i12 < length2) {
                                                int i15 = length2;
                                                cCharAt = str9.charAt(i12);
                                                if (Character.isDigit(cCharAt)) {
                                                    sb2.append(cCharAt);
                                                }
                                                i12++;
                                                length2 = i15;
                                            }
                                            if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                            }
                                        } else {
                                            it2 = it;
                                            str8 = strDirectionLabel2;
                                        }
                                        if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                            if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                                transcript = callRecord.getTranscript();
                                                if ((transcript instanceof Collection) || !transcript.isEmpty()) {
                                                    it3 = transcript.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                }
                                                summary = callRecord.getSummary();
                                                if (summary != null) {
                                                    List listPlus3 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                                    List<CallFollowUp> actions = summary.getActions();
                                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions, 10));
                                                    it5 = actions.iterator();
                                                    while (it5.hasNext()) {
                                                        arrayList2.add(((CallFollowUp) it5.next()).getText());
                                                    }
                                                    listPlus2 = CollectionsKt.plus((Collection) listPlus3, (Iterable) arrayList2);
                                                    if ((listPlus2 instanceof Collection) || !listPlus2.isEmpty()) {
                                                        it6 = listPlus2.iterator();
                                                        while (true) {
                                                            if (it6.hasNext()) {
                                                                if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                task = callRecord.getTask();
                                                if (task != null) {
                                                    listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                                    if ((listPlus instanceof Collection) || !listPlus.isEmpty()) {
                                                        it4 = listPlus.iterator();
                                                        while (true) {
                                                            if (it4.hasNext()) {
                                                                if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                    arrayList.add(next);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        arrayList.add(next);
                                    }
                                    arrayList.add(next);
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                    arrayList.add(next);
                                }
                                str4 = str11;
                                it = it2;
                                strDirectionLabel2 = str8;
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                            }
                            str4 = str11;
                            it = it2;
                            strDirectionLabel2 = str8;
                        }
                        str6 = str4;
                        z4 = true;
                        arrayListRememberedValue = arrayList;
                        composer2.updateRememberedValue(arrayListRememberedValue);
                    } else {
                        str5 = strDirectionLabel;
                    }
                    obj = snapshotMutationPolicy2;
                    arrayList = new ArrayList();
                    it = history.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        callRecord = (CallRecord) next;
                        i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                        String str12 = str4;
                        if (i11 == 1) {
                            handled = true;
                        } else if (i11 != 2) {
                            if (i11 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            handled = callRecord.getHandled();
                        } else if (callRecord.getHandled()) {
                            handled = true;
                        } else {
                            handled = false;
                        }
                        if (callRecord.getDirection() == CallDirection.INCOMING) {
                            str7 = str5;
                        } else {
                            str7 = strDirectionLabel2;
                        }
                        if (handled) {
                            if (string.length() != 0) {
                                number = callRecord.getNumber();
                                if (number == null) {
                                    number = "";
                                }
                                if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                    if (obj != null) {
                                        number2 = callRecord.getNumber();
                                        if (number2 == null) {
                                            number2 = "";
                                        }
                                        str9 = number2;
                                        sb2 = new StringBuilder();
                                        it2 = it;
                                        length2 = str9.length();
                                        str8 = strDirectionLabel2;
                                        i12 = 0;
                                        while (i12 < length2) {
                                            int i16 = length2;
                                            cCharAt = str9.charAt(i12);
                                            if (Character.isDigit(cCharAt)) {
                                                sb2.append(cCharAt);
                                            }
                                            i12++;
                                            length2 = i16;
                                        }
                                        if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                        }
                                    } else {
                                        it2 = it;
                                        str8 = strDirectionLabel2;
                                    }
                                    if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                        if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                            transcript = callRecord.getTranscript();
                                            if (transcript instanceof Collection) {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                            summary = callRecord.getSummary();
                                            if (summary != null) {
                                                List listPlus4 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                                List<CallFollowUp> actions2 = summary.getActions();
                                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions2, 10));
                                                it5 = actions2.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList2.add(((CallFollowUp) it5.next()).getText());
                                                }
                                                listPlus2 = CollectionsKt.plus((Collection) listPlus4, (Iterable) arrayList2);
                                                if (listPlus2 instanceof Collection) {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            task = callRecord.getTask();
                                            if (task != null) {
                                                listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                                if (listPlus instanceof Collection) {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList.add(next);
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                                arrayList.add(next);
                            }
                            str4 = str12;
                            it = it2;
                            strDirectionLabel2 = str8;
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                        }
                        str4 = str12;
                        it = it2;
                        strDirectionLabel2 = str8;
                    }
                    str6 = str4;
                    z4 = true;
                    arrayListRememberedValue = arrayList;
                    composer2.updateRememberedValue(arrayListRememberedValue);
                } else {
                    str6 = str4;
                    z4 = true;
                }
                list = (List) arrayListRememberedValue;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1122752798);
                if (z) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_history_write_failed, composer2, 0), null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError(), composer2, 0, 2);
                }
                composer2.endReplaceGroup();
                callActionResultCallHistorySection$lambda$28 = CallHistorySection$lambda$28(mutableState7);
                composer2.startReplaceGroup(-1122747427);
                if (callActionResultCallHistorySection$lambda$28 != null) {
                    String message = callActionResultCallHistorySection$lambda$28.getMessage();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    composer2.startReplaceGroup(1849434622);
                    objRememberedValue14 = composer2.rememberedValue();
                    if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return CallHistorySectionKt.CallHistorySection$lambda$44$lambda$43$lambda$42((SemanticsPropertyReceiver) obj3);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue14);
                    }
                    composer2.endReplaceGroup();
                    Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(companion, false, (Function1) objRememberedValue14, z4, null);
                    if (callActionResultCallHistorySection$lambda$28.getOk()) {
                        composer2.startReplaceGroup(-1698479763);
                        error = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                    } else {
                        composer2.startReplaceGroup(-1698478610);
                        error = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError();
                    }
                    composer2.endReplaceGroup();
                    RowsKt.m9157FooterNoteFNF3uiM(message, modifierSemantics$default, error, composer2, 0, 0);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                if (history.isEmpty()) {
                    composer2.startReplaceGroup(-445198747);
                    SurfacesKt.GroupCard(null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$2107018758$app_release(), composer2, 48, z4);
                    composer2.endReplaceGroup();
                    composer3 = composer2;
                    r7 = z4;
                    obj2 = null;
                } else {
                    composer2.startReplaceGroup(-445010670);
                    String strCallHistorySection$lambda$7 = CallHistorySection$lambda$6(r7);
                    composer2.startReplaceGroup(-1633490746);
                    zChanged2 = composer2.changed(mutableState2) | composer2.changed(mutableState3);
                    objRememberedValue10 = composer2.rememberedValue();
                    if (zChanged2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return CallHistorySectionKt.CallHistorySection$lambda$46$lambda$45(mutableState2, mutableState3, (String) obj3);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue10);
                    }
                    composer2.endReplaceGroup();
                    PagePartsKt.SearchField(strCallHistorySection$lambda$7, (Function1) objRememberedValue10, StringResources_androidKt.stringResource(R.string.calls_history_search, composer2, 0), TestTagKt.testTag(Modifier.INSTANCE, "call-history-search"), null, composer2, 3072, 16);
                    FlowLayoutKt.FlowRow(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, z4, null), 0.0f, Dp.m6302constructorimpl(12), z4, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8)), null, 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1250671029, z4, new AnonymousClass4(mutableState, mutableState3), composer2, 54), composer2, 1572918, 60);
                    if (list.isEmpty()) {
                        composer2.startReplaceGroup(-444438503);
                        obj2 = null;
                        SurfacesKt.GroupCard(null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$1988955874$app_release(), composer2, 48, z4);
                        composer2.endReplaceGroup();
                        composer3 = composer2;
                        z5 = z4;
                    } else {
                        obj2 = null;
                        composer2.startReplaceGroup(-1122709728);
                        composer3 = composer2;
                        boolean z6 = z4;
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2029344583, z6, new AnonymousClass5(list, mutableState3, function6, function5, mutableState4, coroutineScope, strStringResource, strStringResource6, strStringResource7, onMark, mutableState5, strStringResource3, onRetrySummary, mutableState6, mutableState7), composer3, 54), composer3, 48, z6 ? 1 : 0);
                        composer3.endReplaceGroup();
                        z5 = z6;
                    }
                    composer3.endReplaceGroup();
                    r7 = z5;
                }
                composer3.startReplaceGroup(-1122659688);
                if (history.isEmpty() || z) {
                    boolean z7 = !CallHistorySection$lambda$25(mutableState6);
                    Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r7, obj2), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null), "call-history-clear");
                    composer3.startReplaceGroup(5004770);
                    mutableState8 = r60;
                    zChanged3 = composer3.changed(mutableState8);
                    objRememberedValue11 = composer3.rememberedValue();
                    if (zChanged3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue11);
                    }
                    composer3.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue11, modifierTestTag, z7, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6962getLambda$321926789$app_release(), composer3, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                } else {
                    mutableState8 = mutableState9;
                }
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(-1122647413);
                if (CallHistorySection$lambda$22(mutableState8)) {
                    composer3.startReplaceGroup(5004770);
                    zChanged5 = composer3.changed(mutableState8);
                    objRememberedValue13 = composer3.rememberedValue();
                    if (zChanged5 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallHistorySectionKt.CallHistorySection$lambda$50$lambda$49(mutableState8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue13);
                    }
                    composer3.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue13, ComposableLambdaKt.rememberComposableLambda(-1684938049, r7, new AnonymousClass8(mutableState8, coroutineScope, strStringResource, strStringResource4, strStringResource2, onClear, mutableState6, mutableState7), composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1346434879, r7, new AnonymousClass9(mutableState8), composer3, 54), null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6960getLambda$1007931709$app_release(), ComposableSingletons$CallHistorySectionKt.INSTANCE.m6963getLambda$838680124$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772592, 0, 16276);
                }
                composer3.endReplaceGroup();
                for (Object obj3 : history) {
                    if (Intrinsics.areEqual(((CallRecord) obj3).getId(), CallHistorySection$lambda$18(mutableState5))) {
                        obj2 = obj3;
                        break;
                    }
                }
                callRecord2 = (CallRecord) obj2;
                if (callRecord2 != null) {
                    composer3.startReplaceGroup(5004770);
                    zChanged4 = composer3.changed(mutableState5);
                    objRememberedValue12 = composer3.rememberedValue();
                    if (zChanged4 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallHistorySectionKt.CallHistorySection$lambda$53$lambda$52(mutableState5);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue12);
                    }
                    composer3.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue12, ComposableLambdaKt.rememberComposableLambda(-2118901730, r7, new AnonymousClass11(mutableState5, coroutineScope, strStringResource, strStringResource5, onDelete, callRecord2, mutableState6, mutableState7), composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1780398560, r7, new AnonymousClass12(mutableState5), composer3, 54), null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6961getLambda$1441895390$app_release(), ComposableLambdaKt.rememberComposableLambda(-1272643805, r7, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt.CallHistorySection.13
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i17) {
                            if ((i17 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1272643805, i17, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:214)");
                            }
                            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            Object objConsume = composer4.consume(localContext);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            Locale locale = ((Context) objConsume).getResources().getConfiguration().getLocales().get(0);
                            composer4.startReplaceGroup(5004770);
                            boolean zChanged6 = composer4.changed(locale);
                            Object objRememberedValue15 = composer4.rememberedValue();
                            if (zChanged6 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue15 = DateFormat.getDateTimeInstance(3, 3, locale);
                                composer4.updateRememberedValue(objRememberedValue15);
                            }
                            DateFormat dateFormat = (DateFormat) objRememberedValue15;
                            composer4.endReplaceGroup();
                            long startedAtMs = callRecord2.getStartedAtMs();
                            composer4.startReplaceGroup(-1633490746);
                            boolean zChanged7 = composer4.changed(startedAtMs) | composer4.changed(dateFormat);
                            CallRecord callRecord3 = callRecord2;
                            Object objRememberedValue16 = composer4.rememberedValue();
                            if (zChanged7 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue16 = dateFormat.format(new Date(callRecord3.getStartedAtMs()));
                                composer4.updateRememberedValue(objRememberedValue16);
                            }
                            String str13 = (String) objRememberedValue16;
                            composer4.endReplaceGroup();
                            String number3 = callRecord2.getNumber();
                            String strStringResource8 = number3 != null ? "\u2066" + number3 + "\u2069" : null;
                            composer4.startReplaceGroup(1054994110);
                            if (strStringResource8 == null) {
                                strStringResource8 = StringResources_androidKt.stringResource(R.string.calls_unknown_number, composer4, 0);
                            }
                            composer4.endReplaceGroup();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                            ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer4, 6);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, companion2);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer4);
                            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(strStringResource8 + " · " + str13, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodyMedium(), composer4, 0, 0, 65534);
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_history_delete_confirm, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772592, 0, 16276);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str10 = str6;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function6 = function3;
                function5 = function4;
                composer3 = composerStartRestartGroup;
                str10 = str;
            }
            scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function2<? super String, ? super CallTaskBrief, Unit> function7 = function5;
                final Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function8 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return CallHistorySectionKt.CallHistorySection$lambda$54(history, z, onMark, onDelete, onRetrySummary, onClear, str10, function7, function8, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        i4 = i2 & 128;
        if (i4 != 0) {
            i3 |= 12582912;
            function4 = function2;
        } else {
            function4 = function2;
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
        }
        i6 = i2 & 256;
        if (i6 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i3 |= i7;
        }
        if ((i3 & 38347923) == 38347922) {
            if (i14 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i4 != 0) {
                function5 = null;
            } else {
                function5 = function4;
            }
            if (i6 != 0) {
                function6 = null;
            } else {
                function6 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1022294091, i3, -1, "com.wangzan101.mika.calls.ui.CallHistorySection (CallHistorySection.kt:54)");
            }
            Object[] objArr7 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            i8 = i3;
            str3 = str2;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr7, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr8 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$5$lambda$4();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr8, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr9 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$9$lambda$8();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            Object[] objArr10 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$13$lambda$12();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr11 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$17$lambda$16();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            Object[] objArr12 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$21$lambda$20();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState10 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr12, (Saver) null, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                snapshotMutationPolicy = null;
                i9 = 2;
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                z2 = false;
                snapshotMutationPolicy = null;
                i9 = 2;
            }
            mutableState6 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i9, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue9 = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue9).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((i8 & 3670016) == 1048576) {
                z3 = true;
            } else {
                z3 = z2;
            }
            zChangedInstance = z3 | composerStartRestartGroup.changedInstance(history) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4);
            callHistorySectionKt$CallHistorySection$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                composer2 = composerStartRestartGroup;
                snapshotMutationPolicy2 = snapshotMutationPolicy;
                callHistorySectionKt$CallHistorySection$1$1RememberedValue = new CallHistorySectionKt$CallHistorySection$1$1(str3, history, mutableState, mutableState2, mutableState3, mutableState4, null);
                composer2.updateRememberedValue(callHistorySectionKt$CallHistorySection$1$1RememberedValue);
            } else {
                composer2 = composerStartRestartGroup;
                snapshotMutationPolicy2 = snapshotMutationPolicy;
                callHistorySectionKt$CallHistorySection$1$1RememberedValue = new CallHistorySectionKt$CallHistorySection$1$1(str3, history, mutableState, mutableState2, mutableState3, mutableState4, null);
                composer2.updateRememberedValue(callHistorySectionKt$CallHistorySection$1$1RememberedValue);
            }
            composer2.endReplaceGroup();
            str4 = str3;
            EffectsKt.LaunchedEffect(str4, history, (Function2) callHistorySectionKt$CallHistorySection$1$1RememberedValue, composer2, ((i8 >> 18) & 14) | ((i8 << 3) & 112));
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_action_failed, composer2, 0);
            strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_history_clear_failed, composer2, 0);
            strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_summary_failed, composer2, 0);
            strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_history_cleared, composer2, 0);
            strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_history_deleted, composer2, 0);
            strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_history_done, composer2, 0);
            strStringResource7 = StringResources_androidKt.stringResource(R.string.calls_history_open, composer2, 0);
            strDirectionLabel = CallSettingsScreenKt.directionLabel(CallDirection.INCOMING, composer2, 6);
            strDirectionLabel2 = CallSettingsScreenKt.directionLabel(CallDirection.OUTGOING, composer2, 6);
            HistoryFilter historyFilterCallHistorySection$lambda$3 = CallHistorySection$lambda$2(r5);
            String strCallHistorySection$lambda$8 = CallHistorySection$lambda$6(r7);
            composer2.startReplaceGroup(-1224400529);
            zChanged = composer2.changed(historyFilterCallHistorySection$lambda$3.ordinal()) | composer2.changed(history) | composer2.changed(strCallHistorySection$lambda$8) | composer2.changed(strDirectionLabel) | composer2.changed(strDirectionLabel2);
            arrayListRememberedValue = composer2.rememberedValue();
            if (zChanged) {
                string = StringsKt.trim((CharSequence) CallHistorySection$lambda$6(r7)).toString();
                sb = new StringBuilder();
                length = string.length();
                while (i10 < length) {
                    cCharAt3 = string.charAt(i10);
                    if (Character.isDigit(cCharAt3)) {
                        sb.append(cCharAt3);
                    }
                }
                string2 = sb.toString();
                if (string2.length() > 0) {
                    i13 = 0;
                    while (true) {
                        if (i13 >= string.length()) {
                            str5 = strDirectionLabel;
                            obj = string2;
                            break;
                        }
                        cCharAt2 = string.charAt(i13);
                        if (Character.isDigit(cCharAt2)) {
                            str5 = strDirectionLabel;
                            if (StringsKt.contains$default((CharSequence) "+ ().-", cCharAt2, false, 2, (Object) snapshotMutationPolicy2)) {
                            }
                        } else {
                            str5 = strDirectionLabel;
                        }
                        i13++;
                        strDirectionLabel = str5;
                        string2 = string2;
                    }
                    arrayList = new ArrayList();
                    it = history.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        callRecord = (CallRecord) next;
                        i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                        String str13 = str4;
                        if (i11 == 1) {
                            handled = true;
                        } else if (i11 != 2) {
                            if (i11 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            handled = callRecord.getHandled();
                        } else if (callRecord.getHandled()) {
                            handled = true;
                        } else {
                            handled = false;
                        }
                        if (callRecord.getDirection() == CallDirection.INCOMING) {
                            str7 = str5;
                        } else {
                            str7 = strDirectionLabel2;
                        }
                        if (handled) {
                            if (string.length() != 0) {
                                number = callRecord.getNumber();
                                if (number == null) {
                                    number = "";
                                }
                                if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                    if (obj != null) {
                                        number2 = callRecord.getNumber();
                                        if (number2 == null) {
                                            number2 = "";
                                        }
                                        str9 = number2;
                                        sb2 = new StringBuilder();
                                        it2 = it;
                                        length2 = str9.length();
                                        str8 = strDirectionLabel2;
                                        i12 = 0;
                                        while (i12 < length2) {
                                            int i17 = length2;
                                            cCharAt = str9.charAt(i12);
                                            if (Character.isDigit(cCharAt)) {
                                                sb2.append(cCharAt);
                                            }
                                            i12++;
                                            length2 = i17;
                                        }
                                        if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                        }
                                    } else {
                                        it2 = it;
                                        str8 = strDirectionLabel2;
                                    }
                                    if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                        if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                            transcript = callRecord.getTranscript();
                                            if (transcript instanceof Collection) {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                            summary = callRecord.getSummary();
                                            if (summary != null) {
                                                List listPlus5 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                                List<CallFollowUp> actions3 = summary.getActions();
                                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions3, 10));
                                                it5 = actions3.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList2.add(((CallFollowUp) it5.next()).getText());
                                                }
                                                listPlus2 = CollectionsKt.plus((Collection) listPlus5, (Iterable) arrayList2);
                                                if (listPlus2 instanceof Collection) {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            task = callRecord.getTask();
                                            if (task != null) {
                                                listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                                if (listPlus instanceof Collection) {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList.add(next);
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                                arrayList.add(next);
                            }
                            str4 = str13;
                            it = it2;
                            strDirectionLabel2 = str8;
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                        }
                        str4 = str13;
                        it = it2;
                        strDirectionLabel2 = str8;
                    }
                    str6 = str4;
                    z4 = true;
                    arrayListRememberedValue = arrayList;
                    composer2.updateRememberedValue(arrayListRememberedValue);
                } else {
                    str5 = strDirectionLabel;
                }
                obj = snapshotMutationPolicy2;
                arrayList = new ArrayList();
                it = history.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    callRecord = (CallRecord) next;
                    i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                    String str14 = str4;
                    if (i11 == 1) {
                        handled = true;
                    } else if (i11 != 2) {
                        if (i11 == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        handled = callRecord.getHandled();
                    } else if (callRecord.getHandled()) {
                        handled = true;
                    } else {
                        handled = false;
                    }
                    if (callRecord.getDirection() == CallDirection.INCOMING) {
                        str7 = str5;
                    } else {
                        str7 = strDirectionLabel2;
                    }
                    if (handled) {
                        if (string.length() != 0) {
                            number = callRecord.getNumber();
                            if (number == null) {
                                number = "";
                            }
                            if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                if (obj != null) {
                                    number2 = callRecord.getNumber();
                                    if (number2 == null) {
                                        number2 = "";
                                    }
                                    str9 = number2;
                                    sb2 = new StringBuilder();
                                    it2 = it;
                                    length2 = str9.length();
                                    str8 = strDirectionLabel2;
                                    i12 = 0;
                                    while (i12 < length2) {
                                        int i18 = length2;
                                        cCharAt = str9.charAt(i12);
                                        if (Character.isDigit(cCharAt)) {
                                            sb2.append(cCharAt);
                                        }
                                        i12++;
                                        length2 = i18;
                                    }
                                    if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                    }
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                    if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                        transcript = callRecord.getTranscript();
                                        if (transcript instanceof Collection) {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        }
                                        summary = callRecord.getSummary();
                                        if (summary != null) {
                                            List listPlus6 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                            List<CallFollowUp> actions4 = summary.getActions();
                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions4, 10));
                                            it5 = actions4.iterator();
                                            while (it5.hasNext()) {
                                                arrayList2.add(((CallFollowUp) it5.next()).getText());
                                            }
                                            listPlus2 = CollectionsKt.plus((Collection) listPlus6, (Iterable) arrayList2);
                                            if (listPlus2 instanceof Collection) {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        task = callRecord.getTask();
                                        if (task != null) {
                                            listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                            if (listPlus instanceof Collection) {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            } else {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                            }
                            arrayList.add(next);
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                            arrayList.add(next);
                        }
                        str4 = str14;
                        it = it2;
                        strDirectionLabel2 = str8;
                    } else {
                        it2 = it;
                        str8 = strDirectionLabel2;
                    }
                    str4 = str14;
                    it = it2;
                    strDirectionLabel2 = str8;
                }
                str6 = str4;
                z4 = true;
                arrayListRememberedValue = arrayList;
                composer2.updateRememberedValue(arrayListRememberedValue);
            } else {
                string = StringsKt.trim((CharSequence) CallHistorySection$lambda$6(r7)).toString();
                sb = new StringBuilder();
                length = string.length();
                while (i10 < length) {
                    cCharAt3 = string.charAt(i10);
                    if (Character.isDigit(cCharAt3)) {
                        sb.append(cCharAt3);
                    }
                }
                string2 = sb.toString();
                if (string2.length() > 0) {
                    i13 = 0;
                    while (true) {
                        if (i13 >= string.length()) {
                            str5 = strDirectionLabel;
                            obj = string2;
                            break;
                        }
                        cCharAt2 = string.charAt(i13);
                        if (Character.isDigit(cCharAt2)) {
                            str5 = strDirectionLabel;
                            if (StringsKt.contains$default((CharSequence) "+ ().-", cCharAt2, false, 2, (Object) snapshotMutationPolicy2)) {
                            }
                        } else {
                            str5 = strDirectionLabel;
                        }
                        i13++;
                        strDirectionLabel = str5;
                        string2 = string2;
                    }
                    arrayList = new ArrayList();
                    it = history.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        callRecord = (CallRecord) next;
                        i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                        String str15 = str4;
                        if (i11 == 1) {
                            handled = true;
                        } else if (i11 != 2) {
                            if (i11 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            handled = callRecord.getHandled();
                        } else if (callRecord.getHandled()) {
                            handled = true;
                        } else {
                            handled = false;
                        }
                        if (callRecord.getDirection() == CallDirection.INCOMING) {
                            str7 = str5;
                        } else {
                            str7 = strDirectionLabel2;
                        }
                        if (handled) {
                            if (string.length() != 0) {
                                number = callRecord.getNumber();
                                if (number == null) {
                                    number = "";
                                }
                                if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                    if (obj != null) {
                                        number2 = callRecord.getNumber();
                                        if (number2 == null) {
                                            number2 = "";
                                        }
                                        str9 = number2;
                                        sb2 = new StringBuilder();
                                        it2 = it;
                                        length2 = str9.length();
                                        str8 = strDirectionLabel2;
                                        i12 = 0;
                                        while (i12 < length2) {
                                            int i19 = length2;
                                            cCharAt = str9.charAt(i12);
                                            if (Character.isDigit(cCharAt)) {
                                                sb2.append(cCharAt);
                                            }
                                            i12++;
                                            length2 = i19;
                                        }
                                        if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                        }
                                    } else {
                                        it2 = it;
                                        str8 = strDirectionLabel2;
                                    }
                                    if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                        if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                            transcript = callRecord.getTranscript();
                                            if (transcript instanceof Collection) {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                            summary = callRecord.getSummary();
                                            if (summary != null) {
                                                List listPlus7 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                                List<CallFollowUp> actions5 = summary.getActions();
                                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions5, 10));
                                                it5 = actions5.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList2.add(((CallFollowUp) it5.next()).getText());
                                                }
                                                listPlus2 = CollectionsKt.plus((Collection) listPlus7, (Iterable) arrayList2);
                                                if (listPlus2 instanceof Collection) {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            task = callRecord.getTask();
                                            if (task != null) {
                                                listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                                if (listPlus instanceof Collection) {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList.add(next);
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                                arrayList.add(next);
                            }
                            str4 = str15;
                            it = it2;
                            strDirectionLabel2 = str8;
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                        }
                        str4 = str15;
                        it = it2;
                        strDirectionLabel2 = str8;
                    }
                    str6 = str4;
                    z4 = true;
                    arrayListRememberedValue = arrayList;
                    composer2.updateRememberedValue(arrayListRememberedValue);
                } else {
                    str5 = strDirectionLabel;
                }
                obj = snapshotMutationPolicy2;
                arrayList = new ArrayList();
                it = history.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    callRecord = (CallRecord) next;
                    i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                    String str16 = str4;
                    if (i11 == 1) {
                        handled = true;
                    } else if (i11 != 2) {
                        if (i11 == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        handled = callRecord.getHandled();
                    } else if (callRecord.getHandled()) {
                        handled = true;
                    } else {
                        handled = false;
                    }
                    if (callRecord.getDirection() == CallDirection.INCOMING) {
                        str7 = str5;
                    } else {
                        str7 = strDirectionLabel2;
                    }
                    if (handled) {
                        if (string.length() != 0) {
                            number = callRecord.getNumber();
                            if (number == null) {
                                number = "";
                            }
                            if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                if (obj != null) {
                                    number2 = callRecord.getNumber();
                                    if (number2 == null) {
                                        number2 = "";
                                    }
                                    str9 = number2;
                                    sb2 = new StringBuilder();
                                    it2 = it;
                                    length2 = str9.length();
                                    str8 = strDirectionLabel2;
                                    i12 = 0;
                                    while (i12 < length2) {
                                        int i110 = length2;
                                        cCharAt = str9.charAt(i12);
                                        if (Character.isDigit(cCharAt)) {
                                            sb2.append(cCharAt);
                                        }
                                        i12++;
                                        length2 = i110;
                                    }
                                    if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                    }
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                    if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                        transcript = callRecord.getTranscript();
                                        if (transcript instanceof Collection) {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        }
                                        summary = callRecord.getSummary();
                                        if (summary != null) {
                                            List listPlus8 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                            List<CallFollowUp> actions6 = summary.getActions();
                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions6, 10));
                                            it5 = actions6.iterator();
                                            while (it5.hasNext()) {
                                                arrayList2.add(((CallFollowUp) it5.next()).getText());
                                            }
                                            listPlus2 = CollectionsKt.plus((Collection) listPlus8, (Iterable) arrayList2);
                                            if (listPlus2 instanceof Collection) {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        task = callRecord.getTask();
                                        if (task != null) {
                                            listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                            if (listPlus instanceof Collection) {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            } else {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                            }
                            arrayList.add(next);
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                            arrayList.add(next);
                        }
                        str4 = str16;
                        it = it2;
                        strDirectionLabel2 = str8;
                    } else {
                        it2 = it;
                        str8 = strDirectionLabel2;
                    }
                    str4 = str16;
                    it = it2;
                    strDirectionLabel2 = str8;
                }
                str6 = str4;
                z4 = true;
                arrayListRememberedValue = arrayList;
                composer2.updateRememberedValue(arrayListRememberedValue);
            }
            list = (List) arrayListRememberedValue;
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-1122752798);
            if (z) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_history_write_failed, composer2, 0), null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError(), composer2, 0, 2);
            }
            composer2.endReplaceGroup();
            callActionResultCallHistorySection$lambda$28 = CallHistorySection$lambda$28(mutableState7);
            composer2.startReplaceGroup(-1122747427);
            if (callActionResultCallHistorySection$lambda$28 != null) {
                String message2 = callActionResultCallHistorySection$lambda$28.getMessage();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                composer2.startReplaceGroup(1849434622);
                objRememberedValue14 = composer2.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return CallHistorySectionKt.CallHistorySection$lambda$44$lambda$43$lambda$42((SemanticsPropertyReceiver) obj4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue14);
                }
                composer2.endReplaceGroup();
                Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(companion2, false, (Function1) objRememberedValue14, z4, null);
                if (callActionResultCallHistorySection$lambda$28.getOk()) {
                    composer2.startReplaceGroup(-1698479763);
                    error = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                } else {
                    composer2.startReplaceGroup(-1698478610);
                    error = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError();
                }
                composer2.endReplaceGroup();
                RowsKt.m9157FooterNoteFNF3uiM(message2, modifierSemantics$default2, error, composer2, 0, 0);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (history.isEmpty()) {
                composer2.startReplaceGroup(-445198747);
                SurfacesKt.GroupCard(null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$2107018758$app_release(), composer2, 48, z4);
                composer2.endReplaceGroup();
                composer3 = composer2;
                r7 = z4;
                obj2 = null;
            } else {
                composer2.startReplaceGroup(-445010670);
                String strCallHistorySection$lambda$9 = CallHistorySection$lambda$6(r7);
                composer2.startReplaceGroup(-1633490746);
                zChanged2 = composer2.changed(mutableState2) | composer2.changed(mutableState3);
                objRememberedValue10 = composer2.rememberedValue();
                if (zChanged2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return CallHistorySectionKt.CallHistorySection$lambda$46$lambda$45(mutableState2, mutableState3, (String) obj4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return CallHistorySectionKt.CallHistorySection$lambda$46$lambda$45(mutableState2, mutableState3, (String) obj4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                PagePartsKt.SearchField(strCallHistorySection$lambda$9, (Function1) objRememberedValue10, StringResources_androidKt.stringResource(R.string.calls_history_search, composer2, 0), TestTagKt.testTag(Modifier.INSTANCE, "call-history-search"), null, composer2, 3072, 16);
                FlowLayoutKt.FlowRow(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, z4, null), 0.0f, Dp.m6302constructorimpl(12), z4, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8)), null, 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1250671029, z4, new AnonymousClass4(mutableState, mutableState3), composer2, 54), composer2, 1572918, 60);
                if (list.isEmpty()) {
                    composer2.startReplaceGroup(-444438503);
                    obj2 = null;
                    SurfacesKt.GroupCard(null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$1988955874$app_release(), composer2, 48, z4);
                    composer2.endReplaceGroup();
                    composer3 = composer2;
                    z5 = z4;
                } else {
                    obj2 = null;
                    composer2.startReplaceGroup(-1122709728);
                    composer3 = composer2;
                    boolean z8 = z4;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2029344583, z8, new AnonymousClass5(list, mutableState3, function6, function5, mutableState4, coroutineScope, strStringResource, strStringResource6, strStringResource7, onMark, mutableState5, strStringResource3, onRetrySummary, mutableState6, mutableState7), composer3, 54), composer3, 48, z8 ? 1 : 0);
                    composer3.endReplaceGroup();
                    z5 = z8;
                }
                composer3.endReplaceGroup();
                r7 = z5;
            }
            composer3.startReplaceGroup(-1122659688);
            if (history.isEmpty()) {
                boolean z9 = !CallHistorySection$lambda$25(mutableState6);
                Modifier modifierTestTag2 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r7, obj2), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null), "call-history-clear");
                composer3.startReplaceGroup(5004770);
                mutableState8 = r60;
                zChanged3 = composer3.changed(mutableState8);
                objRememberedValue11 = composer3.rememberedValue();
                if (zChanged3) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                }
                composer3.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue11, modifierTestTag2, z9, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6962getLambda$321926789$app_release(), composer3, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            } else {
                boolean z10 = !CallHistorySection$lambda$25(mutableState6);
                Modifier modifierTestTag3 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r7, obj2), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null), "call-history-clear");
                composer3.startReplaceGroup(5004770);
                mutableState8 = r60;
                zChanged3 = composer3.changed(mutableState8);
                objRememberedValue11 = composer3.rememberedValue();
                if (zChanged3) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                }
                composer3.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue11, modifierTestTag3, z10, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6962getLambda$321926789$app_release(), composer3, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            }
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(-1122647413);
            if (CallHistorySection$lambda$22(mutableState8)) {
                composer3.startReplaceGroup(5004770);
                zChanged5 = composer3.changed(mutableState8);
                objRememberedValue13 = composer3.rememberedValue();
                if (zChanged5) {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$50$lambda$49(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue13);
                } else {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$50$lambda$49(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue13);
                }
                composer3.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue13, ComposableLambdaKt.rememberComposableLambda(-1684938049, r7, new AnonymousClass8(mutableState8, coroutineScope, strStringResource, strStringResource4, strStringResource2, onClear, mutableState6, mutableState7), composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1346434879, r7, new AnonymousClass9(mutableState8), composer3, 54), null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6960getLambda$1007931709$app_release(), ComposableSingletons$CallHistorySectionKt.INSTANCE.m6963getLambda$838680124$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772592, 0, 16276);
            }
            composer3.endReplaceGroup();
            while (r1.hasNext()) {
                if (Intrinsics.areEqual(((CallRecord) obj3).getId(), CallHistorySection$lambda$18(mutableState5))) {
                    obj2 = obj3;
                    break;
                }
            }
            callRecord2 = (CallRecord) obj2;
            if (callRecord2 != null) {
                composer3.startReplaceGroup(5004770);
                zChanged4 = composer3.changed(mutableState5);
                objRememberedValue12 = composer3.rememberedValue();
                if (zChanged4) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$53$lambda$52(mutableState5);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$53$lambda$52(mutableState5);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue12);
                }
                composer3.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue12, ComposableLambdaKt.rememberComposableLambda(-2118901730, r7, new AnonymousClass11(mutableState5, coroutineScope, strStringResource, strStringResource5, onDelete, callRecord2, mutableState6, mutableState7), composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1780398560, r7, new AnonymousClass12(mutableState5), composer3, 54), null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6961getLambda$1441895390$app_release(), ComposableLambdaKt.rememberComposableLambda(-1272643805, r7, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt.CallHistorySection.13
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i111) {
                        if ((i111 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1272643805, i111, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:214)");
                        }
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composer4.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Locale locale = ((Context) objConsume).getResources().getConfiguration().getLocales().get(0);
                        composer4.startReplaceGroup(5004770);
                        boolean zChanged6 = composer4.changed(locale);
                        Object objRememberedValue15 = composer4.rememberedValue();
                        if (zChanged6 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = DateFormat.getDateTimeInstance(3, 3, locale);
                            composer4.updateRememberedValue(objRememberedValue15);
                        }
                        DateFormat dateFormat = (DateFormat) objRememberedValue15;
                        composer4.endReplaceGroup();
                        long startedAtMs = callRecord2.getStartedAtMs();
                        composer4.startReplaceGroup(-1633490746);
                        boolean zChanged7 = composer4.changed(startedAtMs) | composer4.changed(dateFormat);
                        CallRecord callRecord3 = callRecord2;
                        Object objRememberedValue16 = composer4.rememberedValue();
                        if (zChanged7 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue16 = dateFormat.format(new Date(callRecord3.getStartedAtMs()));
                            composer4.updateRememberedValue(objRememberedValue16);
                        }
                        String str17 = (String) objRememberedValue16;
                        composer4.endReplaceGroup();
                        String number3 = callRecord2.getNumber();
                        String strStringResource8 = number3 != null ? "\u2066" + number3 + "\u2069" : null;
                        composer4.startReplaceGroup(1054994110);
                        if (strStringResource8 == null) {
                            strStringResource8 = StringResources_androidKt.stringResource(R.string.calls_unknown_number, composer4, 0);
                        }
                        composer4.endReplaceGroup();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer4, 6);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, companion3);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer4);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(strStringResource8 + " · " + str17, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodyMedium(), composer4, 0, 0, 65534);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_history_delete_confirm, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772592, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str10 = str6;
        } else {
            if (i14 != 0) {
                str2 = null;
            } else {
                str2 = str;
            }
            if (i4 != 0) {
                function5 = null;
            } else {
                function5 = function4;
            }
            if (i6 != 0) {
                function6 = null;
            } else {
                function6 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1022294091, i3, -1, "com.wangzan101.mika.calls.ui.CallHistorySection (CallHistorySection.kt:54)");
            }
            Object[] objArr13 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$1$lambda$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            i8 = i3;
            str3 = str2;
            mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr13, (Saver) null, (String) null, (Function0) objRememberedValue, composerStartRestartGroup, 3072, 6);
            Object[] objArr14 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$5$lambda$4();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr14, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr15 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$9$lambda$8();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr15, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            Object[] objArr16 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$13$lambda$12();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr16, (Saver) null, (String) null, (Function0) objRememberedValue4, composerStartRestartGroup, 3072, 6);
            Object[] objArr17 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$17$lambda$16();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            composerStartRestartGroup.endReplaceGroup();
            mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr17, (Saver) null, (String) null, (Function0) objRememberedValue5, composerStartRestartGroup, 3072, 6);
            Object[] objArr18 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistorySection$lambda$21$lambda$20();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState11 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr18, (Saver) null, (String) null, (Function0) objRememberedValue6, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                snapshotMutationPolicy = null;
                i9 = 2;
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                z2 = false;
                snapshotMutationPolicy = null;
                i9 = 2;
            }
            mutableState6 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i9, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue9 = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue9).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            if ((i8 & 3670016) == 1048576) {
                z3 = true;
            } else {
                z3 = z2;
            }
            zChangedInstance = z3 | composerStartRestartGroup.changedInstance(history) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4);
            callHistorySectionKt$CallHistorySection$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                composer2 = composerStartRestartGroup;
                snapshotMutationPolicy2 = snapshotMutationPolicy;
                callHistorySectionKt$CallHistorySection$1$1RememberedValue = new CallHistorySectionKt$CallHistorySection$1$1(str3, history, mutableState, mutableState2, mutableState3, mutableState4, null);
                composer2.updateRememberedValue(callHistorySectionKt$CallHistorySection$1$1RememberedValue);
            } else {
                composer2 = composerStartRestartGroup;
                snapshotMutationPolicy2 = snapshotMutationPolicy;
                callHistorySectionKt$CallHistorySection$1$1RememberedValue = new CallHistorySectionKt$CallHistorySection$1$1(str3, history, mutableState, mutableState2, mutableState3, mutableState4, null);
                composer2.updateRememberedValue(callHistorySectionKt$CallHistorySection$1$1RememberedValue);
            }
            composer2.endReplaceGroup();
            str4 = str3;
            EffectsKt.LaunchedEffect(str4, history, (Function2) callHistorySectionKt$CallHistorySection$1$1RememberedValue, composer2, ((i8 >> 18) & 14) | ((i8 << 3) & 112));
            strStringResource = StringResources_androidKt.stringResource(R.string.calls_action_failed, composer2, 0);
            strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_history_clear_failed, composer2, 0);
            strStringResource3 = StringResources_androidKt.stringResource(R.string.calls_summary_failed, composer2, 0);
            strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_history_cleared, composer2, 0);
            strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_history_deleted, composer2, 0);
            strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_history_done, composer2, 0);
            strStringResource7 = StringResources_androidKt.stringResource(R.string.calls_history_open, composer2, 0);
            strDirectionLabel = CallSettingsScreenKt.directionLabel(CallDirection.INCOMING, composer2, 6);
            strDirectionLabel2 = CallSettingsScreenKt.directionLabel(CallDirection.OUTGOING, composer2, 6);
            HistoryFilter historyFilterCallHistorySection$lambda$4 = CallHistorySection$lambda$2(r5);
            String strCallHistorySection$lambda$10 = CallHistorySection$lambda$6(r7);
            composer2.startReplaceGroup(-1224400529);
            zChanged = composer2.changed(historyFilterCallHistorySection$lambda$4.ordinal()) | composer2.changed(history) | composer2.changed(strCallHistorySection$lambda$10) | composer2.changed(strDirectionLabel) | composer2.changed(strDirectionLabel2);
            arrayListRememberedValue = composer2.rememberedValue();
            if (zChanged) {
                string = StringsKt.trim((CharSequence) CallHistorySection$lambda$6(r7)).toString();
                sb = new StringBuilder();
                length = string.length();
                while (i10 < length) {
                    cCharAt3 = string.charAt(i10);
                    if (Character.isDigit(cCharAt3)) {
                        sb.append(cCharAt3);
                    }
                }
                string2 = sb.toString();
                if (string2.length() > 0) {
                    i13 = 0;
                    while (true) {
                        if (i13 >= string.length()) {
                            str5 = strDirectionLabel;
                            obj = string2;
                            break;
                        }
                        cCharAt2 = string.charAt(i13);
                        if (Character.isDigit(cCharAt2)) {
                            str5 = strDirectionLabel;
                            if (StringsKt.contains$default((CharSequence) "+ ().-", cCharAt2, false, 2, (Object) snapshotMutationPolicy2)) {
                            }
                        } else {
                            str5 = strDirectionLabel;
                        }
                        i13++;
                        strDirectionLabel = str5;
                        string2 = string2;
                    }
                    arrayList = new ArrayList();
                    it = history.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        callRecord = (CallRecord) next;
                        i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                        String str17 = str4;
                        if (i11 == 1) {
                            handled = true;
                        } else if (i11 != 2) {
                            if (i11 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            handled = callRecord.getHandled();
                        } else if (callRecord.getHandled()) {
                            handled = true;
                        } else {
                            handled = false;
                        }
                        if (callRecord.getDirection() == CallDirection.INCOMING) {
                            str7 = str5;
                        } else {
                            str7 = strDirectionLabel2;
                        }
                        if (handled) {
                            if (string.length() != 0) {
                                number = callRecord.getNumber();
                                if (number == null) {
                                    number = "";
                                }
                                if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                    if (obj != null) {
                                        number2 = callRecord.getNumber();
                                        if (number2 == null) {
                                            number2 = "";
                                        }
                                        str9 = number2;
                                        sb2 = new StringBuilder();
                                        it2 = it;
                                        length2 = str9.length();
                                        str8 = strDirectionLabel2;
                                        i12 = 0;
                                        while (i12 < length2) {
                                            int i111 = length2;
                                            cCharAt = str9.charAt(i12);
                                            if (Character.isDigit(cCharAt)) {
                                                sb2.append(cCharAt);
                                            }
                                            i12++;
                                            length2 = i111;
                                        }
                                        if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                        }
                                    } else {
                                        it2 = it;
                                        str8 = strDirectionLabel2;
                                    }
                                    if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                        if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                            transcript = callRecord.getTranscript();
                                            if (transcript instanceof Collection) {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                            summary = callRecord.getSummary();
                                            if (summary != null) {
                                                List listPlus9 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                                List<CallFollowUp> actions7 = summary.getActions();
                                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions7, 10));
                                                it5 = actions7.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList2.add(((CallFollowUp) it5.next()).getText());
                                                }
                                                listPlus2 = CollectionsKt.plus((Collection) listPlus9, (Iterable) arrayList2);
                                                if (listPlus2 instanceof Collection) {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            task = callRecord.getTask();
                                            if (task != null) {
                                                listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                                if (listPlus instanceof Collection) {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList.add(next);
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                                arrayList.add(next);
                            }
                            str4 = str17;
                            it = it2;
                            strDirectionLabel2 = str8;
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                        }
                        str4 = str17;
                        it = it2;
                        strDirectionLabel2 = str8;
                    }
                    str6 = str4;
                    z4 = true;
                    arrayListRememberedValue = arrayList;
                    composer2.updateRememberedValue(arrayListRememberedValue);
                } else {
                    str5 = strDirectionLabel;
                }
                obj = snapshotMutationPolicy2;
                arrayList = new ArrayList();
                it = history.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    callRecord = (CallRecord) next;
                    i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                    String str18 = str4;
                    if (i11 == 1) {
                        handled = true;
                    } else if (i11 != 2) {
                        if (i11 == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        handled = callRecord.getHandled();
                    } else if (callRecord.getHandled()) {
                        handled = true;
                    } else {
                        handled = false;
                    }
                    if (callRecord.getDirection() == CallDirection.INCOMING) {
                        str7 = str5;
                    } else {
                        str7 = strDirectionLabel2;
                    }
                    if (handled) {
                        if (string.length() != 0) {
                            number = callRecord.getNumber();
                            if (number == null) {
                                number = "";
                            }
                            if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                if (obj != null) {
                                    number2 = callRecord.getNumber();
                                    if (number2 == null) {
                                        number2 = "";
                                    }
                                    str9 = number2;
                                    sb2 = new StringBuilder();
                                    it2 = it;
                                    length2 = str9.length();
                                    str8 = strDirectionLabel2;
                                    i12 = 0;
                                    while (i12 < length2) {
                                        int i112 = length2;
                                        cCharAt = str9.charAt(i12);
                                        if (Character.isDigit(cCharAt)) {
                                            sb2.append(cCharAt);
                                        }
                                        i12++;
                                        length2 = i112;
                                    }
                                    if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                    }
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                    if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                        transcript = callRecord.getTranscript();
                                        if (transcript instanceof Collection) {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        }
                                        summary = callRecord.getSummary();
                                        if (summary != null) {
                                            List listPlus10 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                            List<CallFollowUp> actions8 = summary.getActions();
                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions8, 10));
                                            it5 = actions8.iterator();
                                            while (it5.hasNext()) {
                                                arrayList2.add(((CallFollowUp) it5.next()).getText());
                                            }
                                            listPlus2 = CollectionsKt.plus((Collection) listPlus10, (Iterable) arrayList2);
                                            if (listPlus2 instanceof Collection) {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        task = callRecord.getTask();
                                        if (task != null) {
                                            listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                            if (listPlus instanceof Collection) {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            } else {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                            }
                            arrayList.add(next);
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                            arrayList.add(next);
                        }
                        str4 = str18;
                        it = it2;
                        strDirectionLabel2 = str8;
                    } else {
                        it2 = it;
                        str8 = strDirectionLabel2;
                    }
                    str4 = str18;
                    it = it2;
                    strDirectionLabel2 = str8;
                }
                str6 = str4;
                z4 = true;
                arrayListRememberedValue = arrayList;
                composer2.updateRememberedValue(arrayListRememberedValue);
            } else {
                string = StringsKt.trim((CharSequence) CallHistorySection$lambda$6(r7)).toString();
                sb = new StringBuilder();
                length = string.length();
                while (i10 < length) {
                    cCharAt3 = string.charAt(i10);
                    if (Character.isDigit(cCharAt3)) {
                        sb.append(cCharAt3);
                    }
                }
                string2 = sb.toString();
                if (string2.length() > 0) {
                    i13 = 0;
                    while (true) {
                        if (i13 >= string.length()) {
                            str5 = strDirectionLabel;
                            obj = string2;
                            break;
                        }
                        cCharAt2 = string.charAt(i13);
                        if (Character.isDigit(cCharAt2)) {
                            str5 = strDirectionLabel;
                            if (StringsKt.contains$default((CharSequence) "+ ().-", cCharAt2, false, 2, (Object) snapshotMutationPolicy2)) {
                            }
                        } else {
                            str5 = strDirectionLabel;
                        }
                        i13++;
                        strDirectionLabel = str5;
                        string2 = string2;
                    }
                    arrayList = new ArrayList();
                    it = history.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        callRecord = (CallRecord) next;
                        i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                        String str19 = str4;
                        if (i11 == 1) {
                            handled = true;
                        } else if (i11 != 2) {
                            if (i11 == 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            handled = callRecord.getHandled();
                        } else if (callRecord.getHandled()) {
                            handled = true;
                        } else {
                            handled = false;
                        }
                        if (callRecord.getDirection() == CallDirection.INCOMING) {
                            str7 = str5;
                        } else {
                            str7 = strDirectionLabel2;
                        }
                        if (handled) {
                            if (string.length() != 0) {
                                number = callRecord.getNumber();
                                if (number == null) {
                                    number = "";
                                }
                                if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                    if (obj != null) {
                                        number2 = callRecord.getNumber();
                                        if (number2 == null) {
                                            number2 = "";
                                        }
                                        str9 = number2;
                                        sb2 = new StringBuilder();
                                        it2 = it;
                                        length2 = str9.length();
                                        str8 = strDirectionLabel2;
                                        i12 = 0;
                                        while (i12 < length2) {
                                            int i113 = length2;
                                            cCharAt = str9.charAt(i12);
                                            if (Character.isDigit(cCharAt)) {
                                                sb2.append(cCharAt);
                                            }
                                            i12++;
                                            length2 = i113;
                                        }
                                        if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                        }
                                    } else {
                                        it2 = it;
                                        str8 = strDirectionLabel2;
                                    }
                                    if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                        if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                            transcript = callRecord.getTranscript();
                                            if (transcript instanceof Collection) {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it3 = transcript.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                            summary = callRecord.getSummary();
                                            if (summary != null) {
                                                List listPlus11 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                                List<CallFollowUp> actions9 = summary.getActions();
                                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions9, 10));
                                                it5 = actions9.iterator();
                                                while (it5.hasNext()) {
                                                    arrayList2.add(((CallFollowUp) it5.next()).getText());
                                                }
                                                listPlus2 = CollectionsKt.plus((Collection) listPlus11, (Iterable) arrayList2);
                                                if (listPlus2 instanceof Collection) {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it6 = listPlus2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            task = callRecord.getTask();
                                            if (task != null) {
                                                listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                                if (listPlus instanceof Collection) {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    it4 = listPlus.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList.add(next);
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                                arrayList.add(next);
                            }
                            str4 = str19;
                            it = it2;
                            strDirectionLabel2 = str8;
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                        }
                        str4 = str19;
                        it = it2;
                        strDirectionLabel2 = str8;
                    }
                    str6 = str4;
                    z4 = true;
                    arrayListRememberedValue = arrayList;
                    composer2.updateRememberedValue(arrayListRememberedValue);
                } else {
                    str5 = strDirectionLabel;
                }
                obj = snapshotMutationPolicy2;
                arrayList = new ArrayList();
                it = history.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    callRecord = (CallRecord) next;
                    i11 = WhenMappings.$EnumSwitchMapping$0[CallHistorySection$lambda$2(r5).ordinal()];
                    String str110 = str4;
                    if (i11 == 1) {
                        handled = true;
                    } else if (i11 != 2) {
                        if (i11 == 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        handled = callRecord.getHandled();
                    } else if (callRecord.getHandled()) {
                        handled = true;
                    } else {
                        handled = false;
                    }
                    if (callRecord.getDirection() == CallDirection.INCOMING) {
                        str7 = str5;
                    } else {
                        str7 = strDirectionLabel2;
                    }
                    if (handled) {
                        if (string.length() != 0) {
                            number = callRecord.getNumber();
                            if (number == null) {
                                number = "";
                            }
                            if (StringsKt.contains((CharSequence) number, (CharSequence) string, true)) {
                                if (obj != null) {
                                    number2 = callRecord.getNumber();
                                    if (number2 == null) {
                                        number2 = "";
                                    }
                                    str9 = number2;
                                    sb2 = new StringBuilder();
                                    it2 = it;
                                    length2 = str9.length();
                                    str8 = strDirectionLabel2;
                                    i12 = 0;
                                    while (i12 < length2) {
                                        int i114 = length2;
                                        cCharAt = str9.charAt(i12);
                                        if (Character.isDigit(cCharAt)) {
                                            sb2.append(cCharAt);
                                        }
                                        i12++;
                                        length2 = i114;
                                    }
                                    if (!StringsKt.contains$default((CharSequence) sb2.toString(), (CharSequence) obj, false, 2, (Object) null)) {
                                    }
                                } else {
                                    it2 = it;
                                    str8 = strDirectionLabel2;
                                }
                                if (StringsKt.contains((CharSequence) str7, (CharSequence) string, true)) {
                                    if (!StringsKt.contains((CharSequence) callRecord.getResult(), (CharSequence) string, true)) {
                                        transcript = callRecord.getTranscript();
                                        if (transcript instanceof Collection) {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = transcript.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains((CharSequence) ((CallTranscriptLine) it3.next()).getText(), (CharSequence) string, true)) {
                                                    }
                                                }
                                            }
                                        }
                                        summary = callRecord.getSummary();
                                        if (summary != null) {
                                            List listPlus12 = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull((Object[]) new String[]{summary.getPurpose(), summary.getConclusion(), summary.getFollowUpDraft()}), (Iterable) summary.getHighlights()), (Iterable) summary.getUncertainties());
                                            List<CallFollowUp> actions10 = summary.getActions();
                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions10, 10));
                                            it5 = actions10.iterator();
                                            while (it5.hasNext()) {
                                                arrayList2.add(((CallFollowUp) it5.next()).getText());
                                            }
                                            listPlus2 = CollectionsKt.plus((Collection) listPlus12, (Iterable) arrayList2);
                                            if (listPlus2 instanceof Collection) {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it6 = listPlus2.iterator();
                                                while (true) {
                                                    if (it6.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it6.next(), (CharSequence) string, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        task = callRecord.getTask();
                                        if (task != null) {
                                            listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{task.getGoal(), task.getContext(), task.getConstraints()}), (Iterable) task.getQuestions());
                                            if (listPlus instanceof Collection) {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            } else {
                                                it4 = listPlus.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (StringsKt.contains((CharSequence) it4.next(), (CharSequence) string, true)) {
                                                            arrayList.add(next);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayList.add(next);
                            } else {
                                it2 = it;
                                str8 = strDirectionLabel2;
                            }
                            arrayList.add(next);
                        } else {
                            it2 = it;
                            str8 = strDirectionLabel2;
                            arrayList.add(next);
                        }
                        str4 = str110;
                        it = it2;
                        strDirectionLabel2 = str8;
                    } else {
                        it2 = it;
                        str8 = strDirectionLabel2;
                    }
                    str4 = str110;
                    it = it2;
                    strDirectionLabel2 = str8;
                }
                str6 = str4;
                z4 = true;
                arrayListRememberedValue = arrayList;
                composer2.updateRememberedValue(arrayListRememberedValue);
            }
            list = (List) arrayListRememberedValue;
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-1122752798);
            if (z) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_history_write_failed, composer2, 0), null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError(), composer2, 0, 2);
            }
            composer2.endReplaceGroup();
            callActionResultCallHistorySection$lambda$28 = CallHistorySection$lambda$28(mutableState7);
            composer2.startReplaceGroup(-1122747427);
            if (callActionResultCallHistorySection$lambda$28 != null) {
                String message3 = callActionResultCallHistorySection$lambda$28.getMessage();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                composer2.startReplaceGroup(1849434622);
                objRememberedValue14 = composer2.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return CallHistorySectionKt.CallHistorySection$lambda$44$lambda$43$lambda$42((SemanticsPropertyReceiver) obj4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue14);
                }
                composer2.endReplaceGroup();
                Modifier modifierSemantics$default3 = SemanticsModifierKt.semantics$default(companion3, false, (Function1) objRememberedValue14, z4, null);
                if (callActionResultCallHistorySection$lambda$28.getOk()) {
                    composer2.startReplaceGroup(-1698479763);
                    error = MikaTheme.INSTANCE.getColors(composer2, 6).getInk3();
                } else {
                    composer2.startReplaceGroup(-1698478610);
                    error = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError();
                }
                composer2.endReplaceGroup();
                RowsKt.m9157FooterNoteFNF3uiM(message3, modifierSemantics$default3, error, composer2, 0, 0);
                Unit unit5 = Unit.INSTANCE;
                Unit unit6 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            if (history.isEmpty()) {
                composer2.startReplaceGroup(-445198747);
                SurfacesKt.GroupCard(null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$2107018758$app_release(), composer2, 48, z4);
                composer2.endReplaceGroup();
                composer3 = composer2;
                r7 = z4;
                obj2 = null;
            } else {
                composer2.startReplaceGroup(-445010670);
                String strCallHistorySection$lambda$11 = CallHistorySection$lambda$6(r7);
                composer2.startReplaceGroup(-1633490746);
                zChanged2 = composer2.changed(mutableState2) | composer2.changed(mutableState3);
                objRememberedValue10 = composer2.rememberedValue();
                if (zChanged2) {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return CallHistorySectionKt.CallHistorySection$lambda$46$lambda$45(mutableState2, mutableState3, (String) obj4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return CallHistorySectionKt.CallHistorySection$lambda$46$lambda$45(mutableState2, mutableState3, (String) obj4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                PagePartsKt.SearchField(strCallHistorySection$lambda$11, (Function1) objRememberedValue10, StringResources_androidKt.stringResource(R.string.calls_history_search, composer2, 0), TestTagKt.testTag(Modifier.INSTANCE, "call-history-search"), null, composer2, 3072, 16);
                FlowLayoutKt.FlowRow(PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, z4, null), 0.0f, Dp.m6302constructorimpl(12), z4, null), Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8)), null, 0, 0, null, ComposableLambdaKt.rememberComposableLambda(-1250671029, z4, new AnonymousClass4(mutableState, mutableState3), composer2, 54), composer2, 1572918, 60);
                if (list.isEmpty()) {
                    composer2.startReplaceGroup(-444438503);
                    obj2 = null;
                    SurfacesKt.GroupCard(null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$1988955874$app_release(), composer2, 48, z4);
                    composer2.endReplaceGroup();
                    composer3 = composer2;
                    z5 = z4;
                } else {
                    obj2 = null;
                    composer2.startReplaceGroup(-1122709728);
                    composer3 = composer2;
                    boolean z11 = z4;
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2029344583, z11, new AnonymousClass5(list, mutableState3, function6, function5, mutableState4, coroutineScope, strStringResource, strStringResource6, strStringResource7, onMark, mutableState5, strStringResource3, onRetrySummary, mutableState6, mutableState7), composer3, 54), composer3, 48, z11 ? 1 : 0);
                    composer3.endReplaceGroup();
                    z5 = z11;
                }
                composer3.endReplaceGroup();
                r7 = z5;
            }
            composer3.startReplaceGroup(-1122659688);
            if (history.isEmpty()) {
                boolean z12 = !CallHistorySection$lambda$25(mutableState6);
                Modifier modifierTestTag4 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r7, obj2), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null), "call-history-clear");
                composer3.startReplaceGroup(5004770);
                mutableState8 = r60;
                zChanged3 = composer3.changed(mutableState8);
                objRememberedValue11 = composer3.rememberedValue();
                if (zChanged3) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                }
                composer3.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue11, modifierTestTag4, z12, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6962getLambda$321926789$app_release(), composer3, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            } else {
                boolean z13 = !CallHistorySection$lambda$25(mutableState6);
                Modifier modifierTestTag5 = TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r7, obj2), 0.0f, Dp.m6302constructorimpl(16), 0.0f, 0.0f, 13, null), "call-history-clear");
                composer3.startReplaceGroup(5004770);
                mutableState8 = r60;
                zChanged3 = composer3.changed(mutableState8);
                objRememberedValue11 = composer3.rememberedValue();
                if (zChanged3) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$48$lambda$47(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                }
                composer3.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue11, modifierTestTag5, z13, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6962getLambda$321926789$app_release(), composer3, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            }
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(-1122647413);
            if (CallHistorySection$lambda$22(mutableState8)) {
                composer3.startReplaceGroup(5004770);
                zChanged5 = composer3.changed(mutableState8);
                objRememberedValue13 = composer3.rememberedValue();
                if (zChanged5) {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$50$lambda$49(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue13);
                } else {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$50$lambda$49(mutableState8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue13);
                }
                composer3.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue13, ComposableLambdaKt.rememberComposableLambda(-1684938049, r7, new AnonymousClass8(mutableState8, coroutineScope, strStringResource, strStringResource4, strStringResource2, onClear, mutableState6, mutableState7), composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1346434879, r7, new AnonymousClass9(mutableState8), composer3, 54), null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6960getLambda$1007931709$app_release(), ComposableSingletons$CallHistorySectionKt.INSTANCE.m6963getLambda$838680124$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772592, 0, 16276);
            }
            composer3.endReplaceGroup();
            while (r1.hasNext()) {
                if (Intrinsics.areEqual(((CallRecord) obj3).getId(), CallHistorySection$lambda$18(mutableState5))) {
                    obj2 = obj3;
                    break;
                }
            }
            callRecord2 = (CallRecord) obj2;
            if (callRecord2 != null) {
                composer3.startReplaceGroup(5004770);
                zChanged4 = composer3.changed(mutableState5);
                objRememberedValue12 = composer3.rememberedValue();
                if (zChanged4) {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$53$lambda$52(mutableState5);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue12);
                } else {
                    objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistorySection$lambda$53$lambda$52(mutableState5);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue12);
                }
                composer3.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue12, ComposableLambdaKt.rememberComposableLambda(-2118901730, r7, new AnonymousClass11(mutableState5, coroutineScope, strStringResource, strStringResource5, onDelete, callRecord2, mutableState6, mutableState7), composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-1780398560, r7, new AnonymousClass12(mutableState5), composer3, 54), null, ComposableSingletons$CallHistorySectionKt.INSTANCE.m6961getLambda$1441895390$app_release(), ComposableLambdaKt.rememberComposableLambda(-1272643805, r7, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt.CallHistorySection.13
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i115) {
                        if ((i115 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1272643805, i115, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:214)");
                        }
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composer4.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Locale locale = ((Context) objConsume).getResources().getConfiguration().getLocales().get(0);
                        composer4.startReplaceGroup(5004770);
                        boolean zChanged6 = composer4.changed(locale);
                        Object objRememberedValue15 = composer4.rememberedValue();
                        if (zChanged6 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = DateFormat.getDateTimeInstance(3, 3, locale);
                            composer4.updateRememberedValue(objRememberedValue15);
                        }
                        DateFormat dateFormat = (DateFormat) objRememberedValue15;
                        composer4.endReplaceGroup();
                        long startedAtMs = callRecord2.getStartedAtMs();
                        composer4.startReplaceGroup(-1633490746);
                        boolean zChanged7 = composer4.changed(startedAtMs) | composer4.changed(dateFormat);
                        CallRecord callRecord3 = callRecord2;
                        Object objRememberedValue16 = composer4.rememberedValue();
                        if (zChanged7 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue16 = dateFormat.format(new Date(callRecord3.getStartedAtMs()));
                            composer4.updateRememberedValue(objRememberedValue16);
                        }
                        String str111 = (String) objRememberedValue16;
                        composer4.endReplaceGroup();
                        String number3 = callRecord2.getNumber();
                        String strStringResource8 = number3 != null ? "\u2066" + number3 + "\u2069" : null;
                        composer4.startReplaceGroup(1054994110);
                        if (strStringResource8 == null) {
                            strStringResource8 = StringResources_androidKt.stringResource(R.string.calls_unknown_number, composer4, 0);
                        }
                        composer4.endReplaceGroup();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                        ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer4, 6);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, companion4);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer4);
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(strStringResource8 + " · " + str111, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodyMedium(), composer4, 0, 0, 65534);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_history_delete_confirm, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, 1772592, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str10 = str6;
        }
        scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function2 function9 = function5;
            final Function3 function10 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return CallHistorySectionKt.CallHistorySection$lambda$54(history, z, onMark, onDelete, onRetrySummary, onClear, str10, function9, function10, i, i2, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistorySection$lambda$1$lambda$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(HistoryFilter.ALL, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HistoryFilter CallHistorySection$lambda$2(MutableState<HistoryFilter> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistorySection$lambda$5$lambda$4() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
    }

    private static final String CallHistorySection$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallHistorySection$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallHistorySection$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistorySection$lambda$9$lambda$8() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistorySection$lambda$13$lambda$12() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallHistorySection$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistorySection$lambda$17$lambda$16() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    private static final String CallHistorySection$lambda$18(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistorySection$lambda$21$lambda$20() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean CallHistorySection$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallHistorySection$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallHistorySection$lambda$25(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallHistorySection$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final CallActionResult CallHistorySection$lambda$28(MutableState<CallActionResult> mutableState) {
        return mutableState.getValue();
    }

    static /* synthetic */ void CallHistorySection$change$default(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str, String str2, String str3, Function1 function1, int i, Object obj) {
        if ((i & 32) != 0) {
            str3 = null;
        }
        CallHistorySection$change(coroutineScope, mutableState, mutableState2, str, str2, str3, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallHistorySection$change(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<CallActionResult> mutableState2, String str, String str2, String str3, Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1) {
        if (CallHistorySection$lambda$25(mutableState)) {
            return;
        }
        CallHistorySection$lambda$26(mutableState, true);
        mutableState2.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallHistorySectionKt$CallHistorySection$change$1(function1, str2, str3, str, mutableState2, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistorySection$lambda$44$lambda$43$lambda$42(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.m5615setLiveRegionhR3wRGc(semantics, LiveRegionMode.INSTANCE.m5589getPolite0phEisY());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistorySection$lambda$46$lambda$45(MutableState mutableState, MutableState mutableState2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        CallHistorySection$lambda$11(mutableState2, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$4, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistorySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<FlowRowScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<HistoryFilter> $filter$delegate;
        final /* synthetic */ MutableState<Boolean> $showAll$delegate;

        AnonymousClass4(MutableState<HistoryFilter> mutableState, MutableState<Boolean> mutableState2) {
            this.$filter$delegate = mutableState;
            this.$showAll$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
            invoke(flowRowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(HistoryFilter historyFilter, MutableState mutableState, MutableState mutableState2) {
            CallHistorySectionKt.CallHistorySection$lambda$3(mutableState, historyFilter);
            CallHistorySectionKt.CallHistorySection$lambda$11(mutableState2, false);
            return Unit.INSTANCE;
        }

        public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1250671029, i, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:141)");
            }
            EnumEntries<HistoryFilter> entries = HistoryFilter.getEntries();
            final MutableState<HistoryFilter> mutableState = this.$filter$delegate;
            final MutableState<Boolean> mutableState2 = this.$showAll$delegate;
            Iterator<HistoryFilter> it = entries.iterator();
            while (it.hasNext()) {
                final HistoryFilter next = it.next();
                String strStringResource = StringResources_androidKt.stringResource(next.getLabel(), composer, 0);
                boolean z = CallHistorySectionKt.CallHistorySection$lambda$2(mutableState) == next;
                composer.startReplaceGroup(-1746271574);
                boolean zChanged = composer.changed(mutableState) | composer.changed(next.ordinal()) | composer.changed(mutableState2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(next, mutableState, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                Modifier.Companion companion = Modifier.INSTANCE;
                String lowerCase = next.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                ControlsKt.SelectChip(strStringResource, z, (Function0) objRememberedValue, TestTagKt.testTag(companion, "call-history-filter-" + lowerCase), true, false, composer, CpioConstants.C_ISBLK, 32);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$5, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistorySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<String> $expanded$delegate;
        final /* synthetic */ String $failure;
        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
        final /* synthetic */ String $handled;
        final /* synthetic */ Function3<String, Boolean, Continuation<? super CallActionResult>, Object> $onMark;
        final /* synthetic */ Function2<String, Continuation<? super CallActionResult>, Object> $onRetrySummary;
        final /* synthetic */ Function2<String, CallTaskBrief, Unit> $onReuseTask;
        final /* synthetic */ Function3<String, String, Continuation<? super CallActionResult>, Object> $onSaveDraft;
        final /* synthetic */ MutableState<String> $pendingDelete$delegate;
        final /* synthetic */ List<CallRecord> $results;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Boolean> $showAll$delegate;
        final /* synthetic */ String $summaryFailure;
        final /* synthetic */ String $unhandled;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(List<CallRecord> list, MutableState<Boolean> mutableState, Function3<? super String, ? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function3, Function2<? super String, ? super CallTaskBrief, Unit> function2, MutableState<String> mutableState2, CoroutineScope coroutineScope, String str, String str2, String str3, Function3<? super String, ? super Boolean, ? super Continuation<? super CallActionResult>, ? extends Object> function4, MutableState<String> mutableState3, String str4, Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function5, MutableState<Boolean> mutableState4, MutableState<CallActionResult> mutableState5) {
            this.$results = list;
            this.$showAll$delegate = mutableState;
            this.$onSaveDraft = function3;
            this.$onReuseTask = function2;
            this.$expanded$delegate = mutableState2;
            this.$scope = coroutineScope;
            this.$failure = str;
            this.$handled = str2;
            this.$unhandled = str3;
            this.$onMark = function4;
            this.$pendingDelete$delegate = mutableState3;
            this.$summaryFailure = str4;
            this.$onRetrySummary = function5;
            this.$busy$delegate = mutableState4;
            this.$feedback$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$5$lambda$4(CallRecord callRecord, MutableState mutableState) {
            CallHistorySectionKt.CallHistorySection$lambda$15(mutableState, Intrinsics.areEqual(CallHistorySectionKt.CallHistorySection$lambda$14(mutableState), callRecord.getId()) ? null : callRecord.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$7$lambda$6(CallRecord callRecord, String str, String str2, Function3 function3, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str3) {
            boolean handled = callRecord.getHandled();
            CallHistorySectionKt.CallHistorySection$change$default(coroutineScope, mutableState, mutableState2, str3, !handled ? str : str2, null, new CallHistorySectionKt$CallHistorySection$5$1$4$1$1(function3, callRecord, !handled, null), 32, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$9$lambda$8(CallRecord callRecord, MutableState mutableState) {
            CallHistorySectionKt.CallHistorySection$lambda$19(mutableState, callRecord.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11$lambda$10(String str, Function2 function2, CallRecord callRecord, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str2) {
            CallHistorySectionKt.CallHistorySection$change(coroutineScope, mutableState, mutableState2, str2, "摘要已更新", str, new CallHistorySectionKt$CallHistorySection$5$1$6$1$1(function2, callRecord, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$3$lambda$2(Function2 function2, CallRecord callRecord) {
            function2.invoke(callRecord.getNumber(), callRecord.getTask());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v31 ??, still in use, count: 1, list:
              (r1v31 ?? I:java.lang.Object) from 0x0232: INVOKE (r38v0 ?? I:androidx.compose.runtime.Composer), (r1v31 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:439)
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
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v31 ??, still in use, count: 1, list:
              (r1v31 ?? I:java.lang.Object) from 0x0232: INVOKE (r38v0 ?? I:androidx.compose.runtime.Composer), (r1v31 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:439)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r37v0 ??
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
        public static final Unit invoke$lambda$14$lambda$13(MutableState mutableState) {
            CallHistorySectionKt.CallHistorySection$lambda$11(mutableState, !CallHistorySectionKt.CallHistorySection$lambda$10(mutableState));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistorySection$lambda$48$lambda$47(MutableState mutableState) {
        CallHistorySection$lambda$23(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistorySection$lambda$50$lambda$49(MutableState mutableState) {
        CallHistorySection$lambda$23(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$8, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistorySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ String $clearFailure;
        final /* synthetic */ String $cleared;
        final /* synthetic */ String $failure;
        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
        final /* synthetic */ Function1<Continuation<? super CallActionResult>, Object> $onClear;
        final /* synthetic */ MutableState<Boolean> $pendingClear$delegate;
        final /* synthetic */ CoroutineScope $scope;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass8(MutableState<Boolean> mutableState, CoroutineScope coroutineScope, String str, String str2, String str3, Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1, MutableState<Boolean> mutableState2, MutableState<CallActionResult> mutableState3) {
            this.$pendingClear$delegate = mutableState;
            this.$scope = coroutineScope;
            this.$failure = str;
            this.$cleared = str2;
            this.$clearFailure = str3;
            this.$onClear = function1;
            this.$busy$delegate = mutableState2;
            this.$feedback$delegate = mutableState3;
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
                ComposerKt.traceEventStart(-1684938049, i, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:197)");
            }
            boolean z = !CallHistorySectionKt.CallHistorySection$lambda$25(this.$busy$delegate);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-history-clear-confirm");
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$pendingClear$delegate) | composer.changedInstance(this.$scope) | composer.changed(this.$failure) | composer.changed(this.$cleared) | composer.changed(this.$clearFailure) | composer.changedInstance(this.$onClear);
            final String str = this.$cleared;
            final String str2 = this.$clearFailure;
            final MutableState<Boolean> mutableState = this.$pendingClear$delegate;
            final Function1<Continuation<? super CallActionResult>, Object> function1 = this.$onClear;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState2 = this.$busy$delegate;
            final MutableState<CallActionResult> mutableState3 = this.$feedback$delegate;
            final String str3 = this.$failure;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.AnonymousClass8.invoke$lambda$1$lambda$0(str, str2, mutableState, function1, coroutineScope, mutableState2, mutableState3, str3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$1235828028$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(String str, String str2, MutableState mutableState, Function1 function1, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, String str3) {
            CallHistorySectionKt.CallHistorySection$lambda$23(mutableState, false);
            CallHistorySectionKt.CallHistorySection$change(coroutineScope, mutableState2, mutableState3, str3, str, str2, new CallHistorySectionKt$CallHistorySection$8$1$1$1(function1, null));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$9, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistorySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $pendingClear$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$pendingClear$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            CallHistorySectionKt.CallHistorySection$lambda$23(mutableState, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1346434879, i, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:205)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$pendingClear$delegate);
            final MutableState<Boolean> mutableState = this.$pendingClear$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$1574331198$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistorySection$lambda$53$lambda$52(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$11, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistorySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ String $deleted;
        final /* synthetic */ String $failure;
        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
        final /* synthetic */ Function2<String, Continuation<? super CallActionResult>, Object> $onDelete;
        final /* synthetic */ MutableState<String> $pendingDelete$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ CallRecord $toDelete;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass11(MutableState<String> mutableState, CoroutineScope coroutineScope, String str, String str2, Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function2, CallRecord callRecord, MutableState<Boolean> mutableState2, MutableState<CallActionResult> mutableState3) {
            this.$pendingDelete$delegate = mutableState;
            this.$scope = coroutineScope;
            this.$failure = str;
            this.$deleted = str2;
            this.$onDelete = function2;
            this.$toDelete = callRecord;
            this.$busy$delegate = mutableState2;
            this.$feedback$delegate = mutableState3;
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
                ComposerKt.traceEventStart(-2118901730, i, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:224)");
            }
            boolean z = !CallHistorySectionKt.CallHistorySection$lambda$25(this.$busy$delegate);
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-history-delete-confirm");
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$pendingDelete$delegate) | composer.changedInstance(this.$scope) | composer.changed(this.$failure) | composer.changed(this.$deleted) | composer.changedInstance(this.$onDelete) | composer.changedInstance(this.$toDelete);
            final String str = this.$deleted;
            final MutableState<String> mutableState = this.$pendingDelete$delegate;
            final Function2<String, Continuation<? super CallActionResult>, Object> function2 = this.$onDelete;
            final CallRecord callRecord = this.$toDelete;
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState2 = this.$busy$delegate;
            final MutableState<CallActionResult> mutableState3 = this.$feedback$delegate;
            final String str2 = this.$failure;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.AnonymousClass11.invoke$lambda$1$lambda$0(str, mutableState, function2, callRecord, coroutineScope, mutableState2, mutableState3, str2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$801864347$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(String str, MutableState mutableState, Function2 function2, CallRecord callRecord, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, String str2) {
            CallHistorySectionKt.CallHistorySection$lambda$19(mutableState, null);
            CallHistorySectionKt.CallHistorySection$change$default(coroutineScope, mutableState2, mutableState3, str2, str, null, new CallHistorySectionKt$CallHistorySection$11$1$1$1(function2, callRecord, null), 32, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$12, reason: invalid class name */
    /* JADX INFO: compiled from: CallHistorySection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $pendingDelete$delegate;

        AnonymousClass12(MutableState<String> mutableState) {
            this.$pendingDelete$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            CallHistorySectionKt.CallHistorySection$lambda$19(mutableState, null);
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
                ComposerKt.traceEventStart(-1780398560, i, -1, "com.wangzan101.mika.calls.ui.CallHistorySection.<anonymous> (CallHistorySection.kt:231)");
            }
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(this.$pendingDelete$delegate);
            final MutableState<String> mutableState = this.$pendingDelete$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistorySection$12$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.AnonymousClass12.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$1140367517$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:259:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:260:0x0bd4  */
    /* JADX WARN: Code duplicated, block: B:264:0x0c09  */
    /* JADX WARN: Code duplicated, block: B:268:0x0cae  */
    /* JADX WARN: Code duplicated, block: B:271:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:272:0x0cbe  */
    /* JADX WARN: Code duplicated, block: B:277:0x0cf1  */
    public static final void CallHistoryItem(final CallRecord callRecord, final boolean z, final boolean z2, final boolean z3, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function2<? super String, ? super Continuation<? super CallActionResult>, ? extends Object> function5, Composer composer, final int i) {
        Object obj;
        int i2;
        Object objCallShortTime;
        Composer composer2;
        Object obj2;
        char c;
        Composer composer3;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        final CallAudioReport audioReport;
        final String strStringResource;
        final String strStringResource2;
        boolean zChangedInstance;
        Object objRememberedValue;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i5;
        String goal;
        Composer composerStartRestartGroup = composer.startRestartGroup(823662128);
        int i6 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(callRecord) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i6 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function4) ? 67108864 : 33554432;
        }
        if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function5) ? 536870912 : 268435456;
        }
        if ((i6 & 306783379) != 306783378 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(823662128, i6, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem (CallHistorySection.kt:241)");
            }
            Object[] objArr = {callRecord.getId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistoryItem$lambda$56$lambda$55();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i7 = i6;
            final MutableState mutableState = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue2, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = {callRecord.getId()};
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallHistorySectionKt.CallHistoryItem$lambda$60$lambda$59();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue3, composerStartRestartGroup, 3072, 6);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(locale);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = DateFormat.getDateTimeInstance(3, 3, locale);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            DateFormat dateFormat = (DateFormat) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            long startedAtMs = callRecord.getStartedAtMs();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged2 = composerStartRestartGroup.changed(startedAtMs) | composerStartRestartGroup.changed(dateFormat);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                obj = dateFormat.format(new Date(callRecord.getStartedAtMs()));
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue5;
            }
            String str = (String) obj;
            composerStartRestartGroup.endReplaceGroup();
            long endedAtMs = callRecord.getEndedAtMs();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged3 = composerStartRestartGroup.changed(endedAtMs) | composerStartRestartGroup.changed(dateFormat);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = dateFormat.format(new Date(callRecord.getEndedAtMs()));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            String str2 = (String) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            String strDirectionLabel = CallSettingsScreenKt.directionLabel(callRecord.getDirection(), composerStartRestartGroup, 0);
            final String strStringResource3 = StringResources_androidKt.stringResource(callRecord.getHandled() ? R.string.calls_history_done : R.string.calls_history_open, composerStartRestartGroup, 0);
            String number = callRecord.getNumber();
            String strStringResource4 = number != null ? "\u2066" + number + "\u2069" : null;
            composerStartRestartGroup.startReplaceGroup(1265356297);
            if (strStringResource4 == null) {
                i2 = 0;
                strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_unknown_number, composerStartRestartGroup, 0);
            } else {
                i2 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            final String strStringResource5 = StringResources_androidKt.stringResource(z ? R.string.calls_collapse : R.string.calls_transcript, composerStartRestartGroup, i2);
            long startedAtMs2 = callRecord.getStartedAtMs();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged4 = composerStartRestartGroup.changed(startedAtMs2) | composerStartRestartGroup.changed(locale);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                long startedAtMs3 = callRecord.getStartedAtMs();
                Intrinsics.checkNotNull(locale);
                objCallShortTime = callShortTime(startedAtMs3, locale);
                composerStartRestartGroup.updateRememberedValue(objCallShortTime);
            } else {
                objCallShortTime = objRememberedValue7;
            }
            final String str3 = (String) objCallShortTime;
            composerStartRestartGroup.endReplaceGroup();
            String str4 = strStringResource4;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged5 = composerStartRestartGroup.changed(strStringResource3) | composerStartRestartGroup.changed(strStringResource5);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return CallHistorySectionKt.CallHistoryItem$lambda$69$lambda$68(strStringResource3, strStringResource5, (SemanticsPropertyReceiver) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierFillMaxWidth$default, false, (Function1) objRememberedValue8, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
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
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ImageVector handset = callRecord.getDirection() == CallDirection.INCOMING ? MikaIcons.INSTANCE.getHandset() : MikaIcons.INSTANCE.getPhone();
            CallTaskBrief task = callRecord.getTask();
            String str5 = (task == null || (goal = task.getGoal()) == null) ? str4 : goal;
            if (callRecord.getTask() != null) {
                strDirectionLabel = str4 + " · " + strDirectionLabel;
            }
            RowsKt.m9161ListRowkE2Emc(handset, str5, strDirectionLabel, z2, 0L, null, null, null, 0L, function0, null, 1, null, ComposableLambdaKt.rememberComposableLambda(-963536677, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$1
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
                        ComposerKt.traceEventStart(-963536677, i8, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous> (CallHistorySection.kt:259)");
                    }
                    composer4.startReplaceGroup(1754189881);
                    if (!callRecord.getHandled()) {
                        BoxKt.Box(BackgroundKt.m237backgroundbw27NRU(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(7)), MikaTheme.INSTANCE.getColors(composer4, 6).getAccent(), RoundedCornerShapeKt.getCircleShape()), composer4, 0);
                    }
                    composer4.endReplaceGroup();
                    RowsKt.RowValue(str3, null, composer4, 0, 2);
                    CallSettingsScreenKt.CallExpandIcon(z, composer4, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i7 << 3) & 7168) | ((i7 << 15) & 1879048192), 3120, 5616);
            composerStartRestartGroup.startReplaceGroup(-1053677958);
            if (z) {
                float f = 16;
                Modifier modifierM687paddingqDBjuR0$default = PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(14), 2, null);
                float f2 = 8;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM687paddingqDBjuR0$default);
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
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                String str6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                DividerKt.m1754HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composerStartRestartGroup, 0, 7);
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_history_period, new Object[]{str, str2}, composerStartRestartGroup, 0) + " · " + callRecord.getResult(), (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 0, 0, 65530);
                CallSummary summary = callRecord.getSummary();
                composerStartRestartGroup.startReplaceGroup(-455125767);
                if (summary != null) {
                    String purpose = summary.getPurpose();
                    composerStartRestartGroup.startReplaceGroup(-455125586);
                    if (purpose != null) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_summary_purpose, composerStartRestartGroup, 0) + "：" + purpose, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131070);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-455122521);
                    if (!summary.getHighlights().isEmpty()) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_summary_highlights, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, 0, 0, 65534);
                        Iterator<T> it = summary.getHighlights().iterator();
                        while (it.hasNext()) {
                            TextKt.m2375Text4IGK_g("• " + ((String) it.next()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131070);
                        }
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    String conclusion = summary.getConclusion();
                    composerStartRestartGroup.startReplaceGroup(-455113263);
                    if (conclusion != null) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_summary_conclusion, composerStartRestartGroup, 0) + "：" + conclusion, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131070);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-455110096);
                    if (!summary.getUncertainties().isEmpty()) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_summary_uncertainties, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, 0, 0, 65534);
                        Iterator<T> it2 = summary.getUncertainties().iterator();
                        while (it2.hasNext()) {
                            TextKt.m2375Text4IGK_g("• " + ((String) it2.next()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131070);
                        }
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-455100489);
                    if (!summary.getActions().isEmpty()) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_summary_actions, composerStartRestartGroup, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelLarge(), composerStartRestartGroup, 0, 0, 65534);
                        for (CallFollowUp callFollowUp : summary.getActions()) {
                            int i8 = WhenMappings.$EnumSwitchMapping$1[callFollowUp.getStatus().ordinal()];
                            if (i8 == 1) {
                                i5 = R.string.calls_summary_pending;
                            } else if (i8 == 2) {
                                i5 = R.string.calls_summary_done;
                            } else {
                                if (i8 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                i5 = R.string.calls_summary_unknown;
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0) + "：" + callFollowUp.getText(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131070);
                        }
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-455074941);
                if (callRecord.getSummaryStatus() == SummaryStatus.READY && callRecord.getSummary() != null) {
                    CallFollowUpDraftKt.CallFollowUpDraft(callRecord.getId(), callRecord.getSummary().getFollowUpDraft(), function5, composerStartRestartGroup, (i7 >> 21) & 896);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (callRecord.getSummaryStatus() == SummaryStatus.PENDING) {
                    composerStartRestartGroup.startReplaceGroup(-1222171173);
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_summary_generating, composerStartRestartGroup, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131066);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (callRecord.getSummaryStatus() == SummaryStatus.FAILED) {
                    composerStartRestartGroup.startReplaceGroup(-1221983499);
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_summary_failed, composerStartRestartGroup, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 0, 0, 131066);
                    ButtonKt.TextButton(function3, TestTagKt.testTag(Modifier.INSTANCE, "call-summary-retry"), !z3, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$1158111505$app_release(), composerStartRestartGroup, ((i7 >> 21) & 14) | 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1221641383);
                    composerStartRestartGroup.endReplaceGroup();
                }
                final CallTaskBrief task2 = callRecord.getTask();
                composerStartRestartGroup.startReplaceGroup(-455046649);
                if (task2 == null) {
                    str6 = str6;
                    composer3 = composerStartRestartGroup;
                } else {
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_result_unconfirmed, composerStartRestartGroup, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, 0, 0, 65530);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    boolean zChanged6 = composerStartRestartGroup.changed(mutableState);
                    Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (zChanged6 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallHistorySectionKt.CallHistoryItem$lambda$86$lambda$85$lambda$78$lambda$77$lambda$76(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue9, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-record-task-toggle"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(959635587, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$2$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                            invoke(rowScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(959635587, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:307)");
                            }
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                            MutableState<Boolean> mutableState3 = mutableState;
                            ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer4, 6);
                            ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierFillMaxWidth$default2);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer4.startReusableNode();
                            if (composer4.getInserting()) {
                                composer4.createNode(constructor4);
                            } else {
                                composer4.useNode();
                            }
                            Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer4);
                            Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                                composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            }
                            Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_brief, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                            CallSettingsScreenKt.CallExpandIcon(CallHistorySectionKt.CallHistoryItem$lambda$57(mutableState3), composer4, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                    composerStartRestartGroup.startReplaceGroup(-455027065);
                    if (CallHistoryItem$lambda$57(mutableState)) {
                        c = '6';
                        obj2 = null;
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(-1956163038, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                invoke(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i9) {
                                if ((i9 & 3) == 2 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1956163038, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:313)");
                                }
                                float f3 = 8;
                                Modifier modifierM685paddingVpY3zN4$default = PaddingKt.m685paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(f3), 0.0f, 2, null);
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f3));
                                CallTaskBrief callTaskBrief = task2;
                                ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer4, 6);
                                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierM685paddingVpY3zN4$default);
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor4);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer4);
                                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_goal, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelLarge(), composer4, 0, 0, 65534);
                                TextKt.m2375Text4IGK_g(callTaskBrief.getGoal(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                                composer4.startReplaceGroup(-1587368796);
                                if (!callTaskBrief.getQuestions().isEmpty()) {
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_questions, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelLarge(), composer4, 0, 0, 65534);
                                    int i10 = 0;
                                    for (Object obj3 : callTaskBrief.getQuestions()) {
                                        int i11 = i10 + 1;
                                        if (i10 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        TextKt.m2375Text4IGK_g(i11 + ". " + ((String) obj3), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                                        i10 = i11;
                                    }
                                }
                                composer4.endReplaceGroup();
                                composer4.startReplaceGroup(-1587357954);
                                if (!StringsKt.isBlank(callTaskBrief.getContext())) {
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_context, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelLarge(), composer4, 0, 0, 65534);
                                    TextKt.m2375Text4IGK_g(callTaskBrief.getContext(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                                }
                                composer4.endReplaceGroup();
                                composer4.startReplaceGroup(-1587349270);
                                if (!StringsKt.isBlank(callTaskBrief.getConstraints())) {
                                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_constraints, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelLarge(), composer4, 0, 0, 65534);
                                    TextKt.m2375Text4IGK_g(callTaskBrief.getConstraints(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                                }
                                composer4.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    } else {
                        obj2 = null;
                        c = '6';
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(-454986558);
                    if (function4 != null) {
                        composer3 = composerStartRestartGroup;
                        ButtonKt.OutlinedButton(function4, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj2), "call-record-reuse"), false, null, null, null, null, null, null, ComposableSingletons$CallHistorySectionKt.INSTANCE.getLambda$184532188$app_release(), composer3, ((i7 >> 24) & 14) | 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                    } else {
                        composer3 = composerStartRestartGroup;
                    }
                    composer3.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                composer3.endReplaceGroup();
                composer2 = composer3;
                composer2.startReplaceGroup(5004770);
                boolean zChanged7 = composer2.changed(mutableState2);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (zChanged7 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallHistorySectionKt.CallHistoryItem$lambda$86$lambda$85$lambda$80$lambda$79(mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue10, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-record-transcript-toggle"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(881439084, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                        invoke(rowScope, composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i9 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(881439084, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:335)");
                        }
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                        MutableState<Boolean> mutableState3 = mutableState2;
                        ComposerKt.sourceInformationMarkerStart(composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer4, 6);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                        CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierFillMaxWidth$default2);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor4);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer4);
                        Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                            composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                            composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_original_transcript, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        CallSettingsScreenKt.CallExpandIcon(CallHistorySectionKt.CallHistoryItem$lambda$61(mutableState3), composer4, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                composer2.startReplaceGroup(-454964415);
                if (CallHistoryItem$lambda$61(mutableState2)) {
                    if (callRecord.getTranscript().isEmpty()) {
                        composer2.startReplaceGroup(-1218930836);
                        i3 = 0;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_no_transcript, composer2, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 0, 0, 65530);
                        composer2.endReplaceGroup();
                    } else {
                        i3 = 0;
                        composer2.startReplaceGroup(-454956559);
                        z4 = true;
                        i4 = 54;
                        z5 = false;
                        SelectionContainerKt.SelectionContainer(null, ComposableLambdaKt.rememberComposableLambda(1677747759, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                invoke(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i9) {
                                if ((i9 & 3) == 2 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1677747759, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:344)");
                                }
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
                                CallRecord callRecord2 = callRecord;
                                ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer4, 6);
                                ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, companion);
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer4.startReusableNode();
                                if (composer4.getInserting()) {
                                    composer4.createNode(constructor4);
                                } else {
                                    composer4.useNode();
                                }
                                Composer composerM3335constructorimpl4 = Updater.m3335constructorimpl(composer4);
                                Updater.m3342setimpl(composerM3335constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3342setimpl(composerM3335constructorimpl4, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3335constructorimpl4.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3335constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3335constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                Updater.m3342setimpl(composerM3335constructorimpl4, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                composer4.startReplaceGroup(54824667);
                                Iterator<T> it3 = callRecord2.getTranscript().iterator();
                                while (it3.hasNext()) {
                                    CallHistorySectionKt.CallTranscriptText((CallTranscriptLine) it3.next(), composer4, 0);
                                }
                                composer4.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        composer2.endReplaceGroup();
                    }
                    composer2.endReplaceGroup();
                    audioReport = callRecord.getAudioReport();
                    composer2.startReplaceGroup(-454946915);
                    if (audioReport == null) {
                        strStringResource = StringResources_androidKt.stringResource(R.string.diagnostics_copy, composer2, i3);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.diagnostics_copied, composer2, i3);
                        composer2.startReplaceGroup(-1224400529);
                        zChangedInstance = composer2.changedInstance(context) | composer2.changed(strStringResource) | composer2.changed(audioReport) | composer2.changed(strStringResource2);
                        objRememberedValue = composer2.rememberedValue();
                        if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CallHistorySectionKt.CallHistoryItem$lambda$86$lambda$85$lambda$83$lambda$82$lambda$81(context, strStringResource, audioReport, strStringResource2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "call-record-diagnostics-copy"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-727325043, z4, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$6$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                                invoke(rowScope, composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-727325043, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:358)");
                                }
                                TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, i4), composer2, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                        Unit unit9 = Unit.INSTANCE;
                        Unit unit10 = Unit.INSTANCE;
                    }
                    composer2.endReplaceGroup();
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, z5);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str6);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ButtonKt.TextButton(function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "call-history-mark"), !z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2011332936, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$7$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                            invoke(rowScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2011332936, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:362)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(callRecord.getHandled() ? R.string.calls_history_reopen : R.string.calls_history_mark_done, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, ((i7 >> 15) & 14) | LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                    ButtonKt.TextButton(function2, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), "call-history-delete"), !z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(548944561, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$7$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                            invoke(rowScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                            long error;
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(548944561, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:365)");
                            }
                            String strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_history_delete, composer4, 0);
                            if (z3) {
                                composer4.startReplaceGroup(-745249771);
                                error = MikaTheme.INSTANCE.getColors(composer4, 6).getInk3();
                            } else {
                                composer4.startReplaceGroup(-745248618);
                                error = MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getError();
                            }
                            composer4.endReplaceGroup();
                            TextKt.m2375Text4IGK_g(strStringResource6, (Modifier) null, error, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, ((i7 >> 18) & 14) | LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                } else {
                    i3 = 0;
                }
                z5 = false;
                z4 = true;
                i4 = 54;
                composer2.endReplaceGroup();
                audioReport = callRecord.getAudioReport();
                composer2.startReplaceGroup(-454946915);
                if (audioReport == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.diagnostics_copy, composer2, i3);
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.diagnostics_copied, composer2, i3);
                    composer2.startReplaceGroup(-1224400529);
                    zChangedInstance = composer2.changedInstance(context) | composer2.changed(strStringResource) | composer2.changed(audioReport) | composer2.changed(strStringResource2);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallHistorySectionKt.CallHistoryItem$lambda$86$lambda$85$lambda$83$lambda$82$lambda$81(context, strStringResource, audioReport, strStringResource2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CallHistorySectionKt.CallHistoryItem$lambda$86$lambda$85$lambda$83$lambda$82$lambda$81(context, strStringResource, audioReport, strStringResource2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer2.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "call-record-diagnostics-copy"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-727325043, z4, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$6$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                            invoke(rowScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            if ((i9 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-727325043, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:358)");
                            }
                            TextKt.m2375Text4IGK_g(strStringResource, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, i4), composer2, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, z5);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_6 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, str6);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3335constructorimpl.getInserting()) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ButtonKt.TextButton(function1, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "call-history-mark"), !z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2011332936, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$7$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                        invoke(rowScope, composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i9 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2011332936, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:362)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(callRecord.getHandled() ? R.string.calls_history_reopen : R.string.calls_history_mark_done, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i7 >> 15) & 14) | LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                ButtonKt.TextButton(function2, TestTagKt.testTag(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), "call-history-delete"), !z3, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(548944561, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$CallHistoryItem$2$2$7$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                        invoke(rowScope, composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer composer4, int i9) {
                        long error;
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        if ((i9 & 17) == 16 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(548944561, i9, -1, "com.wangzan101.mika.calls.ui.CallHistoryItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallHistorySection.kt:365)");
                        }
                        String strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_history_delete, composer4, 0);
                        if (z3) {
                            composer4.startReplaceGroup(-745249771);
                            error = MikaTheme.INSTANCE.getColors(composer4, 6).getInk3();
                        } else {
                            composer4.startReplaceGroup(-745248618);
                            error = MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getError();
                        }
                        composer4.endReplaceGroup();
                        TextKt.m2375Text4IGK_g(strStringResource6, (Modifier) null, error, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i7 >> 18) & 14) | LZMA2Options.DICT_SIZE_MAX, TarConstants.SPARSELEN_GNU_SPARSE);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return CallHistorySectionKt.CallHistoryItem$lambda$87(callRecord, z, z2, z3, function0, function1, function2, function3, function4, function5, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistoryItem$lambda$56$lambda$55() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallHistoryItem$lambda$57(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CallHistoryItem$lambda$58(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState CallHistoryItem$lambda$60$lambda$59() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallHistoryItem$lambda$61(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CallHistoryItem$lambda$62(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistoryItem$lambda$69$lambda$68(String str, String str2, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setStateDescription(semantics, str + " · " + str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistoryItem$lambda$86$lambda$85$lambda$78$lambda$77$lambda$76(MutableState mutableState) {
        CallHistoryItem$lambda$58(mutableState, !CallHistoryItem$lambda$57(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistoryItem$lambda$86$lambda$85$lambda$80$lambda$79(MutableState mutableState) {
        CallHistoryItem$lambda$62(mutableState, !CallHistoryItem$lambda$61(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallHistoryItem$lambda$86$lambda$85$lambda$83$lambda$82$lambda$81(Context context, String str, CallAudioReport callAudioReport, String str2) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService(ClipboardManager.class);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(str, callAudioReport.supportSummary()));
            Toast.makeText(context, str2, 0).show();
        }
        return Unit.INSTANCE;
    }

    public static final void CallTranscriptText(final CallTranscriptLine line, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(line, "line");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1532092916);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(line) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1532092916, i2, -1, "com.wangzan101.mika.calls.ui.CallTranscriptText (CallHistorySection.kt:375)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(callTranscriptSpeakerLabel(line.getRole()), composerStartRestartGroup, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getLabelMedium(), composerStartRestartGroup, 0, 0, 65530);
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(line.getText(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 0, 65534);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallHistorySectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallHistorySectionKt.CallTranscriptText$lambda$89(line, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int callTranscriptSpeakerLabel(String role) {
        Intrinsics.checkNotNullParameter(role, "role");
        int iHashCode = role.hashCode();
        if (iHashCode != -887328209) {
            if (iHashCode != 364845995) {
                if (iHashCode == 1429828318 && role.equals("assistant")) {
                    return R.string.app_name;
                }
            } else if (role.equals(CallTranscriptLine.OWNER_UNRELAYED)) {
                return R.string.calls_transcript_owner_unrelayed;
            }
        } else if (role.equals("system")) {
            return R.string.calls_dtmf_status_label;
        }
        return R.string.calls_caller;
    }

    public static final String callShortTime(long j, Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        String str = ((calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? DateFormat.getTimeInstance(3, locale) : DateFormat.getDateInstance(3, locale)).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallHistorySection$lambda$3(MutableState<HistoryFilter> mutableState, HistoryFilter historyFilter) {
        mutableState.setValue(historyFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallHistorySection$lambda$15(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallHistorySection$lambda$19(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
