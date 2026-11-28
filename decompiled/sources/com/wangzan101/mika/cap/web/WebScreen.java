package com.wangzan101.mika.cap.web;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.cdp.NetworkTracker;
import com.wangzan101.mika.cap.web.cdp.PageScriptRunner;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.web.CapturedResponse;
import com.wangzan101.mika.core.cap.web.DevtoolsUnavailable;
import com.wangzan101.mika.core.cap.web.DialogAnswer;
import com.wangzan101.mika.core.cap.web.DownloadInfo;
import com.wangzan101.mika.core.cap.web.ElementProbe;
import com.wangzan101.mika.core.cap.web.EvalJs;
import com.wangzan101.mika.core.cap.web.KeepOpenResult;
import com.wangzan101.mika.core.cap.web.NavResult;
import com.wangzan101.mika.core.cap.web.PageRead;
import com.wangzan101.mika.core.cap.web.PageText;
import com.wangzan101.mika.core.cap.web.ScriptBridge;
import com.wangzan101.mika.core.cap.web.ScriptRun;
import com.wangzan101.mika.core.cap.web.SettlePolicy;
import com.wangzan101.mika.core.cap.web.SiteModeResult;
import com.wangzan101.mika.core.cap.web.TabInfo;
import com.wangzan101.mika.core.cap.web.WaitKind;
import com.wangzan101.mika.core.cap.web.WebBarrier;
import com.wangzan101.mika.core.cap.web.WebDialogOpen;
import com.wangzan101.mika.core.cap.web.WebFacts;
import com.wangzan101.mika.core.cap.web.WebPoint;
import com.wangzan101.mika.core.cap.web.WebPort;
import com.wangzan101.mika.core.cap.web.WebPortKt;
import com.wangzan101.mika.core.cap.web.WebTabCrashed;
import com.wangzan101.mika.core.cap.web.WebTabHandedOver;
import com.wangzan101.mika.core.cap.web.WebTabIsUsers;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.cap.web.cdp.CdpConnectionClosedException;
import com.wangzan101.mika.core.cap.web.cdp.CdpDoubleClickKt;
import com.wangzan101.mika.core.cap.web.cdp.CdpGeometry;
import com.wangzan101.mika.core.cap.web.cdp.CdpInputKt;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import com.wangzan101.mika.core.cap.web.cdp.InputPacing;
import com.wangzan101.mika.core.cap.web.cdp.InputTrack;
import com.wangzan101.mika.core.cap.web.cdp.ReadScriptRunner;
import com.wangzan101.mika.core.cap.web.cdp.SelectOutcome;
import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.AfterTaskMarks;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.CdpKey;
import com.wangzan101.mika.core.screen.uistate.CdpKeys;
import com.wangzan101.mika.core.screen.uistate.ElementLocator;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.KeyCombo;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.core.screen.uistate.ScreenFacts;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.screen.uistate.SystemCommandResult;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.Verification;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.uistate.WheelOutcome;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 ö\u00012\u00020\u0001:\u0014í\u0001î\u0001ï\u0001ð\u0001ñ\u0001ò\u0001ó\u0001ô\u0001õ\u0001ö\u0001Be\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012BO\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0013J\u001d\u0010G\u001a\n H*\u0004\u0018\u00010)0)2\u0006\u0010I\u001a\u00020\u0004H\u0000¢\u0006\u0002\bJJ\u001d\u0010K\u001a\n H*\u0004\u0018\u000100002\u0006\u0010I\u001a\u00020\u0004H\u0000¢\u0006\u0002\bLJ\u0015\u0010M\u001a\u00020N2\u0006\u0010I\u001a\u00020\u0004H\u0000¢\u0006\u0002\bOJ\u000e\u0010P\u001a\u00020QH\u0096@¢\u0006\u0002\u0010RJ\u000e\u0010S\u001a\u00020QH\u0096@¢\u0006\u0002\u0010RJ!\u0010T\u001a\u0004\u0018\u00010?2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\fH\u0000¢\u0006\u0004\bW\u0010XJ\u0010\u0010Y\u001a\u0004\u0018\u00010ZH\u0096@¢\u0006\u0002\u0010RJ\u0010\u0010[\u001a\u0004\u0018\u00010\\H\u0096@¢\u0006\u0002\u0010RJ\u000e\u0010]\u001a\u00020^H\u0096@¢\u0006\u0002\u0010RJ\u0016\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010bJ\u0016\u0010c\u001a\u00020`2\u0006\u0010a\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010bJ\u001e\u0010d\u001a\u00020e2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010fJ\u001e\u0010g\u001a\u00020e2\u0006\u0010h\u001a\u00020?2\u0006\u0010i\u001a\u00020?H\u0096@¢\u0006\u0002\u0010jJ\u001e\u0010k\u001a\u00020e2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010fJ\u001e\u0010l\u001a\u00020e2\u0006\u0010h\u001a\u00020?2\u0006\u0010i\u001a\u00020?H\u0096@¢\u0006\u0002\u0010jJ6\u0010m\u001a\u00020e2\u0006\u0010n\u001a\u00020?2\u0006\u0010o\u001a\u00020?2\u0006\u0010p\u001a\u00020?2\u0006\u0010q\u001a\u00020?2\u0006\u0010r\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010sJ*\u0010t\u001a\u00020e2\b\u0010U\u001a\u0004\u0018\u00010\f2\b\u0010V\u001a\u0004\u0018\u00010\f2\u0006\u0010u\u001a\u00020`H\u0096@¢\u0006\u0002\u0010vJ\u0016\u0010w\u001a\u00020`2\u0006\u0010x\u001a\u00020yH\u0096@¢\u0006\u0002\u0010zJ\u000e\u0010{\u001a\u00020eH\u0096@¢\u0006\u0002\u0010RJ\u000e\u0010|\u001a\u00020eH\u0096@¢\u0006\u0002\u0010RJ\u0016\u0010}\u001a\u00020e2\u0006\u0010~\u001a\u00020?H\u0096@¢\u0006\u0002\u0010\u007fJ\u001a\u0010\u0080\u0001\u001a\u00020e2\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0096@¢\u0006\u0003\u0010\u0083\u0001J-\u0010\u0084\u0001\u001a\u00020e2\b\u0010\u0085\u0001\u001a\u00030\u0082\u00012\b\u0010\u0086\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0087\u0001\u001a\u00020?H\u0096@¢\u0006\u0003\u0010\u0088\u0001J)\u0010\u0089\u0001\u001a\u00020e2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f2\u0007\u0010\u008a\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010\u008b\u0001J$\u0010\u008c\u0001\u001a\u00020e2\u0007\u0010\u008d\u0001\u001a\u00020`2\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0003\u0010\u008f\u0001J\u001a\u0010\u0090\u0001\u001a\u00020e2\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0096@¢\u0006\u0003\u0010\u0093\u0001J-\u0010\u0094\u0001\u001a\u00020e2\b\u0010U\u001a\u0004\u0018\u00010\f2\b\u0010V\u001a\u0004\u0018\u00010\f2\u0007\u0010\u008e\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010\u008b\u0001J#\u0010\u0095\u0001\u001a\u00020e2\b\u0010U\u001a\u0004\u0018\u00010\f2\b\u0010V\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010fJ\"\u0010\u0096\u0001\u001a\u00020e2\u0007\u0010\u0097\u0001\u001a\u00020\f2\u0007\u0010\u0098\u0001\u001a\u00020`H\u0096@¢\u0006\u0003\u0010\u0099\u0001J#\u0010\u009a\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u009c\u00010\u009b\u0001H\u0096@¢\u0006\u0002\u0010RJ,\u0010\u009d\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u009f\u0001\u001a\u00020?2\u0007\u0010 \u0001\u001a\u00020?2\u0007\u0010¡\u0001\u001a\u00020`H\u0096@¢\u0006\u0003\u0010¢\u0001J\u001b\u0010£\u0001\u001a\u00030\u009e\u00012\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0096@¢\u0006\u0003\u0010¦\u0001J-\u0010§\u0001\u001a\u00030¨\u00012\u0006\u0010G\u001a\u00020\f2\u0006\u0010a\u001a\u00020\b2\n\u0010©\u0001\u001a\u0005\u0018\u00010ª\u0001H\u0096@¢\u0006\u0003\u0010«\u0001J,\u0010¬\u0001\u001a\u00030\u00ad\u00012\u0007\u0010®\u0001\u001a\u00020\f2\u0006\u0010a\u001a\u00020\b2\b\u0010¯\u0001\u001a\u00030°\u0001H\u0096@¢\u0006\u0003\u0010±\u0001J#\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010´\u0001\u001a\u00020\f2\u0007\u0010µ\u0001\u001a\u00020`H\u0096@¢\u0006\u0003\u0010\u0099\u0001J\u0017\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u00030·\u00010\u009b\u0001H\u0096@¢\u0006\u0002\u0010RJ\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010·\u00012\u0007\u0010¹\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010º\u0001J\u0019\u0010»\u0001\u001a\u00020`2\u0007\u0010¹\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010º\u0001J%\u0010¼\u0001\u001a\u0005\u0018\u00010½\u00012\u0007\u0010¾\u0001\u001a\u00020`2\u0007\u0010¿\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010\u008f\u0001J\u0011\u0010À\u0001\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010RJ\u001c\u0010Á\u0001\u001a\u0005\u0018\u00010Â\u00012\u0007\u0010Ã\u0001\u001a\u00020`H\u0096@¢\u0006\u0003\u0010Ä\u0001J6\u0010Å\u0001\u001a\n\u0012\u0005\u0012\u00030Æ\u00010\u009b\u00012\t\u0010Ç\u0001\u001a\u0004\u0018\u00010\f2\t\u0010È\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010É\u0001\u001a\u00020`H\u0096@¢\u0006\u0002\u0010vJ\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Æ\u00012\u0007\u0010Ë\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010º\u0001J-\u0010Ì\u0001\u001a\u00030Í\u00012\b\u0010Î\u0001\u001a\u00030Ï\u00012\b\u0010 \u001a\u0004\u0018\u00010\f2\u0006\u0010a\u001a\u00020\bH\u0096@¢\u0006\u0003\u0010Ð\u0001J.\u0010Ñ\u0001\u001a\u00030Ò\u00012\u0006\u0010I\u001a\u00020\u00042\u0007\u0010´\u0001\u001a\u00020\f2\u0007\u0010Ó\u0001\u001a\u00020\bH\u0080@¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J&\u0010Ö\u0001\u001a\u0004\u0018\u00010\f2\u0006\u0010I\u001a\u00020\u00042\u0007\u0010´\u0001\u001a\u00020\fH\u0080@¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u0017\u0010Ù\u0001\u001a\n\u0012\u0005\u0012\u00030Ú\u00010\u009b\u0001H\u0096@¢\u0006\u0002\u0010RJ0\u0010Û\u0001\u001a\u00020e2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f2\u000e\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020\f0\u009b\u0001H\u0096@¢\u0006\u0003\u0010Ý\u0001J+\u0010Þ\u0001\u001a\u0004\u0018\u00010`2\u0006\u0010I\u001a\u00020\u00042\f\b\u0002\u0010ß\u0001\u001a\u0005\u0018\u00010à\u0001H\u0080@¢\u0006\u0006\bá\u0001\u0010â\u0001J \u0010ã\u0001\u001a\u00020y*\u00030ä\u00012\u0006\u0010I\u001a\u00020\u0004H\u0080@¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u001d\u0010´\u0001\u001a\u0004\u0018\u00010\f2\u0006\u0010I\u001a\u00020\u0004H\u0080@¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001b\u0010é\u0001\u001a\u00020\f2\u0006\u0010I\u001a\u00020\u0004H\u0080@¢\u0006\u0006\bê\u0001\u0010è\u0001J\u000f\u0010ë\u0001\u001a\u00020?H\u0000¢\u0006\u0003\bì\u0001R\u001c\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R(\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010!@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020)0(X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0(X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000(X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010+R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002030(X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010+R\u0014\u00105\u001a\u000206X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020;0:X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020?X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010A\"\u0004\bF\u0010C¨\u0006÷\u0001"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen;", "Lcom/wangzan101/mika/core/cap/web/WebPort;", "currentTab", "Lkotlin/Function0;", "Lcom/wangzan101/mika/cap/web/WebTab;", "host", "Lcom/wangzan101/mika/cap/web/WebHost;", "clock", "", "pool", "Lcom/wangzan101/mika/cap/web/WebTabPool;", "taskId", "", "files", "Lcom/wangzan101/mika/cap/web/WebFiles;", "keptNow", "Lcom/wangzan101/mika/cap/web/KeptPage;", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/cap/web/WebHost;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/cap/web/WebTabPool;Ljava/lang/String;Lcom/wangzan101/mika/cap/web/WebFiles;Lkotlin/jvm/functions/Function0;)V", "(Lcom/wangzan101/mika/cap/web/WebTabPool;Ljava/lang/String;Lcom/wangzan101/mika/cap/web/WebHost;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/cap/web/WebFiles;Lkotlin/jvm/functions/Function0;)V", "getCurrentTab$app_release", "()Lkotlin/jvm/functions/Function0;", "getHost$app_release", "()Lcom/wangzan101/mika/cap/web/WebHost;", "getClock$app_release", "getPool$app_release", "()Lcom/wangzan101/mika/cap/web/WebTabPool;", "getTaskId$app_release", "()Ljava/lang/String;", "getFiles$app_release", "()Lcom/wangzan101/mika/cap/web/WebFiles;", "getKeptNow$app_release", "value", "Lcom/wangzan101/mika/cap/web/WebScreen$KeepMark;", "keepMark", "getKeepMark", "()Lcom/wangzan101/mika/cap/web/WebScreen$KeepMark;", "setKeepMark$app_release", "(Lcom/wangzan101/mika/cap/web/WebScreen$KeepMark;)V", "scripts", "Ljava/util/WeakHashMap;", "Lcom/wangzan101/mika/cap/web/PageScript;", "getScripts$app_release", "()Ljava/util/WeakHashMap;", "readers", "Lcom/wangzan101/mika/core/cap/web/cdp/ReadScriptRunner;", "getReaders$app_release", "inputs", "Lcom/wangzan101/mika/cap/web/WebInput;", "getInputs$app_release", "inputStuck", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "getInputStuck$app_release", "pacing", "Lcom/wangzan101/mika/core/cap/web/cdp/InputPacing;", "getPacing$app_release", "()Lcom/wangzan101/mika/core/cap/web/cdp/InputPacing;", "history", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/cap/web/WebScreen$Snap;", "getHistory$app_release", "()Lkotlin/collections/ArrayDeque;", "counter", "", "getCounter$app_release", "()I", "setCounter$app_release", "(I)V", "internalReads", "getInternalReads$app_release", "setInternalReads$app_release", "script", "kotlin.jvm.PlatformType", "tab", "script$app_release", "input", "input$app_release", "dialogGuard", "", "dialogGuard$app_release", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "backendNodeId", "ref", "snapshotId", "backendNodeId$app_release", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "screenshotPng", "", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "waitStable", "", "timeoutMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "tapRef", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "swipe", "x1", "y1", "x2", "y2", "durationMs", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "historyBack", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hover", MainScreenWatch.KEY_AT, "Lcom/wangzan101/mika/core/cap/web/WebPoint;", "(Lcom/wangzan101/mika/core/cap/web/WebPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", MainScreenWatch.KEY_FROM, "to", "steps", "(Lcom/wangzan101/mika/core/cap/web/WebPoint;Lcom/wangzan101/mika/core/cap/web/WebPoint;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectOption", "option", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerDialog", "accept", "text", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pressCombo", "combo", "Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;", "(Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeText", "clearText", "openApp", "packageName", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listApps", "", "Lkotlin/Pair;", "readPage", "Lcom/wangzan101/mika/core/cap/web/PageText;", "maxChars", "offset", "scrollLazy", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "req", "Lcom/wangzan101/mika/core/cap/web/PageRead;", "(Lcom/wangzan101/mika/core/cap/web/PageRead;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluate", "Lcom/wangzan101/mika/core/cap/web/EvalJs;", "args", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runScript", "Lcom/wangzan101/mika/core/cap/web/ScriptRun;", "code", "bridge", "Lcom/wangzan101/mika/core/cap/web/ScriptBridge;", "(Ljava/lang/String;JLcom/wangzan101/mika/core/cap/web/ScriptBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigate", "Lcom/wangzan101/mika/core/cap/web/NavResult;", ImagesContract.URL, "newTab", "tabs", "Lcom/wangzan101/mika/core/cap/web/TabInfo;", "switchTab", "tabId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeTab", "keepOpen", "Lcom/wangzan101/mika/core/cap/web/KeepOpenResult;", "keep", HelperHandoff.KEY_REASON, "siteMode", "setSiteMode", "Lcom/wangzan101/mika/core/cap/web/SiteModeResult;", "mobile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captures", "Lcom/wangzan101/mika/core/cap/web/CapturedResponse;", "urlContains", "method", "sinceLastAction", "capture", "id", "waitFor", "Lcom/wangzan101/mika/core/cap/web/WaitOutcome;", "kind", "Lcom/wangzan101/mika/core/cap/web/WaitKind;", "(Lcom/wangzan101/mika/core/cap/web/WaitKind;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readBlob", "Lcom/wangzan101/mika/cap/web/PageScript$Blob;", "maxBytes", "readBlob$app_release", "(Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadName", "downloadName$app_release", "(Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloads", "Lcom/wangzan101/mika/core/cap/web/DownloadInfo;", "upload", "paths", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settle", "net", "Lcom/wangzan101/mika/cap/web/cdp/NetworkTracker;", "settle$app_release", "(Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/cap/web/cdp/NetworkTracker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cssScale", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;", "cssScale$app_release", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;Lcom/wangzan101/mika/cap/web/WebTab;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url$app_release", "(Lcom/wangzan101/mika/cap/web/WebTab;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TerminalActivity.EXTRA_TITLE, "title$app_release", "nextId", "nextId$app_release", "KeepMark", "Snap", "Target", "PageState", "Ready", "Reach", "Focus", "InputUncertain", "Spot", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebScreen implements WebPort {
    private static final Set<Integer> ALLOWED_KEYS;
    public static final String BACKGROUND_CRASHED = "the page crashed while loading";
    public static final String BACKGROUND_DIALOG = "the page opened a JavaScript dialog while loading";
    public static final String BACKGROUND_DOWNLOAD = "the address is a file download, not a page";
    public static final int BACKGROUND_READS = 3;
    private static final KeyCombo BACKSPACE;
    private static final Regex BLANK;
    public static final long CAP_MS = 3000;
    public static final String CLEARTEXT = "ERR_CLEARTEXT_NOT_PERMITTED";
    public static final long CONTENT_AFTER_SCROLL_CAP_MS = 2500;
    public static final long CONTENT_CAP_MS = 4000;
    public static final int CONTENT_EMPTY_POLLS = 6;
    public static final long CONTENT_POLL_MS = 250;
    public static final int CONTENT_STABLE_POLLS = 2;
    public static final String DEVTOOLS_REF = "devtools:";
    public static final String DOWNLOADS_UNAVAILABLE = "downloads are not available yet";
    public static final long DOWNLOAD_NAMING_CAP_MS = 1500;
    public static final long FOCUS_CAP_MS = 800;
    public static final String FOCUS_MOVED = "focus_moved";
    public static final long FOCUS_QUIET_MS = 150;
    public static final int FOCUS_TAPS = 2;
    public static final String HANDED_OVER = "handed_over";
    public static final long IDLE_SWIPE_MS = 450;
    public static final long INPUT_TIMEOUT_MS = 3000;
    public static final int KEEP_SNAPSHOTS = 4;
    public static final String KEY_NOT_ALLOWED = "key_not_allowed";
    public static final int MAX_LISTED_OPTIONS = 30;
    public static final int MIN_SCROLL_PX = 40;
    public static final long NAVIGATE_TIMEOUT_MS = 20000;
    public static final String NOT_A_SELECT = "not_a_select";
    public static final String NOT_EDITABLE = "not_editable";
    public static final String NO_FOCUS = "no_focus";
    public static final String NO_HISTORY = "no_history";
    public static final String NO_POOL = "this web port has no tab pool";
    public static final String NO_SUCH_OPTION = "no_such_option";
    public static final String NO_TAB = "no_tab_open";
    public static final String OBSCURED = "obscured";
    public static final String OFFSCREEN = "offscreen";
    public static final String OPTION_DISABLED = "option_disabled";
    public static final String PINCH_PROBE = "(function(){var v=window.visualViewport;if(!v)return '0';return (v.width<window.innerWidth*0.98||v.offsetLeft>1||v.offsetTop>1)?'1':'0';})()";
    public static final long POLL_MS = 100;
    public static final long QUIET_MS = 500;
    public static final long READBACK_CAP_MS = 1500;
    public static final long READBACK_QUIET_MS = 200;
    public static final long SCROLL_CAP_MS = 2000;
    public static final long SCROLL_QUIET_MS = 300;
    public static final long SCROLL_SWIPE_MS = 300;
    private static final KeyCombo SELECT_ALL;
    public static final String SELECT_DISABLED = "select_disabled";
    public static final String SELECT_NOT_APPLIED = "select_not_applied";
    public static final long SETTLE_CAP_MS = 5000;
    private static final ActionResult.Failed STALE;
    public static final String TAB_CRASHED = "tab_crashed";
    public static final String TAG = "MikaWebScreen";
    public static final int TYPE_ATTEMPTS = 2;
    private static final ActionResult.Failed UNCERTAIN;
    public static final long UNZOOM_SETTLE_MS = 120;
    public static final int UNZOOM_STEPS = 12;
    public static final String UPLOAD_NOT_OPENED = "upload_not_opened";
    public static final String UPLOAD_UNAVAILABLE = "upload_unavailable";
    public static final long WAIT_POLL_MS = 250;
    public static final int WAIT_TEXT_CHARS = 200000;
    private static final Semaphore backgroundReads;
    private final Function0<Long> clock;
    private int counter;
    private final Function0<WebTab> currentTab;
    private final WebFiles files;
    private final ArrayDeque<Snap> history;
    private final WebHost host;
    private final WeakHashMap<WebTab, CdpSession> inputStuck;
    private final WeakHashMap<WebTab, WebInput> inputs;
    private int internalReads;
    private volatile KeepMark keepMark;
    private final Function0<KeptPage> keptNow;
    private final InputPacing pacing;
    private final WebTabPool pool;
    private final WeakHashMap<WebTab, ReadScriptRunner> readers;
    private final WeakHashMap<WebTab, PageScript> scripts;
    private final String taskId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$InputUncertain;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InputUncertain extends Exception {
        public static final int $stable = 8;
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WaitKind.values().length];
            try {
                iArr[WaitKind.URL_CONTAINS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$answerDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {487, 492, UnixStat.DEFAULT_DIR_PERM}, m = "answerDialog", n = {"text", "tab", "accept", "tab", "before", "answered", "accept", "before", "answered", "settled", "accept"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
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
            return WebScreen.this.answerDialog(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$awaitChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, l = {256, 259, 260, 262, TarConstants.VERSION_OFFSET, TarConstants.VERSION_OFFSET}, m = "awaitChange", n = {"tab", "s", "deadline", "tab", "s", "deadline", "mut", "tab", "s", "was", "deadline", "mut", "tab", "s", "was", "deadline", "mut", "tab", "s", "was", "deadline", "mut"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1"})
    static final class C10911 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10911(Continuation<? super C10911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.awaitChange(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$capture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0}, l = {729, 730}, m = "capture", n = {"id"}, s = {"L$0"})
    static final class C10921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10921(Continuation<? super C10921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.capture(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$captures$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 0}, l = {723}, m = "captures", n = {"urlContains", "method", "sinceLastAction"}, s = {"L$0", "L$1", "Z$0"})
    static final class C10931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C10931(Continuation<? super C10931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.captures(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$checkScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 1, 1, 2, 2, 2}, l = {225, 226, 228}, m = "checkScreen", n = {"tab", "tab", "quiet", "tab", "snap", "quiet"}, s = {"L$0", "L$0", "Z$0", "L$0", "L$1", "Z$0"})
    static final class C10941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C10941(Continuation<? super C10941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.checkScreen(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$clearText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {}, l = {517}, m = "clearText", n = {}, s = {})
    static final class C10951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10951(Continuation<? super C10951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.clearText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$doubleTapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 1, 1}, l = {297, 298, 302}, m = "doubleTapRef", n = {"tab", "tab", "t"}, s = {"L$0", "L$0", "L$1"})
    static final class C10961 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10961(Continuation<? super C10961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.doubleTapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$drag$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 3}, l = {442, 443, 444, 446}, m = "drag", n = {MainScreenWatch.KEY_FROM, "to", "tab", "steps", "to", "tab", "steps", "tab", "a", "steps", "native"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0"})
    static final class C10991 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10991(Continuation<? super C10991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.drag(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$evaluate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0}, l = {575}, m = "evaluate", n = {"tab"}, s = {"L$0"})
    static final class C11001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11001(Continuation<? super C11001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.evaluate(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$frameGrid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {}, l = {217, 217, 218}, m = "frameGrid", n = {}, s = {})
    static final class C11011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11011(Continuation<? super C11011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.frameGrid(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$historyBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0}, l = {412, 413}, m = "historyBack", n = {"tab"}, s = {"L$0"})
    static final class C11031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11031(Continuation<? super C11031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.historyBack(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$hover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0}, l = {434, 435}, m = "hover", n = {"tab"}, s = {"L$0"})
    static final class C11051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11051(Continuation<? super C11051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.hover(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$idleScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {379, 387, 388, 392, 393, 403}, m = "idleScroll", n = {"tab", "fraction", "tab", "fraction", "tab", "fraction", "tab", "w", "h", "distance", "down", "tab", "w", "h", "distance", "down"}, s = {"L$0", "D$0", "L$0", "D$0", "L$0", "D$0", "L$0", "I$0", "I$1", "I$2", "I$3", "L$0", "I$0", "I$1", "I$2", "I$3"})
    static final class C11071 extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11071(Continuation<? super C11071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.idleScroll(0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$keepOpen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 0}, l = {696}, m = "keepOpen", n = {HelperHandoff.KEY_REASON, MainScreenWatch.KEY_NOW, "tab"}, s = {"L$0", "L$1", "L$2"})
    static final class C11081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11081(Continuation<? super C11081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.keepOpen(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$navigate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8}, l = {620, 623, 625, 631, 635, 640, 642, 644, 644}, m = "navigate", n = {ImagesContract.URL, "opened", ImagesContract.URL, "opened", "tab", ImagesContract.URL, "opened", "tab", "net", "downloadsBefore", "opened", "tab", "net", "upgraded", "downloadsBefore", "opened", "tab", "net", "upgraded", "downloadsBefore", "opened", "tab", "upgraded", "download", "error", "dialog", "opened", "tab", "upgraded", "download", "error", "dialog", "settled", "opened", "tab", "upgraded", "download", "error", "dialog", "settled", NotificationCompat.CATEGORY_STATUS, "opened", "tab", "upgraded", "download", "error", "dialog", "settled", NotificationCompat.CATEGORY_STATUS}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class C11101 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C11101(Continuation<? super C11101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.navigate(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {}, l = {196}, m = "peek", n = {}, s = {})
    static final class C11111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11111(Continuation<? super C11111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$readPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 1}, l = {532, 543}, m = "readPage", n = {"tab", "o"}, s = {"L$0", "L$0"})
    static final class C11141 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11141(Continuation<? super C11141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.readPage(0, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$runScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0}, l = {600}, m = "runScript", n = {"tab"}, s = {"L$0"})
    static final class C11151 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11151(Continuation<? super C11151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.runScript(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$screenshotPng$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {}, l = {204, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 206}, m = "screenshotPng", n = {}, s = {})
    static final class C11161 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11161(Continuation<? super C11161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.screenshotPng(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 8, 8}, l = {331, 332, 338, 348, 350, 351, 361, 363, 364}, m = "scroll", n = {"ref", "snapshotId", "tab", "s", "down", "tab", "s", "down", "w", "h", "tab", "s", "target", "down", "h", "tab", "s", "target", "down", "cx", "cy", "distance", "tab", "s", "target", "before", "down", "cx", "cy", "distance", "tab", "s", "target", "before", "down", "cx", "cy", "distance", "tab", "s", "target", "before", "s", "target", "before", "target", "before"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C11181 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11181(Continuation<? super C11181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.scroll(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$selectOption$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 1}, l = {455, 457}, m = "selectOption", n = {"option", "tab", "outcome"}, s = {"L$0", "L$1", "L$0"})
    static final class C11191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11191(Continuation<? super C11191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.selectOption(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$setSiteMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 1, 1, 2, 2}, l = {710, 713, 715}, m = "setSiteMode", n = {"tab", "mobile", "tab", KnowledgeIndex.SITE, "tab", KnowledgeIndex.SITE}, s = {"L$0", "Z$0", "L$0", "L$1", "L$0", "L$1"})
    static final class C11201 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11201(Continuation<? super C11201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.setSiteMode(false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0}, l = {183, 185}, m = "snapshot", n = {"tab"}, s = {"L$0"})
    static final class C11211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11211(Continuation<? super C11211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.snapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$tapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 1, 1}, l = {272, LZMA2Options.NICE_LEN_MAX, 277}, m = "tapRef", n = {"tab", "tab", "t"}, s = {"L$0", "L$0", "L$1"})
    static final class C11251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11251(Continuation<? super C11251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.tapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {}, l = {514}, m = "typeText", n = {}, s = {})
    static final class C11281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11281(Continuation<? super C11281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.typeText(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$upload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5}, l = {778, 779, 786, 790, 791, 795}, m = "upload", n = {"paths", "tab", "f", "tab", "f", "t", "tab", "f", "t", "prepared", "handed", "tab", "f", "t", "prepared", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "handed", "tab", "f", "prepared", "handed", "f", "prepared", "r", "handed"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class C11291 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C11291(Continuation<? super C11291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.upload(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$waitFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen", f = "WebScreen.kt", i = {0, 0, 0, 1, 1, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 6, 6, 6, 6, 6, 6}, l = {738, 739, 740, 747, 750, 755, 756}, m = "waitFor", n = {"tab", "timeoutMs", RootControl.KEY_START, "tab", RootControl.KEY_START, "kind", "value", "tab", "want", RootControl.KEY_START, "deadline", "kind", "value", "tab", "want", RootControl.KEY_START, "deadline", "kind", "value", "tab", "want", RootControl.KEY_START, "deadline"}, s = {"L$0", "J$0", "J$1", "L$0", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1"})
    static final class C11321 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11321(Continuation<? super C11321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebScreen.this.waitFor((WaitKind) null, (String) null, 0L, this);
        }
    }

    public WebScreen(Function0<WebTab> currentTab, WebHost host, Function0<Long> clock, WebTabPool webTabPool, String str, WebFiles webFiles, Function0<KeptPage> function0) {
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.currentTab = currentTab;
        this.host = host;
        this.clock = clock;
        this.pool = webTabPool;
        this.taskId = str;
        this.files = webFiles;
        this.keptNow = function0;
        this.scripts = new WeakHashMap<>();
        this.readers = new WeakHashMap<>();
        this.inputs = new WeakHashMap<>();
        this.inputStuck = new WeakHashMap<>();
        this.pacing = InputPacing.Companion.human$default(InputPacing.INSTANCE, null, null, 3, null);
        this.history = new ArrayDeque<>();
    }

    public /* synthetic */ WebScreen(Function0 function0, WebHost webHost, Function0 function1, WebTabPool webTabPool, String str, WebFiles webFiles, Function0 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, webHost, function1, (i & 8) != 0 ? null : webTabPool, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : webFiles, (i & 64) != 0 ? null : function2);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        return WebPort.DefaultImpls.appCopies(this, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
        return WebPort.DefaultImpls.awaitAppFree(this, str, num, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return WebPort.DefaultImpls.bulkCalendarInsert(this, list, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        return WebPort.DefaultImpls.checkAppAccess(this, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.clearAt(this, i, i2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.gesture(this, list, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return WebPort.DefaultImpls.getAfterTask(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        return WebPort.DefaultImpls.getAppAccess(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareAudio() {
        return WebPort.DefaultImpls.getCanShareAudio(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareImage() {
        return WebPort.DefaultImpls.getCanShareImage(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        return WebPort.DefaultImpls.isProtected(this, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
        return WebPort.DefaultImpls.nextEvent(this, str, str2, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.openAppCopy(this, str, i, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.openLink(this, str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        return WebPort.DefaultImpls.otherProfiles(this, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        return WebPort.DefaultImpls.readVisibleText(this, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
        return WebPort.DefaultImpls.setWheel(this, str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.shareAudio(this, str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.shareImage(this, str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.shareText(this, str, str2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
        return WebPort.DefaultImpls.systemAction(this, systemAction, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
        return WebPort.DefaultImpls.systemCommand(this, str, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.typeAt(this, i, i2, str, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
        return WebPort.DefaultImpls.waitFor(this, str, str2, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
        return WebPort.DefaultImpls.watchEvents(this, str, str2, j, i, continuation);
    }

    public final Function0<WebTab> getCurrentTab$app_release() {
        return this.currentTab;
    }

    /* JADX INFO: renamed from: getHost$app_release, reason: from getter */
    public final WebHost getHost() {
        return this.host;
    }

    public final Function0<Long> getClock$app_release() {
        return this.clock;
    }

    /* JADX INFO: renamed from: getPool$app_release, reason: from getter */
    public final WebTabPool getPool() {
        return this.pool;
    }

    /* JADX INFO: renamed from: getTaskId$app_release, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: getFiles$app_release, reason: from getter */
    public final WebFiles getFiles() {
        return this.files;
    }

    public final Function0<KeptPage> getKeptNow$app_release() {
        return this.keptNow;
    }

    public /* synthetic */ WebScreen(WebTabPool webTabPool, String str, WebHost webHost, Function0 function0, WebFiles webFiles, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webTabPool, str, webHost, function0, (i & 16) != 0 ? null : webFiles, (i & 32) != 0 ? null : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebScreen(final WebTabPool pool, final String taskId, WebHost host, Function0<Long> clock, WebFiles webFiles, Function0<KeptPage> function0) {
        this(new Function0() { // from class: com.wangzan101.mika.cap.web.WebScreen$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return pool.current(taskId);
            }
        }, host, clock, pool, taskId, webFiles, function0);
        Intrinsics.checkNotNullParameter(pool, "pool");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(clock, "clock");
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$KeepMark;", "", "tabId", "", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTabId", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KeepMark {
        public static final int $stable = 0;
        private final String reason;
        private final String tabId;

        public static /* synthetic */ KeepMark copy$default(KeepMark keepMark, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = keepMark.tabId;
            }
            if ((i & 2) != 0) {
                str2 = keepMark.reason;
            }
            return keepMark.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final KeepMark copy(String tabId, String reason) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new KeepMark(tabId, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeepMark)) {
                return false;
            }
            KeepMark keepMark = (KeepMark) other;
            return Intrinsics.areEqual(this.tabId, keepMark.tabId) && Intrinsics.areEqual(this.reason, keepMark.reason);
        }

        public int hashCode() {
            return (this.tabId.hashCode() * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "KeepMark(tabId=" + this.tabId + ", reason=" + this.reason + ")";
        }

        public KeepMark(String tabId, String reason) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.tabId = tabId;
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getTabId() {
            return this.tabId;
        }
    }

    public final KeepMark getKeepMark() {
        return this.keepMark;
    }

    public final void setKeepMark$app_release(KeepMark keepMark) {
        this.keepMark = keepMark;
    }

    public final WeakHashMap<WebTab, PageScript> getScripts$app_release() {
        return this.scripts;
    }

    public final WeakHashMap<WebTab, ReadScriptRunner> getReaders$app_release() {
        return this.readers;
    }

    public final WeakHashMap<WebTab, WebInput> getInputs$app_release() {
        return this.inputs;
    }

    public final WeakHashMap<WebTab, CdpSession> getInputStuck$app_release() {
        return this.inputStuck;
    }

    /* JADX INFO: renamed from: getPacing$app_release, reason: from getter */
    public final InputPacing getPacing() {
        return this.pacing;
    }

    public final ArrayDeque<Snap> getHistory$app_release() {
        return this.history;
    }

    /* JADX INFO: renamed from: getCounter$app_release, reason: from getter */
    public final int getCounter() {
        return this.counter;
    }

    public final void setCounter$app_release(int i) {
        this.counter = i;
    }

    /* JADX INFO: renamed from: getInternalReads$app_release, reason: from getter */
    public final int getInternalReads() {
        return this.internalReads;
    }

    public final void setInternalReads$app_release(int i) {
        this.internalReads = i;
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010)\u001a\u0004\u0018\u00010\u00032\u0006\u0010*\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Snap;", "", "id", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "key", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "locators", "", "Lcom/wangzan101/mika/core/screen/uistate/ElementLocator;", "scale", "", "mutations", "", "pageRefs", "", "backendIds", "", "anchors", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Anchor;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;Ljava/util/List;DJLjava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getTab", "()Lcom/wangzan101/mika/cap/web/WebTab;", "getKey", "getSnapshot", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "getLocators", "()Ljava/util/List;", "getScale", "()D", "getMutations", "()J", "getPageRefs", "()Ljava/util/Map;", "getBackendIds", "getAnchors", "pageRef", "ref", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Snap {
        public static final int $stable = 8;
        private final Map<String, ElementProbe.Anchor> anchors;
        private final Map<String, Integer> backendIds;
        private final String id;
        private final String key;
        private final List<ElementLocator> locators;
        private final long mutations;
        private final Map<String, String> pageRefs;
        private final double scale;
        private final ScreenSnapshot snapshot;
        private final WebTab tab;

        public Snap(String id, WebTab tab, String str, ScreenSnapshot snapshot, List<ElementLocator> locators, double d, long j, Map<String, String> map, Map<String, Integer> backendIds, Map<String, ElementProbe.Anchor> anchors) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            Intrinsics.checkNotNullParameter(locators, "locators");
            Intrinsics.checkNotNullParameter(backendIds, "backendIds");
            Intrinsics.checkNotNullParameter(anchors, "anchors");
            this.id = id;
            this.tab = tab;
            this.key = str;
            this.snapshot = snapshot;
            this.locators = locators;
            this.scale = d;
            this.mutations = j;
            this.pageRefs = map;
            this.backendIds = backendIds;
            this.anchors = anchors;
        }

        public final String getId() {
            return this.id;
        }

        public final WebTab getTab() {
            return this.tab;
        }

        public final String getKey() {
            return this.key;
        }

        public final ScreenSnapshot getSnapshot() {
            return this.snapshot;
        }

        public final List<ElementLocator> getLocators() {
            return this.locators;
        }

        public final double getScale() {
            return this.scale;
        }

        public final long getMutations() {
            return this.mutations;
        }

        public final Map<String, String> getPageRefs() {
            return this.pageRefs;
        }

        public /* synthetic */ Snap(String str, WebTab webTab, String str2, ScreenSnapshot screenSnapshot, List list, double d, long j, Map map, Map map2, Map map3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, webTab, str2, screenSnapshot, list, d, j, (i & 128) != 0 ? null : map, (i & 256) != 0 ? MapsKt.emptyMap() : map2, (i & 512) != 0 ? MapsKt.emptyMap() : map3);
        }

        public final Map<String, Integer> getBackendIds() {
            return this.backendIds;
        }

        public final Map<String, ElementProbe.Anchor> getAnchors() {
            return this.anchors;
        }

        public final String pageRef(String ref) {
            Intrinsics.checkNotNullParameter(ref, "ref");
            Map<String, String> map = this.pageRefs;
            return map == null ? ref : map.get(ref);
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Target;", "", "key", "", "ref", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "relocatedTo", "scale", "", "devtools", "", "point", "Lkotlin/Pair;", "", "covered", "cssPoint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/UiElement;Ljava/lang/String;DZLkotlin/Pair;ZLkotlin/Pair;)V", "getKey", "()Ljava/lang/String;", "getRef", "getElement", "()Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "getRelocatedTo", "getScale", "()D", "getDevtools", "()Z", "getPoint", "()Lkotlin/Pair;", "getCovered", "getCssPoint", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Target {
        public static final int $stable = 8;
        private final boolean covered;
        private final Pair<Integer, Integer> cssPoint;
        private final boolean devtools;
        private final UiElement element;
        private final String key;
        private final Pair<Integer, Integer> point;
        private final String ref;
        private final String relocatedTo;
        private final double scale;

        public Target(String key, String ref, UiElement element, String str, double d, boolean z, Pair<Integer, Integer> pair, boolean z2, Pair<Integer, Integer> pair2) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(ref, "ref");
            Intrinsics.checkNotNullParameter(element, "element");
            this.key = key;
            this.ref = ref;
            this.element = element;
            this.relocatedTo = str;
            this.scale = d;
            this.devtools = z;
            this.point = pair;
            this.covered = z2;
            this.cssPoint = pair2;
        }

        public /* synthetic */ Target(String str, String str2, UiElement uiElement, String str3, double d, boolean z, Pair pair, boolean z2, Pair pair2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, uiElement, str3, d, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : pair, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : pair2);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getRef() {
            return this.ref;
        }

        public final UiElement getElement() {
            return this.element;
        }

        public final String getRelocatedTo() {
            return this.relocatedTo;
        }

        public final double getScale() {
            return this.scale;
        }

        public final boolean getDevtools() {
            return this.devtools;
        }

        public final Pair<Integer, Integer> getPoint() {
            return this.point;
        }

        public final boolean getCovered() {
            return this.covered;
        }

        public final Pair<Integer, Integer> getCssPoint() {
            return this.cssPoint;
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$PageState;", "", ImagesContract.URL, "", "mutations", "", "fingerprint", "", "<init>", "(Ljava/lang/String;JI)V", "getUrl", "()Ljava/lang/String;", "getMutations", "()J", "getFingerprint", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PageState {
        public static final int $stable = 0;
        private final int fingerprint;
        private final long mutations;
        private final String url;

        public static /* synthetic */ PageState copy$default(PageState pageState, String str, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pageState.url;
            }
            if ((i2 & 2) != 0) {
                j = pageState.mutations;
            }
            if ((i2 & 4) != 0) {
                i = pageState.fingerprint;
            }
            return pageState.copy(str, j, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getMutations() {
            return this.mutations;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFingerprint() {
            return this.fingerprint;
        }

        public final PageState copy(String url, long mutations, int fingerprint) {
            return new PageState(url, mutations, fingerprint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageState)) {
                return false;
            }
            PageState pageState = (PageState) other;
            return Intrinsics.areEqual(this.url, pageState.url) && this.mutations == pageState.mutations && this.fingerprint == pageState.fingerprint;
        }

        public int hashCode() {
            String str = this.url;
            return ((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.mutations)) * 31) + Integer.hashCode(this.fingerprint);
        }

        public String toString() {
            return "PageState(url=" + this.url + ", mutations=" + this.mutations + ", fingerprint=" + this.fingerprint + ")";
        }

        public PageState(String str, long j, int i) {
            this.url = str;
            this.mutations = j;
            this.fingerprint = i;
        }

        public final int getFingerprint() {
            return this.fingerprint;
        }

        public final long getMutations() {
            return this.mutations;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Ready;", "", "Tab", "Fail", "Lcom/wangzan101/mika/cap/web/WebScreen$Ready$Fail;", "Lcom/wangzan101/mika/cap/web/WebScreen$Ready$Tab;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Ready {

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Ready$Tab;", "Lcom/wangzan101/mika/cap/web/WebScreen$Ready;", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "<init>", "(Lcom/wangzan101/mika/cap/web/WebTab;)V", "getTab", "()Lcom/wangzan101/mika/cap/web/WebTab;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Tab implements Ready {
            public static final int $stable = 8;
            private final WebTab tab;

            public Tab(WebTab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                this.tab = tab;
            }

            public final WebTab getTab() {
                return this.tab;
            }
        }

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Ready$Fail;", "Lcom/wangzan101/mika/cap/web/WebScreen$Ready;", "result", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ActionResult;)V", "getResult", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Fail implements Ready {
            public static final int $stable = 8;
            private final ActionResult result;

            public Fail(ActionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final ActionResult getResult() {
                return this.result;
            }
        }
    }

    public final synchronized PageScript script$app_release(WebTab tab) {
        PageScript pageScript;
        Intrinsics.checkNotNullParameter(tab, "tab");
        WeakHashMap<WebTab, PageScript> weakHashMap = this.scripts;
        pageScript = weakHashMap.get(tab);
        if (pageScript == null) {
            pageScript = new PageScript(tab, false, 2, null);
            weakHashMap.put(tab, pageScript);
        }
        return pageScript;
    }

    public final synchronized WebInput input$app_release(WebTab tab) {
        WebInput webInput;
        Intrinsics.checkNotNullParameter(tab, "tab");
        WeakHashMap<WebTab, WebInput> weakHashMap = this.inputs;
        webInput = weakHashMap.get(tab);
        if (webInput == null) {
            webInput = new WebInput(tab);
            weakHashMap.put(tab, webInput);
        }
        return webInput;
    }

    public final void dialogGuard$app_release(WebTab tab) throws WebDialogOpen {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (tab.getDialogs().getCurrent() != null) {
            throw new WebDialogOpen(tab.getId());
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ae A[Catch: all -> 0x00bc, LOOP:0: B:35:0x00a5->B:37:0x00ae, LOOP_END, TryCatch #0 {, blocks: (B:34:0x00a0, B:35:0x00a5, B:37:0x00ae, B:38:0x00b4), top: B:47:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        C11211 c11211;
        WebTab webTab;
        Snap snap;
        if (continuation instanceof C11211) {
            c11211 = (C11211) continuation;
            if ((c11211.label & Integer.MIN_VALUE) != 0) {
                c11211.label -= Integer.MIN_VALUE;
            } else {
                c11211 = new C11211(continuation);
            }
        } else {
            c11211 = new C11211(continuation);
        }
        C11211 c11212 = c11211;
        Object obj = c11212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11212.label;
        if (i != 0) {
            if (i == 1) {
                webTab = (WebTab) c11212.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            snap = (Snap) obj;
            synchronized (this.history) {
                this.history.addFirst(snap);
                while (this.history.size() > 4) {
                    this.history.removeLast();
                }
                Unit unit = Unit.INSTANCE;
            }
            return snap.getSnapshot();
        }
        ResultKt.throwOnFailure(obj);
        WebTab webTabInvoke = this.currentTab.invoke();
        if (webTabInvoke != null) {
            webTab = !webTabInvoke.getCrashed() ? webTabInvoke : null;
            if (webTab != null) {
                if (WebSnapshotOpsKt.borrowed(this, webTab)) {
                    c11212.L$0 = webTab;
                    c11212.label = 1;
                    if (WebSnapshotOpsKt.unzoom(this, webTab, c11212) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return WebSnapshotOpsKt.emptySnapshot(this, this.currentTab.invoke());
        WebTab webTab2 = webTab;
        String str = "w" + webTab2.getId() + "-" + nextId$app_release();
        c11212.L$0 = null;
        c11212.label = 2;
        obj = WebSnapshotOpsKt.read(this, webTab2, str, str, true, c11212);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        snap = (Snap) obj;
        synchronized (this.history) {
            this.history.addFirst(snap);
            while (this.history.size() > 4) {
                this.history.removeLast();
            }
            Unit unit2 = Unit.INSTANCE;
            return snap.getSnapshot();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        C11111 c11111;
        if (continuation instanceof C11111) {
            c11111 = (C11111) continuation;
            if ((c11111.label & Integer.MIN_VALUE) != 0) {
                c11111.label -= Integer.MIN_VALUE;
            } else {
                c11111 = new C11111(continuation);
            }
        } else {
            c11111 = new C11111(continuation);
        }
        C11111 c11112 = c11111;
        Object obj = c11112.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11112.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WebTab webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke != null) {
                if (webTabInvoke.getCrashed()) {
                    webTabInvoke = null;
                }
                if (webTabInvoke != null) {
                    String str = "w" + webTabInvoke.getId() + "-peek";
                    c11112.label = 1;
                    obj = WebSnapshotOpsKt.read(this, webTabInvoke, null, str, true, c11112);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return WebSnapshotOpsKt.emptySnapshot(this, this.currentTab.invoke());
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return ((Snap) obj).getSnapshot();
    }

    public final Integer backendNodeId$app_release(String ref, String snapshotId) {
        Snap next;
        Snap snap;
        Map<String, Integer> backendIds;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        synchronized (this.history) {
            Iterator<Snap> it = this.history.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getId(), snapshotId));
            snap = next;
        }
        if (snap == null || (backendIds = snap.getBackendIds()) == null) {
            return null;
        }
        return backendIds.get(ref);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        C11161 c11161;
        Bitmap bitmap;
        if (continuation instanceof C11161) {
            c11161 = (C11161) continuation;
            if ((c11161.label & Integer.MIN_VALUE) != 0) {
                c11161.label -= Integer.MIN_VALUE;
            } else {
                c11161 = new C11161(continuation);
            }
        } else {
            c11161 = new C11161(continuation);
        }
        Object objWithContext = c11161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11161.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            WebTab webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke != null) {
                if (webTabInvoke.getCrashed() || !WebSnapshotOpsKt.borrowed(this, webTabInvoke)) {
                    webTabInvoke = null;
                }
                if (webTabInvoke != null) {
                    c11161.label = 2;
                    objWithContext = WebSnapshotOpsKt.viewFrame(this, webTabInvoke, c11161);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bitmap = (Bitmap) objWithContext;
                    if (bitmap == null) {
                        return null;
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C11172 c11172 = new C11172(bitmap, null);
                    c11161.label = 3;
                    objWithContext = BuildersKt.withContext(io2, c11172, c11161);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            CoroutineDispatcher io3 = Dispatchers.getIO();
            WebScreen$screenshotPng$tab$2 webScreen$screenshotPng$tab$2 = new WebScreen$screenshotPng$tab$2(this, null);
            c11161.label = 1;
            objWithContext = BuildersKt.withContext(io3, webScreen$screenshotPng$tab$2, c11161);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(objWithContext);
        }
        if (i == 2) {
            ResultKt.throwOnFailure(objWithContext);
            bitmap = (Bitmap) objWithContext;
            if (bitmap == null) {
                return null;
            }
            CoroutineDispatcher io4 = Dispatchers.getIO();
            C11172 c11173 = new C11172(bitmap, null);
            c11161.label = 3;
            objWithContext = BuildersKt.withContext(io4, c11173, c11161);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$screenshotPng$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$screenshotPng$2", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ Bitmap $bmp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11172(Bitmap bitmap, Continuation<? super C11172> continuation) {
            super(2, continuation);
            this.$bmp = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11172(this.$bmp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C11172) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Bitmap bitmap = this.$bmp;
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                bitmap.recycle();
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        C11011 c11011;
        if (continuation instanceof C11011) {
            c11011 = (C11011) continuation;
            if ((c11011.label & Integer.MIN_VALUE) != 0) {
                c11011.label -= Integer.MIN_VALUE;
            } else {
                c11011 = new C11011(continuation);
            }
        } else {
            c11011 = new C11011(continuation);
        }
        Object objWithContext = c11011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11011.label;
        if (i != 0) {
            if (i == 1 || i == 2) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
        }
        ResultKt.throwOnFailure(objWithContext);
        WebTab webTabInvoke = this.currentTab.invoke();
        if (webTabInvoke == null || webTabInvoke.getCrashed() || !WebSnapshotOpsKt.borrowed(this, webTabInvoke)) {
            webTabInvoke = null;
        }
        if (webTabInvoke != null) {
            c11011.label = 1;
            objWithContext = WebSnapshotOpsKt.viewFrame(this, webTabInvoke, c11011);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            CoroutineDispatcher io2 = Dispatchers.getIO();
            WebScreen$frameGrid$bmp$1 webScreen$frameGrid$bmp$1 = new WebScreen$frameGrid$bmp$1(this, null);
            c11011.label = 2;
            objWithContext = BuildersKt.withContext(io2, webScreen$frameGrid$bmp$1, c11011);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Bitmap bitmap = (Bitmap) objWithContext;
        if (bitmap == null) {
            return null;
        }
        CoroutineDispatcher io3 = Dispatchers.getIO();
        C11022 c11022 = new C11022(bitmap, null);
        c11011.label = 3;
        objWithContext = BuildersKt.withContext(io3, c11022, c11011);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$frameGrid$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$frameGrid$2", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FrameGrid>, Object> {
        final /* synthetic */ Bitmap $bmp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11022(Bitmap bitmap, Continuation<? super C11022> continuation) {
            super(2, continuation);
            this.$bmp = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11022(this.$bmp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FrameGrid> continuation) {
            return ((C11022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$frameGrid$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {
            AnonymousClass1(Object obj) {
                super(2, obj, Bitmap.class, "getPixel", "getPixel(II)I", 0);
            }

            public final Integer invoke(int i, int i2) {
                return Integer.valueOf(((Bitmap) this.receiver).getPixel(i, i2));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
                return invoke(num.intValue(), num2.intValue());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return FrameGrid.INSTANCE.sample(this.$bmp.getWidth(), this.$bmp.getHeight(), new AnonymousClass1(this.$bmp));
            } finally {
                this.$bmp.recycle();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:46:0x010d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x014e A[LOOP:0: B:55:0x0148->B:57:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0111 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        C10941 c10941;
        WebTab webTab;
        WebTab webTab2;
        boolean z;
        ScreenSnapshot snapshot;
        PageFacts pageFacts;
        List<UiElement> elements;
        Iterator<T> it;
        ArrayList arrayList;
        Iterator<T> it2;
        ArrayList arrayList2;
        if (continuation instanceof C10941) {
            c10941 = (C10941) continuation;
            if ((c10941.label & Integer.MIN_VALUE) != 0) {
                c10941.label -= Integer.MIN_VALUE;
            } else {
                c10941 = new C10941(continuation);
            }
        } else {
            c10941 = new C10941(continuation);
        }
        C10941 c10942 = c10941;
        Object objAwaitQuiet = c10942.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10942.label;
        int i2 = 0;
        if (i != 0) {
            if (i == 1) {
                WebTab webTab3 = (WebTab) c10942.L$0;
                ResultKt.throwOnFailure(objAwaitQuiet);
                webTab = webTab3;
            } else {
                if (i == 2) {
                    z = c10942.Z$0;
                    WebTab webTab4 = (WebTab) c10942.L$0;
                    ResultKt.throwOnFailure(objAwaitQuiet);
                    webTab2 = webTab4;
                    snapshot = ((Snap) objAwaitQuiet).getSnapshot();
                    if (webTab2.getDialogs().getCurrent() != null) {
                        pageFacts = new PageFacts(false, CollectionsKt.emptyList());
                    } else {
                        PageScript pageScriptScript$app_release = script$app_release(webTab2);
                        c10942.L$0 = webTab2;
                        c10942.L$1 = snapshot;
                        c10942.Z$0 = z;
                        c10942.label = 3;
                        objAwaitQuiet = pageScriptScript$app_release.facts(c10942);
                        if (objAwaitQuiet == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    String packageName = snapshot.getPackageName();
                    WebBarrier webBarrier = WebBarrier.INSTANCE;
                    elements = snapshot.getElements();
                    if ((elements instanceof Collection) || !elements.isEmpty()) {
                        it = elements.iterator();
                        while (it.hasNext()) {
                            if (!((UiElement) it.next()).getMeaningful() && (i2 = i2 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    int i3 = i2;
                    boolean z2 = !z;
                    List listEmptyList = CollectionsKt.emptyList();
                    List<UiElement> elements2 = snapshot.getElements();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements2, 10));
                    it2 = elements2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((UiElement) it2.next()).getName());
                    }
                    arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (!StringsKt.isBlank((String) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    return webBarrier.classify(new WebFacts(new ScreenFacts(packageName, true, i3, z2, listEmptyList, arrayList2, pageFacts.getPasswordField(), false, null, 384, null), webTab2.getHttpErrorStatus(), pageFacts.getFrameUrls(), packageName));
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c10942.Z$0;
                snapshot = (ScreenSnapshot) c10942.L$1;
                webTab2 = (WebTab) c10942.L$0;
                ResultKt.throwOnFailure(objAwaitQuiet);
            }
            pageFacts = (PageFacts) objAwaitQuiet;
            String packageName2 = snapshot.getPackageName();
            WebBarrier webBarrier2 = WebBarrier.INSTANCE;
            elements = snapshot.getElements();
            if (elements instanceof Collection) {
                it = elements.iterator();
                while (it.hasNext()) {
                    if (!((UiElement) it.next()).getMeaningful()) {
                    }
                }
            } else {
                it = elements.iterator();
                while (it.hasNext()) {
                    if (!((UiElement) it.next()).getMeaningful()) {
                    }
                }
            }
            int i4 = i2;
            boolean z3 = !z;
            List listEmptyList2 = CollectionsKt.emptyList();
            List<UiElement> elements3 = snapshot.getElements();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements3, 10));
            it2 = elements3.iterator();
            while (it2.hasNext()) {
                arrayList.add(((UiElement) it2.next()).getName());
            }
            arrayList2 = new ArrayList();
            while (r2.hasNext()) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            return webBarrier2.classify(new WebFacts(new ScreenFacts(packageName2, true, i4, z3, listEmptyList2, arrayList2, pageFacts.getPasswordField(), false, null, 384, null), webTab2.getHttpErrorStatus(), pageFacts.getFrameUrls(), packageName2));
        }
        ResultKt.throwOnFailure(objAwaitQuiet);
        WebTab webTabInvoke = this.currentTab.invoke();
        if (webTabInvoke != null) {
            if (webTabInvoke.getCrashed()) {
                webTabInvoke = null;
            }
            webTab = webTabInvoke;
            if (webTab != null) {
                c10942.L$0 = webTab;
                c10942.label = 1;
                objAwaitQuiet = WebDevtoolsOpsKt.awaitQuiet(this, webTab, 500L, 3000L, c10942);
                if (objAwaitQuiet == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return ScreenDiagnosis.INSTANCE.classify(new ScreenFacts(null, false, 0, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, false, null, 384, null));
        boolean zBooleanValue = ((Boolean) objAwaitQuiet).booleanValue();
        String str = "w" + webTab.getId() + "-check";
        c10942.L$0 = webTab;
        c10942.Z$0 = zBooleanValue;
        c10942.label = 2;
        objAwaitQuiet = WebSnapshotOpsKt.read$default(this, webTab, null, str, false, c10942, 8, null);
        if (objAwaitQuiet == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab2 = webTab;
        z = zBooleanValue;
        snapshot = ((Snap) objAwaitQuiet).getSnapshot();
        if (webTab2.getDialogs().getCurrent() != null) {
            pageFacts = new PageFacts(false, CollectionsKt.emptyList());
        } else {
            PageScript pageScriptScript$app_release2 = script$app_release(webTab2);
            c10942.L$0 = webTab2;
            c10942.L$1 = snapshot;
            c10942.Z$0 = z;
            c10942.label = 3;
            objAwaitQuiet = pageScriptScript$app_release2.facts(c10942);
            if (objAwaitQuiet == coroutine_suspended) {
                return coroutine_suspended;
            }
            pageFacts = (PageFacts) objAwaitQuiet;
        }
        String packageName3 = snapshot.getPackageName();
        WebBarrier webBarrier3 = WebBarrier.INSTANCE;
        elements = snapshot.getElements();
        if (elements instanceof Collection) {
            it = elements.iterator();
            while (it.hasNext()) {
                if (!((UiElement) it.next()).getMeaningful()) {
                }
            }
        } else {
            it = elements.iterator();
            while (it.hasNext()) {
                if (!((UiElement) it.next()).getMeaningful()) {
                }
            }
        }
        int i5 = i2;
        boolean z4 = !z;
        List listEmptyList3 = CollectionsKt.emptyList();
        List<UiElement> elements4 = snapshot.getElements();
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements4, 10));
        it2 = elements4.iterator();
        while (it2.hasNext()) {
            arrayList.add(((UiElement) it2.next()).getName());
        }
        arrayList2 = new ArrayList();
        while (r2.hasNext()) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return webBarrier3.classify(new WebFacts(new ScreenFacts(packageName3, true, i5, z4, listEmptyList3, arrayList2, pageFacts.getPasswordField(), false, null, 384, null), webTab2.getHttpErrorStatus(), pageFacts.getFrameUrls(), packageName3));
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitStable(long j, Continuation<? super Boolean> continuation) {
        WebTab webTabInvoke = this.currentTab.invoke();
        if (webTabInvoke != null) {
            if (webTabInvoke.getCrashed()) {
                webTabInvoke = null;
            }
            WebTab webTab = webTabInvoke;
            if (webTab != null) {
                return WebDevtoolsOpsKt.awaitQuiet(this, webTab, 500L, j, continuation);
            }
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0110  */
    /* JADX WARN: Code duplicated, block: B:40:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x012c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x015c  */
    /* JADX WARN: Code duplicated, block: B:52:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0178, code lost:
    
        if (((java.lang.Number) r14).longValue() != r12) goto L55;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x016d -> B:53:0x0170). Please report as a decompilation issue!!! */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object awaitChange(long r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.WebScreen.awaitChange(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C11251 c11251;
        WebTab webTab;
        WebTab webTab2;
        Target target;
        Reach reach;
        if (continuation instanceof C11251) {
            c11251 = (C11251) continuation;
            if ((c11251.label & Integer.MIN_VALUE) != 0) {
                c11251.label -= Integer.MIN_VALUE;
            } else {
                c11251 = new C11251(continuation);
            }
        } else {
            c11251 = new C11251(continuation);
        }
        C11251 c11252 = c11251;
        Object objReachable = c11252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11252.label;
        if (i != 0) {
            if (i == 1) {
                webTab = (WebTab) c11252.L$0;
                ResultKt.throwOnFailure(objReachable);
            } else if (i == 2) {
                target = (Target) c11252.L$1;
                webTab2 = (WebTab) c11252.L$0;
                ResultKt.throwOnFailure(objReachable);
                reach = (Reach) objReachable;
                if (reach instanceof Reach.Point) {
                    if (reach instanceof Reach.Blocked) {
                        return ((Reach.Blocked) reach).getResult();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String relocatedTo = target.getRelocatedTo();
                C11262 c11262 = new C11262(webTab2, (Reach.Point) reach, null);
                c11252.L$0 = null;
                c11252.L$1 = null;
                c11252.label = 3;
                objReachable = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo, null, c11262, c11252, 4, null);
                if (objReachable == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objReachable);
            }
            return objReachable;
        }
        ResultKt.throwOnFailure(objReachable);
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        c11252.L$0 = tab;
        c11252.label = 1;
        Object objResolve = WebDevtoolsOpsKt.resolve(this, tab, str, str2, c11252);
        if (objResolve == coroutine_suspended) {
            return coroutine_suspended;
        }
        objReachable = objResolve;
        webTab = tab;
        Target target2 = (Target) objReachable;
        if (target2 == null) {
            return STALE;
        }
        c11252.L$0 = webTab;
        c11252.L$1 = target2;
        c11252.label = 2;
        objReachable = WebDevtoolsOpsKt.reachable(this, webTab, target2, c11252);
        if (objReachable == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab2 = webTab;
        target = target2;
        reach = (Reach) objReachable;
        if (reach instanceof Reach.Point) {
            if (reach instanceof Reach.Blocked) {
                return ((Reach.Blocked) reach).getResult();
            }
            throw new NoWhenBranchMatchedException();
        }
        String relocatedTo2 = target.getRelocatedTo();
        C11262 c11263 = new C11262(webTab2, (Reach.Point) reach, null);
        c11252.L$0 = null;
        c11252.L$1 = null;
        c11252.label = 3;
        objReachable = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo2, null, c11263, c11252, 4, null);
        if (objReachable == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objReachable;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$tapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$tapRef$2", f = "WebScreen.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
    static final class C11262 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ Reach.Point $p;
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11262(WebTab webTab, Reach.Point point, Continuation<? super C11262> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$p = point;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebScreen.this.new C11262(this.$tab, this.$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C11262) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebDevtoolsOpsKt.click(WebScreen.this, this.$tab, this.$p, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$tapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$tapXY$2", f = "WebScreen.kt", i = {}, l = {286, 290}, m = "invokeSuspend", n = {}, s = {})
    static final class C11272 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ WebTab $tab;
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11272(WebTab webTab, int i, int i2, Continuation<? super C11272> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebScreen.this.new C11272(this.$tab, this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C11272) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebDevtoolsOpsKt.cdp(WebScreen.this, this.$tab, "click", new WebScreen$tapXY$2$clicked$1(WebScreen.this, this.$tab, this.$x, this.$y, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(true);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.label = 2;
                if (WebScreen.this.input$app_release(this.$tab).tap(this.$x, this.$y, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(true);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        return WebTypingOpsKt.verified$default(this, tab, null, null, new C11272(tab, i, i2, null), continuation, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C10961 c10961;
        WebTab webTab;
        WebTab webTab2;
        Target target;
        Reach reach;
        if (continuation instanceof C10961) {
            c10961 = (C10961) continuation;
            if ((c10961.label & Integer.MIN_VALUE) != 0) {
                c10961.label -= Integer.MIN_VALUE;
            } else {
                c10961 = new C10961(continuation);
            }
        } else {
            c10961 = new C10961(continuation);
        }
        C10961 c10962 = c10961;
        Object objReachable = c10962.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10962.label;
        if (i != 0) {
            if (i == 1) {
                webTab = (WebTab) c10962.L$0;
                ResultKt.throwOnFailure(objReachable);
            } else if (i == 2) {
                target = (Target) c10962.L$1;
                webTab2 = (WebTab) c10962.L$0;
                ResultKt.throwOnFailure(objReachable);
                reach = (Reach) objReachable;
                if (reach instanceof Reach.Point) {
                    if (reach instanceof Reach.Blocked) {
                        return ((Reach.Blocked) reach).getResult();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String relocatedTo = target.getRelocatedTo();
                C10972 c10972 = new C10972(webTab2, (Reach.Point) reach, null);
                c10962.L$0 = null;
                c10962.L$1 = null;
                c10962.label = 3;
                objReachable = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo, null, c10972, c10962, 4, null);
                if (objReachable == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objReachable);
            }
            return objReachable;
        }
        ResultKt.throwOnFailure(objReachable);
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        c10962.L$0 = tab;
        c10962.label = 1;
        Object objResolve = WebDevtoolsOpsKt.resolve(this, tab, str, str2, c10962);
        if (objResolve == coroutine_suspended) {
            return coroutine_suspended;
        }
        objReachable = objResolve;
        webTab = tab;
        Target target2 = (Target) objReachable;
        if (target2 == null) {
            return STALE;
        }
        c10962.L$0 = webTab;
        c10962.L$1 = target2;
        c10962.label = 2;
        objReachable = WebDevtoolsOpsKt.reachable(this, webTab, target2, c10962);
        if (objReachable == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab2 = webTab;
        target = target2;
        reach = (Reach) objReachable;
        if (reach instanceof Reach.Point) {
            if (reach instanceof Reach.Blocked) {
                return ((Reach.Blocked) reach).getResult();
            }
            throw new NoWhenBranchMatchedException();
        }
        String relocatedTo2 = target.getRelocatedTo();
        C10972 c10973 = new C10972(webTab2, (Reach.Point) reach, null);
        c10962.L$0 = null;
        c10962.L$1 = null;
        c10962.label = 3;
        objReachable = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo2, null, c10973, c10962, 4, null);
        if (objReachable == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objReachable;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$doubleTapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$doubleTapRef$2", f = "WebScreen.kt", i = {}, l = {303, 303}, m = "invokeSuspend", n = {}, s = {})
    static final class C10972 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ Reach.Point $p;
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10972(WebTab webTab, Reach.Point point, Continuation<? super C10972> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$p = point;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebScreen.this.new C10972(this.$tab, this.$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C10972) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$doubleTapRef$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$doubleTapRef$2$1", f = "WebScreen.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
            final /* synthetic */ Reach.Point $p;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Reach.Point point, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$p = point;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$p, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (CdpDoubleClickKt.mouseDoubleClick((InputTrack) this.L$0, this.$p.getCssX(), this.$p.getCssY(), (4 & 4) != 0 ? 120L : 0L, this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebDevtoolsOpsKt.cdp(WebScreen.this, this.$tab, "double click", new AnonymousClass1(this.$p, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(true);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.label = 2;
                if (WebTypingOpsKt.nativeDoubleTap(WebScreen.this, this.$tab, this.$p.getX(), this.$p.getY(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$doubleTapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$doubleTapXY$2", f = "WebScreen.kt", i = {}, l = {311, 315}, m = "invokeSuspend", n = {}, s = {})
    static final class C10982 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ WebTab $tab;
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10982(WebTab webTab, int i, int i2, Continuation<? super C10982> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebScreen.this.new C10982(this.$tab, this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C10982) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebDevtoolsOpsKt.cdp(WebScreen.this, this.$tab, "double click", new WebScreen$doubleTapXY$2$clicked$1(WebScreen.this, this.$tab, this.$x, this.$y, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(true);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.label = 2;
                if (WebTypingOpsKt.nativeDoubleTap(WebScreen.this, this.$tab, this.$x, this.$y, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(true);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        return WebTypingOpsKt.verified$default(this, tab, null, null, new C10982(tab, i, i2, null), continuation, 6, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$swipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$swipe$2", f = "WebScreen.kt", i = {}, l = {323}, m = "invokeSuspend", n = {}, s = {})
    static final class C11222 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ WebTab $tab;
        final /* synthetic */ int $x1;
        final /* synthetic */ int $x2;
        final /* synthetic */ int $y1;
        final /* synthetic */ int $y2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11222(WebTab webTab, int i, int i2, int i3, int i4, long j, Continuation<? super C11222> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$x1 = i;
            this.$y1 = i2;
            this.$x2 = i3;
            this.$y2 = i4;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebScreen.this.new C11222(this.$tab, this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C11222) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WebScreen.this.input$app_release(this.$tab).swipe(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        return WebTypingOpsKt.verified$default(this, tab, null, null, new C11222(tab, i, i2, i3, i4, j, null), continuation, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x034e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0352  */
    /* JADX WARN: Code duplicated, block: B:110:0x0355  */
    /* JADX WARN: Code duplicated, block: B:113:0x0363  */
    /* JADX WARN: Code duplicated, block: B:115:0x0367  */
    /* JADX WARN: Code duplicated, block: B:116:0x036f  */
    /* JADX WARN: Code duplicated, block: B:119:0x03b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:124:0x03d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:127:0x03de  */
    /* JADX WARN: Code duplicated, block: B:128:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:130:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:135:0x03fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x040f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0414  */
    /* JADX WARN: Code duplicated, block: B:141:0x0417  */
    /* JADX WARN: Code duplicated, block: B:142:0x041a  */
    /* JADX WARN: Code duplicated, block: B:144:0x041e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0425  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x021a  */
    /* JADX WARN: Code duplicated, block: B:66:0x026e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0279  */
    /* JADX WARN: Code duplicated, block: B:69:0x027e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0281  */
    /* JADX WARN: Code duplicated, block: B:73:0x0287  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x02be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:94:0x0319 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x031a  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
        C11181 c11181;
        String str3;
        String str4;
        WebTab webTab;
        PageScript pageScript;
        boolean z2;
        int iIntValue;
        int iIntValue2;
        boolean z3;
        Target target;
        int i;
        boolean z4;
        int i2;
        int iCoerceAtLeast;
        int i3;
        int iIntValue3;
        Pair<Integer, Integer> point;
        Target target2;
        String ref;
        String key;
        Pair pair;
        boolean z5;
        Pair pair2;
        Object objWheelable;
        int i4;
        Pair pair3;
        int i5;
        WebTab webTab2;
        int i6;
        PageScript pageScript2;
        boolean z6;
        Target target3;
        PageScript pageScript3;
        Target target4;
        int i7;
        Object obj;
        WebTab webTab3;
        boolean z7;
        Target target5;
        boolean z8;
        WebTab webTab4;
        PageScript pageScript4;
        WebTab webTab5;
        Pair pair4;
        int i8;
        WebTab webTab6;
        int i9;
        PageScript pageScript5;
        boolean zBooleanValue;
        int i10;
        boolean z9;
        C11181 c11182;
        String str5;
        boolean z10;
        int i11;
        Integer numBoxInt;
        int i12;
        int iIntValue4;
        int iIntValue5;
        WebInput webInputInput$app_release;
        int i13;
        PageScript pageScript6;
        Target target6;
        Pair pair5;
        WebTab webTab7;
        Object obj2;
        C11181 c11183;
        PageScript pageScript7;
        Target target7;
        Pair pair6;
        String ref2;
        String key2;
        String relocatedTo;
        boolean z11;
        String relocatedTo2;
        if (continuation instanceof C11181) {
            c11181 = (C11181) continuation;
            if ((c11181.label & Integer.MIN_VALUE) != 0) {
                c11181.label -= Integer.MIN_VALUE;
            } else {
                c11181 = new C11181(continuation);
            }
        } else {
            c11181 = new C11181(continuation);
        }
        C11181 c11184 = c11181;
        Object objCenterOf = c11184.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11184.label) {
            case 0:
                ResultKt.throwOnFailure(objCenterOf);
                Ready yVar = WebSnapshotOpsKt.ready(this);
                if (yVar instanceof Ready.Fail) {
                    return ((Ready.Fail) yVar).getResult();
                }
                if (!(yVar instanceof Ready.Tab)) {
                    throw new NoWhenBranchMatchedException();
                }
                WebTab tab = ((Ready.Tab) yVar).getTab();
                PageScript pageScriptScript$app_release = script$app_release(tab);
                str3 = str;
                c11184.L$0 = str3;
                str4 = str2;
                c11184.L$1 = str4;
                c11184.L$2 = tab;
                c11184.L$3 = pageScriptScript$app_release;
                c11184.Z$0 = z;
                c11184.label = 1;
                Object objViewSize = WebDevtoolsOpsKt.viewSize(this, tab, c11184);
                if (objViewSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab = tab;
                objCenterOf = objViewSize;
                pageScript = pageScriptScript$app_release;
                z2 = z;
                Pair pair7 = (Pair) objCenterOf;
                iIntValue = ((Number) pair7.component1()).intValue();
                iIntValue2 = ((Number) pair7.component2()).intValue();
                if (str3 != null || str4 == null) {
                    z3 = z2;
                    target = null;
                    i = iIntValue2;
                } else {
                    c11184.L$0 = webTab;
                    c11184.L$1 = pageScript;
                    c11184.L$2 = null;
                    c11184.L$3 = null;
                    c11184.Z$0 = z2;
                    c11184.I$0 = iIntValue;
                    c11184.I$1 = iIntValue2;
                    c11184.label = 2;
                    Object objResolve = WebDevtoolsOpsKt.resolve(this, webTab, str3, str4, c11184);
                    if (objResolve == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z4 = z2;
                    i = iIntValue2;
                    objCenterOf = objResolve;
                    i2 = iIntValue;
                    target2 = (Target) objCenterOf;
                    if (target2 == null) {
                        return STALE;
                    }
                    iIntValue = i2;
                    z3 = z4;
                    target = target2;
                }
                if (target != null) {
                    if (!target.getDevtools()) {
                        String ref3 = target.getRef();
                        String key3 = target.getKey();
                        c11184.L$0 = webTab;
                        c11184.L$1 = pageScript;
                        c11184.L$2 = target;
                        c11184.L$3 = null;
                        c11184.Z$0 = z3;
                        c11184.I$0 = i;
                        c11184.label = 3;
                        objCenterOf = pageScript.centerOf(ref3, key3, c11184);
                        if (objCenterOf == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pair = (Pair) objCenterOf;
                        if (pair != null) {
                            z5 = z3;
                            point = TuplesKt.to(Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getFirst()).intValue(), target.getScale())), Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getSecond()).intValue(), target.getScale())));
                            if (point != null) {
                                z3 = z5;
                            }
                        }
                        return STALE;
                    }
                    point = target.getPoint();
                    if (point == null) {
                        return STALE;
                    }
                    iIntValue3 = point.getFirst().intValue();
                    int iIntValue6 = point.getSecond().intValue();
                    iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(((((target.getElement().getBounds().get(3).intValue() - target.getElement().getBounds().get(1).intValue()) * (i - 1)) / 999) * 6) / 10, i / 2), 40);
                    i3 = iIntValue6;
                } else {
                    int i14 = i / 2;
                    iCoerceAtLeast = (i * 4) / 10;
                    i3 = i14;
                    iIntValue3 = iIntValue / 2;
                }
                if (target != null) {
                    ref = target.getRef();
                } else {
                    ref = null;
                }
                if (target != null || (key = target.getKey()) == null) {
                    key = "default";
                }
                c11184.L$0 = webTab;
                c11184.L$1 = pageScript;
                c11184.L$2 = target;
                c11184.L$3 = null;
                c11184.Z$0 = z3;
                c11184.I$0 = iIntValue3;
                c11184.I$1 = i3;
                c11184.I$2 = iCoerceAtLeast;
                c11184.label = 4;
                objCenterOf = pageScript.scrollState(ref, key, c11184);
                if (objCenterOf == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair2 = (Pair) objCenterOf;
                c11184.L$0 = webTab;
                c11184.L$1 = pageScript;
                c11184.L$2 = target;
                c11184.L$3 = pair2;
                c11184.Z$0 = z3;
                c11184.I$0 = iIntValue3;
                c11184.I$1 = i3;
                c11184.I$2 = iCoerceAtLeast;
                c11184.label = 5;
                objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab, c11184);
                if (objWheelable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = i3;
                Target target8 = target;
                pair3 = pair2;
                objCenterOf = objWheelable;
                i5 = iCoerceAtLeast;
                webTab2 = webTab;
                i6 = iIntValue3;
                pageScript2 = pageScript;
                z6 = z3;
                target3 = target8;
                if (((Boolean) objCenterOf).booleanValue()) {
                    try {
                        webTab5 = webTab2;
                        pageScript3 = pageScript2;
                        target4 = target3;
                        pair4 = pair3;
                        z7 = z6;
                        i8 = i6;
                        try {
                            WebScreen$scroll$wheeled$1 webScreen$scroll$wheeled$1 = new WebScreen$scroll$wheeled$1(this, webTab5, i6, i4, z6, i5, null);
                            webTab3 = webTab5;
                            try {
                                c11184.L$0 = webTab3;
                                c11184.L$1 = pageScript3;
                                c11184.L$2 = target4;
                                pair3 = pair4;
                                try {
                                    c11184.L$3 = pair3;
                                    c11184.Z$0 = z7;
                                    c11184.I$0 = i8;
                                    c11184.I$1 = i4;
                                    c11184.I$2 = i5;
                                    c11184.label = 6;
                                    this = this;
                                    i7 = i8;
                                    try {
                                        objCenterOf = WebDevtoolsOpsKt.cdp(this, webTab3, "wheel", webScreen$scroll$wheeled$1, c11184);
                                        obj = coroutine_suspended;
                                        if (objCenterOf == obj) {
                                            return obj;
                                        }
                                        target5 = target4;
                                        z8 = z7;
                                        webTab4 = webTab3;
                                        pageScript4 = pageScript3;
                                        try {
                                            zBooleanValue = ((Boolean) objCenterOf).booleanValue();
                                            break;
                                        } catch (InputUncertain unused) {
                                            zBooleanValue = true;
                                        }
                                        PageScript pageScript8 = pageScript4;
                                        i13 = i7;
                                        pageScript5 = pageScript8;
                                        Target target9 = target5;
                                        z6 = z8;
                                        target3 = target9;
                                        if (zBooleanValue) {
                                            i10 = i13;
                                            webTab6 = webTab4;
                                            z9 = true;
                                        } else {
                                            i9 = i13;
                                            webTab6 = webTab4;
                                        }
                                        if (z9) {
                                            c11182 = c11184;
                                            str5 = null;
                                            z10 = true;
                                        } else {
                                            i11 = i5 / 2;
                                            if (z6) {
                                                numBoxInt = Boxing.boxInt(i4 + i11);
                                                i12 = i4 - i11;
                                            } else {
                                                numBoxInt = Boxing.boxInt(i4 - i11);
                                                i12 = i4 + i11;
                                            }
                                            Pair pair8 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                                            iIntValue4 = ((Number) pair8.component1()).intValue();
                                            iIntValue5 = ((Number) pair8.component2()).intValue();
                                            webInputInput$app_release = this.input$app_release(webTab6);
                                            c11184.L$0 = webTab6;
                                            c11184.L$1 = pageScript5;
                                            c11184.L$2 = target3;
                                            c11184.L$3 = pair3;
                                            c11184.label = 7;
                                            str5 = null;
                                            z10 = true;
                                            c11182 = c11184;
                                            if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                                                return obj;
                                            }
                                        }
                                        pageScript6 = pageScript5;
                                        target6 = target3;
                                        pair5 = pair3;
                                        c11182.L$0 = pageScript6;
                                        c11182.L$1 = target6;
                                        c11182.L$2 = pair5;
                                        c11182.L$3 = str5;
                                        c11182.label = 8;
                                        webTab7 = webTab6;
                                        obj2 = obj;
                                        c11183 = c11182;
                                        if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                                            return obj2;
                                        }
                                        pageScript7 = pageScript6;
                                        target7 = target6;
                                        pair6 = pair5;
                                        if (target7 != null) {
                                            ref2 = target7.getRef();
                                        } else {
                                            ref2 = str5;
                                        }
                                        if (target7 != null || (key2 = target7.getKey()) == null) {
                                            key2 = "default";
                                        }
                                        c11183.L$0 = target7;
                                        c11183.L$1 = pair6;
                                        c11183.L$2 = str5;
                                        c11183.label = 9;
                                        objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                                        if (objCenterOf == obj2) {
                                            return obj2;
                                        }
                                        Boolean boolBoxBoolean = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                                        if (target7 != null) {
                                            relocatedTo = target7.getRelocatedTo();
                                        } else {
                                            relocatedTo = str5;
                                        }
                                        if (relocatedTo != null) {
                                            z11 = z10;
                                        } else {
                                            z11 = false;
                                        }
                                        if (target7 != null) {
                                            relocatedTo2 = target7.getRelocatedTo();
                                        } else {
                                            relocatedTo2 = str5;
                                        }
                                        return new ActionResult.Ok(boolBoxBoolean, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                                    } catch (InputUncertain unused2) {
                                        obj = coroutine_suspended;
                                        target5 = target4;
                                        z8 = z7;
                                        webTab4 = webTab3;
                                        pageScript4 = pageScript3;
                                        zBooleanValue = true;
                                        PageScript pageScript9 = pageScript4;
                                        i13 = i7;
                                        pageScript5 = pageScript9;
                                        Target target10 = target5;
                                        z6 = z8;
                                        target3 = target10;
                                        if (zBooleanValue) {
                                            i10 = i13;
                                            webTab6 = webTab4;
                                            z9 = true;
                                        } else {
                                            i9 = i13;
                                            webTab6 = webTab4;
                                            i10 = i9;
                                            z9 = false;
                                        }
                                        if (z9) {
                                            i11 = i5 / 2;
                                            if (z6) {
                                                numBoxInt = Boxing.boxInt(i4 + i11);
                                                i12 = i4 - i11;
                                            } else {
                                                numBoxInt = Boxing.boxInt(i4 - i11);
                                                i12 = i4 + i11;
                                            }
                                            Pair pair9 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                                            iIntValue4 = ((Number) pair9.component1()).intValue();
                                            iIntValue5 = ((Number) pair9.component2()).intValue();
                                            webInputInput$app_release = this.input$app_release(webTab6);
                                            c11184.L$0 = webTab6;
                                            c11184.L$1 = pageScript5;
                                            c11184.L$2 = target3;
                                            c11184.L$3 = pair3;
                                            c11184.label = 7;
                                            str5 = null;
                                            z10 = true;
                                            c11182 = c11184;
                                            if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                                                return obj;
                                            }
                                        } else {
                                            c11182 = c11184;
                                            str5 = null;
                                            z10 = true;
                                        }
                                        pageScript6 = pageScript5;
                                        target6 = target3;
                                        pair5 = pair3;
                                        c11182.L$0 = pageScript6;
                                        c11182.L$1 = target6;
                                        c11182.L$2 = pair5;
                                        c11182.L$3 = str5;
                                        c11182.label = 8;
                                        webTab7 = webTab6;
                                        obj2 = obj;
                                        c11183 = c11182;
                                        if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                                            return obj2;
                                        }
                                        pageScript7 = pageScript6;
                                        target7 = target6;
                                        pair6 = pair5;
                                        if (target7 != null) {
                                            ref2 = target7.getRef();
                                        } else {
                                            ref2 = str5;
                                        }
                                        if (target7 != null) {
                                            key2 = "default";
                                        } else {
                                            key2 = "default";
                                        }
                                        c11183.L$0 = target7;
                                        c11183.L$1 = pair6;
                                        c11183.L$2 = str5;
                                        c11183.label = 9;
                                        objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                                        if (objCenterOf == obj2) {
                                            return obj2;
                                        }
                                        Boolean boolBoxBoolean2 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                                        if (target7 != null) {
                                            relocatedTo = target7.getRelocatedTo();
                                        } else {
                                            relocatedTo = str5;
                                        }
                                        if (relocatedTo != null) {
                                            z11 = z10;
                                        } else {
                                            z11 = false;
                                        }
                                        if (target7 != null) {
                                            relocatedTo2 = target7.getRelocatedTo();
                                        } else {
                                            relocatedTo2 = str5;
                                        }
                                        return new ActionResult.Ok(boolBoxBoolean2, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                                    }
                                } catch (InputUncertain unused3) {
                                    this = this;
                                    i7 = i8;
                                }
                            } catch (InputUncertain unused4) {
                                i7 = i8;
                                pair3 = pair4;
                                obj = coroutine_suspended;
                                target5 = target4;
                                z8 = z7;
                                webTab4 = webTab3;
                                pageScript4 = pageScript3;
                                zBooleanValue = true;
                                PageScript pageScript10 = pageScript4;
                                i13 = i7;
                                pageScript5 = pageScript10;
                                Target target11 = target5;
                                z6 = z8;
                                target3 = target11;
                                if (zBooleanValue) {
                                    i10 = i13;
                                    webTab6 = webTab4;
                                    z9 = true;
                                } else {
                                    i9 = i13;
                                    webTab6 = webTab4;
                                    i10 = i9;
                                    z9 = false;
                                }
                                if (z9) {
                                    i11 = i5 / 2;
                                    if (z6) {
                                        numBoxInt = Boxing.boxInt(i4 + i11);
                                        i12 = i4 - i11;
                                    } else {
                                        numBoxInt = Boxing.boxInt(i4 - i11);
                                        i12 = i4 + i11;
                                    }
                                    Pair pair10 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                                    iIntValue4 = ((Number) pair10.component1()).intValue();
                                    iIntValue5 = ((Number) pair10.component2()).intValue();
                                    webInputInput$app_release = this.input$app_release(webTab6);
                                    c11184.L$0 = webTab6;
                                    c11184.L$1 = pageScript5;
                                    c11184.L$2 = target3;
                                    c11184.L$3 = pair3;
                                    c11184.label = 7;
                                    str5 = null;
                                    z10 = true;
                                    c11182 = c11184;
                                    if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                                        return obj;
                                    }
                                } else {
                                    c11182 = c11184;
                                    str5 = null;
                                    z10 = true;
                                }
                                pageScript6 = pageScript5;
                                target6 = target3;
                                pair5 = pair3;
                                c11182.L$0 = pageScript6;
                                c11182.L$1 = target6;
                                c11182.L$2 = pair5;
                                c11182.L$3 = str5;
                                c11182.label = 8;
                                webTab7 = webTab6;
                                obj2 = obj;
                                c11183 = c11182;
                                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                                    return obj2;
                                }
                                pageScript7 = pageScript6;
                                target7 = target6;
                                pair6 = pair5;
                                if (target7 != null) {
                                    ref2 = target7.getRef();
                                } else {
                                    ref2 = str5;
                                }
                                if (target7 != null) {
                                    key2 = "default";
                                } else {
                                    key2 = "default";
                                }
                                c11183.L$0 = target7;
                                c11183.L$1 = pair6;
                                c11183.L$2 = str5;
                                c11183.label = 9;
                                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                                if (objCenterOf == obj2) {
                                    return obj2;
                                }
                                Boolean boolBoxBoolean3 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                                if (target7 != null) {
                                    relocatedTo = target7.getRelocatedTo();
                                } else {
                                    relocatedTo = str5;
                                }
                                if (relocatedTo != null) {
                                    z11 = z10;
                                } else {
                                    z11 = false;
                                }
                                if (target7 != null) {
                                    relocatedTo2 = target7.getRelocatedTo();
                                } else {
                                    relocatedTo2 = str5;
                                }
                                return new ActionResult.Ok(boolBoxBoolean3, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                            }
                        } catch (InputUncertain unused5) {
                            webTab3 = webTab5;
                        }
                    } catch (InputUncertain unused6) {
                        pageScript3 = pageScript2;
                        target4 = target3;
                        i7 = i6;
                        obj = coroutine_suspended;
                        webTab3 = webTab2;
                        z7 = z6;
                        this = this;
                    }
                } else {
                    PageScript pageScript11 = pageScript2;
                    int i15 = i6;
                    obj = coroutine_suspended;
                    webTab6 = webTab2;
                    this = this;
                    i9 = i15;
                    pageScript5 = pageScript11;
                }
                i10 = i9;
                z9 = false;
                if (z9) {
                    i11 = i5 / 2;
                    if (z6) {
                        numBoxInt = Boxing.boxInt(i4 + i11);
                        i12 = i4 - i11;
                    } else {
                        numBoxInt = Boxing.boxInt(i4 - i11);
                        i12 = i4 + i11;
                    }
                    Pair pair11 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                    iIntValue4 = ((Number) pair11.component1()).intValue();
                    iIntValue5 = ((Number) pair11.component2()).intValue();
                    webInputInput$app_release = this.input$app_release(webTab6);
                    c11184.L$0 = webTab6;
                    c11184.L$1 = pageScript5;
                    c11184.L$2 = target3;
                    c11184.L$3 = pair3;
                    c11184.label = 7;
                    str5 = null;
                    z10 = true;
                    c11182 = c11184;
                    if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                        return obj;
                    }
                } else {
                    c11182 = c11184;
                    str5 = null;
                    z10 = true;
                }
                pageScript6 = pageScript5;
                target6 = target3;
                pair5 = pair3;
                c11182.L$0 = pageScript6;
                c11182.L$1 = target6;
                c11182.L$2 = pair5;
                c11182.L$3 = str5;
                c11182.label = 8;
                webTab7 = webTab6;
                obj2 = obj;
                c11183 = c11182;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                    return obj2;
                }
                pageScript7 = pageScript6;
                target7 = target6;
                pair6 = pair5;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean4 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean4, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 1:
                z2 = c11184.Z$0;
                PageScript pageScript12 = (PageScript) c11184.L$3;
                WebTab webTab8 = (WebTab) c11184.L$2;
                String str6 = (String) c11184.L$1;
                String str7 = (String) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                pageScript = pageScript12;
                str3 = str7;
                webTab = webTab8;
                str4 = str6;
                Pair pair12 = (Pair) objCenterOf;
                iIntValue = ((Number) pair12.component1()).intValue();
                iIntValue2 = ((Number) pair12.component2()).intValue();
                if (str3 != null) {
                }
                z3 = z2;
                target = null;
                i = iIntValue2;
                if (target != null) {
                    if (!target.getDevtools()) {
                        String ref4 = target.getRef();
                        String key4 = target.getKey();
                        c11184.L$0 = webTab;
                        c11184.L$1 = pageScript;
                        c11184.L$2 = target;
                        c11184.L$3 = null;
                        c11184.Z$0 = z3;
                        c11184.I$0 = i;
                        c11184.label = 3;
                        objCenterOf = pageScript.centerOf(ref4, key4, c11184);
                        if (objCenterOf == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pair = (Pair) objCenterOf;
                        if (pair != null) {
                            z5 = z3;
                            point = TuplesKt.to(Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getFirst()).intValue(), target.getScale())), Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getSecond()).intValue(), target.getScale())));
                            if (point != null) {
                                z3 = z5;
                            }
                        }
                        return STALE;
                    }
                    point = target.getPoint();
                    if (point == null) {
                        return STALE;
                    }
                    iIntValue3 = point.getFirst().intValue();
                    int iIntValue7 = point.getSecond().intValue();
                    iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(((((target.getElement().getBounds().get(3).intValue() - target.getElement().getBounds().get(1).intValue()) * (i - 1)) / 999) * 6) / 10, i / 2), 40);
                    i3 = iIntValue7;
                } else {
                    int i16 = i / 2;
                    iCoerceAtLeast = (i * 4) / 10;
                    i3 = i16;
                    iIntValue3 = iIntValue / 2;
                }
                if (target != null) {
                    ref = target.getRef();
                } else {
                    ref = null;
                }
                if (target != null) {
                    key = "default";
                } else {
                    key = "default";
                }
                c11184.L$0 = webTab;
                c11184.L$1 = pageScript;
                c11184.L$2 = target;
                c11184.L$3 = null;
                c11184.Z$0 = z3;
                c11184.I$0 = iIntValue3;
                c11184.I$1 = i3;
                c11184.I$2 = iCoerceAtLeast;
                c11184.label = 4;
                objCenterOf = pageScript.scrollState(ref, key, c11184);
                if (objCenterOf == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair2 = (Pair) objCenterOf;
                c11184.L$0 = webTab;
                c11184.L$1 = pageScript;
                c11184.L$2 = target;
                c11184.L$3 = pair2;
                c11184.Z$0 = z3;
                c11184.I$0 = iIntValue3;
                c11184.I$1 = i3;
                c11184.I$2 = iCoerceAtLeast;
                c11184.label = 5;
                objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab, c11184);
                if (objWheelable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = i3;
                Target target12 = target;
                pair3 = pair2;
                objCenterOf = objWheelable;
                i5 = iCoerceAtLeast;
                webTab2 = webTab;
                i6 = iIntValue3;
                pageScript2 = pageScript;
                z6 = z3;
                target3 = target12;
                if (((Boolean) objCenterOf).booleanValue()) {
                    webTab5 = webTab2;
                    pageScript3 = pageScript2;
                    target4 = target3;
                    pair4 = pair3;
                    z7 = z6;
                    i8 = i6;
                    WebScreen$scroll$wheeled$1 webScreen$scroll$wheeled$2 = new WebScreen$scroll$wheeled$1(this, webTab5, i6, i4, z6, i5, null);
                    webTab3 = webTab5;
                    c11184.L$0 = webTab3;
                    c11184.L$1 = pageScript3;
                    c11184.L$2 = target4;
                    pair3 = pair4;
                    c11184.L$3 = pair3;
                    c11184.Z$0 = z7;
                    c11184.I$0 = i8;
                    c11184.I$1 = i4;
                    c11184.I$2 = i5;
                    c11184.label = 6;
                    this = this;
                    i7 = i8;
                    objCenterOf = WebDevtoolsOpsKt.cdp(this, webTab3, "wheel", webScreen$scroll$wheeled$2, c11184);
                    obj = coroutine_suspended;
                    if (objCenterOf == obj) {
                        return obj;
                    }
                    target5 = target4;
                    z8 = z7;
                    webTab4 = webTab3;
                    pageScript4 = pageScript3;
                    zBooleanValue = ((Boolean) objCenterOf).booleanValue();
                    PageScript pageScript13 = pageScript4;
                    i13 = i7;
                    pageScript5 = pageScript13;
                    Target target13 = target5;
                    z6 = z8;
                    target3 = target13;
                    if (zBooleanValue) {
                        i10 = i13;
                        webTab6 = webTab4;
                        z9 = true;
                    } else {
                        i9 = i13;
                        webTab6 = webTab4;
                    }
                    if (z9) {
                        i11 = i5 / 2;
                        if (z6) {
                            numBoxInt = Boxing.boxInt(i4 + i11);
                            i12 = i4 - i11;
                        } else {
                            numBoxInt = Boxing.boxInt(i4 - i11);
                            i12 = i4 + i11;
                        }
                        Pair pair13 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                        iIntValue4 = ((Number) pair13.component1()).intValue();
                        iIntValue5 = ((Number) pair13.component2()).intValue();
                        webInputInput$app_release = this.input$app_release(webTab6);
                        c11184.L$0 = webTab6;
                        c11184.L$1 = pageScript5;
                        c11184.L$2 = target3;
                        c11184.L$3 = pair3;
                        c11184.label = 7;
                        str5 = null;
                        z10 = true;
                        c11182 = c11184;
                        if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                            return obj;
                        }
                    } else {
                        c11182 = c11184;
                        str5 = null;
                        z10 = true;
                    }
                    pageScript6 = pageScript5;
                    target6 = target3;
                    pair5 = pair3;
                    c11182.L$0 = pageScript6;
                    c11182.L$1 = target6;
                    c11182.L$2 = pair5;
                    c11182.L$3 = str5;
                    c11182.label = 8;
                    webTab7 = webTab6;
                    obj2 = obj;
                    c11183 = c11182;
                    if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                        return obj2;
                    }
                    pageScript7 = pageScript6;
                    target7 = target6;
                    pair6 = pair5;
                    if (target7 != null) {
                        ref2 = target7.getRef();
                    } else {
                        ref2 = str5;
                    }
                    if (target7 != null) {
                        key2 = "default";
                    } else {
                        key2 = "default";
                    }
                    c11183.L$0 = target7;
                    c11183.L$1 = pair6;
                    c11183.L$2 = str5;
                    c11183.label = 9;
                    objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                    if (objCenterOf == obj2) {
                        return obj2;
                    }
                    Boolean boolBoxBoolean5 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                    if (target7 != null) {
                        relocatedTo = target7.getRelocatedTo();
                    } else {
                        relocatedTo = str5;
                    }
                    if (relocatedTo != null) {
                        z11 = z10;
                    } else {
                        z11 = false;
                    }
                    if (target7 != null) {
                        relocatedTo2 = target7.getRelocatedTo();
                    } else {
                        relocatedTo2 = str5;
                    }
                    return new ActionResult.Ok(boolBoxBoolean5, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                }
                PageScript pageScript14 = pageScript2;
                int i17 = i6;
                obj = coroutine_suspended;
                webTab6 = webTab2;
                this = this;
                i9 = i17;
                pageScript5 = pageScript14;
                i10 = i9;
                z9 = false;
                if (z9) {
                    i11 = i5 / 2;
                    if (z6) {
                        numBoxInt = Boxing.boxInt(i4 + i11);
                        i12 = i4 - i11;
                    } else {
                        numBoxInt = Boxing.boxInt(i4 - i11);
                        i12 = i4 + i11;
                    }
                    Pair pair14 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                    iIntValue4 = ((Number) pair14.component1()).intValue();
                    iIntValue5 = ((Number) pair14.component2()).intValue();
                    webInputInput$app_release = this.input$app_release(webTab6);
                    c11184.L$0 = webTab6;
                    c11184.L$1 = pageScript5;
                    c11184.L$2 = target3;
                    c11184.L$3 = pair3;
                    c11184.label = 7;
                    str5 = null;
                    z10 = true;
                    c11182 = c11184;
                    if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                        return obj;
                    }
                } else {
                    c11182 = c11184;
                    str5 = null;
                    z10 = true;
                }
                pageScript6 = pageScript5;
                target6 = target3;
                pair5 = pair3;
                c11182.L$0 = pageScript6;
                c11182.L$1 = target6;
                c11182.L$2 = pair5;
                c11182.L$3 = str5;
                c11182.label = 8;
                webTab7 = webTab6;
                obj2 = obj;
                c11183 = c11182;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                    return obj2;
                }
                pageScript7 = pageScript6;
                target7 = target6;
                pair6 = pair5;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean6 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean6, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 2:
                i = c11184.I$1;
                i2 = c11184.I$0;
                z4 = c11184.Z$0;
                pageScript = (PageScript) c11184.L$1;
                webTab = (WebTab) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                target2 = (Target) objCenterOf;
                if (target2 == null) {
                    return STALE;
                }
                iIntValue = i2;
                z3 = z4;
                target = target2;
                if (target != null) {
                    if (!target.getDevtools()) {
                        String ref5 = target.getRef();
                        String key5 = target.getKey();
                        c11184.L$0 = webTab;
                        c11184.L$1 = pageScript;
                        c11184.L$2 = target;
                        c11184.L$3 = null;
                        c11184.Z$0 = z3;
                        c11184.I$0 = i;
                        c11184.label = 3;
                        objCenterOf = pageScript.centerOf(ref5, key5, c11184);
                        if (objCenterOf == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pair = (Pair) objCenterOf;
                        if (pair != null) {
                            z5 = z3;
                            point = TuplesKt.to(Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getFirst()).intValue(), target.getScale())), Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getSecond()).intValue(), target.getScale())));
                            if (point != null) {
                                z3 = z5;
                            }
                        }
                        return STALE;
                    }
                    point = target.getPoint();
                    if (point == null) {
                        return STALE;
                    }
                    iIntValue3 = point.getFirst().intValue();
                    int iIntValue8 = point.getSecond().intValue();
                    iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(((((target.getElement().getBounds().get(3).intValue() - target.getElement().getBounds().get(1).intValue()) * (i - 1)) / 999) * 6) / 10, i / 2), 40);
                    i3 = iIntValue8;
                } else {
                    int i18 = i / 2;
                    iCoerceAtLeast = (i * 4) / 10;
                    i3 = i18;
                    iIntValue3 = iIntValue / 2;
                }
                if (target != null) {
                    ref = target.getRef();
                } else {
                    ref = null;
                }
                if (target != null) {
                    key = "default";
                } else {
                    key = "default";
                }
                c11184.L$0 = webTab;
                c11184.L$1 = pageScript;
                c11184.L$2 = target;
                c11184.L$3 = null;
                c11184.Z$0 = z3;
                c11184.I$0 = iIntValue3;
                c11184.I$1 = i3;
                c11184.I$2 = iCoerceAtLeast;
                c11184.label = 4;
                objCenterOf = pageScript.scrollState(ref, key, c11184);
                if (objCenterOf == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair2 = (Pair) objCenterOf;
                c11184.L$0 = webTab;
                c11184.L$1 = pageScript;
                c11184.L$2 = target;
                c11184.L$3 = pair2;
                c11184.Z$0 = z3;
                c11184.I$0 = iIntValue3;
                c11184.I$1 = i3;
                c11184.I$2 = iCoerceAtLeast;
                c11184.label = 5;
                objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab, c11184);
                if (objWheelable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = i3;
                Target target14 = target;
                pair3 = pair2;
                objCenterOf = objWheelable;
                i5 = iCoerceAtLeast;
                webTab2 = webTab;
                i6 = iIntValue3;
                pageScript2 = pageScript;
                z6 = z3;
                target3 = target14;
                if (((Boolean) objCenterOf).booleanValue()) {
                    webTab5 = webTab2;
                    pageScript3 = pageScript2;
                    target4 = target3;
                    pair4 = pair3;
                    z7 = z6;
                    i8 = i6;
                    WebScreen$scroll$wheeled$1 webScreen$scroll$wheeled$3 = new WebScreen$scroll$wheeled$1(this, webTab5, i6, i4, z6, i5, null);
                    webTab3 = webTab5;
                    c11184.L$0 = webTab3;
                    c11184.L$1 = pageScript3;
                    c11184.L$2 = target4;
                    pair3 = pair4;
                    c11184.L$3 = pair3;
                    c11184.Z$0 = z7;
                    c11184.I$0 = i8;
                    c11184.I$1 = i4;
                    c11184.I$2 = i5;
                    c11184.label = 6;
                    this = this;
                    i7 = i8;
                    objCenterOf = WebDevtoolsOpsKt.cdp(this, webTab3, "wheel", webScreen$scroll$wheeled$3, c11184);
                    obj = coroutine_suspended;
                    if (objCenterOf == obj) {
                        return obj;
                    }
                    target5 = target4;
                    z8 = z7;
                    webTab4 = webTab3;
                    pageScript4 = pageScript3;
                    zBooleanValue = ((Boolean) objCenterOf).booleanValue();
                    PageScript pageScript15 = pageScript4;
                    i13 = i7;
                    pageScript5 = pageScript15;
                    Target target15 = target5;
                    z6 = z8;
                    target3 = target15;
                    if (zBooleanValue) {
                        i10 = i13;
                        webTab6 = webTab4;
                        z9 = true;
                    } else {
                        i9 = i13;
                        webTab6 = webTab4;
                    }
                    if (z9) {
                        i11 = i5 / 2;
                        if (z6) {
                            numBoxInt = Boxing.boxInt(i4 + i11);
                            i12 = i4 - i11;
                        } else {
                            numBoxInt = Boxing.boxInt(i4 - i11);
                            i12 = i4 + i11;
                        }
                        Pair pair15 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                        iIntValue4 = ((Number) pair15.component1()).intValue();
                        iIntValue5 = ((Number) pair15.component2()).intValue();
                        webInputInput$app_release = this.input$app_release(webTab6);
                        c11184.L$0 = webTab6;
                        c11184.L$1 = pageScript5;
                        c11184.L$2 = target3;
                        c11184.L$3 = pair3;
                        c11184.label = 7;
                        str5 = null;
                        z10 = true;
                        c11182 = c11184;
                        if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                            return obj;
                        }
                    } else {
                        c11182 = c11184;
                        str5 = null;
                        z10 = true;
                    }
                    pageScript6 = pageScript5;
                    target6 = target3;
                    pair5 = pair3;
                    c11182.L$0 = pageScript6;
                    c11182.L$1 = target6;
                    c11182.L$2 = pair5;
                    c11182.L$3 = str5;
                    c11182.label = 8;
                    webTab7 = webTab6;
                    obj2 = obj;
                    c11183 = c11182;
                    if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                        return obj2;
                    }
                    pageScript7 = pageScript6;
                    target7 = target6;
                    pair6 = pair5;
                    if (target7 != null) {
                        ref2 = target7.getRef();
                    } else {
                        ref2 = str5;
                    }
                    if (target7 != null) {
                        key2 = "default";
                    } else {
                        key2 = "default";
                    }
                    c11183.L$0 = target7;
                    c11183.L$1 = pair6;
                    c11183.L$2 = str5;
                    c11183.label = 9;
                    objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                    if (objCenterOf == obj2) {
                        return obj2;
                    }
                    Boolean boolBoxBoolean7 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                    if (target7 != null) {
                        relocatedTo = target7.getRelocatedTo();
                    } else {
                        relocatedTo = str5;
                    }
                    if (relocatedTo != null) {
                        z11 = z10;
                    } else {
                        z11 = false;
                    }
                    if (target7 != null) {
                        relocatedTo2 = target7.getRelocatedTo();
                    } else {
                        relocatedTo2 = str5;
                    }
                    return new ActionResult.Ok(boolBoxBoolean7, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                }
                PageScript pageScript16 = pageScript2;
                int i19 = i6;
                obj = coroutine_suspended;
                webTab6 = webTab2;
                this = this;
                i9 = i19;
                pageScript5 = pageScript16;
                i10 = i9;
                z9 = false;
                if (z9) {
                    i11 = i5 / 2;
                    if (z6) {
                        numBoxInt = Boxing.boxInt(i4 + i11);
                        i12 = i4 - i11;
                    } else {
                        numBoxInt = Boxing.boxInt(i4 - i11);
                        i12 = i4 + i11;
                    }
                    Pair pair16 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                    iIntValue4 = ((Number) pair16.component1()).intValue();
                    iIntValue5 = ((Number) pair16.component2()).intValue();
                    webInputInput$app_release = this.input$app_release(webTab6);
                    c11184.L$0 = webTab6;
                    c11184.L$1 = pageScript5;
                    c11184.L$2 = target3;
                    c11184.L$3 = pair3;
                    c11184.label = 7;
                    str5 = null;
                    z10 = true;
                    c11182 = c11184;
                    if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                        return obj;
                    }
                } else {
                    c11182 = c11184;
                    str5 = null;
                    z10 = true;
                }
                pageScript6 = pageScript5;
                target6 = target3;
                pair5 = pair3;
                c11182.L$0 = pageScript6;
                c11182.L$1 = target6;
                c11182.L$2 = pair5;
                c11182.L$3 = str5;
                c11182.label = 8;
                webTab7 = webTab6;
                obj2 = obj;
                c11183 = c11182;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                    return obj2;
                }
                pageScript7 = pageScript6;
                target7 = target6;
                pair6 = pair5;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean8 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean8, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 3:
                i = c11184.I$0;
                z3 = c11184.Z$0;
                target = (Target) c11184.L$2;
                pageScript = (PageScript) c11184.L$1;
                webTab = (WebTab) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                pair = (Pair) objCenterOf;
                if (pair != null) {
                    z5 = z3;
                    point = TuplesKt.to(Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getFirst()).intValue(), target.getScale())), Boxing.boxInt(WebDevtoolsOpsKt.px(this, ((Number) pair.getSecond()).intValue(), target.getScale())));
                    if (point != null) {
                        z3 = z5;
                        iIntValue3 = point.getFirst().intValue();
                        int iIntValue9 = point.getSecond().intValue();
                        iCoerceAtLeast = RangesKt.coerceAtLeast(Math.min(((((target.getElement().getBounds().get(3).intValue() - target.getElement().getBounds().get(1).intValue()) * (i - 1)) / 999) * 6) / 10, i / 2), 40);
                        i3 = iIntValue9;
                        if (target != null) {
                            ref = target.getRef();
                        } else {
                            ref = null;
                        }
                        if (target != null) {
                            key = "default";
                        } else {
                            key = "default";
                        }
                        c11184.L$0 = webTab;
                        c11184.L$1 = pageScript;
                        c11184.L$2 = target;
                        c11184.L$3 = null;
                        c11184.Z$0 = z3;
                        c11184.I$0 = iIntValue3;
                        c11184.I$1 = i3;
                        c11184.I$2 = iCoerceAtLeast;
                        c11184.label = 4;
                        objCenterOf = pageScript.scrollState(ref, key, c11184);
                        if (objCenterOf == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pair2 = (Pair) objCenterOf;
                        c11184.L$0 = webTab;
                        c11184.L$1 = pageScript;
                        c11184.L$2 = target;
                        c11184.L$3 = pair2;
                        c11184.Z$0 = z3;
                        c11184.I$0 = iIntValue3;
                        c11184.I$1 = i3;
                        c11184.I$2 = iCoerceAtLeast;
                        c11184.label = 5;
                        objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab, c11184);
                        if (objWheelable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i4 = i3;
                        Target target16 = target;
                        pair3 = pair2;
                        objCenterOf = objWheelable;
                        i5 = iCoerceAtLeast;
                        webTab2 = webTab;
                        i6 = iIntValue3;
                        pageScript2 = pageScript;
                        z6 = z3;
                        target3 = target16;
                        if (((Boolean) objCenterOf).booleanValue()) {
                            webTab5 = webTab2;
                            pageScript3 = pageScript2;
                            target4 = target3;
                            pair4 = pair3;
                            z7 = z6;
                            i8 = i6;
                            WebScreen$scroll$wheeled$1 webScreen$scroll$wheeled$4 = new WebScreen$scroll$wheeled$1(this, webTab5, i6, i4, z6, i5, null);
                            webTab3 = webTab5;
                            c11184.L$0 = webTab3;
                            c11184.L$1 = pageScript3;
                            c11184.L$2 = target4;
                            pair3 = pair4;
                            c11184.L$3 = pair3;
                            c11184.Z$0 = z7;
                            c11184.I$0 = i8;
                            c11184.I$1 = i4;
                            c11184.I$2 = i5;
                            c11184.label = 6;
                            this = this;
                            i7 = i8;
                            objCenterOf = WebDevtoolsOpsKt.cdp(this, webTab3, "wheel", webScreen$scroll$wheeled$4, c11184);
                            obj = coroutine_suspended;
                            if (objCenterOf == obj) {
                                return obj;
                            }
                            target5 = target4;
                            z8 = z7;
                            webTab4 = webTab3;
                            pageScript4 = pageScript3;
                            zBooleanValue = ((Boolean) objCenterOf).booleanValue();
                            PageScript pageScript17 = pageScript4;
                            i13 = i7;
                            pageScript5 = pageScript17;
                            Target target17 = target5;
                            z6 = z8;
                            target3 = target17;
                            if (zBooleanValue) {
                                i10 = i13;
                                webTab6 = webTab4;
                                z9 = true;
                            } else {
                                i9 = i13;
                                webTab6 = webTab4;
                            }
                            if (z9) {
                                i11 = i5 / 2;
                                if (z6) {
                                    numBoxInt = Boxing.boxInt(i4 + i11);
                                    i12 = i4 - i11;
                                } else {
                                    numBoxInt = Boxing.boxInt(i4 - i11);
                                    i12 = i4 + i11;
                                }
                                Pair pair17 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                                iIntValue4 = ((Number) pair17.component1()).intValue();
                                iIntValue5 = ((Number) pair17.component2()).intValue();
                                webInputInput$app_release = this.input$app_release(webTab6);
                                c11184.L$0 = webTab6;
                                c11184.L$1 = pageScript5;
                                c11184.L$2 = target3;
                                c11184.L$3 = pair3;
                                c11184.label = 7;
                                str5 = null;
                                z10 = true;
                                c11182 = c11184;
                                if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                                    return obj;
                                }
                            } else {
                                c11182 = c11184;
                                str5 = null;
                                z10 = true;
                            }
                            pageScript6 = pageScript5;
                            target6 = target3;
                            pair5 = pair3;
                            c11182.L$0 = pageScript6;
                            c11182.L$1 = target6;
                            c11182.L$2 = pair5;
                            c11182.L$3 = str5;
                            c11182.label = 8;
                            webTab7 = webTab6;
                            obj2 = obj;
                            c11183 = c11182;
                            if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                                return obj2;
                            }
                            pageScript7 = pageScript6;
                            target7 = target6;
                            pair6 = pair5;
                            if (target7 != null) {
                                ref2 = target7.getRef();
                            } else {
                                ref2 = str5;
                            }
                            if (target7 != null) {
                                key2 = "default";
                            } else {
                                key2 = "default";
                            }
                            c11183.L$0 = target7;
                            c11183.L$1 = pair6;
                            c11183.L$2 = str5;
                            c11183.label = 9;
                            objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                            if (objCenterOf == obj2) {
                                return obj2;
                            }
                            Boolean boolBoxBoolean9 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                            if (target7 != null) {
                                relocatedTo = target7.getRelocatedTo();
                            } else {
                                relocatedTo = str5;
                            }
                            if (relocatedTo != null) {
                                z11 = z10;
                            } else {
                                z11 = false;
                            }
                            if (target7 != null) {
                                relocatedTo2 = target7.getRelocatedTo();
                            } else {
                                relocatedTo2 = str5;
                            }
                            return new ActionResult.Ok(boolBoxBoolean9, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                        }
                        PageScript pageScript18 = pageScript2;
                        int i110 = i6;
                        obj = coroutine_suspended;
                        webTab6 = webTab2;
                        this = this;
                        i9 = i110;
                        pageScript5 = pageScript18;
                        i10 = i9;
                        z9 = false;
                        if (z9) {
                            i11 = i5 / 2;
                            if (z6) {
                                numBoxInt = Boxing.boxInt(i4 + i11);
                                i12 = i4 - i11;
                            } else {
                                numBoxInt = Boxing.boxInt(i4 - i11);
                                i12 = i4 + i11;
                            }
                            Pair pair18 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                            iIntValue4 = ((Number) pair18.component1()).intValue();
                            iIntValue5 = ((Number) pair18.component2()).intValue();
                            webInputInput$app_release = this.input$app_release(webTab6);
                            c11184.L$0 = webTab6;
                            c11184.L$1 = pageScript5;
                            c11184.L$2 = target3;
                            c11184.L$3 = pair3;
                            c11184.label = 7;
                            str5 = null;
                            z10 = true;
                            c11182 = c11184;
                            if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                                return obj;
                            }
                        } else {
                            c11182 = c11184;
                            str5 = null;
                            z10 = true;
                        }
                        pageScript6 = pageScript5;
                        target6 = target3;
                        pair5 = pair3;
                        c11182.L$0 = pageScript6;
                        c11182.L$1 = target6;
                        c11182.L$2 = pair5;
                        c11182.L$3 = str5;
                        c11182.label = 8;
                        webTab7 = webTab6;
                        obj2 = obj;
                        c11183 = c11182;
                        if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                            return obj2;
                        }
                        pageScript7 = pageScript6;
                        target7 = target6;
                        pair6 = pair5;
                        if (target7 != null) {
                            ref2 = target7.getRef();
                        } else {
                            ref2 = str5;
                        }
                        if (target7 != null) {
                            key2 = "default";
                        } else {
                            key2 = "default";
                        }
                        c11183.L$0 = target7;
                        c11183.L$1 = pair6;
                        c11183.L$2 = str5;
                        c11183.label = 9;
                        objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                        if (objCenterOf == obj2) {
                            return obj2;
                        }
                        Boolean boolBoxBoolean10 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                        if (target7 != null) {
                            relocatedTo = target7.getRelocatedTo();
                        } else {
                            relocatedTo = str5;
                        }
                        if (relocatedTo != null) {
                            z11 = z10;
                        } else {
                            z11 = false;
                        }
                        if (target7 != null) {
                            relocatedTo2 = target7.getRelocatedTo();
                        } else {
                            relocatedTo2 = str5;
                        }
                        return new ActionResult.Ok(boolBoxBoolean10, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                    }
                }
                return STALE;
            case 4:
                iCoerceAtLeast = c11184.I$2;
                i3 = c11184.I$1;
                iIntValue3 = c11184.I$0;
                z3 = c11184.Z$0;
                target = (Target) c11184.L$2;
                pageScript = (PageScript) c11184.L$1;
                webTab = (WebTab) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                pair2 = (Pair) objCenterOf;
                c11184.L$0 = webTab;
                c11184.L$1 = pageScript;
                c11184.L$2 = target;
                c11184.L$3 = pair2;
                c11184.Z$0 = z3;
                c11184.I$0 = iIntValue3;
                c11184.I$1 = i3;
                c11184.I$2 = iCoerceAtLeast;
                c11184.label = 5;
                objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab, c11184);
                if (objWheelable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = i3;
                Target target18 = target;
                pair3 = pair2;
                objCenterOf = objWheelable;
                i5 = iCoerceAtLeast;
                webTab2 = webTab;
                i6 = iIntValue3;
                pageScript2 = pageScript;
                z6 = z3;
                target3 = target18;
                if (((Boolean) objCenterOf).booleanValue()) {
                    webTab5 = webTab2;
                    pageScript3 = pageScript2;
                    target4 = target3;
                    pair4 = pair3;
                    z7 = z6;
                    i8 = i6;
                    WebScreen$scroll$wheeled$1 webScreen$scroll$wheeled$5 = new WebScreen$scroll$wheeled$1(this, webTab5, i6, i4, z6, i5, null);
                    webTab3 = webTab5;
                    c11184.L$0 = webTab3;
                    c11184.L$1 = pageScript3;
                    c11184.L$2 = target4;
                    pair3 = pair4;
                    c11184.L$3 = pair3;
                    c11184.Z$0 = z7;
                    c11184.I$0 = i8;
                    c11184.I$1 = i4;
                    c11184.I$2 = i5;
                    c11184.label = 6;
                    this = this;
                    i7 = i8;
                    objCenterOf = WebDevtoolsOpsKt.cdp(this, webTab3, "wheel", webScreen$scroll$wheeled$5, c11184);
                    obj = coroutine_suspended;
                    if (objCenterOf == obj) {
                        return obj;
                    }
                    target5 = target4;
                    z8 = z7;
                    webTab4 = webTab3;
                    pageScript4 = pageScript3;
                    zBooleanValue = ((Boolean) objCenterOf).booleanValue();
                    PageScript pageScript19 = pageScript4;
                    i13 = i7;
                    pageScript5 = pageScript19;
                    Target target19 = target5;
                    z6 = z8;
                    target3 = target19;
                    if (zBooleanValue) {
                        i10 = i13;
                        webTab6 = webTab4;
                        z9 = true;
                    } else {
                        i9 = i13;
                        webTab6 = webTab4;
                    }
                    if (z9) {
                        i11 = i5 / 2;
                        if (z6) {
                            numBoxInt = Boxing.boxInt(i4 + i11);
                            i12 = i4 - i11;
                        } else {
                            numBoxInt = Boxing.boxInt(i4 - i11);
                            i12 = i4 + i11;
                        }
                        Pair pair19 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                        iIntValue4 = ((Number) pair19.component1()).intValue();
                        iIntValue5 = ((Number) pair19.component2()).intValue();
                        webInputInput$app_release = this.input$app_release(webTab6);
                        c11184.L$0 = webTab6;
                        c11184.L$1 = pageScript5;
                        c11184.L$2 = target3;
                        c11184.L$3 = pair3;
                        c11184.label = 7;
                        str5 = null;
                        z10 = true;
                        c11182 = c11184;
                        if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                            return obj;
                        }
                    } else {
                        c11182 = c11184;
                        str5 = null;
                        z10 = true;
                    }
                    pageScript6 = pageScript5;
                    target6 = target3;
                    pair5 = pair3;
                    c11182.L$0 = pageScript6;
                    c11182.L$1 = target6;
                    c11182.L$2 = pair5;
                    c11182.L$3 = str5;
                    c11182.label = 8;
                    webTab7 = webTab6;
                    obj2 = obj;
                    c11183 = c11182;
                    if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                        return obj2;
                    }
                    pageScript7 = pageScript6;
                    target7 = target6;
                    pair6 = pair5;
                    if (target7 != null) {
                        ref2 = target7.getRef();
                    } else {
                        ref2 = str5;
                    }
                    if (target7 != null) {
                        key2 = "default";
                    } else {
                        key2 = "default";
                    }
                    c11183.L$0 = target7;
                    c11183.L$1 = pair6;
                    c11183.L$2 = str5;
                    c11183.label = 9;
                    objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                    if (objCenterOf == obj2) {
                        return obj2;
                    }
                    Boolean boolBoxBoolean11 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                    if (target7 != null) {
                        relocatedTo = target7.getRelocatedTo();
                    } else {
                        relocatedTo = str5;
                    }
                    if (relocatedTo != null) {
                        z11 = z10;
                    } else {
                        z11 = false;
                    }
                    if (target7 != null) {
                        relocatedTo2 = target7.getRelocatedTo();
                    } else {
                        relocatedTo2 = str5;
                    }
                    return new ActionResult.Ok(boolBoxBoolean11, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                }
                PageScript pageScript110 = pageScript2;
                int i111 = i6;
                obj = coroutine_suspended;
                webTab6 = webTab2;
                this = this;
                i9 = i111;
                pageScript5 = pageScript110;
                i10 = i9;
                z9 = false;
                if (z9) {
                    i11 = i5 / 2;
                    if (z6) {
                        numBoxInt = Boxing.boxInt(i4 + i11);
                        i12 = i4 - i11;
                    } else {
                        numBoxInt = Boxing.boxInt(i4 - i11);
                        i12 = i4 + i11;
                    }
                    Pair pair110 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                    iIntValue4 = ((Number) pair110.component1()).intValue();
                    iIntValue5 = ((Number) pair110.component2()).intValue();
                    webInputInput$app_release = this.input$app_release(webTab6);
                    c11184.L$0 = webTab6;
                    c11184.L$1 = pageScript5;
                    c11184.L$2 = target3;
                    c11184.L$3 = pair3;
                    c11184.label = 7;
                    str5 = null;
                    z10 = true;
                    c11182 = c11184;
                    if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                        return obj;
                    }
                } else {
                    c11182 = c11184;
                    str5 = null;
                    z10 = true;
                }
                pageScript6 = pageScript5;
                target6 = target3;
                pair5 = pair3;
                c11182.L$0 = pageScript6;
                c11182.L$1 = target6;
                c11182.L$2 = pair5;
                c11182.L$3 = str5;
                c11182.label = 8;
                webTab7 = webTab6;
                obj2 = obj;
                c11183 = c11182;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                    return obj2;
                }
                pageScript7 = pageScript6;
                target7 = target6;
                pair6 = pair5;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean12 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean12, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 5:
                int i20 = c11184.I$2;
                int i21 = c11184.I$1;
                int i22 = c11184.I$0;
                boolean z12 = c11184.Z$0;
                pair3 = (Pair) c11184.L$3;
                Target target20 = (Target) c11184.L$2;
                PageScript pageScript20 = (PageScript) c11184.L$1;
                WebTab webTab9 = (WebTab) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                i5 = i20;
                webTab2 = webTab9;
                i4 = i21;
                i6 = i22;
                pageScript2 = pageScript20;
                z6 = z12;
                target3 = target20;
                if (((Boolean) objCenterOf).booleanValue()) {
                    webTab5 = webTab2;
                    pageScript3 = pageScript2;
                    target4 = target3;
                    pair4 = pair3;
                    z7 = z6;
                    i8 = i6;
                    WebScreen$scroll$wheeled$1 webScreen$scroll$wheeled$6 = new WebScreen$scroll$wheeled$1(this, webTab5, i6, i4, z6, i5, null);
                    webTab3 = webTab5;
                    c11184.L$0 = webTab3;
                    c11184.L$1 = pageScript3;
                    c11184.L$2 = target4;
                    pair3 = pair4;
                    c11184.L$3 = pair3;
                    c11184.Z$0 = z7;
                    c11184.I$0 = i8;
                    c11184.I$1 = i4;
                    c11184.I$2 = i5;
                    c11184.label = 6;
                    this = this;
                    i7 = i8;
                    objCenterOf = WebDevtoolsOpsKt.cdp(this, webTab3, "wheel", webScreen$scroll$wheeled$6, c11184);
                    obj = coroutine_suspended;
                    if (objCenterOf == obj) {
                        return obj;
                    }
                    target5 = target4;
                    z8 = z7;
                    webTab4 = webTab3;
                    pageScript4 = pageScript3;
                    zBooleanValue = ((Boolean) objCenterOf).booleanValue();
                    PageScript pageScript111 = pageScript4;
                    i13 = i7;
                    pageScript5 = pageScript111;
                    Target target110 = target5;
                    z6 = z8;
                    target3 = target110;
                    if (zBooleanValue) {
                        i10 = i13;
                        webTab6 = webTab4;
                        z9 = true;
                    } else {
                        i9 = i13;
                        webTab6 = webTab4;
                    }
                    if (z9) {
                        i11 = i5 / 2;
                        if (z6) {
                            numBoxInt = Boxing.boxInt(i4 + i11);
                            i12 = i4 - i11;
                        } else {
                            numBoxInt = Boxing.boxInt(i4 - i11);
                            i12 = i4 + i11;
                        }
                        Pair pair111 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                        iIntValue4 = ((Number) pair111.component1()).intValue();
                        iIntValue5 = ((Number) pair111.component2()).intValue();
                        webInputInput$app_release = this.input$app_release(webTab6);
                        c11184.L$0 = webTab6;
                        c11184.L$1 = pageScript5;
                        c11184.L$2 = target3;
                        c11184.L$3 = pair3;
                        c11184.label = 7;
                        str5 = null;
                        z10 = true;
                        c11182 = c11184;
                        if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                            return obj;
                        }
                    } else {
                        c11182 = c11184;
                        str5 = null;
                        z10 = true;
                    }
                    pageScript6 = pageScript5;
                    target6 = target3;
                    pair5 = pair3;
                    c11182.L$0 = pageScript6;
                    c11182.L$1 = target6;
                    c11182.L$2 = pair5;
                    c11182.L$3 = str5;
                    c11182.label = 8;
                    webTab7 = webTab6;
                    obj2 = obj;
                    c11183 = c11182;
                    if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                        return obj2;
                    }
                    pageScript7 = pageScript6;
                    target7 = target6;
                    pair6 = pair5;
                    if (target7 != null) {
                        ref2 = target7.getRef();
                    } else {
                        ref2 = str5;
                    }
                    if (target7 != null) {
                        key2 = "default";
                    } else {
                        key2 = "default";
                    }
                    c11183.L$0 = target7;
                    c11183.L$1 = pair6;
                    c11183.L$2 = str5;
                    c11183.label = 9;
                    objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                    if (objCenterOf == obj2) {
                        return obj2;
                    }
                    Boolean boolBoxBoolean13 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                    if (target7 != null) {
                        relocatedTo = target7.getRelocatedTo();
                    } else {
                        relocatedTo = str5;
                    }
                    if (relocatedTo != null) {
                        z11 = z10;
                    } else {
                        z11 = false;
                    }
                    if (target7 != null) {
                        relocatedTo2 = target7.getRelocatedTo();
                    } else {
                        relocatedTo2 = str5;
                    }
                    return new ActionResult.Ok(boolBoxBoolean13, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                }
                PageScript pageScript112 = pageScript2;
                int i112 = i6;
                obj = coroutine_suspended;
                webTab6 = webTab2;
                this = this;
                i9 = i112;
                pageScript5 = pageScript112;
                i10 = i9;
                z9 = false;
                if (z9) {
                    i11 = i5 / 2;
                    if (z6) {
                        numBoxInt = Boxing.boxInt(i4 + i11);
                        i12 = i4 - i11;
                    } else {
                        numBoxInt = Boxing.boxInt(i4 - i11);
                        i12 = i4 + i11;
                    }
                    Pair pair112 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                    iIntValue4 = ((Number) pair112.component1()).intValue();
                    iIntValue5 = ((Number) pair112.component2()).intValue();
                    webInputInput$app_release = this.input$app_release(webTab6);
                    c11184.L$0 = webTab6;
                    c11184.L$1 = pageScript5;
                    c11184.L$2 = target3;
                    c11184.L$3 = pair3;
                    c11184.label = 7;
                    str5 = null;
                    z10 = true;
                    c11182 = c11184;
                    if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                        return obj;
                    }
                } else {
                    c11182 = c11184;
                    str5 = null;
                    z10 = true;
                }
                pageScript6 = pageScript5;
                target6 = target3;
                pair5 = pair3;
                c11182.L$0 = pageScript6;
                c11182.L$1 = target6;
                c11182.L$2 = pair5;
                c11182.L$3 = str5;
                c11182.label = 8;
                webTab7 = webTab6;
                obj2 = obj;
                c11183 = c11182;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                    return obj2;
                }
                pageScript7 = pageScript6;
                target7 = target6;
                pair6 = pair5;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean14 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean14, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 6:
                int i23 = c11184.I$2;
                int i24 = c11184.I$1;
                i7 = c11184.I$0;
                z8 = c11184.Z$0;
                pair3 = (Pair) c11184.L$3;
                target5 = (Target) c11184.L$2;
                pageScript4 = (PageScript) c11184.L$1;
                webTab4 = (WebTab) c11184.L$0;
                try {
                    ResultKt.throwOnFailure(objCenterOf);
                    i5 = i23;
                    i4 = i24;
                    this = this;
                    obj = coroutine_suspended;
                    zBooleanValue = ((Boolean) objCenterOf).booleanValue();
                    break;
                } catch (InputUncertain unused7) {
                    i5 = i23;
                    i4 = i24;
                    this = this;
                    obj = coroutine_suspended;
                    zBooleanValue = true;
                    PageScript pageScript113 = pageScript4;
                    i13 = i7;
                    pageScript5 = pageScript113;
                    Target target111 = target5;
                    z6 = z8;
                    target3 = target111;
                    if (zBooleanValue) {
                        i10 = i13;
                        webTab6 = webTab4;
                        z9 = true;
                    } else {
                        i9 = i13;
                        webTab6 = webTab4;
                        i10 = i9;
                        z9 = false;
                    }
                    if (z9) {
                        i11 = i5 / 2;
                        if (z6) {
                            numBoxInt = Boxing.boxInt(i4 + i11);
                            i12 = i4 - i11;
                        } else {
                            numBoxInt = Boxing.boxInt(i4 - i11);
                            i12 = i4 + i11;
                        }
                        Pair pair113 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                        iIntValue4 = ((Number) pair113.component1()).intValue();
                        iIntValue5 = ((Number) pair113.component2()).intValue();
                        webInputInput$app_release = this.input$app_release(webTab6);
                        c11184.L$0 = webTab6;
                        c11184.L$1 = pageScript5;
                        c11184.L$2 = target3;
                        c11184.L$3 = pair3;
                        c11184.label = 7;
                        str5 = null;
                        z10 = true;
                        c11182 = c11184;
                        if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                            return obj;
                        }
                    } else {
                        c11182 = c11184;
                        str5 = null;
                        z10 = true;
                    }
                    pageScript6 = pageScript5;
                    target6 = target3;
                    pair5 = pair3;
                    c11182.L$0 = pageScript6;
                    c11182.L$1 = target6;
                    c11182.L$2 = pair5;
                    c11182.L$3 = str5;
                    c11182.label = 8;
                    webTab7 = webTab6;
                    obj2 = obj;
                    c11183 = c11182;
                    if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                        return obj2;
                    }
                    pageScript7 = pageScript6;
                    target7 = target6;
                    pair6 = pair5;
                    if (target7 != null) {
                        ref2 = target7.getRef();
                    } else {
                        ref2 = str5;
                    }
                    if (target7 != null) {
                        key2 = "default";
                    } else {
                        key2 = "default";
                    }
                    c11183.L$0 = target7;
                    c11183.L$1 = pair6;
                    c11183.L$2 = str5;
                    c11183.label = 9;
                    objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                    if (objCenterOf == obj2) {
                        return obj2;
                    }
                    Boolean boolBoxBoolean15 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                    if (target7 != null) {
                        relocatedTo = target7.getRelocatedTo();
                    } else {
                        relocatedTo = str5;
                    }
                    if (relocatedTo != null) {
                        z11 = z10;
                    } else {
                        z11 = false;
                    }
                    if (target7 != null) {
                        relocatedTo2 = target7.getRelocatedTo();
                    } else {
                        relocatedTo2 = str5;
                    }
                    return new ActionResult.Ok(boolBoxBoolean15, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
                }
                PageScript pageScript114 = pageScript4;
                i13 = i7;
                pageScript5 = pageScript114;
                Target target112 = target5;
                z6 = z8;
                target3 = target112;
                if (zBooleanValue) {
                    i10 = i13;
                    webTab6 = webTab4;
                    z9 = true;
                } else {
                    i9 = i13;
                    webTab6 = webTab4;
                    i10 = i9;
                    z9 = false;
                }
                if (z9) {
                    i11 = i5 / 2;
                    if (z6) {
                        numBoxInt = Boxing.boxInt(i4 + i11);
                        i12 = i4 - i11;
                    } else {
                        numBoxInt = Boxing.boxInt(i4 - i11);
                        i12 = i4 + i11;
                    }
                    Pair pair114 = TuplesKt.to(numBoxInt, Boxing.boxInt(i12));
                    iIntValue4 = ((Number) pair114.component1()).intValue();
                    iIntValue5 = ((Number) pair114.component2()).intValue();
                    webInputInput$app_release = this.input$app_release(webTab6);
                    c11184.L$0 = webTab6;
                    c11184.L$1 = pageScript5;
                    c11184.L$2 = target3;
                    c11184.L$3 = pair3;
                    c11184.label = 7;
                    str5 = null;
                    z10 = true;
                    c11182 = c11184;
                    if (webInputInput$app_release.swipe(i10, iIntValue4, i10, iIntValue5, 300L, c11182) == obj) {
                        return obj;
                    }
                } else {
                    c11182 = c11184;
                    str5 = null;
                    z10 = true;
                }
                pageScript6 = pageScript5;
                target6 = target3;
                pair5 = pair3;
                c11182.L$0 = pageScript6;
                c11182.L$1 = target6;
                c11182.L$2 = pair5;
                c11182.L$3 = str5;
                c11182.label = 8;
                webTab7 = webTab6;
                obj2 = obj;
                c11183 = c11182;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                    return obj2;
                }
                pageScript7 = pageScript6;
                target7 = target6;
                pair6 = pair5;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean16 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean16, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 7:
                Pair pair20 = (Pair) c11184.L$3;
                Target target21 = (Target) c11184.L$2;
                pageScript5 = (PageScript) c11184.L$1;
                WebTab webTab10 = (WebTab) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                pair3 = pair20;
                webTab6 = webTab10;
                str5 = null;
                z10 = true;
                c11182 = c11184;
                target3 = target21;
                obj = coroutine_suspended;
                pageScript6 = pageScript5;
                target6 = target3;
                pair5 = pair3;
                c11182.L$0 = pageScript6;
                c11182.L$1 = target6;
                c11182.L$2 = pair5;
                c11182.L$3 = str5;
                c11182.label = 8;
                webTab7 = webTab6;
                obj2 = obj;
                c11183 = c11182;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab7, 300L, 2000L, c11182) == obj2) {
                    return obj2;
                }
                pageScript7 = pageScript6;
                target7 = target6;
                pair6 = pair5;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean17 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean17, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 8:
                pair6 = (Pair) c11184.L$2;
                target7 = (Target) c11184.L$1;
                pageScript7 = (PageScript) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                str5 = null;
                z10 = true;
                c11183 = c11184;
                obj2 = coroutine_suspended;
                if (target7 != null) {
                    ref2 = target7.getRef();
                } else {
                    ref2 = str5;
                }
                if (target7 != null) {
                    key2 = "default";
                } else {
                    key2 = "default";
                }
                c11183.L$0 = target7;
                c11183.L$1 = pair6;
                c11183.L$2 = str5;
                c11183.label = 9;
                objCenterOf = pageScript7.scrollState(ref2, key2, c11183);
                if (objCenterOf == obj2) {
                    return obj2;
                }
                Boolean boolBoxBoolean18 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean18, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            case 9:
                pair6 = (Pair) c11184.L$1;
                target7 = (Target) c11184.L$0;
                ResultKt.throwOnFailure(objCenterOf);
                str5 = null;
                z10 = true;
                Boolean boolBoxBoolean19 = Boxing.boxBoolean(!Intrinsics.areEqual(pair6, (Pair) objCenterOf));
                if (target7 != null) {
                    relocatedTo = target7.getRelocatedTo();
                } else {
                    relocatedTo = str5;
                }
                if (relocatedTo != null) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (target7 != null) {
                    relocatedTo2 = target7.getRelocatedTo();
                } else {
                    relocatedTo2 = str5;
                }
                return new ActionResult.Ok(boolBoxBoolean19, null, z11, relocatedTo2, false, null, null, false, null, null, null, null, null, null, null, 32754, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x016e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cc A[PHI: r1 r4 r5 r6 r7 r15
  0x01cc: PHI (r1v27 java.lang.Object) = (r1v24 java.lang.Object), (r1v29 java.lang.Object) binds: [B:86:0x01c7, B:84:0x01c3] A[DONT_GENERATE, DONT_INLINE]
  0x01cc: PHI (r4v13 com.wangzan101.mika.cap.web.WebTab) = (r4v6 com.wangzan101.mika.cap.web.WebTab), (r4v17 com.wangzan101.mika.cap.web.WebTab) binds: [B:86:0x01c7, B:84:0x01c3] A[DONT_GENERATE, DONT_INLINE]
  0x01cc: PHI (r5v13 int) = (r5v5 int), (r5v17 int) binds: [B:86:0x01c7, B:84:0x01c3] A[DONT_GENERATE, DONT_INLINE]
  0x01cc: PHI (r6v7 int) = (r6v3 int), (r6v13 int) binds: [B:86:0x01c7, B:84:0x01c3] A[DONT_GENERATE, DONT_INLINE]
  0x01cc: PHI (r7v6 int) = (r7v2 int), (r7v10 int) binds: [B:86:0x01c7, B:84:0x01c3] A[DONT_GENERATE, DONT_INLINE]
  0x01cc: PHI (r15v8 int) = (r15v5 int), (r15v10 int) binds: [B:86:0x01c7, B:84:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x01cc, please report this as an issue */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
        C11071 c11071;
        WebTab tab;
        Object obj;
        WebTab webTab;
        double d2;
        Object objFieldValue$default;
        WebTab webTab2;
        double d3;
        int iIntValue;
        int iIntValue2;
        int iRoundToInt;
        int i;
        Object objWheelable;
        int i2;
        int i3;
        int i4;
        int i5;
        WebTab webTab3;
        WebTab webTab4;
        int i6;
        int i7;
        Object obj2;
        int i8;
        int i9;
        int i10;
        int i11;
        WebTab webTab5;
        boolean z;
        boolean zBooleanValue;
        boolean z2;
        int i12;
        int i13;
        Pair pair;
        int iIntValue3;
        int iIntValue4;
        WebInput webInputInput$app_release;
        int i14;
        if (continuation instanceof C11071) {
            c11071 = (C11071) continuation;
            if ((c11071.label & Integer.MIN_VALUE) != 0) {
                c11071.label -= Integer.MIN_VALUE;
            } else {
                c11071 = new C11071(continuation);
            }
        } else {
            c11071 = new C11071(continuation);
        }
        C11071 c11072 = c11071;
        Object objViewSize = c11072.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11072.label) {
            case 0:
                ResultKt.throwOnFailure(objViewSize);
                Ready yVar = WebSnapshotOpsKt.ready(this);
                Ready.Tab tab2 = yVar instanceof Ready.Tab ? (Ready.Tab) yVar : null;
                if (tab2 != null && (tab = tab2.getTab()) != null) {
                    WebTab webTab6 = !WebSnapshotOpsKt.borrowed(this, tab) ? tab : null;
                    if (webTab6 != null) {
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        WebScreen$idleScroll$shown$1 webScreen$idleScroll$shown$1 = new WebScreen$idleScroll$shown$1(webTab6, null);
                        c11072.L$0 = webTab6;
                        c11072.D$0 = d;
                        c11072.label = 1;
                        Object objWithContext = BuildersKt.withContext(main, webScreen$idleScroll$shown$1, c11072);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objWithContext;
                        webTab = webTab6;
                        d2 = d;
                        if (!((Boolean) obj).booleanValue()) {
                            return Boxing.boxBoolean(false);
                        }
                        PageScript pageScriptScript$app_release = script$app_release(webTab);
                        c11072.L$0 = webTab;
                        c11072.D$0 = d2;
                        c11072.label = 2;
                        objFieldValue$default = PageScript.fieldValue$default(pageScriptScript$app_release, null, null, c11072, 2, null);
                        if (objFieldValue$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        webTab2 = webTab;
                        double d4 = d2;
                        objViewSize = objFieldValue$default;
                        d3 = d4;
                        if (!(objViewSize instanceof FieldValue.NotAField)) {
                            return Boxing.boxBoolean(false);
                        }
                        c11072.L$0 = webTab2;
                        c11072.D$0 = d3;
                        c11072.label = 3;
                        objViewSize = WebDevtoolsOpsKt.viewSize(this, webTab2, c11072);
                        if (objViewSize == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Pair pair2 = (Pair) objViewSize;
                        iIntValue = ((Number) pair2.component1()).intValue();
                        iIntValue2 = ((Number) pair2.component2()).intValue();
                        iRoundToInt = MathKt.roundToInt(((double) iIntValue2) * Math.abs(d3));
                        if (iRoundToInt < 1) {
                            return Boxing.boxBoolean(false);
                        }
                        if (d3 > 0.0d) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        c11072.L$0 = webTab2;
                        c11072.I$0 = iIntValue;
                        c11072.I$1 = iIntValue2;
                        c11072.I$2 = iRoundToInt;
                        c11072.I$3 = i;
                        c11072.label = 4;
                        objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab2, c11072);
                        if (objWheelable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2 = iIntValue2;
                        i3 = i;
                        objViewSize = objWheelable;
                        i4 = iRoundToInt;
                        i5 = iIntValue;
                        webTab3 = webTab2;
                        if (((Boolean) objViewSize).booleanValue()) {
                            try {
                                if (i3 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                webTab4 = webTab3;
                                i6 = i5;
                                i7 = i2;
                                i8 = i4;
                                try {
                                    WebScreen$idleScroll$wheeled$1 webScreen$idleScroll$wheeled$1 = new WebScreen$idleScroll$wheeled$1(this, webTab3, i5, i2, z, i4, null);
                                    c11072.L$0 = webTab4;
                                    c11072.I$0 = i6;
                                    c11072.I$1 = i7;
                                    c11072.I$2 = i8;
                                    c11072.I$3 = i3;
                                    c11072.label = 5;
                                    objViewSize = WebDevtoolsOpsKt.cdp(this, webTab4, "idle wheel", webScreen$idleScroll$wheeled$1, c11072);
                                    obj2 = coroutine_suspended;
                                    if (objViewSize == obj2) {
                                        return obj2;
                                    }
                                    i9 = i8;
                                    i10 = i6;
                                    i11 = i7;
                                    webTab5 = webTab4;
                                    try {
                                        zBooleanValue = ((Boolean) objViewSize).booleanValue();
                                        i4 = i9;
                                        i2 = i11;
                                    } catch (InputUncertain unused) {
                                        i4 = i9;
                                        i2 = i11;
                                        zBooleanValue = true;
                                    }
                                    WebTab webTab7 = webTab5;
                                    i5 = i10;
                                    webTab3 = webTab7;
                                    z2 = zBooleanValue;
                                    if (!z2) {
                                        i12 = i2 / 2;
                                        i13 = i4 / 2;
                                        if (i3 != 0) {
                                            pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                                        } else {
                                            pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                                        }
                                        iIntValue3 = ((Number) pair.component1()).intValue();
                                        iIntValue4 = ((Number) pair.component2()).intValue();
                                        webInputInput$app_release = input$app_release(webTab3);
                                        i14 = i5 / 2;
                                        c11072.L$0 = null;
                                        c11072.label = 6;
                                        if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                                            return obj2;
                                        }
                                    }
                                    return Boxing.boxBoolean(true);
                                } catch (InputUncertain unused2) {
                                    obj2 = coroutine_suspended;
                                    i9 = i8;
                                    i10 = i6;
                                    i11 = i7;
                                    webTab5 = webTab4;
                                    i4 = i9;
                                    i2 = i11;
                                    zBooleanValue = true;
                                    WebTab webTab8 = webTab5;
                                    i5 = i10;
                                    webTab3 = webTab8;
                                    if (zBooleanValue) {
                                    }
                                    if (!z2) {
                                        i12 = i2 / 2;
                                        i13 = i4 / 2;
                                        if (i3 != 0) {
                                            pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                                        } else {
                                            pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                                        }
                                        iIntValue3 = ((Number) pair.component1()).intValue();
                                        iIntValue4 = ((Number) pair.component2()).intValue();
                                        webInputInput$app_release = input$app_release(webTab3);
                                        i14 = i5 / 2;
                                        c11072.L$0 = null;
                                        c11072.label = 6;
                                        if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                                            return obj2;
                                        }
                                    }
                                    return Boxing.boxBoolean(true);
                                }
                            } catch (InputUncertain unused3) {
                                webTab4 = webTab3;
                                i6 = i5;
                                i7 = i2;
                                obj2 = coroutine_suspended;
                                i8 = i4;
                            }
                        } else {
                            obj2 = coroutine_suspended;
                        }
                        if (!z2) {
                            i12 = i2 / 2;
                            i13 = i4 / 2;
                            if (i3 != 0) {
                                pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                            } else {
                                pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                            }
                            iIntValue3 = ((Number) pair.component1()).intValue();
                            iIntValue4 = ((Number) pair.component2()).intValue();
                            webInputInput$app_release = input$app_release(webTab3);
                            i14 = i5 / 2;
                            c11072.L$0 = null;
                            c11072.label = 6;
                            if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                                return obj2;
                            }
                        }
                        return Boxing.boxBoolean(true);
                    }
                }
                return Boxing.boxBoolean(false);
            case 1:
                double d5 = c11072.D$0;
                WebTab webTab9 = (WebTab) c11072.L$0;
                ResultKt.throwOnFailure(objViewSize);
                webTab = webTab9;
                obj = objViewSize;
                d2 = d5;
                if (!((Boolean) obj).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                PageScript pageScriptScript$app_release2 = script$app_release(webTab);
                c11072.L$0 = webTab;
                c11072.D$0 = d2;
                c11072.label = 2;
                objFieldValue$default = PageScript.fieldValue$default(pageScriptScript$app_release2, null, null, c11072, 2, null);
                if (objFieldValue$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab2 = webTab;
                double d6 = d2;
                objViewSize = objFieldValue$default;
                d3 = d6;
                if (!(objViewSize instanceof FieldValue.NotAField)) {
                    return Boxing.boxBoolean(false);
                }
                c11072.L$0 = webTab2;
                c11072.D$0 = d3;
                c11072.label = 3;
                objViewSize = WebDevtoolsOpsKt.viewSize(this, webTab2, c11072);
                if (objViewSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Pair pair3 = (Pair) objViewSize;
                iIntValue = ((Number) pair3.component1()).intValue();
                iIntValue2 = ((Number) pair3.component2()).intValue();
                iRoundToInt = MathKt.roundToInt(((double) iIntValue2) * Math.abs(d3));
                if (iRoundToInt < 1) {
                    return Boxing.boxBoolean(false);
                }
                if (d3 > 0.0d) {
                    i = 1;
                } else {
                    i = 0;
                }
                c11072.L$0 = webTab2;
                c11072.I$0 = iIntValue;
                c11072.I$1 = iIntValue2;
                c11072.I$2 = iRoundToInt;
                c11072.I$3 = i;
                c11072.label = 4;
                objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab2, c11072);
                if (objWheelable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = iIntValue2;
                i3 = i;
                objViewSize = objWheelable;
                i4 = iRoundToInt;
                i5 = iIntValue;
                webTab3 = webTab2;
                if (((Boolean) objViewSize).booleanValue()) {
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    webTab4 = webTab3;
                    i6 = i5;
                    i7 = i2;
                    i8 = i4;
                    WebScreen$idleScroll$wheeled$1 webScreen$idleScroll$wheeled$2 = new WebScreen$idleScroll$wheeled$1(this, webTab3, i5, i2, z, i4, null);
                    c11072.L$0 = webTab4;
                    c11072.I$0 = i6;
                    c11072.I$1 = i7;
                    c11072.I$2 = i8;
                    c11072.I$3 = i3;
                    c11072.label = 5;
                    objViewSize = WebDevtoolsOpsKt.cdp(this, webTab4, "idle wheel", webScreen$idleScroll$wheeled$2, c11072);
                    obj2 = coroutine_suspended;
                    if (objViewSize == obj2) {
                        return obj2;
                    }
                    i9 = i8;
                    i10 = i6;
                    i11 = i7;
                    webTab5 = webTab4;
                    zBooleanValue = ((Boolean) objViewSize).booleanValue();
                    i4 = i9;
                    i2 = i11;
                    WebTab webTab10 = webTab5;
                    i5 = i10;
                    webTab3 = webTab10;
                    if (zBooleanValue) {
                    }
                    if (!z2) {
                        i12 = i2 / 2;
                        i13 = i4 / 2;
                        if (i3 != 0) {
                            pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                        } else {
                            pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                        }
                        iIntValue3 = ((Number) pair.component1()).intValue();
                        iIntValue4 = ((Number) pair.component2()).intValue();
                        webInputInput$app_release = input$app_release(webTab3);
                        i14 = i5 / 2;
                        c11072.L$0 = null;
                        c11072.label = 6;
                        if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                            return obj2;
                        }
                    }
                    return Boxing.boxBoolean(true);
                }
                obj2 = coroutine_suspended;
                if (!z2) {
                    i12 = i2 / 2;
                    i13 = i4 / 2;
                    if (i3 != 0) {
                        pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                    } else {
                        pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                    }
                    iIntValue3 = ((Number) pair.component1()).intValue();
                    iIntValue4 = ((Number) pair.component2()).intValue();
                    webInputInput$app_release = input$app_release(webTab3);
                    i14 = i5 / 2;
                    c11072.L$0 = null;
                    c11072.label = 6;
                    if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                        return obj2;
                    }
                }
                return Boxing.boxBoolean(true);
            case 2:
                d3 = c11072.D$0;
                webTab2 = (WebTab) c11072.L$0;
                ResultKt.throwOnFailure(objViewSize);
                if (!(objViewSize instanceof FieldValue.NotAField)) {
                    return Boxing.boxBoolean(false);
                }
                c11072.L$0 = webTab2;
                c11072.D$0 = d3;
                c11072.label = 3;
                objViewSize = WebDevtoolsOpsKt.viewSize(this, webTab2, c11072);
                if (objViewSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Pair pair4 = (Pair) objViewSize;
                iIntValue = ((Number) pair4.component1()).intValue();
                iIntValue2 = ((Number) pair4.component2()).intValue();
                iRoundToInt = MathKt.roundToInt(((double) iIntValue2) * Math.abs(d3));
                if (iRoundToInt < 1) {
                    return Boxing.boxBoolean(false);
                }
                if (d3 > 0.0d) {
                    i = 1;
                } else {
                    i = 0;
                }
                c11072.L$0 = webTab2;
                c11072.I$0 = iIntValue;
                c11072.I$1 = iIntValue2;
                c11072.I$2 = iRoundToInt;
                c11072.I$3 = i;
                c11072.label = 4;
                objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab2, c11072);
                if (objWheelable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = iIntValue2;
                i3 = i;
                objViewSize = objWheelable;
                i4 = iRoundToInt;
                i5 = iIntValue;
                webTab3 = webTab2;
                if (((Boolean) objViewSize).booleanValue()) {
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    webTab4 = webTab3;
                    i6 = i5;
                    i7 = i2;
                    i8 = i4;
                    WebScreen$idleScroll$wheeled$1 webScreen$idleScroll$wheeled$3 = new WebScreen$idleScroll$wheeled$1(this, webTab3, i5, i2, z, i4, null);
                    c11072.L$0 = webTab4;
                    c11072.I$0 = i6;
                    c11072.I$1 = i7;
                    c11072.I$2 = i8;
                    c11072.I$3 = i3;
                    c11072.label = 5;
                    objViewSize = WebDevtoolsOpsKt.cdp(this, webTab4, "idle wheel", webScreen$idleScroll$wheeled$3, c11072);
                    obj2 = coroutine_suspended;
                    if (objViewSize == obj2) {
                        return obj2;
                    }
                    i9 = i8;
                    i10 = i6;
                    i11 = i7;
                    webTab5 = webTab4;
                    zBooleanValue = ((Boolean) objViewSize).booleanValue();
                    i4 = i9;
                    i2 = i11;
                    WebTab webTab11 = webTab5;
                    i5 = i10;
                    webTab3 = webTab11;
                    if (zBooleanValue) {
                    }
                    if (!z2) {
                        i12 = i2 / 2;
                        i13 = i4 / 2;
                        if (i3 != 0) {
                            pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                        } else {
                            pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                        }
                        iIntValue3 = ((Number) pair.component1()).intValue();
                        iIntValue4 = ((Number) pair.component2()).intValue();
                        webInputInput$app_release = input$app_release(webTab3);
                        i14 = i5 / 2;
                        c11072.L$0 = null;
                        c11072.label = 6;
                        if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                            return obj2;
                        }
                    }
                    return Boxing.boxBoolean(true);
                }
                obj2 = coroutine_suspended;
                if (!z2) {
                    i12 = i2 / 2;
                    i13 = i4 / 2;
                    if (i3 != 0) {
                        pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                    } else {
                        pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                    }
                    iIntValue3 = ((Number) pair.component1()).intValue();
                    iIntValue4 = ((Number) pair.component2()).intValue();
                    webInputInput$app_release = input$app_release(webTab3);
                    i14 = i5 / 2;
                    c11072.L$0 = null;
                    c11072.label = 6;
                    if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                        return obj2;
                    }
                }
                return Boxing.boxBoolean(true);
            case 3:
                d3 = c11072.D$0;
                webTab2 = (WebTab) c11072.L$0;
                ResultKt.throwOnFailure(objViewSize);
                Pair pair5 = (Pair) objViewSize;
                iIntValue = ((Number) pair5.component1()).intValue();
                iIntValue2 = ((Number) pair5.component2()).intValue();
                iRoundToInt = MathKt.roundToInt(((double) iIntValue2) * Math.abs(d3));
                if (iRoundToInt < 1) {
                    return Boxing.boxBoolean(false);
                }
                if (d3 > 0.0d) {
                    i = 1;
                } else {
                    i = 0;
                }
                c11072.L$0 = webTab2;
                c11072.I$0 = iIntValue;
                c11072.I$1 = iIntValue2;
                c11072.I$2 = iRoundToInt;
                c11072.I$3 = i;
                c11072.label = 4;
                objWheelable = WebDevtoolsOpsKt.wheelable(this, webTab2, c11072);
                if (objWheelable == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = iIntValue2;
                i3 = i;
                objViewSize = objWheelable;
                i4 = iRoundToInt;
                i5 = iIntValue;
                webTab3 = webTab2;
                if (((Boolean) objViewSize).booleanValue()) {
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    webTab4 = webTab3;
                    i6 = i5;
                    i7 = i2;
                    i8 = i4;
                    WebScreen$idleScroll$wheeled$1 webScreen$idleScroll$wheeled$4 = new WebScreen$idleScroll$wheeled$1(this, webTab3, i5, i2, z, i4, null);
                    c11072.L$0 = webTab4;
                    c11072.I$0 = i6;
                    c11072.I$1 = i7;
                    c11072.I$2 = i8;
                    c11072.I$3 = i3;
                    c11072.label = 5;
                    objViewSize = WebDevtoolsOpsKt.cdp(this, webTab4, "idle wheel", webScreen$idleScroll$wheeled$4, c11072);
                    obj2 = coroutine_suspended;
                    if (objViewSize == obj2) {
                        return obj2;
                    }
                    i9 = i8;
                    i10 = i6;
                    i11 = i7;
                    webTab5 = webTab4;
                    zBooleanValue = ((Boolean) objViewSize).booleanValue();
                    i4 = i9;
                    i2 = i11;
                    WebTab webTab12 = webTab5;
                    i5 = i10;
                    webTab3 = webTab12;
                    if (zBooleanValue) {
                    }
                    if (!z2) {
                        i12 = i2 / 2;
                        i13 = i4 / 2;
                        if (i3 != 0) {
                            pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                        } else {
                            pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                        }
                        iIntValue3 = ((Number) pair.component1()).intValue();
                        iIntValue4 = ((Number) pair.component2()).intValue();
                        webInputInput$app_release = input$app_release(webTab3);
                        i14 = i5 / 2;
                        c11072.L$0 = null;
                        c11072.label = 6;
                        if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                            return obj2;
                        }
                    }
                    return Boxing.boxBoolean(true);
                }
                obj2 = coroutine_suspended;
                if (!z2) {
                    i12 = i2 / 2;
                    i13 = i4 / 2;
                    if (i3 != 0) {
                        pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                    } else {
                        pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                    }
                    iIntValue3 = ((Number) pair.component1()).intValue();
                    iIntValue4 = ((Number) pair.component2()).intValue();
                    webInputInput$app_release = input$app_release(webTab3);
                    i14 = i5 / 2;
                    c11072.L$0 = null;
                    c11072.label = 6;
                    if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                        return obj2;
                    }
                }
                return Boxing.boxBoolean(true);
            case 4:
                int i15 = c11072.I$3;
                int i16 = c11072.I$2;
                int i17 = c11072.I$1;
                int i18 = c11072.I$0;
                WebTab webTab13 = (WebTab) c11072.L$0;
                ResultKt.throwOnFailure(objViewSize);
                i3 = i15;
                i4 = i16;
                i2 = i17;
                i5 = i18;
                webTab3 = webTab13;
                if (((Boolean) objViewSize).booleanValue()) {
                    if (i3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    webTab4 = webTab3;
                    i6 = i5;
                    i7 = i2;
                    i8 = i4;
                    WebScreen$idleScroll$wheeled$1 webScreen$idleScroll$wheeled$5 = new WebScreen$idleScroll$wheeled$1(this, webTab3, i5, i2, z, i4, null);
                    c11072.L$0 = webTab4;
                    c11072.I$0 = i6;
                    c11072.I$1 = i7;
                    c11072.I$2 = i8;
                    c11072.I$3 = i3;
                    c11072.label = 5;
                    objViewSize = WebDevtoolsOpsKt.cdp(this, webTab4, "idle wheel", webScreen$idleScroll$wheeled$5, c11072);
                    obj2 = coroutine_suspended;
                    if (objViewSize == obj2) {
                        return obj2;
                    }
                    i9 = i8;
                    i10 = i6;
                    i11 = i7;
                    webTab5 = webTab4;
                    zBooleanValue = ((Boolean) objViewSize).booleanValue();
                    i4 = i9;
                    i2 = i11;
                    WebTab webTab14 = webTab5;
                    i5 = i10;
                    webTab3 = webTab14;
                    if (zBooleanValue) {
                    }
                    if (!z2) {
                        i12 = i2 / 2;
                        i13 = i4 / 2;
                        if (i3 != 0) {
                            pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                        } else {
                            pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                        }
                        iIntValue3 = ((Number) pair.component1()).intValue();
                        iIntValue4 = ((Number) pair.component2()).intValue();
                        webInputInput$app_release = input$app_release(webTab3);
                        i14 = i5 / 2;
                        c11072.L$0 = null;
                        c11072.label = 6;
                        if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                            return obj2;
                        }
                    }
                    return Boxing.boxBoolean(true);
                }
                obj2 = coroutine_suspended;
                if (!z2) {
                    i12 = i2 / 2;
                    i13 = i4 / 2;
                    if (i3 != 0) {
                        pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                    } else {
                        pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                    }
                    iIntValue3 = ((Number) pair.component1()).intValue();
                    iIntValue4 = ((Number) pair.component2()).intValue();
                    webInputInput$app_release = input$app_release(webTab3);
                    i14 = i5 / 2;
                    c11072.L$0 = null;
                    c11072.label = 6;
                    if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                        return obj2;
                    }
                }
                return Boxing.boxBoolean(true);
            case 5:
                int i19 = c11072.I$3;
                i9 = c11072.I$2;
                i11 = c11072.I$1;
                i10 = c11072.I$0;
                webTab5 = (WebTab) c11072.L$0;
                try {
                    ResultKt.throwOnFailure(objViewSize);
                    i3 = i19;
                    obj2 = coroutine_suspended;
                    zBooleanValue = ((Boolean) objViewSize).booleanValue();
                    i4 = i9;
                    i2 = i11;
                } catch (InputUncertain unused4) {
                    i3 = i19;
                    obj2 = coroutine_suspended;
                    i4 = i9;
                    i2 = i11;
                    zBooleanValue = true;
                    WebTab webTab15 = webTab5;
                    i5 = i10;
                    webTab3 = webTab15;
                    if (zBooleanValue) {
                    }
                    if (!z2) {
                        i12 = i2 / 2;
                        i13 = i4 / 2;
                        if (i3 != 0) {
                            pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                        } else {
                            pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                        }
                        iIntValue3 = ((Number) pair.component1()).intValue();
                        iIntValue4 = ((Number) pair.component2()).intValue();
                        webInputInput$app_release = input$app_release(webTab3);
                        i14 = i5 / 2;
                        c11072.L$0 = null;
                        c11072.label = 6;
                        if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                            return obj2;
                        }
                    }
                    return Boxing.boxBoolean(true);
                }
                WebTab webTab16 = webTab5;
                i5 = i10;
                webTab3 = webTab16;
                if (zBooleanValue) {
                }
                if (!z2) {
                    i12 = i2 / 2;
                    i13 = i4 / 2;
                    if (i3 != 0) {
                        pair = TuplesKt.to(Boxing.boxInt(i12 + i13), Boxing.boxInt(i12 - i13));
                    } else {
                        pair = TuplesKt.to(Boxing.boxInt(i12 - i13), Boxing.boxInt(i12 + i13));
                    }
                    iIntValue3 = ((Number) pair.component1()).intValue();
                    iIntValue4 = ((Number) pair.component2()).intValue();
                    webInputInput$app_release = input$app_release(webTab3);
                    i14 = i5 / 2;
                    c11072.L$0 = null;
                    c11072.label = 6;
                    if (webInputInput$app_release.swipe(i14, iIntValue3, i14, iIntValue4, 450L, c11072) == obj2) {
                        return obj2;
                    }
                }
                return Boxing.boxBoolean(true);
            case 6:
                ResultKt.throwOnFailure(objViewSize);
                return Boxing.boxBoolean(true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        return historyBack(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object historyBack(Continuation<? super ActionResult> continuation) {
        C11031 c11031;
        WebTab webTab;
        if (continuation instanceof C11031) {
            c11031 = (C11031) continuation;
            if ((c11031.label & Integer.MIN_VALUE) != 0) {
                c11031.label -= Integer.MIN_VALUE;
            } else {
                c11031 = new C11031(continuation);
            }
        } else {
            c11031 = new C11031(continuation);
        }
        C11031 c11032 = c11031;
        Object objVerified$default = c11032.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11032.label;
        if (i != 0) {
            if (i == 1) {
                WebTab webTab2 = (WebTab) c11032.L$0;
                ResultKt.throwOnFailure(objVerified$default);
                webTab = webTab2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objVerified$default);
            }
        }
        ResultKt.throwOnFailure(objVerified$default);
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C11042 c11042 = new C11042(tab, null);
        c11032.L$0 = tab;
        c11032.label = 1;
        Object objWithContext = BuildersKt.withContext(main, c11042, c11032);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab = tab;
        objVerified$default = objWithContext;
        if (!((Boolean) objVerified$default).booleanValue()) {
            return new ActionResult.Failed(NO_HISTORY, null, 2, null);
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(webTab, null);
        c11032.L$0 = null;
        c11032.label = 2;
        objVerified$default = WebTypingOpsKt.verified$default(this, webTab, null, null, anonymousClass3, c11032, 6, null);
        return objVerified$default == coroutine_suspended ? coroutine_suspended : objVerified$default;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$historyBack$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$historyBack$2", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11042(WebTab webTab, Continuation<? super C11042> continuation) {
            super(2, continuation);
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11042(this.$tab, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C11042) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.$tab.getView().canGoBack());
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$historyBack$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$historyBack$3", f = "WebScreen.kt", i = {}, l = {414}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(WebTab webTab, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$tab, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$historyBack$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$historyBack$3$1", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ WebTab $tab;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(WebTab webTab, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$tab = webTab;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$tab, continuation);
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
                this.$tab.getView().goBack();
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(this.$tab, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object pressKey(int i, Continuation<? super ActionResult> continuation) {
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        return !ALLOWED_KEYS.contains(Boxing.boxInt(i)) ? new ActionResult.Failed(KEY_NOT_ALLOWED, null, 2, null) : WebTypingOpsKt.verified$default(this, tab, null, null, new C11132(i, this, tab, null), continuation, 6, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$pressKey$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$pressKey$2", f = "WebScreen.kt", i = {}, l = {424, 424}, m = "invokeSuspend", n = {}, s = {})
    static final class C11132 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ int $keyCode;
        final /* synthetic */ WebTab $tab;
        int label;
        final /* synthetic */ WebScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11132(int i, WebScreen webScreen, WebTab webTab, Continuation<? super C11132> continuation) {
            super(1, continuation);
            this.$keyCode = i;
            this.this$0 = webScreen;
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C11132(this.$keyCode, this.this$0, this.$tab, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C11132) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004d  */
        /* JADX WARN: Code duplicated, block: B:19:0x0062 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CdpKey cdpKeyForAndroid = CdpKeys.INSTANCE.forAndroid(this.$keyCode);
                if (cdpKeyForAndroid != null) {
                    this.label = 1;
                    obj = WebDevtoolsOpsKt.cdp(this.this$0, this.$tab, "key", new AnonymousClass1(cdpKeyForAndroid, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.label = 2;
                    if (this.this$0.input$app_release(this.$tab).key(this.$keyCode, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(true);
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
            if (!((Boolean) obj).booleanValue()) {
                this.label = 2;
                if (this.this$0.input$app_release(this.$tab).key(this.$keyCode, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(true);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$pressKey$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$pressKey$2$1", f = "WebScreen.kt", i = {}, l = {424}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
            final /* synthetic */ CdpKey $k;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CdpKey cdpKey, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$k = cdpKey;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$k, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (CdpInputKt.pressCombo((InputTrack) this.L$0, new KeyCombo(CollectionsKt.emptyList(), this.$k), this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object hover(WebPoint webPoint, Continuation<? super ActionResult> continuation) throws Throwable {
        C11051 c11051;
        WebTab webTab;
        if (continuation instanceof C11051) {
            c11051 = (C11051) continuation;
            if ((c11051.label & Integer.MIN_VALUE) != 0) {
                c11051.label -= Integer.MIN_VALUE;
            } else {
                c11051 = new C11051(continuation);
            }
        } else {
            c11051 = new C11051(continuation);
        }
        C11051 c11052 = c11051;
        Object objVerified = c11052.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11052.label;
        if (i != 0) {
            if (i == 1) {
                WebTab webTab2 = (WebTab) c11052.L$0;
                ResultKt.throwOnFailure(objVerified);
                webTab = webTab2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objVerified);
            }
        }
        ResultKt.throwOnFailure(objVerified);
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        if (WebDevtoolsOpsKt.devtools(this, tab) == null) {
            return new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null);
        }
        c11052.L$0 = tab;
        c11052.label = 1;
        Object objCssPoint = WebDevtoolsOpsKt.cssPoint(this, tab, webPoint, c11052);
        if (objCssPoint == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab = tab;
        objVerified = objCssPoint;
        Spot spot = (Spot) objVerified;
        if (spot instanceof Spot.Fail) {
            return ((Spot.Fail) spot).getResult();
        }
        if (!(spot instanceof Spot.At)) {
            throw new NoWhenBranchMatchedException();
        }
        Spot.At at = (Spot.At) spot;
        String relocatedTo = at.getRelocatedTo();
        C11062 c11062 = new C11062(webTab, at, null);
        c11052.L$0 = null;
        c11052.label = 2;
        objVerified = WebTypingOpsKt.verified(this, webTab, relocatedTo, WebPortKt.DEVTOOLS_UNAVAILABLE, c11062, c11052);
        return objVerified == coroutine_suspended ? coroutine_suspended : objVerified;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$hover$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$hover$2", f = "WebScreen.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {})
    static final class C11062 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ Spot.At $p;
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11062(WebTab webTab, Spot.At at, Continuation<? super C11062> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$p = at;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebScreen.this.new C11062(this.$tab, this.$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C11062) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$hover$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$hover$2$1", f = "WebScreen.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
            final /* synthetic */ Spot.At $p;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Spot.At at, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$p = at;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$p, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (CdpInputKt.mouseMove((InputTrack) this.L$0, this.$p.getX(), this.$p.getY(), this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebDevtoolsOpsKt.cdp(WebScreen.this, this.$tab, "hover", new AnonymousClass1(this.$p, null), this);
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

    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0122  */
    /* JADX WARN: Code duplicated, block: B:61:0x0126  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object drag(WebPoint webPoint, WebPoint webPoint2, int i, Continuation<? super ActionResult> continuation) throws Throwable {
        C10991 c10991;
        WebPoint webPoint3;
        int i2;
        WebTab webTab;
        WebTab webTab2;
        WebPoint webPoint4;
        int i3;
        Spot spot;
        Spot.At at;
        Object objCssPoint;
        int i4;
        Spot.At at2;
        WebTab webTab3;
        Spot spot2;
        Spot.At at3;
        Ref.BooleanRef booleanRef;
        String relocatedTo;
        Ref.BooleanRef booleanRef2;
        ActionResult actionResult;
        WebPoint webPoint5 = webPoint2;
        if (continuation instanceof C10991) {
            c10991 = (C10991) continuation;
            if ((c10991.label & Integer.MIN_VALUE) != 0) {
                c10991.label -= Integer.MIN_VALUE;
            } else {
                c10991 = new C10991(continuation);
            }
        } else {
            c10991 = new C10991(continuation);
        }
        C10991 c10992 = c10991;
        Object objCssPoint2 = c10992.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c10992.label;
        if (i5 != 0) {
            if (i5 == 1) {
                int i6 = c10992.I$0;
                WebTab webTab4 = (WebTab) c10992.L$2;
                WebPoint webPoint6 = (WebPoint) c10992.L$1;
                WebPoint webPoint7 = (WebPoint) c10992.L$0;
                ResultKt.throwOnFailure(objCssPoint2);
                i2 = i6;
                webPoint5 = webPoint6;
                webTab = webTab4;
                webPoint3 = webPoint7;
            } else if (i5 == 2) {
                i3 = c10992.I$0;
                webTab2 = (WebTab) c10992.L$1;
                webPoint4 = (WebPoint) c10992.L$0;
                ResultKt.throwOnFailure(objCssPoint2);
                spot = (Spot) objCssPoint2;
                if (spot instanceof Spot.Fail) {
                    return ((Spot.Fail) spot).getResult();
                }
                if (spot instanceof Spot.At) {
                    throw new NoWhenBranchMatchedException();
                }
                at = (Spot.At) spot;
                c10992.L$0 = webTab2;
                c10992.L$1 = at;
                c10992.I$0 = i3;
                c10992.label = 3;
                objCssPoint = WebDevtoolsOpsKt.cssPoint(this, webTab2, webPoint4, c10992);
                if (objCssPoint == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = i3;
                at2 = at;
                webTab3 = webTab2;
                objCssPoint2 = objCssPoint;
                spot2 = (Spot) objCssPoint2;
                if (spot2 instanceof Spot.Fail) {
                    return ((Spot.Fail) spot2).getResult();
                }
                if (!(spot2 instanceof Spot.At)) {
                    throw new NoWhenBranchMatchedException();
                }
                at3 = (Spot.At) spot2;
                booleanRef = new Ref.BooleanRef();
                relocatedTo = at2.getRelocatedTo();
                if (relocatedTo == null) {
                    relocatedTo = at3.getRelocatedTo();
                }
                WebScreen$drag$r$1 webScreen$drag$r$1 = new WebScreen$drag$r$1(this, webTab3, booleanRef, at2, at3, i4, null);
                c10992.L$0 = booleanRef;
                c10992.L$1 = null;
                c10992.label = 4;
                objCssPoint2 = WebTypingOpsKt.verified(this, webTab3, relocatedTo, WebPortKt.DEVTOOLS_UNAVAILABLE, webScreen$drag$r$1, c10992);
                if (objCssPoint2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef2 = booleanRef;
            } else if (i5 == 3) {
                int i7 = c10992.I$0;
                Spot.At at4 = (Spot.At) c10992.L$1;
                WebTab webTab5 = (WebTab) c10992.L$0;
                ResultKt.throwOnFailure(objCssPoint2);
                i4 = i7;
                at2 = at4;
                webTab3 = webTab5;
                spot2 = (Spot) objCssPoint2;
                if (spot2 instanceof Spot.Fail) {
                    return ((Spot.Fail) spot2).getResult();
                }
                if (!(spot2 instanceof Spot.At)) {
                    throw new NoWhenBranchMatchedException();
                }
                at3 = (Spot.At) spot2;
                booleanRef = new Ref.BooleanRef();
                relocatedTo = at2.getRelocatedTo();
                if (relocatedTo == null) {
                    relocatedTo = at3.getRelocatedTo();
                }
                WebScreen$drag$r$1 webScreen$drag$r$2 = new WebScreen$drag$r$1(this, webTab3, booleanRef, at2, at3, i4, null);
                c10992.L$0 = booleanRef;
                c10992.L$1 = null;
                c10992.label = 4;
                objCssPoint2 = WebTypingOpsKt.verified(this, webTab3, relocatedTo, WebPortKt.DEVTOOLS_UNAVAILABLE, webScreen$drag$r$2, c10992);
                if (objCssPoint2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef2 = booleanRef;
            } else {
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef2 = (Ref.BooleanRef) c10992.L$0;
                ResultKt.throwOnFailure(objCssPoint2);
            }
            actionResult = (ActionResult) objCssPoint2;
            if (!booleanRef2.element && (actionResult instanceof ActionResult.Ok)) {
                ActionResult.Ok ok = (ActionResult.Ok) actionResult;
                return ok.copy((32237 & 1) != 0 ? ok.changed : null, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{ok.getHint(), "Dropped with the page's own drag and drop."}), StringUtils.SPACE, null, null, 0, null, null, 62, null), (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
            }
        }
        ResultKt.throwOnFailure(objCssPoint2);
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        if (WebDevtoolsOpsKt.devtools(this, tab) == null) {
            return new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null);
        }
        webPoint3 = webPoint;
        c10992.L$0 = webPoint3;
        c10992.L$1 = webPoint5;
        c10992.L$2 = tab;
        i2 = i;
        c10992.I$0 = i2;
        c10992.label = 1;
        Object objCssPoint3 = WebDevtoolsOpsKt.cssPoint(this, tab, webPoint5, c10992);
        if (objCssPoint3 == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab = tab;
        objCssPoint2 = objCssPoint3;
        Spot.Fail fail = objCssPoint2 instanceof Spot.Fail ? (Spot.Fail) objCssPoint2 : null;
        if (fail != null) {
            return fail.getResult();
        }
        c10992.L$0 = webPoint5;
        c10992.L$1 = webTab;
        c10992.L$2 = null;
        c10992.I$0 = i2;
        c10992.label = 2;
        objCssPoint2 = WebDevtoolsOpsKt.cssPoint(this, webTab, webPoint3, c10992);
        if (objCssPoint2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab2 = webTab;
        int i8 = i2;
        webPoint4 = webPoint5;
        i3 = i8;
        spot = (Spot) objCssPoint2;
        if (spot instanceof Spot.Fail) {
            return ((Spot.Fail) spot).getResult();
        }
        if (spot instanceof Spot.At) {
            throw new NoWhenBranchMatchedException();
        }
        at = (Spot.At) spot;
        c10992.L$0 = webTab2;
        c10992.L$1 = at;
        c10992.I$0 = i3;
        c10992.label = 3;
        objCssPoint = WebDevtoolsOpsKt.cssPoint(this, webTab2, webPoint4, c10992);
        if (objCssPoint == coroutine_suspended) {
            return coroutine_suspended;
        }
        i4 = i3;
        at2 = at;
        webTab3 = webTab2;
        objCssPoint2 = objCssPoint;
        spot2 = (Spot) objCssPoint2;
        if (spot2 instanceof Spot.Fail) {
            return ((Spot.Fail) spot2).getResult();
        }
        if (!(spot2 instanceof Spot.At)) {
            throw new NoWhenBranchMatchedException();
        }
        at3 = (Spot.At) spot2;
        booleanRef = new Ref.BooleanRef();
        relocatedTo = at2.getRelocatedTo();
        if (relocatedTo == null) {
            relocatedTo = at3.getRelocatedTo();
        }
        WebScreen$drag$r$1 webScreen$drag$r$3 = new WebScreen$drag$r$1(this, webTab3, booleanRef, at2, at3, i4, null);
        c10992.L$0 = booleanRef;
        c10992.L$1 = null;
        c10992.label = 4;
        objCssPoint2 = WebTypingOpsKt.verified(this, webTab3, relocatedTo, WebPortKt.DEVTOOLS_UNAVAILABLE, webScreen$drag$r$3, c10992);
        if (objCssPoint2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        booleanRef2 = booleanRef;
        actionResult = (ActionResult) objCssPoint2;
        return !booleanRef2.element ? actionResult : actionResult;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x018e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0215  */
    /* JADX WARN: Code duplicated, block: B:81:0x0234  */
    /* JADX WARN: Code duplicated, block: B:84:0x0251  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object selectOption(String str, String str2, String str3, Continuation<? super ActionResult> continuation) throws Throwable {
        C11191 c11191;
        String str4;
        WebTab webTab;
        Ref.ObjectRef objectRef;
        ActionResult actionResult;
        SelectOutcome selectOutcome;
        SelectOutcome.NoSuchOption noSuchOption;
        String str5;
        ActionResult.Ok ok;
        boolean z;
        SelectOutcome.Selected selected;
        String str6;
        if (continuation instanceof C11191) {
            c11191 = (C11191) continuation;
            if ((c11191.label & Integer.MIN_VALUE) != 0) {
                c11191.label -= Integer.MIN_VALUE;
            } else {
                c11191 = new C11191(continuation);
            }
        } else {
            c11191 = new C11191(continuation);
        }
        C11191 c11192 = c11191;
        Object objVerified = c11192.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11192.label;
        if (i != 0) {
            if (i == 1) {
                WebTab webTab2 = (WebTab) c11192.L$1;
                str4 = (String) c11192.L$0;
                ResultKt.throwOnFailure(objVerified);
                webTab = webTab2;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) c11192.L$0;
                ResultKt.throwOnFailure(objVerified);
            }
            actionResult = (ActionResult) objVerified;
            selectOutcome = (SelectOutcome) objectRef.element;
            if (selectOutcome == null) {
                return actionResult;
            }
            if (selectOutcome instanceof SelectOutcome.Selected) {
                if (Intrinsics.areEqual(selectOutcome, SelectOutcome.NotASelect.INSTANCE)) {
                    return new ActionResult.Failed(NOT_A_SELECT, null, 2, null);
                }
                if (Intrinsics.areEqual(selectOutcome, SelectOutcome.Disabled.INSTANCE)) {
                    return new ActionResult.Failed(SELECT_DISABLED, null, 2, null);
                }
                if (selectOutcome instanceof SelectOutcome.OptionDisabled) {
                    return new ActionResult.Failed(OPTION_DISABLED, JsonElementKt.JsonPrimitive(((SelectOutcome.OptionDisabled) selectOutcome).getText()).toString());
                }
                if (selectOutcome instanceof SelectOutcome.NotApplied) {
                    return new ActionResult.Failed(SELECT_NOT_APPLIED, null, 2, null);
                }
                if (selectOutcome instanceof SelectOutcome.NoSuchOption) {
                    throw new NoWhenBranchMatchedException();
                }
                noSuchOption = (SelectOutcome.NoSuchOption) selectOutcome;
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(noSuchOption.getAvailable(), 30), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.cap.web.WebScreen$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WebScreen.selectOption$lambda$21((String) obj);
                    }
                }, 30, null);
                if (noSuchOption.getAvailable().size() > 30) {
                    str5 = " and " + (noSuchOption.getAvailable().size() - 30) + " more.";
                } else {
                    str5 = ".";
                }
                return new ActionResult.Failed(NO_SUCH_OPTION, "Options: " + strJoinToString$default + str5);
            }
            if (!(actionResult instanceof ActionResult.Ok)) {
                return actionResult;
            }
            ok = (ActionResult.Ok) actionResult;
            if (!Intrinsics.areEqual(ok.getChanged(), Boxing.boxBoolean(true)) || ((SelectOutcome.Selected) selectOutcome).getChanged()) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(z);
            Verification verification = Verification.MATCH;
            String[] strArr = new String[3];
            strArr[0] = ok.getHint();
            selected = (SelectOutcome.Selected) selectOutcome;
            JsonPrimitive JsonPrimitive = JsonElementKt.JsonPrimitive(selected.getText());
            if (selected.getChanged()) {
                str6 = "";
            } else {
                str6 = " It was already selected.";
            }
            strArr[1] = "Selected " + JsonPrimitive + " (option text comes from the page)." + str6;
            strArr[2] = selected.getByScript() ? "The arrow keys did not change it, so it was set by script; check that the page reacted." : null;
            return ok.copy((32237 & 1) != 0 ? ok.changed : boolBoxBoolean, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : verification, (32237 & 64) != 0 ? ok.hint : CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null), (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
        }
        ResultKt.throwOnFailure(objVerified);
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        if (WebDevtoolsOpsKt.devtools(this, tab) == null) {
            return new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null);
        }
        WebPoint.Ref ref = new WebPoint.Ref(str, str2);
        str4 = str3;
        c11192.L$0 = str4;
        c11192.L$1 = tab;
        c11192.label = 1;
        Object objCssPoint = WebDevtoolsOpsKt.cssPoint(this, tab, ref, c11192);
        if (objCssPoint == coroutine_suspended) {
            return coroutine_suspended;
        }
        webTab = tab;
        objVerified = objCssPoint;
        String str7 = str4;
        Spot spot = (Spot) objVerified;
        if (spot instanceof Spot.Fail) {
            return ((Spot.Fail) spot).getResult();
        }
        if (!(spot instanceof Spot.At)) {
            throw new NoWhenBranchMatchedException();
        }
        Spot.At at = (Spot.At) spot;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        String relocatedTo = at.getRelocatedTo();
        WebScreen$selectOption$r$1 webScreen$selectOption$r$1 = new WebScreen$selectOption$r$1(this, webTab, objectRef2, at, str7, null);
        c11192.L$0 = objectRef2;
        c11192.L$1 = null;
        c11192.label = 2;
        objVerified = WebTypingOpsKt.verified(this, webTab, relocatedTo, WebPortKt.DEVTOOLS_UNAVAILABLE, webScreen$selectOption$r$1, c11192);
        if (objVerified == coroutine_suspended) {
            return coroutine_suspended;
        }
        objectRef = objectRef2;
        actionResult = (ActionResult) objVerified;
        selectOutcome = (SelectOutcome) objectRef.element;
        if (selectOutcome == null) {
            return actionResult;
        }
        if (selectOutcome instanceof SelectOutcome.Selected) {
            if (Intrinsics.areEqual(selectOutcome, SelectOutcome.NotASelect.INSTANCE)) {
                return new ActionResult.Failed(NOT_A_SELECT, null, 2, null);
            }
            if (Intrinsics.areEqual(selectOutcome, SelectOutcome.Disabled.INSTANCE)) {
                return new ActionResult.Failed(SELECT_DISABLED, null, 2, null);
            }
            if (selectOutcome instanceof SelectOutcome.OptionDisabled) {
                return new ActionResult.Failed(OPTION_DISABLED, JsonElementKt.JsonPrimitive(((SelectOutcome.OptionDisabled) selectOutcome).getText()).toString());
            }
            if (selectOutcome instanceof SelectOutcome.NotApplied) {
                return new ActionResult.Failed(SELECT_NOT_APPLIED, null, 2, null);
            }
            if (selectOutcome instanceof SelectOutcome.NoSuchOption) {
                throw new NoWhenBranchMatchedException();
            }
            noSuchOption = (SelectOutcome.NoSuchOption) selectOutcome;
            String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.take(noSuchOption.getAvailable(), 30), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.cap.web.WebScreen$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebScreen.selectOption$lambda$21((String) obj);
                }
            }, 30, null);
            if (noSuchOption.getAvailable().size() > 30) {
                str5 = " and " + (noSuchOption.getAvailable().size() - 30) + " more.";
            } else {
                str5 = ".";
            }
            return new ActionResult.Failed(NO_SUCH_OPTION, "Options: " + strJoinToString$default2 + str5);
        }
        if (!(actionResult instanceof ActionResult.Ok)) {
            return actionResult;
        }
        ok = (ActionResult.Ok) actionResult;
        if (Intrinsics.areEqual(ok.getChanged(), Boxing.boxBoolean(true))) {
            z = true;
        } else {
            z = true;
        }
        Boolean boolBoxBoolean2 = Boxing.boxBoolean(z);
        Verification verification2 = Verification.MATCH;
        String[] strArr2 = new String[3];
        strArr2[0] = ok.getHint();
        selected = (SelectOutcome.Selected) selectOutcome;
        JsonPrimitive JsonPrimitive2 = JsonElementKt.JsonPrimitive(selected.getText());
        if (selected.getChanged()) {
            str6 = "";
        } else {
            str6 = " It was already selected.";
        }
        strArr2[1] = "Selected " + JsonPrimitive2 + " (option text comes from the page)." + str6;
        strArr2[2] = selected.getByScript() ? "The arrow keys did not change it, so it was set by script; check that the page reacted." : null;
        return ok.copy((32237 & 1) != 0 ? ok.changed : boolBoxBoolean2, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : verification2, (32237 & 64) != 0 ? ok.hint : CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.SPACE, null, null, 0, null, null, 62, null), (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence selectOption$lambda$21(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return JsonElementKt.JsonPrimitive(it).toString();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:52:0x0122  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    /* JADX WARN: Code duplicated, block: B:56:0x0157  */
    /* JADX WARN: Code duplicated, block: B:57:0x015a  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object answerDialog(boolean z, String str, Continuation<? super ActionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        WebTab webTab;
        boolean z2;
        String str3;
        boolean z3;
        WebTab webTab2;
        DialogAnswer.Answered answered;
        Boolean bool;
        Boolean bool2;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String strHost;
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
        Object objUrl$app_release = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objUrl$app_release);
            WebTab webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke != null) {
                if (webTabInvoke.getCrashed()) {
                    webTabInvoke = null;
                }
                if (webTabInvoke != null) {
                    WebTabPool webTabPool = this.pool;
                    if (webTabPool != null && webTabPool.isLocked(webTabInvoke.getId())) {
                        return new ActionResult.Failed(HANDED_OVER, null, 2, null);
                    }
                    str2 = str;
                    anonymousClass2.L$0 = str2;
                    anonymousClass2.L$1 = webTabInvoke;
                    anonymousClass2.Z$0 = z;
                    anonymousClass2.label = 1;
                    Object objUrl$app_release2 = url$app_release(webTabInvoke, anonymousClass2);
                    if (objUrl$app_release2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    webTab = webTabInvoke;
                    z2 = z;
                    objUrl$app_release = objUrl$app_release2;
                }
            }
            return new ActionResult.Failed(WebDevtoolsOpsKt.crashedTab(this) != null ? TAB_CRASHED : "no_tab_open", null, 2, null);
        }
        if (i == 1) {
            boolean z4 = anonymousClass2.Z$0;
            WebTab webTab3 = (WebTab) anonymousClass2.L$1;
            String str9 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objUrl$app_release);
            z2 = z4;
            webTab = webTab3;
            str2 = str9;
        } else if (i == 2) {
            z3 = anonymousClass2.Z$0;
            DialogAnswer.Answered answered2 = (DialogAnswer.Answered) anonymousClass2.L$2;
            String str10 = (String) anonymousClass2.L$1;
            webTab2 = (WebTab) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objUrl$app_release);
            str3 = str10;
            answered = answered2;
            bool = (Boolean) objUrl$app_release;
            anonymousClass2.L$0 = str3;
            anonymousClass2.L$1 = answered;
            anonymousClass2.L$2 = bool;
            anonymousClass2.Z$0 = z3;
            anonymousClass2.label = 3;
            objUrl$app_release = url$app_release(webTab2, anonymousClass2);
            if (objUrl$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            bool2 = bool;
            str4 = str3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3 = anonymousClass2.Z$0;
            Boolean bool3 = (Boolean) anonymousClass2.L$2;
            answered = (DialogAnswer.Answered) anonymousClass2.L$1;
            str4 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objUrl$app_release);
            bool2 = bool3;
        }
        str5 = (String) objUrl$app_release;
        String[] strArr = new String[2];
        String kind = answered.getDialog().getKind();
        if (z3) {
            str6 = "accept";
        } else {
            str6 = "dismiss";
        }
        strArr[0] = "Answered the page's " + kind + " dialog (" + str6 + ").";
        if (Boxing.boxBoolean(answered.getTextIgnored()).booleanValue()) {
            str7 = "The text was not used: only an accepted prompt dialog takes text.";
        } else {
            str7 = null;
        }
        strArr[1] = str7;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
        if (str5 != null || (strHost = WebUrlPolicy.INSTANCE.host(str5)) == null) {
            str8 = null;
        } else {
            if (Intrinsics.areEqual(strHost, str4 != null ? WebUrlPolicy.INSTANCE.host(str4) : null)) {
                str8 = null;
            } else {
                str8 = strHost;
            }
        }
        return new ActionResult.Ok(boolBoxBoolean, str8, false, null, false, null, strJoinToString$default, false, bool2, null, null, null, null, null, null, 32444, null);
        str3 = (String) objUrl$app_release;
        DialogAnswer dialogAnswerAnswer = webTab.getDialogs().answer(z2, str2);
        if (Intrinsics.areEqual(dialogAnswerAnswer, DialogAnswer.NoDialog.INSTANCE)) {
            return new ActionResult.Failed(WebPortKt.NO_DIALOG, null, 2, null);
        }
        if (!(dialogAnswerAnswer instanceof DialogAnswer.Answered)) {
            throw new NoWhenBranchMatchedException();
        }
        DialogAnswer.Answered answered3 = (DialogAnswer.Answered) dialogAnswerAnswer;
        anonymousClass2.L$0 = webTab;
        anonymousClass2.L$1 = str3;
        anonymousClass2.L$2 = answered3;
        anonymousClass2.Z$0 = z2;
        anonymousClass2.label = 2;
        objUrl$app_release = settle$app_release$default(this, webTab, null, anonymousClass2, 2, null);
        if (objUrl$app_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        z3 = z2;
        webTab2 = webTab;
        answered = answered3;
        bool = (Boolean) objUrl$app_release;
        anonymousClass2.L$0 = str3;
        anonymousClass2.L$1 = answered;
        anonymousClass2.L$2 = bool;
        anonymousClass2.Z$0 = z3;
        anonymousClass2.label = 3;
        objUrl$app_release = url$app_release(webTab2, anonymousClass2);
        if (objUrl$app_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        bool2 = bool;
        str4 = str3;
        str5 = (String) objUrl$app_release;
        String[] strArr2 = new String[2];
        String kind2 = answered.getDialog().getKind();
        if (z3) {
            str6 = "accept";
        } else {
            str6 = "dismiss";
        }
        strArr2[0] = "Answered the page's " + kind2 + " dialog (" + str6 + ").";
        if (Boxing.boxBoolean(answered.getTextIgnored()).booleanValue()) {
            str7 = "The text was not used: only an accepted prompt dialog takes text.";
        } else {
            str7 = null;
        }
        strArr2[1] = str7;
        String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.SPACE, null, null, 0, null, null, 62, null);
        Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
        if (str5 != null) {
            str8 = null;
        } else {
            str8 = null;
        }
        return new ActionResult.Ok(boolBoxBoolean2, str8, false, null, false, null, strJoinToString$default2, false, bool2, null, null, null, null, null, null, 32444, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$pressCombo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$pressCombo$2", f = "WebScreen.kt", i = {}, l = {TarConstants.XSTAR_MAGIC_OFFSET, TarConstants.XSTAR_MAGIC_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class C11122 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ KeyCombo $combo;
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11122(WebTab webTab, KeyCombo keyCombo, Continuation<? super C11122> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.$combo = keyCombo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebScreen.this.new C11122(this.$tab, this.$combo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C11122) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$pressCombo$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$pressCombo$2$1", f = "WebScreen.kt", i = {}, l = {TarConstants.XSTAR_MAGIC_OFFSET}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
            final /* synthetic */ KeyCombo $combo;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(KeyCombo keyCombo, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$combo = keyCombo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$combo, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (CdpInputKt.pressCombo((InputTrack) this.L$0, this.$combo, this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebDevtoolsOpsKt.cdp(WebScreen.this, this.$tab, "key", new AnonymousClass1(this.$combo, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(true);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.label = 2;
                if (WebScreen.this.input$app_release(this.$tab).key(this.$combo.getKey().getAndroidKeyCode(), this.$combo.getAndroidMeta(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(true);
        }
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object pressCombo(KeyCombo keyCombo, Continuation<? super ActionResult> continuation) {
        Ready yVar = WebSnapshotOpsKt.ready(this);
        if (yVar instanceof Ready.Fail) {
            return ((Ready.Fail) yVar).getResult();
        }
        if (!(yVar instanceof Ready.Tab)) {
            throw new NoWhenBranchMatchedException();
        }
        WebTab tab = ((Ready.Tab) yVar).getTab();
        return WebTypingOpsKt.verified$default(this, tab, null, null, new C11122(tab, keyCombo, null), continuation, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) throws Throwable {
        C11281 c11281;
        if (continuation instanceof C11281) {
            c11281 = (C11281) continuation;
            if ((c11281.label & Integer.MIN_VALUE) != 0) {
                c11281.label -= Integer.MIN_VALUE;
            } else {
                c11281 = new C11281(continuation);
            }
        } else {
            c11281 = new C11281(continuation);
        }
        Object objTypeInto = c11281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11281.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objTypeInto);
                c11281.label = 1;
                objTypeInto = WebTypingOpsKt.typeInto(this, str, str2, str3, c11281);
                if (objTypeInto == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objTypeInto);
            }
            return (ActionResult) objTypeInto;
        } catch (InputUncertain unused) {
            return UNCERTAIN;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
        C10951 c10951;
        if (continuation instanceof C10951) {
            c10951 = (C10951) continuation;
            if ((c10951.label & Integer.MIN_VALUE) != 0) {
                c10951.label -= Integer.MIN_VALUE;
            } else {
                c10951 = new C10951(continuation);
            }
        } else {
            c10951 = new C10951(continuation);
        }
        Object objClearField = c10951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10951.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objClearField);
                c10951.label = 1;
                objClearField = WebTypingOpsKt.clearField(this, str, str2, c10951);
                if (objClearField == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objClearField);
            }
            return (ActionResult) objClearField;
        } catch (InputUncertain unused) {
            return UNCERTAIN;
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
        throw new UnsupportedOperationException("the web surface cannot open apps");
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        throw new UnsupportedOperationException("the web surface has no apps");
    }

    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0163  */
    /* JADX WARN: Code duplicated, block: B:79:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0171  */
    /* JADX WARN: Code duplicated, block: B:83:0x0174  */
    /* JADX WARN: Code duplicated, block: B:85:0x0177  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object readPage(int i, int i2, boolean z, Continuation<? super PageText> continuation) throws WebTabCrashed, WebTabHandedOver, WebDialogOpen {
        C11141 c11141;
        WebTab webTabInvoke;
        Object objM9749constructorimpl;
        JsonObject jsonObject;
        String page$str;
        JsonObject jsonObject2;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        boolean zAreEqual;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive2;
        String str;
        if (continuation instanceof C11141) {
            c11141 = (C11141) continuation;
            if ((c11141.label & Integer.MIN_VALUE) != 0) {
                c11141.label -= Integer.MIN_VALUE;
            } else {
                c11141 = new C11141(continuation);
            }
        } else {
            c11141 = new C11141(continuation);
        }
        Object page = c11141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c11141.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(page);
            String strCrashedTab = WebDevtoolsOpsKt.crashedTab(this);
            if (strCrashedTab != null) {
                if (this.currentTab.invoke() != null) {
                    strCrashedTab = null;
                }
                if (strCrashedTab != null) {
                    throw new WebTabCrashed(strCrashedTab);
                }
            }
            webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke == null) {
                return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
            }
            if (webTabInvoke.getCrashed()) {
                throw new WebTabCrashed(webTabInvoke.getId());
            }
            WebTabPool webTabPool = this.pool;
            if (webTabPool != null && webTabPool.isLocked(webTabInvoke.getId())) {
                throw new WebTabHandedOver(webTabInvoke.getId());
            }
            dialogGuard$app_release(webTabInvoke);
            PageScript pageScriptScript$app_release = script$app_release(webTabInvoke);
            c11141.L$0 = webTabInvoke;
            c11141.label = 1;
            page = pageScriptScript$app_release.readPage(i, i2, z, c11141);
            if (page == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 == 1) {
                webTabInvoke = (WebTab) c11141.L$0;
                ResultKt.throwOnFailure(page);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jsonObject2 = (JsonObject) c11141.L$0;
                ResultKt.throwOnFailure(page);
            }
            str = (String) page;
            if (str == null) {
                str = "";
            }
            page$str = str;
            jsonObject = jsonObject2;
            String str2 = page$str;
            String page$str2 = readPage$str(jsonObject, TerminalActivity.EXTRA_TITLE);
            String page$str3 = readPage$str(jsonObject, "text");
            List<Pair<String, String>> page$pairs = readPage$pairs(jsonObject, "links", "text");
            List<Pair<String, String>> page$pairs2 = readPage$pairs(jsonObject, "images", "alt");
            if (jsonObject != null) {
                jsonElement = (JsonElement) jsonObject.get((Object) "truncated");
            } else {
                jsonElement = null;
            }
            if (jsonElement instanceof JsonPrimitive) {
                jsonPrimitive = (JsonPrimitive) jsonElement;
            } else {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                zAreEqual = Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(true));
            } else {
                zAreEqual = false;
            }
            boolean z2 = zAreEqual;
            if (jsonObject != null) {
                jsonElement2 = (JsonElement) jsonObject.get((Object) "nextOffset");
            } else {
                jsonElement2 = null;
            }
            if (jsonElement2 instanceof JsonPrimitive) {
                jsonPrimitive2 = (JsonPrimitive) jsonElement2;
            } else {
                jsonPrimitive2 = null;
            }
            return new PageText(str2, page$str2, page$str3, page$pairs, page$pairs2, z2, jsonPrimitive2 != null ? JsonElementKt.getIntOrNull(jsonPrimitive2) : null, null, null, 384, null);
        }
        String str3 = (String) page;
        if (webTabInvoke.getCrashed()) {
            throw new WebTabCrashed(webTabInvoke.getId());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebScreen webScreen = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(str3);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        jsonObject = (JsonObject) objM9749constructorimpl;
        page$str = readPage$str(jsonObject, ImagesContract.URL);
        if (page$str.length() == 0) {
            c11141.L$0 = jsonObject;
            c11141.label = 2;
            Object objUrl$app_release = url$app_release(webTabInvoke, c11141);
            if (objUrl$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            jsonObject2 = jsonObject;
            page = objUrl$app_release;
            str = (String) page;
            if (str == null) {
                str = "";
            }
            page$str = str;
            jsonObject = jsonObject2;
        }
        String str4 = page$str;
        String page$str4 = readPage$str(jsonObject, TerminalActivity.EXTRA_TITLE);
        String page$str5 = readPage$str(jsonObject, "text");
        List<Pair<String, String>> page$pairs3 = readPage$pairs(jsonObject, "links", "text");
        List<Pair<String, String>> page$pairs4 = readPage$pairs(jsonObject, "images", "alt");
        if (jsonObject != null) {
            jsonElement = (JsonElement) jsonObject.get((Object) "truncated");
        } else {
            jsonElement = null;
        }
        if (jsonElement instanceof JsonPrimitive) {
            jsonPrimitive = (JsonPrimitive) jsonElement;
        } else {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            zAreEqual = Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(true));
        } else {
            zAreEqual = false;
        }
        boolean z3 = zAreEqual;
        if (jsonObject != null) {
            jsonElement2 = (JsonElement) jsonObject.get((Object) "nextOffset");
        } else {
            jsonElement2 = null;
        }
        if (jsonElement2 instanceof JsonPrimitive) {
            jsonPrimitive2 = (JsonPrimitive) jsonElement2;
        } else {
            jsonPrimitive2 = null;
        }
        return new PageText(str4, page$str4, page$str5, page$pairs3, page$pairs4, z3, jsonPrimitive2 != null ? JsonElementKt.getIntOrNull(jsonPrimitive2) : null, null, null, 384, null);
    }

    private static final String readPage$str(JsonObject jsonObject, String str) {
        String content = null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                content = jsonPrimitive.getContent();
            }
        }
        return content == null ? "" : content;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    private static final List<Pair<String, String>> readPage$pairs(JsonObject jsonObject, String str, String str2) {
        String content;
        Pair pair;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        Iterable<JsonElement> iterableEmptyList = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement2 : iterableEmptyList) {
            JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject2 == null) {
                pair = null;
            } else {
                Object obj = jsonObject2.get((Object) str2);
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                String content2 = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
                if (content2 == null) {
                    content2 = "";
                }
                Object obj2 = jsonObject2.get((Object) ImagesContract.URL);
                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                if (jsonPrimitive2 == null || (content = jsonPrimitive2.getContent()) == null) {
                    pair = null;
                } else {
                    pair = TuplesKt.to(content2, content);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object read(PageRead pageRead, Continuation<? super PageText> continuation) throws WebTabCrashed, WebTabHandedOver, WebDialogOpen {
        if (pageRead.getUrl() != null) {
            String url = pageRead.getUrl();
            Intrinsics.checkNotNull(url);
            return WebReadOpsKt.readInBackground(this, pageRead, url, continuation);
        }
        String strCrashedTab = WebDevtoolsOpsKt.crashedTab(this);
        if (strCrashedTab != null) {
            if (this.currentTab.invoke() != null) {
                strCrashedTab = null;
            }
            if (strCrashedTab != null) {
                throw new WebTabCrashed(strCrashedTab);
            }
        }
        WebTab webTabInvoke = this.currentTab.invoke();
        if (webTabInvoke == null) {
            return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
        }
        if (webTabInvoke.getCrashed()) {
            throw new WebTabCrashed(webTabInvoke.getId());
        }
        WebTabPool webTabPool = this.pool;
        if (webTabPool != null && webTabPool.isLocked(webTabInvoke.getId())) {
            throw new WebTabHandedOver(webTabInvoke.getId());
        }
        dialogGuard$app_release(webTabInvoke);
        return WebReadOpsKt.digestTab(this, webTabInvoke, pageRead, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object evaluate(String str, long j, JsonObject jsonObject, Continuation<? super EvalJs> continuation) throws WebTabCrashed, WebTabHandedOver, WebDialogOpen {
        C11001 c11001;
        WebTab webTab;
        if (continuation instanceof C11001) {
            c11001 = (C11001) continuation;
            if ((c11001.label & Integer.MIN_VALUE) != 0) {
                c11001.label -= Integer.MIN_VALUE;
            } else {
                c11001 = new C11001(continuation);
            }
        } else {
            c11001 = new C11001(continuation);
        }
        C11001 c11002 = c11001;
        Object obj = c11002.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11002.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strCrashedTab = WebDevtoolsOpsKt.crashedTab(this);
            String str2 = null;
            Object[] objArr = 0;
            if (strCrashedTab != null) {
                if (this.currentTab.invoke() != null) {
                    strCrashedTab = null;
                }
                if (strCrashedTab != null) {
                    throw new WebTabCrashed(strCrashedTab);
                }
            }
            WebTab webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke == null) {
                return new EvalJs.Failed("no_tab_open", "No web page is open.");
            }
            if (webTabInvoke.getCrashed()) {
                throw new WebTabCrashed(webTabInvoke.getId());
            }
            WebTabPool webTabPool = this.pool;
            if (webTabPool != null && webTabPool.isLocked(webTabInvoke.getId())) {
                throw new WebTabHandedOver(webTabInvoke.getId());
            }
            dialogGuard$app_release(webTabInvoke);
            CdpSession cdpSessionDevtools = WebDevtoolsOpsKt.devtools(this, webTabInvoke);
            if (cdpSessionDevtools == null) {
                return new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "This page has no DevTools connection, so read scripts cannot run here. Use web_read_page or web_observe instead.");
            }
            ReadScriptRunner readScriptRunner = this.readers.get(webTabInvoke);
            if (readScriptRunner == null) {
                readScriptRunner = new ReadScriptRunner(cdpSessionDevtools, str2, 2, objArr == true ? 1 : 0);
                this.readers.put(webTabInvoke, readScriptRunner);
            } else {
                if (readScriptRunner.getSession() != cdpSessionDevtools) {
                    readScriptRunner = null;
                }
                if (readScriptRunner == null) {
                    readScriptRunner = new ReadScriptRunner(cdpSessionDevtools, str2, 2, objArr == true ? 1 : 0);
                    this.readers.put(webTabInvoke, readScriptRunner);
                }
            }
            ReadScriptRunner readScriptRunner2 = readScriptRunner;
            try {
                c11002.L$0 = webTabInvoke;
                c11002.label = 1;
                Object objRun = readScriptRunner2.run(str, jsonObject, j, c11002);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRun;
                webTab = webTabInvoke;
            } catch (CdpConnectionClosedException unused) {
                webTab = webTabInvoke;
                if (!webTab.getCrashed()) {
                    throw new WebTabCrashed(webTab.getId());
                }
                return new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "The page's DevTools connection was lost.");
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            webTab = (WebTab) c11002.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CdpConnectionClosedException unused2) {
                if (!webTab.getCrashed()) {
                    throw new WebTabCrashed(webTab.getId());
                }
                return new EvalJs.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "The page's DevTools connection was lost.");
            }
        }
        return (EvalJs) obj;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object runScript(String str, long j, ScriptBridge scriptBridge, Continuation<? super ScriptRun> continuation) throws WebTabCrashed, WebTabHandedOver, WebDialogOpen {
        C11151 c11151;
        WebTab webTab;
        if (continuation instanceof C11151) {
            c11151 = (C11151) continuation;
            if ((c11151.label & Integer.MIN_VALUE) != 0) {
                c11151.label -= Integer.MIN_VALUE;
            } else {
                c11151 = new C11151(continuation);
            }
        } else {
            c11151 = new C11151(continuation);
        }
        C11151 c11152 = c11151;
        Object obj = c11152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11152.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strCrashedTab = WebDevtoolsOpsKt.crashedTab(this);
            if (strCrashedTab != null) {
                if (this.currentTab.invoke() != null) {
                    strCrashedTab = null;
                }
                if (strCrashedTab != null) {
                    throw new WebTabCrashed(strCrashedTab);
                }
            }
            WebTab webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke == null) {
                return new ScriptRun.Failed("no_tab_open", "No web page is open.", null, 4, null);
            }
            if (webTabInvoke.getCrashed()) {
                throw new WebTabCrashed(webTabInvoke.getId());
            }
            WebTabPool webTabPool = this.pool;
            if (webTabPool != null && webTabPool.isLocked(webTabInvoke.getId())) {
                throw new WebTabHandedOver(webTabInvoke.getId());
            }
            dialogGuard$app_release(webTabInvoke);
            CdpSession cdpSessionSession = webTabInvoke.getDevtools().session(webTabInvoke);
            if (cdpSessionSession == null) {
                return new ScriptRun.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "This page has no DevTools connection, so page scripts cannot run here.", null, 4, null);
            }
            try {
                PageScriptRunner pageScriptRunner = new PageScriptRunner(cdpSessionSession, null, new AnonymousClass4(webTabInvoke, this, null), 2, null);
                c11152.L$0 = webTabInvoke;
                c11152.label = 1;
                Object objRun = pageScriptRunner.run(str, j, scriptBridge, c11152);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRun;
                webTab = webTabInvoke;
            } catch (CdpConnectionClosedException unused) {
                webTab = webTabInvoke;
                if (!webTab.getCrashed()) {
                    throw new WebTabCrashed(webTab.getId());
                }
                return new ScriptRun.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "The page's DevTools connection was lost.", null, 4, null);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            webTab = (WebTab) c11152.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CdpConnectionClosedException unused2) {
                if (!webTab.getCrashed()) {
                    throw new WebTabCrashed(webTab.getId());
                }
                return new ScriptRun.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, "The page's DevTools connection was lost.", null, 4, null);
            }
        }
        return (ScriptRun) obj;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$runScript$4, reason: invalid class name */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/ScriptRun$Failed;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$runScript$4", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super ScriptRun.Failed>, Object> {
        final /* synthetic */ WebTab $tab;
        int label;
        final /* synthetic */ WebScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(WebTab webTab, WebScreen webScreen, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$tab = webTab;
            this.this$0 = webScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass4(this.$tab, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScriptRun.Failed> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$tab.getCrashed()) {
                return new ScriptRun.Failed(WebScreen.TAB_CRASHED, "The page's tab crashed.", null, 4, null);
            }
            WebTabPool pool = this.this$0.getPool();
            if (pool != null && pool.isLocked(this.$tab.getId())) {
                return new ScriptRun.Failed(WebScreen.HANDED_OVER, "The user took over this page, so the script stopped.", null, 4, null);
            }
            if (this.this$0.getCurrentTab$app_release().invoke() != this.$tab) {
                return new ScriptRun.Failed("tab_changed", "The current tab changed, so the script stopped.", null, 4, null);
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:106:0x02be  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0302  */
    /* JADX WARN: Code duplicated, block: B:121:0x0308  */
    /* JADX WARN: Code duplicated, block: B:122:0x030a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x033d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0362 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x0363  */
    /* JADX WARN: Code duplicated, block: B:137:0x037d  */
    /* JADX WARN: Code duplicated, block: B:140:0x039d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:141:0x039e  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x03be  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x03db  */
    /* JADX WARN: Code duplicated, block: B:52:0x01df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0209  */
    /* JADX WARN: Code duplicated, block: B:66:0x0212  */
    /* JADX WARN: Code duplicated, block: B:68:0x0218  */
    /* JADX WARN: Code duplicated, block: B:70:0x0225  */
    /* JADX WARN: Code duplicated, block: B:79:0x0263  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x026d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0274  */
    /* JADX WARN: Code duplicated, block: B:95:0x029c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object navigate(String str, boolean z, Continuation<? super NavResult> continuation) throws Throwable {
        C11101 c11101;
        String str2;
        Ref.BooleanRef booleanRef;
        WebTab webTab;
        Object objNetwork;
        String str3;
        WebTab webTab2;
        NetworkTracker networkTracker;
        WebFiles webFiles;
        int iCount;
        WebTab webTab3;
        int i;
        NetworkTracker networkTracker2;
        WebDownloads downloads;
        String mainFrameError;
        String str4;
        Ref.BooleanRef booleanRef2;
        String str5;
        WebFiles webFiles2;
        Ref.BooleanRef booleanRef3;
        WebTab webTab4;
        String str6;
        WebDownloads downloads2;
        String str7;
        WebFiles webFiles3;
        Object obj;
        String mainFrameError2;
        PageDialog current;
        String str8;
        PageDialog pageDialog;
        WebTab webTab5;
        String str9;
        Object obj2;
        Object obj3;
        Object obj4;
        String str10;
        WebDownloads downloads3;
        List<DownloadInfo> listSince;
        Integer httpErrorStatus;
        Integer num;
        Object obj5;
        Ref.BooleanRef booleanRef4;
        WebTab webTab6;
        String id;
        Object objUrl$app_release;
        WebTab webTab7;
        Ref.BooleanRef booleanRef5;
        Object obj6;
        Object obj7;
        PageDialog pageDialog2;
        String str11;
        String str12;
        String str13;
        Integer num2;
        String str14;
        Object objTitle$app_release;
        Object obj8;
        Boolean bool;
        PageDialog pageDialog3;
        Ref.BooleanRef booleanRef6;
        String str15;
        String str16;
        WebTab webTab8;
        String str17;
        Integer num3;
        boolean z2;
        if (continuation instanceof C11101) {
            c11101 = (C11101) continuation;
            if ((c11101.label & Integer.MIN_VALUE) != 0) {
                c11101.label -= Integer.MIN_VALUE;
            } else {
                c11101 = new C11101(continuation);
            }
        } else {
            c11101 = new C11101(continuation);
        }
        C11101 c11102 = c11101;
        Object objWithContext = c11102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11102.label) {
            case 0:
                ResultKt.throwOnFailure(objWithContext);
                WebTabPool webTabPool = this.pool;
                if (webTabPool == null) {
                    throw new UnsupportedOperationException(NO_POOL);
                }
                String str18 = this.taskId;
                Intrinsics.checkNotNull(str18);
                Ref.BooleanRef booleanRef7 = new Ref.BooleanRef();
                WebTab webTabCurrent = webTabPool.current(str18);
                if (webTabCurrent != null) {
                    if (z || WebSnapshotOpsKt.borrowed(this, webTabCurrent) || !webTabPool.isLocked(webTabCurrent.getId())) {
                        webTabCurrent = null;
                    }
                    if (webTabCurrent != null) {
                        throw new WebTabHandedOver(webTabCurrent.getId());
                    }
                }
                WebTab webTabCurrent2 = webTabPool.current(str18);
                if (webTabCurrent2 != null) {
                    if (z || webTabCurrent2.getCrashed() || WebSnapshotOpsKt.borrowed(this, webTabCurrent2)) {
                        webTabCurrent2 = null;
                    }
                    if (webTabCurrent2 != null) {
                        dialogGuard$app_release(webTabCurrent2);
                    }
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                WebScreen$navigate$tab$1 webScreen$navigate$tab$1 = new WebScreen$navigate$tab$1(webTabPool, str18, z, this, booleanRef7, null);
                str2 = str;
                c11102.L$0 = str2;
                booleanRef = booleanRef7;
                c11102.L$1 = booleanRef;
                c11102.label = 1;
                objWithContext = BuildersKt.withContext(main, webScreen$navigate$tab$1, c11102);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab = (WebTab) objWithContext;
                c11102.L$0 = str2;
                c11102.L$1 = booleanRef;
                c11102.L$2 = webTab;
                c11102.label = 2;
                objNetwork = WebDevtoolsOpsKt.network(this, webTab, c11102);
                if (objNetwork == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                webTab2 = webTab;
                objWithContext = objNetwork;
                networkTracker = (NetworkTracker) objWithContext;
                webFiles = this.files;
                if (webFiles != null || (downloads = webFiles.getDownloads()) == null) {
                    iCount = 0;
                } else {
                    iCount = downloads.count();
                }
                c11102.L$0 = str3;
                c11102.L$1 = booleanRef;
                c11102.L$2 = webTab2;
                c11102.L$3 = networkTracker;
                c11102.I$0 = iCount;
                c11102.label = 3;
                if (webTab2.load(str3, 20000L, c11102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab3 = webTab2;
                i = iCount;
                networkTracker2 = networkTracker;
                if (!webTab3.getCrashed()) {
                    throw new WebTabCrashed(webTab3.getId());
                }
                mainFrameError = webTab3.getMainFrameError();
                if (mainFrameError != null) {
                    str4 = null;
                    if (!StringsKt.contains$default((CharSequence) mainFrameError, (CharSequence) CLEARTEXT, false, 2, (Object) null) && StringsKt.startsWith(str3, "http://", true)) {
                        String strSubstring = str3.substring(7);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String str19 = "https://" + strSubstring;
                        c11102.L$0 = booleanRef;
                        c11102.L$1 = webTab3;
                        c11102.L$2 = networkTracker2;
                        c11102.L$3 = str3;
                        c11102.I$0 = i;
                        c11102.label = 4;
                        if (webTab3.load(str19, 20000L, c11102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str5 = str3;
                        booleanRef2 = booleanRef;
                        if (webTab3.getCrashed()) {
                            throw new WebTabCrashed(webTab3.getId());
                        }
                    }
                    webFiles2 = this.files;
                    if (webFiles2 != null || (downloads2 = webFiles2.getDownloads()) == null) {
                        booleanRef3 = booleanRef2;
                        webTab4 = webTab3;
                        str6 = str5;
                    } else {
                        c11102.L$0 = booleanRef2;
                        c11102.L$1 = webTab3;
                        c11102.L$2 = networkTracker2;
                        c11102.L$3 = str5;
                        c11102.I$0 = i;
                        c11102.label = 5;
                        if (downloads2.awaitNamed(1500L, c11102) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str7 = str5;
                        booleanRef3 = booleanRef2;
                        webTab4 = webTab3;
                        str6 = str7;
                    }
                    webFiles3 = this.files;
                    if (webFiles3 != null || (downloads3 = webFiles3.getDownloads()) == null || (listSince = downloads3.since(i)) == null) {
                        obj = str4;
                    } else {
                        obj = (DownloadInfo) CollectionsKt.lastOrNull((List) listSince);
                    }
                    mainFrameError2 = webTab4.getMainFrameError();
                    if (obj == null || webTab4.getLoadBecameDownload()) {
                        mainFrameError2 = str4;
                    }
                    current = webTab4.getDialogs().getCurrent();
                    if (!webTab4.getLastLoadFinished() && mainFrameError2 == null && current == null) {
                        c11102.L$0 = booleanRef3;
                        c11102.L$1 = webTab4;
                        c11102.L$2 = str6;
                        c11102.L$3 = obj;
                        c11102.L$4 = mainFrameError2;
                        c11102.L$5 = current;
                        c11102.label = 6;
                        Object obj9 = settle$app_release(webTab4, networkTracker2, c11102);
                        if (obj9 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = obj;
                        str10 = mainFrameError2;
                        objWithContext = obj9;
                        obj3 = (Boolean) objWithContext;
                        webTab5 = webTab4;
                        str9 = str6;
                        obj2 = obj4;
                        str8 = str10;
                        pageDialog = current;
                    } else {
                        str8 = mainFrameError2;
                        pageDialog = current;
                        webTab5 = webTab4;
                        str9 = str6;
                        obj2 = obj;
                        obj3 = str4;
                    }
                    if (!webTab5.getCrashed()) {
                        throw new WebTabCrashed(webTab5.getId());
                    }
                    httpErrorStatus = webTab5.getHttpErrorStatus();
                    if (httpErrorStatus != null) {
                        Object obj10 = obj3;
                        num = httpErrorStatus;
                        obj5 = obj10;
                    } else if (str8 != null && obj2 == null && pageDialog == null) {
                        PageScript pageScriptScript$app_release = script$app_release(webTab5);
                        c11102.L$0 = booleanRef3;
                        c11102.L$1 = webTab5;
                        c11102.L$2 = str9;
                        c11102.L$3 = obj2;
                        c11102.L$4 = str8;
                        c11102.L$5 = pageDialog;
                        c11102.L$6 = obj3;
                        c11102.label = 7;
                        Object objNavStatus = pageScriptScript$app_release.navStatus(c11102);
                        if (objNavStatus == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanRef4 = booleanRef3;
                        Object obj11 = obj3;
                        webTab6 = webTab5;
                        objWithContext = objNavStatus;
                        obj5 = obj11;
                        booleanRef3 = booleanRef4;
                        WebTab webTab9 = webTab6;
                        num = (Integer) objWithContext;
                        webTab5 = webTab9;
                    } else {
                        obj5 = obj3;
                        num = str4;
                    }
                    id = webTab5.getId();
                    c11102.L$0 = booleanRef3;
                    c11102.L$1 = webTab5;
                    c11102.L$2 = str9;
                    c11102.L$3 = obj2;
                    c11102.L$4 = str8;
                    c11102.L$5 = pageDialog;
                    c11102.L$6 = obj5;
                    c11102.L$7 = num;
                    c11102.L$8 = id;
                    c11102.label = 8;
                    objUrl$app_release = url$app_release(webTab5, c11102);
                    if (objUrl$app_release == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Ref.BooleanRef booleanRef8 = booleanRef3;
                    webTab7 = webTab5;
                    objWithContext = objUrl$app_release;
                    booleanRef5 = booleanRef8;
                    Object obj12 = obj2;
                    obj6 = obj5;
                    obj7 = obj12;
                    String str20 = str9;
                    pageDialog2 = pageDialog;
                    str11 = id;
                    str12 = str20;
                    Integer num4 = num;
                    str13 = str8;
                    num2 = num4;
                    str14 = (String) objWithContext;
                    if (str14 == null) {
                        str14 = "";
                    }
                    c11102.L$0 = booleanRef5;
                    c11102.L$1 = webTab7;
                    c11102.L$2 = str12;
                    c11102.L$3 = obj7;
                    c11102.L$4 = str13;
                    c11102.L$5 = pageDialog2;
                    c11102.L$6 = obj6;
                    c11102.L$7 = num2;
                    c11102.L$8 = str11;
                    c11102.L$9 = str14;
                    c11102.label = 9;
                    objTitle$app_release = title$app_release(webTab7, c11102);
                    if (objTitle$app_release == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj8 = obj7;
                    bool = obj6;
                    pageDialog3 = pageDialog2;
                    booleanRef6 = booleanRef5;
                    str15 = str14;
                    objWithContext = objTitle$app_release;
                    str16 = str12;
                    webTab8 = webTab7;
                    str17 = str13;
                    num3 = num2;
                    TabInfo tabInfo = new TabInfo(str11, str15, (String) objWithContext, true);
                    if (!webTab8.getLastLoadFinished() && str17 == null && obj8 == null && pageDialog3 == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return new NavResult(tabInfo, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
                }
                str4 = null;
                booleanRef2 = booleanRef;
                str5 = str4;
                webFiles2 = this.files;
                if (webFiles2 != null) {
                }
                booleanRef3 = booleanRef2;
                webTab4 = webTab3;
                str6 = str5;
                webFiles3 = this.files;
                if (webFiles3 != null) {
                    obj = str4;
                } else {
                    obj = str4;
                }
                mainFrameError2 = webTab4.getMainFrameError();
                if (obj == null) {
                    mainFrameError2 = str4;
                } else {
                    mainFrameError2 = str4;
                }
                current = webTab4.getDialogs().getCurrent();
                if (!webTab4.getLastLoadFinished()) {
                }
                str8 = mainFrameError2;
                pageDialog = current;
                webTab5 = webTab4;
                str9 = str6;
                obj2 = obj;
                obj3 = str4;
                if (!webTab5.getCrashed()) {
                    throw new WebTabCrashed(webTab5.getId());
                }
                httpErrorStatus = webTab5.getHttpErrorStatus();
                if (httpErrorStatus != null) {
                    if (str8 != null) {
                    }
                    obj5 = obj3;
                    num = str4;
                } else {
                    Object obj13 = obj3;
                    num = httpErrorStatus;
                    obj5 = obj13;
                }
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef9 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef9;
                Object obj14 = obj2;
                obj6 = obj5;
                obj7 = obj14;
                String str21 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str21;
                Integer num5 = num;
                str13 = str8;
                num2 = num5;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo2 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo2, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 1:
                Ref.BooleanRef booleanRef10 = (Ref.BooleanRef) c11102.L$1;
                String str22 = (String) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                booleanRef = booleanRef10;
                str2 = str22;
                webTab = (WebTab) objWithContext;
                c11102.L$0 = str2;
                c11102.L$1 = booleanRef;
                c11102.L$2 = webTab;
                c11102.label = 2;
                objNetwork = WebDevtoolsOpsKt.network(this, webTab, c11102);
                if (objNetwork == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                webTab2 = webTab;
                objWithContext = objNetwork;
                networkTracker = (NetworkTracker) objWithContext;
                webFiles = this.files;
                if (webFiles != null) {
                    iCount = 0;
                } else {
                    iCount = 0;
                }
                c11102.L$0 = str3;
                c11102.L$1 = booleanRef;
                c11102.L$2 = webTab2;
                c11102.L$3 = networkTracker;
                c11102.I$0 = iCount;
                c11102.label = 3;
                if (webTab2.load(str3, 20000L, c11102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab3 = webTab2;
                i = iCount;
                networkTracker2 = networkTracker;
                if (!webTab3.getCrashed()) {
                    throw new WebTabCrashed(webTab3.getId());
                }
                mainFrameError = webTab3.getMainFrameError();
                if (mainFrameError != null) {
                    str4 = null;
                    if (!StringsKt.contains$default((CharSequence) mainFrameError, (CharSequence) CLEARTEXT, false, 2, (Object) null)) {
                    }
                    break;
                } else {
                    str4 = null;
                }
                booleanRef2 = booleanRef;
                str5 = str4;
                webFiles2 = this.files;
                if (webFiles2 != null) {
                    break;
                }
                booleanRef3 = booleanRef2;
                webTab4 = webTab3;
                str6 = str5;
                webFiles3 = this.files;
                if (webFiles3 != null) {
                    obj = str4;
                } else {
                    obj = str4;
                }
                mainFrameError2 = webTab4.getMainFrameError();
                if (obj == null) {
                    mainFrameError2 = str4;
                } else {
                    mainFrameError2 = str4;
                }
                current = webTab4.getDialogs().getCurrent();
                if (!webTab4.getLastLoadFinished()) {
                }
                str8 = mainFrameError2;
                pageDialog = current;
                webTab5 = webTab4;
                str9 = str6;
                obj2 = obj;
                obj3 = str4;
                if (!webTab5.getCrashed()) {
                    throw new WebTabCrashed(webTab5.getId());
                }
                httpErrorStatus = webTab5.getHttpErrorStatus();
                if (httpErrorStatus != null) {
                    if (str8 != null) {
                    }
                    obj5 = obj3;
                    num = str4;
                } else {
                    Object obj15 = obj3;
                    num = httpErrorStatus;
                    obj5 = obj15;
                }
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef11 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef11;
                Object obj16 = obj2;
                obj6 = obj5;
                obj7 = obj16;
                String str23 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str23;
                Integer num6 = num;
                str13 = str8;
                num2 = num6;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo3 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo3, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 2:
                webTab2 = (WebTab) c11102.L$2;
                booleanRef = (Ref.BooleanRef) c11102.L$1;
                String str24 = (String) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str3 = str24;
                networkTracker = (NetworkTracker) objWithContext;
                webFiles = this.files;
                if (webFiles != null) {
                    iCount = 0;
                } else {
                    iCount = 0;
                }
                c11102.L$0 = str3;
                c11102.L$1 = booleanRef;
                c11102.L$2 = webTab2;
                c11102.L$3 = networkTracker;
                c11102.I$0 = iCount;
                c11102.label = 3;
                if (webTab2.load(str3, 20000L, c11102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab3 = webTab2;
                i = iCount;
                networkTracker2 = networkTracker;
                if (!webTab3.getCrashed()) {
                    throw new WebTabCrashed(webTab3.getId());
                }
                mainFrameError = webTab3.getMainFrameError();
                if (mainFrameError != null) {
                    str4 = null;
                    if (!StringsKt.contains$default((CharSequence) mainFrameError, (CharSequence) CLEARTEXT, false, 2, (Object) null)) {
                    }
                    break;
                } else {
                    str4 = null;
                }
                booleanRef2 = booleanRef;
                str5 = str4;
                webFiles2 = this.files;
                if (webFiles2 != null) {
                    break;
                }
                booleanRef3 = booleanRef2;
                webTab4 = webTab3;
                str6 = str5;
                webFiles3 = this.files;
                if (webFiles3 != null) {
                    obj = str4;
                } else {
                    obj = str4;
                }
                mainFrameError2 = webTab4.getMainFrameError();
                if (obj == null) {
                    mainFrameError2 = str4;
                } else {
                    mainFrameError2 = str4;
                }
                current = webTab4.getDialogs().getCurrent();
                if (!webTab4.getLastLoadFinished()) {
                }
                str8 = mainFrameError2;
                pageDialog = current;
                webTab5 = webTab4;
                str9 = str6;
                obj2 = obj;
                obj3 = str4;
                if (!webTab5.getCrashed()) {
                    throw new WebTabCrashed(webTab5.getId());
                }
                httpErrorStatus = webTab5.getHttpErrorStatus();
                if (httpErrorStatus != null) {
                    if (str8 != null) {
                    }
                    obj5 = obj3;
                    num = str4;
                } else {
                    Object obj17 = obj3;
                    num = httpErrorStatus;
                    obj5 = obj17;
                }
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef12 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef12;
                Object obj18 = obj2;
                obj6 = obj5;
                obj7 = obj18;
                String str25 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str25;
                Integer num7 = num;
                str13 = str8;
                num2 = num7;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo4 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo4, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 3:
                i = c11102.I$0;
                NetworkTracker networkTracker3 = (NetworkTracker) c11102.L$3;
                WebTab webTab10 = (WebTab) c11102.L$2;
                Ref.BooleanRef booleanRef13 = (Ref.BooleanRef) c11102.L$1;
                str3 = (String) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                networkTracker2 = networkTracker3;
                booleanRef = booleanRef13;
                webTab3 = webTab10;
                if (!webTab3.getCrashed()) {
                    throw new WebTabCrashed(webTab3.getId());
                }
                mainFrameError = webTab3.getMainFrameError();
                if (mainFrameError != null) {
                    str4 = null;
                    if (!StringsKt.contains$default((CharSequence) mainFrameError, (CharSequence) CLEARTEXT, false, 2, (Object) null)) {
                    }
                    break;
                } else {
                    str4 = null;
                }
                booleanRef2 = booleanRef;
                str5 = str4;
                webFiles2 = this.files;
                if (webFiles2 != null) {
                    break;
                }
                booleanRef3 = booleanRef2;
                webTab4 = webTab3;
                str6 = str5;
                webFiles3 = this.files;
                if (webFiles3 != null) {
                    obj = str4;
                } else {
                    obj = str4;
                }
                mainFrameError2 = webTab4.getMainFrameError();
                if (obj == null) {
                    mainFrameError2 = str4;
                } else {
                    mainFrameError2 = str4;
                }
                current = webTab4.getDialogs().getCurrent();
                if (!webTab4.getLastLoadFinished()) {
                }
                str8 = mainFrameError2;
                pageDialog = current;
                webTab5 = webTab4;
                str9 = str6;
                obj2 = obj;
                obj3 = str4;
                if (!webTab5.getCrashed()) {
                    throw new WebTabCrashed(webTab5.getId());
                }
                httpErrorStatus = webTab5.getHttpErrorStatus();
                if (httpErrorStatus != null) {
                    if (str8 != null) {
                    }
                    obj5 = obj3;
                    num = str4;
                } else {
                    Object obj19 = obj3;
                    num = httpErrorStatus;
                    obj5 = obj19;
                }
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef14 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef14;
                Object obj110 = obj2;
                obj6 = obj5;
                obj7 = obj110;
                String str26 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str26;
                Integer num8 = num;
                str13 = str8;
                num2 = num8;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo5 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo5, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 4:
                i = c11102.I$0;
                String str27 = (String) c11102.L$3;
                networkTracker2 = (NetworkTracker) c11102.L$2;
                webTab3 = (WebTab) c11102.L$1;
                booleanRef2 = (Ref.BooleanRef) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str4 = null;
                str5 = str27;
                if (webTab3.getCrashed()) {
                    throw new WebTabCrashed(webTab3.getId());
                }
                webFiles2 = this.files;
                if (webFiles2 != null) {
                    break;
                }
                booleanRef3 = booleanRef2;
                webTab4 = webTab3;
                str6 = str5;
                webFiles3 = this.files;
                if (webFiles3 != null) {
                    obj = str4;
                } else {
                    obj = str4;
                }
                mainFrameError2 = webTab4.getMainFrameError();
                if (obj == null) {
                    mainFrameError2 = str4;
                } else {
                    mainFrameError2 = str4;
                }
                current = webTab4.getDialogs().getCurrent();
                if (!webTab4.getLastLoadFinished()) {
                }
                str8 = mainFrameError2;
                pageDialog = current;
                webTab5 = webTab4;
                str9 = str6;
                obj2 = obj;
                obj3 = str4;
                if (!webTab5.getCrashed()) {
                    throw new WebTabCrashed(webTab5.getId());
                }
                httpErrorStatus = webTab5.getHttpErrorStatus();
                if (httpErrorStatus != null) {
                    if (str8 != null) {
                    }
                    obj5 = obj3;
                    num = str4;
                } else {
                    Object obj111 = obj3;
                    num = httpErrorStatus;
                    obj5 = obj111;
                }
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef15 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef15;
                Object obj112 = obj2;
                obj6 = obj5;
                obj7 = obj112;
                String str28 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str28;
                Integer num9 = num;
                str13 = str8;
                num2 = num9;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo6 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo6, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 5:
                i = c11102.I$0;
                str7 = (String) c11102.L$3;
                networkTracker2 = (NetworkTracker) c11102.L$2;
                webTab3 = (WebTab) c11102.L$1;
                booleanRef2 = (Ref.BooleanRef) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str4 = null;
                booleanRef3 = booleanRef2;
                webTab4 = webTab3;
                str6 = str7;
                webFiles3 = this.files;
                if (webFiles3 != null) {
                    obj = str4;
                } else {
                    obj = str4;
                }
                mainFrameError2 = webTab4.getMainFrameError();
                if (obj == null) {
                    mainFrameError2 = str4;
                } else {
                    mainFrameError2 = str4;
                }
                current = webTab4.getDialogs().getCurrent();
                if (!webTab4.getLastLoadFinished()) {
                }
                str8 = mainFrameError2;
                pageDialog = current;
                webTab5 = webTab4;
                str9 = str6;
                obj2 = obj;
                obj3 = str4;
                if (!webTab5.getCrashed()) {
                    throw new WebTabCrashed(webTab5.getId());
                }
                httpErrorStatus = webTab5.getHttpErrorStatus();
                if (httpErrorStatus != null) {
                    if (str8 != null) {
                    }
                    obj5 = obj3;
                    num = str4;
                } else {
                    Object obj113 = obj3;
                    num = httpErrorStatus;
                    obj5 = obj113;
                }
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef16 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef16;
                Object obj114 = obj2;
                obj6 = obj5;
                obj7 = obj114;
                String str29 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str29;
                Integer num10 = num;
                str13 = str8;
                num2 = num10;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo7 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo7, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 6:
                current = (PageDialog) c11102.L$5;
                str10 = (String) c11102.L$4;
                obj4 = (DownloadInfo) c11102.L$3;
                str6 = (String) c11102.L$2;
                webTab4 = (WebTab) c11102.L$1;
                booleanRef3 = (Ref.BooleanRef) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str4 = null;
                obj3 = (Boolean) objWithContext;
                webTab5 = webTab4;
                str9 = str6;
                obj2 = obj4;
                str8 = str10;
                pageDialog = current;
                if (!webTab5.getCrashed()) {
                    throw new WebTabCrashed(webTab5.getId());
                }
                httpErrorStatus = webTab5.getHttpErrorStatus();
                if (httpErrorStatus != null) {
                    if (str8 != null) {
                    }
                    obj5 = obj3;
                    num = str4;
                } else {
                    Object obj115 = obj3;
                    num = httpErrorStatus;
                    obj5 = obj115;
                }
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef17 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef17;
                Object obj116 = obj2;
                obj6 = obj5;
                obj7 = obj116;
                String str210 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str210;
                Integer num11 = num;
                str13 = str8;
                num2 = num11;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo8 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo8, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 7:
                obj5 = (Boolean) c11102.L$6;
                pageDialog = (PageDialog) c11102.L$5;
                str8 = (String) c11102.L$4;
                obj2 = (DownloadInfo) c11102.L$3;
                str9 = (String) c11102.L$2;
                webTab6 = (WebTab) c11102.L$1;
                booleanRef4 = (Ref.BooleanRef) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                booleanRef3 = booleanRef4;
                WebTab webTab11 = webTab6;
                num = (Integer) objWithContext;
                webTab5 = webTab11;
                id = webTab5.getId();
                c11102.L$0 = booleanRef3;
                c11102.L$1 = webTab5;
                c11102.L$2 = str9;
                c11102.L$3 = obj2;
                c11102.L$4 = str8;
                c11102.L$5 = pageDialog;
                c11102.L$6 = obj5;
                c11102.L$7 = num;
                c11102.L$8 = id;
                c11102.label = 8;
                objUrl$app_release = url$app_release(webTab5, c11102);
                if (objUrl$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Ref.BooleanRef booleanRef18 = booleanRef3;
                webTab7 = webTab5;
                objWithContext = objUrl$app_release;
                booleanRef5 = booleanRef18;
                Object obj117 = obj2;
                obj6 = obj5;
                obj7 = obj117;
                String str211 = str9;
                pageDialog2 = pageDialog;
                str11 = id;
                str12 = str211;
                Integer num12 = num;
                str13 = str8;
                num2 = num12;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo9 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo9, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 8:
                String str30 = (String) c11102.L$8;
                Integer num13 = (Integer) c11102.L$7;
                Boolean bool2 = (Boolean) c11102.L$6;
                PageDialog pageDialog4 = (PageDialog) c11102.L$5;
                String str31 = (String) c11102.L$4;
                DownloadInfo downloadInfo = (DownloadInfo) c11102.L$3;
                str12 = (String) c11102.L$2;
                webTab7 = (WebTab) c11102.L$1;
                booleanRef5 = (Ref.BooleanRef) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str11 = str30;
                obj7 = downloadInfo;
                str13 = str31;
                pageDialog2 = pageDialog4;
                obj6 = bool2;
                num2 = num13;
                str14 = (String) objWithContext;
                if (str14 == null) {
                    str14 = "";
                }
                c11102.L$0 = booleanRef5;
                c11102.L$1 = webTab7;
                c11102.L$2 = str12;
                c11102.L$3 = obj7;
                c11102.L$4 = str13;
                c11102.L$5 = pageDialog2;
                c11102.L$6 = obj6;
                c11102.L$7 = num2;
                c11102.L$8 = str11;
                c11102.L$9 = str14;
                c11102.label = 9;
                objTitle$app_release = title$app_release(webTab7, c11102);
                if (objTitle$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj8 = obj7;
                bool = obj6;
                pageDialog3 = pageDialog2;
                booleanRef6 = booleanRef5;
                str15 = str14;
                objWithContext = objTitle$app_release;
                str16 = str12;
                webTab8 = webTab7;
                str17 = str13;
                num3 = num2;
                TabInfo tabInfo10 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo10, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            case 9:
                str15 = (String) c11102.L$9;
                str11 = (String) c11102.L$8;
                Integer num14 = (Integer) c11102.L$7;
                Boolean bool3 = (Boolean) c11102.L$6;
                PageDialog pageDialog5 = (PageDialog) c11102.L$5;
                String str32 = (String) c11102.L$4;
                DownloadInfo downloadInfo2 = (DownloadInfo) c11102.L$3;
                String str33 = (String) c11102.L$2;
                webTab8 = (WebTab) c11102.L$1;
                booleanRef6 = (Ref.BooleanRef) c11102.L$0;
                ResultKt.throwOnFailure(objWithContext);
                pageDialog3 = pageDialog5;
                str17 = str32;
                obj8 = downloadInfo2;
                str16 = str33;
                num3 = num14;
                bool = bool3;
                TabInfo tabInfo11 = new TabInfo(str11, str15, (String) objWithContext, true);
                if (!webTab8.getLastLoadFinished()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new NavResult(tabInfo11, z2, num3, booleanRef6.element, webTab8.getLastExternalLink(), bool, str17, str16, obj8, pageDialog3);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$tabs$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/TabInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$tabs$2", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TabInfo>>, Object> {
        final /* synthetic */ WebTabPool $pool;
        int label;
        final /* synthetic */ WebScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11242(WebTabPool webTabPool, WebScreen webScreen, Continuation<? super C11242> continuation) {
            super(2, continuation);
            this.$pool = webTabPool;
            this.this$0 = webScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11242(this.$pool, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TabInfo>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<TabInfo>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TabInfo>> continuation) {
            return ((C11242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebTabPool webTabPool = this.$pool;
            String taskId = this.this$0.getTaskId();
            Intrinsics.checkNotNull(taskId);
            return webTabPool.list(taskId);
        }
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object tabs(Continuation<? super List<TabInfo>> continuation) {
        WebTabPool webTabPool = this.pool;
        if (webTabPool == null) {
            throw new UnsupportedOperationException(NO_POOL);
        }
        return BuildersKt.withContext(Dispatchers.getMain(), new C11242(webTabPool, this, null), continuation);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object switchTab(String str, Continuation<? super TabInfo> continuation) throws WebTabHandedOver {
        WebTabPool webTabPool = this.pool;
        if (webTabPool == null) {
            throw new UnsupportedOperationException(NO_POOL);
        }
        String str2 = this.taskId;
        Intrinsics.checkNotNull(str2);
        WebTab webTabCurrent = webTabPool.current(str2);
        if (webTabCurrent != null) {
            if (!webTabPool.isLocked(webTabCurrent.getId())) {
                webTabCurrent = null;
            }
            if (webTabCurrent != null) {
                throw new WebTabHandedOver(webTabCurrent.getId());
            }
        }
        return BuildersKt.withContext(Dispatchers.getMain(), new C11234(webTabPool, this, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$switchTab$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/TabInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$switchTab$4", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11234 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TabInfo>, Object> {
        final /* synthetic */ WebTabPool $pool;
        final /* synthetic */ String $tabId;
        int label;
        final /* synthetic */ WebScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11234(WebTabPool webTabPool, WebScreen webScreen, String str, Continuation<? super C11234> continuation) {
            super(2, continuation);
            this.$pool = webTabPool;
            this.this$0 = webScreen;
            this.$tabId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11234(this.$pool, this.this$0, this.$tabId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TabInfo> continuation) {
            return ((C11234) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebTabPool webTabPool = this.$pool;
            String taskId = this.this$0.getTaskId();
            Intrinsics.checkNotNull(taskId);
            if (webTabPool.switchTo(taskId, this.$tabId) == null) {
                return null;
            }
            List<TabInfo> list = this.$pool.list(this.this$0.getTaskId());
            String str = this.$tabId;
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((TabInfo) obj2).getTabId(), str)) {
                    return obj2;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$closeTab$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$closeTab$2", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WebTabPool $pool;
        final /* synthetic */ String $tabId;
        int label;
        final /* synthetic */ WebScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebTabPool webTabPool, WebScreen webScreen, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pool = webTabPool;
            this.this$0 = webScreen;
            this.$tabId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$pool, this.this$0, this.$tabId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebTabPool webTabPool = this.$pool;
            String taskId = this.this$0.getTaskId();
            Intrinsics.checkNotNull(taskId);
            return Boxing.boxBoolean(webTabPool.close(taskId, this.$tabId));
        }
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object closeTab(String str, Continuation<? super Boolean> continuation) {
        WebTabPool webTabPool = this.pool;
        if (webTabPool == null) {
            throw new UnsupportedOperationException(NO_POOL);
        }
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(webTabPool, this, str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object keepOpen(boolean z, String str, Continuation<? super KeepOpenResult> continuation) throws WebTabIsUsers, WebTabCrashed {
        C11081 c11081;
        Function0<KeptPage> function0;
        WebTab webTab;
        String str2;
        if (continuation instanceof C11081) {
            c11081 = (C11081) continuation;
            if ((c11081.label & Integer.MIN_VALUE) != 0) {
                c11081.label -= Integer.MIN_VALUE;
            } else {
                c11081 = new C11081(continuation);
            }
        } else {
            c11081 = new C11081(continuation);
        }
        Object objWithContext = c11081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11081.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            function0 = this.keptNow;
            if (function0 == null) {
                throw new UnsupportedOperationException("no page keeper");
            }
            WebTabPool webTabPool = this.pool;
            if (webTabPool == null) {
                throw new UnsupportedOperationException(NO_POOL);
            }
            if (!z) {
                KeepMark keepMark = this.keepMark;
                this.keepMark = null;
                return new KeepOpenResult(false, keepMark != null ? keepMark.getTabId() : null, null, null, null, 2, null, 64, null);
            }
            WebTab webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke == null) {
                String strCrashedTab = WebDevtoolsOpsKt.crashedTab(this);
                if (strCrashedTab == null) {
                    return null;
                }
                throw new WebTabCrashed(strCrashedTab);
            }
            if (webTabInvoke.getCrashed()) {
                throw new WebTabCrashed(webTabInvoke.getId());
            }
            if (webTabPool.isExternal(webTabInvoke.getId())) {
                throw new WebTabIsUsers(webTabInvoke.getId());
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C11092 c11092 = new C11092(webTabInvoke, null);
            c11081.L$0 = str;
            c11081.L$1 = function0;
            c11081.L$2 = webTabInvoke;
            c11081.label = 1;
            objWithContext = BuildersKt.withContext(main, c11092, c11081);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            webTab = webTabInvoke;
            str2 = str;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            webTab = (WebTab) c11081.L$2;
            function0 = (Function0) c11081.L$1;
            str2 = (String) c11081.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        Pair pair = (Pair) objWithContext;
        String str3 = (String) pair.component1();
        String str4 = (String) pair.component2();
        this.keepMark = new KeepMark(webTab.getId(), str2);
        Log.i(TAG, "tab " + webTab.getId() + " marked to keep running after the task");
        String id = webTab.getId();
        String str5 = (str4 == null || StringsKt.isBlank(str4)) ? null : str4;
        String strHost = str3 != null ? WebUrlPolicy.INSTANCE.host(str3) : null;
        KeptPage keptPageInvoke = function0.invoke();
        return new KeepOpenResult(true, id, str3, str5, strHost, 2, keptPageInvoke != null ? keptPageInvoke.getHost() : null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$keepOpen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001c\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0003\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$keepOpen$2", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11092(WebTab webTab, Continuation<? super C11092> continuation) {
            super(2, continuation);
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11092(this.$tab, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<String, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
            return ((C11092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return TuplesKt.to(this.$tab.getView().getUrl(), this.$tab.getView().getTitle());
        }
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object siteMode(Continuation<? super String> continuation) {
        WebTab webTabInvoke = this.currentTab.invoke();
        if (webTabInvoke == null) {
            return null;
        }
        if (webTabInvoke.getCrashed()) {
            webTabInvoke = null;
        }
        if (webTabInvoke != null) {
            return webTabInvoke.getDevtools().isMobile(webTabInvoke) ? "mobile" : "desktop";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:63:0x010a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object setSiteMode(boolean z, Continuation<? super SiteModeResult> continuation) throws WebTabCrashed, WebTabHandedOver {
        C11201 c11201;
        WebTab webTabInvoke;
        String strHost;
        WebTab webTab;
        String str;
        String str2;
        WebTab webTab2;
        if (continuation instanceof C11201) {
            c11201 = (C11201) continuation;
            if ((c11201.label & Integer.MIN_VALUE) != 0) {
                c11201.label -= Integer.MIN_VALUE;
            } else {
                c11201 = new C11201(continuation);
            }
        } else {
            c11201 = new C11201(continuation);
        }
        C11201 c11202 = c11201;
        Object objUrl$app_release = c11202.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11202.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objUrl$app_release);
            webTabInvoke = this.currentTab.invoke();
            if (webTabInvoke == null) {
                String strCrashedTab = WebDevtoolsOpsKt.crashedTab(this);
                if (strCrashedTab == null) {
                    return null;
                }
                throw new WebTabCrashed(strCrashedTab);
            }
            if (webTabInvoke.getCrashed()) {
                throw new WebTabCrashed(webTabInvoke.getId());
            }
            WebTabPool webTabPool = this.pool;
            if (webTabPool != null && webTabPool.isLocked(webTabInvoke.getId())) {
                throw new WebTabHandedOver(webTabInvoke.getId());
            }
            c11202.L$0 = webTabInvoke;
            c11202.Z$0 = z;
            c11202.label = 1;
            objUrl$app_release = url$app_release(webTabInvoke, c11202);
            if (objUrl$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                z = c11202.Z$0;
                webTabInvoke = (WebTab) c11202.L$0;
                ResultKt.throwOnFailure(objUrl$app_release);
            } else {
                if (i == 2) {
                    str = (String) c11202.L$1;
                    WebTab webTab3 = (WebTab) c11202.L$0;
                    ResultKt.throwOnFailure(objUrl$app_release);
                    webTab = webTab3;
                    if (!webTab.getCrashed()) {
                        throw new WebTabCrashed(webTab.getId());
                    }
                    if (webTab.getLastLoadFinished()) {
                        c11202.L$0 = webTab;
                        c11202.L$1 = str;
                        c11202.label = 3;
                        if (WebDevtoolsOpsKt.awaitQuiet(this, webTab, 500L, 3000L, c11202) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        webTab2 = webTab;
                    }
                    return new SiteModeResult(str, webTab.getDevtools().isMobile(webTab), webTab.getLastLoadFinished());
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c11202.L$1;
                webTab2 = (WebTab) c11202.L$0;
                ResultKt.throwOnFailure(objUrl$app_release);
            }
            webTab = webTab2;
            str = str2;
            return new SiteModeResult(str, webTab.getDevtools().isMobile(webTab), webTab.getLastLoadFinished());
        }
        String str3 = (String) objUrl$app_release;
        if (str3 != null) {
            if (!StringsKt.startsWith$default(str3, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                str3 = null;
            }
            if (str3 == null || (strHost = WebUrlPolicy.INSTANCE.host(str3)) == null) {
                return null;
            }
            webTabInvoke.getDevtools().setSiteMode(strHost, z);
            c11202.L$0 = webTabInvoke;
            c11202.L$1 = strHost;
            c11202.label = 2;
            if (webTabInvoke.load(str3, 20000L, c11202) == coroutine_suspended) {
                return coroutine_suspended;
            }
            webTab = webTabInvoke;
            str = strHost;
            if (!webTab.getCrashed()) {
                throw new WebTabCrashed(webTab.getId());
            }
            if (webTab.getLastLoadFinished()) {
                c11202.L$0 = webTab;
                c11202.L$1 = str;
                c11202.label = 3;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab, 500L, 3000L, c11202) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                webTab2 = webTab;
                webTab = webTab2;
                str = str2;
            }
            return new SiteModeResult(str, webTab.getDevtools().isMobile(webTab), webTab.getLastLoadFinished());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object captures(String str, String str2, boolean z, Continuation<? super List<CapturedResponse>> continuation) throws Throwable {
        C10931 c10931;
        if (continuation instanceof C10931) {
            c10931 = (C10931) continuation;
            if ((c10931.label & Integer.MIN_VALUE) != 0) {
                c10931.label -= Integer.MIN_VALUE;
            } else {
                c10931 = new C10931(continuation);
            }
        } else {
            c10931 = new C10931(continuation);
        }
        Object objOf = c10931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10931.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOf);
            WebTab webTabNetTab = WebDevtoolsOpsKt.netTab(this);
            if (webTabNetTab == null) {
                return CollectionsKt.emptyList();
            }
            NetworkTracker.Companion companion = NetworkTracker.INSTANCE;
            Function0<Long> function0 = this.clock;
            c10931.L$0 = str;
            c10931.L$1 = str2;
            c10931.Z$0 = z;
            c10931.label = 1;
            objOf = companion.of(webTabNetTab, function0, c10931);
            if (objOf == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c10931.Z$0;
            str2 = (String) c10931.L$1;
            str = (String) c10931.L$0;
            ResultKt.throwOnFailure(objOf);
        }
        NetworkTracker networkTracker = (NetworkTracker) objOf;
        if (networkTracker == null) {
            throw new DevtoolsUnavailable();
        }
        return networkTracker.list(str, str2, z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object capture(String str, Continuation<? super CapturedResponse> continuation) throws Throwable {
        C10921 c10921;
        if (continuation instanceof C10921) {
            c10921 = (C10921) continuation;
            if ((c10921.label & Integer.MIN_VALUE) != 0) {
                c10921.label -= Integer.MIN_VALUE;
            } else {
                c10921 = new C10921(continuation);
            }
        } else {
            c10921 = new C10921(continuation);
        }
        Object objOf = c10921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10921.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) c10921.L$0;
                ResultKt.throwOnFailure(objOf);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objOf);
            }
        }
        ResultKt.throwOnFailure(objOf);
        WebTab webTabNetTab = WebDevtoolsOpsKt.netTab(this);
        if (webTabNetTab == null) {
            return null;
        }
        NetworkTracker.Companion companion = NetworkTracker.INSTANCE;
        Function0<Long> function0 = this.clock;
        c10921.L$0 = str;
        c10921.label = 1;
        objOf = companion.of(webTabNetTab, function0, c10921);
        if (objOf == coroutine_suspended) {
            return coroutine_suspended;
        }
        NetworkTracker networkTracker = (NetworkTracker) objOf;
        if (networkTracker == null) {
            throw new DevtoolsUnavailable();
        }
        c10921.L$0 = null;
        c10921.label = 2;
        objOf = networkTracker.get(str, c10921);
        return objOf == coroutine_suspended ? coroutine_suspended : objOf;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:71|72|125|73|(1:75)(1:76)|77|81|(1:83)|84|(1:86)(1:87)|88|(1:90)(1:91)|(1:93)(1:94)|(1:96)|97|(1:99)(1:100)|(1:102)(1:103)|104|(1:106)|113|(1:115)(5:116|117|(1:119)(1:120)|121|122)) */
    /* JADX WARN: Code duplicated, block: B:100:0x0238  */
    /* JADX WARN: Code duplicated, block: B:102:0x023b  */
    /* JADX WARN: Code duplicated, block: B:103:0x023f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0247  */
    /* JADX WARN: Code duplicated, block: B:115:0x0298 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0299  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:37:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:41:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x013c  */
    /* JADX WARN: Code duplicated, block: B:45:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0168  */
    /* JADX WARN: Code duplicated, block: B:56:0x0172  */
    /* JADX WARN: Code duplicated, block: B:58:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0188  */
    /* JADX WARN: Code duplicated, block: B:62:0x0196  */
    /* JADX WARN: Code duplicated, block: B:65:0x019b  */
    /* JADX WARN: Code duplicated, block: B:66:0x019e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01af  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e7 A[Catch: all -> 0x01f0, TryCatch #0 {all -> 0x01f0, blocks: (B:73:0x01d8, B:75:0x01e7, B:77:0x01eb), top: B:125:0x01d8 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0201  */
    /* JADX WARN: Code duplicated, block: B:86:0x0206  */
    /* JADX WARN: Code duplicated, block: B:87:0x020f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0214  */
    /* JADX WARN: Code duplicated, block: B:91:0x0217  */
    /* JADX WARN: Code duplicated, block: B:93:0x021a  */
    /* JADX WARN: Code duplicated, block: B:94:0x021f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0222  */
    /* JADX WARN: Code duplicated, block: B:99:0x0236  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01f0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01f1, code lost:
    
        r4 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m9749constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x026d -> B:13:0x0051). Please report as a decompilation issue!!! */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object waitFor(com.wangzan101.mika.core.cap.web.WaitKind r21, java.lang.String r22, long r23, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.cap.web.WaitOutcome> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.WebScreen.waitFor(com.wangzan101.mika.core.cap.web.WaitKind, java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object readBlob$app_release(WebTab webTab, String str, long j, Continuation<? super PageScript.Blob> continuation) {
        return script$app_release(webTab).readBlob(str, j, continuation);
    }

    public final Object downloadName$app_release(WebTab webTab, String str, Continuation<? super String> continuation) {
        return script$app_release(webTab).downloadName(str, continuation);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object downloads(Continuation<? super List<DownloadInfo>> continuation) {
        WebDownloads downloads;
        List<DownloadInfo> list;
        WebFiles webFiles = this.files;
        if (webFiles == null || (downloads = webFiles.getDownloads()) == null || (list = downloads.list()) == null) {
            throw new UnsupportedOperationException(DOWNLOADS_UNAVAILABLE);
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0231  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code duplicated, block: B:49:0x0122 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:57:0x013f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Code duplicated, block: B:64:0x015e A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:13:0x0043, B:78:0x01ea, B:16:0x0058, B:74:0x01c4, B:24:0x0093, B:62:0x0158, B:64:0x015e, B:86:0x0209, B:88:0x020d, B:94:0x021e, B:95:0x0223), top: B:109:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01be  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x0209 A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #1 {all -> 0x0098, blocks: (B:13:0x0043, B:78:0x01ea, B:16:0x0058, B:74:0x01c4, B:24:0x0093, B:62:0x0158, B:64:0x015e, B:86:0x0209, B:88:0x020d, B:94:0x021e, B:95:0x0223), top: B:109:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:88:0x020d A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #1 {all -> 0x0098, blocks: (B:13:0x0043, B:78:0x01ea, B:16:0x0058, B:74:0x01c4, B:24:0x0093, B:62:0x0158, B:64:0x015e, B:86:0x0209, B:88:0x020d, B:94:0x021e, B:95:0x0223), top: B:109:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0219  */
    /* JADX WARN: Code duplicated, block: B:94:0x021e A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #1 {all -> 0x0098, blocks: (B:13:0x0043, B:78:0x01ea, B:16:0x0058, B:74:0x01c4, B:24:0x0093, B:62:0x0158, B:64:0x015e, B:86:0x0209, B:88:0x020d, B:94:0x021e, B:95:0x0223), top: B:109:0x002a }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.wangzan101.mika.cap.web.WebFiles$Upload$Ok, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.wangzan101.mika.cap.web.WebFiles$Upload$Ok] */
    /* JADX WARN: Type inference failed for: r4v20, types: [com.wangzan101.mika.cap.web.WebFiles$Upload$Ok] */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v24, types: [com.wangzan101.mika.cap.web.WebFiles$Upload$Ok] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.wangzan101.mika.cap.web.WebFiles$Upload$Ok, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object upload(String str, String str2, List<String> list, Continuation<? super ActionResult> continuation) throws Throwable {
        C11291 c11291;
        WebFiles webFiles;
        ?? r4;
        WebTab tab;
        WebFiles webFiles2;
        List<String> list2;
        Object objResolve;
        Target target;
        WebTab webTab;
        Target target2;
        WebFiles.Upload upload;
        Target target3;
        int i;
        ?? r5;
        Reach reach;
        Reach.Point point;
        MainCoroutineDispatcher main;
        C11302 c11302;
        int i2;
        ?? r8;
        WebFiles webFiles3;
        WebTab webTab2;
        Target target4;
        Reach.Point point2;
        WebFiles webFiles4;
        ?? r16;
        int i3;
        WebTab webTab3;
        ?? r6;
        WebFiles webFiles5;
        ActionResult actionResult;
        Object objWithContext;
        ActionResult actionResult2;
        ?? r7;
        if (continuation instanceof C11291) {
            c11291 = (C11291) continuation;
            r4 = -2147483648;
            if ((c11291.label & Integer.MIN_VALUE) != 0) {
                c11291.label -= Integer.MIN_VALUE;
            } else {
                c11291 = new C11291(continuation);
            }
        } else {
            c11291 = new C11291(continuation);
        }
        C11291 c11292 = c11291;
        Object objWithContext2 = c11292.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c11292.label;
        try {
            switch (i4) {
                case 0:
                    ResultKt.throwOnFailure(objWithContext2);
                    Ready yVar = WebSnapshotOpsKt.ready(this);
                    if (yVar instanceof Ready.Fail) {
                        return ((Ready.Fail) yVar).getResult();
                    }
                    if (!(yVar instanceof Ready.Tab)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    tab = ((Ready.Tab) yVar).getTab();
                    webFiles2 = this.files;
                    if (webFiles2 == null) {
                        return new ActionResult.Failed(UPLOAD_UNAVAILABLE, null, 2, null);
                    }
                    list2 = list;
                    c11292.L$0 = list2;
                    c11292.L$1 = tab;
                    c11292.L$2 = webFiles2;
                    c11292.label = 1;
                    objResolve = WebDevtoolsOpsKt.resolve(this, tab, str, str2, c11292);
                    if (objResolve == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    target = (Target) objResolve;
                    if (target == null) {
                        return STALE;
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    WebScreen$upload$prepared$u$1 webScreen$upload$prepared$u$1 = new WebScreen$upload$prepared$u$1(webFiles2, list2, null);
                    c11292.L$0 = tab;
                    c11292.L$1 = webFiles2;
                    c11292.L$2 = target;
                    c11292.label = 2;
                    objWithContext2 = BuildersKt.withContext(io2, webScreen$upload$prepared$u$1, c11292);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    webTab = tab;
                    webFiles = webFiles2;
                    target2 = target;
                    upload = (WebFiles.Upload) objWithContext2;
                    if (upload instanceof WebFiles.Upload.Refused) {
                        return new ActionResult.Failed(((WebFiles.Upload.Refused) upload).getError(), null, 2, null);
                    }
                    if (!(upload instanceof WebFiles.Upload.Ok)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    r4 = (WebFiles.Upload.Ok) upload;
                    try {
                        c11292.L$0 = webTab;
                        c11292.L$1 = webFiles;
                        c11292.L$2 = target2;
                        c11292.L$3 = r4;
                        c11292.I$0 = 0;
                        c11292.label = 3;
                        objWithContext2 = WebDevtoolsOpsKt.reachable(this, webTab, target2, c11292);
                        if (objWithContext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        target3 = target2;
                        i = 0;
                        r5 = r4;
                        reach = (Reach) objWithContext2;
                        if (reach instanceof Reach.Point) {
                            if (reach instanceof Reach.Blocked) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ActionResult result = ((Reach.Blocked) reach).getResult();
                            webFiles.release(r5.getStaged(), i != 0);
                            return result;
                        }
                        point = (Reach.Point) reach;
                        main = Dispatchers.getMain();
                        c11302 = new C11302(webTab, r5, null);
                        c11292.L$0 = webTab;
                        c11292.L$1 = webFiles;
                        c11292.L$2 = target3;
                        c11292.L$3 = r5;
                        c11292.L$4 = point;
                        c11292.I$0 = i;
                        c11292.label = 4;
                        if (BuildersKt.withContext(main, c11302, c11292) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2 = i;
                        r8 = r5;
                        webFiles3 = webFiles;
                        webTab2 = webTab;
                        target4 = target3;
                        point2 = point;
                        try {
                            String relocatedTo = target4.getRelocatedTo();
                            WebScreen$upload$r$1 webScreen$upload$r$1 = new WebScreen$upload$r$1(this, webTab2, point2, null);
                            c11292.L$0 = webTab2;
                            c11292.L$1 = webFiles3;
                            c11292.L$2 = r8;
                            c11292.L$3 = null;
                            c11292.L$4 = null;
                            c11292.I$0 = i2;
                            c11292.label = 5;
                            webFiles4 = webFiles3;
                            r16 = r8;
                            try {
                                objWithContext2 = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo, null, webScreen$upload$r$1, c11292, 4, null);
                                if (objWithContext2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                i3 = i2;
                                webTab3 = webTab2;
                                r6 = r16;
                                webFiles5 = webFiles4;
                                actionResult = (ActionResult) objWithContext2;
                                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                C11313 c11313 = new C11313(webTab3, null);
                                c11292.L$0 = webFiles5;
                                c11292.L$1 = r6;
                                c11292.L$2 = actionResult;
                                c11292.I$0 = i3;
                                c11292.label = 6;
                                objWithContext = BuildersKt.withContext(main2, c11313, c11292);
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                actionResult2 = actionResult;
                                objWithContext2 = objWithContext;
                                r7 = r6;
                                boolean zBooleanValue = ((Boolean) objWithContext2).booleanValue();
                                ActionResult actionResultUploadResult = WebDevtoolsOpsKt.uploadResult(this, actionResult2, zBooleanValue, r7);
                                webFiles5.release(r7.getStaged(), zBooleanValue);
                                return actionResultUploadResult;
                            } catch (Throwable th) {
                                th = th;
                                i4 = i2;
                                r4 = r16;
                                webFiles = webFiles4;
                                webFiles.release(r4.getStaged(), i4 != 0);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            webFiles4 = webFiles3;
                            r16 = r8;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i4 = 0;
                        webFiles.release(r4.getStaged(), i4 != 0);
                        throw th;
                    }
                    break;
                case 1:
                    webFiles2 = (WebFiles) c11292.L$2;
                    tab = (WebTab) c11292.L$1;
                    List<String> list3 = (List) c11292.L$0;
                    ResultKt.throwOnFailure(objWithContext2);
                    objResolve = objWithContext2;
                    list2 = list3;
                    target = (Target) objResolve;
                    if (target == null) {
                        return STALE;
                    }
                    CoroutineDispatcher io3 = Dispatchers.getIO();
                    WebScreen$upload$prepared$u$1 webScreen$upload$prepared$u$2 = new WebScreen$upload$prepared$u$1(webFiles2, list2, null);
                    c11292.L$0 = tab;
                    c11292.L$1 = webFiles2;
                    c11292.L$2 = target;
                    c11292.label = 2;
                    objWithContext2 = BuildersKt.withContext(io3, webScreen$upload$prepared$u$2, c11292);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    webTab = tab;
                    webFiles = webFiles2;
                    target2 = target;
                    upload = (WebFiles.Upload) objWithContext2;
                    if (upload instanceof WebFiles.Upload.Refused) {
                        return new ActionResult.Failed(((WebFiles.Upload.Refused) upload).getError(), null, 2, null);
                    }
                    if (!(upload instanceof WebFiles.Upload.Ok)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    r4 = (WebFiles.Upload.Ok) upload;
                    c11292.L$0 = webTab;
                    c11292.L$1 = webFiles;
                    c11292.L$2 = target2;
                    c11292.L$3 = r4;
                    c11292.I$0 = 0;
                    c11292.label = 3;
                    objWithContext2 = WebDevtoolsOpsKt.reachable(this, webTab, target2, c11292);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    target3 = target2;
                    i = 0;
                    r5 = r4;
                    reach = (Reach) objWithContext2;
                    if (reach instanceof Reach.Point) {
                        if (reach instanceof Reach.Blocked) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ActionResult result2 = ((Reach.Blocked) reach).getResult();
                        webFiles.release(r5.getStaged(), i != 0);
                        return result2;
                    }
                    point = (Reach.Point) reach;
                    main = Dispatchers.getMain();
                    c11302 = new C11302(webTab, r5, null);
                    c11292.L$0 = webTab;
                    c11292.L$1 = webFiles;
                    c11292.L$2 = target3;
                    c11292.L$3 = r5;
                    c11292.L$4 = point;
                    c11292.I$0 = i;
                    c11292.label = 4;
                    if (BuildersKt.withContext(main, c11302, c11292) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    r8 = r5;
                    webFiles3 = webFiles;
                    webTab2 = webTab;
                    target4 = target3;
                    point2 = point;
                    String relocatedTo2 = target4.getRelocatedTo();
                    WebScreen$upload$r$1 webScreen$upload$r$2 = new WebScreen$upload$r$1(this, webTab2, point2, null);
                    c11292.L$0 = webTab2;
                    c11292.L$1 = webFiles3;
                    c11292.L$2 = r8;
                    c11292.L$3 = null;
                    c11292.L$4 = null;
                    c11292.I$0 = i2;
                    c11292.label = 5;
                    webFiles4 = webFiles3;
                    r16 = r8;
                    objWithContext2 = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo2, null, webScreen$upload$r$2, c11292, 4, null);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    webTab3 = webTab2;
                    r6 = r16;
                    webFiles5 = webFiles4;
                    actionResult = (ActionResult) objWithContext2;
                    MainCoroutineDispatcher main3 = Dispatchers.getMain();
                    C11313 c11314 = new C11313(webTab3, null);
                    c11292.L$0 = webFiles5;
                    c11292.L$1 = r6;
                    c11292.L$2 = actionResult;
                    c11292.I$0 = i3;
                    c11292.label = 6;
                    objWithContext = BuildersKt.withContext(main3, c11314, c11292);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult2 = actionResult;
                    objWithContext2 = objWithContext;
                    r7 = r6;
                    boolean zBooleanValue2 = ((Boolean) objWithContext2).booleanValue();
                    ActionResult actionResultUploadResult2 = WebDevtoolsOpsKt.uploadResult(this, actionResult2, zBooleanValue2, r7);
                    webFiles5.release(r7.getStaged(), zBooleanValue2);
                    return actionResultUploadResult2;
                case 2:
                    target2 = (Target) c11292.L$2;
                    WebFiles webFiles6 = (WebFiles) c11292.L$1;
                    WebTab webTab4 = (WebTab) c11292.L$0;
                    ResultKt.throwOnFailure(objWithContext2);
                    webTab = webTab4;
                    webFiles = webFiles6;
                    upload = (WebFiles.Upload) objWithContext2;
                    if (upload instanceof WebFiles.Upload.Refused) {
                        return new ActionResult.Failed(((WebFiles.Upload.Refused) upload).getError(), null, 2, null);
                    }
                    if (!(upload instanceof WebFiles.Upload.Ok)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    r4 = (WebFiles.Upload.Ok) upload;
                    c11292.L$0 = webTab;
                    c11292.L$1 = webFiles;
                    c11292.L$2 = target2;
                    c11292.L$3 = r4;
                    c11292.I$0 = 0;
                    c11292.label = 3;
                    objWithContext2 = WebDevtoolsOpsKt.reachable(this, webTab, target2, c11292);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    target3 = target2;
                    i = 0;
                    r5 = r4;
                    reach = (Reach) objWithContext2;
                    if (reach instanceof Reach.Point) {
                        if (reach instanceof Reach.Blocked) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ActionResult result3 = ((Reach.Blocked) reach).getResult();
                        webFiles.release(r5.getStaged(), i != 0);
                        return result3;
                    }
                    point = (Reach.Point) reach;
                    main = Dispatchers.getMain();
                    c11302 = new C11302(webTab, r5, null);
                    c11292.L$0 = webTab;
                    c11292.L$1 = webFiles;
                    c11292.L$2 = target3;
                    c11292.L$3 = r5;
                    c11292.L$4 = point;
                    c11292.I$0 = i;
                    c11292.label = 4;
                    if (BuildersKt.withContext(main, c11302, c11292) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    r8 = r5;
                    webFiles3 = webFiles;
                    webTab2 = webTab;
                    target4 = target3;
                    point2 = point;
                    String relocatedTo3 = target4.getRelocatedTo();
                    WebScreen$upload$r$1 webScreen$upload$r$3 = new WebScreen$upload$r$1(this, webTab2, point2, null);
                    c11292.L$0 = webTab2;
                    c11292.L$1 = webFiles3;
                    c11292.L$2 = r8;
                    c11292.L$3 = null;
                    c11292.L$4 = null;
                    c11292.I$0 = i2;
                    c11292.label = 5;
                    webFiles4 = webFiles3;
                    r16 = r8;
                    objWithContext2 = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo3, null, webScreen$upload$r$3, c11292, 4, null);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    webTab3 = webTab2;
                    r6 = r16;
                    webFiles5 = webFiles4;
                    actionResult = (ActionResult) objWithContext2;
                    MainCoroutineDispatcher main4 = Dispatchers.getMain();
                    C11313 c11315 = new C11313(webTab3, null);
                    c11292.L$0 = webFiles5;
                    c11292.L$1 = r6;
                    c11292.L$2 = actionResult;
                    c11292.I$0 = i3;
                    c11292.label = 6;
                    objWithContext = BuildersKt.withContext(main4, c11315, c11292);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult2 = actionResult;
                    objWithContext2 = objWithContext;
                    r7 = r6;
                    boolean zBooleanValue3 = ((Boolean) objWithContext2).booleanValue();
                    ActionResult actionResultUploadResult3 = WebDevtoolsOpsKt.uploadResult(this, actionResult2, zBooleanValue3, r7);
                    webFiles5.release(r7.getStaged(), zBooleanValue3);
                    return actionResultUploadResult3;
                case 3:
                    i = c11292.I$0;
                    WebFiles.Upload.Ok ok = (WebFiles.Upload.Ok) c11292.L$3;
                    target3 = (Target) c11292.L$2;
                    webFiles = (WebFiles) c11292.L$1;
                    webTab = (WebTab) c11292.L$0;
                    ResultKt.throwOnFailure(objWithContext2);
                    r5 = ok;
                    reach = (Reach) objWithContext2;
                    if (reach instanceof Reach.Point) {
                        if (reach instanceof Reach.Blocked) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ActionResult result4 = ((Reach.Blocked) reach).getResult();
                        webFiles.release(r5.getStaged(), i != 0);
                        return result4;
                    }
                    point = (Reach.Point) reach;
                    main = Dispatchers.getMain();
                    c11302 = new C11302(webTab, r5, null);
                    c11292.L$0 = webTab;
                    c11292.L$1 = webFiles;
                    c11292.L$2 = target3;
                    c11292.L$3 = r5;
                    c11292.L$4 = point;
                    c11292.I$0 = i;
                    c11292.label = 4;
                    if (BuildersKt.withContext(main, c11302, c11292) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    r8 = r5;
                    webFiles3 = webFiles;
                    webTab2 = webTab;
                    target4 = target3;
                    point2 = point;
                    String relocatedTo4 = target4.getRelocatedTo();
                    WebScreen$upload$r$1 webScreen$upload$r$4 = new WebScreen$upload$r$1(this, webTab2, point2, null);
                    c11292.L$0 = webTab2;
                    c11292.L$1 = webFiles3;
                    c11292.L$2 = r8;
                    c11292.L$3 = null;
                    c11292.L$4 = null;
                    c11292.I$0 = i2;
                    c11292.label = 5;
                    webFiles4 = webFiles3;
                    r16 = r8;
                    objWithContext2 = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo4, null, webScreen$upload$r$4, c11292, 4, null);
                    if (objWithContext2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i3 = i2;
                    webTab3 = webTab2;
                    r6 = r16;
                    webFiles5 = webFiles4;
                    actionResult = (ActionResult) objWithContext2;
                    MainCoroutineDispatcher main5 = Dispatchers.getMain();
                    C11313 c11316 = new C11313(webTab3, null);
                    c11292.L$0 = webFiles5;
                    c11292.L$1 = r6;
                    c11292.L$2 = actionResult;
                    c11292.I$0 = i3;
                    c11292.label = 6;
                    objWithContext = BuildersKt.withContext(main5, c11316, c11292);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult2 = actionResult;
                    objWithContext2 = objWithContext;
                    r7 = r6;
                    boolean zBooleanValue4 = ((Boolean) objWithContext2).booleanValue();
                    ActionResult actionResultUploadResult4 = WebDevtoolsOpsKt.uploadResult(this, actionResult2, zBooleanValue4, r7);
                    webFiles5.release(r7.getStaged(), zBooleanValue4);
                    return actionResultUploadResult4;
                case 4:
                    i4 = c11292.I$0;
                    point2 = (Reach.Point) c11292.L$4;
                    r4 = (WebFiles.Upload.Ok) c11292.L$3;
                    target4 = (Target) c11292.L$2;
                    WebFiles webFiles7 = (WebFiles) c11292.L$1;
                    WebTab webTab5 = (WebTab) c11292.L$0;
                    try {
                        ResultKt.throwOnFailure(objWithContext2);
                        i2 = i4;
                        r8 = r4;
                        webTab2 = webTab5;
                        webFiles3 = webFiles7;
                        String relocatedTo5 = target4.getRelocatedTo();
                        WebScreen$upload$r$1 webScreen$upload$r$5 = new WebScreen$upload$r$1(this, webTab2, point2, null);
                        c11292.L$0 = webTab2;
                        c11292.L$1 = webFiles3;
                        c11292.L$2 = r8;
                        c11292.L$3 = null;
                        c11292.L$4 = null;
                        c11292.I$0 = i2;
                        c11292.label = 5;
                        webFiles4 = webFiles3;
                        r16 = r8;
                        objWithContext2 = WebTypingOpsKt.verified$default(this, webTab2, relocatedTo5, null, webScreen$upload$r$5, c11292, 4, null);
                        if (objWithContext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i2;
                        webTab3 = webTab2;
                        r6 = r16;
                        webFiles5 = webFiles4;
                        actionResult = (ActionResult) objWithContext2;
                        MainCoroutineDispatcher main6 = Dispatchers.getMain();
                        C11313 c11317 = new C11313(webTab3, null);
                        c11292.L$0 = webFiles5;
                        c11292.L$1 = r6;
                        c11292.L$2 = actionResult;
                        c11292.I$0 = i3;
                        c11292.label = 6;
                        objWithContext = BuildersKt.withContext(main6, c11317, c11292);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        actionResult2 = actionResult;
                        objWithContext2 = objWithContext;
                        r7 = r6;
                        boolean zBooleanValue5 = ((Boolean) objWithContext2).booleanValue();
                        ActionResult actionResultUploadResult5 = WebDevtoolsOpsKt.uploadResult(this, actionResult2, zBooleanValue5, r7);
                        webFiles5.release(r7.getStaged(), zBooleanValue5);
                        return actionResultUploadResult5;
                    } catch (Throwable th4) {
                        th = th4;
                        webFiles = webFiles7;
                        webFiles.release(r4.getStaged(), i4 != 0);
                        throw th;
                    }
                case 5:
                    i3 = c11292.I$0;
                    WebFiles.Upload.Ok ok2 = (WebFiles.Upload.Ok) c11292.L$2;
                    webFiles5 = (WebFiles) c11292.L$1;
                    webTab3 = (WebTab) c11292.L$0;
                    ResultKt.throwOnFailure(objWithContext2);
                    r6 = ok2;
                    actionResult = (ActionResult) objWithContext2;
                    MainCoroutineDispatcher main7 = Dispatchers.getMain();
                    C11313 c11318 = new C11313(webTab3, null);
                    c11292.L$0 = webFiles5;
                    c11292.L$1 = r6;
                    c11292.L$2 = actionResult;
                    c11292.I$0 = i3;
                    c11292.label = 6;
                    objWithContext = BuildersKt.withContext(main7, c11318, c11292);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    actionResult2 = actionResult;
                    objWithContext2 = objWithContext;
                    r7 = r6;
                    boolean zBooleanValue6 = ((Boolean) objWithContext2).booleanValue();
                    ActionResult actionResultUploadResult6 = WebDevtoolsOpsKt.uploadResult(this, actionResult2, zBooleanValue6, r7);
                    webFiles5.release(r7.getStaged(), zBooleanValue6);
                    return actionResultUploadResult6;
                case 6:
                    int i5 = c11292.I$0;
                    actionResult2 = (ActionResult) c11292.L$2;
                    WebFiles.Upload.Ok ok3 = (WebFiles.Upload.Ok) c11292.L$1;
                    webFiles5 = (WebFiles) c11292.L$0;
                    ResultKt.throwOnFailure(objWithContext2);
                    r7 = ok3;
                    boolean zBooleanValue7 = ((Boolean) objWithContext2).booleanValue();
                    ActionResult actionResultUploadResult7 = WebDevtoolsOpsKt.uploadResult(this, actionResult2, zBooleanValue7, r7);
                    webFiles5.release(r7.getStaged(), zBooleanValue7);
                    return actionResultUploadResult7;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$upload$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$upload$2", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebFiles.Upload.Ok $prepared;
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11302(WebTab webTab, WebFiles.Upload.Ok ok, Continuation<? super C11302> continuation) {
            super(2, continuation);
            this.$tab = webTab;
            this.$prepared = ok;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11302(this.$tab, this.$prepared, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$tab.setPendingUpload(this.$prepared.getUris());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$upload$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$upload$3", f = "WebScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11313 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11313(WebTab webTab, Continuation<? super C11313> continuation) {
            super(2, continuation);
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11313(this.$tab, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C11313) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.$tab.getPendingUpload() == null);
            WebTab webTab = this.$tab;
            boolBoxBoolean.booleanValue();
            webTab.setPendingUpload(null);
            return boolBoxBoolean;
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Reach;", "", "Point", "Blocked", "Lcom/wangzan101/mika/cap/web/WebScreen$Reach$Blocked;", "Lcom/wangzan101/mika/cap/web/WebScreen$Reach$Point;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Reach {

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Reach$Point;", "Lcom/wangzan101/mika/cap/web/WebScreen$Reach;", "x", "", "y", "cssX", "cssY", "<init>", "(IIII)V", "getX", "()I", "getY", "getCssX", "getCssY", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Point implements Reach {
            public static final int $stable = 0;
            private final int cssX;
            private final int cssY;
            private final int x;
            private final int y;

            public Point(int i, int i2, int i3, int i4) {
                this.x = i;
                this.y = i2;
                this.cssX = i3;
                this.cssY = i4;
            }

            public final int getCssX() {
                return this.cssX;
            }

            public final int getCssY() {
                return this.cssY;
            }

            public final int getX() {
                return this.x;
            }

            public final int getY() {
                return this.y;
            }
        }

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Reach$Blocked;", "Lcom/wangzan101/mika/cap/web/WebScreen$Reach;", "result", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ActionResult;)V", "getResult", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Blocked implements Reach {
            public static final int $stable = 8;
            private final ActionResult result;

            public Blocked(ActionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final ActionResult getResult() {
                return this.result;
            }
        }
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Focus;", "", "Ok", "Fail", "Lcom/wangzan101/mika/cap/web/WebScreen$Focus$Fail;", "Lcom/wangzan101/mika/cap/web/WebScreen$Focus$Ok;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Focus {

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Focus$Ok;", "Lcom/wangzan101/mika/cap/web/WebScreen$Focus;", "target", "Lcom/wangzan101/mika/cap/web/WebScreen$Target;", "<init>", "(Lcom/wangzan101/mika/cap/web/WebScreen$Target;)V", "getTarget", "()Lcom/wangzan101/mika/cap/web/WebScreen$Target;", "relocatedTo", "", "getRelocatedTo", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Focus {
            public static final int $stable = 8;
            private final Target target;

            public Ok(Target target) {
                this.target = target;
            }

            public final Target getTarget() {
                return this.target;
            }

            public final String getRelocatedTo() {
                Target target = this.target;
                if (target != null) {
                    return target.getRelocatedTo();
                }
                return null;
            }
        }

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Focus$Fail;", "Lcom/wangzan101/mika/cap/web/WebScreen$Focus;", "result", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ActionResult;)V", "getResult", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Fail implements Focus {
            public static final int $stable = 8;
            private final ActionResult result;

            public Fail(ActionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final ActionResult getResult() {
                return this.result;
            }
        }
    }

    public static /* synthetic */ Object settle$app_release$default(WebScreen webScreen, WebTab webTab, NetworkTracker networkTracker, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            networkTracker = null;
        }
        return webScreen.settle$app_release(webTab, networkTracker, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097 A[PHI: r15
  0x0097: PHI (r15v7 java.lang.Object) = (r15v5 java.lang.Object), (r15v1 java.lang.Object) binds: [B:30:0x0094, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object settle$app_release(WebTab webTab, NetworkTracker networkTracker, Continuation<? super Boolean> continuation) throws Throwable {
        WebScreen$settle$1 webScreen$settle$1;
        if (continuation instanceof WebScreen$settle$1) {
            webScreen$settle$1 = (WebScreen$settle$1) continuation;
            if ((webScreen$settle$1.label & Integer.MIN_VALUE) != 0) {
                webScreen$settle$1.label -= Integer.MIN_VALUE;
            } else {
                webScreen$settle$1 = new WebScreen$settle$1(this, continuation);
            }
        } else {
            webScreen$settle$1 = new WebScreen$settle$1(this, continuation);
        }
        WebScreen$settle$1 webScreen$settle$2 = webScreen$settle$1;
        Object objOf = webScreen$settle$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = webScreen$settle$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOf);
            if (networkTracker == null) {
                NetworkTracker.Companion companion = NetworkTracker.INSTANCE;
                Function0<Long> function0 = this.clock;
                webScreen$settle$2.L$0 = webTab;
                webScreen$settle$2.label = 1;
                objOf = companion.of(webTab, function0, webScreen$settle$2);
                if (objOf == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (networkTracker == null) {
                webScreen$settle$2.L$0 = null;
                webScreen$settle$2.label = 2;
                if (WebDevtoolsOpsKt.awaitQuiet(this, webTab, 500L, 3000L, webScreen$settle$2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
            SettlePolicy settlePolicy = SettlePolicy.INSTANCE;
            Function0<Long> function1 = this.clock;
            WebScreen$settle$2 webScreen$settle$3 = new WebScreen$settle$2(this, webTab, null);
            WebScreen$settle$3 webScreen$settle$4 = new WebScreen$settle$3(networkTracker);
            webScreen$settle$2.L$0 = null;
            webScreen$settle$2.label = 3;
            objOf = settlePolicy.settle(function1, webScreen$settle$3, webScreen$settle$4, 3000L, 5000L, 100L, webScreen$settle$2);
            if (objOf == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objOf;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(objOf);
                return null;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOf);
            return objOf;
        }
        webTab = (WebTab) webScreen$settle$2.L$0;
        ResultKt.throwOnFailure(objOf);
        networkTracker = (NetworkTracker) objOf;
        if (networkTracker == null) {
            webScreen$settle$2.L$0 = null;
            webScreen$settle$2.label = 2;
            if (WebDevtoolsOpsKt.awaitQuiet(this, webTab, 500L, 3000L, webScreen$settle$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
        SettlePolicy settlePolicy2 = SettlePolicy.INSTANCE;
        Function0<Long> function2 = this.clock;
        WebScreen$settle$2 webScreen$settle$5 = new WebScreen$settle$2(this, webTab, null);
        WebScreen$settle$3 webScreen$settle$6 = new WebScreen$settle$3(networkTracker);
        webScreen$settle$2.L$0 = null;
        webScreen$settle$2.label = 3;
        objOf = settlePolicy2.settle(function2, webScreen$settle$5, webScreen$settle$6, 3000L, 5000L, 100L, webScreen$settle$2);
        if (objOf == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object cssScale$app_release(InputTrack inputTrack, WebTab webTab, Continuation<? super Double> continuation) {
        WebScreen$cssScale$1 webScreen$cssScale$1;
        InputTrack inputTrack2;
        CdpGeometry cdpGeometry;
        int i;
        if (continuation instanceof WebScreen$cssScale$1) {
            webScreen$cssScale$1 = (WebScreen$cssScale$1) continuation;
            if ((webScreen$cssScale$1.label & Integer.MIN_VALUE) != 0) {
                webScreen$cssScale$1.label -= Integer.MIN_VALUE;
            } else {
                webScreen$cssScale$1 = new WebScreen$cssScale$1(this, continuation);
            }
        } else {
            webScreen$cssScale$1 = new WebScreen$cssScale$1(this, continuation);
        }
        Object objViewportCssWidth = webScreen$cssScale$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = webScreen$cssScale$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                CdpGeometry cdpGeometry2 = (CdpGeometry) webScreen$cssScale$1.L$1;
                InputTrack inputTrack3 = (InputTrack) webScreen$cssScale$1.L$0;
                ResultKt.throwOnFailure(objViewportCssWidth);
                cdpGeometry = cdpGeometry2;
                inputTrack2 = inputTrack3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = webScreen$cssScale$1.I$0;
                cdpGeometry = (CdpGeometry) webScreen$cssScale$1.L$0;
                ResultKt.throwOnFailure(objViewportCssWidth);
            }
            return Boxing.boxDouble(cdpGeometry.scale(i, ((Number) objViewportCssWidth).doubleValue()));
        }
        ResultKt.throwOnFailure(objViewportCssWidth);
        CdpGeometry cdpGeometry3 = CdpGeometry.INSTANCE;
        webScreen$cssScale$1.L$0 = inputTrack;
        webScreen$cssScale$1.L$1 = cdpGeometry3;
        webScreen$cssScale$1.label = 1;
        Object objViewSize = WebDevtoolsOpsKt.viewSize(this, webTab, webScreen$cssScale$1);
        if (objViewSize == coroutine_suspended) {
            return coroutine_suspended;
        }
        objViewportCssWidth = objViewSize;
        inputTrack2 = inputTrack;
        cdpGeometry = cdpGeometry3;
        int iIntValue = ((Number) ((Pair) objViewportCssWidth).getFirst()).intValue();
        webScreen$cssScale$1.L$0 = cdpGeometry;
        webScreen$cssScale$1.L$1 = null;
        webScreen$cssScale$1.I$0 = iIntValue;
        webScreen$cssScale$1.label = 2;
        objViewportCssWidth = CdpInputKt.viewportCssWidth(inputTrack2, webScreen$cssScale$1);
        if (objViewportCssWidth == coroutine_suspended) {
            return coroutine_suspended;
        }
        i = iIntValue;
        return Boxing.boxDouble(cdpGeometry.scale(i, ((Number) objViewportCssWidth).doubleValue()));
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Spot;", "", "At", "Fail", "Lcom/wangzan101/mika/cap/web/WebScreen$Spot$At;", "Lcom/wangzan101/mika/cap/web/WebScreen$Spot$Fail;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Spot {

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Spot$At;", "Lcom/wangzan101/mika/cap/web/WebScreen$Spot;", "x", "", "y", "relocatedTo", "", "<init>", "(DDLjava/lang/String;)V", "getX", "()D", "getY", "getRelocatedTo", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class At implements Spot {
            public static final int $stable = 0;
            private final String relocatedTo;
            private final double x;
            private final double y;

            public At(double d, double d2, String str) {
                this.x = d;
                this.y = d2;
                this.relocatedTo = str;
            }

            public final String getRelocatedTo() {
                return this.relocatedTo;
            }

            public final double getX() {
                return this.x;
            }

            public final double getY() {
                return this.y;
            }
        }

        /* JADX INFO: compiled from: WebScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Spot$Fail;", "Lcom/wangzan101/mika/cap/web/WebScreen$Spot;", "result", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ActionResult;)V", "getResult", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Fail implements Spot {
            public static final int $stable = 8;
            private final ActionResult result;

            public Fail(ActionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final ActionResult getResult() {
                return this.result;
            }
        }
    }

    public final Object url$app_release(WebTab webTab, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new WebScreen$url$2(webTab, null), continuation);
    }

    public final Object title$app_release(WebTab webTab, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new WebScreen$title$2(webTab, null), continuation);
    }

    public final synchronized int nextId$app_release() {
        int i;
        i = this.counter + 1;
        this.counter = i;
        return i;
    }

    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010W\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010M\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0018R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0P¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020TX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebScreen$Companion;", "", "<init>", "()V", "TAG", "", "INPUT_TIMEOUT_MS", "", "MAX_LISTED_OPTIONS", "", "SELECT_ALL", "Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;", "getSELECT_ALL", "()Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;", "BACKSPACE", "getBACKSPACE", "NOT_A_SELECT", "SELECT_DISABLED", "OPTION_DISABLED", "NO_SUCH_OPTION", "SELECT_NOT_APPLIED", "UNCERTAIN", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "getUNCERTAIN", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "KEEP_SNAPSHOTS", "QUIET_MS", "CAP_MS", "SETTLE_CAP_MS", "WAIT_POLL_MS", "CONTENT_POLL_MS", "CONTENT_STABLE_POLLS", "CONTENT_EMPTY_POLLS", "CONTENT_CAP_MS", "CONTENT_AFTER_SCROLL_CAP_MS", "BACKGROUND_READS", "backgroundReads", "Lkotlinx/coroutines/sync/Semaphore;", "getBackgroundReads", "()Lkotlinx/coroutines/sync/Semaphore;", "BACKGROUND_CRASHED", "BACKGROUND_DOWNLOAD", "BACKGROUND_DIALOG", "WAIT_TEXT_CHARS", "DOWNLOAD_NAMING_CAP_MS", "POLL_MS", "FOCUS_QUIET_MS", "FOCUS_CAP_MS", "READBACK_QUIET_MS", "READBACK_CAP_MS", "SCROLL_SWIPE_MS", "IDLE_SWIPE_MS", "SCROLL_QUIET_MS", "SCROLL_CAP_MS", "MIN_SCROLL_PX", "TYPE_ATTEMPTS", "FOCUS_TAPS", "NO_TAB", "TAB_CRASHED", "NO_HISTORY", "KEY_NOT_ALLOWED", "NO_FOCUS", "NOT_EDITABLE", "FOCUS_MOVED", "HANDED_OVER", "UPLOAD_UNAVAILABLE", "UPLOAD_NOT_OPENED", "DOWNLOADS_UNAVAILABLE", "OBSCURED", "OFFSCREEN", "NO_POOL", "UNZOOM_STEPS", "UNZOOM_SETTLE_MS", "PINCH_PROBE", "NAVIGATE_TIMEOUT_MS", "CLEARTEXT", "DEVTOOLS_REF", "STALE", "getSTALE", "ALLOWED_KEYS", "", "getALLOWED_KEYS", "()Ljava/util/Set;", "BLANK", "Lkotlin/text/Regex;", "getBLANK$app_release", "()Lkotlin/text/Regex;", "collapse", "s", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KeyCombo getSELECT_ALL() {
            return WebScreen.SELECT_ALL;
        }

        public final KeyCombo getBACKSPACE() {
            return WebScreen.BACKSPACE;
        }

        public final ActionResult.Failed getUNCERTAIN() {
            return WebScreen.UNCERTAIN;
        }

        public final Semaphore getBackgroundReads() {
            return WebScreen.backgroundReads;
        }

        public final ActionResult.Failed getSTALE() {
            return WebScreen.STALE;
        }

        public final Set<Integer> getALLOWED_KEYS() {
            return WebScreen.ALLOWED_KEYS;
        }

        public final Regex getBLANK$app_release() {
            return WebScreen.BLANK;
        }

        public final String collapse(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return StringsKt.trim((CharSequence) getBLANK$app_release().replace(s, StringUtils.SPACE)).toString();
        }
    }

    static {
        KeyCombo combo = CdpKeys.INSTANCE.parseCombo("Control+A");
        Intrinsics.checkNotNull(combo);
        SELECT_ALL = combo;
        KeyCombo combo2 = CdpKeys.INSTANCE.parseCombo("Backspace");
        Intrinsics.checkNotNull(combo2);
        BACKSPACE = combo2;
        UNCERTAIN = new ActionResult.Failed("input_uncertain", null, 2, null);
        backgroundReads = SemaphoreKt.Semaphore$default(3, 0, 2, null);
        STALE = new ActionResult.Failed("ref_expired", null, 2, null);
        ALLOWED_KEYS = SetsKt.setOf((Object[]) new Integer[]{66, 160, 67, 112, 61, 19, 20, 21, 22, 92, 93});
        BLANK = new Regex("[\\s\\u200B\\u200C\\u200D\\uFEFF]+");
    }
}
