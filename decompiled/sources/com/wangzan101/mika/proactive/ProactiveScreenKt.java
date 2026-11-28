package com.wangzan101.mika.proactive;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.model.usage.ProactiveBudget;
import com.wangzan101.mika.core.proactive.ContactDrop;
import com.wangzan101.mika.core.proactive.LearnLevel;
import com.wangzan101.mika.core.proactive.NoticeFilter;
import com.wangzan101.mika.core.proactive.NoticeHints;
import com.wangzan101.mika.core.proactive.NoticeInbox;
import com.wangzan101.mika.core.proactive.NoticeLine;
import com.wangzan101.mika.core.proactive.NoticeRecord;
import com.wangzan101.mika.core.proactive.ObservedContact;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.SourceTier;
import com.wangzan101.mika.core.proactive.TriageConsent;
import com.wangzan101.mika.core.proactive.TriageCounts;
import com.wangzan101.mika.core.proactive.TriageDecision;
import com.wangzan101.mika.core.proactive.TriageGate;
import com.wangzan101.mika.core.proactive.TriageMark;
import com.wangzan101.mika.core.proactive.TriageNote;
import com.wangzan101.mika.core.proactive.TriageTarget;
import com.wangzan101.mika.core.proactive.TriageVerdict;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.ui.TokenBudgetDialogKt;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ProactiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a%\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0000\u001a\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\fH\u0002\u001a\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a\u0095\u0001\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00182\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0002\u00102\u001a+\u00103\u001a\u0004\u0018\u00010\u00062\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000206052\u0006\u00107\u001a\u000208H\u0003¢\u0006\u0002\u00109\u001a\u001f\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0002\u0010>\"\u000e\u0010\u0016\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?²\u0006\n\u0010\u001d\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\nX\u008a\u0084\u0002²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060*X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u0004\u0018\u00010AX\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010C\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\u0010\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060*X\u008a\u0084\u0002²\u0006\u0010\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060*X\u008a\u0084\u0002²\u0006\u0010\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u0018X\u008a\u0084\u0002²\u0006\n\u0010H\u001a\u00020IX\u008a\u0084\u0002²\u0006\n\u0010J\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010K\u001a\u00020\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010O\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\nX\u008a\u008e\u0002²\u0006\u001c\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060R0\u0018X\u008a\u008e\u0002²\u0006\n\u0010S\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010T\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010U\u001a\u0004\u0018\u00010\u0006X\u008a\u008e\u0002²\u0006\n\u0010V\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010W\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010Y\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\\\u001a\u00020]X\u008a\u0084\u0002²\u0006\f\u0010^\u001a\u0004\u0018\u00010_X\u008a\u0084\u0002²\u0006\n\u0010`\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010a\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010b\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010c\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010e\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"ProactiveScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "consentText", "", "target", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", "digestOn", "", "level", "Lcom/wangzan101/mika/core/proactive/LearnLevel;", "(Lcom/wangzan101/mika/core/proactive/TriageTarget;ZLcom/wangzan101/mika/core/proactive/LearnLevel;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "levelName", "", "l", "levelDesc", "tierName", "t", "Lcom/wangzan101/mika/core/proactive/SourceTier;", "tierDesc", "HISTORY_SHOWN", "BUDGET_PRESETS", "", "", "Diagnostics", "runtime", "Lcom/wangzan101/mika/proactive/ProactiveRuntime;", PocketGuardManager.ENABLED, "connected", "authorized", "gate", "Lcom/wangzan101/mika/core/proactive/TriageGate;", "inbox", "Lcom/wangzan101/mika/core/proactive/NoticeInbox$Snapshot;", "triage", "Lcom/wangzan101/mika/proactive/TriageState;", "learn", "Lcom/wangzan101/mika/proactive/LearnState;", "budgetOut", "allowed", "", "contacts", "Lcom/wangzan101/mika/core/proactive/ObservedContact;", "label", "Lkotlin/Function1;", "timeFormat", "Ljava/text/DateFormat;", "dateFormat", "(Lcom/wangzan101/mika/proactive/ProactiveRuntime;ZZZLcom/wangzan101/mika/core/proactive/TriageGate;Lcom/wangzan101/mika/core/proactive/NoticeInbox$Snapshot;Lcom/wangzan101/mika/proactive/TriageState;Lcom/wangzan101/mika/proactive/LearnState;ZLjava/util/Set;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/text/DateFormat;Ljava/text/DateFormat;Landroidx/compose/runtime/Composer;II)V", "triageLabel", "marks", "", "Lcom/wangzan101/mika/core/proactive/TriageMark;", "r", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "(Ljava/util/Map;Lcom/wangzan101/mika/core/proactive/NoticeRecord;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "verdictLabel", "v", "Lcom/wangzan101/mika/core/proactive/TriageVerdict;", "hint", "(Lcom/wangzan101/mika/core/proactive/TriageVerdict;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_release", "consent", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "learnState", "sensitiveOn", "optOut", "high", "topics", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "contactsView", "Lcom/wangzan101/mika/proactive/ContactsView;", "limit", "accessKnown", "targetRead", "confirmModel", "confirmEnables", "editingBudget", "customBudget", "apps", "Lkotlin/Pair;", "search", "addingApps", "pickApp", "unsaved", "pickLevel", "confirmDigestOn", "confirmSensitiveOn", "confirmSensitiveOff", "diagOpen", "shellStatus", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "helperShell", "Lcom/wangzan101/mika/shell/IMikaShell;", "confirmGrant", "granting", "grantMessage", "usageTick", "version", "knownOpen"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProactiveScreenKt {
    private static final List<Long> BUDGET_PRESETS = CollectionsKt.listOf((Object[]) new Long[]{100000L, Long.valueOf(ProactiveBudget.DEFAULT_DAILY_LIMIT), 500000L, 1000000L, 2000000L});
    private static final int HISTORY_SHOWN = 5;

    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[LearnLevel.values().length];
            try {
                iArr[LearnLevel.Conservative.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LearnLevel.Balanced.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LearnLevel.Aggressive.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SourceTier.values().length];
            try {
                iArr2[SourceTier.Low.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SourceTier.Mid.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SourceTier.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[TriageDecision.values().length];
            try {
                iArr3[TriageDecision.Ignore.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[TriageDecision.Remember.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[TriageDecision.Surface.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[TriageNote.values().length];
            try {
                iArr4[TriageNote.NoVerdict.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[TriageNote.SurfaceCapped.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Diagnostics$lambda$134(ProactiveRuntime proactiveRuntime, boolean z, boolean z2, boolean z3, TriageGate triageGate, NoticeInbox.Snapshot snapshot, TriageState triageState, LearnState learnState, boolean z4, Set set, List list, Function1 function1, DateFormat dateFormat, DateFormat dateFormat2, int i, int i2, Composer composer, int i3) {
        Diagnostics(proactiveRuntime, z, z2, z3, triageGate, snapshot, triageState, learnState, z4, set, list, function1, dateFormat, dateFormat2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$105(Function0 function0, int i, Composer composer, int i2) {
        ProactiveScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$129(Function0 function0, int i, Composer composer, int i2) {
        ProactiveScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ProactiveScreen(final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        SnapshotMutationPolicy snapshotMutationPolicy;
        int i3;
        SnapshotMutationPolicy snapshotMutationPolicy2;
        MutableState mutableState;
        int i4;
        int i5;
        int i6;
        final State state;
        boolean z;
        Composer composer2;
        int i7;
        ProactiveRuntime proactiveRuntime;
        Composer composer3;
        Map map;
        boolean z2;
        int i8;
        ProactiveRuntime proactiveRuntime2;
        final MutableState mutableState2;
        final MutableState mutableState3;
        final MutableState mutableState4;
        final MutableState mutableState5;
        final MutableState mutableState6;
        final MutableState mutableState7;
        final MutableState mutableState8;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-135256384);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-135256384, i2, -1, "com.wangzan101.mika.proactive.ProactiveScreen (ProactiveScreen.kt:76)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            MikaApp mikaApp = (MikaApp) applicationContext;
            final ProactiveRuntime proactive = mikaApp.getProactive();
            State stateCollectAsState = SnapshotStateKt.collectAsState(proactive.getEnabled(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(proactive.isConnected(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(proactive.getAllowed().getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(proactive.getInbox().getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState5 = SnapshotStateKt.collectAsState(proactive.getConsent(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState6 = SnapshotStateKt.collectAsState(proactive.getTriageState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState7 = SnapshotStateKt.collectAsState(proactive.getLearnState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState8 = SnapshotStateKt.collectAsState(proactive.getLearnLevel(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState9 = SnapshotStateKt.collectAsState(proactive.getLearnSensitive(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState10 = SnapshotStateKt.collectAsState(proactive.getLearnDigest(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState11 = SnapshotStateKt.collectAsState(proactive.getLearnOptOut(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState12 = SnapshotStateKt.collectAsState(proactive.getLearnHigh(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState13 = SnapshotStateKt.collectAsState(proactive.getLearnTopics(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState14 = SnapshotStateKt.collectAsState(proactive.getLearnContactsView(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState15 = SnapshotStateKt.collectAsState(proactive.getTriageLimit(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState16 = SnapshotStateKt.collectAsState(proactive.getAccessKnown(), Boolean.valueOf(proactive.accessKnownNow()), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState10 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(ProactiveScreen$lambda$0(stateCollectAsState));
            TriageConsent triageConsentProactiveScreen$lambda$4 = ProactiveScreen$lambda$4(stateCollectAsState5);
            Integer numValueOf = Integer.valueOf(ProactiveScreen$lambda$20(mutableState10));
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(proactive);
            ProactiveScreenKt$ProactiveScreen$1$1 proactiveScreenKt$ProactiveScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || proactiveScreenKt$ProactiveScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                proactiveScreenKt$ProactiveScreen$1$1RememberedValue = new ProactiveScreenKt$ProactiveScreen$1$1(proactive, stateCollectAsState, mutableState9, null);
                composerStartRestartGroup.updateRememberedValue(proactiveScreenKt$ProactiveScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, triageConsentProactiveScreen$lambda$4, numValueOf, (Function2) proactiveScreenKt$ProactiveScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState11 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState12 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(proactive);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProactiveScreenKt.ProactiveScreen$lambda$30$lambda$29(proactive, mutableState12, mutableState11, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Function1 function1 = (Function1) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState13 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState14 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(proactive.authorized()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final MutableState mutableState15 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                snapshotMutationPolicy = null;
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                snapshotMutationPolicy = null;
            }
            MutableState mutableState16 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            MutableState mutableState17 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.ProactiveScreen$lambda$47$lambda$46();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            composerStartRestartGroup.endReplaceGroup();
            int i9 = i2;
            MutableState mutableState18 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue11, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            MutableState mutableState19 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(proactive.getAllowed().getDirty()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            MutableState mutableState20 = (MutableState) objRememberedValue13;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            MutableState mutableState21 = (MutableState) objRememberedValue14;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            MutableState mutableState22 = (MutableState) objRememberedValue15;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            MutableState mutableState23 = (MutableState) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            MutableState mutableState24 = (MutableState) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.ProactiveScreen$lambda$69$lambda$68();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState25 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue18, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = PhoneServices.INSTANCE.of(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            PhoneServices phoneServices = (PhoneServices) objRememberedValue19;
            composerStartRestartGroup.endReplaceGroup();
            boolean z3 = (ProactiveScreen$lambda$74(SnapshotStateKt.collectAsState(phoneServices.getHub().getShell(), null, composerStartRestartGroup, 0, 1)) == null && Intrinsics.areEqual(ProactiveScreen$lambda$73(SnapshotStateKt.collectAsState(phoneServices.getShellControl().getStatus(), null, composerStartRestartGroup, 0, 1)), BuiltinShellStatus.NotPaired.INSTANCE)) ? false : true;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            MutableState mutableState26 = (MutableState) objRememberedValue20;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                i3 = 2;
                snapshotMutationPolicy2 = null;
                objRememberedValue21 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue21);
            } else {
                i3 = 2;
                snapshotMutationPolicy2 = null;
            }
            MutableState mutableState27 = (MutableState) objRememberedValue21;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue22 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy2, snapshotMutationPolicy2, i3, snapshotMutationPolicy2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            MutableState mutableState28 = (MutableState) objRememberedValue22;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue23 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue23).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Boolean boolValueOf2 = Boolean.valueOf(ProactiveScreen$lambda$1(stateCollectAsState2));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(proactive);
            ProactiveScreenKt$ProactiveScreen$2$1 proactiveScreenKt$ProactiveScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || proactiveScreenKt$ProactiveScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                proactiveScreenKt$ProactiveScreen$2$1RememberedValue = new ProactiveScreenKt$ProactiveScreen$2$1(proactive, mutableState15, null);
                composerStartRestartGroup.updateRememberedValue(proactiveScreenKt$ProactiveScreen$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) proactiveScreenKt$ProactiveScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(proactive);
            Object objRememberedValue24 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue24 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProactiveScreenKt.ProactiveScreen$lambda$88$lambda$87(proactive, mutableState15, mutableState10, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            }
            composerStartRestartGroup.endReplaceGroup();
            LifecycleEffectKt.LifecycleResumeEffect(unit, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue24, composerStartRestartGroup, 6, 2);
            Unit unit2 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(mikaApp);
            ProactiveScreenKt$ProactiveScreen$4$1 proactiveScreenKt$ProactiveScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || proactiveScreenKt$ProactiveScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState16;
                proactiveScreenKt$ProactiveScreen$4$1RememberedValue = new ProactiveScreenKt$ProactiveScreen$4$1(mikaApp, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(proactiveScreenKt$ProactiveScreen$4$1RememberedValue);
            } else {
                mutableState = mutableState16;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) proactiveScreenKt$ProactiveScreen$4$1RememberedValue, composerStartRestartGroup, 6);
            Map map2 = MapsKt.toMap(ProactiveScreen$lambda$41(mutableState));
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue25 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue25 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            }
            MutableState mutableState29 = (MutableState) objRememberedValue25;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1132228112);
            if (ProactiveScreen$lambda$0(stateCollectAsState)) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue26 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue26 = proactive.usageVersion();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
                }
                composerStartRestartGroup.endReplaceGroup();
                i4 = 0;
                Long lValueOf = Long.valueOf(ProactiveScreen$lambda$94(SnapshotStateKt.collectAsState((StateFlow) objRememberedValue26, null, composerStartRestartGroup, 0, 1)));
                composerStartRestartGroup.startReplaceGroup(5004770);
                ProactiveScreenKt$ProactiveScreen$5$1 proactiveScreenKt$ProactiveScreen$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (proactiveScreenKt$ProactiveScreen$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    proactiveScreenKt$ProactiveScreen$5$1RememberedValue = new ProactiveScreenKt$ProactiveScreen$5$1(mutableState29, null);
                    composerStartRestartGroup.updateRememberedValue(proactiveScreenKt$ProactiveScreen$5$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) proactiveScreenKt$ProactiveScreen$5$1RememberedValue, composerStartRestartGroup, 0);
            } else {
                i4 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean zProactiveScreen$lambda$0 = ProactiveScreen$lambda$0(stateCollectAsState);
            int iProactiveScreen$lambda$91 = ProactiveScreen$lambda$91(mutableState29);
            TriageState triageStateProactiveScreen$lambda$5 = ProactiveScreen$lambda$5(stateCollectAsState6);
            LearnState learnStateProactiveScreen$lambda$6 = ProactiveScreen$lambda$6(stateCollectAsState7);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged2 = composerStartRestartGroup.changed(iProactiveScreen$lambda$91) | composerStartRestartGroup.changed(zProactiveScreen$lambda$0) | composerStartRestartGroup.changed(triageStateProactiveScreen$lambda$5) | composerStartRestartGroup.changed(learnStateProactiveScreen$lambda$6);
            Object objRememberedValue27 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue27 = ProactiveScreen$lambda$0(stateCollectAsState) ? proactive.triageUsage() : TuplesKt.to(0L, 0L);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue27);
            }
            Pair pair = (Pair) objRememberedValue27;
            composerStartRestartGroup.endReplaceGroup();
            long jLongValue = ((Number) pair.component1()).longValue();
            long jLongValue2 = ((Number) pair.component2()).longValue();
            if (!ProactiveScreen$lambda$0(stateCollectAsState) || ProactiveBudget.INSTANCE.exhausted(jLongValue, jLongValue2, ProactiveScreen$lambda$14(stateCollectAsState15)) == null) {
                i5 = i4;
                i6 = 1849434622;
            } else {
                i6 = 1849434622;
                i5 = 1;
            }
            composerStartRestartGroup.startReplaceGroup(i6);
            Object objRememberedValue28 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue28 = android.text.format.DateFormat.getTimeFormat(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue28);
            }
            DateFormat dateFormat = (DateFormat) objRememberedValue28;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(i6);
            Object objRememberedValue29 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue29 = android.text.format.DateFormat.getMediumDateFormat(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue29);
            }
            DateFormat dateFormat2 = (DateFormat) objRememberedValue29;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr3 = new Object[i4];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue30 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue30 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.ProactiveScreen$lambda$100$lambda$99();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue30);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState30 = mutableState;
            final MutableState mutableState31 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue30, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(-1132206870);
            if (!ProactiveScreen$lambda$101(mutableState31)) {
                composerStartRestartGroup.endReplaceGroup();
                PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.proactive_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(1357797017, true, new AnonymousClass9(proactive, TriageGate.INSTANCE.of(true, ProactiveScreen$lambda$4(stateCollectAsState5), ProactiveScreen$lambda$17(mutableState9)), i5, map2, dateFormat, dateFormat2, function1, stateCollectAsState, z3, stateCollectAsState16, mutableState15, context, mutableState28, mutableState27, mutableState26, mutableState9, mutableState12, mutableState11, stateCollectAsState5, stateCollectAsState6, stateCollectAsState2, stateCollectAsState4, mutableState31, stateCollectAsState13, stateCollectAsState14, stateCollectAsState9, stateCollectAsState10, jLongValue, jLongValue2, stateCollectAsState8, mutableState21, mutableState23, mutableState24, mutableState22, stateCollectAsState7, stateCollectAsState15, mutableState14, mutableState13, stateCollectAsState3, mutableState20, mutableState18, mutableState19, stateCollectAsState11, stateCollectAsState12, mutableState17, mutableState30, mutableState25), composerStartRestartGroup, 54), composerStartRestartGroup, ((i9 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                final TriageTarget triageTargetProactiveScreen$lambda$24 = ProactiveScreen$lambda$24(mutableState11);
                composerStartRestartGroup.startReplaceGroup(-1131945533);
                if (triageTargetProactiveScreen$lambda$24 == null) {
                    composer2 = composerStartRestartGroup;
                    state = stateCollectAsState8;
                    z = true;
                } else {
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    Object objRememberedValue31 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue31 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$108$lambda$107$lambda$106(mutableState11);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue31);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    state = stateCollectAsState8;
                    z = true;
                    composer2 = composerStartRestartGroup;
                    DialogKt.MikaDialog((Function0) objRememberedValue31, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$784347027$app_release(), ComposableLambdaKt.rememberComposableLambda(-1318106476, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$10$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i10) {
                            if ((i10 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1318106476, i10, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:311)");
                            }
                            TextKt.m2375Text4IGK_g(ProactiveScreenKt.consentText(triageTargetProactiveScreen$lambda$24, ProactiveScreenKt.ProactiveScreen$lambda$9(stateCollectAsState10), ProactiveScreenKt.ProactiveScreen$lambda$7(state), composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(874407317, true, new ProactiveScreenKt$ProactiveScreen$10$3(proactive, triageTargetProactiveScreen$lambda$24, mutableState12, mutableState11), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1228046186, true, new ProactiveScreenKt$ProactiveScreen$10$4(mutableState11), composerStartRestartGroup, 54), null, composer2, 224646, 66);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1131921790);
                if (ProactiveScreen$lambda$32(mutableState13)) {
                    String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_triage_budget_title, composer2, 0);
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_triage_budget_sub, new Object[]{Integer.valueOf((int) ProactiveBudget.INSTANCE.callLimit(ProactiveScreen$lambda$14(stateCollectAsState15))), 80}, composer2, 0);
                    Long lValueOf2 = Long.valueOf(ProactiveScreen$lambda$14(stateCollectAsState15));
                    String strProactiveScreen$lambda$35 = ProactiveScreen$lambda$35(mutableState14);
                    composer2.startReplaceGroup(r12);
                    Object objRememberedValue32 = composer2.rememberedValue();
                    if (objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue32 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ProactiveScreenKt.ProactiveScreen$lambda$110$lambda$109(mutableState14, (String) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    }
                    Function1 function2 = (Function1) objRememberedValue32;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChangedInstance5 = composer2.changedInstance(proactive);
                    Object objRememberedValue33 = composer2.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue33 == Composer.INSTANCE.getEmpty()) {
                        mutableState8 = mutableState13;
                        objRememberedValue33 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ProactiveScreenKt.ProactiveScreen$lambda$113$lambda$112(proactive, mutableState8, (Long) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue33);
                    } else {
                        mutableState8 = mutableState13;
                    }
                    Function1 function3 = (Function1) objRememberedValue33;
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(5004770);
                    Object objRememberedValue34 = composer2.rememberedValue();
                    if (objRememberedValue34 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue34 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$115$lambda$114(mutableState8);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue34);
                    }
                    composer2.endReplaceGroup();
                    TokenBudgetDialogKt.TokenBudgetDialog(strStringResource, strStringResource2, lValueOf2, strProactiveScreen$lambda$35, function2, function3, (Function0) objRememberedValue34, null, BUDGET_PRESETS, false, composer2, 806903808, 128);
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1131899519);
                if (ProactiveScreen$lambda$76(mutableState26)) {
                    composer2.startReplaceGroup(r12);
                    Object objRememberedValue35 = composer2.rememberedValue();
                    if (objRememberedValue35 == Composer.INSTANCE.getEmpty()) {
                        mutableState7 = mutableState26;
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$117$lambda$116(mutableState7);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    } else {
                        mutableState7 = mutableState26;
                    }
                    composer2.endReplaceGroup();
                    composer3 = composer2;
                    proactiveRuntime = proactive;
                    i8 = 54;
                    map = map2;
                    z2 = z;
                    i7 = r12;
                    DialogKt.MikaDialog((Function0) objRememberedValue35, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8213getLambda$959964765$app_release(), ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$162314434$app_release(), ComposableLambdaKt.rememberComposableLambda(1284593633, z2, new AnonymousClass15(coroutineScope, proactive, mutableState7, mutableState27, mutableState28, mutableState15), composer3, 54), ComposableLambdaKt.rememberComposableLambda(-1888094464, z2, new AnonymousClass16(mutableState7), composer3, 54), null, composer3, 224646, 66);
                } else {
                    i7 = r12;
                    proactiveRuntime = proactive;
                    composer3 = composer2;
                    map = r19;
                    z2 = z;
                    i8 = 54;
                }
                composer3.endReplaceGroup();
                final String strProactiveScreen$lambda$51 = ProactiveScreen$lambda$51(mutableState19);
                composer3.startReplaceGroup(-1131856161);
                if (strProactiveScreen$lambda$51 != null) {
                    SourceTier sourceTierProactiveScreen$tierOf = ProactiveScreen$lambda$2(stateCollectAsState3).contains(strProactiveScreen$lambda$51) ? ProactiveScreen$tierOf(stateCollectAsState11, stateCollectAsState12, strProactiveScreen$lambda$51) : null;
                    composer3.startReplaceGroup(i7);
                    Object objRememberedValue36 = composer3.rememberedValue();
                    if (objRememberedValue36 == Composer.INSTANCE.getEmpty()) {
                        mutableState6 = mutableState19;
                        objRememberedValue36 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$120$lambda$119$lambda$118(mutableState6);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue36);
                    } else {
                        mutableState6 = mutableState19;
                    }
                    composer3.endReplaceGroup();
                    final Map map3 = map;
                    DialogKt.MikaDialog((Function0) objRememberedValue36, null, ComposableLambdaKt.rememberComposableLambda(-1201149232, z2, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$17$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i10) {
                            if ((i10 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1201149232, i10, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:370)");
                            }
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_tier_title, new Object[]{ProactiveScreenKt.ProactiveScreen$label(map3, strProactiveScreen$lambda$51)}, composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, i8), ComposableLambdaKt.rememberComposableLambda(2132192849, z2, new ProactiveScreenKt$ProactiveScreen$17$3(sourceTierProactiveScreen$tierOf, proactiveRuntime, strProactiveScreen$lambda$51, mutableState20, mutableState6), composer3, i8), ComposableLambdaKt.rememberComposableLambda(1170567634, z2, new ProactiveScreenKt$ProactiveScreen$17$4(mutableState6), composer3, i8), null, null, composer3, 28038, 98);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(-1131817445);
                if (ProactiveScreen$lambda$57(mutableState21)) {
                    composer3.startReplaceGroup(i7);
                    Object objRememberedValue37 = composer3.rememberedValue();
                    if (objRememberedValue37 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState21;
                        objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$122$lambda$121(mutableState5);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue37);
                    } else {
                        mutableState5 = mutableState21;
                    }
                    composer3.endReplaceGroup();
                    proactiveRuntime2 = proactiveRuntime;
                    DialogKt.MikaDialog((Function0) objRememberedValue37, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8210getLambda$1769452222$app_release(), ComposableLambdaKt.rememberComposableLambda(-647173023, z2, new AnonymousClass19(proactiveRuntime2, state, mutableState5), composer3, i8), ComposableLambdaKt.rememberComposableLambda(475106176, z2, new AnonymousClass20(mutableState5), composer3, i8), null, null, composer3, 28038, 98);
                } else {
                    proactiveRuntime2 = proactiveRuntime;
                }
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(-1131788952);
                if (ProactiveScreen$lambda$60(mutableState22)) {
                    composer3.startReplaceGroup(i7);
                    Object objRememberedValue38 = composer3.rememberedValue();
                    if (objRememberedValue38 == Composer.INSTANCE.getEmpty()) {
                        mutableState4 = mutableState22;
                        objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$124$lambda$123(mutableState4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue38);
                    } else {
                        mutableState4 = mutableState22;
                    }
                    composer3.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue38, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$1716027617$app_release(), ComposableSingletons$ProactiveScreenKt.INSTANCE.m8207getLambda$1456660480$app_release(), ComposableLambdaKt.rememberComposableLambda(-334381281, z2, new AnonymousClass22(proactiveRuntime2, mutableState4), composer3, i8), ComposableLambdaKt.rememberComposableLambda(787897918, z2, new AnonymousClass23(mutableState4), composer3, i8), null, composer3, 224646, 66);
                }
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(-1131765988);
                if (ProactiveScreen$lambda$63(mutableState23)) {
                    composer3.startReplaceGroup(i7);
                    Object objRememberedValue39 = composer3.rememberedValue();
                    if (objRememberedValue39 == Composer.INSTANCE.getEmpty()) {
                        mutableState3 = mutableState23;
                        objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$126$lambda$125(mutableState3);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue39);
                    } else {
                        mutableState3 = mutableState23;
                    }
                    composer3.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue39, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$906540160$app_release(), ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$2028819359$app_release(), ComposableLambdaKt.rememberComposableLambda(-1143868738, z2, new AnonymousClass25(proactiveRuntime2, mutableState3), composer3, i8), ComposableLambdaKt.rememberComposableLambda(-21589539, z2, new AnonymousClass26(mutableState3), composer3, i8), null, composer3, 224646, 66);
                }
                composer3.endReplaceGroup();
                if (ProactiveScreen$lambda$66(mutableState24)) {
                    composer3.startReplaceGroup(i7);
                    Object objRememberedValue40 = composer3.rememberedValue();
                    if (objRememberedValue40 == Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState24;
                        objRememberedValue40 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.ProactiveScreen$lambda$128$lambda$127(mutableState2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue40);
                    } else {
                        mutableState2 = mutableState24;
                    }
                    composer3.endReplaceGroup();
                    DialogKt.MikaDialog((Function0) objRememberedValue40, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$97052703$app_release(), ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$1219331902$app_release(), ComposableLambdaKt.rememberComposableLambda(-1953356195, z2, new AnonymousClass28(proactiveRuntime2, mutableState2), composer3, i8), ComposableLambdaKt.rememberComposableLambda(-831076996, z2, new AnonymousClass29(proactiveRuntime2, mutableState2), composer3, i8), null, composer3, 224646, 66);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean zChanged3 = composerStartRestartGroup.changed(mutableState31);
                Object objRememberedValue41 = composerStartRestartGroup.rememberedValue();
                if (zChanged3 || objRememberedValue41 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue41 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.ProactiveScreen$lambda$104$lambda$103(mutableState31);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue41);
                }
                composerStartRestartGroup.endReplaceGroup();
                ProactiveLearnScreenKt.ProactiveLearnScreen((Function0) objRememberedValue41, composerStartRestartGroup, 0);
                Unit unit7 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ProactiveScreenKt.ProactiveScreen$lambda$105(onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveScreenKt.ProactiveScreen$lambda$129(onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriageTarget ProactiveScreen$lambda$17(MutableState<TriageTarget> mutableState) {
        return mutableState.getValue();
    }

    private static final int ProactiveScreen$lambda$20(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void ProactiveScreen$lambda$21(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final TriageTarget ProactiveScreen$lambda$24(MutableState<TriageTarget> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$27(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$30$lambda$29(ProactiveRuntime proactiveRuntime, MutableState mutableState, MutableState mutableState2, boolean z) {
        if (!z) {
            ProactiveRuntime.setEnabled$default(proactiveRuntime, false, null, 2, null);
        } else {
            TriageTarget triageTarget = proactiveRuntime.triageTarget();
            if (triageTarget == null) {
                ProactiveRuntime.setEnabled$default(proactiveRuntime, true, null, 2, null);
            } else {
                ProactiveScreen$lambda$28(mutableState, true);
                mutableState2.setValue(triageTarget);
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean ProactiveScreen$lambda$32(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ProactiveScreen$lambda$35(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$38(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$39(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Pair<String, String>> ProactiveScreen$lambda$41(MutableState<List<Pair<String, String>>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProactiveScreen$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProactiveScreen$lambda$47$lambda$46() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$48(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ProactiveScreen$lambda$51(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$54(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$55(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProactiveScreen$lambda$57(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$58(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProactiveScreen$lambda$60(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$61(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProactiveScreen$lambda$63(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$64(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProactiveScreen$lambda$66(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$67(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProactiveScreen$lambda$69$lambda$68() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$70(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProactiveScreen$lambda$76(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$77(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$79(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$80(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer ProactiveScreen$lambda$82(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult ProactiveScreen$lambda$88$lambda$87(ProactiveRuntime proactiveRuntime, MutableState mutableState, MutableState mutableState2, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        ProactiveScreen$lambda$39(mutableState, proactiveRuntime.authorized());
        ProactiveScreen$lambda$21(mutableState2, ProactiveScreen$lambda$20(mutableState2) + 1);
        proactiveRuntime.onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveScreenKt.ProactiveScreen$lambda$88$lambda$87$lambda$85((LearnRunner) obj);
            }
        });
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$lambda$88$lambda$87$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$88$lambda$87$lambda$85(LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        onLearn.open();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProactiveScreen$label(Map<String, String> map, String str) {
        String str2 = map.get(str);
        return str2 == null ? str : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SourceTier ProactiveScreen$tierOf(State<? extends Set<String>> state, State<? extends Set<String>> state2, String str) {
        if (ProactiveScreen$lambda$10(state).contains(str)) {
            return SourceTier.Low;
        }
        return ProactiveScreen$lambda$11(state2).contains(str) ? SourceTier.High : SourceTier.Mid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ProactiveScreen$lambda$91(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$92(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState ProactiveScreen$lambda$100$lambda$99() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean ProactiveScreen$lambda$101(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$102(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$104$lambda$103(MutableState mutableState) {
        ProactiveScreen$lambda$102(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ State<Boolean> $accessKnown$delegate;
        final /* synthetic */ MutableState<Boolean> $addingApps$delegate;
        final /* synthetic */ State<Set<String>> $allowed$delegate;
        final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
        final /* synthetic */ MutableState<Boolean> $authorized$delegate;
        final /* synthetic */ boolean $budgetOut;
        final /* synthetic */ long $calls;
        final /* synthetic */ MutableState<Boolean> $confirmDigestOn$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmEnables$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmGrant$delegate;
        final /* synthetic */ MutableState<TriageTarget> $confirmModel$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmSensitiveOff$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmSensitiveOn$delegate;
        final /* synthetic */ State<Boolean> $connected$delegate;
        final /* synthetic */ State<TriageConsent> $consent$delegate;
        final /* synthetic */ State<ContactsView> $contactsView$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $customBudget$delegate;
        final /* synthetic */ DateFormat $dateFormat;
        final /* synthetic */ MutableState<Boolean> $diagOpen$delegate;
        final /* synthetic */ State<Boolean> $digestOn$delegate;
        final /* synthetic */ MutableState<Boolean> $editingBudget$delegate;
        final /* synthetic */ State<Boolean> $enabled$delegate;
        final /* synthetic */ TriageGate $gate;
        final /* synthetic */ MutableState<Integer> $grantMessage$delegate;
        final /* synthetic */ MutableState<Boolean> $granting$delegate;
        final /* synthetic */ boolean $helperUsable;
        final /* synthetic */ State<Set<String>> $high$delegate;
        final /* synthetic */ State<NoticeInbox.Snapshot> $inbox$delegate;
        final /* synthetic */ MutableState<Boolean> $knownOpen$delegate;
        final /* synthetic */ Map<String, String> $labels;
        final /* synthetic */ State<LearnState> $learnState$delegate;
        final /* synthetic */ State<LearnLevel> $level$delegate;
        final /* synthetic */ State<Long> $limit$delegate;
        final /* synthetic */ State<Set<String>> $optOut$delegate;
        final /* synthetic */ MutableState<String> $pickApp$delegate;
        final /* synthetic */ MutableState<Boolean> $pickLevel$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;
        final /* synthetic */ MutableState<String> $search$delegate;
        final /* synthetic */ State<Boolean> $sensitiveOn$delegate;
        final /* synthetic */ MutableState<TriageTarget> $target$delegate;
        final /* synthetic */ DateFormat $timeFormat;
        final /* synthetic */ Function1<Boolean, Unit> $toggle;
        final /* synthetic */ long $tokens;
        final /* synthetic */ State<List<ObservedTopic>> $topics$delegate;
        final /* synthetic */ State<TriageState> $triage$delegate;
        final /* synthetic */ MutableState<Boolean> $unsaved$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass9(ProactiveRuntime proactiveRuntime, TriageGate triageGate, boolean z, Map<String, String> map, DateFormat dateFormat, DateFormat dateFormat2, Function1<? super Boolean, Unit> function1, State<Boolean> state, boolean z2, State<Boolean> state2, MutableState<Boolean> mutableState, Context context, MutableState<Integer> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<TriageTarget> mutableState5, MutableState<Boolean> mutableState6, MutableState<TriageTarget> mutableState7, State<TriageConsent> state3, State<TriageState> state4, State<Boolean> state5, State<NoticeInbox.Snapshot> state6, MutableState<Boolean> mutableState8, State<? extends List<ObservedTopic>> state7, State<ContactsView> state8, State<Boolean> state9, State<Boolean> state10, long j, long j2, State<? extends LearnLevel> state11, MutableState<Boolean> mutableState9, MutableState<Boolean> mutableState10, MutableState<Boolean> mutableState11, MutableState<Boolean> mutableState12, State<LearnState> state12, State<Long> state13, MutableState<String> mutableState13, MutableState<Boolean> mutableState14, State<? extends Set<String>> state14, MutableState<Boolean> mutableState15, MutableState<Boolean> mutableState16, MutableState<String> mutableState17, State<? extends Set<String>> state15, State<? extends Set<String>> state16, MutableState<String> mutableState18, MutableState<List<Pair<String, String>>> mutableState19, MutableState<Boolean> mutableState20) {
            this.$runtime = proactiveRuntime;
            this.$gate = triageGate;
            this.$budgetOut = z;
            this.$labels = map;
            this.$timeFormat = dateFormat;
            this.$dateFormat = dateFormat2;
            this.$toggle = function1;
            this.$enabled$delegate = state;
            this.$helperUsable = z2;
            this.$accessKnown$delegate = state2;
            this.$authorized$delegate = mutableState;
            this.$context = context;
            this.$grantMessage$delegate = mutableState2;
            this.$granting$delegate = mutableState3;
            this.$confirmGrant$delegate = mutableState4;
            this.$target$delegate = mutableState5;
            this.$confirmEnables$delegate = mutableState6;
            this.$confirmModel$delegate = mutableState7;
            this.$consent$delegate = state3;
            this.$triage$delegate = state4;
            this.$connected$delegate = state5;
            this.$inbox$delegate = state6;
            this.$knownOpen$delegate = mutableState8;
            this.$topics$delegate = state7;
            this.$contactsView$delegate = state8;
            this.$sensitiveOn$delegate = state9;
            this.$digestOn$delegate = state10;
            this.$tokens = j;
            this.$calls = j2;
            this.$level$delegate = state11;
            this.$pickLevel$delegate = mutableState9;
            this.$confirmSensitiveOn$delegate = mutableState10;
            this.$confirmSensitiveOff$delegate = mutableState11;
            this.$confirmDigestOn$delegate = mutableState12;
            this.$learnState$delegate = state12;
            this.$limit$delegate = state13;
            this.$customBudget$delegate = mutableState13;
            this.$editingBudget$delegate = mutableState14;
            this.$allowed$delegate = state14;
            this.$unsaved$delegate = mutableState15;
            this.$addingApps$delegate = mutableState16;
            this.$pickApp$delegate = mutableState17;
            this.$optOut$delegate = state15;
            this.$high$delegate = state16;
            this.$search$delegate = mutableState18;
            this.$apps$delegate = mutableState19;
            this.$diagOpen$delegate = mutableState20;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<Boolean> $accessKnown$delegate;
            final /* synthetic */ MutableState<Boolean> $authorized$delegate;
            final /* synthetic */ boolean $budgetOut;
            final /* synthetic */ MutableState<Boolean> $confirmEnables$delegate;
            final /* synthetic */ MutableState<Boolean> $confirmGrant$delegate;
            final /* synthetic */ MutableState<TriageTarget> $confirmModel$delegate;
            final /* synthetic */ State<Boolean> $connected$delegate;
            final /* synthetic */ State<TriageConsent> $consent$delegate;
            final /* synthetic */ Context $context;
            final /* synthetic */ State<Boolean> $enabled$delegate;
            final /* synthetic */ TriageGate $gate;
            final /* synthetic */ MutableState<Integer> $grantMessage$delegate;
            final /* synthetic */ MutableState<Boolean> $granting$delegate;
            final /* synthetic */ boolean $helperUsable;
            final /* synthetic */ State<NoticeInbox.Snapshot> $inbox$delegate;
            final /* synthetic */ MutableState<TriageTarget> $target$delegate;
            final /* synthetic */ Function1<Boolean, Unit> $toggle;
            final /* synthetic */ State<TriageState> $triage$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super Boolean, Unit> function1, State<Boolean> state, boolean z, TriageGate triageGate, boolean z2, State<Boolean> state2, MutableState<Boolean> mutableState, Context context, MutableState<Integer> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<TriageTarget> mutableState5, MutableState<Boolean> mutableState6, MutableState<TriageTarget> mutableState7, State<TriageConsent> state3, State<TriageState> state4, State<Boolean> state5, State<NoticeInbox.Snapshot> state6) {
                this.$toggle = function1;
                this.$enabled$delegate = state;
                this.$helperUsable = z;
                this.$gate = triageGate;
                this.$budgetOut = z2;
                this.$accessKnown$delegate = state2;
                this.$authorized$delegate = mutableState;
                this.$context = context;
                this.$grantMessage$delegate = mutableState2;
                this.$granting$delegate = mutableState3;
                this.$confirmGrant$delegate = mutableState4;
                this.$target$delegate = mutableState5;
                this.$confirmEnables$delegate = mutableState6;
                this.$confirmModel$delegate = mutableState7;
                this.$consent$delegate = state3;
                this.$triage$delegate = state4;
                this.$connected$delegate = state5;
                this.$inbox$delegate = state6;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Function1 function1, State state) {
                function1.invoke(Boolean.valueOf(!ProactiveScreenKt.ProactiveScreen$lambda$0(state)));
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: ProactiveScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {
                final /* synthetic */ Context $context;

                AnonymousClass3(Context context) {
                    this.$context = context;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(final RowScope ListRow, Composer composer, int i) {
                    int i2;
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i & 6) == 0) {
                        i2 = i | (composer.changed(ListRow) ? 4 : 2);
                    } else {
                        i2 = i;
                    }
                    if ((i2 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(619679201, i2, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:180)");
                    }
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance = ((i2 & 14) == 4) | composer.changedInstance(this.$context);
                    final Context context = this.$context;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.AnonymousClass9.AnonymousClass1.AnonymousClass3.invoke$lambda$2$lambda$1(ListRow, context);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8206getLambda$1373596796$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1(RowScope rowScope, Context context) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        context.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS").addFlags(268435456));
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
                ProactiveScreenKt.ProactiveScreen$lambda$77(mutableState, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
                TriageTarget triageTargetProactiveScreen$lambda$17 = ProactiveScreenKt.ProactiveScreen$lambda$17(mutableState);
                if (triageTargetProactiveScreen$lambda$17 == null) {
                    return null;
                }
                ProactiveScreenKt.ProactiveScreen$lambda$28(mutableState2, false);
                ProactiveScreenKt.ProactiveScreen$lambda$25(mutableState3, triageTargetProactiveScreen$lambda$17);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$9, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ProactiveScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C02249 implements Function3<RowScope, Composer, Integer, Unit> {
                final /* synthetic */ Function0<Unit> $ask;

                C02249(Function0<Unit> function0) {
                    this.$ask = function0;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function0 function0) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer, int i) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i & 17) == 16 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1086450401, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:203)");
                    }
                    composer.startReplaceGroup(5004770);
                    final Function0<Unit> function0 = this.$ask;
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$9$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.AnonymousClass9.AnonymousClass1.C02249.invoke$lambda$1$lambda$0(function0);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "proactive-reconfirm"), false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$1215240898$app_release(), composer, 805306422, TarConstants.XSTAR_MAGIC_OFFSET);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9(Function0 function0) {
                function0.invoke();
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-518984986, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:172)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_switch, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$toggle) | composer.changed(this.$enabled$delegate);
                final Function1<Boolean, Unit> function1 = this.$toggle;
                final State<Boolean> state = this.$enabled$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass1.invoke$lambda$1$lambda$0(function1, state);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final Function1<Boolean, Unit> function2 = this.$toggle;
                final State<Boolean> state2 = this.$enabled$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-529194651, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt.ProactiveScreen.9.1.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-529194651, i2, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:173)");
                        }
                        ControlsKt.MikaSwitch(ProactiveScreenKt.ProactiveScreen$lambda$0(state2), function2, TestTagKt.testTag(Modifier.INSTANCE, "proactive-switch"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 7668);
                if (ProactiveScreenKt.ProactiveScreen$lambda$0(this.$enabled$delegate)) {
                    if (!ProactiveScreenKt.ProactiveScreen$lambda$15(this.$accessKnown$delegate)) {
                        composer.startReplaceGroup(-528354747);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_status_access, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
                        composer.endReplaceGroup();
                    } else if (!ProactiveScreenKt.ProactiveScreen$lambda$38(this.$authorized$delegate)) {
                        composer.startReplaceGroup(800999129);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_listener, new Object[]{StringResources_androidKt.stringResource(R.string.proactive_state_unauthorized, composer, 0)}, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(619679201, true, new AnonymousClass3(this.$context), composer, 54), composer, 6, 3072, 8188);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_helper_grant, composer, 0);
                        Integer numProactiveScreen$lambda$82 = ProactiveScreenKt.ProactiveScreen$lambda$82(this.$grantMessage$delegate);
                        Function0 function0 = null;
                        if (numProactiveScreen$lambda$82 == null) {
                            numProactiveScreen$lambda$82 = Integer.valueOf(R.string.proactive_helper_unavailable);
                            boolean z = this.$helperUsable;
                            numProactiveScreen$lambda$82.intValue();
                            if (z) {
                                numProactiveScreen$lambda$82 = null;
                            }
                        }
                        composer.startReplaceGroup(-528326624);
                        String strStringResource3 = numProactiveScreen$lambda$82 == null ? null : StringResources_androidKt.stringResource(numProactiveScreen$lambda$82.intValue(), composer, 0);
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-528324600);
                        if (this.$helperUsable && !ProactiveScreenKt.ProactiveScreen$lambda$79(this.$granting$delegate)) {
                            composer.startReplaceGroup(5004770);
                            final MutableState<Boolean> mutableState = this.$confirmGrant$delegate;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ProactiveScreenKt.AnonymousClass9.AnonymousClass1.invoke$lambda$5$lambda$4(mutableState);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            function0 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                        }
                        composer.endReplaceGroup();
                        final MutableState<Boolean> mutableState2 = this.$granting$delegate;
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource2, strStringResource3, false, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-327749544, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt.ProactiveScreen.9.1.7
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-327749544, i2, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:192)");
                                }
                                if (ProactiveScreenKt.ProactiveScreen$lambda$79(mutableState2)) {
                                    ProgressIndicatorKt.m2049CircularProgressIndicatorLxG7B9w(TestTagKt.testTag(SizeKt.m728size3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(20)), "proactive-helper-grant-busy"), 0L, Dp.m6302constructorimpl(2), 0L, 0, composer2, 390, 26);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 7672);
                        composer.endReplaceGroup();
                    } else if (this.$gate == TriageGate.NoModel) {
                        composer.startReplaceGroup(-528314265);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_triage_no_model, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
                        composer.endReplaceGroup();
                    } else if (this.$gate == TriageGate.NeedsConsent) {
                        composer.startReplaceGroup(802259124);
                        composer.startReplaceGroup(-1746271574);
                        final MutableState<TriageTarget> mutableState3 = this.$target$delegate;
                        final MutableState<Boolean> mutableState4 = this.$confirmEnables$delegate;
                        final MutableState<TriageTarget> mutableState5 = this.$confirmModel$delegate;
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveScreenKt.AnonymousClass9.AnonymousClass1.invoke$lambda$8$lambda$7(mutableState3, mutableState4, mutableState5);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        final Function0 function3 = (Function0) objRememberedValue3;
                        composer.endReplaceGroup();
                        String strStringResource4 = StringResources_androidKt.stringResource(ProactiveScreenKt.ProactiveScreen$lambda$4(this.$consent$delegate) == null ? R.string.proactive_status_consent : R.string.proactive_triage_reconfirm, composer, 0);
                        composer.startReplaceGroup(5004770);
                        Object objRememberedValue4 = composer.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$1$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveScreenKt.AnonymousClass9.AnonymousClass1.invoke$lambda$10$lambda$9(function3);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue4);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource4, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue4, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1086450401, true, new C02249(function3), composer, 54), composer, 805306374, 3072, 7676);
                        composer.endReplaceGroup();
                    } else if (this.$budgetOut) {
                        composer.startReplaceGroup(-528290870);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_learn_state_budget, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
                        composer.endReplaceGroup();
                    } else if (ProactiveScreenKt.ProactiveScreen$lambda$5(this.$triage$delegate).getStatus() == TriageStatus.Unreachable) {
                        composer.startReplaceGroup(-528285360);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_triage_state_unreachable, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
                        composer.endReplaceGroup();
                    } else if (ProactiveScreenKt.ProactiveScreen$lambda$1(this.$connected$delegate)) {
                        composer.startReplaceGroup(-528277738);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_status_working, new Object[]{Integer.valueOf(ProactiveScreenKt.ProactiveScreen$lambda$3(this.$inbox$delegate).getReceived())}, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-528281966);
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_listener, new Object[]{StringResources_androidKt.stringResource(R.string.proactive_state_unbound, composer, 0)}, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
                        composer.endReplaceGroup();
                    }
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$2, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<ContactsView> $contactsView$delegate;
            final /* synthetic */ MutableState<Boolean> $knownOpen$delegate;
            final /* synthetic */ State<List<ObservedTopic>> $topics$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(MutableState<Boolean> mutableState, State<? extends List<ObservedTopic>> state, State<ContactsView> state2) {
                this.$knownOpen$delegate = mutableState;
                this.$topics$delegate = state;
                this.$contactsView$delegate = state2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1319388751, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:218)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_title, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_known_sub, new Object[]{Integer.valueOf(ProactiveScreenKt.ProactiveScreen$lambda$12(this.$topics$delegate).size()), Integer.valueOf(ProactiveScreenKt.ProactiveScreen$lambda$13(this.$contactsView$delegate).getContacts().size())}, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$knownOpen$delegate);
                final MutableState<Boolean> mutableState = this.$knownOpen$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$97835278$app_release(), composer, 3078, 3072, 7664);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                ProactiveScreenKt.ProactiveScreen$lambda$102(mutableState, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$3, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ long $calls;
            final /* synthetic */ MutableState<Boolean> $confirmDigestOn$delegate;
            final /* synthetic */ MutableState<Boolean> $confirmSensitiveOff$delegate;
            final /* synthetic */ MutableState<Boolean> $confirmSensitiveOn$delegate;
            final /* synthetic */ MutableState<String> $customBudget$delegate;
            final /* synthetic */ State<Boolean> $digestOn$delegate;
            final /* synthetic */ MutableState<Boolean> $editingBudget$delegate;
            final /* synthetic */ State<LearnState> $learnState$delegate;
            final /* synthetic */ State<LearnLevel> $level$delegate;
            final /* synthetic */ State<Long> $limit$delegate;
            final /* synthetic */ MutableState<Boolean> $pickLevel$delegate;
            final /* synthetic */ ProactiveRuntime $runtime;
            final /* synthetic */ State<Boolean> $sensitiveOn$delegate;
            final /* synthetic */ long $tokens;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(State<Boolean> state, ProactiveRuntime proactiveRuntime, State<Boolean> state2, long j, long j2, State<? extends LearnLevel> state3, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, State<LearnState> state4, State<Long> state5, MutableState<String> mutableState5, MutableState<Boolean> mutableState6) {
                this.$sensitiveOn$delegate = state;
                this.$runtime = proactiveRuntime;
                this.$digestOn$delegate = state2;
                this.$tokens = j;
                this.$calls = j2;
                this.$level$delegate = state3;
                this.$pickLevel$delegate = mutableState;
                this.$confirmSensitiveOn$delegate = mutableState2;
                this.$confirmSensitiveOff$delegate = mutableState3;
                this.$confirmDigestOn$delegate = mutableState4;
                this.$learnState$delegate = state4;
                this.$limit$delegate = state5;
                this.$customBudget$delegate = mutableState5;
                this.$editingBudget$delegate = mutableState6;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                ProactiveScreenKt.ProactiveScreen$lambda$58(mutableState, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, MutableState mutableState2, boolean z) {
                if (z) {
                    ProactiveScreenKt.ProactiveScreen$lambda$64(mutableState, true);
                } else {
                    ProactiveScreenKt.ProactiveScreen$lambda$67(mutableState2, true);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(Function1 function1, State state) {
                function1.invoke(Boolean.valueOf(!ProactiveScreenKt.ProactiveScreen$lambda$8(state)));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6(ProactiveRuntime proactiveRuntime, MutableState mutableState, boolean z) {
                if (z) {
                    ProactiveScreenKt.ProactiveScreen$lambda$61(mutableState, true);
                } else {
                    proactiveRuntime.setLearnDigest(false);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$9$lambda$8(Function1 function1, State state) {
                function1.invoke(Boolean.valueOf(!ProactiveScreenKt.ProactiveScreen$lambda$9(state)));
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                String strStringResource;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2028411602, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:229)");
                }
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_learn_level, composer, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(ProactiveScreenKt.levelDesc(ProactiveScreenKt.ProactiveScreen$lambda$7(this.$level$delegate)), composer, 0);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState = this.$pickLevel$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                final State<LearnLevel> state = this.$level$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource2, null, true, 0L, null, null, null, 0L, function0, null, 0, strStringResource3, ComposableLambdaKt.rememberComposableLambda(1045002221, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt.ProactiveScreen.9.3.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1045002221, i2, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:230)");
                        }
                        RowsKt.RowValue(StringResources_androidKt.stringResource(ProactiveScreenKt.levelName(ProactiveScreenKt.ProactiveScreen$lambda$7(state)), composer2, 0), null, composer2, 0, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 805309446, 3072, 3572);
                composer.startReplaceGroup(-1633490746);
                final MutableState<Boolean> mutableState2 = this.$confirmSensitiveOn$delegate;
                final MutableState<Boolean> mutableState3 = this.$confirmSensitiveOff$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass3.invoke$lambda$3$lambda$2(mutableState2, mutableState3, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                final Function1 function1 = (Function1) objRememberedValue2;
                composer.endReplaceGroup();
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive, composer, 0);
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_sub, composer, 0);
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$sensitiveOn$delegate);
                final State<Boolean> state2 = this.$sensitiveOn$delegate;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass3.invoke$lambda$5$lambda$4(function1, state2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                final State<Boolean> state3 = this.$sensitiveOn$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource4, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, strStringResource5, ComposableLambdaKt.rememberComposableLambda(1177161124, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt.ProactiveScreen.9.3.4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1177161124, i2, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:238)");
                        }
                        ControlsKt.MikaSwitch(ProactiveScreenKt.ProactiveScreen$lambda$8(state3), function1, TestTagKt.testTag(Modifier.INSTANCE, "proactive-learn-sensitive"), false, composer2, 432, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 3580);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$runtime);
                final ProactiveRuntime proactiveRuntime = this.$runtime;
                final MutableState<Boolean> mutableState4 = this.$confirmDigestOn$delegate;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$3$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass3.invoke$lambda$7$lambda$6(proactiveRuntime, mutableState4, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                final Function1 function2 = (Function1) objRememberedValue4;
                composer.endReplaceGroup();
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.proactive_learn_digest_switch, composer, 0);
                if (ProactiveScreenKt.ProactiveScreen$lambda$9(this.$digestOn$delegate)) {
                    composer.startReplaceGroup(611639316);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_digest_on, new Object[]{Integer.valueOf(ProactiveScreenKt.ProactiveScreen$lambda$6(this.$learnState$delegate).getJournal())}, composer, 0);
                } else {
                    composer.startReplaceGroup(611641729);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_digest_sub, composer, 0);
                }
                composer.endReplaceGroup();
                String str = strStringResource;
                composer.startReplaceGroup(-1633490746);
                boolean zChanged2 = composer.changed(function2) | composer.changed(this.$digestOn$delegate);
                final State<Boolean> state4 = this.$digestOn$delegate;
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$3$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass3.invoke$lambda$9$lambda$8(function2, state4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                composer.endReplaceGroup();
                final State<Boolean> state5 = this.$digestOn$delegate;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource6, str, false, 0L, null, null, null, 0L, (Function0) objRememberedValue5, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1627237467, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt.ProactiveScreen.9.3.6
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1627237467, i2, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:247)");
                        }
                        ControlsKt.MikaSwitch(ProactiveScreenKt.ProactiveScreen$lambda$9(state5), function2, TestTagKt.testTag(Modifier.INSTANCE, "proactive-learn-digest"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 7672);
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.proactive_triage_budget, new Object[]{TokenBudgetDialogKt.tokenBudgetNumber(this.$tokens), TokenBudgetDialogKt.tokenBudgetNumber(ProactiveScreenKt.ProactiveScreen$lambda$14(this.$limit$delegate)), Integer.valueOf((int) this.$calls), Integer.valueOf((int) ProactiveBudget.INSTANCE.callLimit(ProactiveScreenKt.ProactiveScreen$lambda$14(this.$limit$delegate)))}, composer, 0);
                composer.startReplaceGroup(-1633490746);
                final MutableState<String> mutableState5 = this.$customBudget$delegate;
                final MutableState<Boolean> mutableState6 = this.$editingBudget$delegate;
                Object objRememberedValue6 = composer.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$3$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass3.invoke$lambda$11$lambda$10(mutableState5, mutableState6);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource7, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue6, null, 0, null, null, composer, 805306374, 0, 15868);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$11$lambda$10(MutableState mutableState, MutableState mutableState2) {
                ProactiveScreenKt.ProactiveScreen$lambda$36(mutableState, "");
                ProactiveScreenKt.ProactiveScreen$lambda$33(mutableState2, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$4, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $addingApps$delegate;
            final /* synthetic */ State<Set<String>> $allowed$delegate;
            final /* synthetic */ State<Set<String>> $high$delegate;
            final /* synthetic */ Map<String, String> $labels;
            final /* synthetic */ State<Set<String>> $optOut$delegate;
            final /* synthetic */ MutableState<String> $pickApp$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass4(MutableState<Boolean> mutableState, State<? extends Set<String>> state, Map<String, String> map, MutableState<String> mutableState2, State<? extends Set<String>> state2, State<? extends Set<String>> state3) {
                this.$addingApps$delegate = mutableState;
                this.$allowed$delegate = state;
                this.$labels = map;
                this.$pickApp$delegate = mutableState2;
                this.$optOut$delegate = state2;
                this.$high$delegate = state3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3$lambda$2(String str, MutableState mutableState) {
                ProactiveScreenKt.ProactiveScreen$lambda$52(mutableState, str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5(MutableState mutableState) {
                ProactiveScreenKt.ProactiveScreen$lambda$49(mutableState, !ProactiveScreenKt.ProactiveScreen$lambda$48(mutableState));
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Composer composer2 = composer;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1081244659, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:274)");
                }
                Set setProactiveScreen$lambda$2 = ProactiveScreenKt.ProactiveScreen$lambda$2(this.$allowed$delegate);
                NoticeFilter noticeFilter = NoticeFilter.INSTANCE;
                ArrayList arrayList = new ArrayList();
                for (Object obj : setProactiveScreen$lambda$2) {
                    if (!noticeFilter.isSelf((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                final Map<String, String> map = this.$labels;
                List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$4$invoke$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String lowerCase = ProactiveScreenKt.ProactiveScreen$label(map, (String) t).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = ProactiveScreenKt.ProactiveScreen$label(map, (String) t2).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                    }
                });
                composer2.startReplaceGroup(305972453);
                Map<String, String> map2 = this.$labels;
                final MutableState<String> mutableState = this.$pickApp$delegate;
                final State<Set<String>> state = this.$optOut$delegate;
                final State<Set<String>> state2 = this.$high$delegate;
                boolean z = false;
                int i2 = 0;
                for (Object obj2 : listSortedWith) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final String str = (String) obj2;
                    String strProactiveScreen$label = ProactiveScreenKt.ProactiveScreen$label(map2, str);
                    String str2 = !Intrinsics.areEqual(str, ProactiveScreenKt.ProactiveScreen$label(map2, str)) ? str : null;
                    boolean z2 = i2 == 0 ? true : z;
                    composer2.startReplaceGroup(-1633490746);
                    boolean zChanged = composer2.changed(str);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.AnonymousClass9.AnonymousClass4.invoke$lambda$4$lambda$3$lambda$2(str, mutableState);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(null, strProactiveScreen$label, str2, z2, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(728582898, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$4$1$3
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
                                ComposerKt.traceEventStart(728582898, i4, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveScreen.kt:277)");
                            }
                            RowsKt.RowValue(StringResources_androidKt.stringResource(ProactiveScreenKt.tierName(ProactiveScreenKt.ProactiveScreen$tierOf(state, state2, str)), composer3, 0), null, composer3, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer, 6, 3072, 7664);
                    composer2 = composer;
                    i2 = i3;
                    state2 = state2;
                    state = state;
                    mutableState = mutableState;
                    map2 = map2;
                    z = false;
                }
                composer.endReplaceGroup();
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_apps_more, composer, 0);
                boolean zIsEmpty = listSortedWith.isEmpty();
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$addingApps$delegate);
                final MutableState<Boolean> mutableState2 = this.$addingApps$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$4$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass4.invoke$lambda$6$lambda$5(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, zIsEmpty, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$1992169164$app_release(), composer, 6, 3072, 7668);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$6, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<Set<String>> $allowed$delegate;
            final /* synthetic */ MutableState<List<Pair<String, String>>> $apps$delegate;
            final /* synthetic */ MutableState<String> $pickApp$delegate;
            final /* synthetic */ MutableState<String> $search$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass6(MutableState<List<Pair<String, String>>> mutableState, State<? extends Set<String>> state, MutableState<String> mutableState2, MutableState<String> mutableState3) {
                this.$apps$delegate = mutableState;
                this.$allowed$delegate = state;
                this.$search$delegate = mutableState2;
                this.$pickApp$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2$lambda$1(String str, MutableState mutableState) {
                ProactiveScreenKt.ProactiveScreen$lambda$52(mutableState, str);
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                boolean z;
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1236885617, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:285)");
                }
                List listProactiveScreen$lambda$41 = ProactiveScreenKt.ProactiveScreen$lambda$41(this.$apps$delegate);
                State<Set<String>> state = this.$allowed$delegate;
                MutableState<String> mutableState = this.$search$delegate;
                ArrayList arrayList = new ArrayList();
                Iterator it = listProactiveScreen$lambda$41.iterator();
                while (true) {
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Pair pair = (Pair) next;
                    String str = (String) pair.component1();
                    String str2 = (String) pair.component2();
                    if (!ProactiveScreenKt.ProactiveScreen$lambda$2(state).contains(str) && (StringsKt.contains((CharSequence) str, (CharSequence) ProactiveScreenKt.ProactiveScreen$lambda$44(mutableState), true) || StringsKt.contains((CharSequence) str2, (CharSequence) ProactiveScreenKt.ProactiveScreen$lambda$44(mutableState), true))) {
                        arrayList.add(next);
                    }
                }
                final MutableState<String> mutableState2 = this.$pickApp$delegate;
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Pair pair2 = (Pair) obj;
                    final String str3 = (String) pair2.component1();
                    String str4 = (String) pair2.component2();
                    boolean z2 = i2 == 0 ? z : false;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged = composer.changed(str3);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$6$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.AnonymousClass9.AnonymousClass6.invoke$lambda$3$lambda$2$lambda$1(str3, mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(null, str4, str3, z2, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15856);
                    i2 = i3;
                    z = z;
                    mutableState2 = mutableState2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ProactiveScreenKt.ProactiveScreen$lambda$45(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$7, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass7 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $diagOpen$delegate;

            AnonymousClass7(MutableState<Boolean> mutableState) {
                this.$diagOpen$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                ProactiveScreenKt.ProactiveScreen$lambda$71(mutableState, !ProactiveScreenKt.ProactiveScreen$lambda$70(mutableState));
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-134077716, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:293)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_diag, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$diagOpen$delegate);
                final MutableState<Boolean> mutableState = this.$diagOpen$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$7$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass9.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8205getLambda$1355631189$app_release(), composer, 3078, 3072, 7668);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1357797017, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:171)");
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-518984986, true, new AnonymousClass1(this.$toggle, this.$enabled$delegate, this.$helperUsable, this.$gate, this.$budgetOut, this.$accessKnown$delegate, this.$authorized$delegate, this.$context, this.$grantMessage$delegate, this.$granting$delegate, this.$confirmGrant$delegate, this.$target$delegate, this.$confirmEnables$delegate, this.$confirmModel$delegate, this.$consent$delegate, this.$triage$delegate, this.$connected$delegate, this.$inbox$delegate), composer, 54), composer, 48, 1);
            composer.startReplaceGroup(-827030149);
            if (ProactiveScreenKt.ProactiveScreen$lambda$0(this.$enabled$delegate)) {
                NoticeHintListKt.NoticeHintEntry((NoticeHints.State) SnapshotStateKt.collectAsState(this.$runtime.getHints(), null, composer, 0, 1).getValue(), composer, 0);
            }
            composer.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1319388751, true, new AnonymousClass2(this.$knownOpen$delegate, this.$topics$delegate, this.$contactsView$delegate), composer, 54), composer, 48, 1);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_title, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-2028411602, true, new AnonymousClass3(this.$sensitiveOn$delegate, this.$runtime, this.$digestOn$delegate, this.$tokens, this.$calls, this.$level$delegate, this.$pickLevel$delegate, this.$confirmSensitiveOn$delegate, this.$confirmSensitiveOff$delegate, this.$confirmDigestOn$delegate, this.$learnState$delegate, this.$limit$delegate, this.$customBudget$delegate, this.$editingBudget$delegate), composer, 54), composer, 48, 1);
            composer.startReplaceGroup(-826951421);
            if (ProactiveScreenKt.ProactiveScreen$lambda$7(this.$level$delegate) != LearnLevel.Conservative) {
                float f = 16;
                RowsKt.DetailNote(StringResources_androidKt.stringResource(R.string.proactive_learn_level_summary, composer, 0), StringResources_androidKt.stringResource(R.string.proactive_learn_level_note, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(12), 2, null), composer, 384, 0);
            }
            composer.endReplaceGroup();
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.proactive_apps, new Object[]{Integer.valueOf(ProactiveScreenKt.ProactiveScreen$lambda$2(this.$allowed$delegate).size())}, composer, 0), null, composer, 0, 2);
            composer.startReplaceGroup(-826936970);
            if (!this.$runtime.getAllowed().getReadable()) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.proactive_apps_unreadable, composer, 0), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-826933727);
            if (ProactiveScreenKt.ProactiveScreen$lambda$54(this.$unsaved$delegate)) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.proactive_apps_unsaved, composer, 0), null, 0L, composer, 0, 6);
            }
            composer.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1081244659, true, new AnonymousClass4(this.$addingApps$delegate, this.$allowed$delegate, this.$labels, this.$pickApp$delegate, this.$optOut$delegate, this.$high$delegate), composer, 54), composer, 48, 1);
            composer.startReplaceGroup(-826913032);
            if (ProactiveScreenKt.ProactiveScreen$lambda$48(this.$addingApps$delegate)) {
                String strProactiveScreen$lambda$44 = ProactiveScreenKt.ProactiveScreen$lambda$44(this.$search$delegate);
                composer.startReplaceGroup(5004770);
                final MutableState<String> mutableState = this.$search$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$9$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProactiveScreenKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                PagePartsKt.SearchField(strProactiveScreen$lambda$44, (Function1) objRememberedValue, StringResources_androidKt.stringResource(R.string.appaccess_search, composer, 0), TestTagKt.testTag(Modifier.INSTANCE, "proactive-search"), null, composer, 3120, 16);
                SurfacesKt.GroupCard(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(1236885617, true, new AnonymousClass6(this.$apps$delegate, this.$allowed$delegate, this.$search$delegate, this.$pickApp$delegate), composer, 54), composer, 54, 0);
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.proactive_apps_sub, composer, 0), null, 0L, composer, 0, 6);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-134077716, true, new AnonymousClass7(this.$diagOpen$delegate), composer, 54), composer, 48, 1);
            composer.startReplaceGroup(-826889269);
            if (ProactiveScreenKt.ProactiveScreen$lambda$70(this.$diagOpen$delegate)) {
                ProactiveRuntime proactiveRuntime = this.$runtime;
                boolean zProactiveScreen$lambda$0 = ProactiveScreenKt.ProactiveScreen$lambda$0(this.$enabled$delegate);
                boolean zProactiveScreen$lambda$1 = ProactiveScreenKt.ProactiveScreen$lambda$1(this.$connected$delegate);
                boolean zProactiveScreen$lambda$38 = ProactiveScreenKt.ProactiveScreen$lambda$38(this.$authorized$delegate);
                TriageGate triageGate = this.$gate;
                NoticeInbox.Snapshot snapshotProactiveScreen$lambda$3 = ProactiveScreenKt.ProactiveScreen$lambda$3(this.$inbox$delegate);
                TriageState triageStateProactiveScreen$lambda$5 = ProactiveScreenKt.ProactiveScreen$lambda$5(this.$triage$delegate);
                LearnState learnStateProactiveScreen$lambda$6 = ProactiveScreenKt.ProactiveScreen$lambda$6(this.$learnState$delegate);
                boolean z = this.$budgetOut;
                Set setProactiveScreen$lambda$2 = ProactiveScreenKt.ProactiveScreen$lambda$2(this.$allowed$delegate);
                List<ObservedContact> contacts = ProactiveScreenKt.ProactiveScreen$lambda$13(this.$contactsView$delegate).getContacts();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$labels);
                Map<String, String> map = this.$labels;
                ProactiveScreenKt$ProactiveScreen$9$8$1 proactiveScreenKt$ProactiveScreen$9$8$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || proactiveScreenKt$ProactiveScreen$9$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    proactiveScreenKt$ProactiveScreen$9$8$1RememberedValue = new ProactiveScreenKt$ProactiveScreen$9$8$1(map);
                    composer.updateRememberedValue(proactiveScreenKt$ProactiveScreen$9$8$1RememberedValue);
                }
                composer.endReplaceGroup();
                Function1 function1 = (Function1) ((KFunction) proactiveScreenKt$ProactiveScreen$9$8$1RememberedValue);
                DateFormat dateFormat = this.$timeFormat;
                Intrinsics.checkNotNull(dateFormat);
                DateFormat dateFormat2 = this.$dateFormat;
                i2 = 0;
                Intrinsics.checkNotNull(dateFormat2);
                ProactiveScreenKt.Diagnostics(proactiveRuntime, zProactiveScreen$lambda$0, zProactiveScreen$lambda$1, zProactiveScreen$lambda$38, triageGate, snapshotProactiveScreen$lambda$3, triageStateProactiveScreen$lambda$5, learnStateProactiveScreen$lambda$6, z, setProactiveScreen$lambda$2, contacts, function1, dateFormat, dateFormat2, composer, 0, 0);
            } else {
                i2 = 0;
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.proactive_footer_send, composer, i2), null, 0L, composer, 0, 6);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.proactive_footer_store, composer, i2), null, 0L, composer, 0, 6);
            int i3 = i2;
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(ProactiveScreenKt.ProactiveScreen$lambda$9(this.$digestOn$delegate) ? R.string.proactive_footer_digest : R.string.proactive_footer_no_text, composer, i3), null, 0L, composer, 0, 6);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.proactive_off_note, composer, i3), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$108$lambda$107$lambda$106(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$113$lambda$112(ProactiveRuntime proactiveRuntime, MutableState mutableState, Long l) {
        if (l != null) {
            proactiveRuntime.setTriageBudget(l.longValue());
        }
        ProactiveScreen$lambda$33(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$115$lambda$114(MutableState mutableState) {
        ProactiveScreen$lambda$33(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$117$lambda$116(MutableState mutableState) {
        ProactiveScreen$lambda$77(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$15, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass15 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $authorized$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmGrant$delegate;
        final /* synthetic */ MutableState<Integer> $grantMessage$delegate;
        final /* synthetic */ MutableState<Boolean> $granting$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;
        final /* synthetic */ CoroutineScope $uiScope;

        AnonymousClass15(CoroutineScope coroutineScope, ProactiveRuntime proactiveRuntime, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Integer> mutableState3, MutableState<Boolean> mutableState4) {
            this.$uiScope = coroutineScope;
            this.$runtime = proactiveRuntime;
            this.$confirmGrant$delegate = mutableState;
            this.$granting$delegate = mutableState2;
            this.$grantMessage$delegate = mutableState3;
            this.$authorized$delegate = mutableState4;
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
                ComposerKt.traceEventStart(1284593633, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:345)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$uiScope) | composer.changedInstance(this.$runtime);
            final CoroutineScope coroutineScope = this.$uiScope;
            final MutableState<Boolean> mutableState = this.$confirmGrant$delegate;
            final MutableState<Boolean> mutableState2 = this.$granting$delegate;
            final MutableState<Integer> mutableState3 = this.$grantMessage$delegate;
            final ProactiveRuntime proactiveRuntime = this.$runtime;
            final MutableState<Boolean> mutableState4 = this.$authorized$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$15$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass15.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, mutableState3, proactiveRuntime, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8209getLambda$1746282748$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, ProactiveRuntime proactiveRuntime, MutableState mutableState4) {
            ProactiveScreenKt.ProactiveScreen$lambda$77(mutableState, false);
            ProactiveScreenKt.ProactiveScreen$lambda$80(mutableState2, true);
            ProactiveScreenKt.ProactiveScreen$lambda$83(mutableState3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ProactiveScreenKt$ProactiveScreen$15$1$1$1(proactiveRuntime, mutableState4, mutableState3, mutableState2, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$16, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass16 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmGrant$delegate;

        AnonymousClass16(MutableState<Boolean> mutableState) {
            this.$confirmGrant$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ProactiveScreenKt.ProactiveScreen$lambda$77(mutableState, false);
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
                ComposerKt.traceEventStart(-1888094464, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:361)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmGrant$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$16$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass16.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8211getLambda$624003549$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$120$lambda$119$lambda$118(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$122$lambda$121(MutableState mutableState) {
        ProactiveScreen$lambda$58(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$19, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass19 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ State<LearnLevel> $level$delegate;
        final /* synthetic */ MutableState<Boolean> $pickLevel$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass19(ProactiveRuntime proactiveRuntime, State<? extends LearnLevel> state, MutableState<Boolean> mutableState) {
            this.$runtime = proactiveRuntime;
            this.$level$delegate = state;
            this.$pickLevel$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(ProactiveRuntime proactiveRuntime, LearnLevel learnLevel, MutableState mutableState) {
            proactiveRuntime.setLearnLevel(learnLevel);
            ProactiveScreenKt.ProactiveScreen$lambda$58(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-647173023, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:395)");
            }
            final ProactiveRuntime proactiveRuntime = this.$runtime;
            State<LearnLevel> state = this.$level$delegate;
            final MutableState<Boolean> mutableState = this.$pickLevel$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            int i2 = 0;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            composer.startReplaceGroup(-1063655171);
            Iterator<LearnLevel> it = LearnLevel.getEntries().iterator();
            while (it.hasNext()) {
                final LearnLevel next = it.next();
                String strStringResource = StringResources_androidKt.stringResource(ProactiveScreenKt.levelName(next), composer, i2);
                int i3 = next == ProactiveScreenKt.ProactiveScreen$lambda$7(state) ? 1 : i2;
                String strStringResource2 = StringResources_androidKt.stringResource(ProactiveScreenKt.levelDesc(next), composer, i2);
                boolean z = next == CollectionsKt.first((List) LearnLevel.getEntries()) ? 1 : i2;
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance = composer.changedInstance(proactiveRuntime) | composer.changed(next.ordinal());
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$19$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveScreenKt.AnonymousClass19.invoke$lambda$3$lambda$2$lambda$1$lambda$0(proactiveRuntime, next, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.RadioRow(strStringResource, i3, (Function0) objRememberedValue, null, z, false, null, null, null, strStringResource2, null, composer, 0, 0, 1512);
                proactiveRuntime = proactiveRuntime;
                mutableState = mutableState;
                state = state;
                i2 = 0;
            }
            composer.endReplaceGroup();
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_level_note, composer, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$20, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass20 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $pickLevel$delegate;

        AnonymousClass20(MutableState<Boolean> mutableState) {
            this.$pickLevel$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ProactiveScreenKt.ProactiveScreen$lambda$58(mutableState, false);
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
                ComposerKt.traceEventStart(475106176, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:406)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$pickLevel$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$20$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass20.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$1739197091$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$124$lambda$123(MutableState mutableState) {
        ProactiveScreen$lambda$61(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$22, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass22 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDigestOn$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;

        AnonymousClass22(ProactiveRuntime proactiveRuntime, MutableState<Boolean> mutableState) {
            this.$runtime = proactiveRuntime;
            this.$confirmDigestOn$delegate = mutableState;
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
                ComposerKt.traceEventStart(-334381281, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:415)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$runtime);
            final ProactiveRuntime proactiveRuntime = this.$runtime;
            final MutableState<Boolean> mutableState = this.$confirmDigestOn$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$22$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass22.invoke$lambda$1$lambda$0(proactiveRuntime, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "proactive-learn-digest-confirm"), false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$929709634$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProactiveRuntime proactiveRuntime, MutableState mutableState) {
            proactiveRuntime.setLearnDigest(true);
            ProactiveScreenKt.ProactiveScreen$lambda$61(mutableState, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$23, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass23 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmDigestOn$delegate;

        AnonymousClass23(MutableState<Boolean> mutableState) {
            this.$confirmDigestOn$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ProactiveScreenKt.ProactiveScreen$lambda$61(mutableState, false);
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
                ComposerKt.traceEventStart(787897918, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:420)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmDigestOn$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$23$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass23.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$2051988833$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$126$lambda$125(MutableState mutableState) {
        ProactiveScreen$lambda$64(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$25, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass25 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmSensitiveOn$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;

        AnonymousClass25(ProactiveRuntime proactiveRuntime, MutableState<Boolean> mutableState) {
            this.$runtime = proactiveRuntime;
            this.$confirmSensitiveOn$delegate = mutableState;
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
                ComposerKt.traceEventStart(-1143868738, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:429)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$runtime);
            final ProactiveRuntime proactiveRuntime = this.$runtime;
            final MutableState<Boolean> mutableState = this.$confirmSensitiveOn$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$25$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass25.invoke$lambda$1$lambda$0(proactiveRuntime, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "proactive-learn-sensitive-confirm"), false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$120222177$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProactiveRuntime proactiveRuntime, MutableState mutableState) {
            ProactiveRuntime.setLearnSensitive$default(proactiveRuntime, true, false, 2, null);
            ProactiveScreenKt.ProactiveScreen$lambda$64(mutableState, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$26, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass26 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmSensitiveOn$delegate;

        AnonymousClass26(MutableState<Boolean> mutableState) {
            this.$confirmSensitiveOn$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ProactiveScreenKt.ProactiveScreen$lambda$64(mutableState, false);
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
                ComposerKt.traceEventStart(-21589539, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:434)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmSensitiveOn$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$26$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass26.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$1242501376$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$128$lambda$127(MutableState mutableState) {
        ProactiveScreen$lambda$67(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$28, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass28 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmSensitiveOff$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;

        AnonymousClass28(ProactiveRuntime proactiveRuntime, MutableState<Boolean> mutableState) {
            this.$runtime = proactiveRuntime;
            this.$confirmSensitiveOff$delegate = mutableState;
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
                ComposerKt.traceEventStart(-1953356195, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:444)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$runtime);
            final ProactiveRuntime proactiveRuntime = this.$runtime;
            final MutableState<Boolean> mutableState = this.$confirmSensitiveOff$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$28$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass28.invoke$lambda$1$lambda$0(proactiveRuntime, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "proactive-learn-sensitive-delete"), false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8212getLambda$689265280$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProactiveRuntime proactiveRuntime, MutableState mutableState) {
            proactiveRuntime.setLearnSensitive(false, true);
            ProactiveScreenKt.ProactiveScreen$lambda$67(mutableState, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$29, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass29 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmSensitiveOff$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;

        AnonymousClass29(ProactiveRuntime proactiveRuntime, MutableState<Boolean> mutableState) {
            this.$runtime = proactiveRuntime;
            this.$confirmSensitiveOff$delegate = mutableState;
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
                ComposerKt.traceEventStart(-831076996, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous> (ProactiveScreen.kt:450)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$runtime);
            final ProactiveRuntime proactiveRuntime = this.$runtime;
            final MutableState<Boolean> mutableState = this.$confirmSensitiveOff$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$29$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveScreenKt.AnonymousClass29.invoke$lambda$1$lambda$0(proactiveRuntime, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$433013919$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProactiveRuntime proactiveRuntime, MutableState mutableState) {
            proactiveRuntime.setLearnSensitive(false, false);
            ProactiveScreenKt.ProactiveScreen$lambda$67(mutableState, false);
            return Unit.INSTANCE;
        }
    }

    public static final String consentText(TriageTarget target, boolean z, LearnLevel level, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(level, "level");
        composer.startReplaceGroup(-1815616910);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1815616910, i, -1, "com.wangzan101.mika.proactive.consentText (ProactiveScreen.kt:464)");
        }
        String[] strArr = new String[3];
        strArr[0] = StringResources_androidKt.stringResource(R.string.proactive_consent_body, new Object[]{target.getProviderName(), target.getModel()}, composer, 0);
        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_footer_digest, composer, 0);
        if (!z) {
            strStringResource = null;
        }
        strArr[1] = strStringResource;
        strArr[2] = level != LearnLevel.Conservative ? StringResources_androidKt.stringResource(R.string.proactive_learn_level_note, composer, 0) : null;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "\n\n", null, null, 0, null, null, 62, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strJoinToString$default;
    }

    public static final int levelName(LearnLevel l) {
        Intrinsics.checkNotNullParameter(l, "l");
        int i = WhenMappings.$EnumSwitchMapping$0[l.ordinal()];
        if (i == 1) {
            return R.string.proactive_learn_level_conservative;
        }
        if (i == 2) {
            return R.string.proactive_learn_level_balanced;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.proactive_learn_level_aggressive;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int levelDesc(LearnLevel learnLevel) {
        int i = WhenMappings.$EnumSwitchMapping$0[learnLevel.ordinal()];
        if (i == 1) {
            return R.string.proactive_learn_level_conservative_sub;
        }
        if (i == 2) {
            return R.string.proactive_learn_level_balanced_sub;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.proactive_learn_level_aggressive_sub;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int tierName(SourceTier sourceTier) {
        int i = WhenMappings.$EnumSwitchMapping$1[sourceTier.ordinal()];
        if (i == 1) {
            return R.string.proactive_learn_tier_low;
        }
        if (i == 2) {
            return R.string.proactive_learn_tier_mid;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.proactive_learn_tier_high;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int tierDesc(SourceTier sourceTier) {
        int i = WhenMappings.$EnumSwitchMapping$1[sourceTier.ordinal()];
        if (i == 1) {
            return R.string.proactive_learn_tier_low_sub;
        }
        if (i == 2) {
            return R.string.proactive_learn_tier_mid_sub;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.proactive_learn_tier_high_sub;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$Diagnostics$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $authorized;
        final /* synthetic */ boolean $budgetOut;
        final /* synthetic */ boolean $connected;
        final /* synthetic */ DateFormat $dateFormat;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ TriageGate $gate;
        final /* synthetic */ NoticeInbox.Snapshot $inbox;
        final /* synthetic */ LearnState $learn;
        final /* synthetic */ ProactiveRuntime $runtime;
        final /* synthetic */ DateFormat $timeFormat;
        final /* synthetic */ TriageState $triage;

        AnonymousClass1(boolean z, boolean z2, NoticeInbox.Snapshot snapshot, boolean z3, TriageGate triageGate, TriageState triageState, ProactiveRuntime proactiveRuntime, LearnState learnState, boolean z4, DateFormat dateFormat, DateFormat dateFormat2) {
            this.$connected = z;
            this.$authorized = z2;
            this.$inbox = snapshot;
            this.$enabled = z3;
            this.$gate = triageGate;
            this.$triage = triageState;
            this.$runtime = proactiveRuntime;
            this.$learn = learnState;
            this.$budgetOut = z4;
            this.$dateFormat = dateFormat;
            this.$timeFormat = dateFormat2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(ProactiveRuntime proactiveRuntime) {
            proactiveRuntime.retryTriage();
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            int i2;
            String strStringResource;
            String str;
            String strStringResource2;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1095290001, i, -1, "com.wangzan101.mika.proactive.Diagnostics.<anonymous> (ProactiveScreen.kt:522)");
            }
            if (this.$connected) {
                i2 = R.string.proactive_state_connected;
            } else {
                i2 = !this.$authorized ? R.string.proactive_state_unauthorized : R.string.proactive_state_unbound;
            }
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_listener, new Object[]{StringResources_androidKt.stringResource(i2, composer, 0)}, composer, 0), null, true, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 3078, 0, 16372);
            RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_counts, new Object[]{Integer.valueOf(this.$inbox.getReceived()), Integer.valueOf(this.$inbox.getKept())}, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16380);
            if (this.$enabled && this.$gate == TriageGate.Ready) {
                TriageCounts counts = this.$triage.getCounts();
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.proactive_triage_counts, new Object[]{Integer.valueOf(counts.getPending() + counts.getSending()), Integer.valueOf(counts.getJudged()), Integer.valueOf(counts.getFailed()), Integer.valueOf(counts.getCooling())}, composer, 0);
                if (this.$triage.getStatus() == TriageStatus.TokensUsedUp) {
                    composer.startReplaceGroup(-306680379);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_triage_state_tokens, composer, 0);
                    composer.endReplaceGroup();
                } else if (this.$triage.getStatus() == TriageStatus.CallsUsedUp) {
                    composer.startReplaceGroup(-306676668);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_triage_state_calls, composer, 0);
                    composer.endReplaceGroup();
                } else if (this.$triage.getStatus() == TriageStatus.Busy) {
                    composer.startReplaceGroup(-306673213);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_triage_state_busy, composer, 0);
                    composer.endReplaceGroup();
                } else if (this.$triage.getStatus() == TriageStatus.Unreachable) {
                    composer.startReplaceGroup(-306669558);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_triage_state_unreachable, composer, 0);
                    composer.endReplaceGroup();
                } else if (this.$triage.getStatus() == TriageStatus.Sending) {
                    composer.startReplaceGroup(-306665807);
                    strStringResource = strStringResource3 + " · " + StringResources_androidKt.stringResource(R.string.proactive_triage_sending, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-306662955);
                    composer.endReplaceGroup();
                    strStringResource = strStringResource3;
                }
                String strStringResource4 = null;
                RowsKt.m9161ListRowkE2Emc(null, strStringResource, (Intrinsics.areEqual(strStringResource3, strStringResource) || this.$triage.getStatus() == TriageStatus.Sending) ? null : strStringResource3, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16376);
                composer.startReplaceGroup(-306656559);
                if (counts.getFailed() > 0 || this.$triage.getStatus() == TriageStatus.Unreachable) {
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.proactive_triage_retry, composer, 0);
                    composer.startReplaceGroup(5004770);
                    boolean zChangedInstance = composer.changedInstance(this.$runtime);
                    final ProactiveRuntime proactiveRuntime = this.$runtime;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$Diagnostics$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ProactiveScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1(proactiveRuntime);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    RowsKt.m9161ListRowkE2Emc(null, strStringResource5, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15868);
                }
                composer.endReplaceGroup();
                String strStringResource6 = StringResources_androidKt.stringResource(R.string.proactive_learn_state, new Object[]{Integer.valueOf(this.$learn.getPending()), Integer.valueOf(this.$learn.getBuffered())}, composer, 0);
                if (this.$budgetOut || this.$learn.getStatus() == LearnStatus.BudgetUsedUp) {
                    str = " · ";
                    composer.startReplaceGroup(-306643548);
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_learn_state_budget, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (this.$learn.getStatus() == LearnStatus.Busy) {
                        composer.startReplaceGroup(-306640157);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_triage_state_busy, composer, 0);
                        composer.endReplaceGroup();
                    } else if (this.$learn.getStatus() == LearnStatus.StoreUnavailable) {
                        composer.startReplaceGroup(-306636413);
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_learn_state_store, composer, 0);
                        composer.endReplaceGroup();
                    } else if (this.$learn.getStatus() == LearnStatus.Sending) {
                        composer.startReplaceGroup(-306632933);
                        str = " · ";
                        strStringResource2 = strStringResource6 + str + StringResources_androidKt.stringResource(R.string.proactive_learn_state_sending, composer, 0);
                        composer.endReplaceGroup();
                    } else {
                        str = " · ";
                        composer.startReplaceGroup(-306629766);
                        composer.endReplaceGroup();
                        strStringResource2 = strStringResource6;
                    }
                    str = " · ";
                }
                Long lastDistilledAtMs = this.$learn.getLastDistilledAtMs();
                composer.startReplaceGroup(-306627243);
                if (lastDistilledAtMs != null) {
                    DateFormat dateFormat = this.$dateFormat;
                    DateFormat dateFormat2 = this.$timeFormat;
                    long jLongValue = lastDistilledAtMs.longValue();
                    strStringResource4 = StringResources_androidKt.stringResource(R.string.proactive_learn_last, new Object[]{dateFormat.format(new Date(jLongValue)) + StringUtils.SPACE + dateFormat2.format(new Date(jLongValue))}, composer, 0);
                }
                composer.endReplaceGroup();
                composer.startReplaceGroup(-306627968);
                if (strStringResource4 == null) {
                    strStringResource4 = StringResources_androidKt.stringResource(R.string.proactive_learn_never, composer, 0);
                }
                String str2 = strStringResource4;
                composer.endReplaceGroup();
                if (!Intrinsics.areEqual(strStringResource2, strStringResource6)) {
                    str2 = strStringResource6 + str + str2;
                }
                RowsKt.m9161ListRowkE2Emc(null, strStringResource2, str2, false, 0L, null, null, null, 0L, null, null, 0, null, null, composer, 6, 0, 16376);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Diagnostics(final ProactiveRuntime proactiveRuntime, final boolean z, final boolean z2, final boolean z3, final TriageGate triageGate, final NoticeInbox.Snapshot snapshot, final TriageState triageState, final LearnState learnState, final boolean z4, final Set<String> set, final List<ObservedContact> list, final Function1<? super String, String> function1, final DateFormat dateFormat, final DateFormat dateFormat2, Composer composer, final int i, final int i2) {
        Composer composer2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-867584868);
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(proactiveRuntime) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changed(triageGate.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(snapshot) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(triageState) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(learnState) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= composerStartRestartGroup.changed(z4) ? 67108864 : 33554432;
        }
        if ((i & LZMA2Options.DICT_SIZE_MAX) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(set) ? 536870912 : 268435456;
        }
        int i5 = (i2 & 6) == 0 ? i2 | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(dateFormat) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(dateFormat2) ? 2048 : 1024;
        }
        int i6 = i5;
        if ((i4 & 306783379) != 306783378 || (i6 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-867584868, i4, i6, "com.wangzan101.mika.proactive.Diagnostics (ProactiveScreen.kt:520)");
            }
            composer2 = composerStartRestartGroup;
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1095290001, true, new AnonymousClass1(z2, z3, snapshot, z, triageGate, triageState, proactiveRuntime, learnState, z4, dateFormat2, dateFormat), composer2, 54), composer2, 48, 1);
            NoticeFilter noticeFilter = NoticeFilter.INSTANCE;
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (!noticeFilter.isSelf((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$Diagnostics$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String lowerCase = ((String) function1.invoke((String) t)).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = ((String) function1.invoke((String) t2)).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            });
            composer2.startReplaceGroup(-525295730);
            if (listSortedWith.isEmpty()) {
                i3 = 2;
            } else {
                i3 = 2;
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.proactive_learn_apps, composer2, 0), null, composer2, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(906919626, true, new AnonymousClass2(listSortedWith, learnState, list, function1), composer2, 54), composer2, 48, 1);
            }
            composer2.endReplaceGroup();
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.proactive_inbox, composer2, 0), null, composer2, 0, i3);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1991409498, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt.Diagnostics.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer3, int i7) {
                    int i8;
                    Composer composer4 = composer3;
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    int i9 = 16;
                    if ((i7 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1991409498, i7, -1, "com.wangzan101.mika.proactive.Diagnostics.<anonymous> (ProactiveScreen.kt:583)");
                    }
                    List<NoticeRecord> listTake = CollectionsKt.take(CollectionsKt.asReversed(snapshot.getRecords()), 20);
                    composer4.startReplaceGroup(1810888661);
                    Object obj2 = null;
                    int i10 = 0;
                    if (listTake.isEmpty()) {
                        PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.proactive_inbox_empty, composer4, 0), null, composer4, 0, 2);
                    }
                    composer3.endReplaceGroup();
                    Function1<String, String> function2 = function1;
                    DateFormat dateFormat3 = dateFormat;
                    NoticeInbox.Snapshot snapshot2 = snapshot;
                    boolean z5 = z;
                    TriageState triageState2 = triageState;
                    for (NoticeRecord noticeRecord : listTake) {
                        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj2), Dp.m6302constructorimpl(i9), Dp.m6302constructorimpl(10));
                        ComposerKt.sourceInformationMarkerStart(composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, i10);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer4, i10);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierM684paddingVpY3zN4);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer4.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer3);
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
                        TriageState triageState3 = triageState2;
                        boolean z6 = z5;
                        DateFormat dateFormat4 = dateFormat3;
                        NoticeInbox.Snapshot snapshot3 = snapshot2;
                        Function1<String, String> function3 = function2;
                        int i11 = i9;
                        Object obj3 = obj2;
                        TextKt.m2375Text4IGK_g(((Object) function2.invoke(noticeRecord.getPackageName())) + " · " + dateFormat3.format(new Date(noticeRecord.getPostedAtMs())), (Modifier) null, MikaTheme.INSTANCE.getColors(composer4, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65530);
                        composer3.startReplaceGroup(191641666);
                        if (!StringsKt.isBlank(noticeRecord.getTitle())) {
                            TextKt.m2375Text4IGK_g(noticeRecord.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 0, 1575984, 55294);
                        }
                        composer3.endReplaceGroup();
                        List<NoticeLine> listEmptyList = snapshot3.getHistory().get(noticeRecord.getKey());
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List listDropLast = CollectionsKt.dropLast(listEmptyList, 1);
                        composer3.startReplaceGroup(191650695);
                        if (listDropLast.size() > 5) {
                            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_history_more, new Object[]{Integer.valueOf(listDropLast.size() - 5)}, composer3, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer3, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1572864, 65530);
                        }
                        composer3.endReplaceGroup();
                        Composer composer5 = composer3;
                        composer5.startReplaceGroup(191658977);
                        Iterator it = CollectionsKt.takeLast(listDropLast, 5).iterator();
                        while (it.hasNext()) {
                            TextKt.m2375Text4IGK_g(((NoticeLine) it.next()).getText(), (Modifier) null, MikaTheme.INSTANCE.getColors(composer5, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 0, 1575984, 55290);
                            composer5 = composer3;
                        }
                        composer3.endReplaceGroup();
                        composer3.startReplaceGroup(191665023);
                        if (!StringsKt.isBlank(noticeRecord.getSaid())) {
                            TextKt.m2375Text4IGK_g(noticeRecord.getSaid(), (Modifier) null, MikaTheme.INSTANCE.getColors(composer3, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 6, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBody(), composer3, 0, 1575984, 55290);
                        }
                        composer3.endReplaceGroup();
                        composer3.startReplaceGroup(191670160);
                        if (z6) {
                            String strTriageLabel = ProactiveScreenKt.triageLabel(triageState3.getMarks(), noticeRecord, composer3, 0);
                            if (strTriageLabel == null) {
                                i8 = 0;
                            } else {
                                i8 = 0;
                                TextKt.m2375Text4IGK_g(strTriageLabel, TestTagKt.testTag(Modifier.INSTANCE, "proactive-triage-label"), MikaTheme.INSTANCE.getColors(composer3, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6241getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer3, 48, 1575984, 55288);
                            }
                        } else {
                            i8 = 0;
                        }
                        composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer4 = composer3;
                        i10 = i8;
                        triageState2 = triageState3;
                        z5 = z6;
                        dateFormat3 = dateFormat4;
                        snapshot2 = snapshot3;
                        function2 = function3;
                        obj2 = obj3;
                        i9 = i11;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ProactiveScreenKt.Diagnostics$lambda$134(proactiveRuntime, z, z2, z3, triageGate, snapshot, triageState, learnState, z4, set, list, function1, dateFormat, dateFormat2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveScreenKt$Diagnostics$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ List<ObservedContact> $contacts;
        final /* synthetic */ List<String> $counted;
        final /* synthetic */ Function1<String, String> $label;
        final /* synthetic */ LearnState $learn;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<String> list, LearnState learnState, List<ObservedContact> list2, Function1<? super String, String> function1) {
            this.$counted = list;
            this.$learn = learnState;
            this.$contacts = list2;
            this.$label = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invoke$lambda$5$lambda$3$lambda$2(Map.Entry it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((ContactDrop) it.getKey()).name() + StringUtils.SPACE + it.getValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(906919626, i, -1, "com.wangzan101.mika.proactive.Diagnostics.<anonymous> (ProactiveScreen.kt:565)");
            }
            List<String> list = this.$counted;
            LearnState learnState = this.$learn;
            List<ObservedContact> list2 = this.$contacts;
            Function1<String, String> function1 = this.$label;
            int i2 = 0;
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                LearnFeed learnFeed = learnState.getFeed().get(str);
                if (learnFeed == null) {
                    learnFeed = new LearnFeed(0, 0, 0, 0, 0, null, 0, null, 255, null);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (Intrinsics.areEqual(((ObservedContact) obj2).getPackageName(), str)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                List listSortedWith = CollectionsKt.sortedWith(learnFeed.getContactDropped().entrySet(), new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$Diagnostics$2$invoke$lambda$5$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(((ContactDrop) ((Map.Entry) t).getKey()).ordinal()), Integer.valueOf(((ContactDrop) ((Map.Entry) t2).getKey()).ordinal()));
                    }
                });
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$Diagnostics$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return ProactiveScreenKt.AnonymousClass2.invoke$lambda$5$lambda$3$lambda$2((Map.Entry) obj3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                String strJoinToString$default = CollectionsKt.joinToString$default(listSortedWith, str, null, null, 0, null, (Function1) objRememberedValue, 30, null);
                String strInvoke = function1.invoke(str);
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_feed, new Object[]{Integer.valueOf(learnFeed.getCaptured()), Integer.valueOf(learnFeed.getDistilled()), Integer.valueOf(learnFeed.getBatches()), Integer.valueOf(learnFeed.getFailed()), Integer.valueOf(learnFeed.getAccepted()), Integer.valueOf(learnFeed.getDroppedTotal())}, composer, i2);
                int i5 = i3 == 0 ? 1 : i2;
                int i6 = R.string.proactive_learn_contacts_feed;
                Integer numValueOf = Integer.valueOf(arrayList2.size());
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((ObservedContact) it.next()).getName());
                }
                RowsKt.m9161ListRowkE2Emc(null, strInvoke, strStringResource, i5, 0L, null, null, StringResources_androidKt.stringResource(i6, new Object[]{numValueOf, Integer.valueOf(CollectionsKt.distinct(arrayList4).size()), Integer.valueOf(learnFeed.getContactsAccepted()), Integer.valueOf(learnFeed.getContactDroppedTotal())}, composer, i2) + (strJoinToString$default.length() == 0 ? "" : " (" + strJoinToString$default + ")"), 0L, null, null, 0, null, null, composer, 6, 0, 16240);
                i3 = i4;
                function1 = function1;
                list2 = list2;
                i2 = i2;
                learnState = learnState;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String triageLabel(Map<String, ? extends TriageMark> map, NoticeRecord noticeRecord, Composer composer, int i) {
        String strVerdictLabel;
        composer.startReplaceGroup(-207166017);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-207166017, i, -1, "com.wangzan101.mika.proactive.triageLabel (ProactiveScreen.kt:616)");
        }
        TriageMark triageMark = map.get(noticeRecord.getKey());
        if (triageMark == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        composer.startReplaceGroup(-1518041860);
        if (triageMark.getPostedAtMs() != noticeRecord.getPostedAtMs()) {
            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_triage_newer, composer, 0);
            if (triageMark instanceof TriageMark.Done) {
                composer.startReplaceGroup(-1518036769);
                strVerdictLabel = verdictLabel(((TriageMark.Done) triageMark).getVerdict(), strStringResource, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (!(triageMark instanceof TriageMark.Failed)) {
                    composer.startReplaceGroup(-1518038115);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-1518034529);
                strVerdictLabel = StringResources_androidKt.stringResource(R.string.proactive_triage_failed, composer, 0) + " · " + strStringResource;
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return strVerdictLabel;
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1518031788);
        if (triageMark instanceof TriageMark.Failed) {
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_triage_failed, composer, 0);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return strStringResource2;
        }
        composer.endReplaceGroup();
        String strVerdictLabel2 = verdictLabel(((TriageMark.Done) triageMark).getVerdict(), null, composer, 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strVerdictLabel2;
    }

    private static final String verdictLabel(TriageVerdict triageVerdict, String str, Composer composer, int i) {
        int i2;
        String reason;
        composer.startReplaceGroup(-1580223817);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1580223817, i, -1, "com.wangzan101.mika.proactive.verdictLabel (ProactiveScreen.kt:631)");
        }
        int i3 = WhenMappings.$EnumSwitchMapping$2[triageVerdict.getDecision().ordinal()];
        if (i3 == 1) {
            i2 = R.string.proactive_triage_ignore;
        } else if (i3 == 2) {
            i2 = R.string.proactive_triage_remember;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.string.proactive_triage_surface;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        TriageNote note = triageVerdict.getNote();
        int i4 = note == null ? -1 : WhenMappings.$EnumSwitchMapping$3[note.ordinal()];
        if (i4 == -1) {
            composer.startReplaceGroup(1823352669);
            composer.endReplaceGroup();
            reason = triageVerdict.getReason();
        } else if (i4 == 1) {
            composer.startReplaceGroup(1823347723);
            reason = StringResources_androidKt.stringResource(R.string.proactive_triage_no_verdict, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (i4 != 2) {
                composer.startReplaceGroup(1823346351);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(1823350567);
            reason = StringResources_androidKt.stringResource(R.string.proactive_triage_capped, composer, 0);
            composer.endReplaceGroup();
        }
        String[] strArr = new String[3];
        strArr[0] = strStringResource;
        strArr[1] = str;
        if (StringsKt.isBlank(reason)) {
            reason = null;
        }
        strArr[2] = reason;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ProactiveScreen$lambda$2(State<? extends Set<String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NoticeInbox.Snapshot ProactiveScreen$lambda$3(State<NoticeInbox.Snapshot> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriageConsent ProactiveScreen$lambda$4(State<TriageConsent> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriageState ProactiveScreen$lambda$5(State<TriageState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnState ProactiveScreen$lambda$6(State<LearnState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnLevel ProactiveScreen$lambda$7(State<? extends LearnLevel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$8(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$9(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final Set<String> ProactiveScreen$lambda$10(State<? extends Set<String>> state) {
        return state.getValue();
    }

    private static final Set<String> ProactiveScreen$lambda$11(State<? extends Set<String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ObservedTopic> ProactiveScreen$lambda$12(State<? extends List<ObservedTopic>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContactsView ProactiveScreen$lambda$13(State<ContactsView> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ProactiveScreen$lambda$14(State<Long> state) {
        return state.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveScreen$lambda$15(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$25(MutableState<TriageTarget> mutableState, TriageTarget triageTarget) {
        mutableState.setValue(triageTarget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$36(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$45(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$52(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final BuiltinShellStatus ProactiveScreen$lambda$73(State<? extends BuiltinShellStatus> state) {
        return state.getValue();
    }

    private static final IMikaShell ProactiveScreen$lambda$74(State<? extends IMikaShell> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveScreen$lambda$83(MutableState<Integer> mutableState, Integer num) {
        mutableState.setValue(num);
    }

    private static final long ProactiveScreen$lambda$94(State<Long> state) {
        return state.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveScreen$lambda$110$lambda$109(MutableState mutableState, String it) throws IOException {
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
        mutableState.setValue(StringsKt.take(sb.toString(), 9));
        return Unit.INSTANCE;
    }
}
