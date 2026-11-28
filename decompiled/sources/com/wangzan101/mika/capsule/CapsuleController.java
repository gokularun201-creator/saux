package com.wangzan101.mika.capsule;

import android.animation.ValueAnimator;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.Toast;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.MikaQuit;
import com.wangzan101.mika.cap.phone.a11y.OverlayDrag;
import com.wangzan101.mika.cap.phone.a11y.OverlayHold;
import com.wangzan101.mika.cap.phone.a11y.OverlayPlacement;
import com.wangzan101.mika.cap.phone.a11y.OverlayWindow;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.cap.web.PageKeeper;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.chat.ui.Exchange;
import com.wangzan101.mika.chat.ui.ExchangeStatus;
import com.wangzan101.mika.chat.ui.FollowUpMode;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.proactive.NoticeHintList;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.takeover.TakeoverQueue;
import com.wangzan101.mika.task.DeviceStateWatcher;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.task.TaskCenterState;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.MainActivity;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.voice.VoiceSource;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ú\u00022\u00020\u0001:\b÷\u0002ø\u0002ù\u0002ú\u0002B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0000¢\u0006\u0003\b\u0085\u0001J\b\u0010Ö\u0002\u001a\u00030\u0084\u0001J\b\u0010×\u0002\u001a\u00030\u0084\u0001J\b\u0010Ø\u0002\u001a\u00030\u0084\u0001J\u001d\u0010Ù\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Û\u00020C0Ú\u0002H\u0000¢\u0006\u0003\bÜ\u0002J3\u0010Ý\u0002\u001a\u0002012\b\u0010Þ\u0002\u001a\u00030ß\u00022\b\u0010à\u0002\u001a\u00030á\u00022\u000e\u0010â\u0002\u001a\t\u0012\u0005\u0012\u00030ã\u00020CH\u0000¢\u0006\u0003\bä\u0002J\b\u0010å\u0002\u001a\u00030\u0084\u0001J\u0018\u0010ô\u0002\u001a\u00020k2\u0007\u0010õ\u0002\u001a\u00020kH\u0000¢\u0006\u0003\bö\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001b\u0010$\u001a\u00020%8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'R0\u0010*\u001a\u001e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,`-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R0\u00100\u001a\u001e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u0002010+j\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u000201`-X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R/\u00105\u001a\u0004\u0018\u0001042\b\u00103\u001a\u0004\u0018\u0001048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b6\u00107\"\u0004\b8\u00109R/\u0010=\u001a\u0004\u0018\u00010<2\b\u00103\u001a\u0004\u0018\u00010<8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010;\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR7\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C2\f\u00103\u001a\b\u0012\u0004\u0012\u00020D0C8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010;\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR/\u0010L\u001a\u0004\u0018\u00010K2\b\u00103\u001a\u0004\u0018\u00010K8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010;\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR+\u0010S\u001a\u00020R2\u0006\u00103\u001a\u00020R8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010;\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010Z\u001a\u00020Y2\u0006\u00103\u001a\u00020Y8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010;\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R+\u0010`\u001a\u00020R2\u0006\u00103\u001a\u00020R8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010;\u001a\u0004\ba\u0010U\"\u0004\bb\u0010WR+\u0010e\u001a\u00020d2\u0006\u00103\u001a\u00020d8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010;\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR+\u0010l\u001a\u00020k2\u0006\u00103\u001a\u00020k8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010vR\u001c\u0010w\u001a\u0004\u0018\u00010xX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001f\u0010}\u001a\u0004\u0018\u00010~X\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010\u0086\u0001\u001a\u00020RX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010U\"\u0005\b\u0088\u0001\u0010WR!\u0010\u0089\u0001\u001a\u0004\u0018\u00010,X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\"\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R/\u0010\u0094\u0001\u001a\u00020R2\u0006\u00103\u001a\u00020R8@@@X\u0080\u008e\u0002¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010;\u001a\u0005\b\u0095\u0001\u0010U\"\u0005\b\u0096\u0001\u0010WR\u0018\u0010\u0098\u0001\u001a\u00030\u0099\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R)\u0010\u009c\u0001\u001a\f\u0012\u0005\u0012\u00030\u008f\u0001\u0018\u00010\u009d\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R7\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00012\t\u00103\u001a\u0005\u0018\u00010¢\u00018@@@X\u0080\u008e\u0002¢\u0006\u0017\n\u0005\b¨\u0001\u0010;\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R!\u0010©\u0001\u001a\u0004\u0018\u00010~X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bª\u0001\u0010\u0080\u0001\"\u0006\b«\u0001\u0010\u0082\u0001R\u001d\u0010¬\u0001\u001a\u00020kX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010n\"\u0005\b®\u0001\u0010pR7\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00012\t\u00103\u001a\u0005\u0018\u00010¯\u00018@@@X\u0080\u008e\u0002¢\u0006\u0017\n\u0005\bµ\u0001\u0010;\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R!\u0010¶\u0001\u001a\u0004\u0018\u00010,X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b·\u0001\u0010\u008b\u0001\"\u0006\b¸\u0001\u0010\u008d\u0001R&\u0010¹\u0001\u001a\u000b\u0012\u0005\u0012\u00030º\u0001\u0018\u00010CX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b»\u0001\u0010G\"\u0005\b¼\u0001\u0010IR!\u0010½\u0001\u001a\u0004\u0018\u00010,X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¾\u0001\u0010\u008b\u0001\"\u0006\b¿\u0001\u0010\u008d\u0001R\u001d\u0010À\u0001\u001a\u00020kX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÁ\u0001\u0010n\"\u0005\bÂ\u0001\u0010pR!\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R!\u0010È\u0001\u001a\u0004\u0018\u00010~X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÉ\u0001\u0010\u0080\u0001\"\u0006\bÊ\u0001\u0010\u0082\u0001R>\u0010Ë\u0001\u001a*\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0C0+j\u0014\u0012\u0004\u0012\u00020,\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0C`-X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\bÌ\u0001\u0010/R \u0010Í\u0001\u001a\u00030Î\u00018@X\u0080\u0084\u0002¢\u0006\u000f\n\u0005\bÑ\u0001\u0010)\u001a\u0006\bÏ\u0001\u0010Ð\u0001R/\u0010Ò\u0001\u001a\u00020k2\u0006\u00103\u001a\u00020k8@@@X\u0080\u008e\u0002¢\u0006\u0015\n\u0005\bÕ\u0001\u0010r\u001a\u0005\bÓ\u0001\u0010n\"\u0005\bÔ\u0001\u0010pR \u0010Ö\u0001\u001a\u00030×\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R\"\u0010Ü\u0001\u001a\u0005\u0018\u00010Ý\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÞ\u0001\u0010ß\u0001\"\u0006\bà\u0001\u0010á\u0001R$\u0010â\u0001\u001a\u0004\u0018\u00010kX\u0080\u000e¢\u0006\u0015\n\u0003\u0010ç\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R$\u0010è\u0001\u001a\u0004\u0018\u00010kX\u0080\u000e¢\u0006\u0015\n\u0003\u0010ç\u0001\u001a\u0006\bé\u0001\u0010ä\u0001\"\u0006\bê\u0001\u0010æ\u0001R!\u0010ë\u0001\u001a\u0004\u0018\u00010~X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bì\u0001\u0010\u0080\u0001\"\u0006\bí\u0001\u0010\u0082\u0001R3\u0010î\u0001\u001a\u00030×\u00012\u0007\u00103\u001a\u00030×\u00018@@@X\u0080\u008e\u0002¢\u0006\u0017\n\u0005\bñ\u0001\u0010;\u001a\u0006\bï\u0001\u0010Ù\u0001\"\u0006\bð\u0001\u0010Û\u0001R \u0010ò\u0001\u001a\u00030ó\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R!\u0010ø\u0001\u001a\u0004\u0018\u00010\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bù\u0001\u0010Å\u0001\"\u0006\bú\u0001\u0010Ç\u0001R!\u0010û\u0001\u001a\u0004\u0018\u00010~X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bü\u0001\u0010\u0080\u0001\"\u0006\bý\u0001\u0010\u0082\u0001R\u001d\u0010þ\u0001\u001a\u00020RX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÿ\u0001\u0010U\"\u0005\b\u0080\u0002\u0010WR/\u0010\u0081\u0002\u001a\u00020R2\u0006\u00103\u001a\u00020R8@@@X\u0080\u008e\u0002¢\u0006\u0015\n\u0005\b\u0084\u0002\u0010;\u001a\u0005\b\u0082\u0002\u0010U\"\u0005\b\u0083\u0002\u0010WR/\u0010\u0085\u0002\u001a\u00020R2\u0006\u00103\u001a\u00020R8@@@X\u0080\u008e\u0002¢\u0006\u0015\n\u0005\b\u0088\u0002\u0010;\u001a\u0005\b\u0086\u0002\u0010U\"\u0005\b\u0087\u0002\u0010WR\u001d\u0010\u0089\u0002\u001a\u00020kX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0002\u0010n\"\u0005\b\u008b\u0002\u0010pR/\u0010\u008c\u0002\u001a\u00020k2\u0006\u00103\u001a\u00020k8@@@X\u0080\u008e\u0002¢\u0006\u0015\n\u0005\b\u008f\u0002\u0010r\u001a\u0005\b\u008d\u0002\u0010n\"\u0005\b\u008e\u0002\u0010pR!\u0010\u0090\u0002\u001a\u0004\u0018\u00010,X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0091\u0002\u0010\u008b\u0001\"\u0006\b\u0092\u0002\u0010\u008d\u0001R!\u0010\u0093\u0002\u001a\u0004\u0018\u00010~X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0002\u0010\u0080\u0001\"\u0006\b\u0095\u0002\u0010\u0082\u0001R \u0010\u0096\u0002\u001a\u00030×\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0097\u0002\u0010Ù\u0001\"\u0006\b\u0098\u0002\u0010Û\u0001R\u001d\u0010\u0099\u0002\u001a\u00020RX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0002\u0010U\"\u0005\b\u009b\u0002\u0010WR\u001d\u0010\u009c\u0002\u001a\u00020kX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0002\u0010n\"\u0005\b\u009e\u0002\u0010pR\u001d\u0010\u009f\u0002\u001a\u00020kX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0002\u0010n\"\u0005\b¡\u0002\u0010pR\u001d\u0010¢\u0002\u001a\u00020kX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0002\u0010n\"\u0005\b¤\u0002\u0010pR\u001d\u0010¥\u0002\u001a\u00020kX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0002\u0010n\"\u0005\b§\u0002\u0010pR\"\u0010¨\u0002\u001a\u0005\u0018\u00010©\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R\"\u0010®\u0002\u001a\u0005\u0018\u00010¯\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b°\u0002\u0010±\u0002\"\u0006\b²\u0002\u0010³\u0002R\"\u0010´\u0002\u001a\u0005\u0018\u00010¯\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bµ\u0002\u0010±\u0002\"\u0006\b¶\u0002\u0010³\u0002R\"\u0010·\u0002\u001a\u0005\u0018\u00010¯\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¸\u0002\u0010±\u0002\"\u0006\b¹\u0002\u0010³\u0002R\"\u0010º\u0002\u001a\u0005\u0018\u00010»\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0002\u0010½\u0002\"\u0006\b¾\u0002\u0010¿\u0002R\"\u0010À\u0002\u001a\u0005\u0018\u00010»\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÁ\u0002\u0010½\u0002\"\u0006\bÂ\u0002\u0010¿\u0002R!\u0010Ã\u0002\u001a\u0004\u0018\u00010~X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÄ\u0002\u0010\u0080\u0001\"\u0006\bÅ\u0002\u0010\u0082\u0001R\u001e\u0010Æ\u0002\u001a\t\u0012\u0004\u0012\u00020k0Ç\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÈ\u0002\u0010É\u0002R\"\u0010Ê\u0002\u001a\u0005\u0018\u00010Ë\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÌ\u0002\u0010Í\u0002\"\u0006\bÎ\u0002\u0010Ï\u0002R\u001e\u0010Ð\u0002\u001a\t\u0012\u0004\u0012\u00020R0Ç\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÑ\u0002\u0010É\u0002R\u001b\u0010Ò\u0002\u001a\t\u0012\u0004\u0012\u00020R0Ó\u0002¢\u0006\n\n\u0000\u001a\u0006\bÔ\u0002\u0010Õ\u0002R\u0018\u0010æ\u0002\u001a\u00030ç\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bè\u0002\u0010é\u0002R\u0018\u0010ê\u0002\u001a\u00030ç\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bë\u0002\u0010é\u0002R\u0018\u0010ì\u0002\u001a\u00030í\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bî\u0002\u0010ï\u0002R\u0018\u0010ð\u0002\u001a\u00030ñ\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bò\u0002\u0010ó\u0002¨\u0006û\u0002"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleController;", "", "context", "Landroid/content/Context;", "tasks", "Lcom/wangzan101/mika/task/TaskCenterState;", "foreground", "Lcom/wangzan101/mika/capsule/AppForeground;", "takeoverQueue", "Lcom/wangzan101/mika/takeover/TakeoverQueue;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/task/TaskCenterState;Lcom/wangzan101/mika/capsule/AppForeground;Lcom/wangzan101/mika/takeover/TakeoverQueue;)V", "getContext$app_release", "()Landroid/content/Context;", "getTasks$app_release", "()Lcom/wangzan101/mika/task/TaskCenterState;", "getForeground$app_release", "()Lcom/wangzan101/mika/capsule/AppForeground;", "getTakeoverQueue$app_release", "()Lcom/wangzan101/mika/takeover/TakeoverQueue;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope$app_release", "()Lkotlinx/coroutines/CoroutineScope;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/capsule/CapsuleModel;", "getModel$app_release", "()Lcom/wangzan101/mika/capsule/CapsuleModel;", "flags", "Lcom/wangzan101/mika/settings/FeatureFlags;", "getFlags$app_release", "()Lcom/wangzan101/mika/settings/FeatureFlags;", "keeper", "Lcom/wangzan101/mika/cap/web/PageKeeper;", "getKeeper$app_release", "()Lcom/wangzan101/mika/cap/web/PageKeeper;", "toolLabels", "Lcom/wangzan101/mika/ui/ToolLabels;", "getToolLabels$app_release", "()Lcom/wangzan101/mika/ui/ToolLabels;", "toolLabels$delegate", "Lkotlin/Lazy;", "appLabels", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getAppLabels$app_release", "()Ljava/util/HashMap;", "exchanges", "Lcom/wangzan101/mika/chat/ui/Exchange;", "getExchanges$app_release", "<set-?>", "Lcom/wangzan101/mika/capsule/CapsuleView$Shown;", "view", "getView$app_release", "()Lcom/wangzan101/mika/capsule/CapsuleView$Shown;", "setView$app_release", "(Lcom/wangzan101/mika/capsule/CapsuleView$Shown;)V", "view$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/wangzan101/mika/capsule/CardView;", "card", "getCard$app_release", "()Lcom/wangzan101/mika/capsule/CardView;", "setCard$app_release", "(Lcom/wangzan101/mika/capsule/CardView;)V", "card$delegate", "", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "followUps", "getFollowUps$app_release", "()Ljava/util/List;", "setFollowUps$app_release", "(Ljava/util/List;)V", "followUps$delegate", "Landroid/graphics/Bitmap;", "preview", "getPreview$app_release", "()Landroid/graphics/Bitmap;", "setPreview$app_release", "(Landroid/graphics/Bitmap;)V", "preview$delegate", "", "zoomed", "getZoomed$app_release", "()Z", "setZoomed$app_release", "(Z)V", "zoomed$delegate", "Lcom/wangzan101/mika/capsule/CapsuleDock;", "dock", "getDock$app_release", "()Lcom/wangzan101/mika/capsule/CapsuleDock;", "setDock$app_release", "(Lcom/wangzan101/mika/capsule/CapsuleDock;)V", "dock$delegate", "edgeHidden", "getEdgeHidden$app_release", "setEdgeHidden$app_release", "edgeHidden$delegate", "Lcom/wangzan101/mika/capsule/CardInputUi;", "inputUi", "getInputUi$app_release", "()Lcom/wangzan101/mika/capsule/CardInputUi;", "setInputUi$app_release", "(Lcom/wangzan101/mika/capsule/CardInputUi;)V", "inputUi$delegate", "", "flash", "getFlash$app_release", "()I", "setFlash$app_release", "(I)V", "flash$delegate", "Landroidx/compose/runtime/MutableIntState;", "taps", "Lcom/wangzan101/mika/capsule/DoubleTap;", "getTaps$app_release", "()Lcom/wangzan101/mika/capsule/DoubleTap;", "capsuleTouch", "Lcom/wangzan101/mika/capsule/CapsuleController$Touch;", "getCapsuleTouch$app_release", "()Lcom/wangzan101/mika/capsule/CapsuleController$Touch;", "setCapsuleTouch$app_release", "(Lcom/wangzan101/mika/capsule/CapsuleController$Touch;)V", "tapJob", "Lkotlinx/coroutines/Job;", "getTapJob$app_release", "()Lkotlinx/coroutines/Job;", "setTapJob$app_release", "(Lkotlinx/coroutines/Job;)V", "resetTaps", "", "resetTaps$app_release", "capturing", "getCapturing$app_release", "setCapturing$app_release", "follow", "getFollow$app_release", "()Ljava/lang/String;", "setFollow$app_release", "(Ljava/lang/String;)V", ConversationCall.END_IDLE, "Lcom/wangzan101/mika/capsule/CardView$Chat;", "getIdle$app_release", "()Lcom/wangzan101/mika/capsule/CardView$Chat;", "setIdle$app_release", "(Lcom/wangzan101/mika/capsule/CardView$Chat;)V", "quitConfirm", "getQuitConfirm$app_release", "setQuitConfirm$app_release", "quitConfirm$delegate", "talk", "Lcom/wangzan101/mika/capsule/CapsuleTalk;", "getTalk$app_release", "()Lcom/wangzan101/mika/capsule/CapsuleTalk;", "talkIdle", "Lkotlinx/coroutines/Deferred;", "getTalkIdle$app_release", "()Lkotlinx/coroutines/Deferred;", "setTalkIdle$app_release", "(Lkotlinx/coroutines/Deferred;)V", "Lcom/wangzan101/mika/capsule/CapsuleNote;", AppsAfterTask.KEY_NOTE, "getNote$app_release", "()Lcom/wangzan101/mika/capsule/CapsuleNote;", "setNote$app_release", "(Lcom/wangzan101/mika/capsule/CapsuleNote;)V", "note$delegate", "noteJob", "getNoteJob$app_release", "setNoteJob$app_release", "noteCount", "getNoteCount$app_release", "setNoteCount$app_release", "Lcom/wangzan101/mika/capsule/ChatThread;", "thread", "getThread$app_release", "()Lcom/wangzan101/mika/capsule/ChatThread;", "setThread$app_release", "(Lcom/wangzan101/mika/capsule/ChatThread;)V", "thread$delegate", "threadOf", "getThreadOf$app_release", "setThreadOf$app_release", "past", "Lcom/wangzan101/mika/capsule/PastTurn;", "getPast$app_release", "setPast$app_release", "pastTitle", "getPastTitle$app_release", "setPastTitle$app_release", "shownTurns", "getShownTurns$app_release", "setShownTurns$app_release", "threadMark", "getThreadMark$app_release", "()Ljava/lang/Object;", "setThreadMark$app_release", "(Ljava/lang/Object;)V", "threadJob", "getThreadJob$app_release", "setThreadJob$app_release", "placesOf", "getPlacesOf$app_release", "runStore", "Lcom/wangzan101/mika/record/RunStore;", "getRunStore$app_release", "()Lcom/wangzan101/mika/record/RunStore;", "runStore$delegate", "cardHeight", "getCardHeight$app_release", "setCardHeight$app_release", "cardHeight$delegate", "cardFraction", "", "getCardFraction$app_release", "()F", "setCardFraction$app_release", "(F)V", "cardHandle", "Landroid/graphics/Rect;", "getCardHandle$app_release", "()Landroid/graphics/Rect;", "setCardHandle$app_release", "(Landroid/graphics/Rect;)V", "imeTop", "getImeTop$app_release", "()Ljava/lang/Integer;", "setImeTop$app_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "cardImeTop", "getCardImeTop$app_release", "setCardImeTop$app_release", "imeJob", "getImeJob$app_release", "setImeJob$app_release", "alpha", "getAlpha$app_release", "setAlpha$app_release", "alpha$delegate", "lastActive", "", "getLastActive$app_release", "()J", "setLastActive$app_release", "(J)V", "look", "getLook$app_release", "setLook$app_release", "fadeJob", "getFadeJob$app_release", "setFadeJob$app_release", UiStates.EXPANDED, "getExpanded$app_release", "setExpanded$app_release", "closing", "getClosing$app_release", "setClosing$app_release", "closing$delegate", "cardOut", "getCardOut$app_release", "setCardOut$app_release", "cardOut$delegate", "anchorY", "getAnchorY$app_release", "setAnchorY$app_release", "cardTop", "getCardTop$app_release", "setCardTop$app_release", "cardTop$delegate", "previewKey", "getPreviewKey$app_release", "setPreviewKey$app_release", "previewJob", "getPreviewJob$app_release", "setPreviewJob$app_release", "barFraction", "getBarFraction$app_release", "setBarFraction$app_release", "dragging", "getDragging$app_release", "setDragging$app_release", "dragStartX", "getDragStartX$app_release", "setDragStartX$app_release", "dragStartY", "getDragStartY$app_release", "setDragStartY$app_release", "placedY", "getPlacedY$app_release", "setPlacedY$app_release", "cardY", "getCardY$app_release", "setCardY$app_release", "snap", "Landroid/animation/ValueAnimator;", "getSnap$app_release", "()Landroid/animation/ValueAnimator;", "setSnap$app_release", "(Landroid/animation/ValueAnimator;)V", "window", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayWindow;", "getWindow$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/OverlayWindow;", "setWindow$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/OverlayWindow;)V", "cardWindow", "getCardWindow$app_release", "setCardWindow$app_release", "panelWindow", "getPanelWindow$app_release", "setPanelWindow$app_release", "windowOn", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "getWindowOn$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "setWindowOn$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;)V", "failedOn", "getFailedOn$app_release", "setFailedOn$app_release", "tick", "getTick$app_release", "setTick$app_release", "ticks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getTicks$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "last", "Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;", "getLast$app_release", "()Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;", "setLast$app_release", "(Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;)V", "_showing", "get_showing$app_release", "showing", "Lkotlinx/coroutines/flow/StateFlow;", "getShowing", "()Lkotlinx/coroutines/flow/StateFlow;", RootControl.KEY_START, "stopNow", "resume", "runs", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "runs$app_release", "exchange", "r", "Lcom/wangzan101/mika/task/TaskRun;", "s", "Lcom/wangzan101/mika/core/agent/TaskState;", "acts", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "exchange$app_release", "yieldToTeaching", "cardDrag", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayDrag;", "getCardDrag$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/OverlayDrag;", "drag", "getDrag$app_release", "talkHold", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayHold;", "getTalkHold$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/OverlayHold;", "actions", "Lcom/wangzan101/mika/capsule/CardActions;", "getActions$app_release", "()Lcom/wangzan101/mika/capsule/CardActions;", "dp", "v", "dp$app_release", "Touch", "RenderSettings", "Snapshot", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleController {
    public static final int BAR_DP = 64;
    public static final int EDGE_MARGIN_DP = 12;
    public static final long IME_GONE_MS = 700;
    public static final long IME_POLL_MS = 30;
    public static final int IME_SHRINK_JUMP_DP = 120;
    public static final long NOTE_LONG_MS = 3500;
    public static final long NOTE_SENT_MS = 1500;
    public static final long NOTE_SHORT_MS = 2000;
    public static final int PILL_DP = 56;
    public static final long ROTATE_SETTLE_MS = 300;
    public static final long SNAP_MS = 220;
    public static final String TAG = "MikaCapsule";
    public static final int TARGET_SLOP_DP = 14;
    public static final int TOP_GAP_DP = 8;
    private final MutableStateFlow<Boolean> _showing;
    private final CardActions actions;

    /* JADX INFO: renamed from: alpha$delegate, reason: from kotlin metadata */
    private final MutableState alpha;
    private int anchorY;
    private final HashMap<String, String> appLabels;
    private float barFraction;
    private Touch capsuleTouch;
    private boolean capturing;

    /* JADX INFO: renamed from: card$delegate, reason: from kotlin metadata */
    private final MutableState card;
    private final OverlayDrag cardDrag;
    private float cardFraction;
    private Rect cardHandle;

    /* JADX INFO: renamed from: cardHeight$delegate, reason: from kotlin metadata */
    private final MutableIntState cardHeight;
    private Integer cardImeTop;

    /* JADX INFO: renamed from: cardOut$delegate, reason: from kotlin metadata */
    private final MutableState cardOut;

    /* JADX INFO: renamed from: cardTop$delegate, reason: from kotlin metadata */
    private final MutableIntState cardTop;
    private OverlayWindow cardWindow;
    private int cardY;

    /* JADX INFO: renamed from: closing$delegate, reason: from kotlin metadata */
    private final MutableState closing;
    private final Context context;

    /* JADX INFO: renamed from: dock$delegate, reason: from kotlin metadata */
    private final MutableState dock;
    private final OverlayDrag drag;
    private int dragStartX;
    private int dragStartY;
    private boolean dragging;

    /* JADX INFO: renamed from: edgeHidden$delegate, reason: from kotlin metadata */
    private final MutableState edgeHidden;
    private final HashMap<String, Exchange> exchanges;
    private boolean expanded;
    private Job fadeJob;
    private ScreenAccessibility failedOn;
    private final FeatureFlags flags;

    /* JADX INFO: renamed from: flash$delegate, reason: from kotlin metadata */
    private final MutableIntState flash;
    private String follow;

    /* JADX INFO: renamed from: followUps$delegate, reason: from kotlin metadata */
    private final MutableState followUps;
    private final AppForeground foreground;
    private CardView.Chat idle;
    private Job imeJob;
    private Integer imeTop;

    /* JADX INFO: renamed from: inputUi$delegate, reason: from kotlin metadata */
    private final MutableState inputUi;
    private Snapshot last;
    private long lastActive;
    private Object look;
    private final CapsuleModel model;

    /* JADX INFO: renamed from: note$delegate, reason: from kotlin metadata */
    private final MutableState note;
    private int noteCount;
    private Job noteJob;
    private OverlayWindow panelWindow;
    private List<PastTurn> past;
    private String pastTitle;
    private int placedY;
    private final HashMap<String, List<String>> placesOf;

    /* JADX INFO: renamed from: preview$delegate, reason: from kotlin metadata */
    private final MutableState preview;
    private Job previewJob;
    private String previewKey;

    /* JADX INFO: renamed from: quitConfirm$delegate, reason: from kotlin metadata */
    private final MutableState quitConfirm;

    /* JADX INFO: renamed from: runStore$delegate, reason: from kotlin metadata */
    private final Lazy runStore;
    private final CoroutineScope scope;
    private final StateFlow<Boolean> showing;
    private int shownTurns;
    private ValueAnimator snap;
    private final TakeoverQueue takeoverQueue;
    private final CapsuleTalk talk;
    private final OverlayHold talkHold;
    private Deferred<CardView.Chat> talkIdle;
    private Job tapJob;
    private final DoubleTap taps;
    private final TaskCenterState tasks;

    /* JADX INFO: renamed from: thread$delegate, reason: from kotlin metadata */
    private final MutableState thread;
    private Job threadJob;
    private Object threadMark;
    private String threadOf;
    private Job tick;
    private final MutableStateFlow<Integer> ticks;

    /* JADX INFO: renamed from: toolLabels$delegate, reason: from kotlin metadata */
    private final Lazy toolLabels;

    /* JADX INFO: renamed from: view$delegate, reason: from kotlin metadata */
    private final MutableState view;
    private OverlayWindow window;
    private ScreenAccessibility windowOn;

    /* JADX INFO: renamed from: zoomed$delegate, reason: from kotlin metadata */
    private final MutableState zoomed;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int start$lambda$3(int i) {
        return -1;
    }

    public CapsuleController(Context context, TaskCenterState tasks, AppForeground foreground, TakeoverQueue takeoverQueue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(foreground, "foreground");
        Intrinsics.checkNotNullParameter(takeoverQueue, "takeoverQueue");
        this.context = context;
        this.tasks = tasks;
        this.foreground = foreground;
        this.takeoverQueue = takeoverQueue;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.scope = CoroutineScope;
        this.model = new CapsuleModel(new CapsuleController$model$1(this));
        FeatureFlags featureFlags = FeatureFlags.INSTANCE.get(context);
        this.flags = featureFlags;
        this.toolLabels = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CapsuleController.toolLabels_delegate$lambda$0();
            }
        });
        this.appLabels = new HashMap<>();
        this.exchanges = new HashMap<>();
        this.view = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.card = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.followUps = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.preview = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.zoomed = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.dock = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(featureFlags.capsuleDock(), null, 2, null);
        this.edgeHidden = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.inputUi = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new CardInputUi(false, null, null, null, 15, null), null, 2, null);
        this.flash = SnapshotIntStateKt.mutableIntStateOf(0);
        this.taps = new DoubleTap(ViewConfiguration.getDoubleTapTimeout(), ViewConfiguration.get(context).getScaledTouchSlop());
        this.quitConfirm = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.talk = new CapsuleTalk(context, new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CapsuleController.talk$lambda$1(this.f$0);
            }
        }, CoroutineScope, new CapsuleController$talk$2(this));
        this.note = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.thread = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.shownTurns = 10;
        this.placesOf = new HashMap<>();
        this.runStore = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CapsuleController.runStore_delegate$lambda$2(this.f$0);
            }
        });
        this.cardHeight = SnapshotIntStateKt.mutableIntStateOf(0);
        this.cardFraction = featureFlags.capsuleCardFraction();
        this.alpha = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), null, 2, null);
        this.closing = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.cardOut = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.cardTop = SnapshotIntStateKt.mutableIntStateOf(0);
        this.ticks = StateFlowKt.MutableStateFlow(0);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._showing = MutableStateFlow;
        this.showing = FlowKt.asStateFlow(MutableStateFlow);
        this.cardDrag = new OverlayDrag() { // from class: com.wangzan101.mika.capsule.CapsuleController$cardDrag$1
            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayDrag
            public void start() {
                this.this$0.setDragging$app_release(true);
                CapsuleController capsuleController = this.this$0;
                capsuleController.setDragStartY$app_release(capsuleController.getCardY());
            }

            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayDrag
            public void move(float dx, float dy) {
                DockArea dockAreaCardArea;
                OverlayWindow cardWindow = this.this$0.getCardWindow();
                if (cardWindow == null || (dockAreaCardArea = CapsuleLayoutKt.cardArea(this.this$0)) == null || !this.this$0.getDragging()) {
                    return;
                }
                DockArea dockAreaArea$default = CapsuleLayoutKt.area$default(this.this$0, false, null, 2, null);
                DockArea dockArea = dockAreaArea$default == null ? dockAreaCardArea : dockAreaArea$default;
                cardWindow.place(new OverlayPlacement(49, 0, CardDocking.INSTANCE.dragY(this.this$0.getDragStartY(), dy, dockArea, dockAreaCardArea, CapsuleLayoutKt.cardFull(this.this$0, dockArea), cardWindow.getHeight())));
            }

            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayDrag
            public void end(float dx, float dy) {
                OverlayWindow cardWindow = this.this$0.getCardWindow();
                DockArea dockAreaCardArea = CapsuleLayoutKt.cardArea(this.this$0);
                boolean dragging = this.this$0.getDragging();
                this.this$0.setDragging$app_release(false);
                if (!dragging || cardWindow == null || dockAreaCardArea == null) {
                    return;
                }
                DockArea dockAreaArea$default = CapsuleLayoutKt.area$default(this.this$0, false, null, 2, null);
                if (dockAreaArea$default == null) {
                    dockAreaArea$default = dockAreaCardArea;
                }
                int iCardFull = CapsuleLayoutKt.cardFull(this.this$0, dockAreaArea$default);
                this.this$0.setCardFraction$app_release(CardDocking.INSTANCE.release(CardDocking.INSTANCE.dragY(this.this$0.getDragStartY(), dy, dockAreaArea$default, dockAreaCardArea, iCardFull, cardWindow.getHeight()), dockAreaArea$default, iCardFull));
                this.this$0.getFlags().setCapsuleCardFraction(this.this$0.getCardFraction());
                CapsuleLayoutKt.place(this.this$0);
            }
        };
        this.drag = new OverlayDrag() { // from class: com.wangzan101.mika.capsule.CapsuleController$drag$1
            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayDrag
            public void start() {
                DockArea dockAreaArea$default;
                OverlayWindow window = this.this$0.getWindow();
                if (window == null || (dockAreaArea$default = CapsuleLayoutKt.area$default(this.this$0, false, null, 3, null)) == null) {
                    return;
                }
                this.this$0.resetTaps$app_release();
                ValueAnimator snap = this.this$0.getSnap();
                if (snap != null) {
                    snap.cancel();
                }
                boolean edgeHidden$app_release = this.this$0.getEdgeHidden$app_release();
                CapsuleThreadOpsKt.wake(this.this$0);
                this.this$0.setDragging$app_release(true);
                this.this$0.setDragStartX$app_release(CapsuleDocking.INSTANCE.dockedX(this.this$0.getDock$app_release().getSide(), dockAreaArea$default, edgeHidden$app_release ? this.this$0.dp$app_release(56) : window.getWidth()));
                CapsuleController capsuleController = this.this$0;
                capsuleController.setDragStartY$app_release(capsuleController.getPlacedY());
            }

            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayDrag
            public void move(float dx, float dy) {
                DockArea dockAreaArea$default;
                OverlayWindow window = this.this$0.getWindow();
                if (window == null || (dockAreaArea$default = CapsuleLayoutKt.area$default(this.this$0, false, null, 3, null)) == null || !this.this$0.getDragging()) {
                    return;
                }
                int iFitY = CapsuleDocking.INSTANCE.fitY(this.this$0.getDragStartY() + ((int) dy), dockAreaArea$default, window.getHeight());
                if (CapsuleLayoutKt.isBar(this.this$0)) {
                    window.place(new OverlayPlacement(49, 0, iFitY));
                } else {
                    window.place(new OverlayPlacement(51, CapsuleDocking.INSTANCE.dragX(this.this$0.getDragStartX() + ((int) dx), dockAreaArea$default, window.getWidth()), iFitY));
                }
            }

            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayDrag
            public void end(float dx, float dy) {
                OverlayWindow window = this.this$0.getWindow();
                DockArea dockAreaArea$default = CapsuleLayoutKt.area$default(this.this$0, false, null, 3, null);
                if (!this.this$0.getDragging() || window == null || dockAreaArea$default == null) {
                    this.this$0.setDragging$app_release(false);
                    return;
                }
                this.this$0.setDragging$app_release(false);
                int iFitY = CapsuleDocking.INSTANCE.fitY(this.this$0.getDragStartY() + ((int) dy), dockAreaArea$default, window.getHeight());
                if (CapsuleLayoutKt.isBar(this.this$0)) {
                    this.this$0.setBarFraction$app_release(CapsuleDocking.INSTANCE.fraction(iFitY, dockAreaArea$default, this.this$0.dp$app_release(64)));
                    CapsuleLayoutKt.place(this.this$0);
                    return;
                }
                int iDragX = CapsuleDocking.INSTANCE.dragX(this.this$0.getDragStartX() + ((int) dx), dockAreaArea$default, window.getWidth());
                DockArea dockAreaArea$default2 = CapsuleLayoutKt.area$default(this.this$0, false, null, 2, null);
                this.this$0.setDock$app_release(CapsuleDocking.INSTANCE.release(iDragX, iFitY, window.getWidth(), window.getHeight(), dockAreaArea$default, dockAreaArea$default2 == null ? dockAreaArea$default : dockAreaArea$default2));
                this.this$0.getFlags().setCapsuleDock(this.this$0.getDock$app_release());
                CapsuleThreadOpsKt.wake(this.this$0);
                CapsuleLayoutKt.snapTo(this.this$0, iDragX, iFitY, CapsuleDocking.INSTANCE.dockedX(this.this$0.getDock$app_release().getSide(), dockAreaArea$default, window.getWidth()));
            }
        };
        this.talkHold = new OverlayHold() { // from class: com.wangzan101.mika.capsule.CapsuleController$talkHold$1
            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayHold
            public void start(float rawX, float rawY) {
                CapsuleTalkOpsKt.beginTalk(this.this$0, true);
            }

            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayHold
            public void move(float rawX, float rawY) {
                if (this.this$0.getTalk().getByTouch()) {
                    this.this$0.getTalk().move(rawX, rawY, this.this$0.dp$app_release(14));
                }
            }

            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayHold
            public void end(float rawX, float rawY) {
                if (this.this$0.getTalk().getByTouch()) {
                    this.this$0.getTalk().finish(CapsuleVoice.INSTANCE.drop(rawX, rawY, this.this$0.getTalk().getCancelAt(), this.this$0.getTalk().getEditAt(), this.this$0.dp$app_release(14)));
                }
            }

            @Override // com.wangzan101.mika.cap.phone.a11y.OverlayHold
            public void cancel() {
                if (this.this$0.getTalk().getByTouch()) {
                    this.this$0.getTalk().abort();
                }
            }
        };
        this.actions = new CardActions() { // from class: com.wangzan101.mika.capsule.CapsuleController$actions$1
            @Override // com.wangzan101.mika.capsule.CardActions
            public void collapse() {
                CapsuleGesturesKt.collapse(this.this$0);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void stop(String runKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.cancel(this.this$0.getContext(), runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void takeOver(String runKey) {
                Takeover takeover;
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.Companion companion = TaskService.INSTANCE;
                Context context2 = this.this$0.getContext();
                TaskRun taskRunRunFor = CapsuleGesturesKt.runFor(this.this$0, runKey);
                companion.takeOver(context2, (taskRunRunFor == null || (takeover = taskRunRunFor.getTakeover()) == null) ? null : Integer.valueOf(takeover.getWaitKey()), runKey);
                collapse();
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void resume(String runKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.resume(this.this$0.getContext(), runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void answer(String runKey, String text) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                Intrinsics.checkNotNullParameter(text, "text");
                TaskService.INSTANCE.answer(this.this$0.getContext(), text, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void approve(String runKey, int requestKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.approve(this.this$0.getContext(), requestKey, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void decline(String runKey, int requestKey) {
                Intrinsics.checkNotNullParameter(runKey, "runKey");
                TaskService.INSTANCE.decline(this.this$0.getContext(), requestKey, runKey);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void openMika(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                CapsuleGesturesKt.open(this.this$0, conversationId);
                collapse();
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void zoom(boolean on) {
                CapsuleInputOpsKt.zoom(this.this$0, on);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void openInput() {
                CapsuleInputOpsKt.openInput(this.this$0);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void draft(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                CapsuleController capsuleController = this.this$0;
                capsuleController.setInputUi$app_release(CardInputUi.copy$default(capsuleController.getInputUi$app_release(), false, text, null, null, 13, null));
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void send() {
                CapsuleInputOpsKt.send(this.this$0);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void freshChat(boolean fresh) {
                CapsuleGesturesKt.freshChat(this.this$0, fresh);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void loadEarlier() {
                CapsuleThreadOpsKt.loadEarlier(this.this$0);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void captureScreen() {
                CapsuleInputOpsKt.captureForCard(this.this$0);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void dropScreen() {
                CapsuleController capsuleController = this.this$0;
                capsuleController.setInputUi$app_release(CardInputUi.copy$default(capsuleController.getInputUi$app_release(), false, null, null, null, 11, null));
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void setFollowUpMode(FollowUpMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                CapsuleController capsuleController = this.this$0;
                capsuleController.setInputUi$app_release(CardInputUi.copy$default(capsuleController.getInputUi$app_release(), false, null, null, mode, 7, null));
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void askQuit() {
                CapsuleInputOpsKt.closeInput(this.this$0);
                this.this$0.setCardHandle$app_release(null);
                CapsuleLayoutKt.applyDrag(this.this$0);
                this.this$0.setQuitConfirm$app_release(true);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void cancelQuit() {
                this.this$0.setQuitConfirm$app_release(false);
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void quit() {
                MikaQuit.INSTANCE.quit(this.this$0.getContext());
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void closeKeptPage() {
                this.this$0.getKeeper$app_release().close(KeptPageClose.User);
                collapse();
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void teach() {
                String string = StringsKt.trim((CharSequence) this.this$0.getInputUi$app_release().getDraft()).toString();
                if (string.length() <= 0) {
                    string = null;
                }
                Intent intentPutExtra = TaskService.Companion.openAppIntent$app_release$default(TaskService.INSTANCE, this.this$0.getContext(), null, 2, null).putExtra(MainActivity.EXTRA_OPEN_TEACH, true);
                Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
                if (string != null) {
                    intentPutExtra.putExtra(MainActivity.EXTRA_TEACH_GOAL, string);
                }
                CapsuleController capsuleController = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    CapsuleController$actions$1 capsuleController$actions$1 = this;
                    capsuleController.getContext().startActivity(intentPutExtra);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                collapse();
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void voiceChat() {
                Intent intentPutExtra = TaskService.Companion.openAppIntent$app_release$default(TaskService.INSTANCE, this.this$0.getContext(), null, 2, null).putExtra(MainActivity.EXTRA_OPEN_VOICE_CALL, true);
                Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
                CapsuleController capsuleController = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    CapsuleController$actions$1 capsuleController$actions$1 = this;
                    capsuleController.getContext().startActivity(intentPutExtra);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                collapse();
            }

            @Override // com.wangzan101.mika.capsule.CardActions
            public void hideCapsule() {
                this.this$0.getFlags().setCapsuleMode(CapsuleMode.Off);
                Toast.makeText(this.this$0.getContext(), CardCopy.INSTANCE.hiddenHint(), 1).show();
            }
        };
    }

    /* JADX INFO: renamed from: getContext$app_release, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: getTasks$app_release, reason: from getter */
    public final TaskCenterState getTasks() {
        return this.tasks;
    }

    /* JADX INFO: renamed from: getForeground$app_release, reason: from getter */
    public final AppForeground getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: getTakeoverQueue$app_release, reason: from getter */
    public final TakeoverQueue getTakeoverQueue() {
        return this.takeoverQueue;
    }

    /* JADX INFO: renamed from: getScope$app_release, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: getModel$app_release, reason: from getter */
    public final CapsuleModel getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: getFlags$app_release, reason: from getter */
    public final FeatureFlags getFlags() {
        return this.flags;
    }

    public final PageKeeper getKeeper$app_release() {
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) applicationContext).getPageKeeper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolLabels toolLabels_delegate$lambda$0() {
        return new ToolLabels(TaskToolsKt.knownTools(), null, 2, null);
    }

    public final ToolLabels getToolLabels$app_release() {
        return (ToolLabels) this.toolLabels.getValue();
    }

    public final HashMap<String, String> getAppLabels$app_release() {
        return this.appLabels;
    }

    public final HashMap<String, Exchange> getExchanges$app_release() {
        return this.exchanges;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CapsuleView.Shown getView$app_release() {
        return (CapsuleView.Shown) this.view.getValue();
    }

    public final void setView$app_release(CapsuleView.Shown shown) {
        this.view.setValue(shown);
    }

    public final CardView getCard$app_release() {
        return (CardView) this.card.getValue();
    }

    public final void setCard$app_release(CardView cardView) {
        this.card.setValue(cardView);
    }

    public final List<QueuedFollowUp> getFollowUps$app_release() {
        return (List) this.followUps.getValue();
    }

    public final void setFollowUps$app_release(List<QueuedFollowUp> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.followUps.setValue(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap getPreview$app_release() {
        return (Bitmap) this.preview.getValue();
    }

    public final void setPreview$app_release(Bitmap bitmap) {
        this.preview.setValue(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getZoomed$app_release() {
        return ((Boolean) this.zoomed.getValue()).booleanValue();
    }

    public final void setZoomed$app_release(boolean z) {
        this.zoomed.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CapsuleDock getDock$app_release() {
        return (CapsuleDock) this.dock.getValue();
    }

    public final void setDock$app_release(CapsuleDock capsuleDock) {
        Intrinsics.checkNotNullParameter(capsuleDock, "<set-?>");
        this.dock.setValue(capsuleDock);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getEdgeHidden$app_release() {
        return ((Boolean) this.edgeHidden.getValue()).booleanValue();
    }

    public final void setEdgeHidden$app_release(boolean z) {
        this.edgeHidden.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CardInputUi getInputUi$app_release() {
        return (CardInputUi) this.inputUi.getValue();
    }

    public final void setInputUi$app_release(CardInputUi cardInputUi) {
        Intrinsics.checkNotNullParameter(cardInputUi, "<set-?>");
        this.inputUi.setValue(cardInputUi);
    }

    public final int getFlash$app_release() {
        return this.flash.getIntValue();
    }

    public final void setFlash$app_release(int i) {
        this.flash.setIntValue(i);
    }

    /* JADX INFO: renamed from: getTaps$app_release, reason: from getter */
    public final DoubleTap getTaps() {
        return this.taps;
    }

    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleController$Touch;", "", MainScreenWatch.KEY_AT, "", "x", "", "y", TaskService.EXTRA_SOURCE, "", "<init>", "(JFFI)V", "getAt", "()J", "getX", "()F", "getY", "getSource", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Touch {
        public static final int $stable = 0;
        private final long at;
        private final int source;
        private final float x;
        private final float y;

        public static /* synthetic */ Touch copy$default(Touch touch, long j, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = touch.at;
            }
            long j2 = j;
            if ((i2 & 2) != 0) {
                f = touch.x;
            }
            float f3 = f;
            if ((i2 & 4) != 0) {
                f2 = touch.y;
            }
            float f4 = f2;
            if ((i2 & 8) != 0) {
                i = touch.source;
            }
            return touch.copy(j2, f3, f4, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSource() {
            return this.source;
        }

        public final Touch copy(long at, float x, float y, int source) {
            return new Touch(at, x, y, source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Touch)) {
                return false;
            }
            Touch touch = (Touch) other;
            return this.at == touch.at && Float.compare(this.x, touch.x) == 0 && Float.compare(this.y, touch.y) == 0 && this.source == touch.source;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.at) * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + Integer.hashCode(this.source);
        }

        public String toString() {
            return "Touch(at=" + this.at + ", x=" + this.x + ", y=" + this.y + ", source=" + this.source + ")";
        }

        public Touch(long j, float f, float f2, int i) {
            this.at = j;
            this.x = f;
            this.y = f2;
            this.source = i;
        }

        public final long getAt() {
            return this.at;
        }

        public final int getSource() {
            return this.source;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }
    }

    /* JADX INFO: renamed from: getCapsuleTouch$app_release, reason: from getter */
    public final Touch getCapsuleTouch() {
        return this.capsuleTouch;
    }

    public final void setCapsuleTouch$app_release(Touch touch) {
        this.capsuleTouch = touch;
    }

    /* JADX INFO: renamed from: getTapJob$app_release, reason: from getter */
    public final Job getTapJob() {
        return this.tapJob;
    }

    public final void setTapJob$app_release(Job job) {
        this.tapJob = job;
    }

    public final void resetTaps$app_release() {
        Job job = this.tapJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.taps.reset();
        this.capsuleTouch = null;
    }

    /* JADX INFO: renamed from: getCapturing$app_release, reason: from getter */
    public final boolean getCapturing() {
        return this.capturing;
    }

    public final void setCapturing$app_release(boolean z) {
        this.capturing = z;
    }

    /* JADX INFO: renamed from: getFollow$app_release, reason: from getter */
    public final String getFollow() {
        return this.follow;
    }

    public final void setFollow$app_release(String str) {
        this.follow = str;
    }

    /* JADX INFO: renamed from: getIdle$app_release, reason: from getter */
    public final CardView.Chat getIdle() {
        return this.idle;
    }

    public final void setIdle$app_release(CardView.Chat chat) {
        this.idle = chat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getQuitConfirm$app_release() {
        return ((Boolean) this.quitConfirm.getValue()).booleanValue();
    }

    public final void setQuitConfirm$app_release(boolean z) {
        this.quitConfirm.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSource talk$lambda$1(CapsuleController capsuleController) {
        Context applicationContext = capsuleController.context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) applicationContext).getVoice();
    }

    /* JADX INFO: renamed from: getTalk$app_release, reason: from getter */
    public final CapsuleTalk getTalk() {
        return this.talk;
    }

    public final Deferred<CardView.Chat> getTalkIdle$app_release() {
        return this.talkIdle;
    }

    public final void setTalkIdle$app_release(Deferred<CardView.Chat> deferred) {
        this.talkIdle = deferred;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CapsuleNote getNote$app_release() {
        return (CapsuleNote) this.note.getValue();
    }

    public final void setNote$app_release(CapsuleNote capsuleNote) {
        this.note.setValue(capsuleNote);
    }

    /* JADX INFO: renamed from: getNoteJob$app_release, reason: from getter */
    public final Job getNoteJob() {
        return this.noteJob;
    }

    public final void setNoteJob$app_release(Job job) {
        this.noteJob = job;
    }

    /* JADX INFO: renamed from: getNoteCount$app_release, reason: from getter */
    public final int getNoteCount() {
        return this.noteCount;
    }

    public final void setNoteCount$app_release(int i) {
        this.noteCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ChatThread getThread$app_release() {
        return (ChatThread) this.thread.getValue();
    }

    public final void setThread$app_release(ChatThread chatThread) {
        this.thread.setValue(chatThread);
    }

    /* JADX INFO: renamed from: getThreadOf$app_release, reason: from getter */
    public final String getThreadOf() {
        return this.threadOf;
    }

    public final void setThreadOf$app_release(String str) {
        this.threadOf = str;
    }

    public final List<PastTurn> getPast$app_release() {
        return this.past;
    }

    public final void setPast$app_release(List<PastTurn> list) {
        this.past = list;
    }

    /* JADX INFO: renamed from: getPastTitle$app_release, reason: from getter */
    public final String getPastTitle() {
        return this.pastTitle;
    }

    public final void setPastTitle$app_release(String str) {
        this.pastTitle = str;
    }

    /* JADX INFO: renamed from: getShownTurns$app_release, reason: from getter */
    public final int getShownTurns() {
        return this.shownTurns;
    }

    public final void setShownTurns$app_release(int i) {
        this.shownTurns = i;
    }

    /* JADX INFO: renamed from: getThreadMark$app_release, reason: from getter */
    public final Object getThreadMark() {
        return this.threadMark;
    }

    public final void setThreadMark$app_release(Object obj) {
        this.threadMark = obj;
    }

    /* JADX INFO: renamed from: getThreadJob$app_release, reason: from getter */
    public final Job getThreadJob() {
        return this.threadJob;
    }

    public final void setThreadJob$app_release(Job job) {
        this.threadJob = job;
    }

    public final HashMap<String, List<String>> getPlacesOf$app_release() {
        return this.placesOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RunStore runStore_delegate$lambda$2(CapsuleController capsuleController) {
        return new RunStore(capsuleController.context, 0, 2, null);
    }

    public final RunStore getRunStore$app_release() {
        return (RunStore) this.runStore.getValue();
    }

    public final int getCardHeight$app_release() {
        return this.cardHeight.getIntValue();
    }

    public final void setCardHeight$app_release(int i) {
        this.cardHeight.setIntValue(i);
    }

    /* JADX INFO: renamed from: getCardFraction$app_release, reason: from getter */
    public final float getCardFraction() {
        return this.cardFraction;
    }

    public final void setCardFraction$app_release(float f) {
        this.cardFraction = f;
    }

    /* JADX INFO: renamed from: getCardHandle$app_release, reason: from getter */
    public final Rect getCardHandle() {
        return this.cardHandle;
    }

    public final void setCardHandle$app_release(Rect rect) {
        this.cardHandle = rect;
    }

    /* JADX INFO: renamed from: getImeTop$app_release, reason: from getter */
    public final Integer getImeTop() {
        return this.imeTop;
    }

    public final void setImeTop$app_release(Integer num) {
        this.imeTop = num;
    }

    /* JADX INFO: renamed from: getCardImeTop$app_release, reason: from getter */
    public final Integer getCardImeTop() {
        return this.cardImeTop;
    }

    public final void setCardImeTop$app_release(Integer num) {
        this.cardImeTop = num;
    }

    /* JADX INFO: renamed from: getImeJob$app_release, reason: from getter */
    public final Job getImeJob() {
        return this.imeJob;
    }

    public final void setImeJob$app_release(Job job) {
        this.imeJob = job;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float getAlpha$app_release() {
        return ((Number) this.alpha.getValue()).floatValue();
    }

    public final void setAlpha$app_release(float f) {
        this.alpha.setValue(Float.valueOf(f));
    }

    /* JADX INFO: renamed from: getLastActive$app_release, reason: from getter */
    public final long getLastActive() {
        return this.lastActive;
    }

    public final void setLastActive$app_release(long j) {
        this.lastActive = j;
    }

    /* JADX INFO: renamed from: getLook$app_release, reason: from getter */
    public final Object getLook() {
        return this.look;
    }

    public final void setLook$app_release(Object obj) {
        this.look = obj;
    }

    /* JADX INFO: renamed from: getFadeJob$app_release, reason: from getter */
    public final Job getFadeJob() {
        return this.fadeJob;
    }

    public final void setFadeJob$app_release(Job job) {
        this.fadeJob = job;
    }

    /* JADX INFO: renamed from: getExpanded$app_release, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    public final void setExpanded$app_release(boolean z) {
        this.expanded = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getClosing$app_release() {
        return ((Boolean) this.closing.getValue()).booleanValue();
    }

    public final void setClosing$app_release(boolean z) {
        this.closing.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getCardOut$app_release() {
        return ((Boolean) this.cardOut.getValue()).booleanValue();
    }

    public final void setCardOut$app_release(boolean z) {
        this.cardOut.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: getAnchorY$app_release, reason: from getter */
    public final int getAnchorY() {
        return this.anchorY;
    }

    public final void setAnchorY$app_release(int i) {
        this.anchorY = i;
    }

    public final int getCardTop$app_release() {
        return this.cardTop.getIntValue();
    }

    public final void setCardTop$app_release(int i) {
        this.cardTop.setIntValue(i);
    }

    /* JADX INFO: renamed from: getPreviewKey$app_release, reason: from getter */
    public final String getPreviewKey() {
        return this.previewKey;
    }

    public final void setPreviewKey$app_release(String str) {
        this.previewKey = str;
    }

    /* JADX INFO: renamed from: getPreviewJob$app_release, reason: from getter */
    public final Job getPreviewJob() {
        return this.previewJob;
    }

    public final void setPreviewJob$app_release(Job job) {
        this.previewJob = job;
    }

    /* JADX INFO: renamed from: getBarFraction$app_release, reason: from getter */
    public final float getBarFraction() {
        return this.barFraction;
    }

    public final void setBarFraction$app_release(float f) {
        this.barFraction = f;
    }

    /* JADX INFO: renamed from: getDragging$app_release, reason: from getter */
    public final boolean getDragging() {
        return this.dragging;
    }

    public final void setDragging$app_release(boolean z) {
        this.dragging = z;
    }

    /* JADX INFO: renamed from: getDragStartX$app_release, reason: from getter */
    public final int getDragStartX() {
        return this.dragStartX;
    }

    public final void setDragStartX$app_release(int i) {
        this.dragStartX = i;
    }

    /* JADX INFO: renamed from: getDragStartY$app_release, reason: from getter */
    public final int getDragStartY() {
        return this.dragStartY;
    }

    public final void setDragStartY$app_release(int i) {
        this.dragStartY = i;
    }

    /* JADX INFO: renamed from: getPlacedY$app_release, reason: from getter */
    public final int getPlacedY() {
        return this.placedY;
    }

    public final void setPlacedY$app_release(int i) {
        this.placedY = i;
    }

    /* JADX INFO: renamed from: getCardY$app_release, reason: from getter */
    public final int getCardY() {
        return this.cardY;
    }

    public final void setCardY$app_release(int i) {
        this.cardY = i;
    }

    /* JADX INFO: renamed from: getSnap$app_release, reason: from getter */
    public final ValueAnimator getSnap() {
        return this.snap;
    }

    public final void setSnap$app_release(ValueAnimator valueAnimator) {
        this.snap = valueAnimator;
    }

    /* JADX INFO: renamed from: getWindow$app_release, reason: from getter */
    public final OverlayWindow getWindow() {
        return this.window;
    }

    public final void setWindow$app_release(OverlayWindow overlayWindow) {
        this.window = overlayWindow;
    }

    /* JADX INFO: renamed from: getCardWindow$app_release, reason: from getter */
    public final OverlayWindow getCardWindow() {
        return this.cardWindow;
    }

    public final void setCardWindow$app_release(OverlayWindow overlayWindow) {
        this.cardWindow = overlayWindow;
    }

    /* JADX INFO: renamed from: getPanelWindow$app_release, reason: from getter */
    public final OverlayWindow getPanelWindow() {
        return this.panelWindow;
    }

    public final void setPanelWindow$app_release(OverlayWindow overlayWindow) {
        this.panelWindow = overlayWindow;
    }

    /* JADX INFO: renamed from: getWindowOn$app_release, reason: from getter */
    public final ScreenAccessibility getWindowOn() {
        return this.windowOn;
    }

    public final void setWindowOn$app_release(ScreenAccessibility screenAccessibility) {
        this.windowOn = screenAccessibility;
    }

    /* JADX INFO: renamed from: getFailedOn$app_release, reason: from getter */
    public final ScreenAccessibility getFailedOn() {
        return this.failedOn;
    }

    public final void setFailedOn$app_release(ScreenAccessibility screenAccessibility) {
        this.failedOn = screenAccessibility;
    }

    /* JADX INFO: renamed from: getTick$app_release, reason: from getter */
    public final Job getTick() {
        return this.tick;
    }

    public final void setTick$app_release(Job job) {
        this.tick = job;
    }

    public final MutableStateFlow<Integer> getTicks$app_release() {
        return this.ticks;
    }

    /* JADX INFO: renamed from: getLast$app_release, reason: from getter */
    public final Snapshot getLast() {
        return this.last;
    }

    public final void setLast$app_release(Snapshot snapshot) {
        this.last = snapshot;
    }

    public final MutableStateFlow<Boolean> get_showing$app_release() {
        return this._showing;
    }

    public final StateFlow<Boolean> getShowing() {
        return this.showing;
    }

    public final void start() {
        DeviceStateWatcher deviceStateWatcher = new DeviceStateWatcher(this.context, new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(CapsuleController.start$lambda$3(((Integer) obj).intValue()));
            }
        });
        Flow flowCombine = FlowKt.combine(this.flags.capsuleModeChanges(), this.flags.quitChanges(), new CapsuleController$start$mode$1(null));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(flowCombine, deviceStateWatcher, FlowKt.transformLatest(FlowKt.combine(this.flags.capsuleHideFullscreenChanges(), ScreenAccessibility.INSTANCE.getInstance(), flowCombine, new CapsuleController$start$fullscreen$1(null)), new CapsuleController$start$$inlined$flatMapLatest$1(null)), null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass4(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass5(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass6(null), 3, null);
        this.context.registerComponentCallbacks(new ComponentCallbacks() { // from class: com.wangzan101.mika.capsule.CapsuleController.start.7
            @Override // android.content.ComponentCallbacks
            @Deprecated(message = "Deprecated in Java")
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                CapsuleController.this.resetTaps$app_release();
                CapsuleController.this.setCardImeTop$app_release(null);
                CapsuleLayoutKt.place(CapsuleController.this);
                BuildersKt__Builders_commonKt.launch$default(CapsuleController.this.getScope(), null, null, new CapsuleController$start$7$onConfigurationChanged$1(CapsuleController.this, null), 3, null);
            }
        });
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$1", f = "CapsuleController.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<Boolean> $fullscreen;
        final /* synthetic */ Flow<CapsuleMode> $mode;
        final /* synthetic */ DeviceStateWatcher $screen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Flow<? extends CapsuleMode> flow, DeviceStateWatcher deviceStateWatcher, Flow<Boolean> flow2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mode = flow;
            this.$screen = deviceStateWatcher;
            this.$fullscreen = flow2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleController.this.new AnonymousClass1(this.$mode, this.$screen, this.$fullscreen, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.combine(FlowKt.flowCombine(FlowKt.combine(CapsuleController.this.runs$app_release(), FlowKt.combine(this.$mode, CapsuleController.this.getFlags().capsuleIdleOpacityChanges(), CapsuleController.this.getFlags().capsuleHideAtEdgeChanges(), CapsuleController.this.getFlags().capsuleCardScaleChanges(), new C01781(null)), CapsuleController.this.getForeground().getVisible(), this.$screen.getLocked(), ScreenAccessibility.INSTANCE.getInstance(), new AnonymousClass2(null)), this.$fullscreen, new AnonymousClass3(null)), CapsuleController.this.getTicks$app_release(), CapsuleController.this.getKeeper$app_release().getPage(), NoticeHintList.INSTANCE.unseenCount(CapsuleController.this.getContext()), new AnonymousClass4(null)).collect(new AnonymousClass5(CapsuleController.this), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CapsuleController.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CapsuleController$RenderSettings;", "m", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "opacity", "Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "hideAtEdge", "", "cardScale", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$1$1", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01781 extends SuspendLambda implements Function5<CapsuleMode, CapsuleIdleOpacity, Boolean, CapsuleCardScale, Continuation<? super RenderSettings>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ Object L$2;
            /* synthetic */ boolean Z$0;
            int label;

            C01781(Continuation<? super C01781> continuation) {
                super(5, continuation);
            }

            public final Object invoke(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, boolean z, CapsuleCardScale capsuleCardScale, Continuation<? super RenderSettings> continuation) {
                C01781 c01781 = new C01781(continuation);
                c01781.L$0 = capsuleMode;
                c01781.L$1 = capsuleIdleOpacity;
                c01781.Z$0 = z;
                c01781.L$2 = capsuleCardScale;
                return c01781.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Object invoke(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Boolean bool, CapsuleCardScale capsuleCardScale, Continuation<? super RenderSettings> continuation) {
                return invoke(capsuleMode, capsuleIdleOpacity, bool.booleanValue(), capsuleCardScale, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new RenderSettings((CapsuleMode) this.L$0, (CapsuleIdleOpacity) this.L$1, this.Z$0, (CapsuleCardScale) this.L$2);
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleController.kt */
        @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;", "r", "", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "settings", "Lcom/wangzan101/mika/capsule/CapsuleController$RenderSettings;", "f", "", "l", "a", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$1$2", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function6<List<? extends CapsuleRun>, RenderSettings, Boolean, Boolean, ScreenAccessibility, Continuation<? super Snapshot>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            /* synthetic */ Object L$2;
            /* synthetic */ boolean Z$0;
            /* synthetic */ boolean Z$1;
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(6, continuation);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Object invoke(List<? extends CapsuleRun> list, RenderSettings renderSettings, Boolean bool, Boolean bool2, ScreenAccessibility screenAccessibility, Continuation<? super Snapshot> continuation) {
                return invoke((List<CapsuleRun>) list, renderSettings, bool.booleanValue(), bool2.booleanValue(), screenAccessibility, continuation);
            }

            public final Object invoke(List<CapsuleRun> list, RenderSettings renderSettings, boolean z, boolean z2, ScreenAccessibility screenAccessibility, Continuation<? super Snapshot> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = list;
                anonymousClass2.L$1 = renderSettings;
                anonymousClass2.Z$0 = z;
                anonymousClass2.Z$1 = z2;
                anonymousClass2.L$2 = screenAccessibility;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list = (List) this.L$0;
                RenderSettings renderSettings = (RenderSettings) this.L$1;
                boolean z = this.Z$0;
                boolean z2 = this.Z$1;
                ScreenAccessibility screenAccessibility = (ScreenAccessibility) this.L$2;
                return new Snapshot(list, renderSettings.getMode(), z, z2, screenAccessibility, null, renderSettings.getOpacity(), 0, renderSettings.getCardScale(), renderSettings.getHideAtEdge(), false, 1184, null);
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleController.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;", "s", "full", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$1$3", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function3<Snapshot, Boolean, Continuation<? super Snapshot>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
            }

            public final Object invoke(Snapshot snapshot, boolean z, Continuation<? super Snapshot> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.L$0 = snapshot;
                anonymousClass3.Z$0 = z;
                return anonymousClass3.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Snapshot snapshot, Boolean bool, Continuation<? super Snapshot> continuation) {
                return invoke(snapshot, bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Snapshot.copy$default((Snapshot) this.L$0, null, null, false, false, null, null, null, 0, null, false, this.Z$0, 1023, null);
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleController.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;", "s", "<unused var>", "", AppsAfterTask.KEY_KEPT, "Lcom/wangzan101/mika/cap/web/KeptPage;", "notices"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$1$4", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function5<Snapshot, Integer, KeptPage, Integer, Continuation<? super Snapshot>, Object> {
            /* synthetic */ int I$0;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
                super(5, continuation);
            }

            public final Object invoke(Snapshot snapshot, int i, KeptPage keptPage, int i2, Continuation<? super Snapshot> continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
                anonymousClass4.L$0 = snapshot;
                anonymousClass4.L$1 = keptPage;
                anonymousClass4.I$0 = i2;
                return anonymousClass4.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Object invoke(Snapshot snapshot, Integer num, KeptPage keptPage, Integer num2, Continuation<? super Snapshot> continuation) {
                return invoke(snapshot, num.intValue(), keptPage, num2.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Snapshot.copy$default((Snapshot) this.L$0, null, null, false, false, null, (KeptPage) this.L$1, null, this.I$0, null, false, false, 1887, null);
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleController.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass5 implements FlowCollector, FunctionAdapter {
            final /* synthetic */ CapsuleController $tmp0;

            AnonymousClass5(CapsuleController capsuleController) {
                this.$tmp0 = capsuleController;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.$tmp0, CapsuleRenderKt.class, "render", "render(Lcom/wangzan101/mika/capsule/CapsuleController;Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;)V", 5);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            public final Object emit(Snapshot snapshot, Continuation<? super Unit> continuation) {
                Object objInvokeSuspend$render = AnonymousClass1.invokeSuspend$render(this.$tmp0, snapshot, continuation);
                return objInvokeSuspend$render == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$render : Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((Snapshot) obj, (Continuation<? super Unit>) continuation);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$render(CapsuleController capsuleController, Snapshot snapshot, Continuation continuation) {
            CapsuleRenderKt.render(capsuleController, snapshot);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$2", f = "CapsuleController.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(CapsuleController capsuleController) {
            return capsuleController.getTalk().getActive();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CapsuleController capsuleController = CapsuleController.this;
                Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleController$start$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(CapsuleController.AnonymousClass2.invokeSuspend$lambda$0(capsuleController));
                    }
                });
                final CapsuleController capsuleController2 = CapsuleController.this;
                this.label = 1;
                if (flowSnapshotFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleController.start.2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        CapsuleRenderKt.syncPanelWindow(capsuleController2);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$3", f = "CapsuleController.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleController.this.new AnonymousClass3(continuation);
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
                Context applicationContext = CapsuleController.this.getContext().getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                StateFlow<List<QueuedFollowUp>> changes = ((MikaApp) applicationContext).getFollowUpQueue().getChanges();
                final CapsuleController capsuleController = CapsuleController.this;
                this.label = 1;
                if (changes.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleController.start.3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<QueuedFollowUp>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<QueuedFollowUp> list, Continuation<? super Unit> continuation) {
                        capsuleController.setFollowUps$app_release(list);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$4", f = "CapsuleController.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleController.this.new AnonymousClass4(continuation);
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
                StateFlow<Set<String>> summarizing = CapsuleController.this.getTasks().getSummarizing();
                final CapsuleController capsuleController = CapsuleController.this;
                this.label = 1;
                if (summarizing.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleController.start.4.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Set<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                        String threadOf = capsuleController.getThreadOf();
                        if (threadOf != null) {
                            CapsuleThreadOpsKt.loadPast(capsuleController, threadOf);
                        }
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

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$5, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$5", f = "CapsuleController.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleController.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleController.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
            final /* synthetic */ CapsuleController $tmp0;

            AnonymousClass1(CapsuleController capsuleController) {
                this.$tmp0 = capsuleController;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.$tmp0, CapsuleRenderKt.class, "forget", "forget(Lcom/wangzan101/mika/capsule/CapsuleController;Ljava/lang/String;)V", 5);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((String) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(String str, Continuation<? super Unit> continuation) {
                Object objInvokeSuspend$forget = AnonymousClass5.invokeSuspend$forget(this.$tmp0, str, continuation);
                return objInvokeSuspend$forget == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$forget : Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$forget(CapsuleController capsuleController, String str, Continuation continuation) {
            CapsuleRenderKt.forget(capsuleController, str);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (ConversationStore.INSTANCE.shared(CapsuleController.this.getContext()).getDeletions().collect(new AnonymousClass1(CapsuleController.this), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$6, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$start$6", f = "CapsuleController.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleController.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationStore conversationStoreShared = ConversationStore.INSTANCE.shared(CapsuleController.this.getContext());
                this.label = 1;
                if (conversationStoreShared.getChanges().collect(new AnonymousClass1(CapsuleController.this, conversationStoreShared), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$start$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: CapsuleController.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ ConversationStore $store;
            final /* synthetic */ CapsuleController this$0;

            AnonymousClass1(CapsuleController capsuleController, ConversationStore conversationStore) {
                this.this$0 = capsuleController;
                this.$store = conversationStore;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((String) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object emit(String str, Continuation<? super Unit> continuation) {
                CapsuleController$start$6$1$emit$1 capsuleController$start$6$1$emit$1;
                if (continuation instanceof CapsuleController$start$6$1$emit$1) {
                    capsuleController$start$6$1$emit$1 = (CapsuleController$start$6$1$emit$1) continuation;
                    if ((capsuleController$start$6$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        capsuleController$start$6$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        capsuleController$start$6$1$emit$1 = new CapsuleController$start$6$1$emit$1(this, continuation);
                    }
                } else {
                    capsuleController$start$6$1$emit$1 = new CapsuleController$start$6$1$emit$1(this, continuation);
                }
                Object objWithContext = capsuleController$start$6$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = capsuleController$start$6$1$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(objWithContext);
                    if (!Intrinsics.areEqual(str, this.this$0.getThreadOf())) {
                        return Unit.INSTANCE;
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    CapsuleController$start$6$1$title$1 capsuleController$start$6$1$title$1 = new CapsuleController$start$6$1$title$1(this.$store, str, null);
                    capsuleController$start$6$1$emit$1.L$0 = str;
                    capsuleController$start$6$1$emit$1.label = 1;
                    objWithContext = BuildersKt.withContext(io2, capsuleController$start$6$1$title$1, capsuleController$start$6$1$emit$1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) capsuleController$start$6$1$emit$1.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                }
                String str2 = (String) objWithContext;
                if (Intrinsics.areEqual(str, this.this$0.getThreadOf()) && !Intrinsics.areEqual(str2, this.this$0.getPastTitle())) {
                    this.this$0.setPastTitle$app_release(str2);
                    CapsuleThreadOpsKt.rebuildThread(this.this$0);
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void stopNow() {
        setQuitConfirm$app_release(false);
        CapsuleRenderKt.hide(this);
    }

    public final void resume() {
        setQuitConfirm$app_release(false);
        CapsuleRenderKt.refresh(this);
    }

    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleController$RenderSettings;", "", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "opacity", "Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "hideAtEdge", "", "cardScale", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "<init>", "(Lcom/wangzan101/mika/capsule/CapsuleMode;Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;ZLcom/wangzan101/mika/capsule/CapsuleCardScale;)V", "getMode", "()Lcom/wangzan101/mika/capsule/CapsuleMode;", "getOpacity", "()Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "getHideAtEdge", "()Z", "getCardScale", "()Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RenderSettings {
        public static final int $stable = 0;
        private final CapsuleCardScale cardScale;
        private final boolean hideAtEdge;
        private final CapsuleMode mode;
        private final CapsuleIdleOpacity opacity;

        public static /* synthetic */ RenderSettings copy$default(RenderSettings renderSettings, CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, boolean z, CapsuleCardScale capsuleCardScale, int i, Object obj) {
            if ((i & 1) != 0) {
                capsuleMode = renderSettings.mode;
            }
            if ((i & 2) != 0) {
                capsuleIdleOpacity = renderSettings.opacity;
            }
            if ((i & 4) != 0) {
                z = renderSettings.hideAtEdge;
            }
            if ((i & 8) != 0) {
                capsuleCardScale = renderSettings.cardScale;
            }
            return renderSettings.copy(capsuleMode, capsuleIdleOpacity, z, capsuleCardScale);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CapsuleMode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CapsuleIdleOpacity getOpacity() {
            return this.opacity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHideAtEdge() {
            return this.hideAtEdge;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CapsuleCardScale getCardScale() {
            return this.cardScale;
        }

        public final RenderSettings copy(CapsuleMode mode, CapsuleIdleOpacity opacity, boolean hideAtEdge, CapsuleCardScale cardScale) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(opacity, "opacity");
            Intrinsics.checkNotNullParameter(cardScale, "cardScale");
            return new RenderSettings(mode, opacity, hideAtEdge, cardScale);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RenderSettings)) {
                return false;
            }
            RenderSettings renderSettings = (RenderSettings) other;
            return this.mode == renderSettings.mode && this.opacity == renderSettings.opacity && this.hideAtEdge == renderSettings.hideAtEdge && this.cardScale == renderSettings.cardScale;
        }

        public int hashCode() {
            return (((((this.mode.hashCode() * 31) + this.opacity.hashCode()) * 31) + Boolean.hashCode(this.hideAtEdge)) * 31) + this.cardScale.hashCode();
        }

        public String toString() {
            return "RenderSettings(mode=" + this.mode + ", opacity=" + this.opacity + ", hideAtEdge=" + this.hideAtEdge + ", cardScale=" + this.cardScale + ")";
        }

        public RenderSettings(CapsuleMode mode, CapsuleIdleOpacity opacity, boolean z, CapsuleCardScale cardScale) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(opacity, "opacity");
            Intrinsics.checkNotNullParameter(cardScale, "cardScale");
            this.mode = mode;
            this.opacity = opacity;
            this.hideAtEdge = z;
            this.cardScale = cardScale;
        }

        public final CapsuleMode getMode() {
            return this.mode;
        }

        public final CapsuleIdleOpacity getOpacity() {
            return this.opacity;
        }

        public final boolean getHideAtEdge() {
            return this.hideAtEdge;
        }

        public final CapsuleCardScale getCardScale() {
            return this.cardScale;
        }
    }

    /* JADX INFO: compiled from: CapsuleController.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Bu\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\t\u00103\u001a\u00020\u0013HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\u0081\u0001\u00106\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\bHÆ\u0001J\u0013\u00107\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0011HÖ\u0001J\t\u0010:\u001a\u00020;HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001d¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleController$Snapshot;", "", "runs", "", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "mikaInForeground", "", "locked", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", AppsAfterTask.KEY_KEPT, "Lcom/wangzan101/mika/cap/web/KeptPage;", "opacity", "Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "notices", "", "cardScale", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "hideAtEdge", "fullscreen", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/capsule/CapsuleMode;ZZLcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;Lcom/wangzan101/mika/cap/web/KeptPage;Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;ILcom/wangzan101/mika/capsule/CapsuleCardScale;ZZ)V", "getRuns", "()Ljava/util/List;", "getMode", "()Lcom/wangzan101/mika/capsule/CapsuleMode;", "getMikaInForeground", "()Z", "getLocked", "getService", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "getKept", "()Lcom/wangzan101/mika/cap/web/KeptPage;", "getOpacity", "()Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "getNotices", "()I", "getCardScale", "()Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "getHideAtEdge", "getFullscreen", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        public static final int $stable = 8;
        private final CapsuleCardScale cardScale;
        private final boolean fullscreen;
        private final boolean hideAtEdge;
        private final KeptPage kept;
        private final boolean locked;
        private final boolean mikaInForeground;
        private final CapsuleMode mode;
        private final int notices;
        private final CapsuleIdleOpacity opacity;
        private final List<CapsuleRun> runs;
        private final ScreenAccessibility service;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, List list, CapsuleMode capsuleMode, boolean z, boolean z2, ScreenAccessibility screenAccessibility, KeptPage keptPage, CapsuleIdleOpacity capsuleIdleOpacity, int i, CapsuleCardScale capsuleCardScale, boolean z3, boolean z4, int i2, Object obj) {
            return snapshot.copy((i2 & 1) != 0 ? snapshot.runs : list, (i2 & 2) != 0 ? snapshot.mode : capsuleMode, (i2 & 4) != 0 ? snapshot.mikaInForeground : z, (i2 & 8) != 0 ? snapshot.locked : z2, (i2 & 16) != 0 ? snapshot.service : screenAccessibility, (i2 & 32) != 0 ? snapshot.kept : keptPage, (i2 & 64) != 0 ? snapshot.opacity : capsuleIdleOpacity, (i2 & 128) != 0 ? snapshot.notices : i, (i2 & 256) != 0 ? snapshot.cardScale : capsuleCardScale, (i2 & 512) != 0 ? snapshot.hideAtEdge : z3, (i2 & 1024) != 0 ? snapshot.fullscreen : z4);
        }

        public final List<CapsuleRun> component1() {
            return this.runs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getHideAtEdge() {
            return this.hideAtEdge;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getFullscreen() {
            return this.fullscreen;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CapsuleMode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getMikaInForeground() {
            return this.mikaInForeground;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getLocked() {
            return this.locked;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ScreenAccessibility getService() {
            return this.service;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final KeptPage getKept() {
            return this.kept;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final CapsuleIdleOpacity getOpacity() {
            return this.opacity;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getNotices() {
            return this.notices;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final CapsuleCardScale getCardScale() {
            return this.cardScale;
        }

        public final Snapshot copy(List<CapsuleRun> runs, CapsuleMode mode, boolean mikaInForeground, boolean locked, ScreenAccessibility service, KeptPage kept, CapsuleIdleOpacity opacity, int notices, CapsuleCardScale cardScale, boolean hideAtEdge, boolean fullscreen) {
            Intrinsics.checkNotNullParameter(runs, "runs");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(opacity, "opacity");
            Intrinsics.checkNotNullParameter(cardScale, "cardScale");
            return new Snapshot(runs, mode, mikaInForeground, locked, service, kept, opacity, notices, cardScale, hideAtEdge, fullscreen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.runs, snapshot.runs) && this.mode == snapshot.mode && this.mikaInForeground == snapshot.mikaInForeground && this.locked == snapshot.locked && Intrinsics.areEqual(this.service, snapshot.service) && Intrinsics.areEqual(this.kept, snapshot.kept) && this.opacity == snapshot.opacity && this.notices == snapshot.notices && this.cardScale == snapshot.cardScale && this.hideAtEdge == snapshot.hideAtEdge && this.fullscreen == snapshot.fullscreen;
        }

        public int hashCode() {
            int iHashCode = ((((((this.runs.hashCode() * 31) + this.mode.hashCode()) * 31) + Boolean.hashCode(this.mikaInForeground)) * 31) + Boolean.hashCode(this.locked)) * 31;
            ScreenAccessibility screenAccessibility = this.service;
            int iHashCode2 = (iHashCode + (screenAccessibility == null ? 0 : screenAccessibility.hashCode())) * 31;
            KeptPage keptPage = this.kept;
            return ((((((((((iHashCode2 + (keptPage != null ? keptPage.hashCode() : 0)) * 31) + this.opacity.hashCode()) * 31) + Integer.hashCode(this.notices)) * 31) + this.cardScale.hashCode()) * 31) + Boolean.hashCode(this.hideAtEdge)) * 31) + Boolean.hashCode(this.fullscreen);
        }

        public String toString() {
            return "Snapshot(runs=" + this.runs + ", mode=" + this.mode + ", mikaInForeground=" + this.mikaInForeground + ", locked=" + this.locked + ", service=" + this.service + ", kept=" + this.kept + ", opacity=" + this.opacity + ", notices=" + this.notices + ", cardScale=" + this.cardScale + ", hideAtEdge=" + this.hideAtEdge + ", fullscreen=" + this.fullscreen + ")";
        }

        public Snapshot(List<CapsuleRun> runs, CapsuleMode mode, boolean z, boolean z2, ScreenAccessibility screenAccessibility, KeptPage keptPage, CapsuleIdleOpacity opacity, int i, CapsuleCardScale cardScale, boolean z3, boolean z4) {
            Intrinsics.checkNotNullParameter(runs, "runs");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(opacity, "opacity");
            Intrinsics.checkNotNullParameter(cardScale, "cardScale");
            this.runs = runs;
            this.mode = mode;
            this.mikaInForeground = z;
            this.locked = z2;
            this.service = screenAccessibility;
            this.kept = keptPage;
            this.opacity = opacity;
            this.notices = i;
            this.cardScale = cardScale;
            this.hideAtEdge = z3;
            this.fullscreen = z4;
        }

        public final boolean getLocked() {
            return this.locked;
        }

        public final boolean getMikaInForeground() {
            return this.mikaInForeground;
        }

        public final CapsuleMode getMode() {
            return this.mode;
        }

        public final List<CapsuleRun> getRuns() {
            return this.runs;
        }

        public final ScreenAccessibility getService() {
            return this.service;
        }

        public final KeptPage getKept() {
            return this.kept;
        }

        public /* synthetic */ Snapshot(List list, CapsuleMode capsuleMode, boolean z, boolean z2, ScreenAccessibility screenAccessibility, KeptPage keptPage, CapsuleIdleOpacity capsuleIdleOpacity, int i, CapsuleCardScale capsuleCardScale, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, capsuleMode, z, z2, screenAccessibility, (i2 & 32) != 0 ? null : keptPage, (i2 & 64) != 0 ? CapsuleIdleOpacity.INSTANCE.getDEFAULT() : capsuleIdleOpacity, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? CapsuleCardScale.INSTANCE.getDEFAULT() : capsuleCardScale, (i2 & 512) != 0 ? false : z3, (i2 & 1024) != 0 ? false : z4);
        }

        public final CapsuleIdleOpacity getOpacity() {
            return this.opacity;
        }

        public final int getNotices() {
            return this.notices;
        }

        public final CapsuleCardScale getCardScale() {
            return this.cardScale;
        }

        public final boolean getHideAtEdge() {
            return this.hideAtEdge;
        }

        public final boolean getFullscreen() {
            return this.fullscreen;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.List] */
    public final Flow<List<CapsuleRun>> runs$app_release() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.emptyList();
        return FlowKt.transformLatest(this.tasks.getRuns(), new CapsuleController$runs$$inlined$flatMapLatest$1(null, objectRef, this));
    }

    public final Exchange exchange$app_release(TaskRun r, TaskState s, List<RunEvent.Activity> acts) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(acts, "acts");
        Exchange exchange = this.exchanges.get(r.getKey());
        if (exchange == null) {
            exchange = new Exchange(r.getGoal(), CollectionsKt.emptyList(), ExchangeStatus.Working.INSTANCE, true, null, false, null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435440, null);
        }
        Exchange exchange2 = exchange;
        Exchange exchangeReduce$app_release = ChatViewModel.INSTANCE.reduce$app_release(exchange2.copy((268402687 & 1) != 0 ? exchange2.goal : null, (268402687 & 2) != 0 ? exchange2.steps : null, (268402687 & 4) != 0 ? exchange2.status : null, (268402687 & 8) != 0 ? exchange2.live : false, (268402687 & 16) != 0 ? exchange2.runId : null, (268402687 & 32) != 0 ? exchange2.waitingForModel : false, (268402687 & 64) != 0 ? exchange2.draft : null, (268402687 & 128) != 0 ? exchange2.memoryNotes : null, (268402687 & 256) != 0 ? exchange2.usedMemory : null, (268402687 & 512) != 0 ? exchange2.skillNotes : null, (268402687 & 1024) != 0 ? exchange2.files : null, (268402687 & 2048) != 0 ? exchange2.audios : null, (268402687 & 4096) != 0 ? exchange2.photos : null, (268402687 & 8192) != 0 ? exchange2.startedAt : 0L, (268402687 & 16384) != 0 ? exchange2.elapsedMs : null, (32768 & 268402687) != 0 ? exchange2.activities : acts, (268402687 & 65536) != 0 ? exchange2.notes : null, (268402687 & 131072) != 0 ? exchange2.line : null, (268402687 & 262144) != 0 ? exchange2.steers : null, (268402687 & 524288) != 0 ? exchange2.keptPage : null, (268402687 & 1048576) != 0 ? exchange2.keptPageClosed : null, (268402687 & 2097152) != 0 ? exchange2.stepActions : null, (268402687 & 4194304) != 0 ? exchange2.goals : null, (268402687 & 8388608) != 0 ? exchange2.deskReply : null, (268402687 & 16777216) != 0 ? exchange2.deskTasks : null, (268402687 & 33554432) != 0 ? exchange2.deskTool : null, (268402687 & 67108864) != 0 ? exchange2.callId : null, (268402687 & 134217728) != 0 ? exchange2.atMs : null), s, new CapsuleController$exchange$1(this), new CapsuleController$exchange$2(getToolLabels$app_release()));
        this.exchanges.put(r.getKey(), exchangeReduce$app_release);
        return exchangeReduce$app_release;
    }

    public final void yieldToTeaching() {
        if (this.expanded) {
            CapsuleGesturesKt.collapse(this);
        }
    }

    /* JADX INFO: renamed from: getCardDrag$app_release, reason: from getter */
    public final OverlayDrag getCardDrag() {
        return this.cardDrag;
    }

    /* JADX INFO: renamed from: getDrag$app_release, reason: from getter */
    public final OverlayDrag getDrag() {
        return this.drag;
    }

    /* JADX INFO: renamed from: getTalkHold$app_release, reason: from getter */
    public final OverlayHold getTalkHold() {
        return this.talkHold;
    }

    /* JADX INFO: renamed from: getActions$app_release, reason: from getter */
    public final CardActions getActions() {
        return this.actions;
    }

    public final int dp$app_release(int v) {
        return (int) TypedValue.applyDimension(1, v, this.context.getResources().getDisplayMetrics());
    }
}
