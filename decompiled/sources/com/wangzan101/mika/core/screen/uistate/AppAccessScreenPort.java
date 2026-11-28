package com.wangzan101.mika.core.screen.uistate;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: AppAccessScreenPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u009c\u00012\u00020\u0001:\u0004\u009b\u0001\u009c\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012$\u0010\u0005\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\rH\u0002J8\u0010 \u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u001f\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0002\u0010#J,\u0010$\u001a\u00020%2\u001c\u0010&\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0082@¢\u0006\u0002\u0010'J2\u0010(\u001a\u0002H)\"\u0004\b\u0000\u0010)2\u001c\u0010*\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H)0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006H\u0082@¢\u0006\u0002\u0010'J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\tH\u0002J\u000e\u0010-\u001a\u00020%H\u0096@¢\u0006\u0002\u0010\u001bJ\u000e\u0010.\u001a\u00020%H\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u0010/\u001a\u0004\u0018\u000100H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u00101\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u00103\u001a\u0004\u0018\u000104H\u0096@¢\u0006\u0002\u0010\u001bJ\u000e\u00105\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u00106\u001a\u0004\u0018\u000107H\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010<J\u001e\u0010=\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0096@¢\u0006\u0002\u0010AJ\u001e\u0010B\u001a\u0002092\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010<J\u001e\u0010C\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0096@¢\u0006\u0002\u0010AJ*\u0010D\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\t2\u0006\u0010E\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010FJ\"\u0010G\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010<J&\u0010H\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\u0006\u0010E\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010IJ\u001e\u0010J\u001a\u0002092\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0096@¢\u0006\u0002\u0010AJ*\u0010K\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\t2\u0006\u0010L\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010MJ6\u0010N\u001a\u0002092\u0006\u0010O\u001a\u00020?2\u0006\u0010P\u001a\u00020?2\u0006\u0010Q\u001a\u00020?2\u0006\u0010R\u001a\u00020?2\u0006\u0010S\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010TJ\u0016\u0010U\u001a\u00020\r2\u0006\u0010V\u001a\u00020WH\u0096@¢\u0006\u0002\u0010XJ6\u0010Y\u001a\u0002092\u001e\u0010Z\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?0[0\b0\b2\u0006\u0010S\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\\J\u000e\u0010]\u001a\u000209H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010^\u001a\u0002092\u0006\u0010_\u001a\u00020?H\u0096@¢\u0006\u0002\u0010`J&\u0010a\u001a\u00020b2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010c\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010FJ\u0016\u0010d\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010fJ\u0016\u0010g\u001a\u00020\r2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010fJ(\u0010h\u001a\u00020\r2\u0006\u0010i\u001a\u00020\t2\b\u0010c\u001a\u0004\u0018\u00010\t2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010jJ*\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010m\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010jJ6\u0010n\u001a\b\u0012\u0004\u0012\u00020l0\b2\u0006\u0010m\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010S\u001a\u00020\u00102\u0006\u0010o\u001a\u00020?H\u0096@¢\u0006\u0002\u0010pJ\u001e\u0010q\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010r\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010sJ&\u0010t\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010u\u001a\u00020?2\u0006\u0010r\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010vJ\u001e\u0010w\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010E\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010<J(\u0010{\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010|\u001a\u00020\t2\b\u0010E\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010FJ(\u0010\u007f\u001a\u0002092\u0006\u0010,\u001a\u00020\t2\u0006\u0010|\u001a\u00020\t2\b\u0010E\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010FJ/\u0010\u0080\u0001\u001a\u0002092\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\t2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\t2\b\u0010,\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0002\u0010FJ+\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0006\u0010,\u001a\u00020\t2\b\u0010u\u001a\u0004\u0018\u00010?2\u0006\u0010e\u001a\u00020\u0010H\u0096@¢\u0006\u0003\u0010\u0085\u0001J\u001b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010\u0081\u0001\u001a\u00030\u0088\u0001H\u0096@¢\u0006\u0003\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020\tH\u0096@¢\u0006\u0003\u0010\u008d\u0001J!\u0010\u008e\u0001\u001a\u00030\u0087\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010\bH\u0096@¢\u0006\u0003\u0010\u0091\u0001J!\u0010\u0092\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0[0\bH\u0096@¢\u0006\u0002\u0010\u001bJ\"\u0010\u0093\u0001\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0094\u0001H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\bH\u0096@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R.\u0010\u0005\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010x\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0014\u0010}\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b~\u0010zR\u001a\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort;", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "inner", "appAccess", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "packages", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "", "protectedUi", "Lkotlin/Function0;", "", "ownPackage", "windowToken", "", "clock", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getAppAccess", "()Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "Lkotlin/jvm/functions/Function1;", "verified", "Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort$Verified;", "checkAppAccess", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stillVerified", "state", "Lcom/wangzan101/mika/core/device/access/AppAccessState;", "guarded", "verify", "found", HelperHandoff.KEY_TOKEN, "(Lcom/wangzan101/mika/core/device/access/AppAccessState;Ljava/util/List;ZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observed", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "read", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UiStates.CHECKED, ExifInterface.GPS_DIRECTION_TRUE, "body", "target", "packageName", "snapshot", "peek", "screenshotPng", "", "readVisibleText", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "isProtected", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "tapRef", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWheel", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "value", "waitStable", "timeoutMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "waitFor", "condition", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareText", "canShareAudio", "getCanShareAudio", "()Z", "shareAudio", "path", "canShareImage", "getCanShareImage", "shareImage", "openLink", "action", "uri", "awaitAppFree", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemAction", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "(Lcom/wangzan101/mika/core/screen/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listApps", "otherProfiles", "", "appCopies", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "afterTask", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "Verified", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppAccessScreenPort implements ScreenPort {
    public static final long CHECK_TTL_MS = 1000;
    public static final long RETRY_MS = 100;
    private final AppAccessPolicy appAccess;
    private final Function0<Long> clock;
    private final ScreenPort inner;
    private final String ownPackage;
    private final Function1<Continuation<? super List<String>>, Object> packages;
    private final Function0<Boolean> protectedUi;
    private volatile Verified verified;
    private final Function0<Long> windowToken;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$checkAppAccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {0, 0}, l = {39, 39}, m = "checkAppAccess", n = {HelperHandoff.KEY_TOKEN, "guarded"}, s = {"L$0", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppAccessScreenPort.this.checkAppAccess(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$checked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {0, 2}, l = {SkinSpec.DEFAULT_SCRIM, 83, 84}, m = UiStates.CHECKED, n = {"body", "value"}, s = {"L$0", "L$0"})
    static final class C14371<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14371(Continuation<? super C14371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppAccessScreenPort.this.checked(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$observed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {1, 1, 2, 2, 2, 3}, l = {73, 76, 77, 77}, m = "observed", n = {HelperHandoff.KEY_TOKEN, "guarded", HelperHandoff.KEY_TOKEN, "snap", "guarded", "snap"}, s = {"L$0", "Z$0", "L$0", "L$1", "Z$0", "L$0"})
    static final class C14471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14471(Continuation<? super C14471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppAccessScreenPort.this.observed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$verify$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort", f = "AppAccessScreenPort.kt", i = {0, 0, 1, 1, 1}, l = {55, 57}, m = "verify", n = {"s", "guarded", "s", "t", "guarded"}, s = {"L$0", "Z$0", "L$0", "L$1", "Z$0"})
    static final class C14601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14601(Continuation<? super C14601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppAccessScreenPort.this.verify(null, null, false, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppAccessScreenPort(ScreenPort inner, AppAccessPolicy appAccess, Function1<? super Continuation<? super List<String>>, ? extends Object> packages, Function0<Boolean> protectedUi, String str, Function0<Long> function0, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        Intrinsics.checkNotNullParameter(appAccess, "appAccess");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(protectedUi, "protectedUi");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.inner = inner;
        this.appAccess = appAccess;
        this.packages = packages;
        this.protectedUi = protectedUi;
        this.ownPackage = str;
        this.windowToken = function0;
        this.clock = clock;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        return this.appAccess;
    }

    public /* synthetic */ AppAccessScreenPort(ScreenPort screenPort, AppAccessPolicy appAccessPolicy, Function1 function1, Function0 function0, String str, Function0 function2, Function0 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenPort, appAccessPolicy, function1, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AppAccessScreenPort._init_$lambda$0());
            }
        } : function0, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : function2, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(AppAccessScreenPort._init_$lambda$1());
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$1() {
        return System.nanoTime() / ((long) 1000000);
    }

    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort$Verified;", "", HelperHandoff.KEY_TOKEN, "", "revision", "guarded", "", MainScreenWatch.KEY_AT, "<init>", "(JJZJ)V", "getToken", "()J", "getRevision", "getGuarded", "()Z", "getAt", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Verified {
        private final long at;
        private final boolean guarded;
        private final long revision;
        private final long token;

        public Verified(long j, long j2, boolean z, long j3) {
            this.token = j;
            this.revision = j2;
            this.guarded = z;
            this.at = j3;
        }

        public final long getAt() {
            return this.at;
        }

        public final boolean getGuarded() {
            return this.guarded;
        }

        public final long getRevision() {
            return this.revision;
        }

        public final long getToken() {
            return this.token;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Long l;
        boolean z;
        AppAccessScreenPort appAccessScreenPort;
        AppAccessState appAccessState;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppAccessState appAccessStateCurrent = getAppAccess().current();
            if (!appAccessStateCurrent.getAvailable()) {
                throw new AppAccessDenied("app_access_unavailable", null);
            }
            boolean zBooleanValue = this.protectedUi.invoke().booleanValue();
            if ((!appAccessStateCurrent.getBlocked().isEmpty() || zBooleanValue) && !stillVerified(appAccessStateCurrent, zBooleanValue)) {
                Function0<Long> function0 = this.windowToken;
                Long lInvoke = function0 != null ? function0.invoke() : null;
                Function1<Continuation<? super List<String>>, Object> function1 = this.packages;
                anonymousClass2.L$0 = lInvoke;
                anonymousClass2.L$1 = this;
                anonymousClass2.L$2 = appAccessStateCurrent;
                anonymousClass2.Z$0 = zBooleanValue;
                anonymousClass2.label = 1;
                Object objInvoke = function1.invoke(anonymousClass2);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                l = lInvoke;
                z = zBooleanValue;
                appAccessScreenPort = this;
                appAccessState = appAccessStateCurrent;
                obj = objInvoke;
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            boolean z2 = anonymousClass2.Z$0;
            AppAccessState appAccessState2 = (AppAccessState) anonymousClass2.L$2;
            AppAccessScreenPort appAccessScreenPort2 = (AppAccessScreenPort) anonymousClass2.L$1;
            Long l2 = (Long) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
            l = l2;
            z = z2;
            appAccessState = appAccessState2;
            appAccessScreenPort = appAccessScreenPort2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        anonymousClass2.L$0 = null;
        anonymousClass2.L$1 = null;
        anonymousClass2.L$2 = null;
        anonymousClass2.label = 2;
        if (appAccessScreenPort.verify(appAccessState, (List) obj, z, l, anonymousClass2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    private final boolean stillVerified(AppAccessState state, boolean guarded) {
        Function0<Long> function0;
        Verified verified = this.verified;
        if (verified == null || (function0 = this.windowToken) == null) {
            return false;
        }
        return verified.getToken() == function0.invoke().longValue() && verified.getRevision() == state.getRevision() && verified.getGuarded() == guarded && this.clock.invoke().longValue() - verified.getAt() <= 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:65:0x0147  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:0: B:46:0x00f3->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, com.wangzan101.mika.core.device.access.AppAccessState] */
    public final Object verify(AppAccessState appAccessState, List<String> list, boolean z, Long l, Continuation<? super Unit> continuation) {
        C14601 c14601;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        boolean z2;
        List<String> list2;
        Long l2;
        boolean z3;
        boolean z4;
        AppAccessDenied appAccessDeniedDenial;
        String str;
        if (continuation instanceof C14601) {
            c14601 = (C14601) continuation;
            if ((c14601.label & Integer.MIN_VALUE) != 0) {
                c14601.label -= Integer.MIN_VALUE;
            } else {
                c14601 = new C14601(continuation);
            }
        } else {
            c14601 = new C14601(continuation);
        }
        Object obj = c14601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14601.label;
        if (i != 0) {
            if (i == 1) {
                z3 = c14601.Z$0;
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) c14601.L$0;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z4 = c14601.Z$0;
                l2 = (Long) c14601.L$1;
                objectRef2 = (Ref.ObjectRef) c14601.L$0;
                ResultKt.throwOnFailure(obj);
            }
            list2 = (List) obj;
            objectRef2.element = getAppAccess().current();
            z2 = z4;
            if (!((AppAccessState) objectRef2.element).getAvailable()) {
                throw new AppAccessDenied("app_access_unavailable", null);
            }
            for (String str2 : list2) {
                if (!z2 && (str = this.ownPackage) != null && Intrinsics.areEqual(str2, str)) {
                    throw new AppAccessDenied("app_access_protected", str2);
                }
                appAccessDeniedDenial = ((AppAccessState) objectRef2.element).denial(str2);
                if (appAccessDeniedDenial != null) {
                    throw appAccessDeniedDenial;
                }
            }
            this.verified = l2 != null ? new Verified(l2.longValue(), ((AppAccessState) objectRef2.element).getRevision(), z2, this.clock.invoke().longValue()) : null;
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.verified = null;
        objectRef = new Ref.ObjectRef();
        objectRef.element = appAccessState;
        if (!((AppAccessState) objectRef.element).getBlocked().isEmpty()) {
            List<String> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str3 = (String) it.next();
                        if (str3 == null || StringsKt.isBlank(str3)) {
                            c14601.L$0 = objectRef;
                            z3 = z;
                            c14601.Z$0 = z3;
                            c14601.label = 1;
                            if (DelayKt.delay(100L, c14601) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
            }
        }
        objectRef2 = objectRef;
        z2 = z;
        list2 = list;
        l2 = l;
        if (!((AppAccessState) objectRef2.element).getAvailable()) {
            throw new AppAccessDenied("app_access_unavailable", null);
        }
        while (r1.hasNext()) {
            if (!z2) {
            }
            appAccessDeniedDenial = ((AppAccessState) objectRef2.element).denial(str2);
            if (appAccessDeniedDenial != null) {
                throw appAccessDeniedDenial;
            }
        }
        this.verified = l2 != null ? new Verified(l2.longValue(), ((AppAccessState) objectRef2.element).getRevision(), z2, this.clock.invoke().longValue()) : null;
        return Unit.INSTANCE;
        Function0<Long> function0 = this.windowToken;
        Long lInvoke = function0 != null ? function0.invoke() : null;
        Function1<Continuation<? super List<String>>, Object> function1 = this.packages;
        c14601.L$0 = objectRef;
        c14601.L$1 = lInvoke;
        c14601.Z$0 = z3;
        c14601.label = 2;
        Object objInvoke = function1.invoke(c14601);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        z4 = z3;
        l2 = lInvoke;
        objectRef2 = objectRef;
        obj = objInvoke;
        list2 = (List) obj;
        objectRef2.element = getAppAccess().current();
        z2 = z4;
        if (!((AppAccessState) objectRef2.element).getAvailable()) {
            throw new AppAccessDenied("app_access_unavailable", null);
        }
        while (r1.hasNext()) {
            if (!z2) {
            }
            appAccessDeniedDenial = ((AppAccessState) objectRef2.element).denial(str2);
            if (appAccessDeniedDenial != null) {
                throw appAccessDeniedDenial;
            }
        }
        this.verified = l2 != null ? new Verified(l2.longValue(), ((AppAccessState) objectRef2.element).getRevision(), z2, this.clock.invoke().longValue()) : null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object observed(Function1<? super Continuation<? super ScreenSnapshot>, ? extends Object> function1, Continuation<? super ScreenSnapshot> continuation) {
        C14471 c14471;
        Long l;
        boolean z;
        ScreenSnapshot screenSnapshot;
        AppAccessState appAccessStateCurrent;
        List<String> listAccessPackages;
        List<String> list;
        Long l2;
        boolean z2;
        AppAccessState appAccessState;
        AppAccessScreenPort appAccessScreenPort;
        ScreenSnapshot screenSnapshot2;
        Object objInvoke;
        ScreenSnapshot screenSnapshot3;
        if (continuation instanceof C14471) {
            c14471 = (C14471) continuation;
            if ((c14471.label & Integer.MIN_VALUE) != 0) {
                c14471.label -= Integer.MIN_VALUE;
            } else {
                c14471 = new C14471(continuation);
            }
        } else {
            c14471 = new C14471(continuation);
        }
        C14471 c14472 = c14471;
        Object objInvoke2 = c14472.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14472.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke2);
            AppAccessState appAccessStateCurrent2 = getAppAccess().current();
            if (!appAccessStateCurrent2.getAvailable()) {
                throw new AppAccessDenied("app_access_unavailable", null);
            }
            boolean zBooleanValue = this.protectedUi.invoke().booleanValue();
            if (appAccessStateCurrent2.getBlocked().isEmpty() && !zBooleanValue) {
                c14472.label = 1;
                objInvoke2 = function1.invoke(c14472);
                return objInvoke2 == coroutine_suspended ? coroutine_suspended : objInvoke2;
            }
            Function0<Long> function0 = this.windowToken;
            Long lInvoke = function0 != null ? function0.invoke() : null;
            c14472.L$0 = lInvoke;
            c14472.Z$0 = zBooleanValue;
            c14472.label = 2;
            Object objInvoke3 = function1.invoke(c14472);
            if (objInvoke3 == coroutine_suspended) {
                return coroutine_suspended;
            }
            l = lInvoke;
            objInvoke2 = objInvoke3;
            z = zBooleanValue;
            screenSnapshot = (ScreenSnapshot) objInvoke2;
            appAccessStateCurrent = getAppAccess().current();
            listAccessPackages = AppAccessScreenPortKt.accessPackages(screenSnapshot);
            if (listAccessPackages == null) {
                Function1<Continuation<? super List<String>>, Object> function2 = this.packages;
                c14472.L$0 = l;
                c14472.L$1 = screenSnapshot;
                c14472.L$2 = this;
                c14472.L$3 = appAccessStateCurrent;
                c14472.Z$0 = z;
                c14472.label = 3;
                objInvoke = function2.invoke(c14472);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot3 = screenSnapshot;
                objInvoke2 = objInvoke;
                l2 = l;
                z2 = z;
                appAccessState = appAccessStateCurrent;
                appAccessScreenPort = this;
                screenSnapshot2 = screenSnapshot3;
                list = (List) objInvoke2;
            } else {
                list = listAccessPackages;
                l2 = l;
                z2 = z;
                appAccessState = appAccessStateCurrent;
                appAccessScreenPort = this;
                screenSnapshot2 = screenSnapshot;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(objInvoke2);
            }
            if (i == 2) {
                z = c14472.Z$0;
                Long l3 = (Long) c14472.L$0;
                ResultKt.throwOnFailure(objInvoke2);
                l = l3;
                screenSnapshot = (ScreenSnapshot) objInvoke2;
                appAccessStateCurrent = getAppAccess().current();
                listAccessPackages = AppAccessScreenPortKt.accessPackages(screenSnapshot);
                if (listAccessPackages == null) {
                    Function1<Continuation<? super List<String>>, Object> function3 = this.packages;
                    c14472.L$0 = l;
                    c14472.L$1 = screenSnapshot;
                    c14472.L$2 = this;
                    c14472.L$3 = appAccessStateCurrent;
                    c14472.Z$0 = z;
                    c14472.label = 3;
                    objInvoke = function3.invoke(c14472);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot3 = screenSnapshot;
                    objInvoke2 = objInvoke;
                } else {
                    list = listAccessPackages;
                    l2 = l;
                    z2 = z;
                    appAccessState = appAccessStateCurrent;
                    appAccessScreenPort = this;
                    screenSnapshot2 = screenSnapshot;
                }
            } else {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ScreenSnapshot screenSnapshot4 = (ScreenSnapshot) c14472.L$0;
                    ResultKt.throwOnFailure(objInvoke2);
                    return screenSnapshot4;
                }
                boolean z3 = c14472.Z$0;
                AppAccessState appAccessState2 = (AppAccessState) c14472.L$3;
                AppAccessScreenPort appAccessScreenPort2 = (AppAccessScreenPort) c14472.L$2;
                screenSnapshot3 = (ScreenSnapshot) c14472.L$1;
                l = (Long) c14472.L$0;
                ResultKt.throwOnFailure(objInvoke2);
                z = z3;
                this = appAccessScreenPort2;
                appAccessStateCurrent = appAccessState2;
            }
            l2 = l;
            z2 = z;
            appAccessState = appAccessStateCurrent;
            appAccessScreenPort = this;
            screenSnapshot2 = screenSnapshot3;
            list = (List) objInvoke2;
        }
        c14472.L$0 = screenSnapshot2;
        c14472.L$1 = null;
        c14472.L$2 = null;
        c14472.L$3 = null;
        c14472.label = 4;
        return appAccessScreenPort.verify(appAccessState, list, z2, l2, c14472) == coroutine_suspended ? coroutine_suspended : screenSnapshot2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object checked(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C14371 c14371;
        if (continuation instanceof C14371) {
            c14371 = (C14371) continuation;
            if ((c14371.label & Integer.MIN_VALUE) != 0) {
                c14371.label -= Integer.MIN_VALUE;
            } else {
                c14371 = new C14371(continuation);
            }
        } else {
            c14371 = new C14371(continuation);
        }
        Object objInvoke = c14371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14371.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            c14371.L$0 = function1;
            c14371.label = 1;
            if (checkAppAccess(c14371) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                function1 = (Function1) c14371.L$0;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj = c14371.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    return obj;
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            c14371.L$0 = objInvoke;
            c14371.label = 3;
            if (checkAppAccess(c14371) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objInvoke;
        }
        c14371.L$0 = null;
        c14371.label = 2;
        objInvoke = function1.invoke(c14371);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        c14371.L$0 = objInvoke;
        c14371.label = 3;
        if (checkAppAccess(c14371) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objInvoke;
    }

    private final void target(String packageName) {
        AppAccessDenied appAccessDeniedDenial = getAppAccess().current().denial(packageName);
        if (appAccessDeniedDenial != null) {
            throw appAccessDeniedDenial;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$snapshot$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$snapshot$2", f = "AppAccessScreenPort.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    static final class C14542 extends SuspendLambda implements Function1<Continuation<? super ScreenSnapshot>, Object> {
        int label;

        C14542(Continuation<? super C14542> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14542(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((C14542) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.snapshot(this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$peek$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$peek$2", f = "AppAccessScreenPort.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    static final class C14482 extends SuspendLambda implements Function1<Continuation<? super ScreenSnapshot>, Object> {
        int label;

        C14482(Continuation<? super C14482> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14482(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((C14482) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.peek(this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        return observed(new C14542(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$screenshotPng$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$screenshotPng$2", f = "AppAccessScreenPort.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    static final class C14512 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        int label;

        C14512(Continuation<? super C14512> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14512(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super byte[]> continuation) {
            return ((C14512) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.screenshotPng(this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        return observed(new C14482(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$readVisibleText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$readVisibleText$2", f = "AppAccessScreenPort.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "invokeSuspend", n = {}, s = {})
    static final class C14502 extends SuspendLambda implements Function1<Continuation<? super List<? extends VisibleTextLine>>, Object> {
        int label;

        C14502(Continuation<? super C14502> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14502(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends VisibleTextLine>> continuation) {
            return invoke2((Continuation<? super List<VisibleTextLine>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<VisibleTextLine>> continuation) {
            return ((C14502) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.readVisibleText(this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        return checked(new C14512(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$frameGrid$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$frameGrid$2", f = "AppAccessScreenPort.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class C14422 extends SuspendLambda implements Function1<Continuation<? super FrameGrid>, Object> {
        int label;

        C14422(Continuation<? super C14422> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14422(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super FrameGrid> continuation) {
            return ((C14422) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.frameGrid(this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        return checked(new C14502(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$isProtected$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$isProtected$2", f = "AppAccessScreenPort.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    static final class C14452 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C14452(Continuation<? super C14452> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14452(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C14452) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.isProtected(this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        return checked(new C14422(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$checkScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$checkScreen$2", f = "AppAccessScreenPort.kt", i = {}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "invokeSuspend", n = {}, s = {})
    static final class C14362 extends SuspendLambda implements Function1<Continuation<? super ScreenCheck>, Object> {
        int label;

        C14362(Continuation<? super C14362> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14362(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenCheck> continuation) {
            return ((C14362) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.checkScreen(this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        return checked(new C14452(null), continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        return checked(new C14362(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$tapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$tapRef$2", f = "AppAccessScreenPort.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    static final class C14562 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14562(String str, String str2, Continuation<? super C14562> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14562(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14562) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.tapRef(this.$ref, this.$snapshotId, this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$tapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$tapXY$2", f = "AppAccessScreenPort.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class C14572 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14572(int i, int i2, Continuation<? super C14572> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14572(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14572) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.tapXY(this.$x, this.$y, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        return checked(new C14562(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$doubleTapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$doubleTapRef$2", f = "AppAccessScreenPort.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {}, s = {})
    static final class C14402 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14402(String str, String str2, Continuation<? super C14402> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14402(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14402) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.doubleTapRef(this.$ref, this.$snapshotId, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        return checked(new C14572(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$doubleTapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$doubleTapXY$2", f = "AppAccessScreenPort.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    static final class C14412 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14412(int i, int i2, Continuation<? super C14412> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14412(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14412) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.doubleTapXY(this.$x, this.$y, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        return checked(new C14402(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$typeText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$typeText$2", f = "AppAccessScreenPort.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class C14592 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14592(String str, String str2, String str3, Continuation<? super C14592> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$text = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14592(this.$ref, this.$snapshotId, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14592) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.typeText(this.$ref, this.$snapshotId, this.$text, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        return checked(new C14412(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$clearText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$clearText$2", f = "AppAccessScreenPort.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
    static final class C14392 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14392(String str, String str2, Continuation<? super C14392> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14392(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14392) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.clearText(this.$ref, this.$snapshotId, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return checked(new C14592(str, str2, str3, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$typeAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$typeAt$2", f = "AppAccessScreenPort.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
    static final class C14582 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $text;
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14582(int i, int i2, String str, Continuation<? super C14582> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14582(this.$x, this.$y, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14582) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.typeAt(this.$x, this.$y, this.$text, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
        return checked(new C14392(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$clearAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$clearAt$2", f = "AppAccessScreenPort.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {}, s = {})
    static final class C14382 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14382(int i, int i2, Continuation<? super C14382> continuation) {
            super(1, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14382(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14382) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.clearAt(this.$x, this.$y, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
        return checked(new C14582(i, i2, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$scroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$scroll$2", f = "AppAccessScreenPort.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    static final class C14522 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ boolean $down;
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14522(String str, String str2, boolean z, Continuation<? super C14522> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$down = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14522(this.$ref, this.$snapshotId, this.$down, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14522) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.scroll(this.$ref, this.$snapshotId, this.$down, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
        return checked(new C14382(i, i2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$swipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$swipe$2", f = "AppAccessScreenPort.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class C14552 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ int $x1;
        final /* synthetic */ int $x2;
        final /* synthetic */ int $y1;
        final /* synthetic */ int $y2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14552(int i, int i2, int i3, int i4, long j, Continuation<? super C14552> continuation) {
            super(1, continuation);
            this.$x1 = i;
            this.$y1 = i2;
            this.$x2 = i3;
            this.$y2 = i4;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14552(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14552) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.swipe(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
        return checked(new C14522(str, str2, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$idleScroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$idleScroll$2", f = "AppAccessScreenPort.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class C14442 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ double $fraction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14442(double d, Continuation<? super C14442> continuation) {
            super(1, continuation);
            this.$fraction = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14442(this.$fraction, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C14442) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.idleScroll(this.$fraction, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
        return checked(new C14552(i, i2, i3, i4, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$gesture$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$gesture$2", f = "AppAccessScreenPort.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class C14432 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ List<List<Pair<Integer, Integer>>> $paths;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C14432(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super C14432> continuation) {
            super(1, continuation);
            this.$paths = list;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14432(this.$paths, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14432) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.gesture(this.$paths, this.$durationMs, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
        return checked(new C14442(d, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$back$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$back$2", f = "AppAccessScreenPort.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    static final class C14352 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        int label;

        C14352(Continuation<? super C14352> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14352(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14352) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.back(this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
        return checked(new C14432(list, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$pressKey$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$pressKey$2", f = "AppAccessScreenPort.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    static final class C14492 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $keyCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14492(int i, Continuation<? super C14492> continuation) {
            super(1, continuation);
            this.$keyCode = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14492(this.$keyCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((C14492) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.pressKey(this.$keyCode, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        return checked(new C14352(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$setWheel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$setWheel$2", f = "AppAccessScreenPort.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class C14532 extends SuspendLambda implements Function1<Continuation<? super WheelOutcome>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14532(String str, String str2, String str3, Continuation<? super C14532> continuation) {
            super(1, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$value = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14532(this.$ref, this.$snapshotId, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super WheelOutcome> continuation) {
            return ((C14532) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.setWheel(this.$ref, this.$snapshotId, this.$value, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object pressKey(int i, Continuation<? super ActionResult> continuation) {
        return checked(new C14492(i, null), continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
        return checked(new C14532(str, str2, str3, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$waitStable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$waitStable$2", f = "AppAccessScreenPort.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    static final class C14622 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14622(long j, Continuation<? super C14622> continuation) {
            super(1, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14622(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C14622) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.waitStable(this.$timeoutMs, this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$awaitChange$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$awaitChange$2", f = "AppAccessScreenPort.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new AnonymousClass2(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.awaitChange(this.$timeoutMs, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitStable(long j, Continuation<? super Boolean> continuation) {
        return checked(new C14622(j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$waitFor$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$waitFor$2", f = "AppAccessScreenPort.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class C14612 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $condition;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14612(String str, String str2, long j, Continuation<? super C14612> continuation) {
            super(1, continuation);
            this.$condition = str;
            this.$value = str2;
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14612(this.$condition, this.$value, this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C14612) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.waitFor(this.$condition, this.$value, this.$timeoutMs, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitChange(long j, Continuation<? super Boolean> continuation) {
        return checked(new AnonymousClass2(j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$nextEvent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$nextEvent$2", f = "AppAccessScreenPort.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C14462 extends SuspendLambda implements Function1<Continuation<? super ScreenEvent>, Object> {
        final /* synthetic */ String $kind;
        final /* synthetic */ String $packageName;
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14462(String str, String str2, long j, Continuation<? super C14462> continuation) {
            super(1, continuation);
            this.$kind = str;
            this.$packageName = str2;
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14462(this.$kind, this.$packageName, this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenEvent> continuation) {
            return ((C14462) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.nextEvent(this.$kind, this.$packageName, this.$timeoutMs, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
        return checked(new C14612(str, str2, j, null), continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
        return checked(new C14462(str, str2, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$watchEvents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppAccessScreenPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort$watchEvents$2", f = "AppAccessScreenPort.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    static final class C14632 extends SuspendLambda implements Function1<Continuation<? super List<? extends ScreenEvent>>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ String $kind;
        final /* synthetic */ int $maxEvents;
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14632(String str, String str2, long j, int i, Continuation<? super C14632> continuation) {
            super(1, continuation);
            this.$kind = str;
            this.$packageName = str2;
            this.$durationMs = j;
            this.$maxEvents = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppAccessScreenPort.this.new C14632(this.$kind, this.$packageName, this.$durationMs, this.$maxEvents, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends ScreenEvent>> continuation) {
            return invoke2((Continuation<? super List<ScreenEvent>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<ScreenEvent>> continuation) {
            return ((C14632) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AppAccessScreenPort.this.inner.watchEvents(this.$kind, this.$packageName, this.$durationMs, this.$maxEvents, this);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
        return checked(new C14632(str, str2, j, i, null), continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
        target(str);
        return this.inner.openApp(str, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
        target(str);
        return this.inner.openAppCopy(str, i, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
        target(str);
        return this.inner.shareText(str, str2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareAudio() {
        return this.inner.getCanShareAudio();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        target(str);
        return this.inner.shareAudio(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareImage() {
        return this.inner.getCanShareImage();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        target(str);
        return this.inner.shareImage(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        if (str3 != null) {
            target(str3);
        }
        return this.inner.openLink(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
        target(str);
        return this.inner.awaitAppFree(str, num, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
        return this.inner.systemAction(systemAction, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
        return this.inner.systemCommand(str, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return this.inner.bulkCalendarInsert(list, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        return this.inner.listApps(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        return this.inner.otherProfiles(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        return this.inner.appCopies(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return this.inner.getAfterTask();
    }
}
