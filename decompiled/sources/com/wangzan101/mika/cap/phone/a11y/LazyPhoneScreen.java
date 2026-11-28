package com.wangzan101.mika.cap.phone.a11y;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.AfterTaskMarks;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.screen.uistate.SystemCommandResult;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.uistate.WheelOutcome;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: LazyPhoneScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0090\u00012\u00020\u0001:\u0002\u0090\u0001BÃ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012.\u0010\u0005\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006\u0012$\b\u0002\u0010\f\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012,\b\u0002\u0010\u0010\u001a&\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0011\u0012\u001c\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\u0001H\u0082@¢\u0006\u0002\u0010%J\b\u0010'\u001a\u00020(H\u0002J\u000e\u0010-\u001a\u00020.H\u0096@¢\u0006\u0002\u0010%J\u001e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u00103J&\u00104\u001a\u0002002\u0006\u00101\u001a\u00020\n2\u0006\u00105\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u00106J(\u00107\u001a\u0002082\u0006\u00101\u001a\u00020\n2\b\u00105\u001a\u0004\u0018\u00010\u00032\u0006\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010;J,\u0010<\u001a\u0002002\b\u0010=\u001a\u0004\u0018\u00010\n2\b\u0010>\u001a\u0004\u0018\u00010\n2\b\u00101\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010?J\u001e\u0010@\u001a\u0002002\u0006\u00101\u001a\u00020\n2\u0006\u0010A\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010BJ(\u0010C\u001a\u0002002\u0006\u00101\u001a\u00020\n2\u0006\u0010D\u001a\u00020\n2\b\u0010A\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010?J\u0016\u0010E\u001a\u00020\u00132\u0006\u0010=\u001a\u00020FH\u0096@¢\u0006\u0002\u0010GJ\u001c\u0010H\u001a\u00020\u00132\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00120\bH\u0096@¢\u0006\u0002\u0010JJ&\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\n2\u0006\u0010O\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010?J\u000e\u0010P\u001a\u00020QH\u0096@¢\u0006\u0002\u0010%J\u000e\u0010R\u001a\u00020QH\u0096@¢\u0006\u0002\u0010%J\u0010\u0010S\u001a\u0004\u0018\u00010TH\u0096@¢\u0006\u0002\u0010%J\u0016\u0010U\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010%J\u001e\u0010W\u001a\u0002002\u0006\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010BJ\u001e\u0010X\u001a\u0002002\u0006\u0010Y\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010[J\u001e\u0010\\\u001a\u0002002\u0006\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010BJ\u001e\u0010]\u001a\u0002002\u0006\u0010Y\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010[J*\u0010^\u001a\u0002002\b\u0010M\u001a\u0004\u0018\u00010\n2\b\u0010N\u001a\u0004\u0018\u00010\n2\u0006\u0010A\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010?J\"\u0010_\u001a\u0002002\b\u0010M\u001a\u0004\u0018\u00010\n2\b\u0010N\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010BJ&\u0010`\u001a\u0002002\u0006\u0010Y\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010aJ\u001e\u0010b\u001a\u0002002\u0006\u0010Y\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010[J*\u0010c\u001a\u0002002\b\u0010M\u001a\u0004\u0018\u00010\n2\b\u0010N\u001a\u0004\u0018\u00010\n2\u0006\u0010d\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010eJ6\u0010f\u001a\u0002002\u0006\u0010g\u001a\u00020\u00032\u0006\u0010h\u001a\u00020\u00032\u0006\u0010i\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u00032\u0006\u0010k\u001a\u00020:H\u0096@¢\u0006\u0002\u0010lJ\u0016\u0010m\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020oH\u0096@¢\u0006\u0002\u0010pJ6\u0010q\u001a\u0002002\u001e\u0010r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t0\b0\b2\u0006\u0010k\u001a\u00020:H\u0096@¢\u0006\u0002\u0010sJ\u000e\u0010t\u001a\u000200H\u0096@¢\u0006\u0002\u0010%J\u0016\u0010u\u001a\u0002002\u0006\u0010v\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010wJ\u0016\u0010x\u001a\u00020\u000f2\u0006\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010yJ\u0016\u0010z\u001a\u00020\u000f2\u0006\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010yJ(\u0010{\u001a\u00020\u000f2\u0006\u0010|\u001a\u00020\n2\b\u0010O\u001a\u0004\u0018\u00010\n2\u0006\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010}J+\u0010~\u001a\u0004\u0018\u00010\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010\n2\u0006\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010}J:\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0\b2\u0007\u0010\u0080\u0001\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010\n2\u0006\u0010k\u001a\u00020:2\u0007\u0010\u0082\u0001\u001a\u00020\u0003H\u0096@¢\u0006\u0003\u0010\u0083\u0001J\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020\nH\u0096@¢\u0006\u0003\u0010\u0087\u0001J \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\bH\u0096@¢\u0006\u0002\u0010%J\"\u0010\u0088\u0001\u001a\u0015\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\b0\u0089\u0001H\u0096@¢\u0006\u0002\u0010%J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0096@¢\u0006\u0002\u0010%J\u0012\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0096@¢\u0006\u0002\u0010%J\u000f\u0010\u008c\u0001\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010%J\u0012\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0096@¢\u0006\u0002\u0010%J\t\u0010\u008f\u0001\u001a\u00020QH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R8\u0010\u0005\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R,\u0010\f\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R4\u0010\u0010\u001a&\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR&\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b#\u0010\u0019R\u0010\u0010&\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006\u0091\u0001"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/LazyPhoneScreen;", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "width", "", "height", "listApps", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/Pair;", "", "", "appCopies", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "canShareAudio", "", "calendarBulkWriter", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "acquire", "<init>", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "getCanShareAudio", "()Z", "Lkotlin/jvm/functions/Function2;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "port", "afterTask", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "acquired", "getAcquired", "built", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastProblem", "unavailable", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "appAccess", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "getAppAccess", "()Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "checkAppAccess", "", "openApp", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "packageName", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "timeoutMs", "", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "action", "uri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareText", "text", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareAudio", "path", "systemAction", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "(Lcom/wangzan101/mika/core/screen/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWheel", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "ref", "snapshotId", "value", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "peek", "screenshotPng", "", "readVisibleText", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "tapRef", "tapXY", "x", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitStable", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "waitFor", "condition", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "otherProfiles", "", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "isProtected", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "empty", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyPhoneScreen implements ScreenPort {
    public static final String PHONE_UNAVAILABLE = "phone_unavailable";
    private final Function1<Continuation<? super ScreenPort>, Object> acquire;
    private final AfterTaskMarks afterTask;
    private final Function1<Continuation<? super List<AppCopy>>, Object> appCopies;
    private final Function2<List<SystemAction.AddCalendarEvent>, Continuation<? super SystemActionResult>, Object> calendarBulkWriter;
    private final boolean canShareAudio;
    private final int height;
    private volatile String lastProblem;
    private final Function1<Continuation<? super List<Pair<String, String>>>, Object> listApps;
    private final Mutex lock;
    private volatile ScreenPort port;
    private final int width;
    public static final int $stable = 8;
    private static final ActionResult.Failed NO_APP_OPEN = new ActionResult.Failed("no_app_open", null, 2, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$appCopies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {WebSocketProtocol.PAYLOAD_SHORT, WebSocketProtocol.PAYLOAD_SHORT}, m = "appCopies", n = {}, s = {})
    static final class C09061 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09061(Continuation<? super C09061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.appCopies(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$awaitAppFree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {71}, m = "awaitAppFree", n = {}, s = {})
    static final class C09071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09071(Continuation<? super C09071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.awaitAppFree(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$awaitChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {106, 106}, m = "awaitChange", n = {}, s = {})
    static final class C09081 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09081(Continuation<? super C09081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.awaitChange(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$back$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {103}, m = "back", n = {}, s = {})
    static final class C09091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09091(Continuation<? super C09091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.back(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$built$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 1}, l = {144, 50}, m = "built", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C09101 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09101(Continuation<? super C09101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.built(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$bulkCalendarInsert$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 1}, l = {79, 80, 80}, m = "bulkCalendarInsert", n = {"events", "events"}, s = {"L$0", "L$0"})
    static final class C09111 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09111(Continuation<? super C09111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.bulkCalendarInsert(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$clearAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {98}, m = "clearAt", n = {}, s = {})
    static final class C09121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09121(Continuation<? super C09121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.clearAt(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$clearText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "clearText", n = {}, s = {})
    static final class C09131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09131(Continuation<? super C09131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.clearText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$doubleTapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {93}, m = "doubleTapRef", n = {}, s = {})
    static final class C09141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09141(Continuation<? super C09141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.doubleTapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$doubleTapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {94}, m = "doubleTapXY", n = {}, s = {})
    static final class C09151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09151(Continuation<? super C09151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.doubleTapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$gesture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {102}, m = "gesture", n = {}, s = {})
    static final class C09161 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09161(Continuation<? super C09161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.gesture(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$idleScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "idleScroll", n = {}, s = {})
    static final class C09171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09171(Continuation<? super C09171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.idleScroll(0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$isProtected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {128}, m = "isProtected", n = {}, s = {})
    static final class C09181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09181(Continuation<? super C09181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.isProtected(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$listApps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {123, 123}, m = "listApps", n = {}, s = {})
    static final class C09191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09191(Continuation<? super C09191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.listApps(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$nextEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 110, 111}, m = "nextEvent", n = {"kind", "packageName", "timeoutMs", "kind", "packageName", "screen", "timeoutMs"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class C09201 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09201(Continuation<? super C09201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.nextEvent(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$openApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0}, l = {66, 66}, m = "openApp", n = {"packageName", "cold"}, s = {"L$0", "Z$0"})
    static final class C09211 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09211(Continuation<? super C09211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.openApp(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$openAppCopy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0}, l = {68, 68}, m = "openAppCopy", n = {"packageName", "userId", "cold"}, s = {"L$0", "I$0", "Z$0"})
    static final class C09221 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09221(Continuation<? super C09221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.openAppCopy(null, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$openLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0}, l = {73, 73}, m = "openLink", n = {"action", "uri", "packageName"}, s = {"L$0", "L$1", "L$2"})
    static final class C09231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09231(Continuation<? super C09231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.openLink(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$otherProfiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {125}, m = "otherProfiles", n = {}, s = {})
    static final class C09241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09241(Continuation<? super C09241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.otherProfiles(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {88}, m = "peek", n = {}, s = {})
    static final class C09251 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09251(Continuation<? super C09251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$pressKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "pressKey", n = {}, s = {})
    static final class C09261 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09261(Continuation<? super C09261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.pressKey(0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "scroll", n = {}, s = {})
    static final class C09271 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09271(Continuation<? super C09271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.scroll(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$setWheel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {83}, m = "setWheel", n = {}, s = {})
    static final class C09281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09281(Continuation<? super C09281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.setWheel(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$shareAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0}, l = {76, 76}, m = "shareAudio", n = {"packageName", "path", "text"}, s = {"L$0", "L$1", "L$2"})
    static final class C09291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09291(Continuation<? super C09291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.shareAudio(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$shareText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0}, l = {74, 74}, m = "shareText", n = {"packageName", "text"}, s = {"L$0", "L$1"})
    static final class C09301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09301(Continuation<? super C09301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.shareText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {87}, m = "snapshot", n = {}, s = {})
    static final class C09311 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09311(Continuation<? super C09311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.snapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {100}, m = "swipe", n = {}, s = {})
    static final class C09321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09321(Continuation<? super C09321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.swipe(0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$systemAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0}, l = {77, 77}, m = "systemAction", n = {"action"}, s = {"L$0"})
    static final class C09331 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09331(Continuation<? super C09331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.systemAction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$systemCommand$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 1, 1}, l = {119, 120, 121}, m = "systemCommand", n = {"command", "command", "screen"}, s = {"L$0", "L$0", "L$1"})
    static final class C09341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09341(Continuation<? super C09341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.systemCommand(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$tapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {91}, m = "tapRef", n = {}, s = {})
    static final class C09351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09351(Continuation<? super C09351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.tapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$tapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {SkinSpec.MAX_SCRIM}, m = "tapXY", n = {}, s = {})
    static final class C09361 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09361(Continuation<? super C09361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.tapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$typeAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {97}, m = "typeAt", n = {}, s = {})
    static final class C09371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09371(Continuation<? super C09371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.typeAt(0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {95}, m = "typeText", n = {}, s = {})
    static final class C09381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09381(Continuation<? super C09381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.typeText(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$waitFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {107}, m = "waitFor", n = {}, s = {})
    static final class C09391 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09391(Continuation<? super C09391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.waitFor(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$waitStable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {}, l = {105}, m = "waitStable", n = {}, s = {})
    static final class C09401 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09401(Continuation<? super C09401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.waitStable(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$watchEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen", f = "LazyPhoneScreen.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {114, 115, 116}, m = "watchEvents", n = {"kind", "packageName", "durationMs", "maxEvents", "kind", "packageName", "screen", "durationMs", "maxEvents"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0", "I$0"})
    static final class C09411 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09411(Continuation<? super C09411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyPhoneScreen.this.watchEvents(null, null, 0L, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazyPhoneScreen(int i, int i2, Function1<? super Continuation<? super List<Pair<String, String>>>, ? extends Object> listApps, Function1<? super Continuation<? super List<AppCopy>>, ? extends Object> appCopies, boolean z, Function2<? super List<SystemAction.AddCalendarEvent>, ? super Continuation<? super SystemActionResult>, ? extends Object> function2, Function1<? super Continuation<? super ScreenPort>, ? extends Object> acquire) {
        Intrinsics.checkNotNullParameter(listApps, "listApps");
        Intrinsics.checkNotNullParameter(appCopies, "appCopies");
        Intrinsics.checkNotNullParameter(acquire, "acquire");
        this.width = i;
        this.height = i2;
        this.listApps = listApps;
        this.appCopies = appCopies;
        this.canShareAudio = z;
        this.calendarBulkWriter = function2;
        this.acquire = acquire;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        this.afterTask = new AfterTaskMarks();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareImage() {
        return ScreenPort.DefaultImpls.getCanShareImage(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return ScreenPort.DefaultImpls.shareImage(this, str, str2, str3, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyPhoneScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$1", f = "LazyPhoneScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super List<? extends AppCopy>>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends AppCopy>> continuation) {
            return invoke2((Continuation<? super List<AppCopy>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<AppCopy>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return CollectionsKt.emptyList();
        }
    }

    public /* synthetic */ LazyPhoneScreen(int i, int i2, Function1 function1, Function1 function2, boolean z, Function2 function3, Function1 function4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, function1, (i3 & 8) != 0 ? new AnonymousClass1(null) : function2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? null : function3, function4);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareAudio() {
        return this.canShareAudio;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return this.afterTask;
    }

    public final boolean getAcquired() {
        return this.port != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen$built$1, java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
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
    public final Object built(Continuation<? super ScreenPort> continuation) throws Throwable {
        ?? c09101;
        ?? r8;
        ScreenPort screenPort;
        ?? r0;
        PhoneUnavailable e;
        ?? r9;
        if (continuation instanceof C09101) {
            C09101 c09102 = (C09101) continuation;
            if ((c09102.label & Integer.MIN_VALUE) != 0) {
                c09102.label -= Integer.MIN_VALUE;
                c09101 = c09102;
            } else {
                c09101 = new C09101(continuation);
            }
        } else {
            c09101 = new C09101(continuation);
        }
        Object obj = c09101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09101.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ?? r10 = this.lock;
                    c09101.L$0 = r10;
                    c09101.label = 1;
                    Object objLock = r10.lock(null, c09101);
                    r8 = r10;
                    if (objLock == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r0 = (Mutex) c09101.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r0 = r0;
                            this.port = (ScreenPort) obj;
                            screenPort = (ScreenPort) obj;
                            r9 = r0;
                        } catch (PhoneUnavailable e2) {
                            e = e2;
                            this.lastProblem = e.getHint();
                            r9 = r0;
                            screenPort = null;
                        } catch (CancellationException e3) {
                            throw e3;
                        }
                        r9.unlock(null);
                        return screenPort;
                    }
                    Mutex mutex = (Mutex) c09101.L$0;
                    ResultKt.throwOnFailure(obj);
                    r8 = mutex;
                }
                screenPort = this.port;
                r9 = r8;
                if (screenPort == null) {
                    try {
                        Function1 function1 = this.acquire;
                        c09101.L$0 = r8;
                        c09101.label = 2;
                        Object objInvoke = function1.invoke(c09101);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r0 = r8;
                        obj = objInvoke;
                        this.port = (ScreenPort) obj;
                        screenPort = (ScreenPort) obj;
                        r9 = r0;
                    } catch (PhoneUnavailable e4) {
                        r0 = r8;
                        e = e4;
                        this.lastProblem = e.getHint();
                        r9 = r0;
                        screenPort = null;
                    } catch (CancellationException e5) {
                        throw e5;
                    }
                }
                r9.unlock(null);
                return screenPort;
            } catch (Throwable th) {
                th = th;
                c09101 = r8;
                c09101.unlock(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final ActionResult.Failed unavailable() {
        return new ActionResult.Failed(PHONE_UNAVAILABLE, this.lastProblem);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        AppAccessPolicy appAccess;
        ScreenPort screenPort = this.port;
        return (screenPort == null || (appAccess = screenPort.getAppAccess()) == null) ? AppAccessPolicy.INSTANCE.getALLOW() : appAccess;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        Object objCheckAppAccess;
        ScreenPort screenPort = this.port;
        return (screenPort == null || (objCheckAppAccess = screenPort.checkAppAccess(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objCheckAppAccess;
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) throws Throwable {
        C09211 c09211;
        ActionResult actionResult;
        if (continuation instanceof C09211) {
            c09211 = (C09211) continuation;
            if ((c09211.label & Integer.MIN_VALUE) != 0) {
                c09211.label -= Integer.MIN_VALUE;
            } else {
                c09211 = new C09211(continuation);
            }
        } else {
            c09211 = new C09211(continuation);
        }
        Object objBuilt = c09211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09211.label;
        if (i != 0) {
            if (i == 1) {
                z = c09211.Z$0;
                str = (String) c09211.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
            return unavailable();
        }
        ResultKt.throwOnFailure(objBuilt);
        c09211.L$0 = str;
        c09211.Z$0 = z;
        c09211.label = 1;
        objBuilt = built(c09211);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenPort screenPort = (ScreenPort) objBuilt;
        if (screenPort != null) {
            c09211.L$0 = null;
            c09211.label = 2;
            objBuilt = screenPort.openApp(str, z, c09211);
            if (objBuilt == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
        }
        return unavailable();
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) throws Throwable {
        C09221 c09221;
        ActionResult actionResult;
        if (continuation instanceof C09221) {
            c09221 = (C09221) continuation;
            if ((c09221.label & Integer.MIN_VALUE) != 0) {
                c09221.label -= Integer.MIN_VALUE;
            } else {
                c09221 = new C09221(continuation);
            }
        } else {
            c09221 = new C09221(continuation);
        }
        Object objBuilt = c09221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c09221.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c09221.Z$0;
                i = c09221.I$0;
                str = (String) c09221.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
            return unavailable();
        }
        ResultKt.throwOnFailure(objBuilt);
        c09221.L$0 = str;
        c09221.I$0 = i;
        c09221.Z$0 = z;
        c09221.label = 1;
        objBuilt = built(c09221);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenPort screenPort = (ScreenPort) objBuilt;
        if (screenPort != null) {
            c09221.L$0 = null;
            c09221.label = 2;
            objBuilt = screenPort.openAppCopy(str, i, z, c09221);
            if (objBuilt == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
        }
        return unavailable();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
        C09071 c09071;
        if (continuation instanceof C09071) {
            c09071 = (C09071) continuation;
            if ((c09071.label & Integer.MIN_VALUE) != 0) {
                c09071.label -= Integer.MIN_VALUE;
            } else {
                c09071 = new C09071(continuation);
            }
        } else {
            c09071 = new C09071(continuation);
        }
        C09071 c09072 = c09071;
        Object objAwaitAppFree = c09072.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09072.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitAppFree);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09072.label = 1;
                objAwaitAppFree = screenPort.awaitAppFree(str, num, j, c09072);
                if (objAwaitAppFree == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return AppWait.Unsupported;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objAwaitAppFree);
        AppWait appWait = (AppWait) objAwaitAppFree;
        if (appWait != null) {
            return appWait;
        }
        return AppWait.Unsupported;
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) throws Throwable {
        C09231 c09231;
        ActionResult actionResult;
        if (continuation instanceof C09231) {
            c09231 = (C09231) continuation;
            if ((c09231.label & Integer.MIN_VALUE) != 0) {
                c09231.label -= Integer.MIN_VALUE;
            } else {
                c09231 = new C09231(continuation);
            }
        } else {
            c09231 = new C09231(continuation);
        }
        Object objBuilt = c09231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09231.label;
        if (i != 0) {
            if (i == 1) {
                str3 = (String) c09231.L$2;
                str2 = (String) c09231.L$1;
                str = (String) c09231.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
            return unavailable();
        }
        ResultKt.throwOnFailure(objBuilt);
        c09231.L$0 = str;
        c09231.L$1 = str2;
        c09231.L$2 = str3;
        c09231.label = 1;
        objBuilt = built(c09231);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenPort screenPort = (ScreenPort) objBuilt;
        if (screenPort != null) {
            c09231.L$0 = null;
            c09231.L$1 = null;
            c09231.L$2 = null;
            c09231.label = 2;
            objBuilt = screenPort.openLink(str, str2, str3, c09231);
            if (objBuilt == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
        }
        return unavailable();
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) throws Throwable {
        C09301 c09301;
        ActionResult actionResult;
        if (continuation instanceof C09301) {
            c09301 = (C09301) continuation;
            if ((c09301.label & Integer.MIN_VALUE) != 0) {
                c09301.label -= Integer.MIN_VALUE;
            } else {
                c09301 = new C09301(continuation);
            }
        } else {
            c09301 = new C09301(continuation);
        }
        Object objBuilt = c09301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09301.label;
        if (i != 0) {
            if (i == 1) {
                str2 = (String) c09301.L$1;
                str = (String) c09301.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
            return unavailable();
        }
        ResultKt.throwOnFailure(objBuilt);
        c09301.L$0 = str;
        c09301.L$1 = str2;
        c09301.label = 1;
        objBuilt = built(c09301);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenPort screenPort = (ScreenPort) objBuilt;
        if (screenPort != null) {
            c09301.L$0 = null;
            c09301.L$1 = null;
            c09301.label = 2;
            objBuilt = screenPort.shareText(str, str2, c09301);
            if (objBuilt == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
        }
        return unavailable();
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) throws Throwable {
        C09291 c09291;
        ActionResult actionResult;
        if (continuation instanceof C09291) {
            c09291 = (C09291) continuation;
            if ((c09291.label & Integer.MIN_VALUE) != 0) {
                c09291.label -= Integer.MIN_VALUE;
            } else {
                c09291 = new C09291(continuation);
            }
        } else {
            c09291 = new C09291(continuation);
        }
        Object objBuilt = c09291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09291.label;
        if (i != 0) {
            if (i == 1) {
                str3 = (String) c09291.L$2;
                str2 = (String) c09291.L$1;
                str = (String) c09291.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
            return unavailable();
        }
        ResultKt.throwOnFailure(objBuilt);
        c09291.L$0 = str;
        c09291.L$1 = str2;
        c09291.L$2 = str3;
        c09291.label = 1;
        objBuilt = built(c09291);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenPort screenPort = (ScreenPort) objBuilt;
        if (screenPort != null) {
            c09291.L$0 = null;
            c09291.L$1 = null;
            c09291.L$2 = null;
            c09291.label = 2;
            objBuilt = screenPort.shareAudio(str, str2, str3, c09291);
            if (objBuilt == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionResult = (ActionResult) objBuilt;
            if (actionResult != null) {
                return actionResult;
            }
        }
        return unavailable();
    }

    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) throws Throwable {
        C09331 c09331;
        SystemActionResult systemActionResult;
        if (continuation instanceof C09331) {
            c09331 = (C09331) continuation;
            if ((c09331.label & Integer.MIN_VALUE) != 0) {
                c09331.label -= Integer.MIN_VALUE;
            } else {
                c09331 = new C09331(continuation);
            }
        } else {
            c09331 = new C09331(continuation);
        }
        Object objBuilt = c09331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09331.label;
        if (i != 0) {
            if (i == 1) {
                systemAction = (SystemAction) c09331.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            systemActionResult = (SystemActionResult) objBuilt;
            if (systemActionResult != null) {
                return systemActionResult;
            }
            return new SystemActionResult(unavailable(), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        ResultKt.throwOnFailure(objBuilt);
        c09331.L$0 = systemAction;
        c09331.label = 1;
        objBuilt = built(c09331);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenPort screenPort = (ScreenPort) objBuilt;
        if (screenPort != null) {
            c09331.L$0 = null;
            c09331.label = 2;
            objBuilt = screenPort.systemAction(systemAction, c09331);
            if (objBuilt == coroutine_suspended) {
                return coroutine_suspended;
            }
            systemActionResult = (SystemActionResult) objBuilt;
            if (systemActionResult != null) {
                return systemActionResult;
            }
        }
        return new SystemActionResult(unavailable(), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) throws Throwable {
        C09111 c09111;
        ScreenPort screenPort;
        if (continuation instanceof C09111) {
            c09111 = (C09111) continuation;
            if ((c09111.label & Integer.MIN_VALUE) != 0) {
                c09111.label -= Integer.MIN_VALUE;
            } else {
                c09111 = new C09111(continuation);
            }
        } else {
            c09111 = new C09111(continuation);
        }
        Object objInvoke = c09111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09111.label;
        if (i != 0) {
            if (i == 1) {
                list = (List) c09111.L$0;
                ResultKt.throwOnFailure(objInvoke);
            } else if (i == 2) {
                list = (List) c09111.L$0;
                ResultKt.throwOnFailure(objInvoke);
                screenPort = (ScreenPort) objInvoke;
                if (screenPort == null) {
                    return new SystemActionResult(unavailable(), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                }
                c09111.L$0 = null;
                c09111.label = 3;
                objInvoke = screenPort.bulkCalendarInsert(list, c09111);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return (SystemActionResult) objInvoke;
        }
        ResultKt.throwOnFailure(objInvoke);
        Function2<List<SystemAction.AddCalendarEvent>, Continuation<? super SystemActionResult>, Object> function2 = this.calendarBulkWriter;
        if (function2 != null) {
            c09111.L$0 = list;
            c09111.label = 1;
            objInvoke = function2.invoke(list, c09111);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        c09111.L$0 = list;
        c09111.label = 2;
        objInvoke = built(c09111);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        screenPort = (ScreenPort) objInvoke;
        if (screenPort == null) {
            return new SystemActionResult(unavailable(), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        c09111.L$0 = null;
        c09111.label = 3;
        objInvoke = screenPort.bulkCalendarInsert(list, c09111);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (SystemActionResult) objInvoke;
        SystemActionResult systemActionResult = (SystemActionResult) objInvoke;
        if (systemActionResult != null) {
            return systemActionResult;
        }
        c09111.L$0 = list;
        c09111.label = 2;
        objInvoke = built(c09111);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        screenPort = (ScreenPort) objInvoke;
        if (screenPort == null) {
            return new SystemActionResult(unavailable(), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        c09111.L$0 = null;
        c09111.label = 3;
        objInvoke = screenPort.bulkCalendarInsert(list, c09111);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (SystemActionResult) objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
        C09281 c09281;
        if (continuation instanceof C09281) {
            c09281 = (C09281) continuation;
            if ((c09281.label & Integer.MIN_VALUE) != 0) {
                c09281.label -= Integer.MIN_VALUE;
            } else {
                c09281 = new C09281(continuation);
            }
        } else {
            c09281 = new C09281(continuation);
        }
        Object wheel = c09281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09281.label;
        if (i == 0) {
            ResultKt.throwOnFailure(wheel);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09281.label = 1;
                wheel = screenPort.setWheel(str, str2, str3, c09281);
                if (wheel == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "no_app_open", null, 64, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(wheel);
        WheelOutcome wheelOutcome = (WheelOutcome) wheel;
        if (wheelOutcome != null) {
            return wheelOutcome;
        }
        return new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "no_app_open", null, 64, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        C09311 c09311;
        if (continuation instanceof C09311) {
            c09311 = (C09311) continuation;
            if ((c09311.label & Integer.MIN_VALUE) != 0) {
                c09311.label -= Integer.MIN_VALUE;
            } else {
                c09311 = new C09311(continuation);
            }
        } else {
            c09311 = new C09311(continuation);
        }
        Object objSnapshot = c09311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09311.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSnapshot);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09311.label = 1;
                objSnapshot = screenPort.snapshot(c09311);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return empty();
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSnapshot);
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objSnapshot;
        if (screenSnapshot != null) {
            return screenSnapshot;
        }
        return empty();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        C09251 c09251;
        if (continuation instanceof C09251) {
            c09251 = (C09251) continuation;
            if ((c09251.label & Integer.MIN_VALUE) != 0) {
                c09251.label -= Integer.MIN_VALUE;
            } else {
                c09251 = new C09251(continuation);
            }
        } else {
            c09251 = new C09251(continuation);
        }
        Object objPeek = c09251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09251.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09251.label = 1;
                objPeek = screenPort.peek(c09251);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return empty();
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objPeek);
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (screenSnapshot != null) {
            return screenSnapshot;
        }
        return empty();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.screenshotPng(continuation);
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.readVisibleText(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C09351 c09351;
        if (continuation instanceof C09351) {
            c09351 = (C09351) continuation;
            if ((c09351.label & Integer.MIN_VALUE) != 0) {
                c09351.label -= Integer.MIN_VALUE;
            } else {
                c09351 = new C09351(continuation);
            }
        } else {
            c09351 = new C09351(continuation);
        }
        Object objTapRef = c09351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09351.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTapRef);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09351.label = 1;
                objTapRef = screenPort.tapRef(str, str2, c09351);
                if (objTapRef == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTapRef);
        ActionResult actionResult = (ActionResult) objTapRef;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        C09361 c09361;
        if (continuation instanceof C09361) {
            c09361 = (C09361) continuation;
            if ((c09361.label & Integer.MIN_VALUE) != 0) {
                c09361.label -= Integer.MIN_VALUE;
            } else {
                c09361 = new C09361(continuation);
            }
        } else {
            c09361 = new C09361(continuation);
        }
        Object objTapXY = c09361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c09361.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objTapXY);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09361.label = 1;
                objTapXY = screenPort.tapXY(i, i2, c09361);
                if (objTapXY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTapXY);
        ActionResult actionResult = (ActionResult) objTapXY;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C09141 c09141;
        if (continuation instanceof C09141) {
            c09141 = (C09141) continuation;
            if ((c09141.label & Integer.MIN_VALUE) != 0) {
                c09141.label -= Integer.MIN_VALUE;
            } else {
                c09141 = new C09141(continuation);
            }
        } else {
            c09141 = new C09141(continuation);
        }
        Object objDoubleTapRef = c09141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09141.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDoubleTapRef);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09141.label = 1;
                objDoubleTapRef = screenPort.doubleTapRef(str, str2, c09141);
                if (objDoubleTapRef == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDoubleTapRef);
        ActionResult actionResult = (ActionResult) objDoubleTapRef;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        C09151 c09151;
        if (continuation instanceof C09151) {
            c09151 = (C09151) continuation;
            if ((c09151.label & Integer.MIN_VALUE) != 0) {
                c09151.label -= Integer.MIN_VALUE;
            } else {
                c09151 = new C09151(continuation);
            }
        } else {
            c09151 = new C09151(continuation);
        }
        Object objDoubleTapXY = c09151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c09151.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objDoubleTapXY);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09151.label = 1;
                objDoubleTapXY = screenPort.doubleTapXY(i, i2, c09151);
                if (objDoubleTapXY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDoubleTapXY);
        ActionResult actionResult = (ActionResult) objDoubleTapXY;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        C09381 c09381;
        if (continuation instanceof C09381) {
            c09381 = (C09381) continuation;
            if ((c09381.label & Integer.MIN_VALUE) != 0) {
                c09381.label -= Integer.MIN_VALUE;
            } else {
                c09381 = new C09381(continuation);
            }
        } else {
            c09381 = new C09381(continuation);
        }
        Object objTypeText = c09381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTypeText);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09381.label = 1;
                objTypeText = screenPort.typeText(str, str2, str3, c09381);
                if (objTypeText == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTypeText);
        ActionResult actionResult = (ActionResult) objTypeText;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
        C09131 c09131;
        if (continuation instanceof C09131) {
            c09131 = (C09131) continuation;
            if ((c09131.label & Integer.MIN_VALUE) != 0) {
                c09131.label -= Integer.MIN_VALUE;
            } else {
                c09131 = new C09131(continuation);
            }
        } else {
            c09131 = new C09131(continuation);
        }
        Object objClearText = c09131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09131.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objClearText);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09131.label = 1;
                objClearText = screenPort.clearText(str, str2, c09131);
                if (objClearText == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objClearText);
        ActionResult actionResult = (ActionResult) objClearText;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
        C09371 c09371;
        if (continuation instanceof C09371) {
            c09371 = (C09371) continuation;
            if ((c09371.label & Integer.MIN_VALUE) != 0) {
                c09371.label -= Integer.MIN_VALUE;
            } else {
                c09371 = new C09371(continuation);
            }
        } else {
            c09371 = new C09371(continuation);
        }
        Object objTypeAt = c09371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c09371.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objTypeAt);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09371.label = 1;
                objTypeAt = screenPort.typeAt(i, i2, str, c09371);
                if (objTypeAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTypeAt);
        ActionResult actionResult = (ActionResult) objTypeAt;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
        C09121 c09121;
        if (continuation instanceof C09121) {
            c09121 = (C09121) continuation;
            if ((c09121.label & Integer.MIN_VALUE) != 0) {
                c09121.label -= Integer.MIN_VALUE;
            } else {
                c09121 = new C09121(continuation);
            }
        } else {
            c09121 = new C09121(continuation);
        }
        Object objClearAt = c09121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c09121.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objClearAt);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09121.label = 1;
                objClearAt = screenPort.clearAt(i, i2, c09121);
                if (objClearAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objClearAt);
        ActionResult actionResult = (ActionResult) objClearAt;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
        C09271 c09271;
        if (continuation instanceof C09271) {
            c09271 = (C09271) continuation;
            if ((c09271.label & Integer.MIN_VALUE) != 0) {
                c09271.label -= Integer.MIN_VALUE;
            } else {
                c09271 = new C09271(continuation);
            }
        } else {
            c09271 = new C09271(continuation);
        }
        Object objScroll = c09271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09271.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objScroll);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09271.label = 1;
                objScroll = screenPort.scroll(str, str2, z, c09271);
                if (objScroll == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objScroll);
        ActionResult actionResult = (ActionResult) objScroll;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
        C09321 c09321;
        if (continuation instanceof C09321) {
            c09321 = (C09321) continuation;
            if ((c09321.label & Integer.MIN_VALUE) != 0) {
                c09321.label -= Integer.MIN_VALUE;
            } else {
                c09321 = new C09321(continuation);
            }
        } else {
            c09321 = new C09321(continuation);
        }
        C09321 c09322 = c09321;
        Object objSwipe = c09322.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c09322.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objSwipe);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09322.label = 1;
                objSwipe = screenPort.swipe(i, i2, i3, i4, j, c09322);
                if (objSwipe == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSwipe);
        ActionResult actionResult = (ActionResult) objSwipe;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
        C09171 c09171;
        boolean zBooleanValue;
        if (continuation instanceof C09171) {
            c09171 = (C09171) continuation;
            if ((c09171.label & Integer.MIN_VALUE) != 0) {
                c09171.label -= Integer.MIN_VALUE;
            } else {
                c09171 = new C09171(continuation);
            }
        } else {
            c09171 = new C09171(continuation);
        }
        Object objIdleScroll = c09171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09171.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objIdleScroll);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09171.label = 1;
                objIdleScroll = screenPort.idleScroll(d, c09171);
                if (objIdleScroll == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objIdleScroll);
        zBooleanValue = ((Boolean) objIdleScroll).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
        C09161 c09161;
        if (continuation instanceof C09161) {
            c09161 = (C09161) continuation;
            if ((c09161.label & Integer.MIN_VALUE) != 0) {
                c09161.label -= Integer.MIN_VALUE;
            } else {
                c09161 = new C09161(continuation);
            }
        } else {
            c09161 = new C09161(continuation);
        }
        Object objGesture = c09161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09161.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objGesture);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09161.label = 1;
                objGesture = screenPort.gesture(list, j, c09161);
                if (objGesture == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objGesture);
        ActionResult actionResult = (ActionResult) objGesture;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        C09091 c09091;
        if (continuation instanceof C09091) {
            c09091 = (C09091) continuation;
            if ((c09091.label & Integer.MIN_VALUE) != 0) {
                c09091.label -= Integer.MIN_VALUE;
            } else {
                c09091 = new C09091(continuation);
            }
        } else {
            c09091 = new C09091(continuation);
        }
        Object objBack = c09091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09091.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBack);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09091.label = 1;
                objBack = screenPort.back(c09091);
                if (objBack == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objBack);
        ActionResult actionResult = (ActionResult) objBack;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object pressKey(int i, Continuation<? super ActionResult> continuation) {
        C09261 c09261;
        if (continuation instanceof C09261) {
            c09261 = (C09261) continuation;
            if ((c09261.label & Integer.MIN_VALUE) != 0) {
                c09261.label -= Integer.MIN_VALUE;
            } else {
                c09261 = new C09261(continuation);
            }
        } else {
            c09261 = new C09261(continuation);
        }
        Object objPressKey = c09261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c09261.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPressKey);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09261.label = 1;
                objPressKey = screenPort.pressKey(i, c09261);
                if (objPressKey == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_APP_OPEN;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objPressKey);
        ActionResult actionResult = (ActionResult) objPressKey;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_APP_OPEN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitStable(long j, Continuation<? super Boolean> continuation) {
        C09401 c09401;
        if (continuation instanceof C09401) {
            c09401 = (C09401) continuation;
            if ((c09401.label & Integer.MIN_VALUE) != 0) {
                c09401.label -= Integer.MIN_VALUE;
            } else {
                c09401 = new C09401(continuation);
            }
        } else {
            c09401 = new C09401(continuation);
        }
        Object objWaitStable = c09401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09401.label;
        boolean zBooleanValue = true;
        if (i == 0) {
            ResultKt.throwOnFailure(objWaitStable);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09401.label = 1;
                objWaitStable = screenPort.waitStable(j, c09401);
                if (objWaitStable == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWaitStable);
        zBooleanValue = ((Boolean) objWaitStable).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitChange(long j, Continuation<? super Boolean> continuation) {
        C09081 c09081;
        if (continuation instanceof C09081) {
            c09081 = (C09081) continuation;
            if ((c09081.label & Integer.MIN_VALUE) != 0) {
                c09081.label -= Integer.MIN_VALUE;
            } else {
                c09081 = new C09081(continuation);
            }
        } else {
            c09081 = new C09081(continuation);
        }
        Object objAwaitChange = c09081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09081.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwaitChange);
                return Boxing.boxBoolean(((Boolean) objAwaitChange).booleanValue());
            }
            if (i == 2) {
                ResultKt.throwOnFailure(objAwaitChange);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objAwaitChange);
        ScreenPort screenPort = this.port;
        if (screenPort == null) {
            c09081.label = 2;
            objAwaitChange = ScreenPort.DefaultImpls.awaitChange(this, j, c09081);
            return objAwaitChange == coroutine_suspended ? coroutine_suspended : objAwaitChange;
        }
        c09081.label = 1;
        objAwaitChange = screenPort.awaitChange(j, c09081);
        if (objAwaitChange == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Boxing.boxBoolean(((Boolean) objAwaitChange).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
        C09391 c09391;
        boolean zBooleanValue;
        if (continuation instanceof C09391) {
            c09391 = (C09391) continuation;
            if ((c09391.label & Integer.MIN_VALUE) != 0) {
                c09391.label -= Integer.MIN_VALUE;
            } else {
                c09391 = new C09391(continuation);
            }
        } else {
            c09391 = new C09391(continuation);
        }
        C09391 c09392 = c09391;
        Object objWaitFor = c09392.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09392.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWaitFor);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09392.label = 1;
                objWaitFor = screenPort.waitFor(str, str2, j, c09392);
                if (objWaitFor == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWaitFor);
        zBooleanValue = ((Boolean) objWaitFor).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) throws Throwable {
        C09201 c09201;
        ScreenPort screenPort;
        ScreenPort screenPort2;
        String str3;
        String str4;
        long j2;
        if (continuation instanceof C09201) {
            c09201 = (C09201) continuation;
            if ((c09201.label & Integer.MIN_VALUE) != 0) {
                c09201.label -= Integer.MIN_VALUE;
            } else {
                c09201 = new C09201(continuation);
            }
        } else {
            c09201 = new C09201(continuation);
        }
        C09201 c09202 = c09201;
        Object objBuilt = c09202.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09202.label;
        if (i != 0) {
            if (i == 1) {
                j = c09202.J$0;
                str2 = (String) c09202.L$1;
                str = (String) c09202.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else if (i == 2) {
                j2 = c09202.J$0;
                screenPort2 = (ScreenPort) c09202.L$2;
                str4 = (String) c09202.L$1;
                str3 = (String) c09202.L$0;
                ResultKt.throwOnFailure(objBuilt);
                long j3 = j2;
                screenPort = screenPort2;
                str2 = str4;
                str = str3;
                j = j3;
                c09202.L$0 = null;
                c09202.L$1 = null;
                c09202.L$2 = null;
                c09202.label = 3;
                objBuilt = screenPort.nextEvent(str, str2, j, c09202);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            return objBuilt;
        }
        ResultKt.throwOnFailure(objBuilt);
        c09202.L$0 = str;
        c09202.L$1 = str2;
        c09202.J$0 = j;
        c09202.label = 1;
        objBuilt = built(c09202);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        screenPort = (ScreenPort) objBuilt;
        if (screenPort == null) {
            return null;
        }
        if (!Intrinsics.areEqual(str, "notification")) {
            AndroidScreen androidScreen = screenPort instanceof AndroidScreen ? (AndroidScreen) screenPort : null;
            if (androidScreen != null) {
                c09202.L$0 = str;
                c09202.L$1 = str2;
                c09202.L$2 = screenPort;
                c09202.J$0 = j;
                c09202.label = 2;
                if (androidScreen.ensureDisplay(c09202) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str5 = str2;
                screenPort2 = screenPort;
                long j4 = j;
                str3 = str;
                str4 = str5;
                j2 = j4;
                long j5 = j2;
                screenPort = screenPort2;
                str2 = str4;
                str = str3;
                j = j5;
            }
        }
        c09202.L$0 = null;
        c09202.L$1 = null;
        c09202.L$2 = null;
        c09202.label = 3;
        objBuilt = screenPort.nextEvent(str, str2, j, c09202);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objBuilt;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf A[PHI: r1
  0x00cf: PHI (r1v5 java.lang.Object) = (r1v4 java.lang.Object), (r1v1 java.lang.Object) binds: [B:39:0x00cc, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) throws Throwable {
        C09411 c09411;
        String str3;
        String str4;
        long j2;
        int i2;
        Object objBuilt;
        ScreenPort screenPort;
        long j3;
        String str5;
        String str6;
        ScreenPort screenPort2;
        int i3;
        if (continuation instanceof C09411) {
            c09411 = (C09411) continuation;
            if ((c09411.label & Integer.MIN_VALUE) != 0) {
                c09411.label -= Integer.MIN_VALUE;
            } else {
                c09411 = new C09411(continuation);
            }
        } else {
            c09411 = new C09411(continuation);
        }
        Object objWatchEvents = c09411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c09411.label;
        if (i4 != 0) {
            if (i4 == 1) {
                int i5 = c09411.I$0;
                j2 = c09411.J$0;
                str4 = (String) c09411.L$1;
                String str7 = (String) c09411.L$0;
                ResultKt.throwOnFailure(objWatchEvents);
                i2 = i5;
                objBuilt = objWatchEvents;
                str3 = str7;
            } else if (i4 == 2) {
                i3 = c09411.I$0;
                j3 = c09411.J$0;
                screenPort2 = (ScreenPort) c09411.L$2;
                str6 = (String) c09411.L$1;
                str5 = (String) c09411.L$0;
                ResultKt.throwOnFailure(objWatchEvents);
                i2 = i3;
                screenPort = screenPort2;
                c09411.L$0 = null;
                c09411.L$1 = null;
                c09411.L$2 = null;
                c09411.label = 3;
                objWatchEvents = screenPort.watchEvents(str5, str6, j3, i2, c09411);
                if (objWatchEvents == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWatchEvents);
            }
            return objWatchEvents;
        }
        ResultKt.throwOnFailure(objWatchEvents);
        str3 = str;
        c09411.L$0 = str3;
        str4 = str2;
        c09411.L$1 = str4;
        j2 = j;
        c09411.J$0 = j2;
        i2 = i;
        c09411.I$0 = i2;
        c09411.label = 1;
        objBuilt = built(c09411);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        screenPort = (ScreenPort) objBuilt;
        if (screenPort == null) {
            return CollectionsKt.emptyList();
        }
        if (!Intrinsics.areEqual(str3, "notification")) {
            AndroidScreen androidScreen = screenPort instanceof AndroidScreen ? (AndroidScreen) screenPort : null;
            if (androidScreen != null) {
                c09411.L$0 = str3;
                c09411.L$1 = str4;
                c09411.L$2 = screenPort;
                c09411.J$0 = j2;
                c09411.I$0 = i2;
                c09411.label = 2;
                if (androidScreen.ensureDisplay(c09411) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j3 = j2;
                str5 = str3;
                str6 = str4;
                screenPort2 = screenPort;
                i3 = i2;
                i2 = i3;
                screenPort = screenPort2;
            }
            c09411.L$0 = null;
            c09411.L$1 = null;
            c09411.L$2 = null;
            c09411.label = 3;
            objWatchEvents = screenPort.watchEvents(str5, str6, j3, i2, c09411);
            if (objWatchEvents == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objWatchEvents;
        }
        j3 = j2;
        str5 = str3;
        str6 = str4;
        c09411.L$0 = null;
        c09411.L$1 = null;
        c09411.L$2 = null;
        c09411.label = 3;
        objWatchEvents = screenPort.watchEvents(str5, str6, j3, i2, c09411);
        if (objWatchEvents == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objWatchEvents;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) throws Throwable {
        C09341 c09341;
        AndroidScreen androidScreen;
        if (continuation instanceof C09341) {
            c09341 = (C09341) continuation;
            if ((c09341.label & Integer.MIN_VALUE) != 0) {
                c09341.label -= Integer.MIN_VALUE;
            } else {
                c09341 = new C09341(continuation);
            }
        } else {
            c09341 = new C09341(continuation);
        }
        Object objBuilt = c09341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09341.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) c09341.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else if (i == 2) {
                androidScreen = (AndroidScreen) c09341.L$1;
                str = (String) c09341.L$0;
                ResultKt.throwOnFailure(objBuilt);
                c09341.L$0 = null;
                c09341.L$1 = null;
                c09341.label = 3;
                objBuilt = androidScreen.systemCommand(str, c09341);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            return objBuilt;
        }
        ResultKt.throwOnFailure(objBuilt);
        c09341.L$0 = str;
        c09341.label = 1;
        objBuilt = built(c09341);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        androidScreen = objBuilt instanceof AndroidScreen ? (AndroidScreen) objBuilt : null;
        if (androidScreen == null) {
            return null;
        }
        c09341.L$0 = str;
        c09341.L$1 = androidScreen;
        c09341.label = 2;
        if (androidScreen.ensureDisplay(c09341) == coroutine_suspended) {
            return coroutine_suspended;
        }
        c09341.L$0 = null;
        c09341.L$1 = null;
        c09341.label = 3;
        objBuilt = androidScreen.systemCommand(str, c09341);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objBuilt;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x005a A[PHI: r6
  0x005a: PHI (r6v7 java.lang.Object) = (r6v4 java.lang.Object), (r6v1 java.lang.Object) binds: [B:26:0x0057, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        C09191 c09191;
        if (continuation instanceof C09191) {
            c09191 = (C09191) continuation;
            if ((c09191.label & Integer.MIN_VALUE) != 0) {
                c09191.label -= Integer.MIN_VALUE;
            } else {
                c09191 = new C09191(continuation);
            }
        } else {
            c09191 = new C09191(continuation);
        }
        Object objListApps = c09191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09191.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objListApps);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objListApps);
            }
            return objListApps;
        }
        ResultKt.throwOnFailure(objListApps);
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            c09191.label = 1;
            objListApps = screenPort.listApps(c09191);
            if (objListApps == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Function1<Continuation<? super List<Pair<String, String>>>, Object> function1 = this.listApps;
        c09191.label = 2;
        objListApps = function1.invoke(c09191);
        if (objListApps == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objListApps;
        List list = (List) objListApps;
        if (list != null) {
            return list;
        }
        Function1<Continuation<? super List<Pair<String, String>>>, Object> function2 = this.listApps;
        c09191.label = 2;
        objListApps = function2.invoke(c09191);
        if (objListApps == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objListApps;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        C09241 c09241;
        if (continuation instanceof C09241) {
            c09241 = (C09241) continuation;
            if ((c09241.label & Integer.MIN_VALUE) != 0) {
                c09241.label -= Integer.MIN_VALUE;
            } else {
                c09241 = new C09241(continuation);
            }
        } else {
            c09241 = new C09241(continuation);
        }
        Object objOtherProfiles = c09241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09241.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOtherProfiles);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09241.label = 1;
                objOtherProfiles = screenPort.otherProfiles(c09241);
                if (objOtherProfiles == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return MapsKt.emptyMap();
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objOtherProfiles);
        Map map = (Map) objOtherProfiles;
        if (map != null) {
            return map;
        }
        return MapsKt.emptyMap();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x005a A[PHI: r6
  0x005a: PHI (r6v7 java.lang.Object) = (r6v4 java.lang.Object), (r6v1 java.lang.Object) binds: [B:26:0x0057, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        C09061 c09061;
        if (continuation instanceof C09061) {
            c09061 = (C09061) continuation;
            if ((c09061.label & Integer.MIN_VALUE) != 0) {
                c09061.label -= Integer.MIN_VALUE;
            } else {
                c09061 = new C09061(continuation);
            }
        } else {
            c09061 = new C09061(continuation);
        }
        Object objAppCopies = c09061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09061.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAppCopies);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAppCopies);
            }
            return objAppCopies;
        }
        ResultKt.throwOnFailure(objAppCopies);
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            c09061.label = 1;
            objAppCopies = screenPort.appCopies(c09061);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Function1<Continuation<? super List<AppCopy>>, Object> function1 = this.appCopies;
        c09061.label = 2;
        objAppCopies = function1.invoke(c09061);
        if (objAppCopies == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objAppCopies;
        List list = (List) objAppCopies;
        if (list != null) {
            return list;
        }
        Function1<Continuation<? super List<AppCopy>>, Object> function2 = this.appCopies;
        c09061.label = 2;
        objAppCopies = function2.invoke(c09061);
        if (objAppCopies == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objAppCopies;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.checkScreen(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        C09181 c09181;
        boolean zBooleanValue;
        if (continuation instanceof C09181) {
            c09181 = (C09181) continuation;
            if ((c09181.label & Integer.MIN_VALUE) != 0) {
                c09181.label -= Integer.MIN_VALUE;
            } else {
                c09181 = new C09181(continuation);
            }
        } else {
            c09181 = new C09181(continuation);
        }
        Object objIsProtected = c09181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09181.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objIsProtected);
            ScreenPort screenPort = this.port;
            if (screenPort != null) {
                c09181.label = 1;
                objIsProtected = screenPort.isProtected(c09181);
                if (objIsProtected == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objIsProtected);
        zBooleanValue = ((Boolean) objIsProtected).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        ScreenPort screenPort = this.port;
        if (screenPort != null) {
            return screenPort.frameGrid(continuation);
        }
        return null;
    }

    private final ScreenSnapshot empty() {
        return new ScreenSnapshot(NodeIdsKt.snapshotId(), null, CollectionsKt.emptyList(), this.width, this.height, false, false, false, null, null, null, null, null, 8032, null);
    }
}
