package com.wangzan101.mika.proactive;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.usage.ProactiveBudget;
import com.wangzan101.mika.core.proactive.ContactRelation;
import com.wangzan101.mika.core.proactive.ContactType;
import com.wangzan101.mika.core.proactive.DayDigest;
import com.wangzan101.mika.core.proactive.DigestLine;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.LearnLevel;
import com.wangzan101.mika.core.proactive.NoticeEntry;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.ObservedContact;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.SpanDigest;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.core.proactive.TopicKind;
import com.wangzan101.mika.core.proactive.TopicPool;
import com.wangzan101.mika.core.proactive.TriageConsent;
import com.wangzan101.mika.core.proactive.TriageGate;
import com.wangzan101.mika.core.proactive.TriageTarget;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaRadius;
import com.wangzan101.mika.ui.theme.MikaSpace;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aD\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\rH\u0003¢\u0006\u0002\u0010\u000e\u001a\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u001a-\u0010\u0014\u001a\u00020\u0001*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00072\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\rH\u0002\u001a,\u0010\u0018\u001a\u00020\u0001*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00072\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\b\u001aH\u0002¢\u0006\u0002\u0010\u001b\u001a3\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010$\u001a\u001d\u0010%\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'H\u0003¢\u0006\u0002\u0010(\u001a\u001d\u0010)\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'H\u0003¢\u0006\u0002\u0010(\u001a%\u0010*\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020'H\u0003¢\u0006\u0002\u0010.\u001a%\u0010/\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020'H\u0003¢\u0006\u0002\u0010.\u001ao\u00103\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u0002092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010;\u001a\u0002092\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010=\u001a\u0002092\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010?\u001a\u001d\u0010@\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020BH\u0003¢\u0006\u0002\u0010C\u001a%\u0010D\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020E2\u0006\u0010F\u001a\u000209H\u0003¢\u0006\u0002\u0010G\u001a\u001d\u0010H\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020IH\u0003¢\u0006\u0002\u0010J\u001a\u001d\u0010K\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020LH\u0003¢\u0006\u0002\u0010M\u001a\u001d\u0010N\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020OH\u0003¢\u0006\u0002\u0010P\u001a\u001d\u0010Q\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020RH\u0003¢\u0006\u0002\u0010S\u001aG\u0010T\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\f\u00106\u001a\b\u0012\u0004\u0012\u00020U0!2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u0002092\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010Z\u001aE\u0010[\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\\0!2\f\u00106\u001a\b\u0012\u0004\u0012\u00020U0!2\u0012\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010^\u001aU\u0010_\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00070!2\u0006\u0010a\u001a\u00020\u00122\u0006\u0010b\u001a\u00020\u00122\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010e\u001aW\u0010f\u001a\u00020\u00012\u0006\u0010g\u001a\u00020U2\u0006\u0010F\u001a\u0002092\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010h\u001a\u00020i2\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010k\u001ai\u0010l\u001a\u00020\u00012\u0006\u0010m\u001a\u00020\\2\u0006\u0010F\u001a\u0002092\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000b2\u0012\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070o2\u0006\u0010h\u001a\u00020i2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010p\u001a\u0010\u0010q\u001a\u00020\u00122\u0006\u0010r\u001a\u00020sH\u0002\u001a\u0010\u0010t\u001a\u00020\u00122\u0006\u0010u\u001a\u00020vH\u0002\u001ad\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00070x2\f\u00106\u001a\b\u0012\u0004\u0012\u00020U0!2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\\0!2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020E0!2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020{0!2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020}0!2\u000e\b\u0002\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00070xH\u0000\u001a6\u0010\u007f\u001a\u0004\u0018\u00010\u00122\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010{2\u0007\u0010\u0081\u0001\u001a\u0002092\u0007\u0010\u0082\u0001\u001a\u0002092\u0007\u0010\u0083\u0001\u001a\u000209H\u0000¢\u0006\u0003\u0010\u0084\u0001\u001a6\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010}2\u0007\u0010\u0081\u0001\u001a\u0002092\u0006\u0010+\u001a\u00020,2\u0007\u0010\u0083\u0001\u001a\u000209H\u0000¢\u0006\u0003\u0010\u0086\u0001\u001a$\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0088\u0001\u001a\u0002092\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001H\u0000¢\u0006\u0003\u0010\u008b\u0001\"\u000e\u00100\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u008c\u0001²\u0006\u000b\u0010\u008d\u0001\u001a\u000209X\u008a\u0084\u0002²\u0006\u000b\u0010\b\u001a\u00030\u008e\u0001X\u008a\u0084\u0002²\u0006\u0010\u00106\u001a\b\u0012\u0004\u0012\u00020U0!X\u008a\u0084\u0002²\u0006\n\u0010a\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\u001e\u0010\u008f\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020'0\u0090\u00010xX\u008a\u0084\u0002²\u0006\u0011\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020'0xX\u008a\u0084\u0002²\u0006\u000e\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u00020WX\u008a\u0084\u0002²\u0006\u000b\u0010\u0094\u0001\u001a\u00020'X\u008a\u0084\u0002²\u0006\u000b\u0010\u0095\u0001\u001a\u000209X\u008a\u0084\u0002²\u0006\u0010\u0010y\u001a\b\u0012\u0004\u0012\u00020E0!X\u008a\u0084\u0002²\u0006\u0010\u0010z\u001a\b\u0012\u0004\u0012\u00020{0!X\u008a\u0084\u0002²\u0006\u0011\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020}0!X\u008a\u0084\u0002²\u0006\u0011\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020}0!X\u008a\u0084\u0002²\u0006\f\u0010\u0098\u0001\u001a\u00030\u0099\u0001X\u008a\u0084\u0002²\u0006\r\u0010\u009a\u0001\u001a\u0004\u0018\u00010\\X\u008a\u008e\u0002²\u0006\r\u0010\u009b\u0001\u001a\u0004\u0018\u00010UX\u008a\u008e\u0002²\u0006\u000b\u0010\u009c\u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010\u009d\u0001\u001a\u00020'X\u008a\u0084\u0002²\u0006\u000e\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010 \u0001\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\u000b\u0010¡\u0001\u001a\u000209X\u008a\u008e\u0002²\u0006\r\u0010¢\u0001\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\u0017\u0010£\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070oX\u008a\u008e\u0002²\u0006\u0012\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u00010!X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u000209X\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u000209X\u008a\u008e\u0002²\u0006\r\u0010~\u001a\u0005\u0018\u00010¦\u0001X\u008a\u0084\u0002"}, d2 = {"ProactiveLearnScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LazyPage", TerminalActivity.EXTRA_TITLE, "", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "cardRowShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "i", "", "n", "card", "id", "build", "Lcom/wangzan101/mika/proactive/CardRows;", "label", "text", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "digestSub", "ui", "Lcom/wangzan101/mika/proactive/KnowUi;", TaskService.EXTRA_BRIEF, "lines", "", "Lcom/wangzan101/mika/core/proactive/DigestLine;", "empty", "(Lcom/wangzan101/mika/proactive/KnowUi;Ljava/lang/String;Ljava/util/List;ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "dayTitle", "day", "", "(Lcom/wangzan101/mika/proactive/KnowUi;JLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "daySub", "spanTitle", "kind", "Lcom/wangzan101/mika/core/proactive/SpanKind;", RootControl.KEY_START, "(Lcom/wangzan101/mika/proactive/KnowUi;Lcom/wangzan101/mika/core/proactive/SpanKind;JLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "spanSub", "INDEX_DAYS", "INDEX_WEEKS", "INDEX_MONTHS", "IndexPage", "scroll", "Landroidx/compose/foundation/ScrollState;", "topics", "contacts", "moreDays", "", "onMoreDays", "moreWeeks", "onMoreWeeks", "moreMonths", "onMoreMonths", "(Lcom/wangzan101/mika/proactive/KnowUi;Landroidx/compose/foundation/ScrollState;IIZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DayPage", "page", "Lcom/wangzan101/mika/proactive/KnowPage$Day;", "(Lcom/wangzan101/mika/proactive/KnowUi;Lcom/wangzan101/mika/proactive/KnowPage$Day;Landroidx/compose/runtime/Composer;I)V", "NoteRow", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "first", "(Lcom/wangzan101/mika/proactive/KnowUi;Lcom/wangzan101/mika/core/proactive/DigestNote;ZLandroidx/compose/runtime/Composer;I)V", "SpanPage", "Lcom/wangzan101/mika/proactive/KnowPage$Span;", "(Lcom/wangzan101/mika/proactive/KnowUi;Lcom/wangzan101/mika/proactive/KnowPage$Span;Landroidx/compose/runtime/Composer;I)V", "DayLinePage", "Lcom/wangzan101/mika/proactive/KnowPage$DayLine;", "(Lcom/wangzan101/mika/proactive/KnowUi;Lcom/wangzan101/mika/proactive/KnowPage$DayLine;Landroidx/compose/runtime/Composer;I)V", "SpanLinePage", "Lcom/wangzan101/mika/proactive/KnowPage$SpanLine;", "(Lcom/wangzan101/mika/proactive/KnowUi;Lcom/wangzan101/mika/proactive/KnowPage$SpanLine;Landroidx/compose/runtime/Composer;I)V", "NotePage", "Lcom/wangzan101/mika/proactive/KnowPage$Note;", "(Lcom/wangzan101/mika/proactive/KnowUi;Lcom/wangzan101/mika/proactive/KnowPage$Note;Landroidx/compose/runtime/Composer;I)V", "TopicsPage", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "level", "Lcom/wangzan101/mika/core/proactive/LearnLevel;", "storeUnavailable", "onMerge", "(Lcom/wangzan101/mika/proactive/KnowUi;Ljava/util/List;Lcom/wangzan101/mika/core/proactive/LearnLevel;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ContactsPage", "Lcom/wangzan101/mika/core/proactive/ObservedContact;", "onRelation", "(Lcom/wangzan101/mika/proactive/KnowUi;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ClearPage", "clearable", "topicsBlocked", "contactsBlocked", "onClearAll", "onClearApp", "(Lcom/wangzan101/mika/proactive/KnowUi;Ljava/util/List;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "TopicRow", "t", "dateFormat", "Ljava/text/DateFormat;", "onDelete", "(Lcom/wangzan101/mika/core/proactive/ObservedTopic;ZLkotlin/jvm/functions/Function1;Ljava/text/DateFormat;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ContactRow", "c", "topicLabels", "", "(Lcom/wangzan101/mika/core/proactive/ObservedContact;ZLkotlin/jvm/functions/Function1;Ljava/util/Map;Ljava/text/DateFormat;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "relationLabel", "r", "Lcom/wangzan101/mika/core/proactive/ContactRelation;", "kindLabel", "k", "Lcom/wangzan101/mika/core/proactive/TopicKind;", "clearableApps", "", "notes", "days", "Lcom/wangzan101/mika/core/proactive/DayDigest;", "spans", "Lcom/wangzan101/mika/core/proactive/SpanDigest;", "raw", "dayNote", "digest", "removed", "isToday", "canMake", "(Lcom/wangzan101/mika/core/proactive/DayDigest;ZZZ)Ljava/lang/Integer;", "spanNote", "(Lcom/wangzan101/mika/core/proactive/SpanDigest;ZLcom/wangzan101/mika/core/proactive/SpanKind;Z)Ljava/lang/Integer;", "makeBlocked", "budgetOut", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/proactive/LearnStatus;", "(ZLcom/wangzan101/mika/proactive/LearnStatus;)Ljava/lang/Integer;", "app_release", PocketGuardManager.ENABLED, "Lcom/wangzan101/mika/proactive/LearnState;", "removedSpans", "Lkotlin/Pair;", "removedDays", "consent", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "limit", "digestOn", "weeks", "months", "contactsView", "Lcom/wangzan101/mika/proactive/ContactsView;", "editRelation", "merging", "usageTick", "version", "target", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", "targetRead", "confirmClearAll", "confirmClearApp", "labels", "stack", "Lcom/wangzan101/mika/proactive/KnowPage;", "Lcom/wangzan101/mika/proactive/RawNotices;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProactiveLearnScreenKt {
    private static final int INDEX_DAYS = 7;
    private static final int INDEX_MONTHS = 3;
    private static final int INDEX_WEEKS = 4;

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ContactRelation.values().length];
            try {
                iArr[ContactRelation.Family.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContactRelation.Partner.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContactRelation.Friend.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ContactRelation.Colleague.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ContactRelation.Classmate.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ContactRelation.Other.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ContactRelation.Unknown.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TopicKind.values().length];
            try {
                iArr2[TopicKind.Interest.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TopicKind.Follow.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TopicKind.Shopping.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TopicKind.Service.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TopicKind.Routine.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ClearPage$lambda$200(KnowUi knowUi, List list, int i, int i2, Function0 function0, Function1 function1, int i3, Composer composer, int i4) {
        ClearPage(knowUi, list, i, i2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactRow$lambda$203(ObservedContact observedContact, boolean z, Function1 function1, Map map, DateFormat dateFormat, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        ContactRow(observedContact, z, function1, map, dateFormat, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactsPage$lambda$199(KnowUi knowUi, List list, List list2, Function1 function1, int i, Composer composer, int i2) {
        ContactsPage(knowUi, list, list2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayLinePage$lambda$161(KnowUi knowUi, KnowPage.DayLine dayLine, int i, Composer composer, int i2) {
        DayLinePage(knowUi, dayLine, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPage$lambda$137(KnowUi knowUi, KnowPage.Day day, int i, Composer composer, int i2) {
        DayPage(knowUi, day, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndexPage$lambda$126(KnowUi knowUi, ScrollState scrollState, int i, int i2, boolean z, Function0 function0, boolean z2, Function0 function1, boolean z3, Function0 function2, int i3, Composer composer, int i4) {
        IndexPage(knowUi, scrollState, i, i2, z, function0, z2, function1, z3, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LazyPage$lambda$115(String str, Function0 function0, LazyListState lazyListState, Function1 function1, int i, Composer composer, int i2) {
        LazyPage(str, function0, lazyListState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotePage$lambda$169(KnowUi knowUi, KnowPage.Note note, int i, Composer composer, int i2) {
        NotePage(knowUi, note, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotePage$lambda$177(KnowUi knowUi, KnowPage.Note note, int i, Composer composer, int i2) {
        NotePage(knowUi, note, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoteRow$lambda$140(KnowUi knowUi, DigestNote digestNote, boolean z, int i, Composer composer, int i2) {
        NoteRow(knowUi, digestNote, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$114(Function0 function0, int i, Composer composer, int i2) {
        ProactiveLearnScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpanLinePage$lambda$167(KnowUi knowUi, KnowPage.SpanLine spanLine, int i, Composer composer, int i2) {
        SpanLinePage(knowUi, spanLine, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpanPage$lambda$152(KnowUi knowUi, KnowPage.Span span, int i, Composer composer, int i2) {
        SpanPage(knowUi, span, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopicRow$lambda$201(ObservedTopic observedTopic, boolean z, Function1 function1, DateFormat dateFormat, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        TopicRow(observedTopic, z, function1, dateFormat, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopicsPage$lambda$187(KnowUi knowUi, List list, LearnLevel learnLevel, boolean z, Function1 function1, int i, Composer composer, int i2) {
        TopicsPage(knowUi, list, learnLevel, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:245:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:247:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:249:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:253:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:255:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:259:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:260:0x0aeb  */
    /* JADX WARN: Code duplicated, block: B:264:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:267:0x0b2b A[LOOP:3: B:265:0x0b25->B:267:0x0b2b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:273:0x0b64  */
    /* JADX WARN: Code duplicated, block: B:276:0x0b89 A[LOOP:1: B:274:0x0b83->B:276:0x0b89, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:280:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:286:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:291:0x0c30  */
    /* JADX WARN: Code duplicated, block: B:293:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:294:0x0c4a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0ca3  */
    /* JADX WARN: Code duplicated, block: B:310:0x0bb9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0ba5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0187  */
    public static final void ProactiveLearnScreen(final Function0<Unit> onBack, Composer composer, final int i) {
        boolean z;
        boolean z2;
        int i2;
        SnapshotMutationPolicy snapshotMutationPolicy;
        final List listEmptyList;
        ProactiveRuntime proactiveRuntime;
        MutableState mutableState;
        final MutableState mutableState2;
        int i3;
        final MutableState mutableState3;
        final MutableState mutableState4;
        final MutableState mutableState5;
        final MutableState mutableState6;
        ProactiveRuntime proactiveRuntime2;
        final ObservedContact observedContactProactiveLearnScreen$lambda$16;
        final ObservedTopic observedTopicProactiveLearnScreen$lambda$19;
        boolean zChanged;
        ArrayList arrayListRememberedValue;
        ArrayList arrayList;
        Iterator<T> it;
        Object obj;
        boolean zChanged2;
        ArrayList arrayListRememberedValue2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList2;
        Iterator it2;
        ObservedTopic observedTopic;
        Object objRememberedValue;
        int i4;
        final String strProactiveLearnScreen$lambda$44;
        Object objRememberedValue2;
        final MutableState mutableState7;
        Object objRememberedValue3;
        Object objRememberedValue4;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1081427724);
        int i5 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i : i;
        if ((i5 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1081427724, i5, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen (ProactiveLearnScreen.kt:179)");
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
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(proactive.getLearnState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(proactive.getLearnTopics(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(proactive.getLearnTopicsBlocked(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState5 = SnapshotStateKt.collectAsState(proactive.getLearnDigestRemoved(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState6 = SnapshotStateKt.collectAsState(proactive.getLearnDigestRemovedDays(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState7 = SnapshotStateKt.collectAsState(proactive.getConsent(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState8 = SnapshotStateKt.collectAsState(proactive.getLearnLevel(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState9 = SnapshotStateKt.collectAsState(proactive.getTriageLimit(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState10 = SnapshotStateKt.collectAsState(proactive.getLearnDigest(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState11 = SnapshotStateKt.collectAsState(proactive.getLearnDigestNotes(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState12 = SnapshotStateKt.collectAsState(proactive.getLearnDigestDays(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState13 = SnapshotStateKt.collectAsState(proactive.getLearnDigestWeeks(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState14 = SnapshotStateKt.collectAsState(proactive.getLearnDigestMonths(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState15 = SnapshotStateKt.collectAsState(proactive.getLearnContactsView(), null, composerStartRestartGroup, 0, 1);
            List<ObservedContact> contacts = ProactiveLearnScreen$lambda$14(stateCollectAsState15).getContacts();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            boolean zProactiveLearnScreen$lambda$0 = ProactiveLearnScreen$lambda$0(stateCollectAsState);
            Object objProactiveLearnScreen$lambda$1 = ProactiveLearnScreen$lambda$1(stateCollectAsState2);
            long jProactiveLearnScreen$lambda$8 = ProactiveLearnScreen$lambda$8(stateCollectAsState9);
            int iProactiveLearnScreen$lambda$22 = ProactiveLearnScreen$lambda$22(mutableState10);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged3 = composerStartRestartGroup.changed(zProactiveLearnScreen$lambda$0) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$1) | composerStartRestartGroup.changed(jProactiveLearnScreen$lambda$8) | composerStartRestartGroup.changed(iProactiveLearnScreen$lambda$22);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                if (ProactiveLearnScreen$lambda$0(stateCollectAsState)) {
                    Pair<Long, Long> pairTriageUsage = proactive.triageUsage();
                    if (ProactiveBudget.INSTANCE.exhausted(pairTriageUsage.component1().longValue(), pairTriageUsage.component2().longValue(), ProactiveLearnScreen$lambda$8(stateCollectAsState9)) != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                objRememberedValue8 = Boolean.valueOf(z);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            boolean zBooleanValue = ((Boolean) objRememberedValue8).booleanValue();
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-129991844);
            if (ProactiveLearnScreen$lambda$0(stateCollectAsState)) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = proactive.usageVersion();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                composerStartRestartGroup.endReplaceGroup();
                Long lValueOf = Long.valueOf(ProactiveLearnScreen$lambda$27(SnapshotStateKt.collectAsState((StateFlow) objRememberedValue9, null, composerStartRestartGroup, 0, 1)));
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = (Function2) new ProactiveLearnScreenKt$ProactiveLearnScreen$1$1(mutableState10, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(lValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue10, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue11;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                z2 = false;
                objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            } else {
                z2 = false;
            }
            final MutableState mutableState12 = (MutableState) objRememberedValue12;
            composerStartRestartGroup.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(ProactiveLearnScreen$lambda$0(stateCollectAsState));
            TriageConsent triageConsentProactiveLearnScreen$lambda$6 = ProactiveLearnScreen$lambda$6(stateCollectAsState7);
            Integer numValueOf = Integer.valueOf(ProactiveLearnScreen$lambda$33(mutableState12));
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged4 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(proactive);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = (Function2) new ProactiveLearnScreenKt$ProactiveLearnScreen$2$1(proactive, stateCollectAsState, mutableState11, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean z3 = z2;
            EffectsKt.LaunchedEffect(boolValueOf, triageConsentProactiveLearnScreen$lambda$6, numValueOf, (Function2) objRememberedValue13, composerStartRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(proactive);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$39$lambda$38(proactive, mutableState12, (LifecycleResumePauseEffectScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            composerStartRestartGroup.endReplaceGroup();
            LifecycleEffectKt.LifecycleResumeEffect(unit, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue14, composerStartRestartGroup, 6, 2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                i2 = 2;
                snapshotMutationPolicy = null;
                objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            } else {
                i2 = 2;
                snapshotMutationPolicy = null;
            }
            MutableState mutableState13 = (MutableState) objRememberedValue15;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, i2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            MutableState mutableState14 = (MutableState) objRememberedValue16;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            MutableState mutableState15 = (MutableState) objRememberedValue17;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit2 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(mikaApp);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = (Function2) new ProactiveLearnScreenKt$ProactiveLearnScreen$4$1(mikaApp, mutableState15, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue18, composerStartRestartGroup, 6);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = android.text.format.DateFormat.getMediumDateFormat(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            DateFormat dateFormat = (DateFormat) objRememberedValue19;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = android.text.format.DateFormat.getTimeFormat(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            DateFormat dateFormat2 = (DateFormat) objRememberedValue20;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue21 = android.icu.text.DateFormat.getInstanceForSkeleton("MMMd", Locale.getDefault());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue21);
            }
            android.icu.text.DateFormat dateFormat3 = (android.icu.text.DateFormat) objRememberedValue21;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue22 = android.icu.text.DateFormat.getInstanceForSkeleton(DatePickerDefaults.YearMonthSkeleton, Locale.getDefault());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            android.icu.text.DateFormat dateFormat4 = (android.icu.text.DateFormat) objRememberedValue22;
            composerStartRestartGroup.endReplaceGroup();
            boolean z4 = (ProactiveLearnScreen$lambda$0(stateCollectAsState) && ProactiveLearnScreen$lambda$9(stateCollectAsState10) && TriageGate.INSTANCE.of(ProactiveLearnScreen$lambda$0(stateCollectAsState), ProactiveLearnScreen$lambda$6(stateCollectAsState7), ProactiveLearnScreen$lambda$30(mutableState11)) == TriageGate.Ready) ? true : z3 ? 1 : 0;
            Integer numMakeBlocked = makeBlocked(zBooleanValue, ProactiveLearnScreen$lambda$1(stateCollectAsState2).getStatus());
            composerStartRestartGroup.startReplaceGroup(-129924634);
            String strStringResource = numMakeBlocked == null ? null : StringResources_androidKt.stringResource(numMakeBlocked.intValue(), composerStartRestartGroup, z3 ? 1 : 0);
            composerStartRestartGroup.endReplaceGroup();
            long epochDay = LocalDate.now().toEpochDay();
            Object objProactiveLearnScreen$lambda$10 = ProactiveLearnScreen$lambda$10(stateCollectAsState11);
            Object objProactiveLearnScreen$lambda$11 = ProactiveLearnScreen$lambda$11(stateCollectAsState12);
            Object objProactiveLearnScreen$lambda$12 = ProactiveLearnScreen$lambda$12(stateCollectAsState13);
            Object objProactiveLearnScreen$lambda$13 = ProactiveLearnScreen$lambda$13(stateCollectAsState14);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged5 = composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$10) | composerStartRestartGroup.changed(epochDay) | composerStartRestartGroup.changed(z4) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$11) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$12) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$13);
            Object objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue23 = new KnowData(epochDay, z4, ProactiveLearnScreen$lambda$10(stateCollectAsState11), ProactiveLearnScreen$lambda$11(stateCollectAsState12), ProactiveLearnScreen$lambda$12(stateCollectAsState13), ProactiveLearnScreen$lambda$13(stateCollectAsState14));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            }
            KnowData knowData = (KnowData) objRememberedValue23;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue24 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue24 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            }
            final MutableState mutableState16 = (MutableState) objRememberedValue24;
            composerStartRestartGroup.endReplaceGroup();
            List<KnowPage> listProactiveLearnScreen$lambda$57 = ProactiveLearnScreen$lambda$57(mutableState16);
            if (listProactiveLearnScreen$lambda$57.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            ListIterator<KnowPage> listIterator = listProactiveLearnScreen$lambda$57.listIterator(listProactiveLearnScreen$lambda$57.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (knowData.valid(listIterator.previous())) {
                        listEmptyList = CollectionsKt.take(listProactiveLearnScreen$lambda$57, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
            }
            List<KnowPage> listProactiveLearnScreen$lambda$58 = ProactiveLearnScreen$lambda$57(mutableState16);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(listEmptyList);
            Object objRememberedValue25 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue25 = (Function2) new ProactiveLearnScreenKt$ProactiveLearnScreen$5$1(listEmptyList, mutableState16, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(listEmptyList, listProactiveLearnScreen$lambda$58, (Function2) objRememberedValue25, composerStartRestartGroup, 0);
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue26 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue26 = new HashMap();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
            }
            final HashMap map = (HashMap) objRememberedValue26;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(map) | composerStartRestartGroup.changedInstance(listEmptyList);
            Object objRememberedValue27 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue27 = (Function2) new ProactiveLearnScreenKt$ProactiveLearnScreen$6$1(map, listEmptyList, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue27);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(listEmptyList, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue27, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(listEmptyList) | ((i5 & 14) == 4);
            Object objRememberedValue28 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$64$lambda$63(listEmptyList, onBack, mutableState16);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue28);
            }
            Function0 function0 = (Function0) objRememberedValue28;
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, function0, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue29 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue29 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue29);
            }
            final MutableState mutableState17 = (MutableState) objRememberedValue29;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue30 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue30 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue30 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue30);
            }
            final MutableState mutableState18 = (MutableState) objRememberedValue30;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue31 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue31 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue31);
            }
            final MutableState mutableState19 = (MutableState) objRememberedValue31;
            composerStartRestartGroup.endReplaceGroup();
            Set<Long> setProactiveLearnScreen$lambda$5 = ProactiveLearnScreen$lambda$5(stateCollectAsState6);
            Set<Pair<SpanKind, Long>> setProactiveLearnScreen$lambda$4 = ProactiveLearnScreen$lambda$4(stateCollectAsState5);
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue32 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue32 = (KFunction) new ProactiveLearnScreenKt$ProactiveLearnScreen$ui$1$1(mutableState15);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue32);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function1 function1 = (Function1) ((KFunction) objRememberedValue32);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(dateFormat3);
            Object objRememberedValue33 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6 || objRememberedValue33 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue33 = (KFunction) new ProactiveLearnScreenKt$ProactiveLearnScreen$ui$2$1(dateFormat3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue33);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function1 function2 = (Function1) ((KFunction) objRememberedValue33);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(dateFormat4);
            Object objRememberedValue34 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance7 || objRememberedValue34 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue34 = (KFunction) new ProactiveLearnScreenKt$ProactiveLearnScreen$ui$3$1(dateFormat4);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue34);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function1 function3 = (Function1) ((KFunction) objRememberedValue34);
            Intrinsics.checkNotNull(dateFormat);
            Intrinsics.checkNotNull(dateFormat2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(map);
            Object objRememberedValue35 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance8 || objRememberedValue35 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue35 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$79$lambda$78(map, (KnowPage) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue35);
            }
            Function1 function4 = (Function1) objRememberedValue35;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(listEmptyList);
            Object objRememberedValue36 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance9 || objRememberedValue36 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue36 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$81$lambda$80(listEmptyList, mutableState16, (KnowPage) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue36);
            }
            composerStartRestartGroup.endReplaceGroup();
            KnowUi knowUi = new KnowUi(proactive, knowData, setProactiveLearnScreen$lambda$5, setProactiveLearnScreen$lambda$4, function1, function2, function3, dateFormat, dateFormat2, strStringResource, function4, (Function1) objRememberedValue36, function0);
            KnowPage knowPage = (KnowPage) CollectionsKt.lastOrNull(listEmptyList);
            if (knowPage == null) {
                composerStartRestartGroup.startReplaceGroup(-129882680);
                int size = ProactiveLearnScreen$lambda$2(stateCollectAsState3).size();
                int size2 = contacts.size();
                boolean zProactiveLearnScreen$lambda$66 = ProactiveLearnScreen$lambda$66(mutableState17);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue37 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue37 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue37 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda41
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$83$lambda$82(mutableState17);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue37);
                }
                Function0 function5 = (Function0) objRememberedValue37;
                composerStartRestartGroup.endReplaceGroup();
                boolean zProactiveLearnScreen$lambda$69 = ProactiveLearnScreen$lambda$69(mutableState18);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue38 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue38 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue38 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$85$lambda$84(mutableState18);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue38);
                }
                Function0 function6 = (Function0) objRememberedValue38;
                composerStartRestartGroup.endReplaceGroup();
                boolean zProactiveLearnScreen$lambda$72 = ProactiveLearnScreen$lambda$72(mutableState19);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue39 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue39 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue39 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda43
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$87$lambda$86(mutableState19);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue39);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = mutableState14;
                proactiveRuntime = proactive;
                i3 = 5004770;
                IndexPage(knowUi, scrollStateRememberScrollState, size, size2, zProactiveLearnScreen$lambda$66, function5, zProactiveLearnScreen$lambda$69, function6, zProactiveLearnScreen$lambda$72, (Function0) objRememberedValue39, composerStartRestartGroup, 818085888);
                composerStartRestartGroup.endReplaceGroup();
                mutableState5 = mutableState15;
                mutableState2 = mutableState13;
            } else {
                proactiveRuntime = proactive;
                mutableState = mutableState14;
                mutableState2 = mutableState13;
                i3 = 5004770;
                if (knowPage instanceof KnowPage.Day) {
                    composerStartRestartGroup.startReplaceGroup(-129875939);
                    DayPage(knowUi, (KnowPage.Day) knowPage, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (knowPage instanceof KnowPage.Span) {
                    composerStartRestartGroup.startReplaceGroup(-129874466);
                    SpanPage(knowUi, (KnowPage.Span) knowPage, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (knowPage instanceof KnowPage.DayLine) {
                    composerStartRestartGroup.startReplaceGroup(-129872863);
                    DayLinePage(knowUi, (KnowPage.DayLine) knowPage, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (knowPage instanceof KnowPage.SpanLine) {
                    composerStartRestartGroup.startReplaceGroup(-129871134);
                    SpanLinePage(knowUi, (KnowPage.SpanLine) knowPage, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    if (knowPage instanceof KnowPage.Note) {
                        composerStartRestartGroup.startReplaceGroup(-129869506);
                        NotePage(knowUi, (KnowPage.Note) knowPage, composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else if (Intrinsics.areEqual(knowPage, KnowPage.Topics.INSTANCE)) {
                        composerStartRestartGroup.startReplaceGroup(-129867960);
                        List<ObservedTopic> listProactiveLearnScreen$lambda$2 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                        LearnLevel learnLevelProactiveLearnScreen$lambda$7 = ProactiveLearnScreen$lambda$7(stateCollectAsState8);
                        boolean z5 = ProactiveLearnScreen$lambda$1(stateCollectAsState2).getStatus() == LearnStatus.StoreUnavailable;
                        composerStartRestartGroup.startReplaceGroup(5004770);
                        Object objRememberedValue40 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue40 == Composer.INSTANCE.getEmpty()) {
                            mutableState3 = mutableState9;
                            objRememberedValue40 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda45
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$89$lambda$88(mutableState3, (ObservedTopic) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue40);
                        } else {
                            mutableState3 = mutableState9;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        TopicsPage(knowUi, listProactiveLearnScreen$lambda$2, learnLevelProactiveLearnScreen$lambda$7, z5, (Function1) objRememberedValue40, composerStartRestartGroup, CpioConstants.C_ISBLK);
                        composerStartRestartGroup.endReplaceGroup();
                        mutableState5 = mutableState15;
                        mutableState4 = mutableState8;
                        mutableState6 = mutableState;
                    } else {
                        mutableState3 = mutableState9;
                        if (Intrinsics.areEqual(knowPage, KnowPage.Contacts.INSTANCE)) {
                            composerStartRestartGroup.startReplaceGroup(-129864092);
                            List<ObservedTopic> listProactiveLearnScreen$lambda$3 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            Object objRememberedValue41 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue41 == Composer.INSTANCE.getEmpty()) {
                                mutableState4 = mutableState8;
                                objRememberedValue41 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda46
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$91$lambda$90(mutableState4, (ObservedContact) obj2);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue41);
                            } else {
                                mutableState4 = mutableState8;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ContactsPage(knowUi, contacts, listProactiveLearnScreen$lambda$3, (Function1) objRememberedValue41, composerStartRestartGroup, 3072);
                            composerStartRestartGroup.endReplaceGroup();
                            mutableState5 = mutableState15;
                            mutableState6 = mutableState;
                        } else {
                            mutableState4 = mutableState8;
                            if (!Intrinsics.areEqual(knowPage, KnowPage.Clear.INSTANCE)) {
                                composerStartRestartGroup.startReplaceGroup(-129883530);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(-129861123);
                            Object objProactiveLearnScreen$lambda$2 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                            Object objProactiveLearnScreen$lambda$14 = ProactiveLearnScreen$lambda$10(stateCollectAsState11);
                            Object objProactiveLearnScreen$lambda$15 = ProactiveLearnScreen$lambda$11(stateCollectAsState12);
                            Object objProactiveLearnScreen$lambda$16 = ProactiveLearnScreen$lambda$12(stateCollectAsState13);
                            Object objProactiveLearnScreen$lambda$17 = ProactiveLearnScreen$lambda$13(stateCollectAsState14);
                            Object journalApps = ProactiveLearnScreen$lambda$1(stateCollectAsState2).getJournalApps();
                            Object objProactiveLearnScreen$lambda$47 = ProactiveLearnScreen$lambda$47(mutableState15);
                            composerStartRestartGroup.startReplaceGroup(-1224400529);
                            boolean zChanged6 = composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$2) | composerStartRestartGroup.changed(contacts) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$14) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$15) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$16) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$17) | composerStartRestartGroup.changed(journalApps) | composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$47);
                            Object objRememberedValue42 = composerStartRestartGroup.rememberedValue();
                            if (zChanged6 || objRememberedValue42 == Composer.INSTANCE.getEmpty()) {
                                mutableState5 = mutableState15;
                                objRememberedValue42 = CollectionsKt.sortedWith(clearableApps(ProactiveLearnScreen$lambda$2(stateCollectAsState3), contacts, ProactiveLearnScreen$lambda$10(stateCollectAsState11), ProactiveLearnScreen$lambda$11(stateCollectAsState12), CollectionsKt.plus((Collection) ProactiveLearnScreen$lambda$12(stateCollectAsState13), (Iterable) ProactiveLearnScreen$lambda$13(stateCollectAsState14)), ProactiveLearnScreen$lambda$1(stateCollectAsState2).getJournalApps()), new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$lambda$93$$inlined$sortedBy$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t, T t2) {
                                        String lowerCase = ProactiveLearnScreenKt.ProactiveLearnScreen$label(mutableState5, (String) t).toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                        String lowerCase2 = ProactiveLearnScreenKt.ProactiveLearnScreen$label(mutableState5, (String) t2).toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                        return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                                    }
                                });
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue42);
                            } else {
                                mutableState5 = mutableState15;
                            }
                            List list = (List) objRememberedValue42;
                            composerStartRestartGroup.endReplaceGroup();
                            int iProactiveLearnScreen$lambda$3 = ProactiveLearnScreen$lambda$3(stateCollectAsState4);
                            int blocked = ProactiveLearnScreen$lambda$14(stateCollectAsState15).getBlocked();
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            Object objRememberedValue43 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue43 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue43 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda47
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$95$lambda$94(mutableState2);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue43);
                            }
                            Function0 function7 = (Function0) objRememberedValue43;
                            composerStartRestartGroup.endReplaceGroup();
                            composerStartRestartGroup.startReplaceGroup(5004770);
                            Object objRememberedValue44 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue44 == Composer.INSTANCE.getEmpty()) {
                                mutableState6 = mutableState;
                                objRememberedValue44 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$97$lambda$96(mutableState6, (String) obj2);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue44);
                            } else {
                                mutableState6 = mutableState;
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            ClearPage(knowUi, list, iProactiveLearnScreen$lambda$3, blocked, function7, (Function1) objRememberedValue44, composerStartRestartGroup, 221184);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
                    composerStartRestartGroup.startReplaceGroup(-129848653);
                    if (ProactiveLearnScreen$lambda$41(mutableState2)) {
                        composerStartRestartGroup.startReplaceGroup(i3);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$99$lambda$98(mutableState2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ProactiveRuntime proactiveRuntime3 = proactiveRuntime;
                        proactiveRuntime2 = proactiveRuntime3;
                        DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8197getLambda$1820178319$app_release(), ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8195getLambda$1675768624$app_release(), ComposableLambdaKt.rememberComposableLambda(-1531358929, true, new AnonymousClass16(proactiveRuntime3, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1386949234, true, new AnonymousClass17(mutableState2), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
                    } else {
                        proactiveRuntime2 = proactiveRuntime;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    observedContactProactiveLearnScreen$lambda$16 = ProactiveLearnScreen$lambda$16(mutableState4);
                    composerStartRestartGroup.startReplaceGroup(-129826717);
                    if (observedContactProactiveLearnScreen$lambda$16 != null) {
                        composerStartRestartGroup.startReplaceGroup(i3);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda34
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$102$lambda$101$lambda$100(mutableState4);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableLambdaKt.rememberComposableLambda(1336951097, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$18$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i6) {
                                if ((i6 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1336951097, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:304)");
                                }
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_relation_title, new Object[]{observedContactProactiveLearnScreen$lambda$16.getName()}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2098832408, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$18$3(observedContactProactiveLearnScreen$lambda$16, proactiveRuntime2, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1434253577, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$18$4(mutableState4), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    observedTopicProactiveLearnScreen$lambda$19 = ProactiveLearnScreen$lambda$19(mutableState3);
                    composerStartRestartGroup.startReplaceGroup(-129785429);
                    if (observedTopicProactiveLearnScreen$lambda$19 == null) {
                        i4 = 54;
                    } else {
                        Object id = observedTopicProactiveLearnScreen$lambda$19.getId();
                        composerStartRestartGroup.startReplaceGroup(i3);
                        zChanged = composerStartRestartGroup.changed(id);
                        arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                            List<ObservedTopic> listMergeCandidates = TopicPool.INSTANCE.mergeCandidates(observedTopicProactiveLearnScreen$lambda$19, ProactiveLearnScreen$lambda$2(stateCollectAsState3), System.currentTimeMillis());
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMergeCandidates, 10));
                            it = listMergeCandidates.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((ObservedTopic) it.next()).getId());
                            }
                            arrayListRememberedValue = arrayList;
                            composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                        }
                        obj = (List) arrayListRememberedValue;
                        composerStartRestartGroup.endReplaceGroup();
                        Object objProactiveLearnScreen$lambda$3 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                        composerStartRestartGroup.startReplaceGroup(-1633490746);
                        zChanged2 = composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$3) | composerStartRestartGroup.changed(obj);
                        arrayListRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2 || arrayListRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            List<ObservedTopic> listProactiveLearnScreen$lambda$4 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listProactiveLearnScreen$lambda$4, 10)), 16));
                            for (Object obj2 : listProactiveLearnScreen$lambda$4) {
                                linkedHashMap.put(((ObservedTopic) obj2).getId(), obj2);
                            }
                            arrayList2 = new ArrayList();
                            it2 = ((Iterable) obj).iterator();
                            while (it2.hasNext()) {
                                observedTopic = (ObservedTopic) linkedHashMap.get((String) it2.next());
                                if (observedTopic != null) {
                                    arrayList2.add(observedTopic);
                                }
                            }
                            arrayListRememberedValue2 = arrayList2;
                            composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue2);
                        }
                        List list2 = (List) arrayListRememberedValue2;
                        composerStartRestartGroup.endReplaceGroup();
                        composerStartRestartGroup.startReplaceGroup(i3);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$110$lambda$109$lambda$108(mutableState3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        i4 = 54;
                        DialogKt.MikaDialog((Function0) objRememberedValue, null, ComposableLambdaKt.rememberComposableLambda(-637636439, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$19$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i6) {
                                if ((i6 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-637636439, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:335)");
                                }
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_topic_merge_title, new Object[]{observedTopicProactiveLearnScreen$lambda$19.getLabel()}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1311703224, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$19$3(list2, proactiveRuntime2, observedTopicProactiveLearnScreen$lambda$19, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1985770009, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$19$4(mutableState3), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                        Unit unit5 = Unit.INSTANCE;
                        Unit unit6 = Unit.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    strProactiveLearnScreen$lambda$44 = ProactiveLearnScreen$lambda$44(mutableState6);
                    if (strProactiveLearnScreen$lambda$44 != null) {
                        composerStartRestartGroup.startReplaceGroup(i3);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            mutableState7 = mutableState6;
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$113$lambda$112$lambda$111(mutableState7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            mutableState7 = mutableState6;
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        DialogKt.MikaDialog((Function0) objRememberedValue2, null, ComposableLambdaKt.rememberComposableLambda(-769513254, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$20$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i6) {
                                if ((i6 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-769513254, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:356)");
                                }
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_clear_app, new Object[]{ProactiveLearnScreenKt.ProactiveLearnScreen$label(mutableState5, strProactiveLearnScreen$lambda$44)}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(-759742693, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$20$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i6) {
                                if ((i6 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-759742693, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:357)");
                                }
                                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_clear_app_body, new Object[]{ProactiveLearnScreenKt.ProactiveLearnScreen$label(mutableState5, strProactiveLearnScreen$lambda$44)}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(-749972132, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$20$4(proactiveRuntime2, strProactiveLearnScreen$lambda$44, mutableState7), composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(-740201571, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$20$5(mutableState7), composerStartRestartGroup, i4), null, composerStartRestartGroup, 224646, 66);
                        Unit unit7 = Unit.INSTANCE;
                        Unit unit8 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                mutableState5 = mutableState15;
            }
            mutableState3 = mutableState9;
            mutableState4 = mutableState8;
            mutableState6 = mutableState;
            composerStartRestartGroup.startReplaceGroup(-129848653);
            if (ProactiveLearnScreen$lambda$41(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(i3);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$99$lambda$98(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                ProactiveRuntime proactiveRuntime4 = proactiveRuntime;
                proactiveRuntime2 = proactiveRuntime4;
                DialogKt.MikaDialog((Function0) objRememberedValue4, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8197getLambda$1820178319$app_release(), ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8195getLambda$1675768624$app_release(), ComposableLambdaKt.rememberComposableLambda(-1531358929, true, new AnonymousClass16(proactiveRuntime4, mutableState2), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1386949234, true, new AnonymousClass17(mutableState2), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            } else {
                proactiveRuntime2 = proactiveRuntime;
            }
            composerStartRestartGroup.endReplaceGroup();
            observedContactProactiveLearnScreen$lambda$16 = ProactiveLearnScreen$lambda$16(mutableState4);
            composerStartRestartGroup.startReplaceGroup(-129826717);
            if (observedContactProactiveLearnScreen$lambda$16 != null) {
                composerStartRestartGroup.startReplaceGroup(i3);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$102$lambda$101$lambda$100(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableLambdaKt.rememberComposableLambda(1336951097, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$18$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1336951097, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:304)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_relation_title, new Object[]{observedContactProactiveLearnScreen$lambda$16.getName()}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2098832408, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$18$3(observedContactProactiveLearnScreen$lambda$16, proactiveRuntime2, mutableState4), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1434253577, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$18$4(mutableState4), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                Unit unit9 = Unit.INSTANCE;
                Unit unit10 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            observedTopicProactiveLearnScreen$lambda$19 = ProactiveLearnScreen$lambda$19(mutableState3);
            composerStartRestartGroup.startReplaceGroup(-129785429);
            if (observedTopicProactiveLearnScreen$lambda$19 == null) {
                i4 = 54;
            } else {
                Object id2 = observedTopicProactiveLearnScreen$lambda$19.getId();
                composerStartRestartGroup.startReplaceGroup(i3);
                zChanged = composerStartRestartGroup.changed(id2);
                arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    List<ObservedTopic> listMergeCandidates2 = TopicPool.INSTANCE.mergeCandidates(observedTopicProactiveLearnScreen$lambda$19, ProactiveLearnScreen$lambda$2(stateCollectAsState3), System.currentTimeMillis());
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMergeCandidates2, 10));
                    it = listMergeCandidates2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ObservedTopic) it.next()).getId());
                    }
                    arrayListRememberedValue = arrayList;
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                } else {
                    List<ObservedTopic> listMergeCandidates3 = TopicPool.INSTANCE.mergeCandidates(observedTopicProactiveLearnScreen$lambda$19, ProactiveLearnScreen$lambda$2(stateCollectAsState3), System.currentTimeMillis());
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMergeCandidates3, 10));
                    it = listMergeCandidates3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ObservedTopic) it.next()).getId());
                    }
                    arrayListRememberedValue = arrayList;
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                }
                obj = (List) arrayListRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                Object objProactiveLearnScreen$lambda$4 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChanged2 = composerStartRestartGroup.changed(objProactiveLearnScreen$lambda$4) | composerStartRestartGroup.changed(obj);
                arrayListRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    List<ObservedTopic> listProactiveLearnScreen$lambda$5 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listProactiveLearnScreen$lambda$5, 10)), 16));
                    while (r4.hasNext()) {
                        linkedHashMap.put(((ObservedTopic) obj2).getId(), obj2);
                    }
                    arrayList2 = new ArrayList();
                    it2 = ((Iterable) obj).iterator();
                    while (it2.hasNext()) {
                        observedTopic = (ObservedTopic) linkedHashMap.get((String) it2.next());
                        if (observedTopic != null) {
                            arrayList2.add(observedTopic);
                        }
                    }
                    arrayListRememberedValue2 = arrayList2;
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue2);
                } else {
                    List<ObservedTopic> listProactiveLearnScreen$lambda$6 = ProactiveLearnScreen$lambda$2(stateCollectAsState3);
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listProactiveLearnScreen$lambda$6, 10)), 16));
                    while (r4.hasNext()) {
                        linkedHashMap.put(((ObservedTopic) obj2).getId(), obj2);
                    }
                    arrayList2 = new ArrayList();
                    it2 = ((Iterable) obj).iterator();
                    while (it2.hasNext()) {
                        observedTopic = (ObservedTopic) linkedHashMap.get((String) it2.next());
                        if (observedTopic != null) {
                            arrayList2.add(observedTopic);
                        }
                    }
                    arrayListRememberedValue2 = arrayList2;
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue2);
                }
                List list3 = (List) arrayListRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(i3);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$110$lambda$109$lambda$108(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                i4 = 54;
                DialogKt.MikaDialog((Function0) objRememberedValue, null, ComposableLambdaKt.rememberComposableLambda(-637636439, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$19$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-637636439, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:335)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_topic_merge_title, new Object[]{observedTopicProactiveLearnScreen$lambda$19.getLabel()}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1311703224, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$19$3(list3, proactiveRuntime2, observedTopicProactiveLearnScreen$lambda$19, mutableState3), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1985770009, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$19$4(mutableState3), composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 28038, 98);
                Unit unit11 = Unit.INSTANCE;
                Unit unit12 = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            strProactiveLearnScreen$lambda$44 = ProactiveLearnScreen$lambda$44(mutableState6);
            if (strProactiveLearnScreen$lambda$44 != null) {
                composerStartRestartGroup.startReplaceGroup(i3);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    mutableState7 = mutableState6;
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$113$lambda$112$lambda$111(mutableState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    mutableState7 = mutableState6;
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue2, null, ComposableLambdaKt.rememberComposableLambda(-769513254, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$20$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-769513254, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:356)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_clear_app, new Object[]{ProactiveLearnScreenKt.ProactiveLearnScreen$label(mutableState5, strProactiveLearnScreen$lambda$44)}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(-759742693, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$20$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-759742693, i6, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:357)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.proactive_learn_clear_app_body, new Object[]{ProactiveLearnScreenKt.ProactiveLearnScreen$label(mutableState5, strProactiveLearnScreen$lambda$44)}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(-749972132, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$20$4(proactiveRuntime2, strProactiveLearnScreen$lambda$44, mutableState7), composerStartRestartGroup, i4), ComposableLambdaKt.rememberComposableLambda(-740201571, true, new ProactiveLearnScreenKt$ProactiveLearnScreen$20$5(mutableState7), composerStartRestartGroup, i4), null, composerStartRestartGroup, 224646, 66);
                Unit unit13 = Unit.INSTANCE;
                Unit unit14 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$114(onBack, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final ObservedContact ProactiveLearnScreen$lambda$16(MutableState<ObservedContact> mutableState) {
        return mutableState.getValue();
    }

    private static final ObservedTopic ProactiveLearnScreen$lambda$19(MutableState<ObservedTopic> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ProactiveLearnScreen$lambda$22(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveLearnScreen$lambda$23(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    private static final TriageTarget ProactiveLearnScreen$lambda$30(MutableState<TriageTarget> mutableState) {
        return mutableState.getValue();
    }

    private static final int ProactiveLearnScreen$lambda$33(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void ProactiveLearnScreen$lambda$34(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult ProactiveLearnScreen$lambda$39$lambda$38(ProactiveRuntime proactiveRuntime, MutableState mutableState, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        ProactiveLearnScreen$lambda$34(mutableState, ProactiveLearnScreen$lambda$33(mutableState) + 1);
        proactiveRuntime.onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$39$lambda$38$lambda$36((LearnRunner) obj);
            }
        });
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$lambda$39$lambda$38$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$39$lambda$38$lambda$36(LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        onLearn.open();
        return Unit.INSTANCE;
    }

    private static final boolean ProactiveLearnScreen$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProactiveLearnScreen$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ProactiveLearnScreen$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final Map<String, String> ProactiveLearnScreen$lambda$47(MutableState<Map<String, String>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProactiveLearnScreen$label(MutableState<Map<String, String>> mutableState, String str) {
        String str2 = ProactiveLearnScreen$lambda$47(mutableState).get(str);
        return str2 == null ? str : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProactiveLearnScreen$dayText(android.icu.text.DateFormat dateFormat, long j) {
        String str = dateFormat.format(new Date(LocalDate.ofEpochDay(j).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ProactiveLearnScreen$monthText(android.icu.text.DateFormat dateFormat, long j) {
        String str = dateFormat.format(new Date(LocalDate.ofEpochDay(j).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<KnowPage> ProactiveLearnScreen$lambda$57(MutableState<List<KnowPage>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$64$lambda$63(List list, Function0 function0, MutableState mutableState) {
        if (list.isEmpty()) {
            function0.invoke();
        } else {
            mutableState.setValue(CollectionsKt.dropLast(list, 1));
        }
        return Unit.INSTANCE;
    }

    private static final boolean ProactiveLearnScreen$lambda$66(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ProactiveLearnScreen$lambda$67(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProactiveLearnScreen$lambda$69(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ProactiveLearnScreen$lambda$70(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProactiveLearnScreen$lambda$72(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ProactiveLearnScreen$lambda$73(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyListState ProactiveLearnScreen$lambda$79$lambda$78(HashMap map, KnowPage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HashMap map2 = map;
        Object lazyListState = map2.get(it);
        if (lazyListState == null) {
            lazyListState = new LazyListState(0, 0, 3, null);
            map2.put(it, lazyListState);
        }
        return (LazyListState) lazyListState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$81$lambda$80(List list, MutableState mutableState, KnowPage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(CollectionsKt.plus((Collection<? extends KnowPage>) list, it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$83$lambda$82(MutableState mutableState) {
        ProactiveLearnScreen$lambda$67(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$85$lambda$84(MutableState mutableState) {
        ProactiveLearnScreen$lambda$70(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$87$lambda$86(MutableState mutableState) {
        ProactiveLearnScreen$lambda$73(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$89$lambda$88(MutableState mutableState, ObservedTopic it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$91$lambda$90(MutableState mutableState, ObservedContact it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$95$lambda$94(MutableState mutableState) {
        ProactiveLearnScreen$lambda$42(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$97$lambda$96(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$99$lambda$98(MutableState mutableState) {
        ProactiveLearnScreen$lambda$42(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$16, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass16 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmClearAll$delegate;
        final /* synthetic */ ProactiveRuntime $runtime;

        AnonymousClass16(ProactiveRuntime proactiveRuntime, MutableState<Boolean> mutableState) {
            this.$runtime = proactiveRuntime;
            this.$confirmClearAll$delegate = mutableState;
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
                ComposerKt.traceEventStart(-1531358929, i, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous> (ProactiveLearnScreen.kt:292)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$runtime);
            final ProactiveRuntime proactiveRuntime = this.$runtime;
            final MutableState<Boolean> mutableState = this.$confirmClearAll$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$16$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt.AnonymousClass16.invoke$lambda$2$lambda$1(proactiveRuntime, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$1912832146$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(ProactiveRuntime proactiveRuntime, MutableState mutableState) {
            proactiveRuntime.onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$16$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProactiveLearnScreenKt.AnonymousClass16.invoke$lambda$2$lambda$1$lambda$0((LearnRunner) obj);
                }
            });
            ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$42(mutableState, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(LearnRunner onLearn) {
            Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
            LearnTopicOpsKt.clearAll(onLearn);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$17, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass17 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmClearAll$delegate;

        AnonymousClass17(MutableState<Boolean> mutableState) {
            this.$confirmClearAll$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ProactiveLearnScreenKt.ProactiveLearnScreen$lambda$42(mutableState, false);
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
                ComposerKt.traceEventStart(-1386949234, i, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous> (ProactiveLearnScreen.kt:297)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmClearAll$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$17$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt.AnonymousClass17.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$2057241841$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$102$lambda$101$lambda$100(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$110$lambda$109$lambda$108(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProactiveLearnScreen$lambda$113$lambda$112$lambda$111(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void LazyPage(final String str, final Function0<Unit> function0, final LazyListState lazyListState, final Function1<? super LazyListScope, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1632582437);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(lazyListState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1632582437, i2, -1, "com.wangzan101.mika.proactive.LazyPage (ProactiveLearnScreen.kt:373)");
            }
            SurfacesKt.PageBackground(null, ComposableLambdaKt.rememberComposableLambda(-783968857, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt.LazyPage.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer2, Integer num) {
                    invoke(boxScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxScope PageBackground, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(PageBackground, "$this$PageBackground");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-783968857, i3, -1, "com.wangzan101.mika.proactive.LazyPage.<anonymous> (ProactiveLearnScreen.kt:375)");
                    }
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    String str2 = str;
                    Function0<Unit> function2 = function0;
                    LazyListState lazyListState2 = lazyListState;
                    Function1<LazyListScope, Unit> function3 = function1;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ControlsKt.m9138TopBar6oU6zVQ(str2, MikaIcons.INSTANCE.getBack(), function2, StringResources_androidKt.stringResource(R.string.back, composer2, 0), false, null, null, 0L, 0L, null, composer2, 48, PointerIconCompat.TYPE_TEXT);
                    LazyDslKt.LazyColumn(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer2, 6)), lazyListState2, PaddingKt.m679PaddingValuesa9UjIt4(MikaSpace.INSTANCE.m9246getPageD9Ej5fM(), MikaSpace.INSTANCE.m9251getS4D9Ej5fM(), MikaSpace.INSTANCE.m9246getPageD9Ej5fM(), MikaSpace.INSTANCE.m9250getS24D9Ej5fM()), false, null, null, null, false, function3, composer2, 0, 248);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.LazyPage$lambda$115(str, function0, lazyListState, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RoundedCornerShape cardRowShape(int i, int i2) {
        float fM9231getCardD9Ej5fM = MikaRadius.INSTANCE.m9231getCardD9Ej5fM();
        float fM6302constructorimpl = i == 0 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
        float fM6302constructorimpl2 = i == 0 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
        int i3 = i2 - 1;
        float fM6302constructorimpl3 = i == i3 ? fM9231getCardD9Ej5fM : Dp.m6302constructorimpl(0);
        if (i != i3) {
            fM9231getCardD9Ej5fM = Dp.m6302constructorimpl(0);
        }
        return RoundedCornerShapeKt.m967RoundedCornerShapea9UjIt4(fM6302constructorimpl, fM6302constructorimpl2, fM9231getCardD9Ej5fM, fM6302constructorimpl3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    private static final void card(LazyListScope lazyListScope, String str, Function1<? super CardRows, Unit> function1) {
        String str2;
        CardRows cardRows = new CardRows();
        function1.invoke(cardRows);
        final ArrayList<CardRows.Entry> entries = cardRows.getEntries();
        if (entries.isEmpty()) {
            return;
        }
        final ArrayList<CardRows.Entry> arrayList = entries;
        Iterator<CardRows.Entry> it = arrayList.iterator();
        int i = 0;
        final int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (it.next().getIsRow()) {
                break;
            } else {
                i2++;
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<CardRows.Entry> arrayList2 = entries;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Object obj : arrayList2) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String key = ((CardRows.Entry) obj).getKey();
            if (key == null || (str2 = str + "/k:" + key) == null) {
                str2 = str + "/#" + i;
            } else {
                if (!hashSet.add(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = str + "/#" + i;
                }
            }
            arrayList3.add(str2);
            i = i3;
        }
        final ArrayList arrayList4 = arrayList3;
        final Function2 function2 = new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return ProactiveLearnScreenKt.card$lambda$120(arrayList4, ((Integer) obj2).intValue(), (CardRows.Entry) obj3);
            }
        };
        lazyListScope.items(arrayList.size(), new Function1<Integer, Object>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$card$$inlined$itemsIndexed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i4) {
                return function2.invoke(Integer.valueOf(i4), arrayList.get(i4));
            }
        }, new Function1<Integer, Object>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$card$$inlined$itemsIndexed$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i4) {
                return Integer.valueOf(((CardRows.Entry) arrayList.get(i4)).getIsRow() ? 1 : 0);
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1091073711, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$card$$inlined$itemsIndexed$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i4, Composer composer, int i5) {
                int i6;
                ComposerKt.sourceInformation(composer, "C188@8866L26:LazyDsl.kt#428nma");
                if ((i5 & 6) == 0) {
                    i6 = (composer.changed(lazyItemScope) ? 4 : 2) | i5;
                } else {
                    i6 = i5;
                }
                if ((i5 & 48) == 0) {
                    i6 |= composer.changed(i4) ? 32 : 16;
                }
                if ((i6 & 147) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1091073711, i6, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                CardRows.Entry entry = (CardRows.Entry) arrayList.get(i4);
                composer.startReplaceGroup(956494379);
                Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(i4 == CollectionsKt.getLastIndex(entries) ? 12 : 0), 7, null), ProactiveLearnScreenKt.cardRowShape(i4, entries.size())), MikaTheme.INSTANCE.getColors(composer, 6).getSurface(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM238backgroundbw27NRU$default);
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
                entry.getContent().invoke(Boolean.valueOf(i4 == i2), composer, 0);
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object card$lambda$120(List list, int i, CardRows.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<unused var>");
        return list.get(i);
    }

    private static final void label(LazyListScope lazyListScope, String str, final Function2<? super Composer, ? super Integer, String> function2) {
        lazyListScope.item("label:" + str, 2, ComposableLambdaKt.composableLambdaInstance(1748991662, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt.label.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
                invoke(lazyItemScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope item, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1748991662, i, -1, "com.wangzan101.mika.proactive.label.<anonymous> (ProactiveLearnScreen.kt:431)");
                }
                RowsKt.GroupLabel(function2.invoke(composer, 0), null, composer, 0, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final String digestSub(KnowUi knowUi, String str, List<DigestLine> list, int i, Composer composer, int i2) {
        composer.startReplaceGroup(761973581);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(761973581, i2, -1, "com.wangzan101.mika.proactive.digestSub (ProactiveLearnScreen.kt:438)");
        }
        if (list.isEmpty()) {
            composer.startReplaceGroup(2112175458);
            str = StringResources_androidKt.stringResource(i, composer, (i2 >> 9) & 14);
            composer.endReplaceGroup();
        } else if (str.length() > 0) {
            composer.startReplaceGroup(2112176978);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(2112181696);
            List listListOf = CollectionsKt.listOf(StringResources_androidKt.stringResource(R.string.proactive_know_lines, new Object[]{Integer.valueOf(list.size())}, composer, 0));
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((DigestLine) it.next()).getApps());
            }
            List listTake = CollectionsKt.take(CollectionsKt.distinct(arrayList), 3);
            Function1<String, String> label = knowUi.getLabel();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
            Iterator it2 = listTake.iterator();
            while (it2.hasNext()) {
                arrayList2.add(label.invoke(it2.next()));
            }
            str = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList2), " · ", null, null, 0, null, null, 62, null);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String dayTitle(KnowUi knowUi, long j, Composer composer, int i) {
        String strInvoke;
        composer.startReplaceGroup(1604482191);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1604482191, i, -1, "com.wangzan101.mika.proactive.dayTitle (ProactiveLearnScreen.kt:445)");
        }
        if (j == knowUi.getData().getToday()) {
            composer.startReplaceGroup(14129537);
            strInvoke = StringResources_androidKt.stringResource(R.string.proactive_learn_day_today, composer, 0);
            composer.endReplaceGroup();
        } else if (j == knowUi.getData().getToday() - 1) {
            composer.startReplaceGroup(14131973);
            strInvoke = StringResources_androidKt.stringResource(R.string.proactive_learn_day_yesterday, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(14134171);
            composer.endReplaceGroup();
            strInvoke = knowUi.getDayText().invoke(Long.valueOf(j));
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String daySub(KnowUi knowUi, long j, Composer composer, int i) {
        int i2;
        String strStringResource;
        composer.startReplaceGroup(-2690313);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2690313, i, -1, "com.wangzan101.mika.proactive.daySub (ProactiveLearnScreen.kt:452)");
        }
        DayDigest dayDigestDay = knowUi.getData().day(j);
        List<DigestNote> notes = knowUi.getData().getNotes();
        if ((notes instanceof Collection) && notes.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it = notes.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((DigestNote) it.next()).getDay() == j && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (dayDigestDay != null) {
            composer.startReplaceGroup(1709582524);
            strStringResource = digestSub(knowUi, dayDigestDay.getBrief(), dayDigestDay.getLines(), R.string.proactive_learn_day_nothing, composer, i & 14);
            composer.endReplaceGroup();
        } else if (knowUi.getRemovedDays().contains(Long.valueOf(j))) {
            composer.startReplaceGroup(1709585798);
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_removed, composer, 0);
            composer.endReplaceGroup();
        } else if (i2 > 0) {
            composer.startReplaceGroup(1709588013);
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_pending, new Object[]{Integer.valueOf(i2)}, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1709590277);
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_empty, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String spanTitle(KnowUi knowUi, SpanKind spanKind, long j, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(-1143475735);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1143475735, i, -1, "com.wangzan101.mika.proactive.spanTitle (ProactiveLearnScreen.kt:464)");
        }
        if (j != knowUi.getData().current(spanKind)) {
            composer.startReplaceGroup(631450718);
            composer.endReplaceGroup();
            strStringResource = knowUi.spanName(spanKind, j);
        } else if (spanKind == SpanKind.Week) {
            composer.startReplaceGroup(631452379);
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_week_this, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(631454396);
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_month_this, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String spanSub(KnowUi knowUi, SpanKind spanKind, long j, Composer composer, int i) {
        String strStringResource;
        composer.startReplaceGroup(1880146689);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1880146689, i, -1, "com.wangzan101.mika.proactive.spanSub (ProactiveLearnScreen.kt:471)");
        }
        SpanDigest spanDigestSpan = knowUi.getData().span(spanKind, j);
        if (spanDigestSpan != null) {
            composer.startReplaceGroup(-1360258297);
            strStringResource = digestSub(knowUi, spanDigestSpan.getBrief(), spanDigestSpan.getLines(), R.string.proactive_learn_span_nothing, composer, i & 14);
            composer.endReplaceGroup();
        } else if (knowUi.getRemovedSpans().contains(TuplesKt.to(spanKind, Long.valueOf(j)))) {
            composer.startReplaceGroup(-1360254576);
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_removed, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1360252529);
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_empty, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return strStringResource;
    }

    private static final void IndexPage(final KnowUi knowUi, final ScrollState scrollState, final int i, final int i2, final boolean z, final Function0<Unit> function0, final boolean z2, final Function0<Unit> function1, final boolean z3, final Function0<Unit> function2, Composer composer, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1357519749);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(scrollState) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 2048 : 1024;
        }
        if ((i3 & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i4 |= composerStartRestartGroup.changed(z3) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 536870912 : 268435456;
        }
        if ((306783379 & i4) != 306783378 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1357519749, i4, -1, "com.wangzan101.mika.proactive.IndexPage (ProactiveLearnScreen.kt:489)");
            }
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.proactive_learn_title, composerStartRestartGroup, 0), knowUi.getUp(), null, scrollState, null, ComposableLambdaKt.rememberComposableLambda(2005386644, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt.IndexPage.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                private static final <T> void invoke$section(int i5, final List<? extends T> list, final int i6, final boolean z4, final Function0<Unit> function3, final Function4<? super T, ? super Boolean, ? super Composer, ? super Integer, Unit> function4, Composer composer2, int i7) {
                    composer2.startReplaceGroup(518795982);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(518795982, i7, -1, "com.wangzan101.mika.proactive.IndexPage.<anonymous>.section (ProactiveLearnScreen.kt:492)");
                    }
                    if (list.isEmpty()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer2.endReplaceGroup();
                    } else {
                        RowsKt.GroupLabel(StringResources_androidKt.stringResource(i5, composer2, i7 & 14), null, composer2, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1877064411, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$section$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                                invoke(columnScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference incomplete: some casts might be missing */
                            public final void invoke(ColumnScope GroupCard, Composer composer3, int i8) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i8 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1877064411, i8, -1, "com.wangzan101.mika.proactive.IndexPage.<anonymous>.section.<anonymous> (ProactiveLearnScreen.kt:496)");
                                }
                                List listTake = z4 ? list : CollectionsKt.take(list, i6);
                                composer3.startReplaceGroup(-27362332);
                                Function4<T, Boolean, Composer, Integer, Unit> function5 = function4;
                                int i9 = 0;
                                for (Object obj : listTake) {
                                    int i10 = i9 + 1;
                                    if (i9 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    function5.invoke((T) obj, Boolean.valueOf(i9 == 0), composer3, 0);
                                    i9 = i10;
                                }
                                composer3.endReplaceGroup();
                                if (listTake.size() < list.size()) {
                                    RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_know_older, new Object[]{Integer.valueOf(list.size() - listTake.size())}, composer3, 0), null, false, 0L, null, null, null, 0L, function3, null, 0, null, null, composer3, 6, 0, 15868);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer2.endReplaceGroup();
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02151 implements Function4<Long, Boolean, Composer, Integer, Unit> {
                    final /* synthetic */ KnowUi $ui;

                    C02151(KnowUi knowUi) {
                        this.$ui = knowUi;
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Long l, Boolean bool, Composer composer, Integer num) {
                        invoke(l.longValue(), bool.booleanValue(), composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(KnowUi knowUi, long j) {
                        knowUi.getOpen().invoke(new KnowPage.Day(j));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final long j, boolean z, Composer composer, int i) {
                        int i2;
                        if ((i & 6) == 0) {
                            i2 = i | (composer.changed(j) ? 4 : 2);
                        } else {
                            i2 = i;
                        }
                        if ((i & 48) == 0) {
                            i2 |= composer.changed(z) ? 32 : 16;
                        }
                        if ((i2 & 147) == 146 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1696873543, i2, -1, "com.wangzan101.mika.proactive.IndexPage.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:504)");
                        }
                        int i3 = (i2 << 3) & 112;
                        String strDayTitle = ProactiveLearnScreenKt.dayTitle(this.$ui, j, composer, i3);
                        String strDaySub = ProactiveLearnScreenKt.daySub(this.$ui, j, composer, i3);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance = ((i2 & 14) == 4) | composer.changedInstance(this.$ui);
                        final KnowUi knowUi = this.$ui;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.C15711.C02151.invoke$lambda$1$lambda$0(knowUi, j);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strDayTitle, strDaySub, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8203getLambda$565992634$app_release(), composer, ((i2 << 6) & 7168) | 6, 3072, 7664);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function4<Long, Boolean, Composer, Integer, Unit> {
                    final /* synthetic */ SpanKind $kind;
                    final /* synthetic */ KnowUi $ui;

                    AnonymousClass2(KnowUi knowUi, SpanKind spanKind) {
                        this.$ui = knowUi;
                        this.$kind = spanKind;
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(Long l, Boolean bool, Composer composer, Integer num) {
                        invoke(l.longValue(), bool.booleanValue(), composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(KnowUi knowUi, SpanKind spanKind, long j) {
                        knowUi.getOpen().invoke(new KnowPage.Span(spanKind, j));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final long j, boolean z, Composer composer, int i) {
                        int i2;
                        if ((i & 6) == 0) {
                            i2 = i | (composer.changed(j) ? 4 : 2);
                        } else {
                            i2 = i;
                        }
                        if ((i & 48) == 0) {
                            i2 |= composer.changed(z) ? 32 : 16;
                        }
                        int i3 = i2;
                        if ((i3 & 147) == 146 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-274851099, i3, -1, "com.wangzan101.mika.proactive.IndexPage.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:512)");
                        }
                        int i4 = i3 << 6;
                        int i5 = i4 & 896;
                        String strSpanTitle = ProactiveLearnScreenKt.spanTitle(this.$ui, this.$kind, j, composer, i5);
                        String strSpanSub = ProactiveLearnScreenKt.spanSub(this.$ui, this.$kind, j, composer, i5);
                        composer.startReplaceGroup(-1746271574);
                        boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changed(this.$kind.ordinal()) | ((i3 & 14) == 4);
                        final KnowUi knowUi = this.$ui;
                        final SpanKind spanKind = this.$kind;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.C15711.AnonymousClass2.invoke$lambda$1$lambda$0(knowUi, spanKind, j);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strSpanTitle, strSpanSub, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$1023676196$app_release(), composer, (i4 & 7168) | 6, 3072, 7664);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ int $contacts;
                    final /* synthetic */ int $topics;
                    final /* synthetic */ KnowUi $ui;

                    AnonymousClass3(int i, KnowUi knowUi, int i2) {
                        this.$topics = i;
                        this.$ui = knowUi;
                        this.$contacts = i2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(KnowUi knowUi) {
                        knowUi.getOpen().invoke(KnowPage.Topics.INSTANCE);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1844462625, i, -1, "com.wangzan101.mika.proactive.IndexPage.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:517)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_topics, composer, 0);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_know_count, new Object[]{Integer.valueOf(this.$topics)}, composer, 0);
                        composer.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer.changedInstance(this.$ui);
                        final KnowUi knowUi = this.$ui;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.C15711.AnonymousClass3.invoke$lambda$1$lambda$0(knowUi);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$483518304$app_release(), composer, 3078, 3072, 7664);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.proactive_learn_contacts, composer, 0);
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.proactive_know_count, new Object[]{Integer.valueOf(this.$contacts)}, composer, 0);
                        composer.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer.changedInstance(this.$ui);
                        final KnowUi knowUi2 = this.$ui;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$3$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.C15711.AnonymousClass3.invoke$lambda$3$lambda$2(knowUi2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource3, strStringResource4, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$780505495$app_release(), composer, 6, 3072, 7672);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(KnowUi knowUi) {
                        knowUi.getOpen().invoke(KnowPage.Contacts.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ KnowUi $ui;

                    AnonymousClass4(KnowUi knowUi) {
                        this.$ui = knowUi;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(KnowUi knowUi) {
                        knowUi.getOpen().invoke(KnowPage.Clear.INSTANCE);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1092098870, i, -1, "com.wangzan101.mika.proactive.IndexPage.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:527)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_clear, composer, 0);
                        composer.startReplaceGroup(5004770);
                        boolean zChangedInstance = composer.changedInstance(this.$ui);
                        final KnowUi knowUi = this.$ui;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$IndexPage$1$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProactiveLearnScreenKt.C15711.AnonymousClass4.invoke$lambda$1$lambda$0(knowUi);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$1005433929$app_release(), composer, 3078, 3072, 7668);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i5 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2005386644, i5, -1, "com.wangzan101.mika.proactive.IndexPage.<anonymous> (ProactiveLearnScreen.kt:491)");
                    }
                    invoke$section(R.string.proactive_know_days, knowUi.getData().dayKeys(), 7, z, function0, ComposableLambdaKt.rememberComposableLambda(1696873543, true, new C02151(knowUi), composer2, 54), composer2, 196992);
                    composer2.startReplaceGroup(-1263722063);
                    Iterator<SpanKind> it = SpanKind.getEntries().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        SpanKind next = it.next();
                        boolean z4 = next == SpanKind.Week;
                        invoke$section(z4 ? R.string.proactive_know_weeks : R.string.proactive_know_months, knowUi.getData().spanKeys(next), z4 ? 4 : 3, z4 ? z2 : z3, z4 ? function1 : function2, ComposableLambdaKt.rememberComposableLambda(-274851099, true, new AnonymousClass2(knowUi, next), composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                    }
                    composer2.endReplaceGroup();
                    RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.proactive_learn_topics, composer2, 0), null, composer2, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1844462625, true, new AnonymousClass3(i, knowUi, i2), composer2, 54), composer2, 48, 1);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1092098870, true, new AnonymousClass4(knowUi), composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196608 | ((i4 << 6) & 7168), 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.IndexPage$lambda$126(knowUi, scrollState, i, i2, z, function0, z2, function1, z3, function2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void DayPage(final KnowUi knowUi, final KnowPage.Day day, Composer composer, final int i) {
        String strDayTitle;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1280937269);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(day) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1280937269, i2, -1, "com.wangzan101.mika.proactive.DayPage (ProactiveLearnScreen.kt:535)");
            }
            final long day2 = day.getDay();
            boolean z = day2 == knowUi.getData().getToday();
            final DayDigest dayDigestDay = knowUi.getData().day(day2);
            List<DigestNote> notes = knowUi.getData().getNotes();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(notes) | composerStartRestartGroup.changed(day2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<DigestNote> notes2 = knowUi.getData().getNotes();
                ArrayList arrayList = new ArrayList();
                for (Object obj : notes2) {
                    if (((DigestNote) obj).getDay() == day2) {
                        arrayList.add(obj);
                    }
                }
                objRememberedValue = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$lambda$129$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((DigestNote) t2).getToMs()), Long.valueOf(((DigestNote) t).getToMs()));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final List list = (List) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            boolean z2 = z && knowUi.getData().getCanMake();
            if (z || day2 == knowUi.getData().getToday() - 1) {
                composerStartRestartGroup.startReplaceGroup(1674910524);
                strDayTitle = dayTitle(knowUi, day2, composerStartRestartGroup, i2 & 14);
            } else {
                composerStartRestartGroup.startReplaceGroup(1674911307);
                strDayTitle = StringResources_androidKt.stringResource(R.string.proactive_learn_day_of, new Object[]{knowUi.getDayText().invoke(Long.valueOf(day2))}, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            String str = strDayTitle;
            Function0<Unit> up = knowUi.getUp();
            LazyListState lazyListStateInvoke = knowUi.getListState().invoke(day);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(dayDigestDay) | composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changed(day2) | composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(z2) | composerStartRestartGroup.changedInstance(list);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                final boolean z3 = z;
                final boolean z4 = z2;
                Function1 function1 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProactiveLearnScreenKt.DayPage$lambda$136$lambda$135(dayDigestDay, knowUi, day2, z3, z4, list, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue2 = function1;
            }
            composerStartRestartGroup.endReplaceGroup();
            LazyPage(str, up, lazyListStateInvoke, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ProactiveLearnScreenKt.DayPage$lambda$137(knowUi, day, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPage$lambda$136$lambda$135(final DayDigest dayDigest, final KnowUi knowUi, final long j, final boolean z, final boolean z2, final List list, LazyListScope LazyPage) {
        Intrinsics.checkNotNullParameter(LazyPage, "$this$LazyPage");
        card(LazyPage, "digest", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.DayPage$lambda$136$lambda$135$lambda$132(dayDigest, knowUi, j, z, z2, (CardRows) obj);
            }
        });
        label(LazyPage, "notes", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                return invoke(composer, num.intValue());
            }

            public final String invoke(Composer composer, int i) {
                String strStringResource;
                composer.startReplaceGroup(-1705603447);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1705603447, i, -1, "com.wangzan101.mika.proactive.DayPage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:567)");
                }
                if (z) {
                    composer.startReplaceGroup(1592595422);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_digest_today, composer, 0);
                } else {
                    composer.startReplaceGroup(1592597324);
                    strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_digest_of, new Object[]{knowUi.getDayText().invoke(Long.valueOf(j))}, composer, 0);
                }
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strStringResource;
            }
        });
        card(LazyPage, "notes", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.DayPage$lambda$136$lambda$135$lambda$134(list, z, knowUi, (CardRows) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPage$lambda$136$lambda$135$lambda$132(final DayDigest dayDigest, KnowUi knowUi, long j, boolean z, boolean z2, CardRows card) {
        List<DigestLine> lines;
        Intrinsics.checkNotNullParameter(card, "$this$card");
        Integer numDayNote = dayNote(dayDigest, knowUi.getRemovedDays().contains(Long.valueOf(j)), z, knowUi.getData().getCanMake());
        if (numDayNote != null) {
            final int iIntValue = numDayNote.intValue();
            card.note(ComposableLambdaKt.composableLambdaInstance(566544184, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$1$1$1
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
                        ComposerKt.traceEventStart(566544184, i, -1, "com.wangzan101.mika.proactive.DayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:544)");
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(iIntValue, composer, 0), null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        if (dayDigest != null && (lines = dayDigest.getLines()) != null) {
            Iterator<T> it = lines.iterator();
            while (it.hasNext()) {
                CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(1098981630, true, new ProactiveLearnScreenKt$DayPage$1$1$1$2$1((DigestLine) it.next(), knowUi, j)), 1, null);
            }
        }
        if (dayDigest != null && dayDigest.getLeftOut() > 0) {
            card.note(ComposableLambdaKt.composableLambdaInstance(-278815671, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$1$3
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
                        ComposerKt.traceEventStart(-278815671, i, -1, "com.wangzan101.mika.proactive.DayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:549)");
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.proactive_learn_left_out, new Object[]{Integer.valueOf(dayDigest.getLeftOut())}, composer, 0), null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        if (z2) {
            CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(-768914495, true, new ProactiveLearnScreenKt$DayPage$1$1$1$4(dayDigest, knowUi)), 1, null);
        }
        if (dayDigest != null) {
            CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(238008194, true, new ProactiveLearnScreenKt$DayPage$1$1$1$5(knowUi, j)), 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayPage$lambda$136$lambda$135$lambda$134(List list, final boolean z, final KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        if (list.isEmpty()) {
            card.note(ComposableLambdaKt.composableLambdaInstance(-247667150, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$3$1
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
                        ComposerKt.traceEventStart(-247667150, i, -1, "com.wangzan101.mika.proactive.DayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:571)");
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(z ? R.string.proactive_learn_digest_empty : R.string.proactive_know_notes_gone, composer, 0), null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final DigestNote digestNote = (DigestNote) it.next();
            card.row(digestNote.getId(), ComposableLambdaKt.composableLambdaInstance(325997485, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$3$2$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                    invoke(bool.booleanValue(), composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z2, Composer composer, int i) {
                    if ((i & 6) == 0) {
                        i |= composer.changed(z2) ? 4 : 2;
                    }
                    if ((i & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(325997485, i, -1, "com.wangzan101.mika.proactive.DayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:573)");
                    }
                    ProactiveLearnScreenKt.NoteRow(knowUi, digestNote, z2, composer, (i << 6) & 896);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NoteRow$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ DigestNote $n;
        final /* synthetic */ KnowUi $ui;

        AnonymousClass2(KnowUi knowUi, DigestNote digestNote) {
            this.$ui = knowUi;
            this.$n = digestNote;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(KnowUi knowUi, final DigestNote digestNote) {
            knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NoteRow$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProactiveLearnScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(digestNote, (LearnRunner) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(DigestNote digestNote, LearnRunner onLearn) {
            Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
            LearnDigestOpsKt.deleteNote(onLearn, digestNote.getId());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1120902433, i, -1, "com.wangzan101.mika.proactive.NoteRow.<anonymous> (ProactiveLearnScreen.kt:582)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changedInstance(this.$n);
            final KnowUi knowUi = this.$ui;
            final DigestNote digestNote = this.$n;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NoteRow$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt.AnonymousClass2.invoke$lambda$2$lambda$1(knowUi, digestNote);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8202getLambda$292271804$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NoteRow(final KnowUi knowUi, final DigestNote digestNote, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1162405086);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(digestNote) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1162405086, i2, -1, "com.wangzan101.mika.proactive.NoteRow (ProactiveLearnScreen.kt:580)");
            }
            String text = digestNote.getText();
            String strNoteSub = knowUi.noteSub(digestNote);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changedInstance(digestNote);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt.NoteRow$lambda$139$lambda$138(knowUi, digestNote);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(null, text, strNoteSub, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1120902433, true, new AnonymousClass2(knowUi, digestNote), composerStartRestartGroup, 54), composer2, ((i2 << 3) & 7168) | 6, 3072, 7664);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.NoteRow$lambda$140(knowUi, digestNote, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoteRow$lambda$139$lambda$138(KnowUi knowUi, DigestNote digestNote) {
        knowUi.getOpen().invoke(new KnowPage.Note(digestNote.getId()));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x012f: INVOKE (r14v1 ?? I:androidx.compose.runtime.Composer), (r0v29 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1314)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private static final void SpanPage(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x012f: INVOKE (r14v1 ?? I:androidx.compose.runtime.Composer), (r0v29 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1314)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v0 ??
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
    public static final Unit SpanPage$lambda$151$lambda$150(final boolean z, final KnowUi knowUi, final SpanDigest spanDigest, final SpanKind spanKind, final long j, final boolean z2, LazyListScope LazyPage) {
        Intrinsics.checkNotNullParameter(LazyPage, "$this$LazyPage");
        card(LazyPage, "digest", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.SpanPage$lambda$151$lambda$150$lambda$143(spanDigest, knowUi, spanKind, j, z2, z, (CardRows) obj);
            }
        });
        if (z) {
            List<Long> listDayKeys = knowUi.getData().dayKeys();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listDayKeys) {
                if (DigestPool.INSTANCE.weekOf(((Number) obj).longValue()) == j) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            if (!arrayList2.isEmpty()) {
                label(LazyPage, "days", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                        return invoke(composer, num.intValue());
                    }

                    public final String invoke(Composer composer, int i) {
                        composer.startReplaceGroup(148624399);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(148624399, i, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:633)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_days, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return strStringResource;
                    }
                });
                card(LazyPage, "days", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProactiveLearnScreenKt.SpanPage$lambda$151$lambda$150$lambda$146(arrayList2, knowUi, (CardRows) obj2);
                    }
                });
            }
        } else {
            List<Long> listSpanKeys = knowUi.getData().spanKeys(SpanKind.Week);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listSpanKeys) {
                if (DigestPool.INSTANCE.monthOfWeek(((Number) obj2).longValue()) == j) {
                    arrayList3.add(obj2);
                }
            }
            final ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty()) {
                label(LazyPage, "weeks", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                        return invoke(composer, num.intValue());
                    }

                    public final String invoke(Composer composer, int i) {
                        composer.startReplaceGroup(-249229018);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-249229018, i, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:645)");
                        }
                        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_weeks, composer, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer.endReplaceGroup();
                        return strStringResource;
                    }
                });
                card(LazyPage, "weeks", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ProactiveLearnScreenKt.SpanPage$lambda$151$lambda$150$lambda$149(arrayList4, knowUi, (CardRows) obj3);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit SpanPage$lambda$151$lambda$150$lambda$143(final SpanDigest spanDigest, KnowUi knowUi, SpanKind spanKind, long j, boolean z, boolean z2, CardRows card) {
        String str;
        List<DigestLine> lines;
        ArrayList arrayListEmptyList;
        Intrinsics.checkNotNullParameter(card, "$this$card");
        Integer numSpanNote = spanNote(spanDigest, knowUi.getRemovedSpans().contains(TuplesKt.to(spanKind, Long.valueOf(j))), spanKind, z);
        if (numSpanNote != null) {
            final int iIntValue = numSpanNote.intValue();
            card.note(ComposableLambdaKt.composableLambdaInstance(448822068, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$1$1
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
                        ComposerKt.traceEventStart(448822068, i, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:603)");
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(iIntValue, composer, 0), null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        if (spanDigest != null && (lines = spanDigest.getLines()) != null) {
            for (DigestLine digestLine : lines) {
                if (z2) {
                    List listSorted = CollectionsKt.sorted(digestLine.getDays());
                    Function1<Long, String> dayText = knowUi.getDayText();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
                    Iterator it = listSorted.iterator();
                    while (it.hasNext()) {
                        arrayList.add(dayText.invoke(it.next()));
                    }
                    arrayListEmptyList = arrayList;
                } else {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                List list = arrayListEmptyList;
                List<String> apps = digestLine.getApps();
                Function1<String, String> label = knowUi.getLabel();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(apps, 10));
                Iterator<T> it2 = apps.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(label.invoke(it2.next()));
                }
                CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(1020099450, true, new ProactiveLearnScreenKt$SpanPage$1$1$1$2$1(digestLine, CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) list, (Iterable) arrayList2), " · ", null, null, 0, null, null, 62, null), knowUi, spanKind, j)), 1, null);
            }
        }
        if (spanDigest != null && spanDigest.getLeftOut() > 0) {
            card.note(ComposableLambdaKt.composableLambdaInstance(-193179643, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$3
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
                        ComposerKt.traceEventStart(-193179643, i, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:609)");
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.proactive_learn_left_out, new Object[]{Integer.valueOf(spanDigest.getLeftOut())}, composer, 0), null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        if (z) {
            str = null;
            CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(1268253053, true, new ProactiveLearnScreenKt$SpanPage$1$1$1$4(spanDigest, knowUi, z2, spanKind)), 1, null);
        } else {
            str = null;
        }
        if (spanDigest != null) {
            CardRows.row$default(card, str, ComposableLambdaKt.composableLambdaInstance(-1741651714, true, new ProactiveLearnScreenKt$SpanPage$1$1$1$5(knowUi, spanKind, j)), 1, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpanPage$lambda$151$lambda$150$lambda$146(List list, KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            card.row(String.valueOf(jLongValue), ComposableLambdaKt.composableLambdaInstance(-1822894416, true, new ProactiveLearnScreenKt$SpanPage$1$1$3$1$1(knowUi, jLongValue)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpanPage$lambda$151$lambda$150$lambda$149(List list, KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            card.row(String.valueOf(jLongValue), ComposableLambdaKt.composableLambdaInstance(445925383, true, new ProactiveLearnScreenKt$SpanPage$1$1$5$1$1(knowUi, jLongValue)));
        }
        return Unit.INSTANCE;
    }

    private static final void DayLinePage(final KnowUi knowUi, final KnowPage.DayLine dayLine, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1699152821);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(dayLine) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1699152821, i2, -1, "com.wangzan101.mika.proactive.DayLinePage (ProactiveLearnScreen.kt:662)");
            }
            final DigestLine line = dayLine.getLine();
            List<DigestNote> notes = knowUi.getData().getNotes();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(notes) | composerStartRestartGroup.changed(line);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<DigestNote> notes2 = knowUi.getData().getNotes();
                ArrayList arrayList = new ArrayList();
                for (Object obj : notes2) {
                    if (line.getNotes().contains(((DigestNote) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                objRememberedValue = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayLinePage$lambda$155$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((DigestNote) t).getFromMs()), Long.valueOf(((DigestNote) t2).getFromMs()));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final List list = (List) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            final int size = line.getNotes().size() - list.size();
            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_basis, composerStartRestartGroup, 0);
            Function0<Unit> up = knowUi.getUp();
            LazyListState lazyListStateInvoke = knowUi.getListState().invoke(dayLine);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(line) | composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(size);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProactiveLearnScreenKt.DayLinePage$lambda$160$lambda$159(line, knowUi, list, size, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            LazyPage(strStringResource, up, lazyListStateInvoke, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ProactiveLearnScreenKt.DayLinePage$lambda$161(knowUi, dayLine, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayLinePage$lambda$160$lambda$159(final DigestLine digestLine, final KnowUi knowUi, final List list, final int i, LazyListScope LazyPage) {
        Intrinsics.checkNotNullParameter(LazyPage, "$this$LazyPage");
        label(LazyPage, "line", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayLinePage$1$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                return invoke(composer, num.intValue());
            }

            public final String invoke(Composer composer, int i2) {
                composer.startReplaceGroup(334002697);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(334002697, i2, -1, "com.wangzan101.mika.proactive.DayLinePage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:667)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_basis_line, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strStringResource;
            }
        });
        card(LazyPage, "line", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.DayLinePage$lambda$160$lambda$159$lambda$156(digestLine, knowUi, (CardRows) obj);
            }
        });
        label(LazyPage, "notes", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayLinePage$1$1$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                return invoke(composer, num.intValue());
            }

            public final String invoke(Composer composer, int i2) {
                composer.startReplaceGroup(1003502322);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1003502322, i2, -1, "com.wangzan101.mika.proactive.DayLinePage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:669)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_basis_notes, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strStringResource;
            }
        });
        card(LazyPage, "notes", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.DayLinePage$lambda$160$lambda$159$lambda$158(list, i, knowUi, (CardRows) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayLinePage$lambda$160$lambda$159$lambda$156(final DigestLine digestLine, final KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(1112432239, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayLinePage$1$1$2$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                invoke(bool.booleanValue(), composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, Composer composer, int i) {
                int i2;
                if ((i & 6) == 0) {
                    i2 = i | (composer.changed(z) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 19) == 18 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1112432239, i2, -1, "com.wangzan101.mika.proactive.DayLinePage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:668)");
                }
                RowsKt.m9161ListRowkE2Emc(null, digestLine.getText(), knowUi.apps(digestLine), z, 0L, null, null, null, 0L, null, null, 0, null, null, composer, ((i2 << 9) & 7168) | 6, 0, 16368);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayLinePage$lambda$160$lambda$159$lambda$158(List list, final int i, final KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        if (list.isEmpty()) {
            card.note(ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$1203050674$app_release());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final DigestNote digestNote = (DigestNote) it.next();
            card.row(digestNote.getId(), ComposableLambdaKt.composableLambdaInstance(151706413, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayLinePage$1$1$4$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                    invoke(bool.booleanValue(), composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z, Composer composer, int i2) {
                    if ((i2 & 6) == 0) {
                        i2 |= composer.changed(z) ? 4 : 2;
                    }
                    if ((i2 & 19) == 18 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(151706413, i2, -1, "com.wangzan101.mika.proactive.DayLinePage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:672)");
                    }
                    ProactiveLearnScreenKt.NoteRow(knowUi, digestNote, z, composer, (i2 << 6) & 896);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        if (!list.isEmpty() && i > 0) {
            card.note(ComposableLambdaKt.composableLambdaInstance(-1736044759, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayLinePage$1$1$4$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i2) {
                    if ((i2 & 3) == 2 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1736044759, i2, -1, "com.wangzan101.mika.proactive.DayLinePage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:673)");
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.proactive_know_basis_gone, new Object[]{Integer.valueOf(i)}, composer, 0), null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        return Unit.INSTANCE;
    }

    private static final void SpanLinePage(final KnowUi knowUi, final KnowPage.SpanLine spanLine, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(667392303);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(spanLine) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(667392303, i2, -1, "com.wangzan101.mika.proactive.SpanLinePage (ProactiveLearnScreen.kt:683)");
            }
            final DigestLine line = spanLine.getLine();
            final boolean z = spanLine.getKind() == SpanKind.Week;
            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_basis, composerStartRestartGroup, 0);
            Function0<Unit> up = knowUi.getUp();
            LazyListState lazyListStateInvoke = knowUi.getListState().invoke(spanLine);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(line) | composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changed(z);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProactiveLearnScreenKt.SpanLinePage$lambda$166$lambda$165(line, knowUi, z, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            LazyPage(strStringResource, up, lazyListStateInvoke, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.SpanLinePage$lambda$167(knowUi, spanLine, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpanLinePage$lambda$166$lambda$165(final DigestLine digestLine, final KnowUi knowUi, final boolean z, LazyListScope LazyPage) {
        Intrinsics.checkNotNullParameter(LazyPage, "$this$LazyPage");
        label(LazyPage, "line", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanLinePage$1$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                return invoke(composer, num.intValue());
            }

            public final String invoke(Composer composer, int i) {
                composer.startReplaceGroup(319725421);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(319725421, i, -1, "com.wangzan101.mika.proactive.SpanLinePage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:687)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_basis_line, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strStringResource;
            }
        });
        card(LazyPage, "line", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.SpanLinePage$lambda$166$lambda$165$lambda$162(digestLine, knowUi, (CardRows) obj);
            }
        });
        label(LazyPage, MainScreenWatch.KEY_FROM, new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanLinePage$1$1$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                return invoke(composer, num.intValue());
            }

            public final String invoke(Composer composer, int i) {
                composer.startReplaceGroup(-536229354);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-536229354, i, -1, "com.wangzan101.mika.proactive.SpanLinePage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:689)");
                }
                String strStringResource = StringResources_androidKt.stringResource(z ? R.string.proactive_know_basis_days : R.string.proactive_know_basis_weeks, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strStringResource;
            }
        });
        card(LazyPage, MainScreenWatch.KEY_FROM, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.SpanLinePage$lambda$166$lambda$165$lambda$164(z, digestLine, knowUi, (CardRows) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpanLinePage$lambda$166$lambda$165$lambda$162(final DigestLine digestLine, final KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(1066205779, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanLinePage$1$1$2$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                invoke(bool.booleanValue(), composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, Composer composer, int i) {
                int i2;
                if ((i & 6) == 0) {
                    i2 = i | (composer.changed(z) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 19) == 18 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1066205779, i2, -1, "com.wangzan101.mika.proactive.SpanLinePage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:688)");
                }
                RowsKt.m9161ListRowkE2Emc(null, digestLine.getText(), knowUi.apps(digestLine), z, 0L, null, null, null, 0L, null, null, 0, null, null, composer, ((i2 << 9) & 7168) | 6, 0, 16368);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpanLinePage$lambda$166$lambda$165$lambda$164(boolean z, DigestLine digestLine, KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(z ? digestLine.getDays() : digestLine.getWeeks()));
        if (listSorted.isEmpty()) {
            card.note(ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8199getLambda$2043791402$app_release());
        }
        Iterator it = listSorted.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            card.row(String.valueOf(jLongValue), ComposableLambdaKt.composableLambdaInstance(-185961993, true, new ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1(z, knowUi, jLongValue)));
        }
        return Unit.INSTANCE;
    }

    private static final void NotePage(final KnowUi knowUi, final KnowPage.Note note, Composer composer, final int i) {
        int i2;
        Object next;
        Composer composerStartRestartGroup = composer.startRestartGroup(1650919255);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(note) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1650919255, i2, -1, "com.wangzan101.mika.proactive.NotePage (ProactiveLearnScreen.kt:720)");
            }
            Iterator<T> it = knowUi.getData().getNotes().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((DigestNote) next).getId(), note.getId()));
            final DigestNote digestNote = (DigestNote) next;
            if (digestNote == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ProactiveLearnScreenKt.NotePage$lambda$169(knowUi, note, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changedInstance(digestNote);
            ProactiveLearnScreenKt$NotePage$raw$2$1 proactiveLearnScreenKt$NotePage$raw$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || proactiveLearnScreenKt$NotePage$raw$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                proactiveLearnScreenKt$NotePage$raw$2$1RememberedValue = new ProactiveLearnScreenKt$NotePage$raw$2$1(knowUi, digestNote, null);
                composerStartRestartGroup.updateRememberedValue(proactiveLearnScreenKt$NotePage$raw$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            final State stateProduceState = SnapshotStateKt.produceState((Object) null, digestNote, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) proactiveLearnScreenKt$NotePage$raw$2$1RememberedValue, composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_raw, composerStartRestartGroup, 0);
            Function0<Unit> up = knowUi.getUp();
            LazyListState lazyListStateInvoke = knowUi.getListState().invoke(note);
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(digestNote) | composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changed(stateProduceState);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProactiveLearnScreenKt.NotePage$lambda$176$lambda$175(digestNote, knowUi, stateProduceState, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            LazyPage(strStringResource, up, lazyListStateInvoke, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.NotePage$lambda$177(knowUi, note, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotePage$lambda$176$lambda$175(final DigestNote digestNote, final KnowUi knowUi, final State state, LazyListScope LazyPage) {
        Intrinsics.checkNotNullParameter(LazyPage, "$this$LazyPage");
        label(LazyPage, AppsAfterTask.KEY_NOTE, new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$1$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                return invoke(composer, num.intValue());
            }

            public final String invoke(Composer composer, int i) {
                composer.startReplaceGroup(1568615317);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1568615317, i, -1, "com.wangzan101.mika.proactive.NotePage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:724)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_basis_line, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strStringResource;
            }
        });
        card(LazyPage, AppsAfterTask.KEY_NOTE, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.NotePage$lambda$176$lambda$175$lambda$172(digestNote, knowUi, (CardRows) obj);
            }
        });
        label(LazyPage, "raw", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$1$1$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                return invoke(composer, num.intValue());
            }

            public final String invoke(Composer composer, int i) {
                composer.startReplaceGroup(-85979330);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-85979330, i, -1, "com.wangzan101.mika.proactive.NotePage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:731)");
                }
                String strStringResource = StringResources_androidKt.stringResource(digestNote.getTitle() != null ? R.string.proactive_know_raw_label : R.string.proactive_know_raw_label_app, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return strStringResource;
            }
        });
        card(LazyPage, "raw", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.NotePage$lambda$176$lambda$175$lambda$174(state, digestNote, knowUi, (CardRows) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotePage$lambda$176$lambda$175$lambda$172(final DigestNote digestNote, final KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(900322427, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$1$1$2$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                invoke(bool.booleanValue(), composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z, Composer composer, int i) {
                int i2;
                if ((i & 6) == 0) {
                    i2 = i | (composer.changed(z) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 19) == 18 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(900322427, i2, -1, "com.wangzan101.mika.proactive.NotePage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:726)");
                }
                RowsKt.m9161ListRowkE2Emc(null, digestNote.getText(), knowUi.noteSub(digestNote), z, 0L, null, null, null, 0L, null, null, 0, null, null, composer, ((i2 << 9) & 7168) | 6, 0, 16368);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 1, null);
        CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(-1853751182, true, new ProactiveLearnScreenKt$NotePage$1$1$2$2(knowUi, digestNote)), 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotePage$lambda$176$lambda$175$lambda$174(State state, final DigestNote digestNote, final KnowUi knowUi, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        RawNotices rawNoticesNotePage$lambda$171 = NotePage$lambda$171(state);
        if (rawNoticesNotePage$lambda$171 != null) {
            if (Intrinsics.areEqual(rawNoticesNotePage$lambda$171, RawNotices.Off.INSTANCE)) {
                card.note(ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$367840132$app_release());
            } else if (Intrinsics.areEqual(rawNoticesNotePage$lambda$171, RawNotices.Unavailable.INSTANCE)) {
                card.note(ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8204getLambda$66123549$app_release());
            } else {
                if (!(rawNoticesNotePage$lambda$171 instanceof RawNotices.Found)) {
                    throw new NoWhenBranchMatchedException();
                }
                RawNotices.Found found = (RawNotices.Found) rawNoticesNotePage$lambda$171;
                if (found.getEntries().isEmpty()) {
                    card.note(ComposableLambdaKt.composableLambdaInstance(-1133137251, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$1$1$4$1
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
                                ComposerKt.traceEventStart(-1133137251, i, -1, "com.wangzan101.mika.proactive.NotePage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:739)");
                            }
                            PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(digestNote.getToMs() < System.currentTimeMillis() - NoticeJournal.KEEP_MS ? R.string.proactive_know_raw_expired : R.string.proactive_know_raw_none, composer, 0), null, composer, 0, 2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }));
                }
                for (final NoticeEntry noticeEntry : found.getEntries()) {
                    CardRows.row$default(card, null, ComposableLambdaKt.composableLambdaInstance(1461225958, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$1$1$4$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                            invoke(bool.booleanValue(), composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z, Composer composer, int i) {
                            int i2;
                            if ((i & 6) == 0) {
                                i2 = i | (composer.changed(z) ? 4 : 2);
                            } else {
                                i2 = i;
                            }
                            if ((i2 & 19) == 18 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1461225958, i2, -1, "com.wangzan101.mika.proactive.NotePage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:745)");
                            }
                            String title = noticeEntry.getTitle();
                            if (digestNote.getTitle() != null || StringsKt.isBlank(title)) {
                                title = null;
                            }
                            RowsKt.m9161ListRowkE2Emc(null, noticeEntry.getText(), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{title, noticeEntry.getSender(), knowUi.getTimeFormat().format(new Date(noticeEntry.getAtMs()))}), " · ", null, null, 0, null, null, 62, null), z, 0L, null, null, null, 0L, null, null, 0, null, null, composer, ((i2 << 9) & 7168) | 6, 0, 16368);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 1, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final void TopicsPage(final KnowUi knowUi, final List<ObservedTopic> list, final LearnLevel learnLevel, final boolean z, final Function1<? super ObservedTopic, Unit> function1, Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1075672194);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(learnLevel.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1075672194, i2, -1, "com.wangzan101.mika.proactive.TopicsPage (ProactiveLearnScreen.kt:758)");
            }
            final Function1<? super ObservedTopic, Unit> function2 = list.size() > 1 ? function1 : null;
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(list) | ((i2 & 896) == 256);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                List listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$TopicsPage$lambda$180$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((ObservedTopic) t2).score(jCurrentTimeMillis)), Double.valueOf(((ObservedTopic) t).score(jCurrentTimeMillis)));
                    }
                });
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listSortedWith) {
                    if (learnLevel.established((ObservedTopic) obj)) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                Pair pair = new Pair(arrayList, arrayList2);
                composerStartRestartGroup.updateRememberedValue(pair);
                objRememberedValue = pair;
            }
            Pair pair2 = (Pair) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            final List list2 = (List) pair2.component1();
            final List list3 = (List) pair2.component2();
            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_topics, composerStartRestartGroup, 0);
            Function0<Unit> up = knowUi.getUp();
            LazyListState lazyListStateInvoke = knowUi.getListState().invoke(KnowPage.Topics.INSTANCE);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list2) | ((i2 & 7168) == 2048) | composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changed(function2) | composerStartRestartGroup.changedInstance(list3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function1 function3 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProactiveLearnScreenKt.TopicsPage$lambda$186$lambda$185(list3, list2, z, knowUi, function2, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function3);
                objRememberedValue2 = function3;
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            LazyPage(strStringResource, up, lazyListStateInvoke, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ProactiveLearnScreenKt.TopicsPage$lambda$187(knowUi, list, learnLevel, z, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopicsPage$lambda$186$lambda$185(final List list, final List list2, final boolean z, final KnowUi knowUi, final Function1 function1, LazyListScope LazyPage) {
        Intrinsics.checkNotNullParameter(LazyPage, "$this$LazyPage");
        card(LazyPage, "sure", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.TopicsPage$lambda$186$lambda$185$lambda$182(list2, z, knowUi, function1, (CardRows) obj);
            }
        });
        if (!list.isEmpty()) {
            label(LazyPage, "unsure", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$TopicsPage$2$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                    return invoke(composer, num.intValue());
                }

                public final String invoke(Composer composer, int i) {
                    composer.startReplaceGroup(-564873761);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-564873761, i, -1, "com.wangzan101.mika.proactive.TopicsPage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:774)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_unsure, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return strStringResource;
                }
            });
            card(LazyPage, "unsure", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProactiveLearnScreenKt.TopicsPage$lambda$186$lambda$185$lambda$184(list, knowUi, function1, (CardRows) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopicsPage$lambda$186$lambda$185$lambda$182(List list, final boolean z, KnowUi knowUi, Function1 function1, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        if (list.isEmpty()) {
            card.note(ComposableLambdaKt.composableLambdaInstance(-741477692, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$TopicsPage$2$1$1$1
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
                        ComposerKt.traceEventStart(-741477692, i, -1, "com.wangzan101.mika.proactive.TopicsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:769)");
                    }
                    PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(z ? R.string.proactive_learn_state_store : R.string.proactive_learn_empty, composer, 0), null, composer, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ObservedTopic observedTopic = (ObservedTopic) it.next();
            card.row(observedTopic.getId(), ComposableLambdaKt.composableLambdaInstance(891321006, true, new ProactiveLearnScreenKt$TopicsPage$2$1$1$2$1(observedTopic, knowUi, function1)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopicsPage$lambda$186$lambda$185$lambda$184(List list, KnowUi knowUi, Function1 function1, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ObservedTopic observedTopic = (ObservedTopic) it.next();
            card.row(observedTopic.getId(), ComposableLambdaKt.composableLambdaInstance(959691657, true, new ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1(observedTopic, knowUi, function1)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:59:0x011a A[LOOP:0: B:57:0x0114->B:59:0x011a, LOOP_END] */
    private static final void ContactsPage(final KnowUi knowUi, final List<ObservedContact> list, final List<ObservedTopic> list2, final Function1<? super ObservedContact, Unit> function1, Composer composer, final int i) {
        LinkedHashMap linkedHashMap;
        Object obj;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1645282411);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1645282411, i2, -1, "com.wangzan101.mika.proactive.ContactsPage (ProactiveLearnScreen.kt:783)");
            }
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(list);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                List listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ContactsPage$lambda$190$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((ObservedContact) t2).score(jCurrentTimeMillis)), Double.valueOf(((ObservedContact) t).score(jCurrentTimeMillis)));
                    }
                });
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listSortedWith) {
                    if (((ObservedContact) obj2).getEstablished()) {
                        arrayList.add(obj2);
                    } else {
                        arrayList2.add(obj2);
                    }
                }
                Pair pair = new Pair(arrayList, arrayList2);
                composerStartRestartGroup.updateRememberedValue(pair);
                objRememberedValue = pair;
            }
            Pair pair2 = (Pair) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            final List list3 = (List) pair2.component1();
            final List list4 = (List) pair2.component2();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(list2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                List<ObservedTopic> list5 = list2;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list5, 10)), 16));
                for (ObservedTopic observedTopic : list5) {
                    Pair pair3 = TuplesKt.to(observedTopic.getId(), observedTopic.getLabel());
                    linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
                }
                composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                obj = linkedHashMap;
            } else {
                obj = objRememberedValue2;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    List<ObservedTopic> list6 = list2;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list6, 10)), 16));
                    while (r0.hasNext()) {
                        Pair pair4 = TuplesKt.to(observedTopic.getId(), observedTopic.getLabel());
                        linkedHashMap.put(pair4.getFirst(), pair4.getSecond());
                    }
                    composerStartRestartGroup.updateRememberedValue(linkedHashMap);
                    obj = linkedHashMap;
                }
            }
            final Map map = (Map) obj;
            composerStartRestartGroup.endReplaceGroup();
            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_contacts, composerStartRestartGroup, 0);
            Function0<Unit> up = knowUi.getUp();
            LazyListState lazyListStateInvoke = knowUi.getListState().invoke(KnowPage.Contacts.INSTANCE);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list3) | composerStartRestartGroup.changedInstance(knowUi) | composerStartRestartGroup.changedInstance(map) | ((i2 & 7168) == 2048) | composerStartRestartGroup.changedInstance(list4);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function1 function2 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ProactiveLearnScreenKt.ContactsPage$lambda$198$lambda$197(list4, list3, knowUi, map, function1, (LazyListScope) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function2);
                objRememberedValue3 = function2;
            }
            composerStartRestartGroup.endReplaceGroup();
            Composer composer3 = composerStartRestartGroup;
            LazyPage(strStringResource, up, lazyListStateInvoke, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return ProactiveLearnScreenKt.ContactsPage$lambda$199(knowUi, list, list2, function1, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactsPage$lambda$198$lambda$197(final List list, final List list2, final KnowUi knowUi, final Map map, final Function1 function1, LazyListScope LazyPage) {
        Intrinsics.checkNotNullParameter(LazyPage, "$this$LazyPage");
        card(LazyPage, "sure", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt.ContactsPage$lambda$198$lambda$197$lambda$194(list2, knowUi, map, function1, (CardRows) obj);
            }
        });
        if (!list.isEmpty()) {
            label(LazyPage, "unsure", new Function2<Composer, Integer, String>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ContactsPage$2$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ String invoke(Composer composer, Integer num) {
                    return invoke(composer, num.intValue());
                }

                public final String invoke(Composer composer, int i) {
                    composer.startReplaceGroup(1289724018);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1289724018, i, -1, "com.wangzan101.mika.proactive.ContactsPage.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:797)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_unsure, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer.endReplaceGroup();
                    return strStringResource;
                }
            });
            card(LazyPage, "unsure", new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProactiveLearnScreenKt.ContactsPage$lambda$198$lambda$197$lambda$196(list, knowUi, map, function1, (CardRows) obj);
                }
            });
        }
        LazyListScope.item$default(LazyPage, "footer", null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$407433309$app_release(), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactsPage$lambda$198$lambda$197$lambda$194(List list, KnowUi knowUi, Map map, Function1 function1, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        if (list.isEmpty()) {
            card.note(ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$902384855$app_release());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ObservedContact observedContact = (ObservedContact) it.next();
            card.row(observedContact.getId(), ComposableLambdaKt.composableLambdaInstance(-954932240, true, new ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1(observedContact, knowUi, map, function1)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactsPage$lambda$198$lambda$197$lambda$196(List list, KnowUi knowUi, Map map, Function1 function1, CardRows card) {
        Intrinsics.checkNotNullParameter(card, "$this$card");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ObservedContact observedContact = (ObservedContact) it.next();
            card.row(observedContact.getId(), ComposableLambdaKt.composableLambdaInstance(-852285813, true, new ProactiveLearnScreenKt$ContactsPage$2$1$3$1$1(observedContact, knowUi, map, function1)));
        }
        return Unit.INSTANCE;
    }

    private static final void ClearPage(final KnowUi knowUi, final List<String> list, final int i, final int i2, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer composer, final int i3) {
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(1265637409);
        if ((i3 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(knowUi) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 2048 : 1024;
        }
        if ((i3 & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if ((74899 & i4) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1265637409, i4, -1, "com.wangzan101.mika.proactive.ClearPage (ProactiveLearnScreen.kt:811)");
            }
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.proactive_know_clear, composerStartRestartGroup, 0), knowUi.getUp(), null, null, null, ComposableLambdaKt.rememberComposableLambda(-2129542424, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt.ClearPage.1

                /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ClearPage$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02141 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<String> $clearable;
                    final /* synthetic */ Function0<Unit> $onClearAll;
                    final /* synthetic */ Function1<String, Unit> $onClearApp;
                    final /* synthetic */ KnowUi $ui;

                    /* JADX WARN: Multi-variable type inference failed */
                    C02141(Function0<Unit> function0, List<String> list, KnowUi knowUi, Function1<? super String, Unit> function1) {
                        this.$onClearAll = function0;
                        this.$clearable = list;
                        this.$ui = knowUi;
                        this.$onClearApp = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, String str) {
                        function1.invoke(str);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1017688645, i, -1, "com.wangzan101.mika.proactive.ClearPage.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:815)");
                        }
                        RowsKt.m9161ListRowkE2Emc(null, StringResources_androidKt.stringResource(R.string.proactive_learn_clear_all, composer, 0), null, true, 0L, null, null, null, 0L, this.$onClearAll, null, 0, null, null, composer, 3078, 0, 15860);
                        List<String> list = this.$clearable;
                        KnowUi knowUi = this.$ui;
                        final Function1<String, Unit> function1 = this.$onClearApp;
                        for (final String str : list) {
                            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_clear_app, new Object[]{knowUi.getLabel().invoke(str)}, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(function1) | composer.changed(str);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ClearPage$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ProactiveLearnScreenKt.AnonymousClass1.C02141.invoke$lambda$2$lambda$1$lambda$0(function1, str);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15868);
                            function1 = function1;
                            knowUi = knowUi;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ClearPage$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ int $contactsBlocked;
                    final /* synthetic */ int $topicsBlocked;
                    final /* synthetic */ KnowUi $ui;

                    AnonymousClass2(int i, KnowUi knowUi, int i2) {
                        this.$topicsBlocked = i;
                        this.$ui = knowUi;
                        this.$contactsBlocked = i2;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1(KnowUi knowUi) {
                        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ClearPage$1$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ProactiveLearnScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0((LearnRunner) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(LearnRunner onLearn) {
                        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
                        LearnTopicOpsKt.allowDeletedTopics(onLearn);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(43697430, i, -1, "com.wangzan101.mika.proactive.ClearPage.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:822)");
                        }
                        composer.startReplaceGroup(-956441949);
                        if (this.$topicsBlocked > 0) {
                            String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_topics_allow_again, composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_learn_topics_blocked, new Object[]{Integer.valueOf(this.$topicsBlocked)}, composer, 0);
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance = composer.changedInstance(this.$ui);
                            final KnowUi knowUi = this.$ui;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ClearPage$1$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ProactiveLearnScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$2$lambda$1(knowUi);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 3078, 0, 15856);
                        }
                        composer.endReplaceGroup();
                        if (this.$contactsBlocked > 0) {
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.proactive_learn_contacts_allow_again, composer, 0);
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.proactive_learn_contacts_blocked, new Object[]{Integer.valueOf(this.$contactsBlocked)}, composer, 0);
                            boolean z = this.$topicsBlocked == 0;
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance2 = composer.changedInstance(this.$ui);
                            final KnowUi knowUi2 = this.$ui;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ClearPage$1$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ProactiveLearnScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4(knowUi2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(null, strStringResource3, strStringResource4, z, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, null, composer, 6, 0, 15856);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(KnowUi knowUi) {
                        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ClearPage$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ProactiveLearnScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4$lambda$3((LearnRunner) obj);
                            }
                        });
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4$lambda$3(LearnRunner onLearn) {
                        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
                        LearnTopicOpsKt.allowDeletedContacts(onLearn);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i5 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2129542424, i5, -1, "com.wangzan101.mika.proactive.ClearPage.<anonymous> (ProactiveLearnScreen.kt:813)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1017688645, true, new C02141(function0, list, knowUi, function1), composer2, 54), composer2, 48, 1);
                    if (i > 0 || i2 > 0) {
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(43697430, true, new AnonymousClass2(i, knowUi, i2), composer2, 54), composer2, 48, 1);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.ClearPage$lambda$200(knowUi, list, i, i2, function0, function1, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TopicRow(final ObservedTopic observedTopic, final boolean z, final Function1<? super String, String> function1, final DateFormat dateFormat, final Function0<Unit> function0, final Function0<Unit> function2, Composer composer, final int i) {
        int i2;
        String label;
        Composer composerStartRestartGroup = composer.startRestartGroup(903617977);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(observedTopic) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(dateFormat) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        if ((74899 & i2) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(903617977, i2, -1, "com.wangzan101.mika.proactive.TopicRow (ProactiveLearnScreen.kt:842)");
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(observedTopic.getEvidence().keySet(), ", ", null, null, 0, null, function1, 30, null);
            composerStartRestartGroup.startReplaceGroup(793492223);
            if (observedTopic.getSensitive()) {
                label = observedTopic.getLabel() + " · " + StringResources_androidKt.stringResource(R.string.proactive_learn_sensitive_tag, composerStartRestartGroup, 0);
            } else {
                label = observedTopic.getLabel();
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, label, StringResources_androidKt.stringResource(R.string.proactive_learn_topic_detail, new Object[]{StringResources_androidKt.stringResource(kindLabel(observedTopic.getKind()), composerStartRestartGroup, 0), strJoinToString$default, Integer.valueOf(observedTopic.getDays()), dateFormat.format(new Date(observedTopic.getLastSeenMs()))}, composerStartRestartGroup, 0), z, 0L, null, null, StringResources_androidKt.stringResource(R.string.proactive_learn_topic_outcomes, new Object[]{Integer.valueOf(observedTopic.getApps()), Integer.valueOf(observedTopic.getOpened()), Integer.valueOf(observedTopic.getDismissed())}, composerStartRestartGroup, 0), 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1602082696, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt.TopicRow.1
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
                        ComposerKt.traceEventStart(-1602082696, i3, -1, "com.wangzan101.mika.proactive.TopicRow.<anonymous> (ProactiveLearnScreen.kt:851)");
                    }
                    Function0<Unit> function3 = function0;
                    Function0<Unit> function4 = function2;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composer2.startReplaceGroup(470625723);
                    if (function3 != null) {
                        ButtonKt.TextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$139819068$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    }
                    composer2.endReplaceGroup();
                    ButtonKt.TextButton(function4, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8194getLambda$1552636617$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 6) & 7168) | 6, 3072, 8048);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda54
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.TopicRow$lambda$201(observedTopic, z, function1, dateFormat, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ContactRow(final ObservedContact observedContact, final boolean z, final Function1<? super String, String> function1, final Map<String, String> map, final DateFormat dateFormat, final Function0<Unit> function0, final Function0<Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(725265417);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(observedContact) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(map) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(dateFormat) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((599187 & i2) != 599186 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(725265417, i2, -1, "com.wangzan101.mika.proactive.ContactRow (ProactiveLearnScreen.kt:871)");
            }
            String strStringResource = StringResources_androidKt.stringResource(relationLabel(observedContact.getRelation()), composerStartRestartGroup, 0);
            if (observedContact.getUserSet()) {
                composerStartRestartGroup.startReplaceGroup(1195374975);
                strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_rel_user, new Object[]{strStringResource}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (observedContact.getRelation() == ContactRelation.Unknown) {
                composerStartRestartGroup.startReplaceGroup(1195378252);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1195378944);
                strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_rel_guess, new Object[]{strStringResource}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            String strStringResource2 = StringResources_androidKt.stringResource(observedContact.getType() == ContactType.Group ? R.string.proactive_learn_type_group : R.string.proactive_learn_type_person, composerStartRestartGroup, 0);
            List<String> topics = observedContact.getTopics();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = topics.iterator();
            while (it.hasNext()) {
                String str = map.get((String) it.next());
                if (str != null) {
                    arrayList.add(str);
                }
            }
            ArrayList arrayList2 = arrayList;
            String name = observedContact.getName();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.proactive_learn_contact_detail, new Object[]{strStringResource2, function1.invoke(observedContact.getPackageName()), strStringResource, Integer.valueOf(observedContact.getDays().size()), dateFormat.format(new Date(observedContact.getLastSeenMs()))}, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1195394971);
            String strStringResource4 = arrayList2.isEmpty() ? null : StringResources_androidKt.stringResource(R.string.proactive_learn_contact_topics, new Object[]{CollectionsKt.joinToString$default(arrayList2, ", ", null, null, 0, null, null, 62, null)}, composerStartRestartGroup, 0);
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, name, strStringResource3, z, 0L, null, null, strStringResource4, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-616200248, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt.ContactRow.1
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
                        ComposerKt.traceEventStart(-616200248, i3, -1, "com.wangzan101.mika.proactive.ContactRow.<anonymous> (ProactiveLearnScreen.kt:886)");
                    }
                    Function0<Unit> function3 = function0;
                    Function0<Unit> function4 = function2;
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ButtonKt.TextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8198getLambda$1861560953$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    ButtonKt.TextButton(function4, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$1341423920$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 6) & 7168) | 6, 3072, 8048);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProactiveLearnScreenKt.ContactRow$lambda$203(observedContact, z, function1, map, dateFormat, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int relationLabel(ContactRelation contactRelation) {
        switch (WhenMappings.$EnumSwitchMapping$0[contactRelation.ordinal()]) {
            case 1:
                return R.string.proactive_learn_rel_family;
            case 2:
                return R.string.proactive_learn_rel_partner;
            case 3:
                return R.string.proactive_learn_rel_friend;
            case 4:
                return R.string.proactive_learn_rel_colleague;
            case 5:
                return R.string.proactive_learn_rel_classmate;
            case 6:
                return R.string.proactive_learn_rel_other;
            case 7:
                return R.string.proactive_learn_rel_unknown;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int kindLabel(TopicKind topicKind) {
        int i = WhenMappings.$EnumSwitchMapping$1[topicKind.ordinal()];
        if (i == 1) {
            return R.string.proactive_learn_kind_interest;
        }
        if (i == 2) {
            return R.string.proactive_learn_kind_follow;
        }
        if (i == 3) {
            return R.string.proactive_learn_kind_shopping;
        }
        if (i == 4) {
            return R.string.proactive_learn_kind_service;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.proactive_learn_kind_routine;
    }

    public static /* synthetic */ Set clearableApps$default(List list, List list2, List list3, List list4, List list5, Set set, int i, Object obj) {
        if ((i & 32) != 0) {
            set = SetsKt.emptySet();
        }
        return clearableApps(list, list2, list3, list4, list5, set);
    }

    public static final Set<String> clearableApps(List<ObservedTopic> topics, List<ObservedContact> contacts, List<DigestNote> notes, List<DayDigest> days, List<SpanDigest> spans, Set<String> raw) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(spans, "spans");
        Intrinsics.checkNotNullParameter(raw, "raw");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = topics.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(((ObservedTopic) it.next()).getEvidence().keySet());
        }
        Iterator<T> it2 = contacts.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((ObservedContact) it2.next()).getPackageName());
        }
        Iterator<T> it3 = notes.iterator();
        while (it3.hasNext()) {
            linkedHashSet.add(((DigestNote) it3.next()).getPackageName());
        }
        for (DayDigest dayDigest : days) {
            Iterator<T> it4 = dayDigest.getLines().iterator();
            while (it4.hasNext()) {
                linkedHashSet.addAll(((DigestLine) it4.next()).getApps());
            }
            if (dayDigest.getBrief().length() > 0) {
                linkedHashSet.addAll(dayDigest.getBriefApps());
            }
        }
        for (SpanDigest spanDigest : spans) {
            Iterator<T> it5 = spanDigest.getLines().iterator();
            while (it5.hasNext()) {
                linkedHashSet.addAll(((DigestLine) it5.next()).getApps());
            }
            if (spanDigest.getBrief().length() > 0) {
                linkedHashSet.addAll(spanDigest.getBriefApps());
            }
        }
        linkedHashSet.addAll(raw);
        return linkedHashSet;
    }

    public static final Integer dayNote(DayDigest dayDigest, boolean z, boolean z2, boolean z3) {
        if (dayDigest != null) {
            if (dayDigest.getLines().isEmpty()) {
                return Integer.valueOf(R.string.proactive_learn_day_nothing);
            }
            return null;
        }
        if (z) {
            return Integer.valueOf((z2 && z3) ? R.string.proactive_learn_span_removed : R.string.proactive_know_removed);
        }
        if (!z3) {
            return Integer.valueOf(R.string.proactive_learn_empty);
        }
        if (z2) {
            return Integer.valueOf(R.string.proactive_learn_day_none);
        }
        return Integer.valueOf(R.string.proactive_know_day_pending);
    }

    public static final Integer spanNote(SpanDigest spanDigest, boolean z, SpanKind kind, boolean z2) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (spanDigest != null) {
            if (spanDigest.getLines().isEmpty()) {
                return Integer.valueOf(R.string.proactive_learn_span_nothing);
            }
            return null;
        }
        if (z) {
            return Integer.valueOf(z2 ? R.string.proactive_learn_span_removed : R.string.proactive_know_removed);
        }
        if (z2) {
            return kind == SpanKind.Week ? Integer.valueOf(R.string.proactive_learn_week_none) : Integer.valueOf(R.string.proactive_learn_month_none);
        }
        return Integer.valueOf(R.string.proactive_learn_empty);
    }

    public static final Integer makeBlocked(boolean z, LearnStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == LearnStatus.Suspended) {
            return Integer.valueOf(R.string.proactive_status_access);
        }
        if (z || status == LearnStatus.BudgetUsedUp) {
            return Integer.valueOf(R.string.proactive_learn_state_budget);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProactiveLearnScreen$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final LearnState ProactiveLearnScreen$lambda$1(State<LearnState> state) {
        return state.getValue();
    }

    private static final List<ObservedTopic> ProactiveLearnScreen$lambda$2(State<? extends List<ObservedTopic>> state) {
        return state.getValue();
    }

    private static final int ProactiveLearnScreen$lambda$3(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final Set<Pair<SpanKind, Long>> ProactiveLearnScreen$lambda$4(State<? extends Set<? extends Pair<? extends SpanKind, Long>>> state) {
        return (Set) state.getValue();
    }

    private static final Set<Long> ProactiveLearnScreen$lambda$5(State<? extends Set<Long>> state) {
        return state.getValue();
    }

    private static final TriageConsent ProactiveLearnScreen$lambda$6(State<TriageConsent> state) {
        return state.getValue();
    }

    private static final LearnLevel ProactiveLearnScreen$lambda$7(State<? extends LearnLevel> state) {
        return state.getValue();
    }

    private static final long ProactiveLearnScreen$lambda$8(State<Long> state) {
        return state.getValue().longValue();
    }

    private static final boolean ProactiveLearnScreen$lambda$9(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final List<DigestNote> ProactiveLearnScreen$lambda$10(State<? extends List<DigestNote>> state) {
        return state.getValue();
    }

    private static final List<DayDigest> ProactiveLearnScreen$lambda$11(State<? extends List<DayDigest>> state) {
        return state.getValue();
    }

    private static final List<SpanDigest> ProactiveLearnScreen$lambda$12(State<? extends List<SpanDigest>> state) {
        return state.getValue();
    }

    private static final List<SpanDigest> ProactiveLearnScreen$lambda$13(State<? extends List<SpanDigest>> state) {
        return state.getValue();
    }

    private static final ContactsView ProactiveLearnScreen$lambda$14(State<ContactsView> state) {
        return state.getValue();
    }

    private static final long ProactiveLearnScreen$lambda$27(State<Long> state) {
        return state.getValue().longValue();
    }

    private static final RawNotices NotePage$lambda$171(State<? extends RawNotices> state) {
        return state.getValue();
    }
}
