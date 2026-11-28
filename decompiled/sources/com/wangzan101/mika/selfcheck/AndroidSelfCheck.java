package com.wangzan101.mika.selfcheck;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.WebViewCompat;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.a11y.SystemPickers;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.display.FrameMath;
import com.wangzan101.mika.cap.phone.display.LazyDisplay;
import com.wangzan101.mika.cap.phone.setup.DeveloperSettings;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.phone.shell.ShellBinding;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.WebHost;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.cap.web.WebTabPool;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.sandbox.CommandResult;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.cap.web.NavResult;
import com.wangzan101.mika.core.cap.web.PageText;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.device.shell.PhoneSetupFlow;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.selfcheck.Advice;
import com.wangzan101.mika.core.selfcheck.CheckOutcome;
import com.wangzan101.mika.core.selfcheck.CheckStatus;
import com.wangzan101.mika.core.selfcheck.DeviceFacts;
import com.wangzan101.mika.core.selfcheck.SelfCheck;
import com.wangzan101.mika.core.selfcheck.SelfCheckPort;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.AccessibilityState;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.BooleanUtils;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u0000 \u007f2\u00020\u0001:\u0003}~\u007fB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010 \u001a\u00020\"H\u0096@¢\u0006\u0002\u0010#J8\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00052\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020%0)H\u0080@¢\u0006\u0004\b*\u0010+JJ\u0010,\u001a\u00020'2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u00052\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020%0/2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020%0)H\u0082@¢\u0006\u0002\u00100J\b\u00101\u001a\u00020!H\u0002J\u000e\u00102\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u00103\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\b\u00104\u001a\u00020\u0018H\u0002J\u000e\u00105\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u00106\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u00107\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ.\u00108\u001a\u00020'2\u0006\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010?J\u000e\u0010@\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u0010A\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u0010B\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u0010C\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u0010D\u001a\u00020!H\u0082@¢\u0006\u0002\u0010\u001fJ\u000e\u0010E\u001a\u00020%H\u0096@¢\u0006\u0002\u0010\u001fJ\b\u0010F\u001a\u00020GH\u0002J\u0017\u0010H\u001a\u0004\u0018\u00010\u00182\u0006\u0010I\u001a\u00020\u0010H\u0002¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\u00020%2\u0006\u0010I\u001a\u00020\u00102\u0006\u0010L\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010MJ\u001a\u0010N\u001a\u0004\u0018\u00010\u001c2\u0006\u0010I\u001a\u00020\u00102\u0006\u0010O\u001a\u00020\u0018H\u0002J\u0018\u0010P\u001a\u00020'2\u0006\u0010I\u001a\u00020\u00102\u0006\u0010O\u001a\u00020\u0018H\u0002J\u0018\u0010Q\u001a\u0004\u0018\u00010R2\u0006\u0010S\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010TJ\u0017\u0010U\u001a\u0004\u0018\u00010\u00182\u0006\u0010S\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010VJ6\u0010W\u001a\u00020'2\b\b\u0002\u0010X\u001a\u00020Y2\u001c\u0010Z\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0[\u0012\u0006\u0012\u0004\u0018\u00010\\0/H\u0082@¢\u0006\u0002\u0010]J\u0012\u0010^\u001a\u0004\u0018\u00010=2\u0006\u0010_\u001a\u00020=H\u0002J\u0016\u0010`\u001a\u0004\u0018\u00010;*\u00020=2\u0006\u0010a\u001a\u00020\u001cH\u0002J\u0012\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001c0c*\u00020=H\u0002J\u0010\u0010d\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020=H\u0002J\u0010\u0010e\u001a\u00020'2\u0006\u0010f\u001a\u00020\u001cH\u0002J\u0010\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020\u0018H\u0002J\u0013\u0010u\u001a\u0004\u0018\u00010\u0018*\u00020;H\u0002¢\u0006\u0002\u0010vJ\u0010\u0010w\u001a\u00020\u001c2\u0006\u0010x\u001a\u00020yH\u0002J\u0010\u0010z\u001a\u00020\u001c2\u0006\u0010{\u001a\u00020|H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \n*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010j\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bk\u0010lR\u001b\u0010o\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010n\u001a\u0004\bp\u0010lR\u001b\u0010r\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010n\u001a\u0004\bs\u0010l¨\u0006\u0080\u0001"}, d2 = {"Lcom/wangzan101/mika/selfcheck/AndroidSelfCheck;", "Lcom/wangzan101/mika/core/selfcheck/SelfCheckPort;", "context", "Landroid/content/Context;", NotificationCompat.CATEGORY_STATUS, "Lkotlin/Function0;", "Lcom/wangzan101/mika/settings/SystemStatus;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "phone", "Lcom/wangzan101/mika/cap/phone/PhoneServices;", "connection", "Lcom/wangzan101/mika/cap/phone/shell/ShellBinding;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "display", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "web", "Lcom/wangzan101/mika/selfcheck/AndroidSelfCheck$Web;", "mainBefore", "", "Ljava/lang/Integer;", "mainChanged", "", "", "facts", "Lcom/wangzan101/mika/core/selfcheck/DeviceFacts;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "check", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;", "Lcom/wangzan101/mika/core/selfcheck/SelfCheck;", "(Lcom/wangzan101/mika/core/selfcheck/SelfCheck;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkScreenOff", "", "taskBusy", "", "report", "Lkotlin/Function2;", "checkScreenOff$app_release", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runScreenOffStages", "valid", RemoteStatus.STARTING, "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "permissions", "helper", "virtualDisplay", "ownFocusFlag", "appLaunch", "screenReading", "actions", "typed", "s", "field", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "snap", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "text", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;Lcom/wangzan101/mika/core/screen/uistate/UiElement;Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "staysAlive", "mainScreen", LazyWebPort.UNAVAILABLE, SandboxGroupKt.SANDBOX, "appCopies", "release", "metrics", "Landroid/util/DisplayMetrics;", "mainTop", "sh", "(Lcom/wangzan101/mika/shell/IMikaShell;)Ljava/lang/Integer;", "sampleMain", "stage", "(Lcom/wangzan101/mika/shell/IMikaShell;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "topPackage", "displayId", "isTestPageOnTop", "awaitFrame", "Landroid/graphics/Bitmap;", "d", "(Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frameHash", "(Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;)Ljava/lang/Integer;", "poll", "timeoutMs", "", "block", "Lkotlin/coroutines/Continuation;", "", "(JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownContent", TaskService.EXTRA_SOURCE, "find", "key", "rows", "", "seen", "systemPackage", "pkg", "numbered", "Lcom/wangzan101/mika/selfcheck/SelfCheckText$Numbered;", "res", "tapsText", "getTapsText", "()Lcom/wangzan101/mika/selfcheck/SelfCheckText$Numbered;", "tapsText$delegate", "Lkotlin/Lazy;", "tickText", "getTickText", "tickText$delegate", "rowText", "getRowText", "rowText$delegate", "number", "(Lcom/wangzan101/mika/core/screen/uistate/UiElement;)Ljava/lang/Integer;", HelperHandoff.KEY_REASON, "r", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "format", "ms", "", "Web", "ScreenOffInterrupted", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSelfCheck implements SelfCheckPort {

    @Deprecated
    public static final long ALIVE_MS = 15000;

    @Deprecated
    public static final long ALIVE_STEP_MS = 500;

    @Deprecated
    public static final String ASCII = "Mika 123";

    @Deprecated
    public static final int BACK_MAX_PRESSES = 5;

    @Deprecated
    public static final int BACK_TRIES = 2;

    @Deprecated
    public static final int BLANK_SPREAD = 8;

    @Deprecated
    public static final String CHINESE = "你好米卡";

    @Deprecated
    public static final long COMMAND_MS = 8000;

    @Deprecated
    public static final int FRAME_TRIES = 20;

    @Deprecated
    public static final long HELPER_WAIT_MS = 10000;

    @Deprecated
    public static final int LATENCY_CALLS = 5;

    @Deprecated
    public static final int MAX_CHARS = 4000;

    @Deprecated
    public static final long PAGE_WAIT_MS = 5000;

    @Deprecated
    public static final long POLL_MS = 100;

    @Deprecated
    public static final int ROOT_UID = 0;

    @Deprecated
    public static final String SANDBOX_WORKSPACE = "self-check";

    @Deprecated
    public static final long SCREEN_OFF_READY_MS = 45000;

    @Deprecated
    public static final long SCREEN_OFF_STAGES_MS = 35000;

    @Deprecated
    public static final long SCREEN_OFF_WAKE_LOCK_MS = 90000;

    @Deprecated
    public static final int SEEN_CHARS = 24;

    @Deprecated
    public static final int SEEN_ELEMENTS = 5;

    @Deprecated
    public static final int SENTINEL = 987654321;

    @Deprecated
    public static final String SETTINGS_IN_USE = "Settings is open on the main screen, so it was not opened";

    @Deprecated
    public static final String SETTINGS_ON_MAIN = "Settings opened on the main screen";

    @Deprecated
    public static final long SETTLE_MS = 2000;

    @Deprecated
    public static final int SHELL_UID = 2000;

    @Deprecated
    public static final long STALL_MS = 3000;

    @Deprecated
    public static final String TASK = "self-check";

    @Deprecated
    public static final long VERIFY_MS = 2000;

    @Deprecated
    public static final String WEB_BUTTON = "#selfcheck-button";

    @Deprecated
    public static final String WEB_CLICKED = "Clicked 1";

    @Deprecated
    public static final String WEB_CLICKED_AR = "عدد النقرات: 1";

    @Deprecated
    public static final String WEB_MARKER = "SELFCHECK-READ-OK";

    @Deprecated
    public static final String WEB_PAGE = "https://appassets.androidplatform.net/assets/selfcheck/page.html";

    @Deprecated
    public static final String WEB_PAGE_AR = "https://appassets.androidplatform.net/assets/selfcheck/page-ar.html";
    private final Context app;
    private volatile ShellBinding connection;
    private volatile AgentDisplay display;
    private Integer mainBefore;
    private final List<String> mainChanged;
    private final PhoneServices phone;

    /* JADX INFO: renamed from: rowText$delegate, reason: from kotlin metadata */
    private final Lazy rowText;
    private volatile AndroidScreen screen;
    private volatile IMikaShell shell;
    private final Function0<SystemStatus> status;

    /* JADX INFO: renamed from: tapsText$delegate, reason: from kotlin metadata */
    private final Lazy tapsText;

    /* JADX INFO: renamed from: tickText$delegate, reason: from kotlin metadata */
    private final Lazy tickText;
    private volatile Web web;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> SETTINGS_SEARCH_IDS = SetsKt.setOf((Object[]) new String[]{"search", "search_icon", "search_action_bar_title", "search_button"});
    private static final Set<String> SETTINGS_SEARCH_LABELS = SetsKt.setOf((Object[]) new String[]{"Search", "Search settings", "搜索", "搜索设置", "搜尋", "搜尋設定"});

    @Deprecated
    public static final String TITLE = "selfcheck_title";

    @Deprecated
    public static final String COUNT = "selfcheck_count";

    @Deprecated
    public static final String BUTTON = "selfcheck_button";

    @Deprecated
    public static final String INPUT = "selfcheck_input";

    @Deprecated
    public static final String TICK = "selfcheck_tick";

    @Deprecated
    public static final String LIST = "selfcheck_list";
    private static final List<String> EXPECTED = CollectionsKt.listOf((Object[]) new String[]{TITLE, COUNT, BUTTON, INPUT, TICK, LIST});

    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/selfcheck/AndroidSelfCheck$ScreenOffInterrupted;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ScreenOffInterrupted extends Exception {
    }

    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SelfCheck.values().length];
            try {
                iArr[SelfCheck.DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelfCheck.PERMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelfCheck.HELPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelfCheck.VIRTUAL_DISPLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SelfCheck.APP_LAUNCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SelfCheck.SCREEN_READING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SelfCheck.ACTIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SelfCheck.STAYS_ALIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SelfCheck.MAIN_SCREEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SelfCheck.BROWSER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SelfCheck.SANDBOX.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SelfCheck.APP_COPIES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AccessibilityState.values().length];
            try {
                iArr2[AccessibilityState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[AccessibilityState.EnabledNotRunning.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[AccessibilityState.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 10, 10, 10, 11, 11}, l = {496, 500, 501, 505, 506, 507, TarConstants.XSTAR_MAGIC_OFFSET, 511, 515, 516, 520, 528}, m = "actions", n = {"s", "sh", "d", "ok", "bad", "snap", "s", "sh", "d", "ok", "bad", "snap", "before", "s", "sh", "d", "ok", "bad", "snap", "s", "sh", "d", "ok", "bad", "snap", "s", "sh", "d", "ok", "bad", "snap", "s", "sh", "d", "ok", "bad", "snap", "s", "sh", "d", "ok", "bad", "snap", "s", "sh", "d", "ok", "bad", "snap", "s", "sh", "d", "ok", "bad", "rowsBefore", "s", "sh", "d", "ok", "bad", "sh", "ok", "bad", "ok", "bad"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.actions(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$appCopies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {}, l = {665}, m = "appCopies", n = {}, s = {})
    static final class C16041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16041(Continuation<? super C16041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.appCopies(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 10, 10}, l = {407, 408, 412, 414, 416, 419, UnixStat.DEFAULT_FILE_PERM, StatusLine.HTTP_MISDIRECTED_REQUEST, 423, 432, 433}, m = "appLaunch", n = {"sh", "d", "sh", "d", "s", "sh", "d", "s", "sh", "d", "s", "sh", "d", "s", "settings", "sh", "d", "s", "settings", "sh", "d", "s", "settings", "onMika", "sh", "d", "s", "onMika", "onMain", "sh", "d", "s", "onMika", "onMain", "sh", "d", "settingsNote", "settingsNote", "again"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C16051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C16051(Continuation<? super C16051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.appLaunch(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$awaitFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0}, l = {718}, m = "awaitFrame", n = {"d"}, s = {"L$0"})
    static final class C16071 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16071(Continuation<? super C16071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.awaitFrame(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$browser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {1, 1, 2, 2, 3, 3, 4, 4}, l = {597, 614, 616, 618, 621, 622}, m = LazyWebPort.UNAVAILABLE, n = {"w", "clickedText", "w", "clickedText", "w", "clickedText", "w", "clickedText"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C16081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16081(Continuation<? super C16081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.browser(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$helper$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {}, l = {357, TaskReportViewModel.TRANSITION_MS}, m = "helper", n = {}, s = {})
    static final class C16101 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16101(Continuation<? super C16101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.helper(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$mainScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0}, l = {585, 586}, m = "mainScreen", n = {"sh", "before"}, s = {"L$0", "I$0"})
    static final class C16121 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16121(Continuation<? super C16121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.mainScreen(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$poll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 1, 1}, l = {736, 737, 739}, m = "poll", n = {"block", "end", "block", "end"}, s = {"L$0", "J$0", "L$0", "J$0"})
    static final class C16131 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16131(Continuation<? super C16131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.poll(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, l = {249, 250, 256, 275, 294, 303}, m = "runScreenOffStages", n = {"valid", RemoteStatus.STARTING, "report", "valid", RemoteStatus.STARTING, "report", "valid", RemoteStatus.STARTING, "report", "sh", "d", "settings", "deviceScreen", "valid", RemoteStatus.STARTING, "report", "sh", "d", "s", "pkg", "valid", RemoteStatus.STARTING, "report", "sh", "d", "s", "pkg", "treeReadable"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"})
    static final class C16151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C16151(Continuation<? super C16151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.runScreenOffStages(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$sampleMain$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0}, l = {704}, m = "sampleMain", n = {"stage", "before"}, s = {"L$0", "I$0"})
    static final class C16191 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16191(Continuation<? super C16191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.sampleMain(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$sandbox$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 1, 1}, l = {646, 648}, m = SandboxGroupKt.SANDBOX, n = {"box", "echo", "echoOk"}, s = {"L$0", "L$0", "I$0"})
    static final class C16201 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16201(Continuation<? super C16201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.sandbox(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$screenReading$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 4}, l = {450, 456, 457, 458, 472}, m = "screenReading", n = {"s", "sh", "d", "s", "sh", "d", "snap", "s", "sh", "d", "snap", "inspected", "d", "snap", "inspected", "content"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0"})
    static final class C16211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16211(Continuation<? super C16211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.screenReading(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$staysAlive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {551, 557, 560, 568}, m = "staysAlive", n = {"s", "d", "s", "d", "prev", RootControl.KEY_START, "lastChange", "s", "d", "prev", "lastTick", "treeLostAt", RootControl.KEY_START, "lastChange", "s", "d", "prev", "lastTick", "treeLostAt", RootControl.KEY_START, "lastChange", MainScreenWatch.KEY_NOW}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "J$2"})
    static final class C16231 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C16231(Continuation<? super C16231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.staysAlive(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$typed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {0, 0, 1, 1, 2, 2}, l = {539, 540, 542, 543}, m = "typed", n = {"s", "text", "s", "text", "s", "text"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C16241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16241(Continuation<? super C16241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.typed(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$virtualDisplay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck", f = "AndroidSelfCheck.kt", i = {}, l = {384}, m = "virtualDisplay", n = {}, s = {})
    static final class C16261 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C16261(Continuation<? super C16261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfCheck.this.virtualDisplay(this);
        }
    }

    public AndroidSelfCheck(Context context, Function0<SystemStatus> status) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        Context app = context.getApplicationContext();
        this.app = app;
        PhoneServices.Companion companion = PhoneServices.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.phone = companion.of(app);
        this.mainChanged = new ArrayList();
        this.tapsText = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSelfCheck.tapsText_delegate$lambda$42(this.f$0);
            }
        });
        this.tickText = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSelfCheck.tickText_delegate$lambda$43(this.f$0);
            }
        });
        this.rowText = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSelfCheck.rowText_delegate$lambda$44(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/selfcheck/AndroidSelfCheck$Web;", "", "host", "Lcom/wangzan101/mika/cap/web/WebHost;", "pool", "Lcom/wangzan101/mika/cap/web/WebTabPool;", "screen", "Lcom/wangzan101/mika/cap/web/WebScreen;", "<init>", "(Lcom/wangzan101/mika/cap/web/WebHost;Lcom/wangzan101/mika/cap/web/WebTabPool;Lcom/wangzan101/mika/cap/web/WebScreen;)V", "getHost", "()Lcom/wangzan101/mika/cap/web/WebHost;", "getPool", "()Lcom/wangzan101/mika/cap/web/WebTabPool;", "getScreen", "()Lcom/wangzan101/mika/cap/web/WebScreen;", AppAfterTask.CLOSE, "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Web {
        private final WebHost host;
        private final WebTabPool pool;
        private final WebScreen screen;

        public Web(WebHost host, WebTabPool pool, WebScreen screen) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(pool, "pool");
            Intrinsics.checkNotNullParameter(screen, "screen");
            this.host = host;
            this.pool = pool;
            this.screen = screen;
        }

        public final WebHost getHost() {
            return this.host;
        }

        public final WebTabPool getPool() {
            return this.pool;
        }

        public final WebScreen getScreen() {
            return this.screen;
        }

        public final void close() {
            try {
                Result.Companion companion = Result.INSTANCE;
                Web web = this;
                this.pool.closeAll("self-check");
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Web web2 = this;
                this.pool.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.INSTANCE;
                Web web3 = this;
                this.host.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$facts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/selfcheck/DeviceFacts;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$facts$2", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceFacts>, Object> {
        int label;

        C16092(Continuation<? super C16092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfCheck.this.new C16092(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeviceFacts> continuation) {
            return ((C16092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) AndroidSelfCheck.this.app.getSystemService(ActivityManager.class)).getMemoryInfo(memoryInfo);
            DisplayMetrics displayMetricsMetrics = AndroidSelfCheck.this.metrics();
            SystemStatus systemStatus = (SystemStatus) AndroidSelfCheck.this.status.invoke();
            DeveloperSettings developerSettings = DeveloperSettings.INSTANCE;
            PackageManager packageManager = AndroidSelfCheck.this.app.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            boolean zDeveloperOptionsPageMissing = developerSettings.developerOptionsPageMissing(packageManager);
            DeveloperSettings developerSettings2 = DeveloperSettings.INSTANCE;
            ContentResolver contentResolver = AndroidSelfCheck.this.app.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            boolean zWirelessDebuggingMissing = developerSettings2.wirelessDebuggingMissing(contentResolver);
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            int i = Build.VERSION.SDK_INT;
            String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
            Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
            return new DeviceFacts(MANUFACTURER, MODEL, RELEASE, i, ArraysKt.toList(SUPPORTED_ABIS), memoryInfo.totalMem, displayMetricsMetrics.widthPixels, displayMetricsMetrics.heightPixels, Boxing.boxBoolean(!zWirelessDebuggingMissing), BuildConfig.VERSION_NAME, BuildConfig.GIT_HASH, Boxing.boxBoolean(!zDeveloperOptionsPageMissing), PhoneSetupFlow.INSTANCE.unavailable(zDeveloperOptionsPageMissing, zWirelessDebuggingMissing, systemStatus.getBuiltinShell(), systemStatus.getHelperRestart()));
        }
    }

    @Override // com.wangzan101.mika.core.selfcheck.SelfCheckPort
    public Object facts(Continuation<? super DeviceFacts> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16092(null), continuation);
    }

    @Override // com.wangzan101.mika.core.selfcheck.SelfCheckPort
    public Object check(SelfCheck selfCheck, Continuation<? super CheckOutcome> continuation) {
        switch (WhenMappings.$EnumSwitchMapping$0[selfCheck.ordinal()]) {
            case 1:
                throw new IllegalStateException("judged from facts()".toString());
            case 2:
                return permissions();
            case 3:
                return helper(continuation);
            case 4:
                return virtualDisplay(continuation);
            case 5:
                return appLaunch(continuation);
            case 6:
                return screenReading(continuation);
            case 7:
                return actions(continuation);
            case 8:
                return staysAlive(continuation);
            case 9:
                return mainScreen(continuation);
            case 10:
                return browser(continuation);
            case 11:
                return sandbox(continuation);
            case 12:
                return appCopies(continuation);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 53021. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object checkScreenOff$app_release(kotlin.jvm.functions.Function0<java.lang.Boolean> r45, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super com.wangzan101.mika.core.selfcheck.CheckOutcome, kotlin.Unit> r46, kotlin.coroutines.Continuation<? super kotlin.Unit> r47) {
        /*
            Method dump skipped, instruction units count: 5302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.selfcheck.AndroidSelfCheck.checkScreenOff$app_release(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final boolean checkScreenOff$screenOff(DisplayManager displayManager) {
        Display display = displayManager.getDisplay(0);
        return display != null && display.getState() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkScreenOff$lockedAndOff(KeyguardManager keyguardManager, DisplayManager displayManager) {
        return checkScreenOff$screenOff(displayManager) && keyguardManager.isDeviceLocked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkScreenOff$valid(AtomicBoolean atomicBoolean, Function0<Boolean> function0, KeyguardManager keyguardManager, DisplayManager displayManager) {
        return (atomicBoolean.get() || function0.invoke().booleanValue() || !checkScreenOff$lockedAndOff(keyguardManager, displayManager)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Pair] */
    public static final void checkScreenOff$reportStep(Ref.ObjectRef<Pair<Integer, CheckOutcome>> objectRef, Function2<? super Integer, ? super CheckOutcome, Unit> function2, int i, CheckOutcome checkOutcome) {
        if (checkOutcome.getStatus() != CheckStatus.Pass && objectRef.element == null) {
            objectRef.element = TuplesKt.to(Integer.valueOf(i), checkOutcome);
        }
        function2.invoke(Integer.valueOf(i), checkOutcome);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0109  */
    /* JADX WARN: Code duplicated, block: B:25:0x010e  */
    /* JADX WARN: Code duplicated, block: B:27:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x012c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0137  */
    /* JADX WARN: Code duplicated, block: B:33:0x013c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0140  */
    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
    /* JADX WARN: Code duplicated, block: B:39:0x019a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x019b  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x01e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x021f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0220  */
    /* JADX WARN: Code duplicated, block: B:59:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0269  */
    /* JADX WARN: Code duplicated, block: B:69:0x0273  */
    /* JADX WARN: Code duplicated, block: B:71:0x027d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0289  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object runScreenOffStages(Function0<Boolean> function0, Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super CheckOutcome, Unit> function2, Continuation<? super Boolean> continuation) throws ScreenOffInterrupted {
        C16151 c16151;
        Function0<Boolean> function3;
        Function1<? super Integer, Unit> function4;
        Function2<? super Integer, ? super CheckOutcome, Unit> function5;
        Object objRunScreenOffStages$step;
        Object objRunScreenOffStages$step2;
        Function0<Boolean> function6;
        Function1<? super Integer, Unit> function7;
        IMikaShell iMikaShell;
        AgentDisplay agentDisplay;
        Ref.ObjectRef objectRef;
        String str;
        AgentDisplay agentDisplay2;
        IMikaShell iMikaShell2;
        Function0<Boolean> function8;
        Object objRunScreenOffStages$step3;
        Ref.ObjectRef objectRef2;
        T t;
        AndroidScreen androidScreen;
        Object objRunScreenOffStages$step4;
        AndroidScreen androidScreen2;
        String str2;
        Function0<Boolean> function9;
        boolean zBooleanValue;
        Object objRunScreenOffStages$step5;
        AndroidScreen androidScreen3;
        IMikaShell iMikaShell3;
        AgentDisplay agentDisplay3;
        Function0<Boolean> function10;
        boolean z;
        String str3;
        if (continuation instanceof C16151) {
            c16151 = (C16151) continuation;
            if ((c16151.label & Integer.MIN_VALUE) != 0) {
                c16151.label -= Integer.MIN_VALUE;
            } else {
                c16151 = new C16151(continuation);
            }
        } else {
            c16151 = new C16151(continuation);
        }
        C16151 c16152 = c16151;
        Object objRunScreenOffStages$step6 = c16152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16152.label) {
            case 0:
                ResultKt.throwOnFailure(objRunScreenOffStages$step6);
                int i = R.string.selfcheck_check_helper;
                C16162 c16162 = new C16162(this);
                function3 = function0;
                c16152.L$0 = function3;
                function4 = function1;
                c16152.L$1 = function4;
                function5 = function2;
                c16152.L$2 = function5;
                c16152.label = 1;
                objRunScreenOffStages$step = runScreenOffStages$step(function1, function2, function0, i, c16162, c16152);
                if (objRunScreenOffStages$step == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) objRunScreenOffStages$step).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                int i2 = R.string.selfcheck_check_display;
                C16173 c16173 = new C16173(this);
                c16152.L$0 = function3;
                c16152.L$1 = function4;
                c16152.L$2 = function5;
                c16152.label = 2;
                objRunScreenOffStages$step2 = runScreenOffStages$step(function4, function5, function3, i2, c16173, c16152);
                if (objRunScreenOffStages$step2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function6 = function3;
                function7 = function4;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step2;
                if (!((Boolean) objRunScreenOffStages$step6).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                iMikaShell = this.shell;
                if (iMikaShell == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                agentDisplay = this.display;
                if (agentDisplay == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                SystemPickers systemPickers = SystemPickers.INSTANCE;
                PackageManager packageManager = this.app.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                String str4 = systemPickers.settingsPackage(packageManager);
                objectRef = new Ref.ObjectRef();
                int i3 = R.string.selfcheck_check_launch;
                str = str4;
                agentDisplay2 = agentDisplay;
                iMikaShell2 = iMikaShell;
                function8 = function6;
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(str4, iMikaShell, agentDisplay, this, objectRef, function6, null);
                c16152.L$0 = function8;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = str;
                c16152.L$6 = objectRef;
                c16152.label = 3;
                objRunScreenOffStages$step3 = runScreenOffStages$step(function7, function5, function8, i3, anonymousClass4, c16152);
                if (objRunScreenOffStages$step3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step3;
                if (!((Boolean) objRunScreenOffStages$step6).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                t = objectRef2.element;
                if (t != 0) {
                    throw new IllegalStateException(r11.toString());
                }
                androidScreen = (AndroidScreen) t;
                if (str != null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                int i4 = R.string.selfcheck_check_reading;
                Function0<Boolean> function11 = function8;
                AndroidSelfCheck$runScreenOffStages$treeReadable$1 androidSelfCheck$runScreenOffStages$treeReadable$1 = new AndroidSelfCheck$runScreenOffStages$treeReadable$1(this, androidScreen, str, function11, null);
                c16152.L$0 = function8;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen;
                c16152.L$6 = str;
                c16152.label = 4;
                objRunScreenOffStages$step4 = runScreenOffStages$step(function7, function5, function11, i4, androidSelfCheck$runScreenOffStages$treeReadable$1, c16152);
                if (objRunScreenOffStages$step4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Function0<Boolean> function12 = function8;
                androidScreen2 = androidScreen;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step4;
                str2 = str;
                function9 = function12;
                zBooleanValue = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                int i5 = R.string.selfcheck_screen_off_capture;
                AndroidSelfCheck$runScreenOffStages$frameReadable$1 androidSelfCheck$runScreenOffStages$frameReadable$1 = new AndroidSelfCheck$runScreenOffStages$frameReadable$1(this, agentDisplay2, null);
                c16152.L$0 = function9;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen2;
                c16152.L$6 = str2;
                c16152.Z$0 = zBooleanValue;
                c16152.label = 5;
                objRunScreenOffStages$step5 = runScreenOffStages$step(function7, function5, function9, i5, androidSelfCheck$runScreenOffStages$frameReadable$1, c16152);
                if (objRunScreenOffStages$step5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                iMikaShell3 = iMikaShell2;
                agentDisplay3 = agentDisplay2;
                function10 = function9;
                String str5 = str2;
                z = zBooleanValue;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step5;
                str3 = str5;
                boolean zBooleanValue2 = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                if (z || !zBooleanValue2) {
                    return Boxing.boxBoolean(false);
                }
                int i6 = R.string.selfcheck_check_actions;
                Function0<Boolean> function13 = function10;
                C16185 c16185 = new C16185(androidScreen3, str3, this, function13, iMikaShell3, agentDisplay3, null);
                c16152.L$0 = null;
                c16152.L$1 = null;
                c16152.L$2 = null;
                c16152.L$3 = null;
                c16152.L$4 = null;
                c16152.L$5 = null;
                c16152.L$6 = null;
                c16152.label = 6;
                objRunScreenOffStages$step6 = runScreenOffStages$step(function7, function5, function13, i6, c16185, c16152);
                return objRunScreenOffStages$step6 == coroutine_suspended ? coroutine_suspended : objRunScreenOffStages$step6;
            case 1:
                Function2<? super Integer, ? super CheckOutcome, Unit> function14 = (Function2) c16152.L$2;
                Function1<? super Integer, Unit> function15 = (Function1) c16152.L$1;
                Function0<Boolean> function16 = (Function0) c16152.L$0;
                ResultKt.throwOnFailure(objRunScreenOffStages$step6);
                function5 = function14;
                function4 = function15;
                objRunScreenOffStages$step = objRunScreenOffStages$step6;
                function3 = function16;
                if (!((Boolean) objRunScreenOffStages$step).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                int i7 = R.string.selfcheck_check_display;
                C16173 c16174 = new C16173(this);
                c16152.L$0 = function3;
                c16152.L$1 = function4;
                c16152.L$2 = function5;
                c16152.label = 2;
                objRunScreenOffStages$step2 = runScreenOffStages$step(function4, function5, function3, i7, c16174, c16152);
                if (objRunScreenOffStages$step2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function6 = function3;
                function7 = function4;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step2;
                if (!((Boolean) objRunScreenOffStages$step6).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                iMikaShell = this.shell;
                if (iMikaShell == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                agentDisplay = this.display;
                if (agentDisplay == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                SystemPickers systemPickers2 = SystemPickers.INSTANCE;
                PackageManager packageManager2 = this.app.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager2, "getPackageManager(...)");
                String str6 = systemPickers2.settingsPackage(packageManager2);
                objectRef = new Ref.ObjectRef();
                int i8 = R.string.selfcheck_check_launch;
                str = str6;
                agentDisplay2 = agentDisplay;
                iMikaShell2 = iMikaShell;
                function8 = function6;
                AnonymousClass4 anonymousClass5 = new AnonymousClass4(str6, iMikaShell, agentDisplay, this, objectRef, function6, null);
                c16152.L$0 = function8;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = str;
                c16152.L$6 = objectRef;
                c16152.label = 3;
                objRunScreenOffStages$step3 = runScreenOffStages$step(function7, function5, function8, i8, anonymousClass5, c16152);
                if (objRunScreenOffStages$step3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step3;
                if (!((Boolean) objRunScreenOffStages$step6).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                t = objectRef2.element;
                if (t != 0) {
                    throw new IllegalStateException(r11.toString());
                }
                androidScreen = (AndroidScreen) t;
                if (str != null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                int i9 = R.string.selfcheck_check_reading;
                Function0<Boolean> function17 = function8;
                AndroidSelfCheck$runScreenOffStages$treeReadable$1 androidSelfCheck$runScreenOffStages$treeReadable$2 = new AndroidSelfCheck$runScreenOffStages$treeReadable$1(this, androidScreen, str, function17, null);
                c16152.L$0 = function8;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen;
                c16152.L$6 = str;
                c16152.label = 4;
                objRunScreenOffStages$step4 = runScreenOffStages$step(function7, function5, function17, i9, androidSelfCheck$runScreenOffStages$treeReadable$2, c16152);
                if (objRunScreenOffStages$step4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Function0<Boolean> function18 = function8;
                androidScreen2 = androidScreen;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step4;
                str2 = str;
                function9 = function18;
                zBooleanValue = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                int i10 = R.string.selfcheck_screen_off_capture;
                AndroidSelfCheck$runScreenOffStages$frameReadable$1 androidSelfCheck$runScreenOffStages$frameReadable$2 = new AndroidSelfCheck$runScreenOffStages$frameReadable$1(this, agentDisplay2, null);
                c16152.L$0 = function9;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen2;
                c16152.L$6 = str2;
                c16152.Z$0 = zBooleanValue;
                c16152.label = 5;
                objRunScreenOffStages$step5 = runScreenOffStages$step(function7, function5, function9, i10, androidSelfCheck$runScreenOffStages$frameReadable$2, c16152);
                if (objRunScreenOffStages$step5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                iMikaShell3 = iMikaShell2;
                agentDisplay3 = agentDisplay2;
                function10 = function9;
                String str7 = str2;
                z = zBooleanValue;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step5;
                str3 = str7;
                boolean zBooleanValue3 = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                if (z) {
                }
                return Boxing.boxBoolean(false);
            case 2:
                Function2<? super Integer, ? super CheckOutcome, Unit> function19 = (Function2) c16152.L$2;
                Function1<? super Integer, Unit> function20 = (Function1) c16152.L$1;
                Function0<Boolean> function21 = (Function0) c16152.L$0;
                ResultKt.throwOnFailure(objRunScreenOffStages$step6);
                function5 = function19;
                function7 = function20;
                function6 = function21;
                if (!((Boolean) objRunScreenOffStages$step6).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                iMikaShell = this.shell;
                if (iMikaShell == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                agentDisplay = this.display;
                if (agentDisplay == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                SystemPickers systemPickers3 = SystemPickers.INSTANCE;
                PackageManager packageManager3 = this.app.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager3, "getPackageManager(...)");
                String str8 = systemPickers3.settingsPackage(packageManager3);
                objectRef = new Ref.ObjectRef();
                int i11 = R.string.selfcheck_check_launch;
                str = str8;
                agentDisplay2 = agentDisplay;
                iMikaShell2 = iMikaShell;
                function8 = function6;
                AnonymousClass4 anonymousClass6 = new AnonymousClass4(str8, iMikaShell, agentDisplay, this, objectRef, function6, null);
                c16152.L$0 = function8;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = str;
                c16152.L$6 = objectRef;
                c16152.label = 3;
                objRunScreenOffStages$step3 = runScreenOffStages$step(function7, function5, function8, i11, anonymousClass6, c16152);
                if (objRunScreenOffStages$step3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step3;
                if (!((Boolean) objRunScreenOffStages$step6).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                t = objectRef2.element;
                if (t != 0) {
                    throw new IllegalStateException(r11.toString());
                }
                androidScreen = (AndroidScreen) t;
                if (str != null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                int i12 = R.string.selfcheck_check_reading;
                Function0<Boolean> function110 = function8;
                AndroidSelfCheck$runScreenOffStages$treeReadable$1 androidSelfCheck$runScreenOffStages$treeReadable$3 = new AndroidSelfCheck$runScreenOffStages$treeReadable$1(this, androidScreen, str, function110, null);
                c16152.L$0 = function8;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen;
                c16152.L$6 = str;
                c16152.label = 4;
                objRunScreenOffStages$step4 = runScreenOffStages$step(function7, function5, function110, i12, androidSelfCheck$runScreenOffStages$treeReadable$3, c16152);
                if (objRunScreenOffStages$step4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Function0<Boolean> function111 = function8;
                androidScreen2 = androidScreen;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step4;
                str2 = str;
                function9 = function111;
                zBooleanValue = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                int i13 = R.string.selfcheck_screen_off_capture;
                AndroidSelfCheck$runScreenOffStages$frameReadable$1 androidSelfCheck$runScreenOffStages$frameReadable$3 = new AndroidSelfCheck$runScreenOffStages$frameReadable$1(this, agentDisplay2, null);
                c16152.L$0 = function9;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen2;
                c16152.L$6 = str2;
                c16152.Z$0 = zBooleanValue;
                c16152.label = 5;
                objRunScreenOffStages$step5 = runScreenOffStages$step(function7, function5, function9, i13, androidSelfCheck$runScreenOffStages$frameReadable$3, c16152);
                if (objRunScreenOffStages$step5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                iMikaShell3 = iMikaShell2;
                agentDisplay3 = agentDisplay2;
                function10 = function9;
                String str9 = str2;
                z = zBooleanValue;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step5;
                str3 = str9;
                boolean zBooleanValue4 = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                if (z) {
                }
                return Boxing.boxBoolean(false);
            case 3:
                objectRef2 = (Ref.ObjectRef) c16152.L$6;
                String str10 = (String) c16152.L$5;
                AgentDisplay agentDisplay4 = (AgentDisplay) c16152.L$4;
                IMikaShell iMikaShell4 = (IMikaShell) c16152.L$3;
                Function2<? super Integer, ? super CheckOutcome, Unit> function22 = (Function2) c16152.L$2;
                Function1<? super Integer, Unit> function23 = (Function1) c16152.L$1;
                Function0<Boolean> function24 = (Function0) c16152.L$0;
                ResultKt.throwOnFailure(objRunScreenOffStages$step6);
                str = str10;
                agentDisplay2 = agentDisplay4;
                function5 = function22;
                function7 = function23;
                function8 = function24;
                iMikaShell2 = iMikaShell4;
                if (!((Boolean) objRunScreenOffStages$step6).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                t = objectRef2.element;
                if (t != 0) {
                    throw new IllegalStateException(r11.toString());
                }
                androidScreen = (AndroidScreen) t;
                if (str != null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                int i14 = R.string.selfcheck_check_reading;
                Function0<Boolean> function112 = function8;
                AndroidSelfCheck$runScreenOffStages$treeReadable$1 androidSelfCheck$runScreenOffStages$treeReadable$4 = new AndroidSelfCheck$runScreenOffStages$treeReadable$1(this, androidScreen, str, function112, null);
                c16152.L$0 = function8;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen;
                c16152.L$6 = str;
                c16152.label = 4;
                objRunScreenOffStages$step4 = runScreenOffStages$step(function7, function5, function112, i14, androidSelfCheck$runScreenOffStages$treeReadable$4, c16152);
                if (objRunScreenOffStages$step4 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Function0<Boolean> function113 = function8;
                androidScreen2 = androidScreen;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step4;
                str2 = str;
                function9 = function113;
                zBooleanValue = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                int i15 = R.string.selfcheck_screen_off_capture;
                AndroidSelfCheck$runScreenOffStages$frameReadable$1 androidSelfCheck$runScreenOffStages$frameReadable$4 = new AndroidSelfCheck$runScreenOffStages$frameReadable$1(this, agentDisplay2, null);
                c16152.L$0 = function9;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen2;
                c16152.L$6 = str2;
                c16152.Z$0 = zBooleanValue;
                c16152.label = 5;
                objRunScreenOffStages$step5 = runScreenOffStages$step(function7, function5, function9, i15, androidSelfCheck$runScreenOffStages$frameReadable$4, c16152);
                if (objRunScreenOffStages$step5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                iMikaShell3 = iMikaShell2;
                agentDisplay3 = agentDisplay2;
                function10 = function9;
                String str11 = str2;
                z = zBooleanValue;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step5;
                str3 = str11;
                boolean zBooleanValue5 = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                if (z) {
                }
                return Boxing.boxBoolean(false);
            case 4:
                str2 = (String) c16152.L$6;
                AndroidScreen androidScreen4 = (AndroidScreen) c16152.L$5;
                AgentDisplay agentDisplay5 = (AgentDisplay) c16152.L$4;
                IMikaShell iMikaShell5 = (IMikaShell) c16152.L$3;
                Function2<? super Integer, ? super CheckOutcome, Unit> function25 = (Function2) c16152.L$2;
                Function1<? super Integer, Unit> function26 = (Function1) c16152.L$1;
                Function0<Boolean> function27 = (Function0) c16152.L$0;
                ResultKt.throwOnFailure(objRunScreenOffStages$step6);
                androidScreen2 = androidScreen4;
                agentDisplay2 = agentDisplay5;
                iMikaShell2 = iMikaShell5;
                function5 = function25;
                function7 = function26;
                function9 = function27;
                zBooleanValue = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                int i16 = R.string.selfcheck_screen_off_capture;
                AndroidSelfCheck$runScreenOffStages$frameReadable$1 androidSelfCheck$runScreenOffStages$frameReadable$5 = new AndroidSelfCheck$runScreenOffStages$frameReadable$1(this, agentDisplay2, null);
                c16152.L$0 = function9;
                c16152.L$1 = function7;
                c16152.L$2 = function5;
                c16152.L$3 = iMikaShell2;
                c16152.L$4 = agentDisplay2;
                c16152.L$5 = androidScreen2;
                c16152.L$6 = str2;
                c16152.Z$0 = zBooleanValue;
                c16152.label = 5;
                objRunScreenOffStages$step5 = runScreenOffStages$step(function7, function5, function9, i16, androidSelfCheck$runScreenOffStages$frameReadable$5, c16152);
                if (objRunScreenOffStages$step5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                iMikaShell3 = iMikaShell2;
                agentDisplay3 = agentDisplay2;
                function10 = function9;
                String str12 = str2;
                z = zBooleanValue;
                objRunScreenOffStages$step6 = objRunScreenOffStages$step5;
                str3 = str12;
                boolean zBooleanValue6 = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                if (z) {
                }
                return Boxing.boxBoolean(false);
            case 5:
                z = c16152.Z$0;
                str3 = (String) c16152.L$6;
                androidScreen3 = (AndroidScreen) c16152.L$5;
                AgentDisplay agentDisplay6 = (AgentDisplay) c16152.L$4;
                iMikaShell3 = (IMikaShell) c16152.L$3;
                Function2<? super Integer, ? super CheckOutcome, Unit> function28 = (Function2) c16152.L$2;
                Function1<? super Integer, Unit> function29 = (Function1) c16152.L$1;
                function10 = (Function0) c16152.L$0;
                ResultKt.throwOnFailure(objRunScreenOffStages$step6);
                function5 = function28;
                function7 = function29;
                agentDisplay3 = agentDisplay6;
                boolean zBooleanValue7 = ((Boolean) objRunScreenOffStages$step6).booleanValue();
                if (z) {
                }
                return Boxing.boxBoolean(false);
            case 6:
                ResultKt.throwOnFailure(objRunScreenOffStages$step6);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runScreenOffStages$verifyLock(Function0<Boolean> function0) throws ScreenOffInterrupted {
        if (!function0.invoke().booleanValue()) {
            throw new ScreenOffInterrupted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object runScreenOffStages$step(Function1<? super Integer, Unit> function1, Function2<? super Integer, ? super CheckOutcome, Unit> function2, Function0<Boolean> function0, int i, Function1<? super Continuation<? super CheckOutcome>, ? extends Object> function3, Continuation<? super Boolean> continuation) throws ScreenOffInterrupted {
        AndroidSelfCheck$runScreenOffStages$step$1 androidSelfCheck$runScreenOffStages$step$1;
        if (continuation instanceof AndroidSelfCheck$runScreenOffStages$step$1) {
            androidSelfCheck$runScreenOffStages$step$1 = (AndroidSelfCheck$runScreenOffStages$step$1) continuation;
            if ((androidSelfCheck$runScreenOffStages$step$1.label & Integer.MIN_VALUE) != 0) {
                androidSelfCheck$runScreenOffStages$step$1.label -= Integer.MIN_VALUE;
            } else {
                androidSelfCheck$runScreenOffStages$step$1 = new AndroidSelfCheck$runScreenOffStages$step$1(continuation);
            }
        } else {
            androidSelfCheck$runScreenOffStages$step$1 = new AndroidSelfCheck$runScreenOffStages$step$1(continuation);
        }
        Object objInvoke = androidSelfCheck$runScreenOffStages$step$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = androidSelfCheck$runScreenOffStages$step$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            function1.invoke(Boxing.boxInt(i));
            runScreenOffStages$verifyLock(function0);
            androidSelfCheck$runScreenOffStages$step$1.L$0 = function2;
            androidSelfCheck$runScreenOffStages$step$1.L$1 = function0;
            androidSelfCheck$runScreenOffStages$step$1.I$0 = i;
            androidSelfCheck$runScreenOffStages$step$1.label = 1;
            objInvoke = function3.invoke(androidSelfCheck$runScreenOffStages$step$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = androidSelfCheck$runScreenOffStages$step$1.I$0;
            function0 = (Function0) androidSelfCheck$runScreenOffStages$step$1.L$1;
            function2 = (Function2) androidSelfCheck$runScreenOffStages$step$1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        CheckOutcome checkOutcome = (CheckOutcome) objInvoke;
        runScreenOffStages$verifyLock(function0);
        function2.invoke(Boxing.boxInt(i), checkOutcome);
        return Boxing.boxBoolean(checkOutcome.getStatus() == CheckStatus.Pass);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C16162 extends FunctionReferenceImpl implements Function1<Continuation<? super CheckOutcome>, Object>, SuspendFunction {
        C16162(Object obj) {
            super(1, obj, AndroidSelfCheck.class, "helper", "helper(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CheckOutcome> continuation) {
            return ((AndroidSelfCheck) this.receiver).helper(continuation);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C16173 extends FunctionReferenceImpl implements Function1<Continuation<? super CheckOutcome>, Object>, SuspendFunction {
        C16173(Object obj) {
            super(1, obj, AndroidSelfCheck.class, "virtualDisplay", "virtualDisplay(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CheckOutcome> continuation) {
            return ((AndroidSelfCheck) this.receiver).virtualDisplay(continuation);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$4", f = "AndroidSelfCheck.kt", i = {2}, l = {261, 266, 267}, m = "invokeSuspend", n = {"opened"}, s = {"L$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super CheckOutcome>, Object> {
        final /* synthetic */ AgentDisplay $d;
        final /* synthetic */ Ref.ObjectRef<AndroidScreen> $deviceScreen;
        final /* synthetic */ String $settings;
        final /* synthetic */ IMikaShell $sh;
        final /* synthetic */ Function0<Boolean> $valid;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AndroidSelfCheck this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(String str, IMikaShell iMikaShell, AgentDisplay agentDisplay, AndroidSelfCheck androidSelfCheck, Ref.ObjectRef<AndroidScreen> objectRef, Function0<Boolean> function0, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$settings = str;
            this.$sh = iMikaShell;
            this.$d = agentDisplay;
            this.this$0 = androidSelfCheck;
            this.$deviceScreen = objectRef;
            this.$valid = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass4(this.$settings, this.$sh, this.$d, this.this$0, this.$deviceScreen, this.$valid, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CheckOutcome> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:28:0x010c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x010d  */
        /* JADX WARN: Code duplicated, block: B:32:0x0116  */
        /* JADX WARN: Code duplicated, block: B:33:0x011f  */
        /* JADX WARN: Type inference failed for: r2v7, types: [T, com.wangzan101.mika.cap.phone.a11y.AndroidScreen] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ScreenOffInterrupted {
            ScreenAccessibility screenAccessibility;
            IMikaShell iMikaShell;
            LazyDisplay lazyDisplay;
            Object objOpenApp;
            ActionResult actionResult;
            Object objPoll;
            ActionResult actionResult2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    IMikaShell iMikaShell2 = (IMikaShell) this.L$2;
                    ScreenAccessibility screenAccessibility2 = (ScreenAccessibility) this.L$1;
                    LazyDisplay lazyDisplay2 = (LazyDisplay) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    iMikaShell = iMikaShell2;
                    screenAccessibility = screenAccessibility2;
                    lazyDisplay = lazyDisplay2;
                } else {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        objOpenApp = obj;
                        actionResult = (ActionResult) objOpenApp;
                        if (actionResult instanceof ActionResult.Ok) {
                            this.L$0 = actionResult;
                            this.label = 3;
                            objPoll = this.this$0.poll(5000L, new AnonymousClass1(this.this$0, this.$sh, this.$d, this.$settings, this.$valid, null), this);
                            if (objPoll == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            actionResult2 = actionResult;
                        }
                        return CheckOutcome.INSTANCE.fail("Settings: " + this.this$0.reason(actionResult), Advice.LaunchFailed);
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    actionResult2 = (ActionResult) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objPoll = obj;
                }
                if (((Boolean) objPoll).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("Settings opened on the virtual display");
                }
                actionResult = actionResult2;
                return CheckOutcome.INSTANCE.fail("Settings: " + this.this$0.reason(actionResult), Advice.LaunchFailed);
            }
            ResultKt.throwOnFailure(obj);
            ScreenAccessibility value = ScreenAccessibility.INSTANCE.getInstance().getValue();
            if (value == null || this.$settings == null) {
                return CheckOutcome.INSTANCE.fail("Settings or accessibility unavailable", Advice.LaunchFailed);
            }
            IMikaShell iMikaShell3 = this.$sh;
            LazyDisplay lazyDisplay3 = new LazyDisplay(this.$d.getWidth(), this.$d.getHeight(), null, new AndroidSelfCheck$runScreenOffStages$4$s$1(this.$d, null), 4, null);
            this.L$0 = lazyDisplay3;
            this.L$1 = value;
            this.L$2 = iMikaShell3;
            this.label = 1;
            if (lazyDisplay3.get(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenAccessibility = value;
            iMikaShell = iMikaShell3;
            lazyDisplay = lazyDisplay3;
            Unit unit = Unit.INSTANCE;
            ?? androidScreen = new AndroidScreen(screenAccessibility, iMikaShell, lazyDisplay, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 524280, null);
            this.this$0.screen = androidScreen;
            this.$deviceScreen.element = androidScreen;
            AndroidSelfCheck.runScreenOffStages$verifyLock(this.$valid);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            objOpenApp = androidScreen.openApp(this.$settings, false, this);
            if (objOpenApp == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionResult = (ActionResult) objOpenApp;
            if (actionResult instanceof ActionResult.Ok) {
                this.L$0 = actionResult;
                this.label = 3;
                objPoll = this.this$0.poll(5000L, new AnonymousClass1(this.this$0, this.$sh, this.$d, this.$settings, this.$valid, null), this);
                if (objPoll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                actionResult2 = actionResult;
                if (((Boolean) objPoll).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("Settings opened on the virtual display");
                }
                actionResult = actionResult2;
            }
            return CheckOutcome.INSTANCE.fail("Settings: " + this.this$0.reason(actionResult), Advice.LaunchFailed);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidSelfCheck.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$4$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ AgentDisplay $d;
            final /* synthetic */ String $settings;
            final /* synthetic */ IMikaShell $sh;
            final /* synthetic */ Function0<Boolean> $valid;
            int label;
            final /* synthetic */ AndroidSelfCheck this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, String str, Function0<Boolean> function0, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidSelfCheck;
                this.$sh = iMikaShell;
                this.$d = agentDisplay;
                this.$settings = str;
                this.$valid = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$sh, this.$d, this.$settings, this.$valid, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws ScreenOffInterrupted {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AndroidSelfCheck.runScreenOffStages$verifyLock(this.$valid);
                    return Boxing.boxBoolean(Intrinsics.areEqual(this.this$0.topPackage(this.$sh, this.$d.getDisplayId()), this.$settings));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$5", f = "AndroidSelfCheck.kt", i = {1}, l = {304, 312, 315}, m = "invokeSuspend", n = {"window"}, s = {"L$0"})
    static final class C16185 extends SuspendLambda implements Function1<Continuation<? super CheckOutcome>, Object> {
        final /* synthetic */ AgentDisplay $d;
        final /* synthetic */ String $pkg;
        final /* synthetic */ AndroidScreen $s;
        final /* synthetic */ IMikaShell $sh;
        final /* synthetic */ Function0<Boolean> $valid;
        Object L$0;
        int label;
        final /* synthetic */ AndroidSelfCheck this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16185(AndroidScreen androidScreen, String str, AndroidSelfCheck androidSelfCheck, Function0<Boolean> function0, IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super C16185> continuation) {
            super(1, continuation);
            this.$s = androidScreen;
            this.$pkg = str;
            this.this$0 = androidSelfCheck;
            this.$valid = function0;
            this.$sh = iMikaShell;
            this.$d = agentDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C16185(this.$s, this.$pkg, this.this$0, this.$valid, this.$sh, this.$d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CheckOutcome> continuation) {
            return ((C16185) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00de  */
        /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:52:0x010d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x0116  */
        /* JADX WARN: Code duplicated, block: B:56:0x011f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ScreenOffInterrupted {
            ScreenSnapshot screenSnapshotSelfCheckWindowContent;
            Object next;
            ScreenSnapshot screenSnapshot;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    screenSnapshotSelfCheckWindowContent = (ScreenSnapshot) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    screenSnapshot = screenSnapshotSelfCheckWindowContent;
                    if (!(obj instanceof ActionResult.Ok)) {
                        this.L$0 = null;
                        this.label = 3;
                        obj = this.this$0.poll(5000L, new AndroidSelfCheck$runScreenOffStages$5$changed$1(this.this$0, this.$sh, this.$d, this.$s, this.$valid, screenSnapshot, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return CheckOutcome.INSTANCE.fail("Settings search tap failed", Advice.ActionFailed);
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("Tapping Settings search opened a search field");
                }
                return CheckOutcome.INSTANCE.fail("Settings search did not open", Advice.ActionFailed);
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$s.snapshot(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshotSelfCheckWindowContent = AndroidSelfCheckKt.selfCheckWindowContent((ScreenSnapshot) obj, this.$pkg);
            if (screenSnapshotSelfCheckWindowContent == null) {
                return CheckOutcome.INSTANCE.fail("Settings window is no longer readable", Advice.ReadFailed);
            }
            Iterator<T> it = screenSnapshotSelfCheckWindowContent.getElements().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                UiElement uiElement = (UiElement) next;
                if (uiElement.getClickable() && !uiElement.getEditable() && !uiElement.getSecret()) {
                    Set<String> settings_search_ids = AndroidSelfCheck.Companion.getSETTINGS_SEARCH_IDS();
                    String resourceId = uiElement.getResourceId();
                    if (CollectionsKt.contains(settings_search_ids, resourceId != null ? StringsKt.substringAfterLast$default(resourceId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null) : null) || AndroidSelfCheck.Companion.getSETTINGS_SEARCH_LABELS().contains(uiElement.getName())) {
                        break;
                    }
                }
            }
            UiElement uiElement2 = (UiElement) next;
            if (uiElement2 != null) {
                AndroidSelfCheck.runScreenOffStages$verifyLock(this.$valid);
                this.L$0 = screenSnapshotSelfCheckWindowContent;
                this.label = 2;
                obj = this.$s.tapRef(uiElement2.getRef(), screenSnapshotSelfCheckWindowContent.getSnapshotId(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot = screenSnapshotSelfCheckWindowContent;
                if (!(obj instanceof ActionResult.Ok)) {
                    this.L$0 = null;
                    this.label = 3;
                    obj = this.this$0.poll(5000L, new AndroidSelfCheck$runScreenOffStages$5$changed$1(this.this$0, this.$sh, this.$d, this.$s, this.$valid, screenSnapshot, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return CheckOutcome.INSTANCE.pass("Tapping Settings search opened a search field");
                    }
                    return CheckOutcome.INSTANCE.fail("Settings search did not open", Advice.ActionFailed);
                }
                return CheckOutcome.INSTANCE.fail("Settings search tap failed", Advice.ActionFailed);
            }
            return CheckOutcome.INSTANCE.partial("Settings search button not identified", Advice.ActionFailed);
        }
    }

    private final CheckOutcome permissions() {
        Object objM9749constructorimpl;
        String str;
        String str2;
        SystemStatus systemStatusInvoke = this.status.invoke();
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(((PowerManager) this.app.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(this.app.getPackageName())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Boolean bool = (Boolean) objM9749constructorimpl;
        int i = WhenMappings.$EnumSwitchMapping$1[systemStatusInvoke.getAccessibility().ordinal()];
        if (i == 1) {
            str = "on (bound)";
        } else if (i == 2) {
            str = "enabled, not bound";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "off";
        }
        String str3 = systemStatusInvoke.getNotificationsAllowed() ? "allowed" : "blocked";
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            str2 = "unrestricted";
        } else if (Intrinsics.areEqual((Object) bool, (Object) false)) {
            str2 = "restricted";
        } else {
            if (bool != null) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = BlobChunks.UNREADABLE;
        }
        String str4 = "accessibility " + str + ", notifications " + str3 + ", battery " + str2;
        if (systemStatusInvoke.getAccessibility() == AccessibilityState.Off) {
            return CheckOutcome.INSTANCE.fail(str4, Advice.TurnOnAccessibility);
        }
        if (systemStatusInvoke.getAccessibility() == AccessibilityState.EnabledNotRunning) {
            return CheckOutcome.INSTANCE.fail(str4, Advice.RestartAccessibility);
        }
        if (systemStatusInvoke.getNotificationsAllowed()) {
            return Intrinsics.areEqual((Object) bool, (Object) false) ? CheckOutcome.INSTANCE.partial(str4, Advice.AllowBattery) : CheckOutcome.INSTANCE.pass(str4);
        }
        return CheckOutcome.INSTANCE.partial(str4, Advice.AllowNotifications);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object helper(Continuation<? super CheckOutcome> continuation) {
        C16101 c16101;
        if (continuation instanceof C16101) {
            c16101 = (C16101) continuation;
            if ((c16101.label & Integer.MIN_VALUE) != 0) {
                c16101.label -= Integer.MIN_VALUE;
            } else {
                c16101 = new C16101(continuation);
            }
        } else {
            c16101 = new C16101(continuation);
        }
        Object objWithTimeoutOrNull = c16101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16101.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
        }
        ResultKt.throwOnFailure(objWithTimeoutOrNull);
        BuiltinShellStatus builtinShell = this.status.invoke().getBuiltinShell();
        if (Intrinsics.areEqual(builtinShell, BuiltinShellStatus.NotPaired.INSTANCE) && !this.phone.getShellControl().getPaired()) {
            return CheckOutcome.INSTANCE.fail("not set up (" + builtinShell + ")", Advice.SetUpPhoneControl);
        }
        ShellBinding shellBindingAcquire = this.connection;
        if (shellBindingAcquire == null) {
            shellBindingAcquire = this.phone.getSharedShell().acquire();
            this.connection = shellBindingAcquire;
        }
        AndroidSelfCheck$helper$sh$1 androidSelfCheck$helper$sh$1 = new AndroidSelfCheck$helper$sh$1(shellBindingAcquire, null);
        c16101.label = 1;
        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(10000L, androidSelfCheck$helper$sh$1, c16101);
        if (objWithTimeoutOrNull == coroutine_suspended) {
            return coroutine_suspended;
        }
        IMikaShell iMikaShell = (IMikaShell) objWithTimeoutOrNull;
        if (iMikaShell == null) {
            return CheckOutcome.INSTANCE.fail("not running (" + this.phone.getShellControl().getStatus().getValue() + ")", Advice.SetUpPhoneControl);
        }
        this.shell = iMikaShell;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        C16112 c16112 = new C16112(iMikaShell, this, null);
        c16101.label = 2;
        objWithTimeoutOrNull = BuildersKt.withContext(io2, c16112, c16101);
        return objWithTimeoutOrNull == coroutine_suspended ? coroutine_suspended : objWithTimeoutOrNull;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$helper$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$helper$2", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16112 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CheckOutcome>, Object> {
        final /* synthetic */ IMikaShell $sh;
        int label;
        final /* synthetic */ AndroidSelfCheck this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16112(IMikaShell iMikaShell, AndroidSelfCheck androidSelfCheck, Continuation<? super C16112> continuation) {
            super(2, continuation);
            this.$sh = iMikaShell;
            this.this$0 = androidSelfCheck;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16112(this.$sh, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CheckOutcome> continuation) {
            return ((C16112) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws RemoteException {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int[] iArrIdentity = this.$sh.identity();
            Intrinsics.checkNotNullExpressionValue(iArrIdentity, "identity(...)");
            Integer orNull = ArraysKt.getOrNull(iArrIdentity, 0);
            int iIntValue = orNull != null ? orNull.intValue() : -1;
            String str2 = "root";
            if (iIntValue == 0) {
                str = "root";
            } else {
                str = this.this$0.phone.getShellControl().getPaired() ? "paired wireless debugging" : "started from a computer (USB)";
            }
            if (iIntValue != 0) {
                str2 = iIntValue != 2000 ? "uid " + iIntValue : "shell";
            }
            IMikaShell iMikaShell = this.$sh;
            ArrayList arrayList = new ArrayList(5);
            for (int i = 0; i < 5; i++) {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                iMikaShell.identity();
                arrayList.add(Boxing.boxLong((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / ((long) 1000)));
            }
            List listSorted = CollectionsKt.sorted(arrayList);
            AndroidSelfCheck androidSelfCheck = this.this$0;
            androidSelfCheck.mainBefore = androidSelfCheck.mainTop(this.$sh);
            return CheckOutcome.INSTANCE.pass("running as " + str2 + ", " + str + ", round trip " + this.this$0.format(((Number) listSorted.get(listSorted.size() / 2)).doubleValue() / 1000.0d) + " ms");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object virtualDisplay(Continuation<? super CheckOutcome> continuation) {
        C16261 c16261;
        Object objM9749constructorimpl;
        String str;
        if (continuation instanceof C16261) {
            c16261 = (C16261) continuation;
            if ((c16261.label & Integer.MIN_VALUE) != 0) {
                c16261.label -= Integer.MIN_VALUE;
            } else {
                c16261 = new C16261(continuation);
            }
        } else {
            c16261 = new C16261(continuation);
        }
        Object objWithContext = c16261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16261.label;
        Boolean boolBoxBoolean = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            IMikaShell iMikaShell = this.shell;
            if (iMikaShell == null) {
                return CheckOutcome.INSTANCE.fail("no helper", Advice.SetUpPhoneControl);
            }
            DisplayMetrics displayMetricsMetrics = metrics();
            CoroutineContext coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
            AndroidSelfCheck$virtualDisplay$made$1 androidSelfCheck$virtualDisplay$made$1 = new AndroidSelfCheck$virtualDisplay$made$1(iMikaShell, displayMetricsMetrics, this, null);
            c16261.label = 1;
            objWithContext = BuildersKt.withContext(coroutineContextPlus, androidSelfCheck$virtualDisplay$made$1, c16261);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Object value = ((Result) objWithContext).getValue();
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(value);
        if (thM9752exceptionOrNullimpl != null) {
            return CheckOutcome.INSTANCE.fail("could not be created (" + thM9752exceptionOrNullimpl.getClass().getSimpleName() + ")", Advice.DisplayFailed);
        }
        AgentDisplay agentDisplay = (AgentDisplay) value;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            Display display = ((DisplayManager) this.app.getSystemService(DisplayManager.class)).getDisplay(agentDisplay.getDisplayId());
            objM9749constructorimpl = Result.m9749constructorimpl(display != null ? Boxing.boxInt(display.getFlags()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Integer num = (Integer) objM9749constructorimpl;
        if (num != null) {
            boolBoxBoolean = Boxing.boxBoolean((ownFocusFlag() & num.intValue()) != 0);
        }
        int width = agentDisplay.getWidth();
        int height = agentDisplay.getHeight();
        if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true))) {
            str = BooleanUtils.YES;
        } else if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(false))) {
            str = BooleanUtils.NO;
        } else {
            if (boolBoxBoolean != null) {
                throw new NoWhenBranchMatchedException();
            }
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        String str2 = "created " + width + "x" + height + ", own focus " + str;
        if (Build.VERSION.SDK_INT < 34) {
            return CheckOutcome.INSTANCE.partial(str2 + " (own focus needs Android 14)", Advice.FocusShared);
        }
        return Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(false)) ? CheckOutcome.INSTANCE.partial(str2, Advice.FocusShared) : CheckOutcome.INSTANCE.pass(str2);
    }

    private final int ownFocusFlag() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(Display.class.getField("FLAG_OWN_FOCUS").getInt(null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = 2048;
        }
        return ((Number) objM9749constructorimpl).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x035c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x035d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0367  */
    /* JADX WARN: Code duplicated, block: B:106:0x0369 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x036b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0374  */
    /* JADX WARN: Code duplicated, block: B:110:0x037c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0392  */
    /* JADX WARN: Code duplicated, block: B:113:0x0398  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:118:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:46:0x01dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x01de  */
    /* JADX WARN: Code duplicated, block: B:50:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x022c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0240  */
    /* JADX WARN: Code duplicated, block: B:62:0x0244  */
    /* JADX WARN: Code duplicated, block: B:64:0x0256 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x025d  */
    /* JADX WARN: Code duplicated, block: B:69:0x026b  */
    /* JADX WARN: Code duplicated, block: B:70:0x026e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0287  */
    /* JADX WARN: Code duplicated, block: B:73:0x028b  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x02ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x02eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x0302 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0305  */
    /* JADX WARN: Code duplicated, block: B:89:0x030a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x030c  */
    /* JADX WARN: Code duplicated, block: B:91:0x030f  */
    /* JADX WARN: Code duplicated, block: B:95:0x032f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0330  */
    /* JADX WARN: Code duplicated, block: B:99:0x033b  */
    public final Object appLaunch(Continuation<? super CheckOutcome> continuation) {
        C16051 c16051;
        IMikaShell iMikaShell;
        AgentDisplay agentDisplay;
        AndroidScreen androidScreen;
        IMikaShell iMikaShell2;
        ScreenAccessibility screenAccessibility;
        LazyDisplay lazyDisplay;
        Object objOpenOwnPage;
        IMikaShell iMikaShell3;
        AndroidScreen androidScreen2;
        AgentDisplay agentDisplay2;
        ActionResult actionResult;
        MainCoroutineDispatcher main;
        C16062 c16062;
        IMikaShell iMikaShell4;
        AgentDisplay agentDisplay3;
        AndroidScreen androidScreen3;
        String str;
        String str2;
        ActionResult actionResult2;
        ActionResult.Failed failed;
        IMikaShell iMikaShell5;
        AgentDisplay agentDisplay4;
        String str3;
        boolean zAreEqual;
        boolean zAreEqual2;
        boolean z;
        boolean z2;
        Object objOpenOwnPage2;
        AgentDisplay agentDisplay5;
        IMikaShell iMikaShell6;
        String str4;
        ActionResult actionResult3;
        String str5;
        ActionResult actionResult4;
        if (continuation instanceof C16051) {
            c16051 = (C16051) continuation;
            if ((c16051.label & Integer.MIN_VALUE) != 0) {
                c16051.label -= Integer.MIN_VALUE;
            } else {
                c16051 = new C16051(continuation);
            }
        } else {
            c16051 = new C16051(continuation);
        }
        C16051 c16052 = c16051;
        Object objOpenApp = c16052.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16052.label) {
            case 0:
                ResultKt.throwOnFailure(objOpenApp);
                iMikaShell = this.shell;
                if (iMikaShell == null) {
                    return CheckOutcome.INSTANCE.fail("no helper", Advice.SetUpPhoneControl);
                }
                agentDisplay = this.display;
                if (agentDisplay == null) {
                    return CheckOutcome.INSTANCE.fail("no display", Advice.DisplayFailed);
                }
                ScreenAccessibility value = ScreenAccessibility.INSTANCE.getInstance().getValue();
                if (value == null) {
                    return CheckOutcome.INSTANCE.fail("accessibility service not connected", Advice.RestartAccessibility);
                }
                androidScreen = this.screen;
                if (androidScreen == null) {
                    LazyDisplay lazyDisplay2 = new LazyDisplay(agentDisplay.getWidth(), agentDisplay.getHeight(), null, new AndroidSelfCheck$appLaunch$s$1(agentDisplay, null), 4, null);
                    c16052.L$0 = iMikaShell;
                    c16052.L$1 = agentDisplay;
                    c16052.L$2 = lazyDisplay2;
                    c16052.L$3 = value;
                    c16052.L$4 = iMikaShell;
                    c16052.label = 1;
                    if (lazyDisplay2.get(c16052) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    iMikaShell2 = iMikaShell;
                    screenAccessibility = value;
                    lazyDisplay = lazyDisplay2;
                    Unit unit = Unit.INSTANCE;
                    androidScreen = new AndroidScreen(screenAccessibility, iMikaShell2, lazyDisplay, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 524280, null);
                    this.screen = androidScreen;
                }
                SelfCheckTargetActivity.Companion companion = SelfCheckTargetActivity.INSTANCE;
                Context app = this.app;
                Intrinsics.checkNotNullExpressionValue(app, "app");
                Intent intent = companion.intent(app);
                c16052.L$0 = iMikaShell;
                c16052.L$1 = agentDisplay;
                c16052.L$2 = androidScreen;
                c16052.L$3 = null;
                c16052.L$4 = null;
                c16052.label = 2;
                objOpenOwnPage = androidScreen.openOwnPage(intent, c16052);
                if (objOpenOwnPage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iMikaShell3 = iMikaShell;
                androidScreen2 = androidScreen;
                objOpenApp = objOpenOwnPage;
                agentDisplay2 = agentDisplay;
                actionResult = (ActionResult) objOpenApp;
                if ((actionResult instanceof ActionResult.Ok) || !Intrinsics.areEqual(topPackage(iMikaShell3, agentDisplay2.getDisplayId()), this.app.getPackageName())) {
                    return CheckOutcome.INSTANCE.fail("Mika's test page did not open on Mika's display (" + reason(actionResult) + ")", Advice.LaunchFailed);
                }
                c16052.L$0 = iMikaShell3;
                c16052.L$1 = agentDisplay2;
                c16052.L$2 = androidScreen2;
                c16052.label = 3;
                if (sampleMain(iMikaShell3, "test page", c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                main = Dispatchers.getMain();
                c16062 = new C16062(null);
                c16052.L$0 = iMikaShell3;
                c16052.L$1 = agentDisplay2;
                c16052.L$2 = androidScreen2;
                c16052.label = 4;
                if (BuildersKt.withContext(main, c16062, c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iMikaShell4 = iMikaShell3;
                agentDisplay3 = agentDisplay2;
                androidScreen3 = androidScreen2;
                SystemPickers systemPickers = SystemPickers.INSTANCE;
                PackageManager packageManager = this.app.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                str = systemPickers.settingsPackage(packageManager);
                if (str == null) {
                    str2 = "no system Settings app found";
                } else {
                    c16052.L$0 = iMikaShell4;
                    c16052.L$1 = agentDisplay3;
                    c16052.L$2 = androidScreen3;
                    c16052.L$3 = str;
                    c16052.label = 5;
                    objOpenApp = androidScreen3.openApp(str, false, c16052);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult2 = (ActionResult) objOpenApp;
                    if (actionResult2 instanceof ActionResult.Failed) {
                        failed = (ActionResult.Failed) actionResult2;
                        if (Intrinsics.areEqual(failed.getReason(), "app_in_use_by_user")) {
                            str2 = SETTINGS_IN_USE;
                        } else {
                            str2 = "Settings did not open (" + failed.getReason() + ")";
                        }
                    } else {
                        if (actionResult2 instanceof ActionResult.Ok) {
                            throw new NoWhenBranchMatchedException();
                        }
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        AndroidSelfCheck$appLaunch$settingsNote$onMika$1 androidSelfCheck$appLaunch$settingsNote$onMika$1 = new AndroidSelfCheck$appLaunch$settingsNote$onMika$1(this, iMikaShell4, agentDisplay3, null);
                        c16052.L$0 = iMikaShell4;
                        c16052.L$1 = agentDisplay3;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = str;
                        c16052.label = 6;
                        objOpenApp = BuildersKt.withContext(io2, androidSelfCheck$appLaunch$settingsNote$onMika$1, c16052);
                        if (objOpenApp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iMikaShell5 = iMikaShell4;
                        agentDisplay4 = agentDisplay3;
                        androidScreen3 = androidScreen3;
                        str3 = str;
                        zAreEqual = Intrinsics.areEqual(objOpenApp, str3);
                        CoroutineDispatcher io3 = Dispatchers.getIO();
                        AndroidSelfCheck$appLaunch$settingsNote$onMain$1 androidSelfCheck$appLaunch$settingsNote$onMain$1 = new AndroidSelfCheck$appLaunch$settingsNote$onMain$1(this, iMikaShell5, null);
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = str3;
                        c16052.Z$0 = zAreEqual;
                        c16052.label = 7;
                        objOpenApp = BuildersKt.withContext(io3, androidSelfCheck$appLaunch$settingsNote$onMain$1, c16052);
                        if (objOpenApp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zAreEqual2 = Intrinsics.areEqual(objOpenApp, str3);
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = null;
                        c16052.Z$0 = zAreEqual;
                        c16052.Z$1 = zAreEqual2;
                        c16052.label = 8;
                        if (sampleMain(iMikaShell5, "Settings", c16052) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = zAreEqual;
                        z2 = zAreEqual2;
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.Z$0 = z;
                        c16052.Z$1 = z2;
                        c16052.label = 9;
                        if (androidScreen3.back(c16052) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (z2) {
                            str2 = SETTINGS_ON_MAIN;
                        } else if (z) {
                            str2 = null;
                        } else {
                            str2 = "Settings did not come to the front of Mika's display";
                        }
                        agentDisplay3 = agentDisplay4;
                        iMikaShell4 = iMikaShell5;
                    }
                }
                SelfCheckTargetActivity.Companion companion2 = SelfCheckTargetActivity.INSTANCE;
                Context app2 = this.app;
                Intrinsics.checkNotNullExpressionValue(app2, "app");
                Intent intent2 = companion2.intent(app2);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent2, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass3, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        return Intrinsics.areEqual(str5, SETTINGS_IN_USE) ? CheckOutcome.INSTANCE.partial("test page ok; " + str5, Advice.SettingsInUse) : CheckOutcome.INSTANCE.partial("test page ok; " + str5, Advice.LaunchFailed);
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 1:
                IMikaShell iMikaShell7 = (IMikaShell) c16052.L$4;
                ScreenAccessibility screenAccessibility2 = (ScreenAccessibility) c16052.L$3;
                LazyDisplay lazyDisplay3 = (LazyDisplay) c16052.L$2;
                agentDisplay = (AgentDisplay) c16052.L$1;
                IMikaShell iMikaShell8 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                iMikaShell2 = iMikaShell7;
                screenAccessibility = screenAccessibility2;
                lazyDisplay = lazyDisplay3;
                iMikaShell = iMikaShell8;
                Unit unit2 = Unit.INSTANCE;
                androidScreen = new AndroidScreen(screenAccessibility, iMikaShell2, lazyDisplay, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 524280, null);
                this.screen = androidScreen;
                SelfCheckTargetActivity.Companion companion3 = SelfCheckTargetActivity.INSTANCE;
                Context app3 = this.app;
                Intrinsics.checkNotNullExpressionValue(app3, "app");
                Intent intent3 = companion3.intent(app3);
                c16052.L$0 = iMikaShell;
                c16052.L$1 = agentDisplay;
                c16052.L$2 = androidScreen;
                c16052.L$3 = null;
                c16052.L$4 = null;
                c16052.label = 2;
                objOpenOwnPage = androidScreen.openOwnPage(intent3, c16052);
                if (objOpenOwnPage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iMikaShell3 = iMikaShell;
                androidScreen2 = androidScreen;
                objOpenApp = objOpenOwnPage;
                agentDisplay2 = agentDisplay;
                actionResult = (ActionResult) objOpenApp;
                if (actionResult instanceof ActionResult.Ok) {
                    break;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not open on Mika's display (" + reason(actionResult) + ")", Advice.LaunchFailed);
            case 2:
                androidScreen2 = (AndroidScreen) c16052.L$2;
                agentDisplay2 = (AgentDisplay) c16052.L$1;
                iMikaShell3 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                actionResult = (ActionResult) objOpenApp;
                if (actionResult instanceof ActionResult.Ok) {
                    break;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not open on Mika's display (" + reason(actionResult) + ")", Advice.LaunchFailed);
            case 3:
                androidScreen2 = (AndroidScreen) c16052.L$2;
                agentDisplay2 = (AgentDisplay) c16052.L$1;
                iMikaShell3 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                main = Dispatchers.getMain();
                c16062 = new C16062(null);
                c16052.L$0 = iMikaShell3;
                c16052.L$1 = agentDisplay2;
                c16052.L$2 = androidScreen2;
                c16052.label = 4;
                if (BuildersKt.withContext(main, c16062, c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iMikaShell4 = iMikaShell3;
                agentDisplay3 = agentDisplay2;
                androidScreen3 = androidScreen2;
                SystemPickers systemPickers2 = SystemPickers.INSTANCE;
                PackageManager packageManager2 = this.app.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager2, "getPackageManager(...)");
                str = systemPickers2.settingsPackage(packageManager2);
                if (str == null) {
                    str2 = "no system Settings app found";
                } else {
                    c16052.L$0 = iMikaShell4;
                    c16052.L$1 = agentDisplay3;
                    c16052.L$2 = androidScreen3;
                    c16052.L$3 = str;
                    c16052.label = 5;
                    objOpenApp = androidScreen3.openApp(str, false, c16052);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult2 = (ActionResult) objOpenApp;
                    if (actionResult2 instanceof ActionResult.Failed) {
                        failed = (ActionResult.Failed) actionResult2;
                        if (Intrinsics.areEqual(failed.getReason(), "app_in_use_by_user")) {
                            str2 = SETTINGS_IN_USE;
                        } else {
                            str2 = "Settings did not open (" + failed.getReason() + ")";
                        }
                    } else {
                        if (actionResult2 instanceof ActionResult.Ok) {
                            throw new NoWhenBranchMatchedException();
                        }
                        CoroutineDispatcher io4 = Dispatchers.getIO();
                        AndroidSelfCheck$appLaunch$settingsNote$onMika$1 androidSelfCheck$appLaunch$settingsNote$onMika$2 = new AndroidSelfCheck$appLaunch$settingsNote$onMika$1(this, iMikaShell4, agentDisplay3, null);
                        c16052.L$0 = iMikaShell4;
                        c16052.L$1 = agentDisplay3;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = str;
                        c16052.label = 6;
                        objOpenApp = BuildersKt.withContext(io4, androidSelfCheck$appLaunch$settingsNote$onMika$2, c16052);
                        if (objOpenApp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iMikaShell5 = iMikaShell4;
                        agentDisplay4 = agentDisplay3;
                        androidScreen3 = androidScreen3;
                        str3 = str;
                        zAreEqual = Intrinsics.areEqual(objOpenApp, str3);
                        CoroutineDispatcher io5 = Dispatchers.getIO();
                        AndroidSelfCheck$appLaunch$settingsNote$onMain$1 androidSelfCheck$appLaunch$settingsNote$onMain$2 = new AndroidSelfCheck$appLaunch$settingsNote$onMain$1(this, iMikaShell5, null);
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = str3;
                        c16052.Z$0 = zAreEqual;
                        c16052.label = 7;
                        objOpenApp = BuildersKt.withContext(io5, androidSelfCheck$appLaunch$settingsNote$onMain$2, c16052);
                        if (objOpenApp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zAreEqual2 = Intrinsics.areEqual(objOpenApp, str3);
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = null;
                        c16052.Z$0 = zAreEqual;
                        c16052.Z$1 = zAreEqual2;
                        c16052.label = 8;
                        if (sampleMain(iMikaShell5, "Settings", c16052) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = zAreEqual;
                        z2 = zAreEqual2;
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.Z$0 = z;
                        c16052.Z$1 = z2;
                        c16052.label = 9;
                        if (androidScreen3.back(c16052) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (z2) {
                            str2 = SETTINGS_ON_MAIN;
                        } else if (z) {
                            str2 = "Settings did not come to the front of Mika's display";
                        } else {
                            str2 = null;
                        }
                        agentDisplay3 = agentDisplay4;
                        iMikaShell4 = iMikaShell5;
                    }
                }
                SelfCheckTargetActivity.Companion companion4 = SelfCheckTargetActivity.INSTANCE;
                Context app4 = this.app;
                Intrinsics.checkNotNullExpressionValue(app4, "app");
                Intent intent4 = companion4.intent(app4);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent4, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass4 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass4, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 4:
                androidScreen2 = (AndroidScreen) c16052.L$2;
                agentDisplay2 = (AgentDisplay) c16052.L$1;
                iMikaShell3 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                iMikaShell4 = iMikaShell3;
                agentDisplay3 = agentDisplay2;
                androidScreen3 = androidScreen2;
                SystemPickers systemPickers3 = SystemPickers.INSTANCE;
                PackageManager packageManager3 = this.app.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager3, "getPackageManager(...)");
                str = systemPickers3.settingsPackage(packageManager3);
                if (str == null) {
                    str2 = "no system Settings app found";
                } else {
                    c16052.L$0 = iMikaShell4;
                    c16052.L$1 = agentDisplay3;
                    c16052.L$2 = androidScreen3;
                    c16052.L$3 = str;
                    c16052.label = 5;
                    objOpenApp = androidScreen3.openApp(str, false, c16052);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult2 = (ActionResult) objOpenApp;
                    if (actionResult2 instanceof ActionResult.Failed) {
                        failed = (ActionResult.Failed) actionResult2;
                        if (Intrinsics.areEqual(failed.getReason(), "app_in_use_by_user")) {
                            str2 = SETTINGS_IN_USE;
                        } else {
                            str2 = "Settings did not open (" + failed.getReason() + ")";
                        }
                    } else {
                        if (actionResult2 instanceof ActionResult.Ok) {
                            throw new NoWhenBranchMatchedException();
                        }
                        CoroutineDispatcher io6 = Dispatchers.getIO();
                        AndroidSelfCheck$appLaunch$settingsNote$onMika$1 androidSelfCheck$appLaunch$settingsNote$onMika$3 = new AndroidSelfCheck$appLaunch$settingsNote$onMika$1(this, iMikaShell4, agentDisplay3, null);
                        c16052.L$0 = iMikaShell4;
                        c16052.L$1 = agentDisplay3;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = str;
                        c16052.label = 6;
                        objOpenApp = BuildersKt.withContext(io6, androidSelfCheck$appLaunch$settingsNote$onMika$3, c16052);
                        if (objOpenApp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iMikaShell5 = iMikaShell4;
                        agentDisplay4 = agentDisplay3;
                        androidScreen3 = androidScreen3;
                        str3 = str;
                        zAreEqual = Intrinsics.areEqual(objOpenApp, str3);
                        CoroutineDispatcher io7 = Dispatchers.getIO();
                        AndroidSelfCheck$appLaunch$settingsNote$onMain$1 androidSelfCheck$appLaunch$settingsNote$onMain$3 = new AndroidSelfCheck$appLaunch$settingsNote$onMain$1(this, iMikaShell5, null);
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = str3;
                        c16052.Z$0 = zAreEqual;
                        c16052.label = 7;
                        objOpenApp = BuildersKt.withContext(io7, androidSelfCheck$appLaunch$settingsNote$onMain$3, c16052);
                        if (objOpenApp == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zAreEqual2 = Intrinsics.areEqual(objOpenApp, str3);
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.L$3 = null;
                        c16052.Z$0 = zAreEqual;
                        c16052.Z$1 = zAreEqual2;
                        c16052.label = 8;
                        if (sampleMain(iMikaShell5, "Settings", c16052) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = zAreEqual;
                        z2 = zAreEqual2;
                        c16052.L$0 = iMikaShell5;
                        c16052.L$1 = agentDisplay4;
                        c16052.L$2 = androidScreen3;
                        c16052.Z$0 = z;
                        c16052.Z$1 = z2;
                        c16052.label = 9;
                        if (androidScreen3.back(c16052) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (z2) {
                            str2 = SETTINGS_ON_MAIN;
                        } else if (z) {
                            str2 = "Settings did not come to the front of Mika's display";
                        } else {
                            str2 = null;
                        }
                        agentDisplay3 = agentDisplay4;
                        iMikaShell4 = iMikaShell5;
                    }
                }
                SelfCheckTargetActivity.Companion companion5 = SelfCheckTargetActivity.INSTANCE;
                Context app5 = this.app;
                Intrinsics.checkNotNullExpressionValue(app5, "app");
                Intent intent5 = companion5.intent(app5);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent5, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass5 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass5, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 5:
                str = (String) c16052.L$3;
                androidScreen3 = (AndroidScreen) c16052.L$2;
                agentDisplay3 = (AgentDisplay) c16052.L$1;
                iMikaShell4 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                actionResult2 = (ActionResult) objOpenApp;
                if (actionResult2 instanceof ActionResult.Failed) {
                    failed = (ActionResult.Failed) actionResult2;
                    if (Intrinsics.areEqual(failed.getReason(), "app_in_use_by_user")) {
                        str2 = SETTINGS_IN_USE;
                    } else {
                        str2 = "Settings did not open (" + failed.getReason() + ")";
                    }
                } else {
                    if (actionResult2 instanceof ActionResult.Ok) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CoroutineDispatcher io8 = Dispatchers.getIO();
                    AndroidSelfCheck$appLaunch$settingsNote$onMika$1 androidSelfCheck$appLaunch$settingsNote$onMika$4 = new AndroidSelfCheck$appLaunch$settingsNote$onMika$1(this, iMikaShell4, agentDisplay3, null);
                    c16052.L$0 = iMikaShell4;
                    c16052.L$1 = agentDisplay3;
                    c16052.L$2 = androidScreen3;
                    c16052.L$3 = str;
                    c16052.label = 6;
                    objOpenApp = BuildersKt.withContext(io8, androidSelfCheck$appLaunch$settingsNote$onMika$4, c16052);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    iMikaShell5 = iMikaShell4;
                    agentDisplay4 = agentDisplay3;
                    androidScreen3 = androidScreen3;
                    str3 = str;
                    zAreEqual = Intrinsics.areEqual(objOpenApp, str3);
                    CoroutineDispatcher io9 = Dispatchers.getIO();
                    AndroidSelfCheck$appLaunch$settingsNote$onMain$1 androidSelfCheck$appLaunch$settingsNote$onMain$4 = new AndroidSelfCheck$appLaunch$settingsNote$onMain$1(this, iMikaShell5, null);
                    c16052.L$0 = iMikaShell5;
                    c16052.L$1 = agentDisplay4;
                    c16052.L$2 = androidScreen3;
                    c16052.L$3 = str3;
                    c16052.Z$0 = zAreEqual;
                    c16052.label = 7;
                    objOpenApp = BuildersKt.withContext(io9, androidSelfCheck$appLaunch$settingsNote$onMain$4, c16052);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zAreEqual2 = Intrinsics.areEqual(objOpenApp, str3);
                    c16052.L$0 = iMikaShell5;
                    c16052.L$1 = agentDisplay4;
                    c16052.L$2 = androidScreen3;
                    c16052.L$3 = null;
                    c16052.Z$0 = zAreEqual;
                    c16052.Z$1 = zAreEqual2;
                    c16052.label = 8;
                    if (sampleMain(iMikaShell5, "Settings", c16052) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z = zAreEqual;
                    z2 = zAreEqual2;
                    c16052.L$0 = iMikaShell5;
                    c16052.L$1 = agentDisplay4;
                    c16052.L$2 = androidScreen3;
                    c16052.Z$0 = z;
                    c16052.Z$1 = z2;
                    c16052.label = 9;
                    if (androidScreen3.back(c16052) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (z2) {
                        str2 = SETTINGS_ON_MAIN;
                    } else if (z) {
                        str2 = "Settings did not come to the front of Mika's display";
                    } else {
                        str2 = null;
                    }
                    agentDisplay3 = agentDisplay4;
                    iMikaShell4 = iMikaShell5;
                }
                SelfCheckTargetActivity.Companion companion6 = SelfCheckTargetActivity.INSTANCE;
                Context app6 = this.app;
                Intrinsics.checkNotNullExpressionValue(app6, "app");
                Intent intent6 = companion6.intent(app6);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent6, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass6 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass6, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 6:
                str = (String) c16052.L$3;
                androidScreen3 = (AndroidScreen) c16052.L$2;
                agentDisplay3 = (AgentDisplay) c16052.L$1;
                iMikaShell4 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                iMikaShell5 = iMikaShell4;
                agentDisplay4 = agentDisplay3;
                androidScreen3 = androidScreen3;
                str3 = str;
                zAreEqual = Intrinsics.areEqual(objOpenApp, str3);
                CoroutineDispatcher io10 = Dispatchers.getIO();
                AndroidSelfCheck$appLaunch$settingsNote$onMain$1 androidSelfCheck$appLaunch$settingsNote$onMain$5 = new AndroidSelfCheck$appLaunch$settingsNote$onMain$1(this, iMikaShell5, null);
                c16052.L$0 = iMikaShell5;
                c16052.L$1 = agentDisplay4;
                c16052.L$2 = androidScreen3;
                c16052.L$3 = str3;
                c16052.Z$0 = zAreEqual;
                c16052.label = 7;
                objOpenApp = BuildersKt.withContext(io10, androidSelfCheck$appLaunch$settingsNote$onMain$5, c16052);
                if (objOpenApp == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zAreEqual2 = Intrinsics.areEqual(objOpenApp, str3);
                c16052.L$0 = iMikaShell5;
                c16052.L$1 = agentDisplay4;
                c16052.L$2 = androidScreen3;
                c16052.L$3 = null;
                c16052.Z$0 = zAreEqual;
                c16052.Z$1 = zAreEqual2;
                c16052.label = 8;
                if (sampleMain(iMikaShell5, "Settings", c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zAreEqual;
                z2 = zAreEqual2;
                c16052.L$0 = iMikaShell5;
                c16052.L$1 = agentDisplay4;
                c16052.L$2 = androidScreen3;
                c16052.Z$0 = z;
                c16052.Z$1 = z2;
                c16052.label = 9;
                if (androidScreen3.back(c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (z2) {
                    str2 = SETTINGS_ON_MAIN;
                } else if (z) {
                    str2 = "Settings did not come to the front of Mika's display";
                } else {
                    str2 = null;
                }
                agentDisplay3 = agentDisplay4;
                iMikaShell4 = iMikaShell5;
                SelfCheckTargetActivity.Companion companion7 = SelfCheckTargetActivity.INSTANCE;
                Context app7 = this.app;
                Intrinsics.checkNotNullExpressionValue(app7, "app");
                Intent intent7 = companion7.intent(app7);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent7, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass7 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass7, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 7:
                zAreEqual = c16052.Z$0;
                str3 = (String) c16052.L$3;
                androidScreen3 = (AndroidScreen) c16052.L$2;
                agentDisplay4 = (AgentDisplay) c16052.L$1;
                iMikaShell5 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                zAreEqual2 = Intrinsics.areEqual(objOpenApp, str3);
                c16052.L$0 = iMikaShell5;
                c16052.L$1 = agentDisplay4;
                c16052.L$2 = androidScreen3;
                c16052.L$3 = null;
                c16052.Z$0 = zAreEqual;
                c16052.Z$1 = zAreEqual2;
                c16052.label = 8;
                if (sampleMain(iMikaShell5, "Settings", c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zAreEqual;
                z2 = zAreEqual2;
                c16052.L$0 = iMikaShell5;
                c16052.L$1 = agentDisplay4;
                c16052.L$2 = androidScreen3;
                c16052.Z$0 = z;
                c16052.Z$1 = z2;
                c16052.label = 9;
                if (androidScreen3.back(c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (z2) {
                    str2 = SETTINGS_ON_MAIN;
                } else if (z) {
                    str2 = "Settings did not come to the front of Mika's display";
                } else {
                    str2 = null;
                }
                agentDisplay3 = agentDisplay4;
                iMikaShell4 = iMikaShell5;
                SelfCheckTargetActivity.Companion companion8 = SelfCheckTargetActivity.INSTANCE;
                Context app8 = this.app;
                Intrinsics.checkNotNullExpressionValue(app8, "app");
                Intent intent8 = companion8.intent(app8);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent8, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass8 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass8, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 8:
                z2 = c16052.Z$1;
                z = c16052.Z$0;
                androidScreen3 = (AndroidScreen) c16052.L$2;
                agentDisplay4 = (AgentDisplay) c16052.L$1;
                iMikaShell5 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                c16052.L$0 = iMikaShell5;
                c16052.L$1 = agentDisplay4;
                c16052.L$2 = androidScreen3;
                c16052.Z$0 = z;
                c16052.Z$1 = z2;
                c16052.label = 9;
                if (androidScreen3.back(c16052) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (z2) {
                    str2 = SETTINGS_ON_MAIN;
                } else if (z) {
                    str2 = "Settings did not come to the front of Mika's display";
                } else {
                    str2 = null;
                }
                agentDisplay3 = agentDisplay4;
                iMikaShell4 = iMikaShell5;
                SelfCheckTargetActivity.Companion companion9 = SelfCheckTargetActivity.INSTANCE;
                Context app9 = this.app;
                Intrinsics.checkNotNullExpressionValue(app9, "app");
                Intent intent9 = companion9.intent(app9);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent9, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass9 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass9, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 9:
                z2 = c16052.Z$1;
                z = c16052.Z$0;
                androidScreen3 = (AndroidScreen) c16052.L$2;
                agentDisplay4 = (AgentDisplay) c16052.L$1;
                iMikaShell5 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                if (z2) {
                    str2 = SETTINGS_ON_MAIN;
                } else if (z) {
                    str2 = "Settings did not come to the front of Mika's display";
                } else {
                    str2 = null;
                }
                agentDisplay3 = agentDisplay4;
                iMikaShell4 = iMikaShell5;
                SelfCheckTargetActivity.Companion companion10 = SelfCheckTargetActivity.INSTANCE;
                Context app10 = this.app;
                Intrinsics.checkNotNullExpressionValue(app10, "app");
                Intent intent10 = companion10.intent(app10);
                c16052.L$0 = iMikaShell4;
                c16052.L$1 = agentDisplay3;
                c16052.L$2 = str2;
                c16052.L$3 = null;
                c16052.label = 10;
                objOpenOwnPage2 = androidScreen3.openOwnPage(intent10, c16052);
                if (objOpenOwnPage2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay5 = agentDisplay3;
                iMikaShell6 = iMikaShell4;
                str4 = str2;
                objOpenApp = objOpenOwnPage2;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass10 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass10, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 10:
                String str6 = (String) c16052.L$2;
                agentDisplay5 = (AgentDisplay) c16052.L$1;
                iMikaShell6 = (IMikaShell) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                str4 = str6;
                actionResult3 = (ActionResult) objOpenApp;
                if (actionResult3 instanceof ActionResult.Ok) {
                    AnonymousClass3 anonymousClass11 = new AnonymousClass3(iMikaShell6, agentDisplay5, null);
                    c16052.L$0 = str4;
                    c16052.L$1 = actionResult3;
                    c16052.L$2 = null;
                    c16052.label = 11;
                    objOpenApp = poll$default(this, 0L, anonymousClass11, c16052, 1, null);
                    if (objOpenApp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str5 = str4;
                    actionResult4 = actionResult3;
                    if (((Boolean) objOpenApp).booleanValue()) {
                        if (str5 == null) {
                            return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                            return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                        }
                        if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                        }
                    }
                    actionResult3 = actionResult4;
                }
                return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
            case 11:
                actionResult4 = (ActionResult) c16052.L$1;
                str5 = (String) c16052.L$0;
                ResultKt.throwOnFailure(objOpenApp);
                if (((Boolean) objOpenApp).booleanValue()) {
                    actionResult3 = actionResult4;
                    return CheckOutcome.INSTANCE.fail("Mika's test page did not reopen after Settings (" + reason(actionResult3) + ")", Advice.LaunchFailed);
                }
                if (str5 == null) {
                    return CheckOutcome.INSTANCE.pass("Mika's test page and Settings opened on Mika's display");
                }
                if (Intrinsics.areEqual(str5, SETTINGS_ON_MAIN)) {
                    return CheckOutcome.INSTANCE.fail("test page ok; " + str5, Advice.OpenedOnMainScreen);
                }
                if (Intrinsics.areEqual(str5, SETTINGS_IN_USE)) {
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$2", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16062 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16062(Continuation<? super C16062> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16062(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16062) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SelfCheckTargetActivity.INSTANCE.finishOpen();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$3", f = "AndroidSelfCheck.kt", i = {}, l = {433}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ AgentDisplay $d;
        final /* synthetic */ IMikaShell $sh;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$sh = iMikaShell;
            this.$d = agentDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidSelfCheck.this.new AnonymousClass3(this.$sh, this.$d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidSelfCheck.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$appLaunch$3$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ AgentDisplay $d;
            final /* synthetic */ IMikaShell $sh;
            int label;
            final /* synthetic */ AndroidSelfCheck this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidSelfCheck;
                this.$sh = iMikaShell;
                this.$d = agentDisplay;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$sh, this.$d, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.this$0.isTestPageOnTop(this.$sh, this.$d.getDisplayId()));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidSelfCheck.this, this.$sh, this.$d, null), this);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x015b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0168  */
    /* JADX WARN: Code duplicated, block: B:55:0x016e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0171  */
    /* JADX WARN: Code duplicated, block: B:59:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:84:0x0236  */
    /* JADX WARN: Code duplicated, block: B:87:0x023c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0248  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object screenReading(Continuation<? super CheckOutcome> continuation) {
        C16211 c16211;
        AgentDisplay agentDisplay;
        AndroidScreen androidScreen;
        IMikaShell iMikaShell;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        T t;
        Ref.ObjectRef objectRef3;
        Object objScreenReading$inspect;
        Ref.ObjectRef objectRef4;
        T t2;
        Ref.ObjectRef objectRef5;
        AgentDisplay agentDisplay2;
        Function1<? super Continuation<? super Boolean>, ? extends Object> c16222;
        AgentDisplay agentDisplay3;
        Ref.ObjectRef objectRef6;
        Ref.ObjectRef objectRef7;
        SelfCheckWindowRead selfCheckWindowRead;
        ScreenSnapshot content;
        Object objAwaitFrame;
        Object obj;
        ScreenSnapshot screenSnapshot;
        String str;
        String strJoinToString$default;
        ScreenSnapshot content2;
        Bitmap bitmap;
        boolean z;
        if (continuation instanceof C16211) {
            c16211 = (C16211) continuation;
            if ((c16211.label & Integer.MIN_VALUE) != 0) {
                c16211.label -= Integer.MIN_VALUE;
            } else {
                c16211 = new C16211(continuation);
            }
        } else {
            c16211 = new C16211(continuation);
        }
        C16211 c16212 = c16211;
        Object obj2 = c16212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16212.label;
        if (i != 0) {
            if (i == 1) {
                AgentDisplay agentDisplay4 = (AgentDisplay) c16212.L$2;
                IMikaShell iMikaShell2 = (IMikaShell) c16212.L$1;
                AndroidScreen androidScreen2 = (AndroidScreen) c16212.L$0;
                ResultKt.throwOnFailure(obj2);
                androidScreen = androidScreen2;
                iMikaShell = iMikaShell2;
                agentDisplay = agentDisplay4;
            } else if (i == 2) {
                objectRef = (Ref.ObjectRef) c16212.L$4;
                objectRef2 = (Ref.ObjectRef) c16212.L$3;
                agentDisplay = (AgentDisplay) c16212.L$2;
                iMikaShell = (IMikaShell) c16212.L$1;
                androidScreen = (AndroidScreen) c16212.L$0;
                ResultKt.throwOnFailure(obj2);
                t = obj2;
                objectRef.element = t;
                objectRef3 = new Ref.ObjectRef();
                ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) objectRef2.element;
                c16212.L$0 = androidScreen;
                c16212.L$1 = iMikaShell;
                c16212.L$2 = agentDisplay;
                c16212.L$3 = objectRef2;
                c16212.L$4 = objectRef3;
                c16212.L$5 = objectRef3;
                c16212.label = 3;
                objScreenReading$inspect = screenReading$inspect(this, iMikaShell, agentDisplay, screenSnapshot2, c16212);
                if (objScreenReading$inspect == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef4 = objectRef3;
                t2 = objScreenReading$inspect;
                objectRef5 = objectRef2;
                AndroidScreen androidScreen3 = androidScreen;
                IMikaShell iMikaShell3 = iMikaShell;
                agentDisplay2 = agentDisplay;
                objectRef3.element = t2;
                c16222 = new C16222(objectRef5, androidScreen3, objectRef4, this, iMikaShell3, agentDisplay2, null);
                c16212.L$0 = agentDisplay2;
                c16212.L$1 = objectRef5;
                c16212.L$2 = objectRef4;
                c16212.L$3 = null;
                c16212.L$4 = null;
                c16212.L$5 = null;
                c16212.label = 4;
                if (poll(5000L, c16222, c16212) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay3 = agentDisplay2;
                objectRef6 = objectRef5;
                objectRef7 = objectRef4;
                selfCheckWindowRead = (SelfCheckWindowRead) objectRef7.element;
                if (!selfCheckWindowRead.getReady()) {
                    if (selfCheckWindowRead.getWrongAppOnTop()) {
                        str = "; another app is above Mika";
                    } else {
                        str = "";
                    }
                    CheckOutcome.Companion companion = CheckOutcome.INSTANCE;
                    strJoinToString$default = CollectionsKt.joinToString$default(selfCheckWindowRead.getMissing(), null, null, null, 0, null, null, 63, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = ProviderStore.USE_NONE;
                    }
                    content2 = selfCheckWindowRead.getContent();
                    if (content2 == null) {
                        content2 = (ScreenSnapshot) objectRef6.element;
                    }
                    return companion.fail("missing " + ((Object) strJoinToString$default) + "; " + seen(content2) + str, Advice.ReadFailed);
                }
                content = selfCheckWindowRead.getContent();
                if (content == null) {
                    return CheckOutcome.INSTANCE.fail("Mika's window is not readable", Advice.ReadFailed);
                }
                c16212.L$0 = content;
                c16212.L$1 = null;
                c16212.L$2 = null;
                c16212.label = 5;
                objAwaitFrame = awaitFrame(agentDisplay3, c16212);
                if (objAwaitFrame == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objAwaitFrame;
                screenSnapshot = content;
            } else if (i == 3) {
                objectRef3 = (Ref.ObjectRef) c16212.L$5;
                Ref.ObjectRef objectRef8 = (Ref.ObjectRef) c16212.L$4;
                objectRef2 = (Ref.ObjectRef) c16212.L$3;
                agentDisplay = (AgentDisplay) c16212.L$2;
                iMikaShell = (IMikaShell) c16212.L$1;
                androidScreen = (AndroidScreen) c16212.L$0;
                ResultKt.throwOnFailure(obj2);
                objectRef4 = objectRef8;
                t2 = obj2;
                objectRef5 = objectRef2;
                AndroidScreen androidScreen4 = androidScreen;
                IMikaShell iMikaShell4 = iMikaShell;
                agentDisplay2 = agentDisplay;
                objectRef3.element = t2;
                c16222 = new C16222(objectRef5, androidScreen4, objectRef4, this, iMikaShell4, agentDisplay2, null);
                c16212.L$0 = agentDisplay2;
                c16212.L$1 = objectRef5;
                c16212.L$2 = objectRef4;
                c16212.L$3 = null;
                c16212.L$4 = null;
                c16212.L$5 = null;
                c16212.label = 4;
                if (poll(5000L, c16222, c16212) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentDisplay3 = agentDisplay2;
                objectRef6 = objectRef5;
                objectRef7 = objectRef4;
                selfCheckWindowRead = (SelfCheckWindowRead) objectRef7.element;
                if (!selfCheckWindowRead.getReady()) {
                    if (selfCheckWindowRead.getWrongAppOnTop()) {
                        str = "; another app is above Mika";
                    } else {
                        str = "";
                    }
                    CheckOutcome.Companion companion2 = CheckOutcome.INSTANCE;
                    strJoinToString$default = CollectionsKt.joinToString$default(selfCheckWindowRead.getMissing(), null, null, null, 0, null, null, 63, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = ProviderStore.USE_NONE;
                    }
                    content2 = selfCheckWindowRead.getContent();
                    if (content2 == null) {
                        content2 = (ScreenSnapshot) objectRef6.element;
                    }
                    return companion2.fail("missing " + ((Object) strJoinToString$default) + "; " + seen(content2) + str, Advice.ReadFailed);
                }
                content = selfCheckWindowRead.getContent();
                if (content == null) {
                    return CheckOutcome.INSTANCE.fail("Mika's window is not readable", Advice.ReadFailed);
                }
                c16212.L$0 = content;
                c16212.L$1 = null;
                c16212.L$2 = null;
                c16212.label = 5;
                objAwaitFrame = awaitFrame(agentDisplay3, c16212);
                if (objAwaitFrame == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objAwaitFrame;
                screenSnapshot = content;
            } else if (i == 4) {
                objectRef7 = (Ref.ObjectRef) c16212.L$2;
                objectRef6 = (Ref.ObjectRef) c16212.L$1;
                agentDisplay3 = (AgentDisplay) c16212.L$0;
                ResultKt.throwOnFailure(obj2);
                selfCheckWindowRead = (SelfCheckWindowRead) objectRef7.element;
                if (!selfCheckWindowRead.getReady()) {
                    if (selfCheckWindowRead.getWrongAppOnTop()) {
                        str = "; another app is above Mika";
                    } else {
                        str = "";
                    }
                    CheckOutcome.Companion companion3 = CheckOutcome.INSTANCE;
                    strJoinToString$default = CollectionsKt.joinToString$default(selfCheckWindowRead.getMissing(), null, null, null, 0, null, null, 63, null);
                    if (strJoinToString$default.length() == 0) {
                        strJoinToString$default = ProviderStore.USE_NONE;
                    }
                    content2 = selfCheckWindowRead.getContent();
                    if (content2 == null) {
                        content2 = (ScreenSnapshot) objectRef6.element;
                    }
                    return companion3.fail("missing " + ((Object) strJoinToString$default) + "; " + seen(content2) + str, Advice.ReadFailed);
                }
                content = selfCheckWindowRead.getContent();
                if (content == null) {
                    return CheckOutcome.INSTANCE.fail("Mika's window is not readable", Advice.ReadFailed);
                }
                c16212.L$0 = content;
                c16212.L$1 = null;
                c16212.L$2 = null;
                c16212.label = 5;
                objAwaitFrame = awaitFrame(agentDisplay3, c16212);
                if (objAwaitFrame == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objAwaitFrame;
                screenSnapshot = content;
            } else {
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                screenSnapshot = (ScreenSnapshot) c16212.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
            }
            bitmap = (Bitmap) obj;
            if (bitmap == null) {
                return CheckOutcome.INSTANCE.fail("tree ok; no screenshot from the display", Advice.BlankFrames);
            }
            try {
                int[] iArrLumaGrid = FrameMath.INSTANCE.lumaGrid(bitmap.getWidth(), bitmap.getHeight(), new AndroidSelfCheck$screenReading$blank$grid$1(bitmap));
                if (!FrameMath.INSTANCE.isBlack(bitmap.getWidth(), bitmap.getHeight(), new AndroidSelfCheck$screenReading$blank$1(bitmap)) || ArraysKt.maxOrThrow(iArrLumaGrid) - ArraysKt.minOrThrow(iArrLumaGrid) < 8) {
                    z = true;
                } else {
                    z = false;
                }
                bitmap.recycle();
                if (z) {
                    return CheckOutcome.INSTANCE.fail("tree ok; screenshot is blank or black", Advice.BlankFrames);
                }
                return CheckOutcome.INSTANCE.pass(screenSnapshot.getElements().size() + " Mika-window elements, all expected found; screenshot not blank");
            } catch (Throwable th) {
                bitmap.recycle();
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj2);
        AndroidScreen androidScreen5 = this.screen;
        if (androidScreen5 == null) {
            return CheckOutcome.INSTANCE.fail("no screen", Advice.LaunchFailed);
        }
        IMikaShell iMikaShell5 = this.shell;
        if (iMikaShell5 == null) {
            return CheckOutcome.INSTANCE.fail("no helper", Advice.SetUpPhoneControl);
        }
        agentDisplay = this.display;
        if (agentDisplay == null) {
            return CheckOutcome.INSTANCE.fail("no display", Advice.DisplayFailed);
        }
        c16212.L$0 = androidScreen5;
        c16212.L$1 = iMikaShell5;
        c16212.L$2 = agentDisplay;
        c16212.label = 1;
        if (androidScreen5.waitStable(2000L, c16212) == coroutine_suspended) {
            return coroutine_suspended;
        }
        androidScreen = androidScreen5;
        iMikaShell = iMikaShell5;
        objectRef = new Ref.ObjectRef();
        c16212.L$0 = androidScreen;
        c16212.L$1 = iMikaShell;
        c16212.L$2 = agentDisplay;
        c16212.L$3 = objectRef;
        c16212.L$4 = objectRef;
        c16212.label = 2;
        Object objSnapshot = androidScreen.snapshot(c16212);
        if (objSnapshot == coroutine_suspended) {
            return coroutine_suspended;
        }
        objectRef2 = objectRef;
        t = objSnapshot;
        objectRef.element = t;
        objectRef3 = new Ref.ObjectRef();
        ScreenSnapshot screenSnapshot3 = (ScreenSnapshot) objectRef2.element;
        c16212.L$0 = androidScreen;
        c16212.L$1 = iMikaShell;
        c16212.L$2 = agentDisplay;
        c16212.L$3 = objectRef2;
        c16212.L$4 = objectRef3;
        c16212.L$5 = objectRef3;
        c16212.label = 3;
        objScreenReading$inspect = screenReading$inspect(this, iMikaShell, agentDisplay, screenSnapshot3, c16212);
        if (objScreenReading$inspect == coroutine_suspended) {
            return coroutine_suspended;
        }
        objectRef4 = objectRef3;
        t2 = objScreenReading$inspect;
        objectRef5 = objectRef2;
        AndroidScreen androidScreen6 = androidScreen;
        IMikaShell iMikaShell6 = iMikaShell;
        agentDisplay2 = agentDisplay;
        objectRef3.element = t2;
        c16222 = new C16222(objectRef5, androidScreen6, objectRef4, this, iMikaShell6, agentDisplay2, null);
        c16212.L$0 = agentDisplay2;
        c16212.L$1 = objectRef5;
        c16212.L$2 = objectRef4;
        c16212.L$3 = null;
        c16212.L$4 = null;
        c16212.L$5 = null;
        c16212.label = 4;
        if (poll(5000L, c16222, c16212) == coroutine_suspended) {
            return coroutine_suspended;
        }
        agentDisplay3 = agentDisplay2;
        objectRef6 = objectRef5;
        objectRef7 = objectRef4;
        selfCheckWindowRead = (SelfCheckWindowRead) objectRef7.element;
        if (!selfCheckWindowRead.getReady()) {
            if (selfCheckWindowRead.getWrongAppOnTop()) {
                str = "; another app is above Mika";
            } else {
                str = "";
            }
            CheckOutcome.Companion companion4 = CheckOutcome.INSTANCE;
            strJoinToString$default = CollectionsKt.joinToString$default(selfCheckWindowRead.getMissing(), null, null, null, 0, null, null, 63, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = ProviderStore.USE_NONE;
            }
            content2 = selfCheckWindowRead.getContent();
            if (content2 == null) {
                content2 = (ScreenSnapshot) objectRef6.element;
            }
            return companion4.fail("missing " + ((Object) strJoinToString$default) + "; " + seen(content2) + str, Advice.ReadFailed);
        }
        content = selfCheckWindowRead.getContent();
        if (content == null) {
            return CheckOutcome.INSTANCE.fail("Mika's window is not readable", Advice.ReadFailed);
        }
        c16212.L$0 = content;
        c16212.L$1 = null;
        c16212.L$2 = null;
        c16212.label = 5;
        objAwaitFrame = awaitFrame(agentDisplay3, c16212);
        if (objAwaitFrame == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = objAwaitFrame;
        screenSnapshot = content;
        bitmap = (Bitmap) obj;
        if (bitmap == null) {
            return CheckOutcome.INSTANCE.fail("tree ok; no screenshot from the display", Advice.BlankFrames);
        }
        int[] iArrLumaGrid2 = FrameMath.INSTANCE.lumaGrid(bitmap.getWidth(), bitmap.getHeight(), new AndroidSelfCheck$screenReading$blank$grid$1(bitmap));
        if (FrameMath.INSTANCE.isBlack(bitmap.getWidth(), bitmap.getHeight(), new AndroidSelfCheck$screenReading$blank$1(bitmap))) {
            z = true;
        } else {
            z = true;
        }
        bitmap.recycle();
        if (z) {
            return CheckOutcome.INSTANCE.fail("tree ok; screenshot is blank or black", Advice.BlankFrames);
        }
        return CheckOutcome.INSTANCE.pass(screenSnapshot.getElements().size() + " Mika-window elements, all expected found; screenshot not blank");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object screenReading$inspect(final AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, ScreenSnapshot screenSnapshot, Continuation<? super SelfCheckWindowRead> continuation) {
        AndroidSelfCheck$screenReading$inspect$1 androidSelfCheck$screenReading$inspect$1;
        ScreenSnapshot screenSnapshot2;
        String str;
        if (continuation instanceof AndroidSelfCheck$screenReading$inspect$1) {
            androidSelfCheck$screenReading$inspect$1 = (AndroidSelfCheck$screenReading$inspect$1) continuation;
            if ((androidSelfCheck$screenReading$inspect$1.label & Integer.MIN_VALUE) != 0) {
                androidSelfCheck$screenReading$inspect$1.label -= Integer.MIN_VALUE;
            } else {
                androidSelfCheck$screenReading$inspect$1 = new AndroidSelfCheck$screenReading$inspect$1(continuation);
            }
        } else {
            androidSelfCheck$screenReading$inspect$1 = new AndroidSelfCheck$screenReading$inspect$1(continuation);
        }
        Object obj = androidSelfCheck$screenReading$inspect$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = androidSelfCheck$screenReading$inspect$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String packageName = androidSelfCheck.app.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AndroidSelfCheck$screenReading$inspect$2 androidSelfCheck$screenReading$inspect$2 = new AndroidSelfCheck$screenReading$inspect$2(androidSelfCheck, iMikaShell, agentDisplay, null);
            androidSelfCheck$screenReading$inspect$1.L$0 = androidSelfCheck;
            androidSelfCheck$screenReading$inspect$1.L$1 = screenSnapshot;
            androidSelfCheck$screenReading$inspect$1.L$2 = packageName;
            androidSelfCheck$screenReading$inspect$1.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, androidSelfCheck$screenReading$inspect$2, androidSelfCheck$screenReading$inspect$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshot2 = screenSnapshot;
            str = packageName;
            obj = objWithContext;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) androidSelfCheck$screenReading$inspect$1.L$2;
            ScreenSnapshot screenSnapshot3 = (ScreenSnapshot) androidSelfCheck$screenReading$inspect$1.L$1;
            AndroidSelfCheck androidSelfCheck2 = (AndroidSelfCheck) androidSelfCheck$screenReading$inspect$1.L$0;
            ResultKt.throwOnFailure(obj);
            str = str2;
            androidSelfCheck = androidSelfCheck2;
            screenSnapshot2 = screenSnapshot3;
        }
        return AndroidSelfCheckKt.readSelfCheckWindow(screenSnapshot2, str, (String) obj, EXPECTED, new AndroidSelfCheck$screenReading$inspect$3(androidSelfCheck), new Function2() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return AndroidSelfCheck.screenReading$inspect$lambda$9(this.f$0, (ScreenSnapshot) obj2, (String) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UiElement screenReading$inspect$lambda$9(AndroidSelfCheck androidSelfCheck, ScreenSnapshot readSelfCheckWindow, String key) {
        Intrinsics.checkNotNullParameter(readSelfCheckWindow, "$this$readSelfCheckWindow");
        Intrinsics.checkNotNullParameter(key, "key");
        return androidSelfCheck.find(readSelfCheckWindow, key);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$screenReading$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$screenReading$2", f = "AndroidSelfCheck.kt", i = {}, l = {459, 460}, m = "invokeSuspend", n = {}, s = {})
    static final class C16222 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ AgentDisplay $d;
        final /* synthetic */ Ref.ObjectRef<SelfCheckWindowRead> $inspected;
        final /* synthetic */ AndroidScreen $s;
        final /* synthetic */ IMikaShell $sh;
        final /* synthetic */ Ref.ObjectRef<ScreenSnapshot> $snap;
        Object L$0;
        int label;
        final /* synthetic */ AndroidSelfCheck this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16222(Ref.ObjectRef<ScreenSnapshot> objectRef, AndroidScreen androidScreen, Ref.ObjectRef<SelfCheckWindowRead> objectRef2, AndroidSelfCheck androidSelfCheck, IMikaShell iMikaShell, AgentDisplay agentDisplay, Continuation<? super C16222> continuation) {
            super(1, continuation);
            this.$snap = objectRef;
            this.$s = androidScreen;
            this.$inspected = objectRef2;
            this.this$0 = androidSelfCheck;
            this.$sh = iMikaShell;
            this.$d = agentDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C16222(this.$snap, this.$s, this.$inspected, this.this$0, this.$sh, this.$d, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C16222) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<ScreenSnapshot> objectRef;
            T t;
            Ref.ObjectRef<SelfCheckWindowRead> objectRef2;
            T t2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t2 = obj;
                }
                objectRef2.element = t2;
                return Boxing.boxBoolean(this.$inspected.element.getReady());
            }
            ResultKt.throwOnFailure(obj);
            objectRef = this.$snap;
            this.L$0 = objectRef;
            this.label = 1;
            Object objSnapshot = this.$s.snapshot(this);
            t = objSnapshot;
            if (objSnapshot == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef.element = t;
            Ref.ObjectRef<SelfCheckWindowRead> objectRef3 = this.$inspected;
            this.L$0 = objectRef3;
            this.label = 2;
            Object objScreenReading$inspect = AndroidSelfCheck.screenReading$inspect(this.this$0, this.$sh, this.$d, this.$snap.element, this);
            if (objScreenReading$inspect == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef3;
            t2 = objScreenReading$inspect;
            objectRef2.element = t2;
            return Boxing.boxBoolean(this.$inspected.element.getReady());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:103:0x050a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x050b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0566 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x0567  */
    /* JADX WARN: Code duplicated, block: B:113:0x058a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x058b  */
    /* JADX WARN: Code duplicated, block: B:118:0x05a3 A[LOOP:0: B:116:0x059d->B:118:0x05a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x05dc A[LOOP:1: B:120:0x05d6->B:122:0x05dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x061b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0622  */
    /* JADX WARN: Code duplicated, block: B:128:0x062c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0635  */
    /* JADX WARN: Code duplicated, block: B:42:0x027b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0281  */
    /* JADX WARN: Code duplicated, block: B:53:0x030c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x030d  */
    /* JADX WARN: Code duplicated, block: B:59:0x034c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x034d  */
    /* JADX WARN: Code duplicated, block: B:63:0x036a  */
    /* JADX WARN: Code duplicated, block: B:65:0x039d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x039e  */
    /* JADX WARN: Code duplicated, block: B:69:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x03ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x0407  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0432 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0433  */
    /* JADX WARN: Code duplicated, block: B:85:0x0446  */
    /* JADX WARN: Code duplicated, block: B:86:0x044d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0455  */
    /* JADX WARN: Code duplicated, block: B:91:0x0481 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0482  */
    /* JADX WARN: Code duplicated, block: B:95:0x04a1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.wangzan101.mika.core.screen.uistate.ScreenSnapshot] */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, com.wangzan101.mika.core.screen.uistate.ScreenSnapshot] */
    /* JADX WARN: Type inference failed for: r0v56, types: [T, com.wangzan101.mika.core.screen.uistate.ScreenSnapshot] */
    /* JADX WARN: Type inference failed for: r0v76, types: [T, com.wangzan101.mika.core.screen.uistate.ScreenSnapshot] */
    public final Object actions(Continuation<? super CheckOutcome> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
        AndroidSelfCheck androidSelfCheck;
        AndroidScreen androidScreen;
        IMikaShell iMikaShell;
        AgentDisplay agentDisplay;
        List list;
        List list2;
        Ref.ObjectRef objectRef2;
        UiElement uiElementFind;
        Integer numNumber;
        UiElement uiElementFind2;
        AgentDisplay agentDisplay2;
        boolean z;
        Ref.ObjectRef objectRef3;
        Integer num;
        Ref.ObjectRef objectRef4;
        IMikaShell iMikaShell2;
        List list3;
        List list4;
        AgentDisplay agentDisplay3;
        AndroidScreen androidScreen2;
        IMikaShell iMikaShell3;
        AgentDisplay agentDisplay4;
        List list5;
        Ref.ObjectRef objectRef5;
        List list6;
        List list7;
        AndroidScreen androidScreen3;
        Ref.ObjectRef objectRef6;
        AgentDisplay agentDisplay5;
        List list8;
        List list9;
        Object objSnapshot;
        AndroidScreen androidScreen4;
        IMikaShell iMikaShell4;
        AgentDisplay agentDisplay6;
        List list10;
        AndroidSelfCheck androidSelfCheck2;
        List list11;
        Ref.ObjectRef objectRef7;
        UiElement uiElementFind3;
        String str;
        List list12;
        List list13;
        Ref.ObjectRef objectRef8;
        boolean z2;
        AgentDisplay agentDisplay7;
        AndroidScreen androidScreen5;
        Ref.ObjectRef objectRef9;
        List list14;
        List list15;
        AndroidScreen androidScreen6;
        Ref.ObjectRef objectRef10;
        AndroidScreen androidScreen7;
        List list16;
        AndroidSelfCheck androidSelfCheck3;
        IMikaShell iMikaShell5;
        Ref.ObjectRef objectRef11;
        AgentDisplay agentDisplay8;
        UiElement uiElementFind4;
        List list17;
        Ref.ObjectRef objectRef12;
        AndroidScreen androidScreen8;
        String str2;
        IMikaShell iMikaShell6;
        boolean z3;
        AgentDisplay agentDisplay9;
        List list18;
        IMikaShell iMikaShell7;
        AgentDisplay agentDisplay10;
        List list19;
        Ref.ObjectRef objectRef13;
        AndroidScreen androidScreen9;
        AndroidSelfCheck androidSelfCheck4;
        List<String> listRows;
        UiElement uiElementFind5;
        int i;
        List list20;
        IMikaShell iMikaShell8;
        Continuation continuation2;
        AndroidScreen androidScreen10;
        AgentDisplay agentDisplay11;
        List list21;
        List list22;
        AndroidScreen androidScreen11;
        List list23;
        List list24;
        List list25;
        List list26;
        AgentDisplay agentDisplay12;
        IMikaShell iMikaShell9;
        AndroidScreen androidScreen12;
        Object obj;
        int i2;
        Object obj2;
        Object objUntil;
        List list27;
        IMikaShell iMikaShell10;
        List list28;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        String strJoinToString$default;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objSnapshot2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str3 = "scroll";
        String str4 = "type Chinese";
        String str5 = "tap";
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure(objSnapshot2);
                AndroidScreen androidScreen13 = this.screen;
                if (androidScreen13 == null) {
                    return CheckOutcome.INSTANCE.fail("no screen", Advice.LaunchFailed);
                }
                IMikaShell iMikaShell11 = this.shell;
                if (iMikaShell11 == null) {
                    return CheckOutcome.INSTANCE.fail("no helper", Advice.SetUpPhoneControl);
                }
                AgentDisplay agentDisplay13 = this.display;
                if (agentDisplay13 == null) {
                    return CheckOutcome.INSTANCE.fail("no display", Advice.DisplayFailed);
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                objectRef = new Ref.ObjectRef();
                anonymousClass2.L$0 = androidScreen13;
                anonymousClass2.L$1 = iMikaShell11;
                anonymousClass2.L$2 = agentDisplay13;
                anonymousClass2.L$3 = arrayList3;
                anonymousClass2.L$4 = arrayList4;
                anonymousClass2.L$5 = objectRef;
                anonymousClass2.L$6 = objectRef;
                anonymousClass2.L$7 = this;
                anonymousClass2.label = 1;
                objSnapshot2 = androidScreen13.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidSelfCheck = this;
                androidScreen = androidScreen13;
                iMikaShell = iMikaShell11;
                agentDisplay = agentDisplay13;
                list = arrayList3;
                list2 = arrayList4;
                objectRef2 = objectRef;
                objectRef.element = actions$own(androidSelfCheck, (ScreenSnapshot) objSnapshot2);
                uiElementFind = find((ScreenSnapshot) objectRef2.element, COUNT);
                if (uiElementFind != null) {
                    numNumber = number(uiElementFind);
                } else {
                    numNumber = null;
                }
                uiElementFind2 = find((ScreenSnapshot) objectRef2.element, BUTTON);
                if (uiElementFind2 != null || numNumber == null) {
                    agentDisplay2 = agentDisplay;
                    z = true;
                    actions$mark(list, list2, "tap", false);
                    objectRef3 = objectRef2;
                } else {
                    String ref = uiElementFind2.getRef();
                    String snapshotId = ((ScreenSnapshot) objectRef2.element).getSnapshotId();
                    anonymousClass2.L$0 = androidScreen;
                    anonymousClass2.L$1 = iMikaShell;
                    anonymousClass2.L$2 = agentDisplay;
                    anonymousClass2.L$3 = list;
                    anonymousClass2.L$4 = list2;
                    anonymousClass2.L$5 = objectRef2;
                    anonymousClass2.L$6 = numNumber;
                    Integer num2 = numNumber;
                    anonymousClass2.L$7 = null;
                    anonymousClass2.label = 2;
                    if (androidScreen.tapRef(ref, snapshotId, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    num = num2;
                    List list29 = list;
                    objectRef4 = objectRef2;
                    iMikaShell2 = iMikaShell;
                    list3 = list29;
                    AgentDisplay agentDisplay14 = agentDisplay;
                    list4 = list2;
                    agentDisplay3 = agentDisplay14;
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(androidScreen, num, null);
                    anonymousClass2.L$0 = androidScreen;
                    anonymousClass2.L$1 = iMikaShell2;
                    anonymousClass2.L$2 = agentDisplay3;
                    anonymousClass2.L$3 = list3;
                    anonymousClass2.L$4 = list4;
                    anonymousClass2.L$5 = objectRef4;
                    anonymousClass2.L$6 = list3;
                    anonymousClass2.L$7 = list4;
                    anonymousClass2.L$8 = "tap";
                    anonymousClass2.label = 3;
                    androidScreen2 = androidScreen;
                    iMikaShell3 = iMikaShell2;
                    agentDisplay4 = agentDisplay3;
                    list5 = list4;
                    z = true;
                    objectRef5 = objectRef4;
                    objSnapshot2 = poll$default(this, 0L, anonymousClass3, anonymousClass2, 1, null);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list6 = list3;
                    list7 = list6;
                    androidScreen3 = androidScreen2;
                    objectRef6 = objectRef5;
                    agentDisplay5 = agentDisplay4;
                    list8 = list5;
                    list9 = list8;
                    actions$mark(list6, list8, str5, ((Boolean) objSnapshot2).booleanValue());
                    objectRef3 = objectRef6;
                    agentDisplay2 = agentDisplay5;
                    androidScreen = androidScreen3;
                    iMikaShell = iMikaShell3;
                    list = list7;
                    list2 = list9;
                }
                anonymousClass2.L$0 = androidScreen;
                anonymousClass2.L$1 = iMikaShell;
                anonymousClass2.L$2 = agentDisplay2;
                anonymousClass2.L$3 = list;
                anonymousClass2.L$4 = list2;
                anonymousClass2.L$5 = objectRef3;
                anonymousClass2.L$6 = objectRef3;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 4;
                objSnapshot = androidScreen.snapshot(anonymousClass2);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen4 = androidScreen;
                iMikaShell4 = iMikaShell;
                agentDisplay6 = agentDisplay2;
                objSnapshot2 = objSnapshot;
                list10 = list;
                androidSelfCheck2 = this;
                list11 = list2;
                objectRef7 = objectRef3;
                objectRef3.element = actions$own(androidSelfCheck2, (ScreenSnapshot) objSnapshot2);
                uiElementFind3 = find((ScreenSnapshot) objectRef7.element, INPUT);
                str = "type ASCII";
                if (uiElementFind3 != null) {
                    ScreenSnapshot screenSnapshot = (ScreenSnapshot) objectRef7.element;
                    anonymousClass2.L$0 = androidScreen4;
                    anonymousClass2.L$1 = iMikaShell4;
                    anonymousClass2.L$2 = agentDisplay6;
                    anonymousClass2.L$3 = list10;
                    anonymousClass2.L$4 = list11;
                    anonymousClass2.L$5 = objectRef7;
                    anonymousClass2.L$6 = list10;
                    anonymousClass2.L$7 = list11;
                    anonymousClass2.L$8 = "type ASCII";
                    anonymousClass2.label = 5;
                    agentDisplay7 = agentDisplay6;
                    androidScreen5 = androidScreen4;
                    objectRef9 = objectRef7;
                    objSnapshot2 = typed(androidScreen4, uiElementFind3, screenSnapshot, ASCII, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list14 = list11;
                    list12 = list14;
                    list15 = list10;
                    androidScreen6 = androidScreen5;
                    objectRef10 = objectRef9;
                    str = "type ASCII";
                    iMikaShell4 = iMikaShell4;
                    list13 = list15;
                    if (((Boolean) objSnapshot2).booleanValue() == z) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    list10 = list15;
                    agentDisplay6 = agentDisplay7;
                    AndroidScreen androidScreen14 = androidScreen6;
                    list11 = list14;
                    objectRef8 = objectRef10;
                    androidScreen4 = androidScreen14;
                } else {
                    Ref.ObjectRef objectRef14 = objectRef7;
                    list12 = list11;
                    list13 = list10;
                    objectRef8 = objectRef14;
                    z2 = false;
                }
                actions$mark(list10, list11, str, z2);
                anonymousClass2.L$0 = androidScreen4;
                anonymousClass2.L$1 = iMikaShell4;
                anonymousClass2.L$2 = agentDisplay6;
                anonymousClass2.L$3 = list13;
                anonymousClass2.L$4 = list12;
                anonymousClass2.L$5 = objectRef8;
                anonymousClass2.L$6 = objectRef8;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 6;
                objSnapshot2 = androidScreen4.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen7 = androidScreen4;
                list16 = list12;
                androidSelfCheck3 = this;
                iMikaShell5 = iMikaShell4;
                objectRef11 = objectRef8;
                agentDisplay8 = agentDisplay6;
                objectRef8.element = actions$own(androidSelfCheck3, (ScreenSnapshot) objSnapshot2);
                uiElementFind4 = find((ScreenSnapshot) objectRef11.element, INPUT);
                if (uiElementFind4 != null) {
                    ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) objectRef11.element;
                    anonymousClass2.L$0 = androidScreen7;
                    anonymousClass2.L$1 = iMikaShell5;
                    anonymousClass2.L$2 = agentDisplay8;
                    anonymousClass2.L$3 = list13;
                    anonymousClass2.L$4 = list16;
                    anonymousClass2.L$5 = objectRef11;
                    anonymousClass2.L$6 = list13;
                    anonymousClass2.L$7 = list16;
                    anonymousClass2.L$8 = "type Chinese";
                    anonymousClass2.label = 7;
                    iMikaShell7 = iMikaShell5;
                    agentDisplay10 = agentDisplay8;
                    objSnapshot2 = typed(androidScreen7, uiElementFind4, screenSnapshot2, CHINESE, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list16 = list16;
                    objectRef12 = objectRef11;
                    list19 = list13;
                    list18 = list19;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell7;
                    agentDisplay9 = agentDisplay10;
                    list17 = list16;
                    if (((Boolean) objSnapshot2).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    list13 = list19;
                } else {
                    IMikaShell iMikaShell12 = iMikaShell5;
                    AgentDisplay agentDisplay15 = agentDisplay8;
                    list17 = list16;
                    objectRef12 = objectRef11;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell12;
                    z3 = false;
                    agentDisplay9 = agentDisplay15;
                    list18 = list13;
                }
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null || listRows.isEmpty()) {
                    i = 10;
                    actions$mark(list18, list17, "scroll", false);
                    list20 = list18;
                    iMikaShell8 = iMikaShell6;
                } else {
                    String ref2 = uiElementFind5.getRef();
                    String snapshotId2 = ((ScreenSnapshot) objectRef13.element).getSnapshotId();
                    anonymousClass2.L$0 = androidScreen9;
                    anonymousClass2.L$1 = iMikaShell6;
                    anonymousClass2.L$2 = agentDisplay9;
                    anonymousClass2.L$3 = list18;
                    anonymousClass2.L$4 = list17;
                    anonymousClass2.L$5 = listRows;
                    continuation2 = null;
                    anonymousClass2.L$6 = null;
                    anonymousClass2.L$7 = null;
                    anonymousClass2.label = 9;
                    if (androidScreen9.scroll(ref2, snapshotId2, true, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    androidScreen10 = androidScreen9;
                    agentDisplay11 = agentDisplay9;
                    list21 = list18;
                    list22 = list17;
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(androidScreen10, listRows, continuation2);
                    anonymousClass2.L$0 = androidScreen10;
                    anonymousClass2.L$1 = iMikaShell6;
                    anonymousClass2.L$2 = agentDisplay11;
                    anonymousClass2.L$3 = list21;
                    anonymousClass2.L$4 = list22;
                    anonymousClass2.L$5 = list21;
                    anonymousClass2.L$6 = list22;
                    anonymousClass2.L$7 = "scroll";
                    anonymousClass2.label = 10;
                    i = 10;
                    androidScreen11 = androidScreen10;
                    objSnapshot2 = poll$default(this, 0L, anonymousClass5, anonymousClass2, 1, null);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list23 = list22;
                    list24 = list23;
                    list25 = list21;
                    list26 = list25;
                    agentDisplay12 = agentDisplay11;
                    iMikaShell9 = iMikaShell6;
                    androidScreen12 = androidScreen11;
                    actions$mark(list25, list23, str3, ((Boolean) objSnapshot2).booleanValue());
                    list20 = list26;
                    androidScreen9 = androidScreen12;
                    list17 = list24;
                    agentDisplay9 = agentDisplay12;
                    iMikaShell8 = iMikaShell9;
                }
                BackPresses backPresses = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$1 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$2 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$3 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses.until(2, 5, androidSelfCheck$actions$gone$1, androidSelfCheck$actions$gone$2, androidSelfCheck$actions$gone$3, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell13 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell13;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list30 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list30, i2));
                it = list30.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList5 = arrayList;
                List list31 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list31, i2));
                it2 = list31.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                return Intrinsics.areEqual(list17, CollectionsKt.listOf(str4)) ? CheckOutcome.INSTANCE.partial(strJoinToString$default, Advice.ActionFailed) : CheckOutcome.INSTANCE.fail(strJoinToString$default, Advice.ActionFailed);
            case 1:
                androidSelfCheck = (AndroidSelfCheck) anonymousClass2.L$7;
                objectRef = (Ref.ObjectRef) anonymousClass2.L$6;
                Ref.ObjectRef objectRef15 = (Ref.ObjectRef) anonymousClass2.L$5;
                List list32 = (List) anonymousClass2.L$4;
                List list33 = (List) anonymousClass2.L$3;
                AgentDisplay agentDisplay16 = (AgentDisplay) anonymousClass2.L$2;
                IMikaShell iMikaShell14 = (IMikaShell) anonymousClass2.L$1;
                AndroidScreen androidScreen15 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                objectRef2 = objectRef15;
                androidScreen = androidScreen15;
                iMikaShell = iMikaShell14;
                agentDisplay = agentDisplay16;
                list = list33;
                list2 = list32;
                objectRef.element = actions$own(androidSelfCheck, (ScreenSnapshot) objSnapshot2);
                uiElementFind = find((ScreenSnapshot) objectRef2.element, COUNT);
                if (uiElementFind != null) {
                    numNumber = number(uiElementFind);
                } else {
                    numNumber = null;
                }
                uiElementFind2 = find((ScreenSnapshot) objectRef2.element, BUTTON);
                if (uiElementFind2 != null) {
                }
                agentDisplay2 = agentDisplay;
                z = true;
                actions$mark(list, list2, "tap", false);
                objectRef3 = objectRef2;
                anonymousClass2.L$0 = androidScreen;
                anonymousClass2.L$1 = iMikaShell;
                anonymousClass2.L$2 = agentDisplay2;
                anonymousClass2.L$3 = list;
                anonymousClass2.L$4 = list2;
                anonymousClass2.L$5 = objectRef3;
                anonymousClass2.L$6 = objectRef3;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 4;
                objSnapshot = androidScreen.snapshot(anonymousClass2);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen4 = androidScreen;
                iMikaShell4 = iMikaShell;
                agentDisplay6 = agentDisplay2;
                objSnapshot2 = objSnapshot;
                list10 = list;
                androidSelfCheck2 = this;
                list11 = list2;
                objectRef7 = objectRef3;
                objectRef3.element = actions$own(androidSelfCheck2, (ScreenSnapshot) objSnapshot2);
                uiElementFind3 = find((ScreenSnapshot) objectRef7.element, INPUT);
                str = "type ASCII";
                if (uiElementFind3 != null) {
                    ScreenSnapshot screenSnapshot3 = (ScreenSnapshot) objectRef7.element;
                    anonymousClass2.L$0 = androidScreen4;
                    anonymousClass2.L$1 = iMikaShell4;
                    anonymousClass2.L$2 = agentDisplay6;
                    anonymousClass2.L$3 = list10;
                    anonymousClass2.L$4 = list11;
                    anonymousClass2.L$5 = objectRef7;
                    anonymousClass2.L$6 = list10;
                    anonymousClass2.L$7 = list11;
                    anonymousClass2.L$8 = "type ASCII";
                    anonymousClass2.label = 5;
                    agentDisplay7 = agentDisplay6;
                    androidScreen5 = androidScreen4;
                    objectRef9 = objectRef7;
                    objSnapshot2 = typed(androidScreen4, uiElementFind3, screenSnapshot3, ASCII, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list14 = list11;
                    list12 = list14;
                    list15 = list10;
                    androidScreen6 = androidScreen5;
                    objectRef10 = objectRef9;
                    str = "type ASCII";
                    iMikaShell4 = iMikaShell4;
                    list13 = list15;
                    if (((Boolean) objSnapshot2).booleanValue() == z) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    list10 = list15;
                    agentDisplay6 = agentDisplay7;
                    AndroidScreen androidScreen16 = androidScreen6;
                    list11 = list14;
                    objectRef8 = objectRef10;
                    androidScreen4 = androidScreen16;
                } else {
                    Ref.ObjectRef objectRef16 = objectRef7;
                    list12 = list11;
                    list13 = list10;
                    objectRef8 = objectRef16;
                    z2 = false;
                }
                actions$mark(list10, list11, str, z2);
                anonymousClass2.L$0 = androidScreen4;
                anonymousClass2.L$1 = iMikaShell4;
                anonymousClass2.L$2 = agentDisplay6;
                anonymousClass2.L$3 = list13;
                anonymousClass2.L$4 = list12;
                anonymousClass2.L$5 = objectRef8;
                anonymousClass2.L$6 = objectRef8;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 6;
                objSnapshot2 = androidScreen4.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen7 = androidScreen4;
                list16 = list12;
                androidSelfCheck3 = this;
                iMikaShell5 = iMikaShell4;
                objectRef11 = objectRef8;
                agentDisplay8 = agentDisplay6;
                objectRef8.element = actions$own(androidSelfCheck3, (ScreenSnapshot) objSnapshot2);
                uiElementFind4 = find((ScreenSnapshot) objectRef11.element, INPUT);
                if (uiElementFind4 != null) {
                    ScreenSnapshot screenSnapshot4 = (ScreenSnapshot) objectRef11.element;
                    anonymousClass2.L$0 = androidScreen7;
                    anonymousClass2.L$1 = iMikaShell5;
                    anonymousClass2.L$2 = agentDisplay8;
                    anonymousClass2.L$3 = list13;
                    anonymousClass2.L$4 = list16;
                    anonymousClass2.L$5 = objectRef11;
                    anonymousClass2.L$6 = list13;
                    anonymousClass2.L$7 = list16;
                    anonymousClass2.L$8 = "type Chinese";
                    anonymousClass2.label = 7;
                    iMikaShell7 = iMikaShell5;
                    agentDisplay10 = agentDisplay8;
                    objSnapshot2 = typed(androidScreen7, uiElementFind4, screenSnapshot4, CHINESE, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list16 = list16;
                    objectRef12 = objectRef11;
                    list19 = list13;
                    list18 = list19;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell7;
                    agentDisplay9 = agentDisplay10;
                    list17 = list16;
                    if (((Boolean) objSnapshot2).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    list13 = list19;
                } else {
                    IMikaShell iMikaShell15 = iMikaShell5;
                    AgentDisplay agentDisplay17 = agentDisplay8;
                    list17 = list16;
                    objectRef12 = objectRef11;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell15;
                    z3 = false;
                    agentDisplay9 = agentDisplay17;
                    list18 = list13;
                }
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses2 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$4 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$5 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$6 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses2.until(2, 5, androidSelfCheck$actions$gone$4, androidSelfCheck$actions$gone$5, androidSelfCheck$actions$gone$6, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell16 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell16;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list34 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list34, i2));
                it = list34.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList6 = arrayList;
                List list35 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list35, i2));
                it2 = list35.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 2:
                num = (Integer) anonymousClass2.L$6;
                Ref.ObjectRef objectRef17 = (Ref.ObjectRef) anonymousClass2.L$5;
                List list36 = (List) anonymousClass2.L$4;
                List list37 = (List) anonymousClass2.L$3;
                agentDisplay3 = (AgentDisplay) anonymousClass2.L$2;
                IMikaShell iMikaShell17 = (IMikaShell) anonymousClass2.L$1;
                AndroidScreen androidScreen17 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                list3 = list37;
                iMikaShell2 = iMikaShell17;
                objectRef4 = objectRef17;
                list4 = list36;
                androidScreen = androidScreen17;
                AnonymousClass2 anonymousClass4 = new AnonymousClass2(androidScreen, num, null);
                anonymousClass2.L$0 = androidScreen;
                anonymousClass2.L$1 = iMikaShell2;
                anonymousClass2.L$2 = agentDisplay3;
                anonymousClass2.L$3 = list3;
                anonymousClass2.L$4 = list4;
                anonymousClass2.L$5 = objectRef4;
                anonymousClass2.L$6 = list3;
                anonymousClass2.L$7 = list4;
                anonymousClass2.L$8 = "tap";
                anonymousClass2.label = 3;
                androidScreen2 = androidScreen;
                iMikaShell3 = iMikaShell2;
                agentDisplay4 = agentDisplay3;
                list5 = list4;
                z = true;
                objectRef5 = objectRef4;
                objSnapshot2 = poll$default(this, 0L, anonymousClass4, anonymousClass2, 1, null);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list6 = list3;
                list7 = list6;
                androidScreen3 = androidScreen2;
                objectRef6 = objectRef5;
                agentDisplay5 = agentDisplay4;
                list8 = list5;
                list9 = list8;
                actions$mark(list6, list8, str5, ((Boolean) objSnapshot2).booleanValue());
                objectRef3 = objectRef6;
                agentDisplay2 = agentDisplay5;
                androidScreen = androidScreen3;
                iMikaShell = iMikaShell3;
                list = list7;
                list2 = list9;
                anonymousClass2.L$0 = androidScreen;
                anonymousClass2.L$1 = iMikaShell;
                anonymousClass2.L$2 = agentDisplay2;
                anonymousClass2.L$3 = list;
                anonymousClass2.L$4 = list2;
                anonymousClass2.L$5 = objectRef3;
                anonymousClass2.L$6 = objectRef3;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 4;
                objSnapshot = androidScreen.snapshot(anonymousClass2);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen4 = androidScreen;
                iMikaShell4 = iMikaShell;
                agentDisplay6 = agentDisplay2;
                objSnapshot2 = objSnapshot;
                list10 = list;
                androidSelfCheck2 = this;
                list11 = list2;
                objectRef7 = objectRef3;
                objectRef3.element = actions$own(androidSelfCheck2, (ScreenSnapshot) objSnapshot2);
                uiElementFind3 = find((ScreenSnapshot) objectRef7.element, INPUT);
                str = "type ASCII";
                if (uiElementFind3 != null) {
                    ScreenSnapshot screenSnapshot5 = (ScreenSnapshot) objectRef7.element;
                    anonymousClass2.L$0 = androidScreen4;
                    anonymousClass2.L$1 = iMikaShell4;
                    anonymousClass2.L$2 = agentDisplay6;
                    anonymousClass2.L$3 = list10;
                    anonymousClass2.L$4 = list11;
                    anonymousClass2.L$5 = objectRef7;
                    anonymousClass2.L$6 = list10;
                    anonymousClass2.L$7 = list11;
                    anonymousClass2.L$8 = "type ASCII";
                    anonymousClass2.label = 5;
                    agentDisplay7 = agentDisplay6;
                    androidScreen5 = androidScreen4;
                    objectRef9 = objectRef7;
                    objSnapshot2 = typed(androidScreen4, uiElementFind3, screenSnapshot5, ASCII, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list14 = list11;
                    list12 = list14;
                    list15 = list10;
                    androidScreen6 = androidScreen5;
                    objectRef10 = objectRef9;
                    str = "type ASCII";
                    iMikaShell4 = iMikaShell4;
                    list13 = list15;
                    if (((Boolean) objSnapshot2).booleanValue() == z) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    list10 = list15;
                    agentDisplay6 = agentDisplay7;
                    AndroidScreen androidScreen18 = androidScreen6;
                    list11 = list14;
                    objectRef8 = objectRef10;
                    androidScreen4 = androidScreen18;
                } else {
                    Ref.ObjectRef objectRef18 = objectRef7;
                    list12 = list11;
                    list13 = list10;
                    objectRef8 = objectRef18;
                    z2 = false;
                }
                actions$mark(list10, list11, str, z2);
                anonymousClass2.L$0 = androidScreen4;
                anonymousClass2.L$1 = iMikaShell4;
                anonymousClass2.L$2 = agentDisplay6;
                anonymousClass2.L$3 = list13;
                anonymousClass2.L$4 = list12;
                anonymousClass2.L$5 = objectRef8;
                anonymousClass2.L$6 = objectRef8;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 6;
                objSnapshot2 = androidScreen4.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen7 = androidScreen4;
                list16 = list12;
                androidSelfCheck3 = this;
                iMikaShell5 = iMikaShell4;
                objectRef11 = objectRef8;
                agentDisplay8 = agentDisplay6;
                objectRef8.element = actions$own(androidSelfCheck3, (ScreenSnapshot) objSnapshot2);
                uiElementFind4 = find((ScreenSnapshot) objectRef11.element, INPUT);
                if (uiElementFind4 != null) {
                    ScreenSnapshot screenSnapshot6 = (ScreenSnapshot) objectRef11.element;
                    anonymousClass2.L$0 = androidScreen7;
                    anonymousClass2.L$1 = iMikaShell5;
                    anonymousClass2.L$2 = agentDisplay8;
                    anonymousClass2.L$3 = list13;
                    anonymousClass2.L$4 = list16;
                    anonymousClass2.L$5 = objectRef11;
                    anonymousClass2.L$6 = list13;
                    anonymousClass2.L$7 = list16;
                    anonymousClass2.L$8 = "type Chinese";
                    anonymousClass2.label = 7;
                    iMikaShell7 = iMikaShell5;
                    agentDisplay10 = agentDisplay8;
                    objSnapshot2 = typed(androidScreen7, uiElementFind4, screenSnapshot6, CHINESE, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list16 = list16;
                    objectRef12 = objectRef11;
                    list19 = list13;
                    list18 = list19;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell7;
                    agentDisplay9 = agentDisplay10;
                    list17 = list16;
                    if (((Boolean) objSnapshot2).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    list13 = list19;
                } else {
                    IMikaShell iMikaShell18 = iMikaShell5;
                    AgentDisplay agentDisplay18 = agentDisplay8;
                    list17 = list16;
                    objectRef12 = objectRef11;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell18;
                    z3 = false;
                    agentDisplay9 = agentDisplay18;
                    list18 = list13;
                }
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses3 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$7 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$8 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$9 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses3.until(2, 5, androidSelfCheck$actions$gone$7, androidSelfCheck$actions$gone$8, androidSelfCheck$actions$gone$9, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell19 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell19;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list38 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list38, i2));
                it = list38.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList7 = arrayList;
                List list39 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list39, i2));
                it2 = list39.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList7, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 3:
                str5 = (String) anonymousClass2.L$8;
                list8 = (List) anonymousClass2.L$7;
                list6 = (List) anonymousClass2.L$6;
                objectRef6 = (Ref.ObjectRef) anonymousClass2.L$5;
                list9 = (List) anonymousClass2.L$4;
                list7 = (List) anonymousClass2.L$3;
                agentDisplay5 = (AgentDisplay) anonymousClass2.L$2;
                IMikaShell iMikaShell20 = (IMikaShell) anonymousClass2.L$1;
                androidScreen3 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                iMikaShell3 = iMikaShell20;
                z = true;
                actions$mark(list6, list8, str5, ((Boolean) objSnapshot2).booleanValue());
                objectRef3 = objectRef6;
                agentDisplay2 = agentDisplay5;
                androidScreen = androidScreen3;
                iMikaShell = iMikaShell3;
                list = list7;
                list2 = list9;
                anonymousClass2.L$0 = androidScreen;
                anonymousClass2.L$1 = iMikaShell;
                anonymousClass2.L$2 = agentDisplay2;
                anonymousClass2.L$3 = list;
                anonymousClass2.L$4 = list2;
                anonymousClass2.L$5 = objectRef3;
                anonymousClass2.L$6 = objectRef3;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 4;
                objSnapshot = androidScreen.snapshot(anonymousClass2);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen4 = androidScreen;
                iMikaShell4 = iMikaShell;
                agentDisplay6 = agentDisplay2;
                objSnapshot2 = objSnapshot;
                list10 = list;
                androidSelfCheck2 = this;
                list11 = list2;
                objectRef7 = objectRef3;
                objectRef3.element = actions$own(androidSelfCheck2, (ScreenSnapshot) objSnapshot2);
                uiElementFind3 = find((ScreenSnapshot) objectRef7.element, INPUT);
                str = "type ASCII";
                if (uiElementFind3 != null) {
                    ScreenSnapshot screenSnapshot7 = (ScreenSnapshot) objectRef7.element;
                    anonymousClass2.L$0 = androidScreen4;
                    anonymousClass2.L$1 = iMikaShell4;
                    anonymousClass2.L$2 = agentDisplay6;
                    anonymousClass2.L$3 = list10;
                    anonymousClass2.L$4 = list11;
                    anonymousClass2.L$5 = objectRef7;
                    anonymousClass2.L$6 = list10;
                    anonymousClass2.L$7 = list11;
                    anonymousClass2.L$8 = "type ASCII";
                    anonymousClass2.label = 5;
                    agentDisplay7 = agentDisplay6;
                    androidScreen5 = androidScreen4;
                    objectRef9 = objectRef7;
                    objSnapshot2 = typed(androidScreen4, uiElementFind3, screenSnapshot7, ASCII, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list14 = list11;
                    list12 = list14;
                    list15 = list10;
                    androidScreen6 = androidScreen5;
                    objectRef10 = objectRef9;
                    str = "type ASCII";
                    iMikaShell4 = iMikaShell4;
                    list13 = list15;
                    if (((Boolean) objSnapshot2).booleanValue() == z) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    list10 = list15;
                    agentDisplay6 = agentDisplay7;
                    AndroidScreen androidScreen19 = androidScreen6;
                    list11 = list14;
                    objectRef8 = objectRef10;
                    androidScreen4 = androidScreen19;
                } else {
                    Ref.ObjectRef objectRef19 = objectRef7;
                    list12 = list11;
                    list13 = list10;
                    objectRef8 = objectRef19;
                    z2 = false;
                }
                actions$mark(list10, list11, str, z2);
                anonymousClass2.L$0 = androidScreen4;
                anonymousClass2.L$1 = iMikaShell4;
                anonymousClass2.L$2 = agentDisplay6;
                anonymousClass2.L$3 = list13;
                anonymousClass2.L$4 = list12;
                anonymousClass2.L$5 = objectRef8;
                anonymousClass2.L$6 = objectRef8;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 6;
                objSnapshot2 = androidScreen4.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen7 = androidScreen4;
                list16 = list12;
                androidSelfCheck3 = this;
                iMikaShell5 = iMikaShell4;
                objectRef11 = objectRef8;
                agentDisplay8 = agentDisplay6;
                objectRef8.element = actions$own(androidSelfCheck3, (ScreenSnapshot) objSnapshot2);
                uiElementFind4 = find((ScreenSnapshot) objectRef11.element, INPUT);
                if (uiElementFind4 != null) {
                    ScreenSnapshot screenSnapshot8 = (ScreenSnapshot) objectRef11.element;
                    anonymousClass2.L$0 = androidScreen7;
                    anonymousClass2.L$1 = iMikaShell5;
                    anonymousClass2.L$2 = agentDisplay8;
                    anonymousClass2.L$3 = list13;
                    anonymousClass2.L$4 = list16;
                    anonymousClass2.L$5 = objectRef11;
                    anonymousClass2.L$6 = list13;
                    anonymousClass2.L$7 = list16;
                    anonymousClass2.L$8 = "type Chinese";
                    anonymousClass2.label = 7;
                    iMikaShell7 = iMikaShell5;
                    agentDisplay10 = agentDisplay8;
                    objSnapshot2 = typed(androidScreen7, uiElementFind4, screenSnapshot8, CHINESE, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list16 = list16;
                    objectRef12 = objectRef11;
                    list19 = list13;
                    list18 = list19;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell7;
                    agentDisplay9 = agentDisplay10;
                    list17 = list16;
                    if (((Boolean) objSnapshot2).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    list13 = list19;
                } else {
                    IMikaShell iMikaShell110 = iMikaShell5;
                    AgentDisplay agentDisplay19 = agentDisplay8;
                    list17 = list16;
                    objectRef12 = objectRef11;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell110;
                    z3 = false;
                    agentDisplay9 = agentDisplay19;
                    list18 = list13;
                }
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses4 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$10 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$11 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$12 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses4.until(2, 5, androidSelfCheck$actions$gone$10, androidSelfCheck$actions$gone$11, androidSelfCheck$actions$gone$12, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell111 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell111;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list310 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list310, i2));
                it = list310.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList8 = arrayList;
                List list311 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list311, i2));
                it2 = list311.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList8, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 4:
                androidSelfCheck2 = (AndroidSelfCheck) anonymousClass2.L$7;
                objectRef3 = (Ref.ObjectRef) anonymousClass2.L$6;
                Ref.ObjectRef objectRef20 = (Ref.ObjectRef) anonymousClass2.L$5;
                List list40 = (List) anonymousClass2.L$4;
                List list41 = (List) anonymousClass2.L$3;
                AgentDisplay agentDisplay20 = (AgentDisplay) anonymousClass2.L$2;
                iMikaShell4 = (IMikaShell) anonymousClass2.L$1;
                AndroidScreen androidScreen20 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                list10 = list41;
                objectRef7 = objectRef20;
                agentDisplay6 = agentDisplay20;
                list11 = list40;
                androidScreen4 = androidScreen20;
                z = true;
                objectRef3.element = actions$own(androidSelfCheck2, (ScreenSnapshot) objSnapshot2);
                uiElementFind3 = find((ScreenSnapshot) objectRef7.element, INPUT);
                str = "type ASCII";
                if (uiElementFind3 != null) {
                    ScreenSnapshot screenSnapshot9 = (ScreenSnapshot) objectRef7.element;
                    anonymousClass2.L$0 = androidScreen4;
                    anonymousClass2.L$1 = iMikaShell4;
                    anonymousClass2.L$2 = agentDisplay6;
                    anonymousClass2.L$3 = list10;
                    anonymousClass2.L$4 = list11;
                    anonymousClass2.L$5 = objectRef7;
                    anonymousClass2.L$6 = list10;
                    anonymousClass2.L$7 = list11;
                    anonymousClass2.L$8 = "type ASCII";
                    anonymousClass2.label = 5;
                    agentDisplay7 = agentDisplay6;
                    androidScreen5 = androidScreen4;
                    objectRef9 = objectRef7;
                    objSnapshot2 = typed(androidScreen4, uiElementFind3, screenSnapshot9, ASCII, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list14 = list11;
                    list12 = list14;
                    list15 = list10;
                    androidScreen6 = androidScreen5;
                    objectRef10 = objectRef9;
                    str = "type ASCII";
                    iMikaShell4 = iMikaShell4;
                    list13 = list15;
                    if (((Boolean) objSnapshot2).booleanValue() == z) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    list10 = list15;
                    agentDisplay6 = agentDisplay7;
                    AndroidScreen androidScreen110 = androidScreen6;
                    list11 = list14;
                    objectRef8 = objectRef10;
                    androidScreen4 = androidScreen110;
                } else {
                    Ref.ObjectRef objectRef110 = objectRef7;
                    list12 = list11;
                    list13 = list10;
                    objectRef8 = objectRef110;
                    z2 = false;
                }
                actions$mark(list10, list11, str, z2);
                anonymousClass2.L$0 = androidScreen4;
                anonymousClass2.L$1 = iMikaShell4;
                anonymousClass2.L$2 = agentDisplay6;
                anonymousClass2.L$3 = list13;
                anonymousClass2.L$4 = list12;
                anonymousClass2.L$5 = objectRef8;
                anonymousClass2.L$6 = objectRef8;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 6;
                objSnapshot2 = androidScreen4.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen7 = androidScreen4;
                list16 = list12;
                androidSelfCheck3 = this;
                iMikaShell5 = iMikaShell4;
                objectRef11 = objectRef8;
                agentDisplay8 = agentDisplay6;
                objectRef8.element = actions$own(androidSelfCheck3, (ScreenSnapshot) objSnapshot2);
                uiElementFind4 = find((ScreenSnapshot) objectRef11.element, INPUT);
                if (uiElementFind4 != null) {
                    ScreenSnapshot screenSnapshot10 = (ScreenSnapshot) objectRef11.element;
                    anonymousClass2.L$0 = androidScreen7;
                    anonymousClass2.L$1 = iMikaShell5;
                    anonymousClass2.L$2 = agentDisplay8;
                    anonymousClass2.L$3 = list13;
                    anonymousClass2.L$4 = list16;
                    anonymousClass2.L$5 = objectRef11;
                    anonymousClass2.L$6 = list13;
                    anonymousClass2.L$7 = list16;
                    anonymousClass2.L$8 = "type Chinese";
                    anonymousClass2.label = 7;
                    iMikaShell7 = iMikaShell5;
                    agentDisplay10 = agentDisplay8;
                    objSnapshot2 = typed(androidScreen7, uiElementFind4, screenSnapshot10, CHINESE, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list16 = list16;
                    objectRef12 = objectRef11;
                    list19 = list13;
                    list18 = list19;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell7;
                    agentDisplay9 = agentDisplay10;
                    list17 = list16;
                    if (((Boolean) objSnapshot2).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    list13 = list19;
                } else {
                    IMikaShell iMikaShell112 = iMikaShell5;
                    AgentDisplay agentDisplay110 = agentDisplay8;
                    list17 = list16;
                    objectRef12 = objectRef11;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell112;
                    z3 = false;
                    agentDisplay9 = agentDisplay110;
                    list18 = list13;
                }
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses5 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$13 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$14 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$15 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses5.until(2, 5, androidSelfCheck$actions$gone$13, androidSelfCheck$actions$gone$14, androidSelfCheck$actions$gone$15, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell113 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell113;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list312 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list312, i2));
                it = list312.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList9 = arrayList;
                List list313 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list313, i2));
                it2 = list313.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList9, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 5:
                str = (String) anonymousClass2.L$8;
                list14 = (List) anonymousClass2.L$7;
                list15 = (List) anonymousClass2.L$6;
                objectRef10 = (Ref.ObjectRef) anonymousClass2.L$5;
                list12 = (List) anonymousClass2.L$4;
                list13 = (List) anonymousClass2.L$3;
                AgentDisplay agentDisplay21 = (AgentDisplay) anonymousClass2.L$2;
                iMikaShell4 = (IMikaShell) anonymousClass2.L$1;
                androidScreen6 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                agentDisplay7 = agentDisplay21;
                z = true;
                if (((Boolean) objSnapshot2).booleanValue() == z) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                list10 = list15;
                agentDisplay6 = agentDisplay7;
                AndroidScreen androidScreen111 = androidScreen6;
                list11 = list14;
                objectRef8 = objectRef10;
                androidScreen4 = androidScreen111;
                actions$mark(list10, list11, str, z2);
                anonymousClass2.L$0 = androidScreen4;
                anonymousClass2.L$1 = iMikaShell4;
                anonymousClass2.L$2 = agentDisplay6;
                anonymousClass2.L$3 = list13;
                anonymousClass2.L$4 = list12;
                anonymousClass2.L$5 = objectRef8;
                anonymousClass2.L$6 = objectRef8;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 6;
                objSnapshot2 = androidScreen4.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen7 = androidScreen4;
                list16 = list12;
                androidSelfCheck3 = this;
                iMikaShell5 = iMikaShell4;
                objectRef11 = objectRef8;
                agentDisplay8 = agentDisplay6;
                objectRef8.element = actions$own(androidSelfCheck3, (ScreenSnapshot) objSnapshot2);
                uiElementFind4 = find((ScreenSnapshot) objectRef11.element, INPUT);
                if (uiElementFind4 != null) {
                    ScreenSnapshot screenSnapshot11 = (ScreenSnapshot) objectRef11.element;
                    anonymousClass2.L$0 = androidScreen7;
                    anonymousClass2.L$1 = iMikaShell5;
                    anonymousClass2.L$2 = agentDisplay8;
                    anonymousClass2.L$3 = list13;
                    anonymousClass2.L$4 = list16;
                    anonymousClass2.L$5 = objectRef11;
                    anonymousClass2.L$6 = list13;
                    anonymousClass2.L$7 = list16;
                    anonymousClass2.L$8 = "type Chinese";
                    anonymousClass2.label = 7;
                    iMikaShell7 = iMikaShell5;
                    agentDisplay10 = agentDisplay8;
                    objSnapshot2 = typed(androidScreen7, uiElementFind4, screenSnapshot11, CHINESE, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list16 = list16;
                    objectRef12 = objectRef11;
                    list19 = list13;
                    list18 = list19;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell7;
                    agentDisplay9 = agentDisplay10;
                    list17 = list16;
                    if (((Boolean) objSnapshot2).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    list13 = list19;
                } else {
                    IMikaShell iMikaShell114 = iMikaShell5;
                    AgentDisplay agentDisplay111 = agentDisplay8;
                    list17 = list16;
                    objectRef12 = objectRef11;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell114;
                    z3 = false;
                    agentDisplay9 = agentDisplay111;
                    list18 = list13;
                }
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses6 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$16 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$17 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$18 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses6.until(2, 5, androidSelfCheck$actions$gone$16, androidSelfCheck$actions$gone$17, androidSelfCheck$actions$gone$18, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell115 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell115;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list314 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list314, i2));
                it = list314.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList10 = arrayList;
                List list315 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list315, i2));
                it2 = list315.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList10, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 6:
                androidSelfCheck3 = (AndroidSelfCheck) anonymousClass2.L$7;
                objectRef8 = (Ref.ObjectRef) anonymousClass2.L$6;
                Ref.ObjectRef objectRef21 = (Ref.ObjectRef) anonymousClass2.L$5;
                List list42 = (List) anonymousClass2.L$4;
                List list43 = (List) anonymousClass2.L$3;
                AgentDisplay agentDisplay22 = (AgentDisplay) anonymousClass2.L$2;
                IMikaShell iMikaShell21 = (IMikaShell) anonymousClass2.L$1;
                androidScreen7 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                list16 = list42;
                iMikaShell5 = iMikaShell21;
                list13 = list43;
                agentDisplay8 = agentDisplay22;
                objectRef11 = objectRef21;
                objectRef8.element = actions$own(androidSelfCheck3, (ScreenSnapshot) objSnapshot2);
                uiElementFind4 = find((ScreenSnapshot) objectRef11.element, INPUT);
                if (uiElementFind4 != null) {
                    ScreenSnapshot screenSnapshot12 = (ScreenSnapshot) objectRef11.element;
                    anonymousClass2.L$0 = androidScreen7;
                    anonymousClass2.L$1 = iMikaShell5;
                    anonymousClass2.L$2 = agentDisplay8;
                    anonymousClass2.L$3 = list13;
                    anonymousClass2.L$4 = list16;
                    anonymousClass2.L$5 = objectRef11;
                    anonymousClass2.L$6 = list13;
                    anonymousClass2.L$7 = list16;
                    anonymousClass2.L$8 = "type Chinese";
                    anonymousClass2.label = 7;
                    iMikaShell7 = iMikaShell5;
                    agentDisplay10 = agentDisplay8;
                    objSnapshot2 = typed(androidScreen7, uiElementFind4, screenSnapshot12, CHINESE, anonymousClass2);
                    if (objSnapshot2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list16 = list16;
                    objectRef12 = objectRef11;
                    list19 = list13;
                    list18 = list19;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell7;
                    agentDisplay9 = agentDisplay10;
                    list17 = list16;
                    if (((Boolean) objSnapshot2).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    list13 = list19;
                } else {
                    IMikaShell iMikaShell116 = iMikaShell5;
                    AgentDisplay agentDisplay112 = agentDisplay8;
                    list17 = list16;
                    objectRef12 = objectRef11;
                    androidScreen8 = androidScreen7;
                    str2 = "type Chinese";
                    iMikaShell6 = iMikaShell116;
                    z3 = false;
                    agentDisplay9 = agentDisplay112;
                    list18 = list13;
                }
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses7 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$19 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$110 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$111 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses7.until(2, 5, androidSelfCheck$actions$gone$19, androidSelfCheck$actions$gone$110, androidSelfCheck$actions$gone$111, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell117 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell117;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list316 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list316, i2));
                it = list316.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList11 = arrayList;
                List list317 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list317, i2));
                it2 = list317.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList11, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 7:
                str2 = (String) anonymousClass2.L$8;
                list16 = (List) anonymousClass2.L$7;
                list19 = (List) anonymousClass2.L$6;
                objectRef12 = (Ref.ObjectRef) anonymousClass2.L$5;
                list17 = (List) anonymousClass2.L$4;
                list18 = (List) anonymousClass2.L$3;
                agentDisplay9 = (AgentDisplay) anonymousClass2.L$2;
                iMikaShell6 = (IMikaShell) anonymousClass2.L$1;
                androidScreen8 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                if (((Boolean) objSnapshot2).booleanValue()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                list13 = list19;
                actions$mark(list13, list16, str2, z3);
                anonymousClass2.L$0 = androidScreen8;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay9;
                anonymousClass2.L$3 = list18;
                anonymousClass2.L$4 = list17;
                anonymousClass2.L$5 = objectRef12;
                anonymousClass2.L$6 = objectRef12;
                anonymousClass2.L$7 = this;
                anonymousClass2.L$8 = null;
                anonymousClass2.label = 8;
                objSnapshot2 = androidScreen8.snapshot(anonymousClass2);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef13 = objectRef12;
                androidScreen9 = androidScreen8;
                androidSelfCheck4 = this;
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses8 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$112 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$113 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$114 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses8.until(2, 5, androidSelfCheck$actions$gone$112, androidSelfCheck$actions$gone$113, androidSelfCheck$actions$gone$114, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell118 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell118;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list318 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list318, i2));
                it = list318.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList12 = arrayList;
                List list319 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list319, i2));
                it2 = list319.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList12, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 8:
                androidSelfCheck4 = (AndroidSelfCheck) anonymousClass2.L$7;
                objectRef12 = (Ref.ObjectRef) anonymousClass2.L$6;
                objectRef13 = (Ref.ObjectRef) anonymousClass2.L$5;
                list17 = (List) anonymousClass2.L$4;
                list18 = (List) anonymousClass2.L$3;
                agentDisplay9 = (AgentDisplay) anonymousClass2.L$2;
                iMikaShell6 = (IMikaShell) anonymousClass2.L$1;
                androidScreen9 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                objectRef12.element = actions$own(androidSelfCheck4, (ScreenSnapshot) objSnapshot2);
                listRows = rows((ScreenSnapshot) objectRef13.element);
                uiElementFind5 = find((ScreenSnapshot) objectRef13.element, LIST);
                if (uiElementFind5 != null) {
                }
                i = 10;
                actions$mark(list18, list17, "scroll", false);
                list20 = list18;
                iMikaShell8 = iMikaShell6;
                BackPresses backPresses9 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$115 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$116 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$117 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses9.until(2, 5, androidSelfCheck$actions$gone$115, androidSelfCheck$actions$gone$116, androidSelfCheck$actions$gone$117, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell119 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell119;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list3110 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3110, i2));
                it = list3110.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList13 = arrayList;
                List list3111 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3111, i2));
                it2 = list3111.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList13, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
                break;
            case 9:
                listRows = (List) anonymousClass2.L$5;
                List list44 = (List) anonymousClass2.L$4;
                List list45 = (List) anonymousClass2.L$3;
                AgentDisplay agentDisplay23 = (AgentDisplay) anonymousClass2.L$2;
                IMikaShell iMikaShell22 = (IMikaShell) anonymousClass2.L$1;
                AndroidScreen androidScreen21 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                list21 = list45;
                agentDisplay11 = agentDisplay23;
                iMikaShell6 = iMikaShell22;
                androidScreen10 = androidScreen21;
                continuation2 = null;
                list22 = list44;
                AnonymousClass5 anonymousClass6 = new AnonymousClass5(androidScreen10, listRows, continuation2);
                anonymousClass2.L$0 = androidScreen10;
                anonymousClass2.L$1 = iMikaShell6;
                anonymousClass2.L$2 = agentDisplay11;
                anonymousClass2.L$3 = list21;
                anonymousClass2.L$4 = list22;
                anonymousClass2.L$5 = list21;
                anonymousClass2.L$6 = list22;
                anonymousClass2.L$7 = "scroll";
                anonymousClass2.label = 10;
                i = 10;
                androidScreen11 = androidScreen10;
                objSnapshot2 = poll$default(this, 0L, anonymousClass6, anonymousClass2, 1, null);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list23 = list22;
                list24 = list23;
                list25 = list21;
                list26 = list25;
                agentDisplay12 = agentDisplay11;
                iMikaShell9 = iMikaShell6;
                androidScreen12 = androidScreen11;
                actions$mark(list25, list23, str3, ((Boolean) objSnapshot2).booleanValue());
                list20 = list26;
                androidScreen9 = androidScreen12;
                list17 = list24;
                agentDisplay9 = agentDisplay12;
                iMikaShell8 = iMikaShell9;
                BackPresses backPresses10 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$118 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$119 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$1110 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses10.until(2, 5, androidSelfCheck$actions$gone$118, androidSelfCheck$actions$gone$119, androidSelfCheck$actions$gone$1110, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell1110 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell1110;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list3112 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3112, i2));
                it = list3112.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList14 = arrayList;
                List list3113 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3113, i2));
                it2 = list3113.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList14, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
            case 10:
                str3 = (String) anonymousClass2.L$7;
                list23 = (List) anonymousClass2.L$6;
                list25 = (List) anonymousClass2.L$5;
                list24 = (List) anonymousClass2.L$4;
                list26 = (List) anonymousClass2.L$3;
                agentDisplay12 = (AgentDisplay) anonymousClass2.L$2;
                iMikaShell9 = (IMikaShell) anonymousClass2.L$1;
                androidScreen12 = (AndroidScreen) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                i = 10;
                actions$mark(list25, list23, str3, ((Boolean) objSnapshot2).booleanValue());
                list20 = list26;
                androidScreen9 = androidScreen12;
                list17 = list24;
                agentDisplay9 = agentDisplay12;
                iMikaShell8 = iMikaShell9;
                BackPresses backPresses11 = BackPresses.INSTANCE;
                obj = null;
                AndroidSelfCheck$actions$gone$1 androidSelfCheck$actions$gone$1111 = new AndroidSelfCheck$actions$gone$1(androidScreen9, null);
                AndroidSelfCheck$actions$gone$2 androidSelfCheck$actions$gone$1112 = new AndroidSelfCheck$actions$gone$2(androidScreen9, null);
                AndroidSelfCheck$actions$gone$3 androidSelfCheck$actions$gone$1113 = new AndroidSelfCheck$actions$gone$3(this, iMikaShell8, agentDisplay9, null);
                anonymousClass2.L$0 = iMikaShell8;
                anonymousClass2.L$1 = list20;
                anonymousClass2.L$2 = list17;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.L$7 = null;
                anonymousClass2.label = 11;
                i2 = i;
                obj2 = coroutine_suspended;
                objUntil = backPresses11.until(2, 5, androidSelfCheck$actions$gone$1111, androidSelfCheck$actions$gone$1112, androidSelfCheck$actions$gone$1113, anonymousClass2);
                if (objUntil == obj2) {
                    return obj2;
                }
                IMikaShell iMikaShell1111 = iMikaShell8;
                list27 = list20;
                objSnapshot2 = objUntil;
                iMikaShell10 = iMikaShell1111;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list3114 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3114, i2));
                it = list3114.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList15 = arrayList;
                List list3115 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3115, i2));
                it2 = list3115.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList15, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
            case 11:
                List list46 = (List) anonymousClass2.L$2;
                List list47 = (List) anonymousClass2.L$1;
                IMikaShell iMikaShell23 = (IMikaShell) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                list17 = list46;
                iMikaShell10 = iMikaShell23;
                obj2 = coroutine_suspended;
                i2 = 10;
                list27 = list47;
                obj = null;
                actions$mark(list27, list17, "back", ((Boolean) objSnapshot2).booleanValue());
                anonymousClass2.L$0 = list27;
                anonymousClass2.L$1 = list17;
                anonymousClass2.L$2 = obj;
                anonymousClass2.label = 12;
                if (sampleMain(iMikaShell10, "actions", anonymousClass2) == obj2) {
                    return obj2;
                }
                list28 = list27;
                List list3116 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3116, i2));
                it = list3116.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList16 = arrayList;
                List list3117 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3117, i2));
                it2 = list3117.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList16, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
            case 12:
                List list48 = (List) anonymousClass2.L$1;
                list28 = (List) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                list17 = list48;
                str4 = "type Chinese";
                i2 = 10;
                List list3118 = list28;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3118, i2));
                it = list3118.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + " ok");
                }
                ArrayList arrayList17 = arrayList;
                List list3119 = list17;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3119, i2));
                it2 = list3119.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((String) it2.next()) + " failed");
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) arrayList17, (Iterable) arrayList2), ", ", null, null, 0, null, null, 62, null);
                if (list17.isEmpty()) {
                    return CheckOutcome.INSTANCE.pass(strJoinToString$default);
                }
                if (Intrinsics.areEqual(list17, CollectionsKt.listOf(str4))) {
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private static final void actions$mark(List<String> list, List<String> list2, String str, boolean z) {
        if (z) {
            list.add(str);
        } else {
            list2.add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScreenSnapshot actions$own(AndroidSelfCheck androidSelfCheck, ScreenSnapshot screenSnapshot) {
        ScreenSnapshot screenSnapshotOwnContent = androidSelfCheck.ownContent(screenSnapshot);
        return screenSnapshotOwnContent == null ? screenSnapshot.copy((7161 & 1) != 0 ? screenSnapshot.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot.packageName : null, (7161 & 4) != 0 ? screenSnapshot.elements : CollectionsKt.emptyList(), (7161 & 8) != 0 ? screenSnapshot.width : 0, (7161 & 16) != 0 ? screenSnapshot.height : 0, (7161 & 32) != 0 ? screenSnapshot.changedDuringRead : false, (7161 & 64) != 0 ? screenSnapshot.protected : false, (7161 & 128) != 0 ? screenSnapshot.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot.web : null, (7161 & 512) != 0 ? screenSnapshot.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot.windows : CollectionsKt.emptyList(), (7161 & 2048) != 0 ? screenSnapshot.opened : null, (7161 & 4096) != 0 ? screenSnapshot.captureError : null) : screenSnapshotOwnContent;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$2", f = "AndroidSelfCheck.kt", i = {}, l = {501}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ Integer $before;
        final /* synthetic */ AndroidScreen $s;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AndroidScreen androidScreen, Integer num, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$s = androidScreen;
            this.$before = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidSelfCheck.this.new AnonymousClass2(this.$s, this.$before, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x005f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidSelfCheck androidSelfCheck;
            AndroidSelfCheck androidSelfCheck2;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidSelfCheck androidSelfCheck3 = AndroidSelfCheck.this;
                this.L$0 = androidSelfCheck3;
                this.L$1 = androidSelfCheck3;
                this.label = 1;
                Object objPeek = this.$s.peek(this);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidSelfCheck = androidSelfCheck3;
                obj = objPeek;
                androidSelfCheck2 = androidSelfCheck;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                androidSelfCheck = (AndroidSelfCheck) this.L$1;
                androidSelfCheck2 = (AndroidSelfCheck) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            UiElement uiElementFind = androidSelfCheck2.find(AndroidSelfCheck.actions$own(androidSelfCheck, (ScreenSnapshot) obj), AndroidSelfCheck.COUNT);
            if (uiElementFind != null) {
                Integer numNumber = AndroidSelfCheck.this.number(uiElementFind);
                z = numNumber != null && numNumber.intValue() == this.$before.intValue() + 1;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$5, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$actions$5", f = "AndroidSelfCheck.kt", i = {}, l = {516}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ List<String> $rowsBefore;
        final /* synthetic */ AndroidScreen $s;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(AndroidScreen androidScreen, List<String> list, Continuation<? super AnonymousClass5> continuation) {
            super(1, continuation);
            this.$s = androidScreen;
            this.$rowsBefore = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidSelfCheck.this.new AnonymousClass5(this.$s, this.$rowsBefore, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass5) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidSelfCheck androidSelfCheck;
            AndroidSelfCheck androidSelfCheck2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidSelfCheck androidSelfCheck3 = AndroidSelfCheck.this;
                this.L$0 = androidSelfCheck3;
                this.L$1 = androidSelfCheck3;
                this.label = 1;
                Object objPeek = this.$s.peek(this);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidSelfCheck = androidSelfCheck3;
                obj = objPeek;
                androidSelfCheck2 = androidSelfCheck;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                androidSelfCheck = (AndroidSelfCheck) this.L$1;
                androidSelfCheck2 = (AndroidSelfCheck) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List listRows = androidSelfCheck2.rows(AndroidSelfCheck.actions$own(androidSelfCheck, (ScreenSnapshot) obj));
            return Boxing.boxBoolean((listRows.isEmpty() || Intrinsics.areEqual(CollectionsKt.first(listRows), CollectionsKt.first((List) this.$rowsBefore))) ? false : true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object typed(AndroidScreen androidScreen, UiElement uiElement, ScreenSnapshot screenSnapshot, String str, Continuation<? super Boolean> continuation) {
        C16241 c16241;
        AndroidScreen androidScreen2;
        String str2;
        AndroidSelfCheck androidSelfCheck;
        ScreenSnapshot screenSnapshotOwnContent;
        UiElement uiElementFind;
        String ref;
        String snapshotId;
        String str3;
        AndroidScreen androidScreen3;
        if (continuation instanceof C16241) {
            c16241 = (C16241) continuation;
            if ((c16241.label & Integer.MIN_VALUE) != 0) {
                c16241.label -= Integer.MIN_VALUE;
            } else {
                c16241 = new C16241(continuation);
            }
        } else {
            c16241 = new C16241(continuation);
        }
        C16241 c16242 = c16241;
        Object objSnapshot = c16242.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16242.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) c16242.L$1;
                androidScreen = (AndroidScreen) c16242.L$0;
                ResultKt.throwOnFailure(objSnapshot);
            } else {
                if (i == 2) {
                    androidSelfCheck = (AndroidSelfCheck) c16242.L$2;
                    str2 = (String) c16242.L$1;
                    androidScreen2 = (AndroidScreen) c16242.L$0;
                    ResultKt.throwOnFailure(objSnapshot);
                    screenSnapshotOwnContent = androidSelfCheck.ownContent((ScreenSnapshot) objSnapshot);
                    if (screenSnapshotOwnContent == null && (uiElementFind = find(screenSnapshotOwnContent, INPUT)) != null) {
                        ref = uiElementFind.getRef();
                        snapshotId = screenSnapshotOwnContent.getSnapshotId();
                        c16242.L$0 = androidScreen2;
                        c16242.L$1 = str2;
                        c16242.L$2 = null;
                        c16242.label = 3;
                        if (androidScreen2.typeText(ref, snapshotId, str2, c16242) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                        androidScreen3 = androidScreen2;
                        C16252 c16252 = new C16252(androidScreen3, str3, null);
                        c16242.L$0 = null;
                        c16242.L$1 = null;
                        c16242.label = 4;
                        objSnapshot = poll$default(this, 0L, c16252, c16242, 1, null);
                        if (objSnapshot == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Boxing.boxBoolean(false);
                }
                if (i == 3) {
                    str3 = (String) c16242.L$1;
                    androidScreen3 = (AndroidScreen) c16242.L$0;
                    ResultKt.throwOnFailure(objSnapshot);
                    C16252 c16253 = new C16252(androidScreen3, str3, null);
                    c16242.L$0 = null;
                    c16242.L$1 = null;
                    c16242.label = 4;
                    objSnapshot = poll$default(this, 0L, c16253, c16242, 1, null);
                    if (objSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objSnapshot);
                }
            }
            return objSnapshot;
        }
        ResultKt.throwOnFailure(objSnapshot);
        String ref2 = uiElement.getRef();
        String snapshotId2 = screenSnapshot.getSnapshotId();
        c16242.L$0 = androidScreen;
        c16242.L$1 = str;
        c16242.label = 1;
        if (androidScreen.clearText(ref2, snapshotId2, c16242) == coroutine_suspended) {
            return coroutine_suspended;
        }
        c16242.L$0 = androidScreen;
        c16242.L$1 = str;
        c16242.L$2 = this;
        c16242.label = 2;
        objSnapshot = androidScreen.snapshot(c16242);
        if (objSnapshot == coroutine_suspended) {
            return coroutine_suspended;
        }
        androidScreen2 = androidScreen;
        str2 = str;
        androidSelfCheck = this;
        screenSnapshotOwnContent = androidSelfCheck.ownContent((ScreenSnapshot) objSnapshot);
        if (screenSnapshotOwnContent == null) {
            return Boxing.boxBoolean(false);
        }
        ref = uiElementFind.getRef();
        snapshotId = screenSnapshotOwnContent.getSnapshotId();
        c16242.L$0 = androidScreen2;
        c16242.L$1 = str2;
        c16242.L$2 = null;
        c16242.label = 3;
        if (androidScreen2.typeText(ref, snapshotId, str2, c16242) == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = str2;
        androidScreen3 = androidScreen2;
        C16252 c16254 = new C16252(androidScreen3, str3, null);
        c16242.L$0 = null;
        c16242.L$1 = null;
        c16242.label = 4;
        objSnapshot = poll$default(this, 0L, c16254, c16242, 1, null);
        if (objSnapshot == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objSnapshot;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$typed$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$typed$2", f = "AndroidSelfCheck.kt", i = {}, l = {543}, m = "invokeSuspend", n = {}, s = {})
    static final class C16252 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ AndroidScreen $s;
        final /* synthetic */ String $text;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16252(AndroidScreen androidScreen, String str, Continuation<? super C16252> continuation) {
            super(1, continuation);
            this.$s = androidScreen;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidSelfCheck.this.new C16252(this.$s, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C16252) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0056  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidSelfCheck androidSelfCheck;
            boolean z;
            UiElement uiElementFind;
            String name;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidSelfCheck androidSelfCheck2 = AndroidSelfCheck.this;
                this.L$0 = androidSelfCheck2;
                this.label = 1;
                Object objPeek = this.$s.peek(this);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidSelfCheck = androidSelfCheck2;
                obj = objPeek;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                androidSelfCheck = (AndroidSelfCheck) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ScreenSnapshot screenSnapshotOwnContent = androidSelfCheck.ownContent((ScreenSnapshot) obj);
            if (screenSnapshotOwnContent != null && (uiElementFind = AndroidSelfCheck.this.find(screenSnapshotOwnContent, AndroidSelfCheck.INPUT)) != null && (name = uiElementFind.getName()) != null) {
                z = SelfCheckText.INSTANCE.contains(name, this.$text);
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x015e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x015f  */
    /* JADX WARN: Code duplicated, block: B:53:0x016c  */
    /* JADX WARN: Code duplicated, block: B:58:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01be  */
    /* JADX WARN: Code duplicated, block: B:66:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01df  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x021f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0226  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x01be -> B:64:0x01c4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object staysAlive(kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.selfcheck.CheckOutcome> r26) {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.selfcheck.AndroidSelfCheck.staysAlive(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object mainScreen(Continuation<? super CheckOutcome> continuation) {
        C16121 c16121;
        int iIntValue;
        IMikaShell iMikaShell;
        String str;
        if (continuation instanceof C16121) {
            c16121 = (C16121) continuation;
            if ((c16121.label & Integer.MIN_VALUE) != 0) {
                c16121.label -= Integer.MIN_VALUE;
            } else {
                c16121 = new C16121(continuation);
            }
        } else {
            c16121 = new C16121(continuation);
        }
        Object objWithContext = c16121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16121.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            IMikaShell iMikaShell2 = this.shell;
            if (iMikaShell2 == null) {
                return CheckOutcome.INSTANCE.fail("no helper", Advice.SetUpPhoneControl);
            }
            Integer num = this.mainBefore;
            if (num == null) {
                return CheckOutcome.INSTANCE.fail("main screen was not readable at the start", Advice.Error);
            }
            iIntValue = num.intValue();
            c16121.L$0 = iMikaShell2;
            c16121.I$0 = iIntValue;
            c16121.label = 1;
            if (sampleMain(iMikaShell2, "end", c16121) == coroutine_suspended) {
                return coroutine_suspended;
            }
            iMikaShell = iMikaShell2;
        } else {
            if (i == 1) {
                iIntValue = c16121.I$0;
                iMikaShell = (IMikaShell) c16121.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            if (Intrinsics.areEqual(objWithContext, this.app.getPackageName())) {
                str = "Mika";
            } else {
                str = "another app";
            }
            if (this.mainChanged.isEmpty()) {
                return CheckOutcome.INSTANCE.pass("top task unchanged (" + str + " stayed on top)");
            }
            return CheckOutcome.INSTANCE.fail("top task changed during: " + CollectionsKt.joinToString$default(this.mainChanged, null, null, null, 0, null, null, 63, null), Advice.MainScreenChanged);
        }
        CoroutineDispatcher io2 = Dispatchers.getIO();
        AndroidSelfCheck$mainScreen$who$1 androidSelfCheck$mainScreen$who$1 = new AndroidSelfCheck$mainScreen$who$1(iMikaShell, iIntValue, null);
        c16121.L$0 = null;
        c16121.label = 2;
        objWithContext = BuildersKt.withContext(io2, androidSelfCheck$mainScreen$who$1, c16121);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (Intrinsics.areEqual(objWithContext, this.app.getPackageName())) {
            str = "Mika";
        } else {
            str = "another app";
        }
        if (this.mainChanged.isEmpty()) {
            return CheckOutcome.INSTANCE.pass("top task unchanged (" + str + " stayed on top)");
        }
        return CheckOutcome.INSTANCE.fail("top task changed during: " + CollectionsKt.joinToString$default(this.mainChanged, null, null, null, 0, null, null, 63, null), Advice.MainScreenChanged);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x0107  */
    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0139  */
    /* JADX WARN: Code duplicated, block: B:57:0x0155  */
    /* JADX WARN: Code duplicated, block: B:59:0x0168 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0169  */
    /* JADX WARN: Code duplicated, block: B:63:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0185  */
    /* JADX WARN: Code duplicated, block: B:67:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0201 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x020a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0213  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bd A[SYNTHETIC] */
    public final Object browser(Continuation<? super CheckOutcome> continuation) throws Throwable {
        C16081 c16081;
        Object objM9749constructorimpl;
        Object value;
        Throwable thM9752exceptionOrNullimpl;
        Web web;
        boolean zAreEqual;
        String str;
        String str2;
        Object objNavigate;
        Web web2;
        NavResult navResult;
        Web web3;
        String netError;
        ScreenSnapshot screenSnapshot;
        Iterator<T> it;
        Object next;
        UiElement uiElement;
        WebScreen screen;
        String ref;
        String snapshotId;
        if (continuation instanceof C16081) {
            c16081 = (C16081) continuation;
            if ((c16081.label & Integer.MIN_VALUE) != 0) {
                c16081.label -= Integer.MIN_VALUE;
            } else {
                c16081 = new C16081(continuation);
            }
        } else {
            c16081 = new C16081(continuation);
        }
        C16081 c16082 = c16081;
        Object objWithContext = c16082.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c16082.label) {
            case 0:
                ResultKt.throwOnFailure(objWithContext);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AndroidSelfCheck androidSelfCheck = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(WebViewCompat.getCurrentWebViewPackage(this.app) == null));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = boolBoxBoolean;
                }
                if (((Boolean) objM9749constructorimpl).booleanValue()) {
                    return CheckOutcome.INSTANCE.fail("no WebView on this device", Advice.NoWebView);
                }
                DisplayMetrics displayMetricsMetrics = metrics();
                CoroutineContext coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain());
                AndroidSelfCheck$browser$built$1 androidSelfCheck$browser$built$1 = new AndroidSelfCheck$browser$built$1(this, displayMetricsMetrics, null);
                c16082.label = 1;
                objWithContext = BuildersKt.withContext(coroutineContextPlus, androidSelfCheck$browser$built$1, c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                value = ((Result) objWithContext).getValue();
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(value);
                if (thM9752exceptionOrNullimpl == null) {
                    return CheckOutcome.INSTANCE.fail("browser could not start (" + thM9752exceptionOrNullimpl.getClass().getSimpleName() + ")", Advice.WebFailed);
                }
                web = (Web) value;
                AppLanguage.Companion companion3 = AppLanguage.INSTANCE;
                Context app = this.app;
                Intrinsics.checkNotNullExpressionValue(app, "app");
                zAreEqual = Intrinsics.areEqual(companion3.resources(app).getConfiguration().getLocales().get(0).getLanguage(), ArchiveStreamFactory.AR);
                if (zAreEqual) {
                    str = WEB_PAGE_AR;
                } else {
                    str = WEB_PAGE;
                }
                if (zAreEqual) {
                    str2 = WEB_CLICKED_AR;
                } else {
                    str2 = WEB_CLICKED;
                }
                WebScreen screen2 = web.getScreen();
                c16082.L$0 = web;
                c16082.L$1 = str2;
                c16082.label = 2;
                objNavigate = screen2.navigate(str, false, c16082);
                if (objNavigate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                web2 = web;
                objWithContext = objNavigate;
                navResult = (NavResult) objWithContext;
                if (!navResult.getLoaded()) {
                    CheckOutcome.Companion companion4 = CheckOutcome.INSTANCE;
                    netError = navResult.getNetError();
                    if (netError == null) {
                        netError = "not loaded";
                    }
                    return companion4.fail("local page did not load (" + netError + ")", Advice.WebFailed);
                }
                WebScreen screen3 = web2.getScreen();
                c16082.L$0 = web2;
                c16082.L$1 = str2;
                c16082.label = 3;
                objWithContext = screen3.readPage(4000, 0, false, c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                web3 = web2;
                if (!SelfCheckText.INSTANCE.contains(((PageText) objWithContext).getText(), WEB_MARKER)) {
                    return CheckOutcome.INSTANCE.fail("page loaded but its text was not read", Advice.WebFailed);
                }
                WebScreen screen4 = web3.getScreen();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 4;
                objWithContext = screen4.snapshot(c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot = (ScreenSnapshot) objWithContext;
                it = screenSnapshot.getElements().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    uiElement = (UiElement) next;
                    if (uiElement == null) {
                        return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                    }
                    screen = web3.getScreen();
                    ref = uiElement.getRef();
                    snapshotId = screenSnapshot.getSnapshotId();
                    c16082.L$0 = web3;
                    c16082.L$1 = str2;
                    c16082.label = 5;
                    if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$1 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                    c16082.L$0 = null;
                    c16082.L$1 = null;
                    c16082.label = 6;
                    objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$1, c16082, 1, null);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objWithContext).booleanValue()) {
                        return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                    }
                    return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
                } while (!Intrinsics.areEqual(((UiElement) next).getResourceId(), WEB_BUTTON));
                uiElement = (UiElement) next;
                if (uiElement == null) {
                    return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                }
                screen = web3.getScreen();
                ref = uiElement.getRef();
                snapshotId = screenSnapshot.getSnapshotId();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 5;
                if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$2 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                c16082.L$0 = null;
                c16082.L$1 = null;
                c16082.label = 6;
                objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$2, c16082, 1, null);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objWithContext).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                }
                return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
            case 1:
                ResultKt.throwOnFailure(objWithContext);
                value = ((Result) objWithContext).getValue();
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(value);
                if (thM9752exceptionOrNullimpl == null) {
                    return CheckOutcome.INSTANCE.fail("browser could not start (" + thM9752exceptionOrNullimpl.getClass().getSimpleName() + ")", Advice.WebFailed);
                }
                web = (Web) value;
                AppLanguage.Companion companion5 = AppLanguage.INSTANCE;
                Context app2 = this.app;
                Intrinsics.checkNotNullExpressionValue(app2, "app");
                zAreEqual = Intrinsics.areEqual(companion5.resources(app2).getConfiguration().getLocales().get(0).getLanguage(), ArchiveStreamFactory.AR);
                if (zAreEqual) {
                    str = WEB_PAGE_AR;
                } else {
                    str = WEB_PAGE;
                }
                if (zAreEqual) {
                    str2 = WEB_CLICKED_AR;
                } else {
                    str2 = WEB_CLICKED;
                }
                WebScreen screen5 = web.getScreen();
                c16082.L$0 = web;
                c16082.L$1 = str2;
                c16082.label = 2;
                objNavigate = screen5.navigate(str, false, c16082);
                if (objNavigate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                web2 = web;
                objWithContext = objNavigate;
                navResult = (NavResult) objWithContext;
                if (!navResult.getLoaded()) {
                    CheckOutcome.Companion companion6 = CheckOutcome.INSTANCE;
                    netError = navResult.getNetError();
                    if (netError == null) {
                        netError = "not loaded";
                    }
                    return companion6.fail("local page did not load (" + netError + ")", Advice.WebFailed);
                }
                WebScreen screen6 = web2.getScreen();
                c16082.L$0 = web2;
                c16082.L$1 = str2;
                c16082.label = 3;
                objWithContext = screen6.readPage(4000, 0, false, c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                web3 = web2;
                if (!SelfCheckText.INSTANCE.contains(((PageText) objWithContext).getText(), WEB_MARKER)) {
                    return CheckOutcome.INSTANCE.fail("page loaded but its text was not read", Advice.WebFailed);
                }
                WebScreen screen7 = web3.getScreen();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 4;
                objWithContext = screen7.snapshot(c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot = (ScreenSnapshot) objWithContext;
                it = screenSnapshot.getElements().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    uiElement = (UiElement) next;
                    if (uiElement == null) {
                        return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                    }
                    screen = web3.getScreen();
                    ref = uiElement.getRef();
                    snapshotId = screenSnapshot.getSnapshotId();
                    c16082.L$0 = web3;
                    c16082.L$1 = str2;
                    c16082.label = 5;
                    if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$3 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                    c16082.L$0 = null;
                    c16082.L$1 = null;
                    c16082.label = 6;
                    objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$3, c16082, 1, null);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objWithContext).booleanValue()) {
                        return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                    }
                    return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
                } while (!Intrinsics.areEqual(((UiElement) next).getResourceId(), WEB_BUTTON));
                uiElement = (UiElement) next;
                if (uiElement == null) {
                    return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                }
                screen = web3.getScreen();
                ref = uiElement.getRef();
                snapshotId = screenSnapshot.getSnapshotId();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 5;
                if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$4 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                c16082.L$0 = null;
                c16082.L$1 = null;
                c16082.label = 6;
                objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$4, c16082, 1, null);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objWithContext).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                }
                return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
            case 2:
                str2 = (String) c16082.L$1;
                web2 = (Web) c16082.L$0;
                ResultKt.throwOnFailure(objWithContext);
                navResult = (NavResult) objWithContext;
                if (!navResult.getLoaded()) {
                    CheckOutcome.Companion companion7 = CheckOutcome.INSTANCE;
                    netError = navResult.getNetError();
                    if (netError == null) {
                        netError = "not loaded";
                    }
                    return companion7.fail("local page did not load (" + netError + ")", Advice.WebFailed);
                }
                WebScreen screen8 = web2.getScreen();
                c16082.L$0 = web2;
                c16082.L$1 = str2;
                c16082.label = 3;
                objWithContext = screen8.readPage(4000, 0, false, c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                web3 = web2;
                if (!SelfCheckText.INSTANCE.contains(((PageText) objWithContext).getText(), WEB_MARKER)) {
                    return CheckOutcome.INSTANCE.fail("page loaded but its text was not read", Advice.WebFailed);
                }
                WebScreen screen9 = web3.getScreen();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 4;
                objWithContext = screen9.snapshot(c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot = (ScreenSnapshot) objWithContext;
                it = screenSnapshot.getElements().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    uiElement = (UiElement) next;
                    if (uiElement == null) {
                        return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                    }
                    screen = web3.getScreen();
                    ref = uiElement.getRef();
                    snapshotId = screenSnapshot.getSnapshotId();
                    c16082.L$0 = web3;
                    c16082.L$1 = str2;
                    c16082.label = 5;
                    if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$5 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                    c16082.L$0 = null;
                    c16082.L$1 = null;
                    c16082.label = 6;
                    objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$5, c16082, 1, null);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objWithContext).booleanValue()) {
                        return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                    }
                    return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
                } while (!Intrinsics.areEqual(((UiElement) next).getResourceId(), WEB_BUTTON));
                uiElement = (UiElement) next;
                if (uiElement == null) {
                    return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                }
                screen = web3.getScreen();
                ref = uiElement.getRef();
                snapshotId = screenSnapshot.getSnapshotId();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 5;
                if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$6 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                c16082.L$0 = null;
                c16082.L$1 = null;
                c16082.label = 6;
                objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$6, c16082, 1, null);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objWithContext).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                }
                return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
            case 3:
                str2 = (String) c16082.L$1;
                web3 = (Web) c16082.L$0;
                ResultKt.throwOnFailure(objWithContext);
                if (!SelfCheckText.INSTANCE.contains(((PageText) objWithContext).getText(), WEB_MARKER)) {
                    return CheckOutcome.INSTANCE.fail("page loaded but its text was not read", Advice.WebFailed);
                }
                WebScreen screen10 = web3.getScreen();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 4;
                objWithContext = screen10.snapshot(c16082);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot = (ScreenSnapshot) objWithContext;
                it = screenSnapshot.getElements().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    uiElement = (UiElement) next;
                    if (uiElement == null) {
                        return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                    }
                    screen = web3.getScreen();
                    ref = uiElement.getRef();
                    snapshotId = screenSnapshot.getSnapshotId();
                    c16082.L$0 = web3;
                    c16082.L$1 = str2;
                    c16082.label = 5;
                    if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$7 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                    c16082.L$0 = null;
                    c16082.L$1 = null;
                    c16082.label = 6;
                    objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$7, c16082, 1, null);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objWithContext).booleanValue()) {
                        return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                    }
                    return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
                } while (!Intrinsics.areEqual(((UiElement) next).getResourceId(), WEB_BUTTON));
                uiElement = (UiElement) next;
                if (uiElement == null) {
                    return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                }
                screen = web3.getScreen();
                ref = uiElement.getRef();
                snapshotId = screenSnapshot.getSnapshotId();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 5;
                if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$8 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                c16082.L$0 = null;
                c16082.L$1 = null;
                c16082.label = 6;
                objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$8, c16082, 1, null);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objWithContext).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                }
                return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
            case 4:
                str2 = (String) c16082.L$1;
                web3 = (Web) c16082.L$0;
                ResultKt.throwOnFailure(objWithContext);
                screenSnapshot = (ScreenSnapshot) objWithContext;
                it = screenSnapshot.getElements().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    uiElement = (UiElement) next;
                    if (uiElement == null) {
                        return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                    }
                    screen = web3.getScreen();
                    ref = uiElement.getRef();
                    snapshotId = screenSnapshot.getSnapshotId();
                    c16082.L$0 = web3;
                    c16082.L$1 = str2;
                    c16082.label = 5;
                    if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$9 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                    c16082.L$0 = null;
                    c16082.L$1 = null;
                    c16082.label = 6;
                    objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$9, c16082, 1, null);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) objWithContext).booleanValue()) {
                        return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                    }
                    return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
                } while (!Intrinsics.areEqual(((UiElement) next).getResourceId(), WEB_BUTTON));
                uiElement = (UiElement) next;
                if (uiElement == null) {
                    return CheckOutcome.INSTANCE.fail("text read; button not found", Advice.WebFailed);
                }
                screen = web3.getScreen();
                ref = uiElement.getRef();
                snapshotId = screenSnapshot.getSnapshotId();
                c16082.L$0 = web3;
                c16082.L$1 = str2;
                c16082.label = 5;
                if (screen.tapRef(ref, snapshotId, c16082) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$10 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                c16082.L$0 = null;
                c16082.L$1 = null;
                c16082.label = 6;
                objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$10, c16082, 1, null);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objWithContext).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                }
                return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
            case 5:
                str2 = (String) c16082.L$1;
                web3 = (Web) c16082.L$0;
                ResultKt.throwOnFailure(objWithContext);
                AndroidSelfCheck$browser$clicked$1 androidSelfCheck$browser$clicked$11 = new AndroidSelfCheck$browser$clicked$1(web3, str2, null);
                c16082.L$0 = null;
                c16082.L$1 = null;
                c16082.label = 6;
                objWithContext = poll$default(this, 0L, androidSelfCheck$browser$clicked$11, c16082, 1, null);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objWithContext).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                }
                return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
            case 6:
                ResultKt.throwOnFailure(objWithContext);
                if (((Boolean) objWithContext).booleanValue()) {
                    return CheckOutcome.INSTANCE.pass("local page loaded, text read, button tap verified");
                }
                return CheckOutcome.INSTANCE.fail("text read; button tap did not change the page", Advice.WebFailed);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x014f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object sandbox(Continuation<? super CheckOutcome> continuation) {
        C16201 c16201;
        Object value;
        AndroidSandbox androidSandbox;
        Object obj;
        Object value2;
        int i;
        CommandResult commandResult;
        String str;
        String str2;
        if (continuation instanceof C16201) {
            c16201 = (C16201) continuation;
            if ((c16201.label & Integer.MIN_VALUE) != 0) {
                c16201.label -= Integer.MIN_VALUE;
            } else {
                c16201 = new C16201(continuation);
            }
        } else {
            c16201 = new C16201(continuation);
        }
        Object obj2 = c16201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c16201.label;
        boolean z = false;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            SandboxState.Companion companion = SandboxState.INSTANCE;
            Context app = this.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            SandboxState sandboxState = companion.get(app);
            SandboxStatus value3 = sandboxState.getStatus().getValue();
            if (value3 instanceof SandboxStatus.Unsupported) {
                CheckOutcome.Companion companion2 = CheckOutcome.INSTANCE;
                String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
                Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
                String str3 = (String) ArraysKt.firstOrNull(SUPPORTED_ABIS);
                if (str3 == null) {
                    str3 = "this device";
                }
                return companion2.skipped("not supported on " + str3, Advice.SandboxUnsupported);
            }
            if (!(value3 instanceof SandboxStatus.Ready)) {
                return CheckOutcome.INSTANCE.partial("runtime not prepared (" + value3.getClass().getSimpleName() + ")", Advice.SandboxNotPrepared);
            }
            Context app2 = this.app;
            Intrinsics.checkNotNullExpressionValue(app2, "app");
            AndroidSandbox androidSandbox2 = new AndroidSandbox(app2, sandboxState, null, 4, null);
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"sh", "-c", "echo ok"});
            c16201.L$0 = androidSandbox2;
            c16201.label = 1;
            Object objSandbox$run = sandbox$run(androidSandbox2, listListOf, c16201);
            if (objSandbox$run == coroutine_suspended) {
                return coroutine_suspended;
            }
            value = objSandbox$run;
            androidSandbox = androidSandbox2;
        } else {
            if (i2 == 1) {
                androidSandbox = (AndroidSandbox) c16201.L$0;
                ResultKt.throwOnFailure(obj2);
                value = ((Result) obj2).getValue();
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c16201.I$0;
                obj = c16201.L$0;
                ResultKt.throwOnFailure(obj2);
                value2 = ((Result) obj2).getValue();
            }
            commandResult = (CommandResult) (Result.m9755isFailureimpl(value2) ? null : value2);
            if (commandResult != null && commandResult.getExitCode() == 0 && Intrinsics.areEqual(StringsKt.trim((CharSequence) commandResult.getOutput()).toString(), ExifInterface.GPS_MEASUREMENT_2D)) {
                z = true;
            }
            if (i != 0) {
                str = "ok";
            } else {
                str = "failed";
            }
            str2 = "echo " + str + " (" + sandbox$what(obj) + "), python3 " + (z ? "ok" : "failed") + " (" + sandbox$what(value2) + ")";
            if (i == 0 && z) {
                return CheckOutcome.INSTANCE.pass(str2);
            }
            if (i != 0) {
                return CheckOutcome.INSTANCE.partial(str2, Advice.SandboxFailed);
            }
            return CheckOutcome.INSTANCE.fail(str2, Advice.SandboxFailed);
        }
        CommandResult commandResult2 = (CommandResult) (Result.m9755isFailureimpl(value) ? null : value);
        int i3 = (commandResult2 != null && commandResult2.getExitCode() == 0 && Intrinsics.areEqual(StringsKt.trim((CharSequence) commandResult2.getOutput()).toString(), "ok")) ? 1 : 0;
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"python3", "-c", "print(1+1)"});
        c16201.L$0 = value;
        c16201.I$0 = i3;
        c16201.label = 2;
        Object objSandbox$run2 = sandbox$run(androidSandbox, listListOf2, c16201);
        if (objSandbox$run2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = value;
        value2 = objSandbox$run2;
        i = i3;
        commandResult = (CommandResult) (Result.m9755isFailureimpl(value2) ? null : value2);
        if (commandResult != null) {
            z = true;
        }
        if (i != 0) {
            str = "ok";
        } else {
            str = "failed";
        }
        str2 = "echo " + str + " (" + sandbox$what(obj) + "), python3 " + (z ? "ok" : "failed") + " (" + sandbox$what(value2) + ")";
        if (i == 0) {
        }
        if (i != 0) {
            return CheckOutcome.INSTANCE.partial(str2, Advice.SandboxFailed);
        }
        return CheckOutcome.INSTANCE.fail(str2, Advice.SandboxFailed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object sandbox$run(AndroidSandbox androidSandbox, List<String> list, Continuation<? super Result<CommandResult>> continuation) {
        AndroidSelfCheck$sandbox$run$1 androidSelfCheck$sandbox$run$1;
        if (continuation instanceof AndroidSelfCheck$sandbox$run$1) {
            androidSelfCheck$sandbox$run$1 = (AndroidSelfCheck$sandbox$run$1) continuation;
            if ((androidSelfCheck$sandbox$run$1.label & Integer.MIN_VALUE) != 0) {
                androidSelfCheck$sandbox$run$1.label -= Integer.MIN_VALUE;
            } else {
                androidSelfCheck$sandbox$run$1 = new AndroidSelfCheck$sandbox$run$1(continuation);
            }
        } else {
            androidSelfCheck$sandbox$run$1 = new AndroidSelfCheck$sandbox$run$1(continuation);
        }
        AndroidSelfCheck$sandbox$run$1 androidSelfCheck$sandbox$run$2 = androidSelfCheck$sandbox$run$1;
        Object objRun = androidSelfCheck$sandbox$run$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = androidSelfCheck$sandbox$run$2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRun);
                Result.Companion companion = Result.INSTANCE;
                Function1<? super String, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AndroidSelfCheck.sandbox$run$lambda$19((String) obj);
                    }
                };
                androidSelfCheck$sandbox$run$2.label = 1;
                objRun = androidSandbox.run("self-check", list, null, 8000L, function1, androidSelfCheck$sandbox$run$2);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRun);
            }
            return Result.m9749constructorimpl(objRun);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(e2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sandbox$run$lambda$19(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final String sandbox$what(Object obj) {
        StringBuilder sbAppend;
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(obj);
        if (thM9752exceptionOrNullimpl == null) {
            CommandResult commandResult = (CommandResult) obj;
            if (commandResult.getTimedOut()) {
                return "timed out";
            }
            int exitCode = commandResult.getExitCode();
            sbAppend = new StringBuilder("exit ").append(exitCode).append(", ").append(commandResult.getDurationMs()).append(" ms");
        } else {
            sbAppend = new StringBuilder("error ").append(thM9752exceptionOrNullimpl.getClass().getSimpleName());
        }
        return sbAppend.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object appCopies(Continuation<? super CheckOutcome> continuation) {
        C16041 c16041;
        if (continuation instanceof C16041) {
            c16041 = (C16041) continuation;
            if ((c16041.label & Integer.MIN_VALUE) != 0) {
                c16041.label -= Integer.MIN_VALUE;
            } else {
                c16041 = new C16041(continuation);
            }
        } else {
            c16041 = new C16041(continuation);
        }
        Object objWithContext = c16041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16041.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            IMikaShell iMikaShell = this.shell;
            if (iMikaShell == null) {
                return CheckOutcome.INSTANCE.fail("no helper", Advice.SetUpPhoneControl);
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AndroidSelfCheck$appCopies$users$1 androidSelfCheck$appCopies$users$1 = new AndroidSelfCheck$appCopies$users$1(iMikaShell, null);
            c16041.label = 1;
            objWithContext = BuildersKt.withContext(io2, androidSelfCheck$appCopies$users$1, c16041);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        int[] iArr = (int[]) objWithContext;
        if (iArr == null) {
            return CheckOutcome.INSTANCE.partial("other users could not be read", Advice.Error);
        }
        return CheckOutcome.INSTANCE.pass(iArr.length + " usable other profile(s)");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$release$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$release$2", f = "AndroidSelfCheck.kt", i = {}, l = {674, 679}, m = "invokeSuspend", n = {}, s = {})
    static final class C16142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C16142(Continuation<? super C16142> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfCheck.this.new C16142(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$release$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidSelfCheck.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$release$2$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AndroidSelfCheck this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidSelfCheck androidSelfCheck, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidSelfCheck;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SelfCheckTargetActivity.INSTANCE.finishOpen();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Web web = this.this$0.web;
                if (web != null) {
                    web.close();
                }
                this.this$0.web = null;
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x006a  */
        /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                AndroidSelfCheck.this.screen = null;
                AndroidSelfCheck.this.shell = null;
                if (AndroidSelfCheck.this.connection != null) {
                    return null;
                }
                AndroidSelfCheck androidSelfCheck = AndroidSelfCheck.this;
                androidSelfCheck.connection = null;
                androidSelfCheck.phone.getSharedShell().release();
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(AndroidSelfCheck.this, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.label = 2;
            if (BuildersKt.withContext(Dispatchers.getIO(), new C02272(AndroidSelfCheck.this, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AndroidSelfCheck.this.screen = null;
            AndroidSelfCheck.this.shell = null;
            if (AndroidSelfCheck.this.connection != null) {
                return null;
            }
            AndroidSelfCheck androidSelfCheck2 = AndroidSelfCheck.this;
            androidSelfCheck2.connection = null;
            androidSelfCheck2.phone.getSharedShell().release();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.AndroidSelfCheck$release$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidSelfCheck.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$release$2$2", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ AndroidSelfCheck this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02272(AndroidSelfCheck androidSelfCheck, Continuation<? super C02272> continuation) {
                super(2, continuation);
                this.this$0 = androidSelfCheck;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02272(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AgentDisplay agentDisplay = this.this$0.display;
                    if (agentDisplay != null) {
                        agentDisplay.release();
                    }
                    this.this$0.display = null;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.wangzan101.mika.core.selfcheck.SelfCheckPort
    public Object release(Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(NonCancellable.INSTANCE, new C16142(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DisplayMetrics metrics() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((DisplayManager) this.app.getSystemService(DisplayManager.class)).getDisplay(0).getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer mainTop(IMikaShell sh) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(sh.topTaskId(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Integer num = (Integer) objM9749constructorimpl;
        if (num == null || num.intValue() < 0) {
            return null;
        }
        return num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sampleMain(IMikaShell iMikaShell, String str, Continuation<? super Unit> continuation) {
        C16191 c16191;
        int i;
        if (continuation instanceof C16191) {
            c16191 = (C16191) continuation;
            if ((c16191.label & Integer.MIN_VALUE) != 0) {
                c16191.label -= Integer.MIN_VALUE;
            } else {
                c16191 = new C16191(continuation);
            }
        } else {
            c16191 = new C16191(continuation);
        }
        Object obj = c16191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c16191.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Integer num = this.mainBefore;
            if (num == null) {
                return Unit.INSTANCE;
            }
            int iIntValue = num.intValue();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AndroidSelfCheck$sampleMain$now$1 androidSelfCheck$sampleMain$now$1 = new AndroidSelfCheck$sampleMain$now$1(this, iMikaShell, null);
            c16191.L$0 = str;
            c16191.I$0 = iIntValue;
            c16191.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, androidSelfCheck$sampleMain$now$1, c16191);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            i = iIntValue;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c16191.I$0;
            str = (String) c16191.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Integer num2 = (Integer) obj;
        if ((num2 == null || num2.intValue() != i) && !this.mainChanged.contains(str)) {
            this.mainChanged.add(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String topPackage(IMikaShell sh, int displayId) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            Integer numValueOf = Integer.valueOf(sh.topTaskId(displayId));
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(numValueOf != null ? sh.packageOfTask(numValueOf.intValue()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTestPageOnTop(IMikaShell sh, int displayId) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            objM9749constructorimpl = Result.m9749constructorimpl(sh.topActivity(displayId));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue("SelfCheckTargetActivity", "getSimpleName(...)");
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "SelfCheckTargetActivity", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005c -> B:22:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitFrame(com.wangzan101.mika.cap.phone.display.AgentDisplay r7, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.wangzan101.mika.selfcheck.AndroidSelfCheck.C16071
            if (r0 == 0) goto L14
            r0 = r8
            com.wangzan101.mika.selfcheck.AndroidSelfCheck$awaitFrame$1 r0 = (com.wangzan101.mika.selfcheck.AndroidSelfCheck.C16071) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.wangzan101.mika.selfcheck.AndroidSelfCheck$awaitFrame$1 r0 = new com.wangzan101.mika.selfcheck.AndroidSelfCheck$awaitFrame$1
            r0.<init>(r8)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            int r7 = r0.I$1
            int r1 = r0.I$0
            java.lang.Object r3 = r0.L$0
            com.wangzan101.mika.cap.phone.display.AgentDisplay r3 = (com.wangzan101.mika.cap.phone.display.AgentDisplay) r3
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r3
            goto L5f
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 20
            r1 = 0
            r5 = r1
            r1 = r6
            r6 = r7
            r7 = r5
        L45:
            if (r7 >= r1) goto L61
            android.graphics.Bitmap r3 = r6.latestFrameBitmap()
            if (r3 == 0) goto L4e
            return r3
        L4e:
            r0.L$0 = r6
            r0.I$0 = r1
            r0.I$1 = r7
            r0.label = r2
            r3 = 100
            java.lang.Object r3 = kotlinx.coroutines.DelayKt.delay(r3, r0)
            if (r3 != r8) goto L5f
            return r8
        L5f:
            int r7 = r7 + r2
            goto L45
        L61:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.selfcheck.AndroidSelfCheck.awaitFrame(com.wangzan101.mika.cap.phone.display.AgentDisplay, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Integer frameHash(AgentDisplay d) {
        Object objM9749constructorimpl;
        Bitmap value = d.getFrames().getValue();
        if (value == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            int[] iArr = new int[value.getWidth() * value.getHeight()];
            value.getPixels(iArr, 0, value.getWidth(), 0, 0, value.getWidth(), value.getHeight());
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(Arrays.hashCode(iArr)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0084 -> B:17:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object poll(long r8, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.wangzan101.mika.selfcheck.AndroidSelfCheck.C16131
            if (r0 == 0) goto L14
            r0 = r11
            com.wangzan101.mika.selfcheck.AndroidSelfCheck$poll$1 r0 = (com.wangzan101.mika.selfcheck.AndroidSelfCheck.C16131) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.wangzan101.mika.selfcheck.AndroidSelfCheck$poll$1 r0 = new com.wangzan101.mika.selfcheck.AndroidSelfCheck$poll$1
            r0.<init>(r11)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L4d
            if (r1 == r4) goto L43
            if (r1 == r3) goto L38
            if (r1 != r2) goto L30
            kotlin.ResultKt.throwOnFailure(r7)
            goto L93
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            kotlin.ResultKt.throwOnFailure(r7)
        L41:
            r5 = r8
            goto L55
        L43:
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6b
        L4d:
            kotlin.ResultKt.throwOnFailure(r7)
            long r5 = android.os.SystemClock.uptimeMillis()
            long r5 = r5 + r8
        L55:
            long r7 = android.os.SystemClock.uptimeMillis()
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 >= 0) goto L87
            r0.L$0 = r10
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r7 = r10.invoke(r0)
            if (r7 != r11) goto L6a
            return r11
        L6a:
            r8 = r5
        L6b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L78
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r7
        L78:
            r0.L$0 = r10
            r0.J$0 = r8
            r0.label = r3
            r5 = 100
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r5, r0)
            if (r7 != r11) goto L41
            return r11
        L87:
            r7 = 0
            r0.L$0 = r7
            r0.label = r2
            java.lang.Object r7 = r10.invoke(r0)
            if (r7 != r11) goto L93
            return r11
        L93:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.selfcheck.AndroidSelfCheck.poll(long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object poll$default(AndroidSelfCheck androidSelfCheck, long j, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 2000;
        }
        return androidSelfCheck.poll(j, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScreenSnapshot ownContent(ScreenSnapshot source) {
        String packageName = this.app.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return AndroidSelfCheckKt.selfCheckWindowContent(source, packageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final UiElement find(ScreenSnapshot screenSnapshot, String str) {
        Object obj;
        boolean scrollable;
        Object next;
        Iterator<T> it = screenSnapshot.getElements().iterator();
        while (true) {
            obj = null;
            scrollable = false;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String resourceId = ((UiElement) next).getResourceId();
            if (resourceId != null && (Intrinsics.areEqual(resourceId, str) || StringsKt.endsWith$default(resourceId, "/" + str, false, 2, (Object) null))) {
                break;
            }
        }
        UiElement uiElement = (UiElement) next;
        if (uiElement != null) {
            return uiElement;
        }
        for (Object obj2 : screenSnapshot.getElements()) {
            UiElement uiElement2 = (UiElement) obj2;
            switch (str.hashCode()) {
                case 39404437:
                    if (str.equals(BUTTON) && uiElement2.getClickable() && SelfCheckText.INSTANCE.same(uiElement2.getName(), UiTextKt.tr(R.string.selfcheck_target_button, new Object[0]))) {
                        scrollable = true;
                    }
                    break;
                case 58427841:
                    if (str.equals(LIST)) {
                        scrollable = uiElement2.getScrollable();
                    }
                    break;
                case 58665664:
                    if (str.equals(TICK)) {
                        scrollable = getTickText().matches(uiElement2.getName());
                    }
                    break;
                case 1803131980:
                    if (str.equals(COUNT)) {
                        scrollable = getTapsText().matches(uiElement2.getName());
                    }
                    break;
                case 1808638727:
                    if (str.equals(INPUT)) {
                        scrollable = uiElement2.getEditable();
                    }
                    break;
                case 1818652053:
                    if (str.equals(TITLE)) {
                        scrollable = SelfCheckText.INSTANCE.same(uiElement2.getName(), UiTextKt.tr(R.string.selfcheck_target_title, new Object[0]));
                    }
                    break;
                default:
                    break;
            }
            if (scrollable) {
                obj = obj2;
                return (UiElement) obj;
            }
        }
        return (UiElement) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> rows(ScreenSnapshot screenSnapshot) {
        List<UiElement> elements = screenSnapshot.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (getRowText().matches(((UiElement) obj).getName())) {
                arrayList.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$rows$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((UiElement) t).getCenterY()), Integer.valueOf(((UiElement) t2).getCenterY()));
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList2.add(((UiElement) it.next()).getName());
        }
        return arrayList2;
    }

    private final String seen(ScreenSnapshot snap) {
        String packageName = snap.getPackageName();
        int size = snap.getElements().size();
        List listTake = CollectionsKt.take(snap.getElements(), 5);
        if (Intrinsics.areEqual(packageName, this.app.getPackageName())) {
            return "saw Mika, " + size + " elements: " + CollectionsKt.joinToString$default(listTake, null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AndroidSelfCheck.seen$lambda$39((UiElement) obj);
                }
            }, 31, null);
        }
        if (packageName == null) {
            return "saw no readable window, " + size + " elements";
        }
        if (!systemPackage(packageName)) {
            return "saw another app, " + size + " elements";
        }
        return "saw " + packageName + ", " + size + " elements: " + CollectionsKt.joinToString$default(listTake, null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.selfcheck.AndroidSelfCheck$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSelfCheck.seen$lambda$40((UiElement) obj);
            }
        }, 31, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence seen$lambda$39(UiElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String resourceId = it.getResourceId();
        if (resourceId == null) {
            resourceId = it.getName();
        }
        return StringsKt.take(resourceId, 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence seen$lambda$40(UiElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String resourceId = it.getResourceId();
        if (resourceId == null) {
            resourceId = it.getRole();
        }
        return StringsKt.take(resourceId, 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean systemPackage(String pkg) {
        Object objM9749constructorimpl;
        SystemPickers systemPickers = SystemPickers.INSTANCE;
        PackageManager packageManager = this.app.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        if (Intrinsics.areEqual(pkg, systemPickers.settingsPackage(packageManager))) {
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfCheck androidSelfCheck = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf((this.app.getPackageManager().getApplicationInfo(pkg, 0).flags & 1) != 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    private final SelfCheckText.Numbered numbered(int res) {
        return new SelfCheckText.Numbered(UiTextKt.tr(res, Integer.valueOf(SENTINEL)), "987654321");
    }

    private final SelfCheckText.Numbered getTapsText() {
        return (SelfCheckText.Numbered) this.tapsText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfCheckText.Numbered tapsText_delegate$lambda$42(AndroidSelfCheck androidSelfCheck) {
        return androidSelfCheck.numbered(R.string.selfcheck_target_taps);
    }

    private final SelfCheckText.Numbered getTickText() {
        return (SelfCheckText.Numbered) this.tickText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfCheckText.Numbered tickText_delegate$lambda$43(AndroidSelfCheck androidSelfCheck) {
        return androidSelfCheck.numbered(R.string.selfcheck_target_tick);
    }

    private final SelfCheckText.Numbered getRowText() {
        return (SelfCheckText.Numbered) this.rowText.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfCheckText.Numbered rowText_delegate$lambda$44(AndroidSelfCheck androidSelfCheck) {
        return androidSelfCheck.numbered(R.string.selfcheck_target_row);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer number(UiElement uiElement) {
        String value;
        MatchResult matchResult = (MatchResult) SequencesKt.lastOrNull(Regex.findAll$default(new Regex("\\d+"), SelfCheckText.INSTANCE.digitsToAscii(uiElement.getName()), 0, 2, null));
        if (matchResult == null || (value = matchResult.getValue()) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String reason(ActionResult r) {
        String reason;
        ActionResult.Failed failed = r instanceof ActionResult.Failed ? (ActionResult.Failed) r : null;
        return (failed == null || (reason = failed.getReason()) == null) ? "not on top" : reason;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String format(double ms) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(ms)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: AndroidSelfCheck.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u000f\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u000e\u0010!\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/selfcheck/AndroidSelfCheck$Companion;", "", "<init>", "()V", "TASK", "", "SANDBOX_WORKSPACE", "SHELL_UID", "", "ROOT_UID", "HELPER_WAIT_MS", "", "LATENCY_CALLS", "SETTLE_MS", "VERIFY_MS", "POLL_MS", "FRAME_TRIES", "BLANK_SPREAD", "BACK_TRIES", "BACK_MAX_PRESSES", "ALIVE_MS", "ALIVE_STEP_MS", "STALL_MS", "COMMAND_MS", "MAX_CHARS", "SETTINGS_IN_USE", "SETTINGS_ON_MAIN", "SETTINGS_SEARCH_IDS", "", "getSETTINGS_SEARCH_IDS", "()Ljava/util/Set;", "SETTINGS_SEARCH_LABELS", "getSETTINGS_SEARCH_LABELS", "SCREEN_OFF_WAKE_LOCK_MS", "SCREEN_OFF_READY_MS", "SCREEN_OFF_STAGES_MS", "COUNT", "BUTTON", "INPUT", "TICK", "LIST", "TITLE", "EXPECTED", "", "getEXPECTED", "()Ljava/util/List;", "ASCII", "CHINESE", "SENTINEL", "PAGE_WAIT_MS", "SEEN_ELEMENTS", "SEEN_CHARS", "WEB_PAGE", "WEB_PAGE_AR", "WEB_MARKER", "WEB_BUTTON", "WEB_CLICKED", "WEB_CLICKED_AR", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getSETTINGS_SEARCH_IDS() {
            return AndroidSelfCheck.SETTINGS_SEARCH_IDS;
        }

        public final Set<String> getSETTINGS_SEARCH_LABELS() {
            return AndroidSelfCheck.SETTINGS_SEARCH_LABELS;
        }

        public final List<String> getEXPECTED() {
            return AndroidSelfCheck.EXPECTED;
        }
    }
}
