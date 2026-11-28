package com.wangzan101.mika.core.cap.phone.sms;

import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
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
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.uistate.WheelOutcome;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: SmsPrivateScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0018\u0010\u0018\u001a\n \u0019*\u0004\u0018\u00010\r0\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\u000e\u0010&\u001a\u00020$H\u0096@¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020$H\u0096@¢\u0006\u0002\u0010'J\u0010\u0010)\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010'J\u0016\u0010*\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+H\u0096@¢\u0006\u0002\u0010'J\u0010\u0010-\u001a\u0004\u0018\u00010.H\u0096@¢\u0006\u0002\u0010'J\u0010\u0010/\u001a\u0004\u0018\u000100H\u0096@¢\u0006\u0002\u0010'J\u000e\u00101\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010'J*\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u001b2\b\u00105\u001a\u0004\u0018\u00010\u001b2\u0006\u00106\u001a\u000207H\u0096@¢\u0006\u0002\u00108J6\u00109\u001a\b\u0012\u0004\u0012\u0002030+2\u0006\u00104\u001a\u00020\u001b2\b\u00105\u001a\u0004\u0018\u00010\u001b2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010<J\u0018\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010@J\u001e\u0010E\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010HJ\u001e\u0010I\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010LJ\u001e\u0010M\u001a\u00020\u001e2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010HJ\u001e\u0010N\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010LJ*\u0010O\u001a\u00020\u001e2\b\u0010F\u001a\u0004\u0018\u00010\u001b2\b\u0010G\u001a\u0004\u0018\u00010\u001b2\u0006\u0010P\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010QJ\"\u0010R\u001a\u00020\u001e2\b\u0010F\u001a\u0004\u0018\u00010\u001b2\b\u0010G\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0002\u0010HJ&\u0010S\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010TJ\u001e\u0010U\u001a\u00020\u001e2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010LJ\u000e\u0010V\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010'J\u0016\u0010W\u001a\u00020\u001e2\u0006\u0010X\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010YJ*\u0010Z\u001a\u00020\u001e2\b\u0010F\u001a\u0004\u0018\u00010\u001b2\b\u0010G\u001a\u0004\u0018\u00010\u001b2\u0006\u0010[\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\\J6\u0010]\u001a\u00020\u001e2\u0006\u0010^\u001a\u00020\u000f2\u0006\u0010_\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020\u000f2\u0006\u0010a\u001a\u00020\u000f2\u0006\u0010:\u001a\u000207H\u0096@¢\u0006\u0002\u0010bJ6\u0010c\u001a\u00020\u001e2\u001e\u0010d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0e0+0+2\u0006\u0010:\u001a\u000207H\u0096@¢\u0006\u0002\u0010fJ\u0016\u0010g\u001a\u00020\b2\u0006\u0010h\u001a\u00020iH\u0096@¢\u0006\u0002\u0010jJ(\u0010k\u001a\u00020\b2\u0006\u0010l\u001a\u00020\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001b2\u0006\u00106\u001a\u000207H\u0096@¢\u0006\u0002\u00108J&\u0010m\u001a\u00020n2\u0006\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010QJ\u0014\u0010o\u001a\b\u0012\u0004\u0012\u00020p0+H\u0096A¢\u0006\u0002\u0010'J(\u0010q\u001a\u00020r2\u0006\u00105\u001a\u00020\u001b2\b\u0010s\u001a\u0004\u0018\u00010\u000f2\u0006\u00106\u001a\u000207H\u0096A¢\u0006\u0002\u0010tJ\u0016\u0010u\u001a\u00020\b2\u0006\u00106\u001a\u000207H\u0096A¢\u0006\u0002\u0010vJ\u001c\u0010w\u001a\u00020x2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020z0+H\u0096A¢\u0006\u0002\u0010{J\u000e\u0010|\u001a\u00020\u0013H\u0096A¢\u0006\u0002\u0010'J \u0010}\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0e0+H\u0096A¢\u0006\u0002\u0010'J\u001f\u0010~\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001b2\u0006\u0010\u007f\u001a\u00020\bH\u0096A¢\u0006\u0003\u0010\u0080\u0001J(\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001b2\u0006\u0010s\u001a\u00020\u000f2\u0006\u0010\u007f\u001a\u00020\bH\u0096A¢\u0006\u0003\u0010\u0082\u0001J/\u0010\u0083\u0001\u001a\u00020\u001e2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001b2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001b2\b\u00105\u001a\u0004\u0018\u00010\u001bH\u0096A¢\u0006\u0002\u0010QJ\"\u0010\u0086\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0+0\u0087\u0001H\u0096A¢\u0006\u0002\u0010'J*\u0010\u0088\u0001\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001b2\u0007\u0010\u0089\u0001\u001a\u00020\u001b2\b\u0010P\u001a\u0004\u0018\u00010\u001bH\u0096A¢\u0006\u0002\u0010QJ*\u0010\u008a\u0001\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001b2\u0007\u0010\u0089\u0001\u001a\u00020\u001b2\b\u0010P\u001a\u0004\u0018\u00010\u001bH\u0096A¢\u0006\u0002\u0010QJ\u001f\u0010\u008b\u0001\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u001bH\u0096A¢\u0006\u0002\u0010HJ\u001a\u0010\u008c\u0001\u001a\u00020x2\b\u0010\u0084\u0001\u001a\u00030\u008d\u0001H\u0096A¢\u0006\u0003\u0010\u008e\u0001J\u0017\u0010\u008f\u0001\u001a\u00020\b2\u0006\u00106\u001a\u000207H\u0096A¢\u0006\u0002\u0010vR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010A\u001a\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u00018VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0095\u00018VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\u0098\u0001\u001a\u00020\b8VX\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010\u000bR\u0016\u0010\u009a\u0001\u001a\u00020\b8VX\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010\u000b¨\u0006\u009c\u0001"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "inner", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;)V", "value", "", "privateLogin", "getPrivateLogin", "()Z", "fingerprint", "", "codeLength", "", "imagesPrivate", "getImagesPrivate", "begin", "", "resumeVerified", "code", "", AppAfterTask.CLOSE, "digest", "kotlin.jvm.PlatformType", "s", "", "redact", "cleaned", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "r", "node", "Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", "n", "sanitize", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "hidden", "snapshot", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "screenshotPng", "readVisibleText", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "isProtected", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "packageName", "timeoutMs", "", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchEvents", "durationMs", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blocked", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "getBlocked", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "tapRef", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitFor", "condition", "setWheel", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "appCopies", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "awaitAppFree", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "userId", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "events", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAppAccess", "listApps", "openApp", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "action", "uri", "otherProfiles", "", "shareAudio", "path", "shareImage", "shareText", "systemAction", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "(Lcom/wangzan101/mika/core/screen/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitStable", "afterTask", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "appAccess", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "getAppAccess", "()Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "canShareAudio", "getCanShareAudio", "canShareImage", "getCanShareImage", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsPrivateScreen implements ScreenPort, AutoCloseable {
    private int codeLength;
    private byte[] fingerprint;
    private volatile boolean imagesPrivate;
    private final ScreenPort inner;
    private volatile boolean privateLogin;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$back$1, reason: invalid class name */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {79}, m = "back", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.back(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$clearAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {78}, m = "clearAt", n = {}, s = {})
    static final class C12811 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12811(Continuation<? super C12811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.clearAt(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$clearText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {76}, m = "clearText", n = {}, s = {})
    static final class C12821 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12821(Continuation<? super C12821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.clearText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$doubleTapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {73}, m = "doubleTapRef", n = {}, s = {})
    static final class C12831 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12831(Continuation<? super C12831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.doubleTapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$doubleTapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {74}, m = "doubleTapXY", n = {}, s = {})
    static final class C12841 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12841(Continuation<? super C12841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.doubleTapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$gesture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {83}, m = "gesture", n = {}, s = {})
    static final class C12851 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12851(Continuation<? super C12851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.gesture(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$nextEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {VoiceCallTone.TONE_MS}, m = "nextEvent", n = {}, s = {})
    static final class C12861 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12861(Continuation<? super C12861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.nextEvent(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {58}, m = "peek", n = {}, s = {})
    static final class C12871 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12871(Continuation<? super C12871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$pressKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {80}, m = "pressKey", n = {}, s = {})
    static final class C12881 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12881(Continuation<? super C12881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.pressKey(0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$readVisibleText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {60}, m = "readVisibleText", n = {}, s = {})
    static final class C12891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12891(Continuation<? super C12891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.readVisibleText(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {81}, m = "scroll", n = {}, s = {})
    static final class C12901 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12901(Continuation<? super C12901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.scroll(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {57}, m = "snapshot", n = {}, s = {})
    static final class C12911 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12911(Continuation<? super C12911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.snapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM}, m = "swipe", n = {}, s = {})
    static final class C12921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12921(Continuation<? super C12921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.swipe(0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$tapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {71}, m = "tapRef", n = {}, s = {})
    static final class C12931 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12931(Continuation<? super C12931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.tapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$tapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {72}, m = "tapXY", n = {}, s = {})
    static final class C12941 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12941(Continuation<? super C12941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.tapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$typeAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {77}, m = "typeAt", n = {}, s = {})
    static final class C12951 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12951(Continuation<? super C12951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.typeAt(0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {75}, m = "typeText", n = {}, s = {})
    static final class C12961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12961(Continuation<? super C12961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.typeText(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen$watchEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsPrivateScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen", f = "SmsPrivateScreen.kt", i = {}, l = {67}, m = "watchEvents", n = {}, s = {})
    static final class C12971 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12971(Continuation<? super C12971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SmsPrivateScreen.this.watchEvents(null, null, 0L, 0, this);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        return this.inner.appCopies(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
        return this.inner.awaitAppFree(str, num, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitChange(long j, Continuation<? super Boolean> continuation) {
        return this.inner.awaitChange(j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return this.inner.bulkCalendarInsert(list, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        return this.inner.checkAppAccess(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return this.inner.getAfterTask();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        return this.inner.getAppAccess();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareAudio() {
        return this.inner.getCanShareAudio();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareImage() {
        return this.inner.getCanShareImage();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        return this.inner.listApps(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
        return this.inner.openApp(str, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
        return this.inner.openAppCopy(str, i, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return this.inner.openLink(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        return this.inner.otherProfiles(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return this.inner.shareAudio(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return this.inner.shareImage(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
        return this.inner.shareText(str, str2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
        return this.inner.systemAction(systemAction, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitStable(long j, Continuation<? super Boolean> continuation) {
        return this.inner.waitStable(j, continuation);
    }

    public SmsPrivateScreen(ScreenPort inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.inner = inner;
    }

    public final boolean getPrivateLogin() {
        return this.privateLogin;
    }

    public final boolean getImagesPrivate() {
        return this.imagesPrivate;
    }

    public final void begin() {
        this.privateLogin = true;
        this.imagesPrivate = true;
    }

    public final synchronized void resumeVerified(char[] code) {
        Intrinsics.checkNotNullParameter(code, "code");
        byte[] bArr = this.fingerprint;
        if (bArr != null) {
            ArraysKt.fill$default(bArr, (byte) 0, 0, 0, 6, (Object) null);
        }
        this.fingerprint = digest(new String(code));
        this.codeLength = code.length;
        this.privateLogin = false;
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        byte[] bArr = this.fingerprint;
        if (bArr != null) {
            ArraysKt.fill$default(bArr, (byte) 0, 0, 0, 6, (Object) null);
        }
        this.fingerprint = null;
    }

    private final byte[] digest(String s) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = s.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return messageDigest.digest(bytes);
    }

    private final synchronized String redact(String s) {
        byte[] bArrDigest;
        byte[] bArr = this.fingerprint;
        if (bArr == null) {
            return s;
        }
        String strNormalize = Normalizer.normalize(s, Normalizer.Form.NFKC);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        boolean z = false;
        while (i < strNormalize.length()) {
            StringBuilder sb2 = new StringBuilder();
            int i2 = i;
            while (i2 < strNormalize.length()) {
                int length = sb2.length();
                int i3 = this.codeLength;
                if (length >= i3 || i2 - i > i3 * 3) {
                    break;
                }
                char cCharAt = strNormalize.charAt(i2);
                if ('0' <= cCharAt && cCharAt < ':') {
                    sb2.append(cCharAt);
                } else if (cCharAt != ' ' && cCharAt != '-') {
                    break;
                }
                i2++;
            }
            char cCharAt2 = strNormalize.charAt(i);
            if ('0' > cCharAt2 || cCharAt2 >= ':' || sb2.length() != this.codeLength) {
                bArrDigest = null;
            } else {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                bArrDigest = digest(string);
            }
            byte[] bArr2 = bArrDigest;
            boolean z2 = bArr2 != null && Arrays.equals(bArr2, bArr);
            if (bArr2 != null) {
                ArraysKt.fill$default(bArr2, (byte) 0, 0, 0, 6, (Object) null);
            }
            if (z2) {
                sb.append("[private code]");
                z = true;
                i = i2;
            } else {
                sb.append(strNormalize.charAt(i));
                i++;
            }
        }
        String string2 = sb.toString();
        if (z) {
            string2 = "[private login data]";
        }
        return string2;
    }

    private final ActionResult cleaned(ActionResult r) {
        if (r instanceof ActionResult.Ok) {
            ActionResult.Ok ok = (ActionResult.Ok) r;
            String hint = ok.getHint();
            String strRedact = hint != null ? redact(hint) : null;
            String relocatedTo = ok.getRelocatedTo();
            return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : relocatedTo != null ? redact(relocatedTo) : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : strRedact, (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
        }
        if (!(r instanceof ActionResult.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        ActionResult.Failed failed = (ActionResult.Failed) r;
        String hint2 = failed.getHint();
        return ActionResult.Failed.copy$default(failed, null, hint2 != null ? redact(hint2) : null, 1, null);
    }

    private final UiTreeNode node(UiTreeNode n) {
        String text = n.getText();
        String strRedact = text != null ? redact(text) : null;
        String description = n.getDescription();
        String strRedact2 = description != null ? redact(description) : null;
        String hintText = n.getHintText();
        String strRedact3 = hintText != null ? redact(hintText) : null;
        List<UiTreeNode> children = n.getChildren();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            arrayList.add(node((UiTreeNode) it.next()));
        }
        return UiTreeNode.copy$default(n, null, null, null, strRedact, strRedact2, strRedact3, null, false, false, false, false, false, false, false, false, false, false, arrayList, 131015, null);
    }

    private final ScreenSnapshot sanitize(ScreenSnapshot s) {
        if (!this.imagesPrivate) {
            return s;
        }
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        Iterator<T> it = elements.iterator();
        while (true) {
            String strRedact = null;
            if (!it.hasNext()) {
                break;
            }
            UiElement uiElement = (UiElement) it.next();
            String strRedact2 = redact(uiElement.getName());
            String placeholder = uiElement.getPlaceholder();
            if (placeholder != null) {
                strRedact = redact(placeholder);
            }
            arrayList.add(uiElement.copy((130941 & 1) != 0 ? uiElement.ref : null, (130941 & 2) != 0 ? uiElement.role : null, (130941 & 4) != 0 ? uiElement.name : strRedact2, (130941 & 8) != 0 ? uiElement.centerX : 0, (130941 & 16) != 0 ? uiElement.centerY : 0, (130941 & 32) != 0 ? uiElement.bounds : null, (130941 & 64) != 0 ? uiElement.resourceId : null, (130941 & 128) != 0 ? uiElement.clickable : false, (130941 & 256) != 0 ? uiElement.editable : false, (130941 & 512) != 0 ? uiElement.scrollable : false, (130941 & 1024) != 0 ? uiElement.hint : false, (130941 & 2048) != 0 ? uiElement.focused : false, (130941 & 4096) != 0 ? uiElement.keyShortcuts : null, (130941 & 8192) != 0 ? uiElement.secret : false, (130941 & 16384) != 0 ? uiElement.placeholder : strRedact, (130941 & 32768) != 0 ? uiElement.searchField : false, (130941 & 65536) != 0 ? uiElement.states : null));
        }
        ArrayList arrayList2 = arrayList;
        List<UiWindowTree> windows = s.getWindows();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(windows, 10));
        for (UiWindowTree uiWindowTree : windows) {
            String title = uiWindowTree.getTitle();
            String strRedact3 = title != null ? redact(title) : null;
            List<UiTreeNode> nodes = uiWindowTree.getNodes();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(nodes, 10));
            Iterator<T> it2 = nodes.iterator();
            while (it2.hasNext()) {
                arrayList4.add(node((UiTreeNode) it2.next()));
            }
            arrayList3.add(uiWindowTree.copy((127 & 1) != 0 ? uiWindowTree.id : 0, (127 & 2) != 0 ? uiWindowTree.type : null, (127 & 4) != 0 ? uiWindowTree.layer : 0, (127 & 8) != 0 ? uiWindowTree.title : strRedact3, (127 & 16) != 0 ? uiWindowTree.packageName : null, (127 & 32) != 0 ? uiWindowTree.active : false, (127 & 64) != 0 ? uiWindowTree.focused : false, (127 & 128) != 0 ? uiWindowTree.nodes : arrayList4));
        }
        return s.copy((7161 & 1) != 0 ? s.snapshotId : null, (7161 & 2) != 0 ? s.packageName : null, (7161 & 4) != 0 ? s.elements : arrayList2, (7161 & 8) != 0 ? s.width : 0, (7161 & 16) != 0 ? s.height : 0, (7161 & 32) != 0 ? s.changedDuringRead : false, (7161 & 64) != 0 ? s.protected : false, (7161 & 128) != 0 ? s.hasWindow : false, (7161 & 256) != 0 ? s.web : null, (7161 & 512) != 0 ? s.unreadableApp : null, (7161 & 1024) != 0 ? s.windows : arrayList3, (7161 & 2048) != 0 ? s.opened : null, (7161 & 4096) != 0 ? s.captureError : null);
    }

    private final ScreenSnapshot hidden() {
        return new ScreenSnapshot("sms-private", null, CollectionsKt.emptyList(), 1, 1, false, true, false, null, null, null, null, "sms_login_private", 4000, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        C12911 c12911;
        if (continuation instanceof C12911) {
            c12911 = (C12911) continuation;
            if ((c12911.label & Integer.MIN_VALUE) != 0) {
                c12911.label -= Integer.MIN_VALUE;
            } else {
                c12911 = new C12911(continuation);
            }
        } else {
            c12911 = new C12911(continuation);
        }
        Object objSnapshot = c12911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12911.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSnapshot);
            if (this.privateLogin) {
                return hidden();
            }
            ScreenPort screenPort = this.inner;
            c12911.L$0 = this;
            c12911.label = 1;
            objSnapshot = screenPort.snapshot(c12911);
            if (objSnapshot == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12911.L$0;
            ResultKt.throwOnFailure(objSnapshot);
        }
        return this.sanitize((ScreenSnapshot) objSnapshot);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        C12871 c12871;
        if (continuation instanceof C12871) {
            c12871 = (C12871) continuation;
            if ((c12871.label & Integer.MIN_VALUE) != 0) {
                c12871.label -= Integer.MIN_VALUE;
            } else {
                c12871 = new C12871(continuation);
            }
        } else {
            c12871 = new C12871(continuation);
        }
        Object objPeek = c12871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12871.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            if (this.privateLogin) {
                return hidden();
            }
            ScreenPort screenPort = this.inner;
            c12871.L$0 = this;
            c12871.label = 1;
            objPeek = screenPort.peek(c12871);
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12871.L$0;
            ResultKt.throwOnFailure(objPeek);
        }
        return this.sanitize((ScreenSnapshot) objPeek);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        if (this.imagesPrivate) {
            return null;
        }
        return this.inner.screenshotPng(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        C12891 c12891;
        if (continuation instanceof C12891) {
            c12891 = (C12891) continuation;
            if ((c12891.label & Integer.MIN_VALUE) != 0) {
                c12891.label -= Integer.MIN_VALUE;
            } else {
                c12891 = new C12891(continuation);
            }
        } else {
            c12891 = new C12891(continuation);
        }
        Object visibleText = c12891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12891.label;
        if (i == 0) {
            ResultKt.throwOnFailure(visibleText);
            if (this.privateLogin) {
                return null;
            }
            ScreenPort screenPort = this.inner;
            c12891.label = 1;
            visibleText = screenPort.readVisibleText(c12891);
            if (visibleText == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(visibleText);
        }
        List list = (List) visibleText;
        if (list == null) {
            return null;
        }
        List<VisibleTextLine> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (VisibleTextLine visibleTextLine : list2) {
            arrayList.add(VisibleTextLine.copy$default(visibleTextLine, redact(visibleTextLine.getText()), null, null, 6, null));
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        if (this.imagesPrivate) {
            return null;
        }
        return this.inner.frameGrid(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        if (this.imagesPrivate) {
            return null;
        }
        return this.inner.checkScreen(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        return !this.privateLogin ? this.inner.isProtected(continuation) : Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
        C12861 c12861;
        if (continuation instanceof C12861) {
            c12861 = (C12861) continuation;
            if ((c12861.label & Integer.MIN_VALUE) != 0) {
                c12861.label -= Integer.MIN_VALUE;
            } else {
                c12861 = new C12861(continuation);
            }
        } else {
            c12861 = new C12861(continuation);
        }
        C12861 c12862 = c12861;
        Object objNextEvent = c12862.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12862.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objNextEvent);
            if (this.privateLogin) {
                return null;
            }
            ScreenPort screenPort = this.inner;
            c12862.label = 1;
            objNextEvent = screenPort.nextEvent(str, str2, j, c12862);
            if (objNextEvent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objNextEvent);
        }
        ScreenEvent screenEvent = (ScreenEvent) objNextEvent;
        if (screenEvent == null) {
            return null;
        }
        String text = screenEvent.getText();
        return ScreenEvent.copy$default(screenEvent, null, null, text != null ? redact(text) : null, 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
        C12971 c12971;
        if (continuation instanceof C12971) {
            c12971 = (C12971) continuation;
            if ((c12971.label & Integer.MIN_VALUE) != 0) {
                c12971.label -= Integer.MIN_VALUE;
            } else {
                c12971 = new C12971(continuation);
            }
        } else {
            c12971 = new C12971(continuation);
        }
        C12971 c12972 = c12971;
        Object objWatchEvents = c12972.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12972.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWatchEvents);
            if (this.privateLogin) {
                return CollectionsKt.emptyList();
            }
            ScreenPort screenPort = this.inner;
            c12972.label = 1;
            objWatchEvents = screenPort.watchEvents(str, str2, j, i, c12972);
            if (objWatchEvents == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWatchEvents);
        }
        Iterable<ScreenEvent> iterable = (Iterable) objWatchEvents;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (ScreenEvent screenEvent : iterable) {
            String text = screenEvent.getText();
            arrayList.add(ScreenEvent.copy$default(screenEvent, null, null, text != null ? redact(text) : null, 3, null));
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
        if (this.imagesPrivate) {
            return null;
        }
        return this.inner.systemCommand(str, continuation);
    }

    private final ActionResult.Failed getBlocked() {
        return new ActionResult.Failed("sms_login_private", "Hand the remaining login step to the user and finish this run.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C12931 c12931;
        if (continuation instanceof C12931) {
            c12931 = (C12931) continuation;
            if ((c12931.label & Integer.MIN_VALUE) != 0) {
                c12931.label -= Integer.MIN_VALUE;
            } else {
                c12931 = new C12931(continuation);
            }
        } else {
            c12931 = new C12931(continuation);
        }
        Object objTapRef = c12931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12931.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTapRef);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12931.L$0 = this;
            c12931.label = 1;
            objTapRef = screenPort.tapRef(str, str2, c12931);
            if (objTapRef == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12931.L$0;
            ResultKt.throwOnFailure(objTapRef);
        }
        return this.cleaned((ActionResult) objTapRef);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        C12941 c12941;
        if (continuation instanceof C12941) {
            c12941 = (C12941) continuation;
            if ((c12941.label & Integer.MIN_VALUE) != 0) {
                c12941.label -= Integer.MIN_VALUE;
            } else {
                c12941 = new C12941(continuation);
            }
        } else {
            c12941 = new C12941(continuation);
        }
        Object objTapXY = c12941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c12941.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objTapXY);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12941.L$0 = this;
            c12941.label = 1;
            objTapXY = screenPort.tapXY(i, i2, c12941);
            if (objTapXY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12941.L$0;
            ResultKt.throwOnFailure(objTapXY);
        }
        return this.cleaned((ActionResult) objTapXY);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C12831 c12831;
        if (continuation instanceof C12831) {
            c12831 = (C12831) continuation;
            if ((c12831.label & Integer.MIN_VALUE) != 0) {
                c12831.label -= Integer.MIN_VALUE;
            } else {
                c12831 = new C12831(continuation);
            }
        } else {
            c12831 = new C12831(continuation);
        }
        Object objDoubleTapRef = c12831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12831.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDoubleTapRef);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12831.L$0 = this;
            c12831.label = 1;
            objDoubleTapRef = screenPort.doubleTapRef(str, str2, c12831);
            if (objDoubleTapRef == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12831.L$0;
            ResultKt.throwOnFailure(objDoubleTapRef);
        }
        return this.cleaned((ActionResult) objDoubleTapRef);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        C12841 c12841;
        if (continuation instanceof C12841) {
            c12841 = (C12841) continuation;
            if ((c12841.label & Integer.MIN_VALUE) != 0) {
                c12841.label -= Integer.MIN_VALUE;
            } else {
                c12841 = new C12841(continuation);
            }
        } else {
            c12841 = new C12841(continuation);
        }
        Object objDoubleTapXY = c12841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c12841.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objDoubleTapXY);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12841.L$0 = this;
            c12841.label = 1;
            objDoubleTapXY = screenPort.doubleTapXY(i, i2, c12841);
            if (objDoubleTapXY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12841.L$0;
            ResultKt.throwOnFailure(objDoubleTapXY);
        }
        return this.cleaned((ActionResult) objDoubleTapXY);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        C12961 c12961;
        if (continuation instanceof C12961) {
            c12961 = (C12961) continuation;
            if ((c12961.label & Integer.MIN_VALUE) != 0) {
                c12961.label -= Integer.MIN_VALUE;
            } else {
                c12961 = new C12961(continuation);
            }
        } else {
            c12961 = new C12961(continuation);
        }
        Object objTypeText = c12961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12961.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTypeText);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12961.L$0 = this;
            c12961.label = 1;
            objTypeText = screenPort.typeText(str, str2, str3, c12961);
            if (objTypeText == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12961.L$0;
            ResultKt.throwOnFailure(objTypeText);
        }
        return this.cleaned((ActionResult) objTypeText);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
        C12821 c12821;
        if (continuation instanceof C12821) {
            c12821 = (C12821) continuation;
            if ((c12821.label & Integer.MIN_VALUE) != 0) {
                c12821.label -= Integer.MIN_VALUE;
            } else {
                c12821 = new C12821(continuation);
            }
        } else {
            c12821 = new C12821(continuation);
        }
        Object objClearText = c12821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12821.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objClearText);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12821.L$0 = this;
            c12821.label = 1;
            objClearText = screenPort.clearText(str, str2, c12821);
            if (objClearText == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12821.L$0;
            ResultKt.throwOnFailure(objClearText);
        }
        return this.cleaned((ActionResult) objClearText);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
        C12951 c12951;
        if (continuation instanceof C12951) {
            c12951 = (C12951) continuation;
            if ((c12951.label & Integer.MIN_VALUE) != 0) {
                c12951.label -= Integer.MIN_VALUE;
            } else {
                c12951 = new C12951(continuation);
            }
        } else {
            c12951 = new C12951(continuation);
        }
        Object objTypeAt = c12951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c12951.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objTypeAt);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12951.L$0 = this;
            c12951.label = 1;
            objTypeAt = screenPort.typeAt(i, i2, str, c12951);
            if (objTypeAt == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12951.L$0;
            ResultKt.throwOnFailure(objTypeAt);
        }
        return this.cleaned((ActionResult) objTypeAt);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
        C12811 c12811;
        if (continuation instanceof C12811) {
            c12811 = (C12811) continuation;
            if ((c12811.label & Integer.MIN_VALUE) != 0) {
                c12811.label -= Integer.MIN_VALUE;
            } else {
                c12811 = new C12811(continuation);
            }
        } else {
            c12811 = new C12811(continuation);
        }
        Object objClearAt = c12811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c12811.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objClearAt);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12811.L$0 = this;
            c12811.label = 1;
            objClearAt = screenPort.clearAt(i, i2, c12811);
            if (objClearAt == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12811.L$0;
            ResultKt.throwOnFailure(objClearAt);
        }
        return this.cleaned((ActionResult) objClearAt);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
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
        Object objBack = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBack);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objBack = screenPort.back(anonymousClass1);
            if (objBack == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objBack);
        }
        return this.cleaned((ActionResult) objBack);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object pressKey(int i, Continuation<? super ActionResult> continuation) {
        C12881 c12881;
        if (continuation instanceof C12881) {
            c12881 = (C12881) continuation;
            if ((c12881.label & Integer.MIN_VALUE) != 0) {
                c12881.label -= Integer.MIN_VALUE;
            } else {
                c12881 = new C12881(continuation);
            }
        } else {
            c12881 = new C12881(continuation);
        }
        Object objPressKey = c12881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12881.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPressKey);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12881.L$0 = this;
            c12881.label = 1;
            objPressKey = screenPort.pressKey(i, c12881);
            if (objPressKey == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12881.L$0;
            ResultKt.throwOnFailure(objPressKey);
        }
        return this.cleaned((ActionResult) objPressKey);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
        C12901 c12901;
        if (continuation instanceof C12901) {
            c12901 = (C12901) continuation;
            if ((c12901.label & Integer.MIN_VALUE) != 0) {
                c12901.label -= Integer.MIN_VALUE;
            } else {
                c12901 = new C12901(continuation);
            }
        } else {
            c12901 = new C12901(continuation);
        }
        Object objScroll = c12901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12901.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objScroll);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12901.L$0 = this;
            c12901.label = 1;
            objScroll = screenPort.scroll(str, str2, z, c12901);
            if (objScroll == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12901.L$0;
            ResultKt.throwOnFailure(objScroll);
        }
        return this.cleaned((ActionResult) objScroll);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
        C12921 c12921;
        SmsPrivateScreen smsPrivateScreen = this;
        if (continuation instanceof C12921) {
            c12921 = (C12921) continuation;
            if ((c12921.label & Integer.MIN_VALUE) != 0) {
                c12921.label -= Integer.MIN_VALUE;
            } else {
                c12921 = new C12921(continuation);
            }
        } else {
            c12921 = new C12921(continuation);
        }
        C12921 c12922 = c12921;
        Object objSwipe = c12922.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c12922.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objSwipe);
            if (smsPrivateScreen.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = smsPrivateScreen.inner;
            c12922.L$0 = smsPrivateScreen;
            c12922.label = 1;
            objSwipe = screenPort.swipe(i, i2, i3, i4, j, c12922);
            if (objSwipe == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            smsPrivateScreen = (SmsPrivateScreen) c12922.L$0;
            ResultKt.throwOnFailure(objSwipe);
        }
        return smsPrivateScreen.cleaned((ActionResult) objSwipe);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
        C12851 c12851;
        if (continuation instanceof C12851) {
            c12851 = (C12851) continuation;
            if ((c12851.label & Integer.MIN_VALUE) != 0) {
                c12851.label -= Integer.MIN_VALUE;
            } else {
                c12851 = new C12851(continuation);
            }
        } else {
            c12851 = new C12851(continuation);
        }
        Object objGesture = c12851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12851.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objGesture);
            if (this.privateLogin) {
                return getBlocked();
            }
            ScreenPort screenPort = this.inner;
            c12851.L$0 = this;
            c12851.label = 1;
            objGesture = screenPort.gesture(list, j, c12851);
            if (objGesture == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (SmsPrivateScreen) c12851.L$0;
            ResultKt.throwOnFailure(objGesture);
        }
        return this.cleaned((ActionResult) objGesture);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
        return this.privateLogin ? Boxing.boxBoolean(false) : this.inner.idleScroll(d, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
        return this.privateLogin ? Boxing.boxBoolean(false) : this.inner.waitFor(str, str2, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
        return this.privateLogin ? new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "sms_login_private", null, 64, null) : this.inner.setWheel(str, str2, str3, continuation);
    }
}
