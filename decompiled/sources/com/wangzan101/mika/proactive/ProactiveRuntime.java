package com.wangzan101.mika.proactive;

import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.PowerManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.format.DateUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.device.shell.ShellCommandRunner;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.proactive.CatchUp;
import com.wangzan101.mika.core.proactive.DayDigest;
import com.wangzan101.mika.core.proactive.DigestLevel;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestsView;
import com.wangzan101.mika.core.proactive.GrantResult;
import com.wangzan101.mika.core.proactive.LearnLevel;
import com.wangzan101.mika.core.proactive.ListenerGrant;
import com.wangzan101.mika.core.proactive.LiveUpdates;
import com.wangzan101.mika.core.proactive.NoticeDedup;
import com.wangzan101.mika.core.proactive.NoticeFilter;
import com.wangzan101.mika.core.proactive.NoticeHint;
import com.wangzan101.mika.core.proactive.NoticeHints;
import com.wangzan101.mika.core.proactive.NoticeInbox;
import com.wangzan101.mika.core.proactive.NoticeRecord;
import com.wangzan101.mika.core.proactive.NoticeShapes;
import com.wangzan101.mika.core.proactive.NoticeSource;
import com.wangzan101.mika.core.proactive.NoticeTalk;
import com.wangzan101.mika.core.proactive.NoticeView;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.SourceTier;
import com.wangzan101.mika.core.proactive.SpanDigest;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.core.proactive.TriageConsent;
import com.wangzan101.mika.core.proactive.TriageMark;
import com.wangzan101.mika.core.proactive.TriageTarget;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.settings.ui.AppAccessScreenKt;
import com.wangzan101.mika.task.ConfirmationNotifier;
import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¬\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 Þ\u00012\u00020\u0001:\u0002Þ\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010|\u001a\u00020/J\t\u0010\u0081\u0001\u001a\u00020/H\u0002J\u0011\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0084\u0001\u001a\u00020/J\b\u0010\u0085\u0001\u001a\u00030\u0083\u0001J\u001f\u0010\u0086\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0087\u0001\u001a\u00020/2\f\b\u0002\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001J\u0007\u0010\u008a\u0001\u001a\u00020/J\u0011\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0086@¢\u0006\u0003\u0010\u008f\u0001J\u0011\u0010\u0090\u0001\u001a\u00030\u008e\u0001H\u0082@¢\u0006\u0003\u0010\u008f\u0001J\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0089\u0001J\u0012\u0010\u0093\u0001\u001a\u00030\u0083\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001J\u0014\u0010\u0094\u0001\u001a\u00030\u0083\u00012\b\u00106\u001a\u0004\u0018\u000105H\u0002J\u001c\u0010\u0095\u0001\u001a\u00020/2\u0007\u0010\u0096\u0001\u001a\u00020E2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001J\u001c\u0010\u0099\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0087\u0001\u001a\u00020/2\t\b\u0002\u0010\u009a\u0001\u001a\u00020/J\u0012\u0010\u009b\u0001\u001a\u0004\u0018\u00010EH\u0086@¢\u0006\u0003\u0010\u008f\u0001J\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u009f\u0001\u001a\u00020LJ\u0011\u0010 \u0001\u001a\u00030\u0098\u00012\u0007\u0010\u0096\u0001\u001a\u00020EJ\u001b\u0010¡\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0096\u0001\u001a\u00020E2\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001J\u001d\u0010¢\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0096\u0001\u001a\u00020E2\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001H\u0002J\u0011\u0010£\u0001\u001a\u00030\u0083\u00012\u0007\u0010\u0087\u0001\u001a\u00020/J-\u0010¤\u0001\u001a\u00030\u0083\u00012\u001b\u0010¥\u0001\u001a\u0016\u0012\u0004\u0012\u00020V\u0012\u0005\u0012\u00030\u0083\u00010¦\u0001¢\u0006\u0003\b§\u0001H\u0000¢\u0006\u0003\b¨\u0001J\u001d\u0010©\u0001\u001a\u00030ª\u00012\u0007\u0010«\u0001\u001a\u00020kH\u0080@¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\b\u0010®\u0001\u001a\u00030\u0083\u0001J\u0011\u0010¯\u0001\u001a\u00030\u0083\u00012\u0007\u0010°\u0001\u001a\u000209J\u0013\u0010±\u0001\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u0002090bJ\r\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020901J\t\u0010³\u0001\u001a\u00020EH\u0002J\u0018\u0010´\u0001\u001a\u00020~2\u0007\u0010µ\u0001\u001a\u00020vH\u0000¢\u0006\u0003\b¶\u0001J\u0018\u0010·\u0001\u001a\u00020~2\u0007\u0010µ\u0001\u001a\u00020vH\u0000¢\u0006\u0003\b¸\u0001J\u0019\u0010¹\u0001\u001a\u00020~2\b\u0010º\u0001\u001a\u00030»\u0001H\u0000¢\u0006\u0003\b¼\u0001J!\u0010½\u0001\u001a\u00020~2\u0007\u0010¾\u0001\u001a\u00020E2\u0007\u0010¿\u0001\u001a\u00020_H\u0000¢\u0006\u0003\bÀ\u0001J\n\u0010Á\u0001\u001a\u00030\u0083\u0001H\u0002J\n\u0010Â\u0001\u001a\u00030\u0083\u0001H\u0002J\t\u0010Ã\u0001\u001a\u00020/H\u0002J\u001a\u0010Ä\u0001\u001a\u00030\u0083\u00012\u000e\u0010Å\u0001\u001a\t\u0012\u0005\u0012\u00030Æ\u00010[H\u0002J\n\u0010Ç\u0001\u001a\u00030\u0083\u0001H\u0002J\n\u0010È\u0001\u001a\u00030\u0083\u0001H\u0002J\u0014\u0010É\u0001\u001a\u00030\u0083\u00012\b\u0010º\u0001\u001a\u00030»\u0001H\u0002J\u0016\u0010Ê\u0001\u001a\u0005\u0018\u00010Ë\u00012\b\u0010º\u0001\u001a\u00030»\u0001H\u0002J\u0014\u0010Ì\u0001\u001a\u00030\u0083\u00012\b\u0010Í\u0001\u001a\u00030Ë\u0001H\u0002J\n\u0010Î\u0001\u001a\u00030\u0083\u0001H\u0002J\u0012\u0010Ö\u0001\u001a\u0004\u0018\u00010EH\u0086@¢\u0006\u0003\u0010\u008f\u0001J\u001d\u0010×\u0001\u001a\u00030Ø\u00012\b\u0010Ù\u0001\u001a\u00030Ú\u00012\u0007\u0010Û\u0001\u001a\u000209H\u0002J\n\u0010Ü\u0001\u001a\u00030Ý\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0016*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0016*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020/01¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010501¢\u0006\b\n\u0000\u001a\u0004\b7\u00103R\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002090.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020901¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020A01¢\u0006\b\n\u0000\u001a\u0004\bB\u00103R\u001a\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0D0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0D01¢\u0006\b\n\u0000\u001a\u0004\bG\u00103R\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020/01¢\u0006\b\n\u0000\u001a\u0004\bJ\u00103R\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020L0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020L01¢\u0006\b\n\u0000\u001a\u0004\bN\u00103R\u001a\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0D0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0D01¢\u0006\b\n\u0000\u001a\u0004\bQ\u00103R\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020/01¢\u0006\b\n\u0000\u001a\u0004\bT\u00103R\u000e\u0010U\u001a\u00020VX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020X01¢\u0006\b\n\u0000\u001a\u0004\bY\u00103R\u001d\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[01¢\u0006\b\n\u0000\u001a\u0004\b]\u00103R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020_01¢\u0006\b\n\u0000\u001a\u0004\b`\u00103R)\u0010a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u0002090b0D01¢\u0006\b\n\u0000\u001a\u0004\bd\u00103R\u001d\u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090D01¢\u0006\b\n\u0000\u001a\u0004\bf\u00103R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020h01¢\u0006\b\n\u0000\u001a\u0004\bi\u00103R\u001d\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020k0[01¢\u0006\b\n\u0000\u001a\u0004\bl\u00103R\u001d\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0[01¢\u0006\b\n\u0000\u001a\u0004\bo\u00103R\u001d\u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0[01¢\u0006\b\n\u0000\u001a\u0004\br\u00103R\u001d\u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0[01¢\u0006\b\n\u0000\u001a\u0004\bt\u00103R\u0010\u0010u\u001a\u0004\u0018\u00010vX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010w\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010x\u001a\b\u0012\u0004\u0012\u00020/01¢\u0006\b\n\u0000\u001a\u0004\bx\u00103R\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020/0\f¢\u0006\b\n\u0000\u001a\u0004\bz\u0010{R\u0010\u0010}\u001a\u0004\u0018\u00010~X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u008b\u0001\u001a\u00030\u008c\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Ï\u0001\u001a\u00030Ð\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010Ñ\u0001\u001a\t\u0012\u0005\u0012\u00030Ò\u000101¢\u0006\t\n\u0000\u001a\u0005\bÓ\u0001\u00103R\u0010\u0010Ô\u0001\u001a\u00030Õ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ß\u0001"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveRuntime;", "", "context", "Landroid/content/Context;", "flags", "Lcom/wangzan101/mika/settings/FeatureFlags;", "allowed", "Lcom/wangzan101/mika/proactive/NoticeAllowStore;", "access", "Lkotlin/Function0;", "Lcom/wangzan101/mika/proactive/AppGate;", "accessChanges", "Lkotlinx/coroutines/flow/Flow;", "shellRunner", "Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;", "triageHooks", "Lcom/wangzan101/mika/proactive/TriageHooks;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/settings/FeatureFlags;Lcom/wangzan101/mika/proactive/NoticeAllowStore;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/proactive/TriageHooks;)V", "getAllowed", "()Lcom/wangzan101/mika/proactive/NoticeAllowStore;", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "prefs", "Lcom/wangzan101/mika/proactive/ProactivePrefs;", "power", "Landroid/os/PowerManager;", "keyguard", "Landroid/app/KeyguardManager;", "component", "Landroid/content/ComponentName;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lock", "Lcom/wangzan101/mika/proactive/ProactiveLockWatch;", "inbox", "Lcom/wangzan101/mika/core/proactive/NoticeInbox;", "getInbox", "()Lcom/wangzan101/mika/core/proactive/NoticeInbox;", "dedup", "Lcom/wangzan101/mika/core/proactive/NoticeDedup;", "live", "Lcom/wangzan101/mika/core/proactive/LiveUpdates;", "policy", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy;", "_enabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", PocketGuardManager.ENABLED, "Lkotlinx/coroutines/flow/StateFlow;", "getEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "_consent", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "consent", "getConsent", "_triageLimit", "", "triageLimit", "getTriageLimit", "requests", "Lcom/wangzan101/mika/proactive/RequestSlot;", "triage", "Lcom/wangzan101/mika/proactive/TriageRunner;", "triageState", "Lcom/wangzan101/mika/proactive/TriageState;", "getTriageState", "_learnOptOut", "", "", "learnOptOut", "getLearnOptOut", "_learnSensitive", "learnSensitive", "getLearnSensitive", "_learnLevel", "Lcom/wangzan101/mika/core/proactive/LearnLevel;", "learnLevel", "getLearnLevel", "_learnHigh", "learnHigh", "getLearnHigh", "_learnDigest", "learnDigest", "getLearnDigest", "learn", "Lcom/wangzan101/mika/proactive/LearnRunner;", "learnState", "Lcom/wangzan101/mika/proactive/LearnState;", "getLearnState", "learnTopics", "", "Lcom/wangzan101/mika/core/proactive/ObservedTopic;", "getLearnTopics", "learnTopicsBlocked", "", "getLearnTopicsBlocked", "learnDigestRemoved", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/proactive/SpanKind;", "getLearnDigestRemoved", "learnDigestRemovedDays", "getLearnDigestRemovedDays", "learnContactsView", "Lcom/wangzan101/mika/proactive/ContactsView;", "getLearnContactsView", "learnDigestNotes", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "getLearnDigestNotes", "learnDigestDays", "Lcom/wangzan101/mika/core/proactive/DayDigest;", "getLearnDigestDays", "learnDigestWeeks", "Lcom/wangzan101/mika/core/proactive/SpanDigest;", "getLearnDigestWeeks", "learnDigestMonths", "getLearnDigestMonths", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/proactive/NoticeListenerService;", "connected", "isConnected", "accessKnown", "getAccessKnown", "()Lkotlinx/coroutines/flow/Flow;", "accessKnownNow", "watching", "Lkotlinx/coroutines/Job;", "receiver", "Landroid/content/BroadcastReceiver;", "wanted", RootControl.KEY_START, "", RemoteStatus.PAUSED, "pause", "setEnabled", "on", "target", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", "authorized", "granting", "Lkotlinx/coroutines/sync/Mutex;", "grantViaHelper", "Lcom/wangzan101/mika/core/proactive/GrantResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "grantLocked", "execScope", "triageTarget", "confirmModel", "setConsent", "setAppReading", "packageName", "tier", "Lcom/wangzan101/mika/core/proactive/SourceTier;", "setLearnSensitive", "deleteExisting", "observedForTasks", "noticeSource", "Lcom/wangzan101/mika/core/proactive/NoticeSource;", "setLearnLevel", "level", "learnTier", "setLearnTier", "storeTier", "setLearnDigest", "onLearn", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "onLearn$app_release", "learnRaw", "Lcom/wangzan101/mika/proactive/RawNotices;", AppsAfterTask.KEY_NOTE, "learnRaw$app_release", "(Lcom/wangzan101/mika/core/proactive/DigestNote;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryTriage", "setTriageBudget", "limit", "triageUsage", "usageVersion", "triageLanguage", "onConnected", "s", "onConnected$app_release", "onDisconnected", "onDisconnected$app_release", "onPosted", "sbn", "Landroid/service/notification/StatusBarNotification;", "onPosted$app_release", "onSeen", "key", HelperHandoff.KEY_REASON, "onSeen$app_release", "begin", "end", "readLocked", "run", "actions", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action;", "unbind", "catchUp", "ingest", "gatedRecord", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "admit", "raw", "enableComponent", "hintBoard", "Lcom/wangzan101/mika/core/proactive/NoticeHints;", "hints", "Lcom/wangzan101/mika/core/proactive/NoticeHints$State;", "getHints", "talks", "Lcom/wangzan101/mika/proactive/NoticeTalks;", "openHintTalk", "talkItem", "Lcom/wangzan101/mika/core/proactive/NoticeTalk$Item;", "h", "Lcom/wangzan101/mika/core/proactive/NoticeHint;", MainScreenWatch.KEY_NOW, "talkCopy", "Lcom/wangzan101/mika/core/proactive/NoticeTalk$Copy;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactiveRuntime {
    private static final long CATCH_UP_SLACK_MS = 5000;
    private static final long NOTICES_WAIT_MS = 5000;
    private static final long OBSERVED_WAIT_MS = 2000;
    private static final String TAG = "MikaProactive";
    private final MutableStateFlow<TriageConsent> _consent;
    private final MutableStateFlow<Boolean> _enabled;
    private final MutableStateFlow<Boolean> _learnDigest;
    private final MutableStateFlow<Set<String>> _learnHigh;
    private final MutableStateFlow<LearnLevel> _learnLevel;
    private final MutableStateFlow<Set<String>> _learnOptOut;
    private final MutableStateFlow<Boolean> _learnSensitive;
    private final MutableStateFlow<Long> _triageLimit;
    private final Function0<AppGate> access;
    private final Flow<AppGate> accessChanges;
    private final Flow<Boolean> accessKnown;
    private final NoticeAllowStore allowed;
    private final Context app;
    private final ComponentName component;
    private final MutableStateFlow<Boolean> connected;
    private final StateFlow<TriageConsent> consent;
    private final NoticeDedup dedup;
    private final StateFlow<Boolean> enabled;
    private final CoroutineScope execScope;
    private final FeatureFlags flags;
    private final Mutex granting;
    private final NoticeHints hintBoard;
    private final StateFlow<NoticeHints.State> hints;
    private final NoticeInbox inbox;
    private final StateFlow<Boolean> isConnected;
    private final KeyguardManager keyguard;
    private final LearnRunner learn;
    private final StateFlow<ContactsView> learnContactsView;
    private final StateFlow<Boolean> learnDigest;
    private final StateFlow<List<DayDigest>> learnDigestDays;
    private final StateFlow<List<SpanDigest>> learnDigestMonths;
    private final StateFlow<List<DigestNote>> learnDigestNotes;
    private final StateFlow<Set<Pair<SpanKind, Long>>> learnDigestRemoved;
    private final StateFlow<Set<Long>> learnDigestRemovedDays;
    private final StateFlow<List<SpanDigest>> learnDigestWeeks;
    private final StateFlow<Set<String>> learnHigh;
    private final StateFlow<LearnLevel> learnLevel;
    private final StateFlow<Set<String>> learnOptOut;
    private final StateFlow<Boolean> learnSensitive;
    private final StateFlow<LearnState> learnState;
    private final StateFlow<List<ObservedTopic>> learnTopics;
    private final StateFlow<Integer> learnTopicsBlocked;
    private final LiveUpdates live;
    private final ProactiveLockWatch lock;
    private final ProactiveLockPolicy policy;
    private final PowerManager power;
    private final ProactivePrefs prefs;
    private BroadcastReceiver receiver;
    private final RequestSlot requests;
    private final CoroutineScope scope;
    private volatile NoticeListenerService service;
    private final Function0<ShellCommandRunner> shellRunner;
    private final NoticeTalks talks;
    private final TriageRunner triage;
    private final TriageHooks triageHooks;
    private final StateFlow<Long> triageLimit;
    private final StateFlow<TriageState> triageState;
    private Job watching;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LiveUpdates.Verdict.values().length];
            try {
                iArr[LiveUpdates.Verdict.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LiveUpdates.Verdict.Live.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LiveUpdates.Verdict.BecameLive.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$grantLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime", f = "ProactiveRuntime.kt", i = {}, l = {254}, m = "grantLocked", n = {}, s = {})
    static final class C15781 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15781(Continuation<? super C15781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProactiveRuntime.this.grantLocked(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$openHintTalk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime", f = "ProactiveRuntime.kt", i = {}, l = {622}, m = "openHintTalk", n = {}, s = {})
    static final class C15811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15811(Continuation<? super C15811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProactiveRuntime.this.openHintTalk(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProactiveRuntime(Context context, FeatureFlags flags, NoticeAllowStore allowed, Function0<AppGate> access, final Flow<AppGate> accessChanges, Function0<? extends ShellCommandRunner> shellRunner, TriageHooks triageHooks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(accessChanges, "accessChanges");
        Intrinsics.checkNotNullParameter(shellRunner, "shellRunner");
        Intrinsics.checkNotNullParameter(triageHooks, "triageHooks");
        this.flags = flags;
        this.allowed = allowed;
        this.access = access;
        this.accessChanges = accessChanges;
        this.shellRunner = shellRunner;
        this.triageHooks = triageHooks;
        Context app = context.getApplicationContext();
        this.app = app;
        SharedPreferences sharedPreferences = app.getSharedPreferences(ProactivePrefs.FILE, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        ProactivePrefs proactivePrefs = new ProactivePrefs(sharedPreferences);
        this.prefs = proactivePrefs;
        AllowEdits.INSTANCE.replay(allowed, proactivePrefs);
        this.power = (PowerManager) app.getSystemService(PowerManager.class);
        this.keyguard = (KeyguardManager) app.getSystemService(KeyguardManager.class);
        this.component = new ComponentName(app, (Class<?>) NoticeListenerService.class);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(CoroutineDispatcher.limitedParallelism$default(Dispatchers.getDefault(), 1, null, 2, null)));
        this.scope = CoroutineScope;
        this.lock = new ProactiveLockWatch(new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProactiveRuntime.lock$lambda$0(this.f$0);
            }
        }, CoroutineScope);
        NoticeInbox noticeInbox = new NoticeInbox(0, null, null, 0, 15, null);
        this.inbox = noticeInbox;
        this.dedup = NoticeDedup.Companion.decode$default(NoticeDedup.INSTANCE, proactivePrefs.getDedup(), 0, 2, null);
        this.live = new LiveUpdates(0, 1, null);
        this.policy = new ProactiveLockPolicy(proactivePrefs.getLastLockedAtMs());
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._enabled = MutableStateFlow;
        this.enabled = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<TriageConsent> MutableStateFlow2 = StateFlowKt.MutableStateFlow(proactivePrefs.getConsent());
        this._consent = MutableStateFlow2;
        this.consent = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<Long> MutableStateFlow3 = StateFlowKt.MutableStateFlow(Long.valueOf(flags.proactiveDailyTokenBudget()));
        this._triageLimit = MutableStateFlow3;
        this.triageLimit = FlowKt.asStateFlow(MutableStateFlow3);
        RequestSlot requestSlot = new RequestSlot();
        this.requests = requestSlot;
        TriageRunner triageRunner = new TriageRunner(noticeInbox, triageHooks, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ProactiveRuntime.triage$lambda$1(this.f$0));
            }
        }, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProactiveRuntime.triage$lambda$2(this.f$0);
            }
        }, new ProactiveRuntime$triage$3(flags), new ProactiveRuntime$triage$4(this), null, null, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveRuntime.triage$lambda$3((String) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ProactiveRuntime.triage$lambda$4(this.f$0));
            }
        }, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ProactiveRuntime.triage$lambda$5(this.f$0));
            }
        }, requestSlot, 192, null);
        this.triage = triageRunner;
        this.triageState = triageRunner.getState();
        MutableStateFlow<Set<String>> MutableStateFlow4 = StateFlowKt.MutableStateFlow(proactivePrefs.getLearnOptOut());
        this._learnOptOut = MutableStateFlow4;
        this.learnOptOut = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<Boolean> MutableStateFlow5 = StateFlowKt.MutableStateFlow(Boolean.valueOf(proactivePrefs.getLearnSensitive()));
        this._learnSensitive = MutableStateFlow5;
        this.learnSensitive = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<LearnLevel> MutableStateFlow6 = StateFlowKt.MutableStateFlow(LearnLevel.INSTANCE.ofWire(proactivePrefs.getLearnLevel()));
        this._learnLevel = MutableStateFlow6;
        this.learnLevel = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow<Set<String>> MutableStateFlow7 = StateFlowKt.MutableStateFlow(proactivePrefs.getLearnHigh());
        this._learnHigh = MutableStateFlow7;
        this.learnHigh = FlowKt.asStateFlow(MutableStateFlow7);
        MutableStateFlow<Boolean> MutableStateFlow8 = StateFlowKt.MutableStateFlow(Boolean.valueOf(proactivePrefs.getLearnDigest()));
        this._learnDigest = MutableStateFlow8;
        this.learnDigest = FlowKt.asStateFlow(MutableStateFlow8);
        ProactiveRuntime$learn$1 proactiveRuntime$learn$1 = new ProactiveRuntime$learn$1(flags);
        ProactiveRuntime$learn$2 proactiveRuntime$learn$2 = new ProactiveRuntime$learn$2(this);
        File filesDir = app.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        TopicPoolFile topicPoolFile = new TopicPoolFile(filesDir, KeyCipherKt.KeystoreKeyCipher(TopicPoolFile.KEY_ALIAS), null, 4, null);
        File filesDir2 = app.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir2, "getFilesDir(...)");
        NoticeJournalFile noticeJournalFile = new NoticeJournalFile(filesDir2, KeyCipherKt.KeystoreKeyCipher(NoticeJournalFile.KEY_ALIAS), null, 4, null);
        File filesDir3 = app.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir3, "getFilesDir(...)");
        DigestFile digestFile = new DigestFile(filesDir3, KeyCipherKt.KeystoreKeyCipher(DigestFile.KEY_ALIAS));
        File filesDir4 = app.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir4, "getFilesDir(...)");
        LearnRunner learnRunner = new LearnRunner(triageHooks, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ProactiveRuntime.learn$lambda$6(this.f$0));
            }
        }, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProactiveRuntime.learn$lambda$7(this.f$0);
            }
        }, proactiveRuntime$learn$1, proactiveRuntime$learn$2, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ProactiveRuntime.learn$lambda$8(this.f$0, (String) obj));
            }
        }, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ProactiveRuntime.learn$lambda$9(this.f$0));
            }
        }, requestSlot, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ProactiveRuntime.learn$lambda$10(this.f$0));
            }
        }, topicPoolFile, new ContactPoolFile(filesDir4, KeyCipherKt.KeystoreKeyCipher(ContactPoolFile.KEY_ALIAS), null, 4, null), proactivePrefs, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ProactiveRuntime.learn$lambda$11(this.f$0));
            }
        }, noticeJournalFile, digestFile, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveRuntime.learn$lambda$12(this.f$0, (String) obj);
            }
        }, null, null, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveRuntime.learn$lambda$13((String) obj);
            }
        }, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, null);
        this.learn = learnRunner;
        this.learnState = learnRunner.getState();
        this.learnTopics = learnRunner.getTopics();
        this.learnTopicsBlocked = learnRunner.getTopicsBlocked();
        this.learnDigestRemoved = learnRunner.getDigestRemoved();
        this.learnDigestRemovedDays = learnRunner.getDigestRemovedDays();
        this.learnContactsView = learnRunner.getContactsView();
        this.learnDigestNotes = learnRunner.getDigestNotes();
        this.learnDigestDays = learnRunner.getDigestDays();
        this.learnDigestWeeks = learnRunner.getDigestWeeks();
        this.learnDigestMonths = learnRunner.getDigestMonths();
        MutableStateFlow<Boolean> MutableStateFlow9 = StateFlowKt.MutableStateFlow(false);
        this.connected = MutableStateFlow9;
        this.isConnected = FlowKt.asStateFlow(MutableStateFlow9);
        this.accessKnown = FlowKt.distinctUntilChanged(new Flow<Boolean>() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = accessChanges.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$special$$inlined$map$1$2", f = "ProactiveRuntime.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(((AppGate) obj).getKnown());
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        });
        this.granting = MutexKt.Mutex$default(false, 1, null);
        this.execScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        NoticeHints noticeHints = new NoticeHints(0, 1, null);
        this.hintBoard = noticeHints;
        this.hints = noticeHints.getState();
        ConversationStore.Companion companion = ConversationStore.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.talks = new NoticeTalks(companion.shared(app), proactivePrefs, null, null, null, 28, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    public static final /* synthetic */ boolean access$readLocked(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime.readLocked();
    }

    public final NoticeAllowStore getAllowed() {
        return this.allowed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProactiveLockWatch.Reading lock$lambda$0(ProactiveRuntime proactiveRuntime) {
        return new ProactiveLockWatch.Reading(proactiveRuntime.power.isInteractive(), proactiveRuntime.keyguard.isKeyguardLocked());
    }

    public final NoticeInbox getInbox() {
        return this.inbox;
    }

    public final StateFlow<Boolean> getEnabled() {
        return this.enabled;
    }

    public final StateFlow<TriageConsent> getConsent() {
        return this.consent;
    }

    public final StateFlow<Long> getTriageLimit() {
        return this.triageLimit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean triage$lambda$1(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime._enabled.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriageConsent triage$lambda$2(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime._consent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit triage$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.i(TAG, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int triage$lambda$4(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime._learnLevel.getValue().getSurfaceCap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean triage$lambda$5(ProactiveRuntime proactiveRuntime) {
        return !proactiveRuntime.access.invoke().getKnown();
    }

    public final StateFlow<TriageState> getTriageState() {
        return this.triageState;
    }

    public final StateFlow<Set<String>> getLearnOptOut() {
        return this.learnOptOut;
    }

    public final StateFlow<Boolean> getLearnSensitive() {
        return this.learnSensitive;
    }

    public final StateFlow<LearnLevel> getLearnLevel() {
        return this.learnLevel;
    }

    public final StateFlow<Set<String>> getLearnHigh() {
        return this.learnHigh;
    }

    public final StateFlow<Boolean> getLearnDigest() {
        return this.learnDigest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean learn$lambda$6(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime._enabled.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriageConsent learn$lambda$7(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime._consent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean learn$lambda$8(ProactiveRuntime proactiveRuntime, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return BlockedApps.INSTANCE.learnEligible(pkg, proactiveRuntime.allowed.current(), proactiveRuntime._learnOptOut.getValue(), proactiveRuntime.access.invoke().getBlocked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean learn$lambda$9(ProactiveRuntime proactiveRuntime) {
        return !proactiveRuntime.access.invoke().getKnown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean learn$lambda$10(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime._learnSensitive.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean learn$lambda$11(ProactiveRuntime proactiveRuntime) {
        return proactiveRuntime._learnDigest.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String learn$lambda$12(ProactiveRuntime proactiveRuntime, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConfirmationNotifier confirmationNotifier = ConfirmationNotifier.INSTANCE;
        Context app = proactiveRuntime.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return confirmationNotifier.appLabel(app, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit learn$lambda$13(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.i(TAG, it);
        return Unit.INSTANCE;
    }

    public final StateFlow<LearnState> getLearnState() {
        return this.learnState;
    }

    public final StateFlow<List<ObservedTopic>> getLearnTopics() {
        return this.learnTopics;
    }

    public final StateFlow<Integer> getLearnTopicsBlocked() {
        return this.learnTopicsBlocked;
    }

    public final StateFlow<Set<Pair<SpanKind, Long>>> getLearnDigestRemoved() {
        return this.learnDigestRemoved;
    }

    public final StateFlow<Set<Long>> getLearnDigestRemovedDays() {
        return this.learnDigestRemovedDays;
    }

    public final StateFlow<ContactsView> getLearnContactsView() {
        return this.learnContactsView;
    }

    public final StateFlow<List<DigestNote>> getLearnDigestNotes() {
        return this.learnDigestNotes;
    }

    public final StateFlow<List<DayDigest>> getLearnDigestDays() {
        return this.learnDigestDays;
    }

    public final StateFlow<List<SpanDigest>> getLearnDigestWeeks() {
        return this.learnDigestWeeks;
    }

    public final StateFlow<List<SpanDigest>> getLearnDigestMonths() {
        return this.learnDigestMonths;
    }

    public final StateFlow<Boolean> isConnected() {
        return this.isConnected;
    }

    public final Flow<Boolean> getAccessKnown() {
        return this.accessKnown;
    }

    public final boolean accessKnownNow() {
        return this.access.invoke().getKnown();
    }

    private final boolean wanted() {
        return this.flags.proactive();
    }

    public final void start(boolean paused) {
        boolean zWanted = wanted();
        this._enabled.setValue(Boolean.valueOf(zWanted));
        if (zWanted) {
            enableComponent();
        }
        if (!zWanted || paused) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15901(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$start$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15901(Continuation<? super C15901> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new C15901(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15901) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProactiveRuntime.this.begin();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$pause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$pause$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15821(Continuation<? super C15821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new C15821(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ProactiveRuntime.this.end();
                ProactiveRuntime.this.unbind();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void pause() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15821(null), 3, null);
    }

    public static /* synthetic */ void setEnabled$default(ProactiveRuntime proactiveRuntime, boolean z, TriageTarget triageTarget, int i, Object obj) {
        if ((i & 2) != 0) {
            triageTarget = null;
        }
        proactiveRuntime.setEnabled(z, triageTarget);
    }

    public final void setEnabled(boolean on, TriageTarget target) {
        this.flags.setProactive(on);
        setConsent(TriageConsent.INSTANCE.afterSwitch(on, target, this._consent.getValue()));
        this._enabled.setValue(Boolean.valueOf(on));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15851(on, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$setEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$setEnabled$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $on;
        int label;
        final /* synthetic */ ProactiveRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15851(boolean z, ProactiveRuntime proactiveRuntime, Continuation<? super C15851> continuation) {
            super(2, continuation);
            this.$on = z;
            this.this$0 = proactiveRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15851(this.$on, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$on) {
                this.this$0.prefs.setEnabledAtMs(System.currentTimeMillis());
                this.this$0.enableComponent();
                this.this$0.begin();
            } else {
                this.this$0.end();
                this.this$0.unbind();
                this.this$0.getInbox().clear();
                this.this$0.triage.clear();
                this.this$0.learn.clear();
                this.this$0.dedup.clear();
                this.this$0.live.clear();
                this.this$0.prefs.clearDedup();
            }
            return Unit.INSTANCE;
        }
    }

    public final boolean authorized() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveRuntime proactiveRuntime = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(((NotificationManager) this.app.getSystemService(NotificationManager.class)).isNotificationListenerAccessGranted(this.component)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$grantViaHelper$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/proactive/GrantResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$grantViaHelper$2", f = "ProactiveRuntime.kt", i = {0, 1}, l = {687, 250}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GrantResult>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GrantResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            ProactiveRuntime proactiveRuntime;
            Throwable th;
            Mutex mutex2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = ProactiveRuntime.this.granting;
                    proactiveRuntime = ProactiveRuntime.this;
                    this.L$0 = mutex;
                    this.L$1 = proactiveRuntime;
                    this.label = 1;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            GrantResult grantResult = (GrantResult) obj;
                            mutex2.unlock(null);
                            return grantResult;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    proactiveRuntime = (ProactiveRuntime) this.L$1;
                    Mutex mutex3 = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                }
                this.L$0 = mutex;
                this.L$1 = null;
                this.label = 2;
                Object objGrantLocked = proactiveRuntime.grantLocked(this);
                if (objGrantLocked == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Mutex mutex4 = mutex;
                obj = objGrantLocked;
                mutex2 = mutex4;
                GrantResult grantResult2 = (GrantResult) obj;
                mutex2.unlock(null);
                return grantResult2;
            } catch (Throwable th3) {
                Mutex mutex5 = mutex;
                th = th3;
                mutex2 = mutex5;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    public final Object grantViaHelper(Continuation<? super GrantResult> continuation) {
        return BuildersKt__Builders_commonKt.async$default(this.execScope, null, null, new AnonymousClass2(null), 3, null).await(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object grantLocked(Continuation<? super GrantResult> continuation) {
        C15781 c15781;
        if (continuation instanceof C15781) {
            c15781 = (C15781) continuation;
            if ((c15781.label & Integer.MIN_VALUE) != 0) {
                c15781.label -= Integer.MIN_VALUE;
            } else {
                c15781 = new C15781(continuation);
            }
        } else {
            c15781 = new C15781(continuation);
        }
        C15781 c15782 = c15781;
        Object objRun = c15782.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15782.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRun);
            ListenerGrant listenerGrant = ListenerGrant.INSTANCE;
            String packageName = this.component.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            String className = this.component.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            String strCommand = listenerGrant.command(packageName, className);
            ListenerGrant listenerGrant2 = ListenerGrant.INSTANCE;
            ProactiveRuntime$grantLocked$r$1 proactiveRuntime$grantLocked$r$1 = new ProactiveRuntime$grantLocked$r$1(this, null);
            ProactiveRuntime$grantLocked$r$2 proactiveRuntime$grantLocked$r$2 = new ProactiveRuntime$grantLocked$r$2(this);
            ProactiveRuntime$grantLocked$r$3 proactiveRuntime$grantLocked$r$3 = new ProactiveRuntime$grantLocked$r$3(this);
            Function0<Unit> function0 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveRuntime.grantLocked$lambda$16(this.f$0);
                }
            };
            c15782.label = 1;
            objRun = listenerGrant2.run(strCommand, proactiveRuntime$grantLocked$r$1, proactiveRuntime$grantLocked$r$2, proactiveRuntime$grantLocked$r$3, function0, c15782);
            if (objRun == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRun);
        }
        GrantResult grantResult = (GrantResult) objRun;
        if (grantResult instanceof GrantResult.Refused) {
            Log.i(TAG, "helper grant refused: " + ((GrantResult.Refused) grantResult).getOutput());
        } else {
            Log.i(TAG, "helper grant: " + grantResult.getClass().getSimpleName());
        }
        return grantResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit grantLocked$lambda$16(ProactiveRuntime proactiveRuntime) {
        BuildersKt__Builders_commonKt.launch$default(proactiveRuntime.scope, null, null, new ProactiveRuntime$grantLocked$r$4$1(proactiveRuntime, null), 3, null);
        return Unit.INSTANCE;
    }

    public final TriageTarget triageTarget() {
        return this.triageHooks.getTarget().invoke();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$confirmModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$confirmModel$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15771(Continuation<? super C15771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new C15771(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProactiveRuntime.this.triage.poke();
            ProactiveRuntime.this.learn.poke();
            return Unit.INSTANCE;
        }
    }

    public final void confirmModel(TriageTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        setConsent(TriageConsent.INSTANCE.of(target));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15771(null), 3, null);
    }

    private final void setConsent(TriageConsent consent) {
        this.prefs.setConsent(consent);
        this._consent.setValue(consent);
    }

    public final boolean setAppReading(String packageName, SourceTier tier) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        boolean z = AllowEdits.INSTANCE.set(this.allowed, this.prefs, packageName, tier != null);
        if (!z && tier != null) {
            return false;
        }
        storeTier(packageName, tier == null ? SourceTier.Mid : tier);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15841(tier, this, packageName, null), 3, null);
        return z;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$setAppReading$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$setAppReading$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ SourceTier $tier;
        int label;
        final /* synthetic */ ProactiveRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15841(SourceTier sourceTier, ProactiveRuntime proactiveRuntime, String str, Continuation<? super C15841> continuation) {
            super(2, continuation);
            this.$tier = sourceTier;
            this.this$0 = proactiveRuntime;
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15841(this.$tier, this.this$0, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SourceTier sourceTier = this.$tier;
            if (sourceTier == null || sourceTier == SourceTier.Low) {
                this.this$0.learn.forgetApps(SetsKt.setOf(this.$packageName));
            } else {
                this.this$0.learn.poke();
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void setLearnSensitive$default(ProactiveRuntime proactiveRuntime, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        proactiveRuntime.setLearnSensitive(z, z2);
    }

    public final void setLearnSensitive(boolean on, boolean deleteExisting) {
        this.prefs.setLearnSensitive(on);
        this._learnSensitive.setValue(Boolean.valueOf(on));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15871(on, deleteExisting, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$setLearnSensitive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$setLearnSensitive$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $deleteExisting;
        final /* synthetic */ boolean $on;
        int label;
        final /* synthetic */ ProactiveRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15871(boolean z, boolean z2, ProactiveRuntime proactiveRuntime, Continuation<? super C15871> continuation) {
            super(2, continuation);
            this.$on = z;
            this.$deleteExisting = z2;
            this.this$0 = proactiveRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15871(this.$on, this.$deleteExisting, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$on && this.$deleteExisting) {
                LearnTopicOpsKt.deleteSensitive(this.this$0.learn);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$observedForTasks$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$observedForTasks$2", f = "ProactiveRuntime.kt", i = {}, l = {319}, m = "invokeSuspend", n = {}, s = {})
    static final class C15802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        C15802(Continuation<? super C15802> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new C15802(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C15802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$observedForTasks$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveRuntime.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$observedForTasks$2$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            int label;
            final /* synthetic */ ProactiveRuntime this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ProactiveRuntime proactiveRuntime, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = proactiveRuntime;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$observedForTasks$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ProactiveRuntime.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            /* synthetic */ class C02231 extends FunctionReferenceImpl implements Function1<String, SourceTier> {
                C02231(Object obj) {
                    super(1, obj, ProactiveRuntime.class, "learnTier", "learnTier(Ljava/lang/String;)Lcom/wangzan101/mika/core/proactive/SourceTier;", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final SourceTier invoke(String p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return ((ProactiveRuntime) this.receiver).learnTier(p0);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return LearnJournalOpsKt.observed(this.this$0.learn, (LearnLevel) this.this$0._learnLevel.getValue(), new C02231(this.this$0));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt__Builders_commonKt.async$default(ProactiveRuntime.this.scope, null, null, new AnonymousClass1(ProactiveRuntime.this, null), 3, null).await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final Object observedForTasks(Continuation<? super String> continuation) {
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        if (companion.get(app).proactive()) {
            return TimeoutKt.withTimeoutOrNull(2000L, new C15802(null), continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    public final NoticeSource noticeSource() {
        boolean z;
        Companion companion = INSTANCE;
        if (this._enabled.getValue().booleanValue()) {
            FeatureFlags.Companion companion2 = FeatureFlags.INSTANCE;
            Context app = this.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            if (companion2.get(app).proactive()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (companion.tasksMayReadNotices$app_release(z, this._learnDigest.getValue().booleanValue(), this._learnLevel.getValue())) {
            return new NoticeSource() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime.noticeSource.1
                @Override // com.wangzan101.mika.core.proactive.NoticeSource
                public long now() {
                    return NoticeSource.DefaultImpls.now(this);
                }

                @Override // com.wangzan101.mika.core.proactive.NoticeSource
                public ZoneId getZone() {
                    ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                    Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
                    return zoneIdSystemDefault;
                }

                @Override // com.wangzan101.mika.core.proactive.NoticeSource
                public String appLabel(String packageName) {
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    ConfirmationNotifier confirmationNotifier = ConfirmationNotifier.INSTANCE;
                    Context context = ProactiveRuntime.this.app;
                    Intrinsics.checkNotNullExpressionValue(context, "access$getApp$p(...)");
                    return confirmationNotifier.appLabel(context, packageName);
                }

                @Override // com.wangzan101.mika.core.proactive.NoticeSource
                public Object read(long j, long j2, Continuation<? super NoticeView> continuation) {
                    return TimeoutKt.withTimeoutOrNull(5000L, new ProactiveRuntime$noticeSource$1$read$2(ProactiveRuntime.this, j, j2, null), continuation);
                }

                @Override // com.wangzan101.mika.core.proactive.NoticeSource
                public Object digests(DigestLevel digestLevel, Continuation<? super DigestsView> continuation) {
                    return TimeoutKt.withTimeoutOrNull(5000L, new ProactiveRuntime$noticeSource$1$digests$2(ProactiveRuntime.this, digestLevel, null), continuation);
                }
            };
        }
        return null;
    }

    public final void setLearnLevel(LearnLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.prefs.setLearnLevel(level.getWire());
        this._learnLevel.setValue(level);
    }

    public final SourceTier learnTier(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (this._learnOptOut.getValue().contains(packageName)) {
            return SourceTier.Low;
        }
        return this._learnHigh.getValue().contains(packageName) ? SourceTier.High : SourceTier.Mid;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$setLearnTier$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$setLearnTier$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ SourceTier $tier;
        int label;
        final /* synthetic */ ProactiveRuntime this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15881(SourceTier sourceTier, ProactiveRuntime proactiveRuntime, String str, Continuation<? super C15881> continuation) {
            super(2, continuation);
            this.$tier = sourceTier;
            this.this$0 = proactiveRuntime;
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15881(this.$tier, this.this$0, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$tier == SourceTier.Low) {
                this.this$0.learn.forgetApps(SetsKt.setOf(this.$packageName));
            } else {
                this.this$0.learn.poke();
            }
            return Unit.INSTANCE;
        }
    }

    public final void setLearnTier(String packageName, SourceTier tier) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(tier, "tier");
        storeTier(packageName, tier);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15881(tier, this, packageName, null), 3, null);
    }

    private final void storeTier(String packageName, SourceTier tier) {
        Set<String> setPlus = tier == SourceTier.High ? SetsKt.plus(this._learnHigh.getValue(), packageName) : SetsKt.minus(this._learnHigh.getValue(), packageName);
        this.prefs.setLearnHigh(setPlus);
        this._learnHigh.setValue(setPlus);
        Set<String> setPlus2 = tier == SourceTier.Low ? SetsKt.plus(this._learnOptOut.getValue(), packageName) : SetsKt.minus(this._learnOptOut.getValue(), packageName);
        this.prefs.setLearnOptOut(setPlus2);
        this._learnOptOut.setValue(setPlus2);
    }

    public final void setLearnDigest(boolean on) {
        this.prefs.setLearnDigest(on);
        this._learnDigest.setValue(Boolean.valueOf(on));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15861(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$setLearnDigest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$setLearnDigest$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15861(Continuation<? super C15861> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new C15861(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProactiveRuntime.this.learn.poke();
            return Unit.INSTANCE;
        }
    }

    public final void onLearn$app_release(Function1<? super LearnRunner, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ProactiveRuntime$onLearn$1(block, this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object learnRaw$app_release(DigestNote digestNote, Continuation<? super RawNotices> continuation) {
        ProactiveRuntime$learnRaw$1 proactiveRuntime$learnRaw$1;
        if (continuation instanceof ProactiveRuntime$learnRaw$1) {
            proactiveRuntime$learnRaw$1 = (ProactiveRuntime$learnRaw$1) continuation;
            if ((proactiveRuntime$learnRaw$1.label & Integer.MIN_VALUE) != 0) {
                proactiveRuntime$learnRaw$1.label -= Integer.MIN_VALUE;
            } else {
                proactiveRuntime$learnRaw$1 = new ProactiveRuntime$learnRaw$1(this, continuation);
            }
        } else {
            proactiveRuntime$learnRaw$1 = new ProactiveRuntime$learnRaw$1(this, continuation);
        }
        Object objWithTimeoutOrNull = proactiveRuntime$learnRaw$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = proactiveRuntime$learnRaw$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            ProactiveRuntime$learnRaw$2 proactiveRuntime$learnRaw$2 = new ProactiveRuntime$learnRaw$2(this, digestNote, null);
            proactiveRuntime$learnRaw$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, proactiveRuntime$learnRaw$2, proactiveRuntime$learnRaw$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        RawNotices rawNotices = (RawNotices) objWithTimeoutOrNull;
        return rawNotices == null ? RawNotices.Unavailable.INSTANCE : rawNotices;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$retryTriage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$retryTriage$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15831(Continuation<? super C15831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new C15831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProactiveRuntime.this.triage.retryFailed();
            return Unit.INSTANCE;
        }
    }

    public final void retryTriage() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15831(null), 3, null);
    }

    public final void setTriageBudget(long limit) {
        this.flags.setProactiveDailyTokenBudget(Long.valueOf(limit));
        this._triageLimit.setValue(Long.valueOf(this.flags.proactiveDailyTokenBudget()));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15891(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$setTriageBudget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$setTriageBudget$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15891(Continuation<? super C15891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new C15891(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProactiveRuntime.this.triage.budgetChanged();
            ProactiveRuntime.this.learn.budgetChanged();
            return Unit.INSTANCE;
        }
    }

    public final Pair<Long, Long> triageUsage() {
        return TuplesKt.to(this.triageHooks.getTokensToday().invoke(), this.triageHooks.getCallsToday().invoke());
    }

    public final StateFlow<Long> usageVersion() {
        return this.triageHooks.getUsageVersion().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String triageLanguage() {
        Object objM9749constructorimpl;
        Locale localeForLanguageTag;
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveRuntime proactiveRuntime = this;
            AppLanguage.Companion companion2 = AppLanguage.INSTANCE;
            Context app = this.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            objM9749constructorimpl = Result.m9749constructorimpl(companion2.current(app).getTag());
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null || (localeForLanguageTag = Locale.forLanguageTag(str)) == null) {
            localeForLanguageTag = this.app.getResources().getConfiguration().getLocales().get(0);
        }
        Intrinsics.checkNotNull(localeForLanguageTag);
        return AppAccessScreenKt.classifierLanguage(localeForLanguageTag);
    }

    public final Job onConnected$app_release(NoticeListenerService s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ProactiveRuntime$onConnected$1(this, s, null), 3, null);
    }

    public final Job onDisconnected$app_release(NoticeListenerService s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ProactiveRuntime$onDisconnected$1(this, s, null), 3, null);
    }

    public final Job onPosted$app_release(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ProactiveRuntime$onPosted$1(this, sbn, null), 3, null);
    }

    public final Job onSeen$app_release(String key, int reason) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ProactiveRuntime$onSeen$1(this, key, reason, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void begin() {
        if (this.watching != null) {
            return;
        }
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$begin$r$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, null, null, new ProactiveRuntime$begin$r$1$onReceive$1(this.this$0, null), 3, null);
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (Build.VERSION.SDK_INT >= 33) {
            this.app.registerReceiver(broadcastReceiver, intentFilter, 4);
        } else {
            this.app.registerReceiver(broadcastReceiver, intentFilter);
        }
        this.receiver = broadcastReceiver;
        this.lock.start();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = this.lock.getLocked().getValue().booleanValue();
        run(this.policy.start(booleanRef.element, this.connected.getValue().booleanValue()));
        this.watching = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15761(booleanRef, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$begin$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $handled;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15761(Ref.BooleanRef booleanRef, Continuation<? super C15761> continuation) {
            super(2, continuation);
            this.$handled = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15761 c15761 = ProactiveRuntime.this.new C15761(this.$handled, continuation);
            c15761.L$0 = obj;
            return c15761;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C02171(ProactiveRuntime.this, this.$handled, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(ProactiveRuntime.this, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(ProactiveRuntime.this, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass4(ProactiveRuntime.this, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass5(ProactiveRuntime.this, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ProactiveRuntime.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$1", f = "ProactiveRuntime.kt", i = {}, l = {473}, m = "invokeSuspend", n = {}, s = {})
        static final class C02171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.BooleanRef $handled;
            int label;
            final /* synthetic */ ProactiveRuntime this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02171(ProactiveRuntime proactiveRuntime, Ref.BooleanRef booleanRef, Continuation<? super C02171> continuation) {
                super(2, continuation);
                this.this$0 = proactiveRuntime;
                this.$handled = booleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02171(this.this$0, this.$handled, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Boolean> locked = this.this$0.lock.getLocked();
                    final Ref.BooleanRef booleanRef = this.$handled;
                    final ProactiveRuntime proactiveRuntime = this.this$0;
                    this.label = 1;
                    if (locked.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime.begin.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            if (z == booleanRef.element) {
                                return Unit.INSTANCE;
                            }
                            booleanRef.element = z;
                            ProactiveRuntime proactiveRuntime2 = proactiveRuntime;
                            proactiveRuntime2.run(z ? proactiveRuntime2.policy.locked(System.currentTimeMillis(), ((Boolean) proactiveRuntime.connected.getValue()).booleanValue()) : proactiveRuntime2.policy.unlocked(((Boolean) proactiveRuntime.connected.getValue()).booleanValue()));
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveRuntime.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$2", f = "ProactiveRuntime.kt", i = {}, l = {480}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProactiveRuntime this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ProactiveRuntime proactiveRuntime, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = proactiveRuntime;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ProactiveRuntime.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final class C02191<T> implements FlowCollector {
                final /* synthetic */ ProactiveRuntime this$0;

                C02191(ProactiveRuntime proactiveRuntime) {
                    this.this$0 = proactiveRuntime;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return emit((Set<String>) obj, (Continuation<? super Unit>) continuation);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final boolean emit$lambda$0(Set set, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return set.contains(it);
                }

                public final Object emit(final Set<String> set, Continuation<? super Unit> continuation) {
                    this.this$0.getInbox().removePackages(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$2$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ProactiveRuntime.C15761.AnonymousClass2.C02191.emit$lambda$0(set, (String) obj));
                        }
                    });
                    this.this$0.triage.dropApps(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$2$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ProactiveRuntime.C15761.AnonymousClass2.C02191.emit$lambda$1(set, (String) obj));
                        }
                    });
                    this.this$0.learn.poke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final boolean emit$lambda$1(Set set, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return set.contains(it);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.getAllowed().getState().collect(new C02191(this.this$0), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveRuntime.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$3", f = "ProactiveRuntime.kt", i = {}, l = {489}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProactiveRuntime this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(ProactiveRuntime proactiveRuntime, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = proactiveRuntime;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.this$0.accessChanges;
                    final ProactiveRuntime proactiveRuntime = this.this$0;
                    this.label = 1;
                    if (flow.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime.begin.1.3.1
                        public final Object emit(AppGate appGate, Continuation<? super Unit> continuation) {
                            BlockedApps.INSTANCE.accessChanged(appGate, proactiveRuntime.getInbox(), proactiveRuntime.triage, proactiveRuntime.learn);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((AppGate) obj2, (Continuation<? super Unit>) continuation);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveRuntime.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$4", f = "ProactiveRuntime.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProactiveRuntime this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(ProactiveRuntime proactiveRuntime, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = proactiveRuntime;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TriageRunner triageRunner = this.this$0.triage;
                    StateFlow<Boolean> locked = this.this$0.lock.getLocked();
                    final ProactiveRuntime proactiveRuntime = this.this$0;
                    this.label = 1;
                    if (triageRunner.watch(locked, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(ProactiveRuntime.access$readLocked(proactiveRuntime));
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: ProactiveRuntime.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$5", f = "ProactiveRuntime.kt", i = {}, l = {492}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ProactiveRuntime this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(ProactiveRuntime proactiveRuntime, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = proactiveRuntime;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LearnRunner learnRunner = this.this$0.learn;
                    StateFlow<Boolean> locked = this.this$0.lock.getLocked();
                    final ProactiveRuntime proactiveRuntime = this.this$0;
                    this.label = 1;
                    if (learnRunner.watch(locked, new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$begin$1$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(ProactiveRuntime.access$readLocked(proactiveRuntime));
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void end() {
        Object objM9749constructorimpl;
        Job job = this.watching;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.watching = null;
        this.lock.stop();
        BroadcastReceiver broadcastReceiver = this.receiver;
        if (broadcastReceiver != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ProactiveRuntime proactiveRuntime = this;
                this.app.unregisterReceiver(broadcastReceiver);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        this.receiver = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readLocked() {
        this.lock.refresh();
        return this.lock.getLocked().getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void run(List<? extends ProactiveLockPolicy.Action> actions) {
        Object objM9749constructorimpl;
        for (ProactiveLockPolicy.Action action : actions) {
            if (action instanceof ProactiveLockPolicy.Action.PersistLockedAt) {
                this.prefs.setLastLockedAtMs(((ProactiveLockPolicy.Action.PersistLockedAt) action).getAtMs());
            } else if (Intrinsics.areEqual(action, ProactiveLockPolicy.Action.Unbind.INSTANCE)) {
                unbind();
            } else if (Intrinsics.areEqual(action, ProactiveLockPolicy.Action.Rebind.INSTANCE)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ProactiveRuntime proactiveRuntime = this;
                    NotificationListenerService.requestRebind(this.component);
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.i(TAG, "rebind refused: " + thM9752exceptionOrNullimpl.getClass().getSimpleName());
                }
                Result.m9748boximpl(objM9749constructorimpl);
            } else {
                if (!Intrinsics.areEqual(action, ProactiveLockPolicy.Action.CatchUp.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                catchUp();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unbind() {
        NoticeListenerService noticeListenerService = this.service;
        if (noticeListenerService != null && noticeListenerService.unbindQuietly()) {
            this.service = null;
            this.connected.setValue(false);
        }
    }

    private final void catchUp() {
        NoticeListenerService noticeListenerService = this.service;
        if (noticeListenerService == null) {
            return;
        }
        StatusBarNotification[] statusBarNotificationArrActiveOrNull = noticeListenerService.activeOrNull();
        if (statusBarNotificationArrActiveOrNull == null) {
            Unit unit = Unit.INSTANCE;
            Log.i(TAG, "catch-up read failed, still owed");
            return;
        }
        try {
            NoticeInbox noticeInbox = this.inbox;
            HashSet hashSet = new HashSet();
            for (StatusBarNotification statusBarNotification : statusBarNotificationArrActiveOrNull) {
                String key = statusBarNotification.getKey();
                if (key != null) {
                    hashSet.add(key);
                }
            }
            int iRetainKeys = noticeInbox.retainKeys(hashSet);
            if (iRetainKeys > 0) {
                Log.i(TAG, "catch-up dropped " + iRetainKeys + " records no longer in the shade");
            }
            ArrayList arrayList = new ArrayList();
            for (StatusBarNotification statusBarNotification2 : statusBarNotificationArrActiveOrNull) {
                NoticeRecord noticeRecordGatedRecord = gatedRecord(statusBarNotification2);
                if (noticeRecordGatedRecord != null) {
                    arrayList.add(noticeRecordGatedRecord);
                }
            }
            Iterator<T> it = CatchUp.INSTANCE.select(arrayList, this.prefs.getEnabledAtMs(), this.policy.getLockedAtMs() - 5000).iterator();
            while (it.hasNext()) {
                admit((NoticeRecord) it.next());
            }
        } finally {
            this.policy.caughtUp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ingest(StatusBarNotification sbn) {
        boolean catchUpOwed;
        try {
            NoticeRecord noticeRecordGatedRecord = gatedRecord(sbn);
            if (noticeRecordGatedRecord == null) {
                if (catchUpOwed) {
                    return;
                } else {
                    return;
                }
            }
            if (noticeRecordGatedRecord.getPostedAtMs() > this.prefs.getEnabledAtMs()) {
                admit(noticeRecordGatedRecord);
            }
        } finally {
            if (this.policy.getCatchUpOwed()) {
                run(this.policy.retry(false, this.connected.getValue().booleanValue()));
            }
        }
    }

    private final NoticeRecord gatedRecord(StatusBarNotification sbn) {
        RawNotice rawNotice;
        Integer numImportanceOf;
        String packageName = sbn.getPackageName();
        if (packageName == null || !BlockedApps.INSTANCE.readable(packageName, this.allowed.current(), this.access.invoke()) || (rawNotice = NoticeMapper.INSTANCE.read(sbn)) == null) {
            return null;
        }
        NoticeListenerService noticeListenerService = this.service;
        if (noticeListenerService != null) {
            String key = sbn.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            numImportanceOf = noticeListenerService.importanceOf(key);
        } else {
            numImportanceOf = null;
        }
        RawNotice rawNoticeCopy = rawNotice.copy((16383 & 1) != 0 ? rawNotice.key : null, (16383 & 2) != 0 ? rawNotice.packageName : null, (16383 & 4) != 0 ? rawNotice.postTime : 0L, (16383 & 8) != 0 ? rawNotice.title : null, (16383 & 16) != 0 ? rawNotice.bigText : null, (16383 & 32) != 0 ? rawNotice.text : null, (16383 & 64) != 0 ? rawNotice.messages : null, (16383 & 128) != 0 ? rawNotice.messagingStyle : false, (16383 & 256) != 0 ? rawNotice.flags : 0, (16383 & 512) != 0 ? rawNotice.ongoing : false, (16383 & 1024) != 0 ? rawNotice.clearable : false, (16383 & 2048) != 0 ? rawNotice.category : null, (16383 & 4096) != 0 ? rawNotice.conversationTitle : null, (16383 & 8192) != 0 ? rawNotice.groupConversation : null, (16383 & 16384) != 0 ? rawNotice.importance : numImportanceOf);
        if (rawNoticeCopy != null) {
            return rawNoticeCopy.toRecord();
        }
        return null;
    }

    private final void admit(NoticeRecord raw) {
        this.inbox.noteReceived();
        NoticeRecord noticeRecordApply = NoticeShapes.INSTANCE.apply(NoticeFilter.INSTANCE.sanitize(raw));
        if (BlockedApps.INSTANCE.admits(noticeRecordApply, this.allowed.current(), this.access.invoke())) {
            int i = WhenMappings.$EnumSwitchMapping$0[this.live.observe(noticeRecordApply).ordinal()];
            if (i == 1) {
                NoticeDedup.Admitted admittedAdmit = this.dedup.admit(noticeRecordApply);
                if (admittedAdmit == null) {
                    return;
                }
                this.prefs.setDedup(this.dedup.encode());
                this.inbox.add(noticeRecordApply);
                this.learn.capture(noticeRecordApply, admittedAdmit.getNewMessages());
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Log.i(TAG, "status display, not taken: " + noticeRecordApply.getPackageName() + " silent=" + noticeRecordApply.getSilent());
                this.hintBoard.withdraw(noticeRecordApply.getKey());
                this.inbox.remove(noticeRecordApply.getKey());
                this.learn.dropLive(noticeRecordApply.getKey(), noticeRecordApply.getPackageName(), noticeRecordApply.getPostedAtMs() - 60000);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableComponent() {
        Object objM9749constructorimpl;
        PackageManager packageManager = this.app.getPackageManager();
        try {
            Result.Companion companion = Result.INSTANCE;
            ProactiveRuntime proactiveRuntime = this;
            if (packageManager.getComponentEnabledSetting(this.component) != 1) {
                packageManager.setComponentEnabledSetting(this.component, 1, 1);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(TAG, "cannot enable the notification listener", thM9752exceptionOrNullimpl);
        }
    }

    public final StateFlow<NoticeHints.State> getHints() {
        return this.hints;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openHintTalk(Continuation<? super String> continuation) throws Throwable {
        C15811 c15811;
        if (continuation instanceof C15811) {
            c15811 = (C15811) continuation;
            if ((c15811.label & Integer.MIN_VALUE) != 0) {
                c15811.label -= Integer.MIN_VALUE;
            } else {
                c15811 = new C15811(continuation);
            }
        } else {
            c15811 = new C15811(continuation);
        }
        C15811 c15812 = c15811;
        Object objOpen = c15812.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15812.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objOpen);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                NoticeTalks noticeTalks = this.talks;
                NoticeHints noticeHints = this.hintBoard;
                Function1<? super List<NoticeHint>, NoticeTalks.Draft> function1 = new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProactiveRuntime.openHintTalk$lambda$31(this.f$0, jCurrentTimeMillis, (List) obj);
                    }
                };
                c15812.label = 1;
                objOpen = noticeTalks.open(noticeHints, jCurrentTimeMillis, function1, c15812);
                if (objOpen == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objOpen);
            }
            return (String) objOpen;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w(TAG, "could not open the notice talk: " + e2.getClass().getSimpleName());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NoticeTalks.Draft openHintTalk$lambda$31(ProactiveRuntime proactiveRuntime, long j, List fresh) {
        Intrinsics.checkNotNullParameter(fresh, "fresh");
        NoticeTalk noticeTalk = NoticeTalk.INSTANCE;
        List list = fresh;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(proactiveRuntime.talkItem((NoticeHint) it.next(), j));
        }
        NoticeTalk.Composed composedCompose = noticeTalk.compose(arrayList, proactiveRuntime.talkCopy());
        if (composedCompose != null) {
            return new NoticeTalks.Draft(composedCompose.getText(), UiTextKt.tr(R.string.notice_talk_title, DateUtils.formatDateTime(proactiveRuntime.app, j, 24)), composedCompose.getShown());
        }
        return null;
    }

    private final NoticeTalk.Item talkItem(NoticeHint h, long now) {
        ConfirmationNotifier confirmationNotifier = ConfirmationNotifier.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new NoticeTalk.Item(confirmationNotifier.appLabel(app, h.getPackageName()), DateUtils.formatSameDayTime(h.getPostedAtMs(), now, 3, 3).toString(), h.getTitle(), h.getText(), h.getReason());
    }

    private final NoticeTalk.Copy talkCopy() {
        return new NoticeTalk.Copy(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveRuntime.talkCopy$lambda$32(((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveRuntime.talkCopy$lambda$33((String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveRuntime.talkCopy$lambda$34(((Integer) obj).intValue());
            }
        }, UiTextKt.tr(R.string.notice_talk_outro, new Object[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String talkCopy$lambda$32(int i) {
        return UiTextKt.tr(R.string.notice_talk_intro, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String talkCopy$lambda$33(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return UiTextKt.tr(R.string.notice_hint_reason, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String talkCopy$lambda$34(int i) {
        return UiTextKt.tr(R.string.notice_talk_more, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$1", f = "ProactiveRuntime.kt", i = {}, l = {656}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProactiveRuntime.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveRuntime$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ProactiveRuntime.kt */
        @Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00070\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "", "", "Lcom/wangzan101/mika/core/proactive/TriageMark;", "", "box", "Lcom/wangzan101/mika/core/proactive/NoticeInbox$Snapshot;", "t", "Lcom/wangzan101/mika/proactive/TriageState;", "on"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$1$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02161 extends SuspendLambda implements Function4<NoticeInbox.Snapshot, TriageState, Boolean, Continuation<? super Triple<? extends List<? extends NoticeRecord>, ? extends Map<String, ? extends TriageMark>, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ boolean Z$0;
            int label;

            C02161(Continuation<? super C02161> continuation) {
                super(4, continuation);
            }

            public final Object invoke(NoticeInbox.Snapshot snapshot, TriageState triageState, boolean z, Continuation<? super Triple<? extends List<NoticeRecord>, ? extends Map<String, ? extends TriageMark>, Boolean>> continuation) {
                C02161 c02161 = new C02161(continuation);
                c02161.L$0 = snapshot;
                c02161.L$1 = triageState;
                c02161.Z$0 = z;
                return c02161.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(NoticeInbox.Snapshot snapshot, TriageState triageState, Boolean bool, Continuation<? super Triple<? extends List<? extends NoticeRecord>, ? extends Map<String, ? extends TriageMark>, ? extends Boolean>> continuation) {
                return invoke(snapshot, triageState, bool.booleanValue(), (Continuation<? super Triple<? extends List<NoticeRecord>, ? extends Map<String, ? extends TriageMark>, Boolean>>) continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Triple(((NoticeInbox.Snapshot) this.L$0).getRecords(), ((TriageState) this.L$1).getMarks(), Boxing.boxBoolean(this.Z$0));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(ProactiveRuntime.this.getInbox().getState(), ProactiveRuntime.this.triage.getState(), ProactiveRuntime.this._enabled, new C02161(null));
                final ProactiveRuntime proactiveRuntime = ProactiveRuntime.this;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.wangzan101.mika.proactive.ProactiveRuntime.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Triple<? extends List<NoticeRecord>, ? extends Map<String, ? extends TriageMark>, Boolean>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Triple<? extends List<NoticeRecord>, ? extends Map<String, ? extends TriageMark>, Boolean> triple, Continuation<? super Unit> continuation) {
                        proactiveRuntime.hintBoard.sync(triple.component1(), triple.component2(), triple.component3().booleanValue());
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: ProactiveRuntime.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ@\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveRuntime$Companion;", "", "<init>", "()V", "OBSERVED_WAIT_MS", "", "NOTICES_WAIT_MS", "tasksMayReadNotices", "", ProactivePrefs.FILE, "digest", "level", "Lcom/wangzan101/mika/core/proactive/LearnLevel;", "tasksMayReadNotices$app_release", "TAG", "", "CATCH_UP_SLACK_MS", "create", "Lcom/wangzan101/mika/proactive/ProactiveRuntime;", "context", "Landroid/content/Context;", "access", "Lkotlin/Function0;", "Lcom/wangzan101/mika/proactive/AppGate;", "accessChanges", "Lkotlinx/coroutines/flow/Flow;", "triage", "Lcom/wangzan101/mika/proactive/TriageHooks;", "shellRunner", "Lcom/wangzan101/mika/core/device/shell/ShellCommandRunner;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean tasksMayReadNotices$app_release(boolean proactive, boolean digest, LearnLevel level) {
            Intrinsics.checkNotNullParameter(level, "level");
            return proactive && digest && !level.getIntoTasks().isEmpty();
        }

        public final ProactiveRuntime create(Context context, Function0<AppGate> access, Flow<AppGate> accessChanges, TriageHooks triage, Function0<? extends ShellCommandRunner> shellRunner) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(access, "access");
            Intrinsics.checkNotNullParameter(accessChanges, "accessChanges");
            Intrinsics.checkNotNullParameter(triage, "triage");
            Intrinsics.checkNotNullParameter(shellRunner, "shellRunner");
            return new ProactiveRuntime(context, FeatureFlags.INSTANCE.get(context), new NoticeAllowStore(new File(context.getApplicationContext().getFilesDir(), "proactive-allow.json")), access, accessChanges, shellRunner, triage);
        }
    }
}
