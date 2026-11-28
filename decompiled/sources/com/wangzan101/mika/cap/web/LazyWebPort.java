package com.wangzan101.mika.cap.web;

import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.cap.web.CapturedResponse;
import com.wangzan101.mika.core.cap.web.DownloadInfo;
import com.wangzan101.mika.core.cap.web.EvalJs;
import com.wangzan101.mika.core.cap.web.KeepOpenResult;
import com.wangzan101.mika.core.cap.web.NavResult;
import com.wangzan101.mika.core.cap.web.PageRead;
import com.wangzan101.mika.core.cap.web.PageText;
import com.wangzan101.mika.core.cap.web.ScriptBridge;
import com.wangzan101.mika.core.cap.web.ScriptRun;
import com.wangzan101.mika.core.cap.web.SiteModeResult;
import com.wangzan101.mika.core.cap.web.TabInfo;
import com.wangzan101.mika.core.cap.web.WaitKind;
import com.wangzan101.mika.core.cap.web.WaitOutcome;
import com.wangzan101.mika.core.cap.web.WebPoint;
import com.wangzan101.mika.core.cap.web.WebPort;
import com.wangzan101.mika.core.cap.web.WebTabCrashed;
import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.AfterTaskMarks;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.KeyCombo;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.screen.uistate.SystemCommandResult;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.uistate.WheelOutcome;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SkinSpec;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonObject;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: LazyWebPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 Ñ\u00012\u00020\u0001:\u0002Ñ\u0001B%\u0012\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0017J\u000e\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u001e\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u001f\u001a\u00020 H\u0096@¢\u0006\u0002\u0010\u0011J\u000e\u0010!\u001a\u00020 H\u0096@¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010#H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0096@¢\u0006\u0002\u0010\u0011J\u001e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0002\u00100J\u001e\u00101\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010+J\u001e\u00102\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0002\u00100J*\u00103\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010*\u001a\u0004\u0018\u00010\u00152\u0006\u00104\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u00105J\"\u00106\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010*\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010+J&\u00107\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00104\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u00108J\u001e\u00109\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0096@¢\u0006\u0002\u00100J*\u0010:\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010*\u001a\u0004\u0018\u00010\u00152\u0006\u0010;\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010<J6\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020.2\u0006\u0010?\u001a\u00020.2\u0006\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020.2\u0006\u0010B\u001a\u00020CH\u0096@¢\u0006\u0002\u0010DJ\u0016\u0010E\u001a\u00020\r2\u0006\u0010F\u001a\u00020GH\u0096@¢\u0006\u0002\u0010HJ6\u0010I\u001a\u00020(2\u001e\u0010J\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0K0%0%2\u0006\u0010B\u001a\u00020CH\u0096@¢\u0006\u0002\u0010LJ\u000e\u0010M\u001a\u00020(H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010N\u001a\u00020(2\u0006\u0010O\u001a\u00020.H\u0096@¢\u0006\u0002\u0010PJ\u001e\u0010Q\u001a\u00020(2\u0006\u0010R\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0017J&\u0010T\u001a\u00020(2\u0006\u0010R\u001a\u00020\u00152\u0006\u0010U\u001a\u00020.2\u0006\u0010S\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010VJ(\u0010W\u001a\u00020X2\u0006\u0010R\u001a\u00020\u00152\b\u0010U\u001a\u0004\u0018\u00010.2\u0006\u0010Y\u001a\u00020CH\u0096@¢\u0006\u0002\u0010ZJ,\u0010[\u001a\u00020(2\b\u0010\\\u001a\u0004\u0018\u00010\u00152\b\u0010]\u001a\u0004\u0018\u00010\u00152\b\u0010R\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u00105J\u001e\u0010^\u001a\u00020(2\u0006\u0010R\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010+J(\u0010a\u001a\u00020(2\u0006\u0010R\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u00152\b\u00104\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u00105J\u0016\u0010c\u001a\u00020d2\u0006\u0010\\\u001a\u00020eH\u0096@¢\u0006\u0002\u0010fJ\u001c\u0010g\u001a\u00020d2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020i0%H\u0096@¢\u0006\u0002\u0010jJ&\u0010k\u001a\u00020l2\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00152\u0006\u0010m\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u00105J\u0016\u0010n\u001a\u00020\r2\u0006\u0010Y\u001a\u00020CH\u0096@¢\u0006\u0002\u0010oJ\u0016\u0010p\u001a\u00020\r2\u0006\u0010Y\u001a\u00020CH\u0096@¢\u0006\u0002\u0010oJ(\u0010q\u001a\u00020\r2\u0006\u0010r\u001a\u00020\u00152\b\u0010m\u001a\u0004\u0018\u00010\u00152\u0006\u0010Y\u001a\u00020CH\u0096@¢\u0006\u0002\u0010sJ*\u0010t\u001a\u0004\u0018\u00010u2\u0006\u0010v\u001a\u00020\u00152\b\u0010R\u001a\u0004\u0018\u00010\u00152\u0006\u0010Y\u001a\u00020CH\u0096@¢\u0006\u0002\u0010sJ6\u0010w\u001a\b\u0012\u0004\u0012\u00020u0%2\u0006\u0010v\u001a\u00020\u00152\b\u0010R\u001a\u0004\u0018\u00010\u00152\u0006\u0010B\u001a\u00020C2\u0006\u0010x\u001a\u00020.H\u0096@¢\u0006\u0002\u0010yJ\u0018\u0010z\u001a\u0004\u0018\u00010{2\u0006\u0010|\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010}J \u0010~\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150K0%H\u0096@¢\u0006\u0002\u0010\u0011J!\u0010\u007f\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150%0\u0080\u0001H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010%H\u0096@¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0096@¢\u0006\u0002\u0010\u0011J\u000f\u0010\u0089\u0001\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0011J\u0012\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0096@¢\u0006\u0002\u0010\u0011J,\u0010\u008c\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u008e\u0001\u001a\u00020.2\u0007\u0010\u008f\u0001\u001a\u00020.2\u0007\u0010\u0090\u0001\u001a\u00020\rH\u0096@¢\u0006\u0003\u0010\u0091\u0001J\u001b\u0010\u0092\u0001\u001a\u00030\u008d\u00012\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H\u0096@¢\u0006\u0003\u0010\u0095\u0001J.\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0098\u0001\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020C2\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u0001H\u0096@¢\u0006\u0003\u0010\u009b\u0001J\u0016\u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010%H\u0096@¢\u0006\u0002\u0010\u0011J\u001b\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010}J\u0018\u0010 \u0001\u001a\u00020\r2\u0007\u0010\u009f\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010}J\u0016\u0010¡\u0001\u001a\t\u0012\u0005\u0012\u00030¢\u00010%H\u0096@¢\u0006\u0002\u0010\u0011J.\u0010£\u0001\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00152\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00150%H\u0096@¢\u0006\u0003\u0010¤\u0001J\u000f\u0010¥\u0001\u001a\u00020(H\u0096@¢\u0006\u0002\u0010\u0011J\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010§\u00012\u0007\u0010¨\u0001\u001a\u00020\rH\u0096@¢\u0006\u0003\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010\u0011J%\u0010«\u0001\u001a\u0005\u0018\u00010¬\u00012\u0007\u0010\u00ad\u0001\u001a\u00020\r2\u0007\u0010®\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010¯\u0001J,\u0010°\u0001\u001a\u00030±\u00012\u0007\u0010²\u0001\u001a\u00020\u00152\u0006\u0010Y\u001a\u00020C2\b\u0010³\u0001\u001a\u00030´\u0001H\u0096@¢\u0006\u0003\u0010µ\u0001J\u001a\u0010¶\u0001\u001a\u00020(2\b\u0010·\u0001\u001a\u00030¸\u0001H\u0096@¢\u0006\u0003\u0010¹\u0001J-\u0010º\u0001\u001a\u00020(2\b\u0010»\u0001\u001a\u00030¸\u00012\b\u0010¼\u0001\u001a\u00030¸\u00012\u0007\u0010½\u0001\u001a\u00020.H\u0096@¢\u0006\u0003\u0010¾\u0001J(\u0010¿\u0001\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00152\u0007\u0010À\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u00105J\u001a\u0010Á\u0001\u001a\u00020(2\b\u0010Â\u0001\u001a\u00030Ã\u0001H\u0096@¢\u0006\u0003\u0010Ä\u0001J#\u0010Å\u0001\u001a\u00020(2\u0007\u0010Æ\u0001\u001a\u00020\r2\b\u00104\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0003\u0010¯\u0001J5\u0010Ç\u0001\u001a\t\u0012\u0005\u0012\u00030È\u00010%2\t\u0010É\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010Ê\u0001\u001a\u0004\u0018\u00010\u00152\u0007\u0010Ë\u0001\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010<J\u001b\u0010Ì\u0001\u001a\u0005\u0018\u00010È\u00012\u0007\u0010Í\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010}J+\u0010q\u001a\u00030Î\u00012\u0007\u0010v\u001a\u00030Ï\u00012\b\u0010m\u001a\u0004\u0018\u00010\u00152\u0006\u0010Y\u001a\u00020CH\u0096@¢\u0006\u0003\u0010Ð\u0001R&\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010_\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010\u000fR\u001a\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006Ò\u0001"}, d2 = {"Lcom/wangzan101/mika/cap/web/LazyWebPort;", "Lcom/wangzan101/mika/core/cap/web/WebPort;", "create", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "port", "created", "", "getCreated", "()Z", "built", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigate", "Lcom/wangzan101/mika/core/cap/web/NavResult;", ImagesContract.URL, "", "newTab", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appAccess", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "getAppAccess", "()Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "checkAppAccess", "", "prepare", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "peek", "screenshotPng", "", "readVisibleText", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "tapRef", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "packageName", "cold", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "timeoutMs", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "action", "uri", "shareText", "canShareAudio", "getCanShareAudio", "shareAudio", "path", "systemAction", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "(Lcom/wangzan101/mika/core/screen/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWheel", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "value", "waitStable", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "waitFor", "condition", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listApps", "otherProfiles", "", "appCopies", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "afterTask", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "isProtected", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "readPage", "Lcom/wangzan101/mika/core/cap/web/PageText;", "maxChars", "offset", "scrollLazy", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "req", "Lcom/wangzan101/mika/core/cap/web/PageRead;", "(Lcom/wangzan101/mika/core/cap/web/PageRead;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluate", "Lcom/wangzan101/mika/core/cap/web/EvalJs;", "script", "args", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;JLkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tabs", "Lcom/wangzan101/mika/core/cap/web/TabInfo;", "switchTab", "tabId", "closeTab", "downloads", "Lcom/wangzan101/mika/core/cap/web/DownloadInfo;", "upload", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "historyBack", "setSiteMode", "Lcom/wangzan101/mika/core/cap/web/SiteModeResult;", "mobile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "siteMode", "keepOpen", "Lcom/wangzan101/mika/core/cap/web/KeepOpenResult;", "keep", HelperHandoff.KEY_REASON, "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runScript", "Lcom/wangzan101/mika/core/cap/web/ScriptRun;", "code", "bridge", "Lcom/wangzan101/mika/core/cap/web/ScriptBridge;", "(Ljava/lang/String;JLcom/wangzan101/mika/core/cap/web/ScriptBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hover", MainScreenWatch.KEY_AT, "Lcom/wangzan101/mika/core/cap/web/WebPoint;", "(Lcom/wangzan101/mika/core/cap/web/WebPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", MainScreenWatch.KEY_FROM, "to", "steps", "(Lcom/wangzan101/mika/core/cap/web/WebPoint;Lcom/wangzan101/mika/core/cap/web/WebPoint;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectOption", "option", "pressCombo", "combo", "Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;", "(Lcom/wangzan101/mika/core/screen/uistate/KeyCombo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerDialog", "accept", "captures", "Lcom/wangzan101/mika/core/cap/web/CapturedResponse;", "urlContains", "method", "sinceLastAction", "capture", "id", "Lcom/wangzan101/mika/core/cap/web/WaitOutcome;", "Lcom/wangzan101/mika/core/cap/web/WaitKind;", "(Lcom/wangzan101/mika/core/cap/web/WaitKind;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyWebPort implements WebPort {

    @Deprecated
    public static final String NO_TAB_CODE = "no_tab_open";

    @Deprecated
    public static final String UNAVAILABLE = "browser";
    private final Function1<Continuation<? super WebPort>, Object> create;
    private final Mutex lock;
    private volatile WebPort port;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final ActionResult.Failed NO_TAB = new ActionResult.Failed("no_tab_open", null, 2, null);
    private static final ScreenSnapshot EMPTY = new ScreenSnapshot("w-none-empty", null, CollectionsKt.emptyList(), 0, 0, false, false, false, null, null, null, null, null, 8032, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$answerDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {146}, m = "answerDialog", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.answerDialog(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$appCopies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {119}, m = "appCopies", n = {}, s = {})
    static final class C10011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10011(Continuation<? super C10011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.appCopies(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$awaitAppFree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {94}, m = "awaitAppFree", n = {}, s = {})
    static final class C10021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10021(Continuation<? super C10021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.awaitAppFree(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$awaitChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "awaitChange", n = {}, s = {})
    static final class C10031 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10031(Continuation<? super C10031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.awaitChange(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$back$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {88}, m = "back", n = {}, s = {})
    static final class C10041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10041(Continuation<? super C10041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.back(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$built$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0, 1}, l = {166, 48}, m = "built", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C10051 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10051(Continuation<? super C10051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.built(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$bulkCalendarInsert$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {105}, m = "bulkCalendarInsert", n = {}, s = {})
    static final class C10061 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10061(Continuation<? super C10061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.bulkCalendarInsert(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$captures$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {TarConstants.CHKSUM_OFFSET}, m = "captures", n = {}, s = {})
    static final class C10071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10071(Continuation<? super C10071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.captures(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$clearAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM}, m = "clearAt", n = {}, s = {})
    static final class C10081 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10081(Continuation<? super C10081> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.clearAt(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$clearText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {80}, m = "clearText", n = {}, s = {})
    static final class C10091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10091(Continuation<? super C10091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.clearText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$closeTab$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {133}, m = "closeTab", n = {}, s = {})
    static final class C10101 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10101(Continuation<? super C10101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.closeTab(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$doubleTapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {77}, m = "doubleTapRef", n = {}, s = {})
    static final class C10111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10111(Continuation<? super C10111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.doubleTapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$doubleTapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {78}, m = "doubleTapXY", n = {}, s = {})
    static final class C10121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10121(Continuation<? super C10121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.doubleTapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$downloads$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {134}, m = "downloads", n = {}, s = {})
    static final class C10131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10131(Continuation<? super C10131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.downloads(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$drag$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {143}, m = "drag", n = {}, s = {})
    static final class C10141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10141(Continuation<? super C10141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.drag(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$evaluate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {130}, m = "evaluate", n = {}, s = {})
    static final class C10151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10151(Continuation<? super C10151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.evaluate(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$gesture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {87}, m = "gesture", n = {}, s = {})
    static final class C10161 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10161(Continuation<? super C10161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.gesture(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$historyBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {136}, m = "historyBack", n = {}, s = {})
    static final class C10171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10171(Continuation<? super C10171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.historyBack(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$hover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {142}, m = "hover", n = {}, s = {})
    static final class C10181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10181(Continuation<? super C10181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.hover(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$idleScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "idleScroll", n = {}, s = {})
    static final class C10191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10191(Continuation<? super C10191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.idleScroll(0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$isProtected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {122}, m = "isProtected", n = {}, s = {})
    static final class C10201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10201(Continuation<? super C10201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.isProtected(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$listApps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {117}, m = "listApps", n = {}, s = {})
    static final class C10211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10211(Continuation<? super C10211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.listApps(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$navigate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0, 0}, l = {CapsuleController.PILL_DP, CapsuleController.PILL_DP}, m = "navigate", n = {ImagesContract.URL, "newTab"}, s = {"L$0", "Z$0"})
    static final class C10221 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C10221(Continuation<? super C10221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.navigate(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$openApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {90}, m = "openApp", n = {}, s = {})
    static final class C10231 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10231(Continuation<? super C10231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.openApp(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$openAppCopy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {SkinSpec.MAX_SCRIM}, m = "openAppCopy", n = {}, s = {})
    static final class C10241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10241(Continuation<? super C10241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.openAppCopy(null, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$openLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "openLink", n = {}, s = {})
    static final class C10251 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10251(Continuation<? super C10251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.openLink(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$otherProfiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {118}, m = "otherProfiles", n = {}, s = {})
    static final class C10261 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10261(Continuation<? super C10261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.otherProfiles(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {72}, m = "peek", n = {}, s = {})
    static final class C10271 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10271(Continuation<? super C10271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {63}, m = "prepare", n = {}, s = {})
    static final class C10281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10281(Continuation<? super C10281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.prepare(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$pressCombo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {145}, m = "pressCombo", n = {}, s = {})
    static final class C10291 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10291(Continuation<? super C10291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.pressCombo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$pressKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {89}, m = "pressKey", n = {}, s = {})
    static final class C10301 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10301(Continuation<? super C10301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.pressKey(0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0}, l = {128, 128, 128}, m = "read", n = {"req"}, s = {"L$0"})
    static final class C10311 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10311(Continuation<? super C10311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.read(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$readPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {125}, m = "readPage", n = {}, s = {})
    static final class C10321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10321(Continuation<? super C10321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.readPage(0, 0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$runScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {141}, m = "runScript", n = {}, s = {})
    static final class C10331 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10331(Continuation<? super C10331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.runScript(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$scroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {83}, m = "scroll", n = {}, s = {})
    static final class C10341 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10341(Continuation<? super C10341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.scroll(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$selectOption$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {144}, m = "selectOption", n = {}, s = {})
    static final class C10351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10351(Continuation<? super C10351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.selectOption(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$setWheel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {107}, m = "setWheel", n = {}, s = {})
    static final class C10361 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10361(Continuation<? super C10361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.setWheel(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$shareAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "shareAudio", n = {}, s = {})
    static final class C10371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10371(Continuation<? super C10371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.shareAudio(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$shareText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {98}, m = "shareText", n = {}, s = {})
    static final class C10381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10381(Continuation<? super C10381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.shareText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {71}, m = "snapshot", n = {}, s = {})
    static final class C10391 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10391(Continuation<? super C10391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.snapshot(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {84}, m = "swipe", n = {}, s = {})
    static final class C10401 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10401(Continuation<? super C10401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.swipe(0, 0, 0, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$systemAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {103}, m = "systemAction", n = {}, s = {})
    static final class C10411 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10411(Continuation<? super C10411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.systemAction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$tabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {TarConstants.PREFIXLEN_XSTAR}, m = "tabs", n = {}, s = {})
    static final class C10421 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10421(Continuation<? super C10421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.tabs(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$tapRef$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {75}, m = "tapRef", n = {}, s = {})
    static final class C10431 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10431(Continuation<? super C10431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.tapRef(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$tapXY$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {76}, m = "tapXY", n = {}, s = {})
    static final class C10441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10441(Continuation<? super C10441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.tapXY(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$typeAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {81}, m = "typeAt", n = {}, s = {})
    static final class C10451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10451(Continuation<? super C10451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.typeAt(0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$typeText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {79}, m = "typeText", n = {}, s = {})
    static final class C10461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10461(Continuation<? super C10461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.typeText(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$upload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {135}, m = "upload", n = {}, s = {})
    static final class C10471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10471(Continuation<? super C10471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.upload(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$waitFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {111}, m = "waitFor", n = {}, s = {})
    static final class C10481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10481(Continuation<? super C10481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.waitFor((String) null, (String) null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$waitFor$2, reason: invalid class name */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {0}, l = {151}, m = "waitFor", n = {"kind"}, s = {"L$0"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.waitFor((WaitKind) null, (String) null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$waitStable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "waitStable", n = {}, s = {})
    static final class C10491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10491(Continuation<? super C10491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.waitStable(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.LazyWebPort$watchEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.LazyWebPort", f = "LazyWebPort.kt", i = {}, l = {115}, m = "watchEvents", n = {}, s = {})
    static final class C10501 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10501(Continuation<? super C10501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyWebPort.this.watchEvents(null, null, 0L, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazyWebPort(Function1<? super Continuation<? super WebPort>, ? extends Object> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.create = create;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareImage() {
        return WebPort.DefaultImpls.getCanShareImage(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return WebPort.DefaultImpls.shareImage(this, str, str2, str3, continuation);
    }

    public final boolean getCreated() {
        return this.port != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.wangzan101.mika.cap.web.LazyWebPort$built$1, java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v9 */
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
    public final Object built(Continuation<? super WebPort> continuation) throws Throwable {
        ?? c10051;
        ?? r8;
        WebPort webPort;
        ?? r0;
        ?? r9;
        if (continuation instanceof C10051) {
            C10051 c10052 = (C10051) continuation;
            if ((c10052.label & Integer.MIN_VALUE) != 0) {
                c10052.label -= Integer.MIN_VALUE;
                c10051 = c10052;
            } else {
                c10051 = new C10051(continuation);
            }
        } else {
            c10051 = new C10051(continuation);
        }
        Object obj = c10051.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10051.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ?? r10 = this.lock;
                    c10051.L$0 = r10;
                    c10051.label = 1;
                    Object objLock = r10.lock(null, c10051);
                    r8 = r10;
                    if (objLock == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Mutex mutex = (Mutex) c10051.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r0 = mutex;
                            this.port = (WebPort) obj;
                            webPort = (WebPort) obj;
                            r9 = r0;
                            r9.unlock(null);
                            return webPort;
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            WebTabCrashed webTabCrashed = new WebTabCrashed(UNAVAILABLE);
                            webTabCrashed.initCause(e);
                            throw webTabCrashed;
                        }
                    }
                    Mutex mutex2 = (Mutex) c10051.L$0;
                    ResultKt.throwOnFailure(obj);
                    r8 = mutex2;
                }
                webPort = this.port;
                r9 = r8;
                if (webPort == null) {
                    try {
                        Function1 function1 = this.create;
                        c10051.L$0 = r8;
                        c10051.label = 2;
                        Object objInvoke = function1.invoke(c10051);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r0 = r8;
                        obj = objInvoke;
                        this.port = (WebPort) obj;
                        webPort = (WebPort) obj;
                        r9 = r0;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Exception e4) {
                        e = e4;
                        WebTabCrashed webTabCrashed2 = new WebTabCrashed(UNAVAILABLE);
                        webTabCrashed2.initCause(e);
                        throw webTabCrashed2;
                    }
                }
                r9.unlock(null);
                return webPort;
            } catch (Throwable th) {
                th = th;
                c10051 = r8;
                c10051.unlock(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object navigate(String str, boolean z, Continuation<? super NavResult> continuation) throws Throwable {
        C10221 c10221;
        if (continuation instanceof C10221) {
            c10221 = (C10221) continuation;
            if ((c10221.label & Integer.MIN_VALUE) != 0) {
                c10221.label -= Integer.MIN_VALUE;
            } else {
                c10221 = new C10221(continuation);
            }
        } else {
            c10221 = new C10221(continuation);
        }
        Object objBuilt = c10221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10221.label;
        if (i != 0) {
            if (i == 1) {
                z = c10221.Z$0;
                str = (String) c10221.L$0;
                ResultKt.throwOnFailure(objBuilt);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBuilt);
            }
        }
        ResultKt.throwOnFailure(objBuilt);
        c10221.L$0 = str;
        c10221.Z$0 = z;
        c10221.label = 1;
        objBuilt = built(c10221);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        c10221.L$0 = null;
        c10221.label = 2;
        objBuilt = ((WebPort) objBuilt).navigate(str, z, c10221);
        return objBuilt == coroutine_suspended ? coroutine_suspended : objBuilt;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        AppAccessPolicy appAccess;
        WebPort webPort = this.port;
        return (webPort == null || (appAccess = webPort.getAppAccess()) == null) ? AppAccessPolicy.INSTANCE.getALLOW() : appAccess;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        Object objCheckAppAccess;
        WebPort webPort = this.port;
        return (webPort == null || (objCheckAppAccess = webPort.checkAppAccess(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objCheckAppAccess;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepare(Continuation<? super Boolean> continuation) {
        C10281 c10281;
        if (continuation instanceof C10281) {
            c10281 = (C10281) continuation;
            if ((c10281.label & Integer.MIN_VALUE) != 0) {
                c10281.label -= Integer.MIN_VALUE;
            } else {
                c10281 = new C10281(continuation);
            }
        } else {
            c10281 = new C10281(continuation);
        }
        Object obj = c10281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10281.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                c10281.label = 1;
                if (built(c10281) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (WebTabCrashed unused) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        C10391 c10391;
        if (continuation instanceof C10391) {
            c10391 = (C10391) continuation;
            if ((c10391.label & Integer.MIN_VALUE) != 0) {
                c10391.label -= Integer.MIN_VALUE;
            } else {
                c10391 = new C10391(continuation);
            }
        } else {
            c10391 = new C10391(continuation);
        }
        Object objSnapshot = c10391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10391.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSnapshot);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10391.label = 1;
                objSnapshot = webPort.snapshot(c10391);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return EMPTY;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSnapshot);
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objSnapshot;
        if (screenSnapshot != null) {
            return screenSnapshot;
        }
        return EMPTY;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        C10271 c10271;
        if (continuation instanceof C10271) {
            c10271 = (C10271) continuation;
            if ((c10271.label & Integer.MIN_VALUE) != 0) {
                c10271.label -= Integer.MIN_VALUE;
            } else {
                c10271 = new C10271(continuation);
            }
        } else {
            c10271 = new C10271(continuation);
        }
        Object objPeek = c10271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10271.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10271.label = 1;
                objPeek = webPort.peek(c10271);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return EMPTY;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objPeek);
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (screenSnapshot != null) {
            return screenSnapshot;
        }
        return EMPTY;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.screenshotPng(continuation);
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.readVisibleText(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C10431 c10431;
        if (continuation instanceof C10431) {
            c10431 = (C10431) continuation;
            if ((c10431.label & Integer.MIN_VALUE) != 0) {
                c10431.label -= Integer.MIN_VALUE;
            } else {
                c10431 = new C10431(continuation);
            }
        } else {
            c10431 = new C10431(continuation);
        }
        Object objTapRef = c10431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10431.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTapRef);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10431.label = 1;
                objTapRef = webPort.tapRef(str, str2, c10431);
                if (objTapRef == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTapRef);
        ActionResult actionResult = (ActionResult) objTapRef;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        C10441 c10441;
        if (continuation instanceof C10441) {
            c10441 = (C10441) continuation;
            if ((c10441.label & Integer.MIN_VALUE) != 0) {
                c10441.label -= Integer.MIN_VALUE;
            } else {
                c10441 = new C10441(continuation);
            }
        } else {
            c10441 = new C10441(continuation);
        }
        Object objTapXY = c10441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c10441.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objTapXY);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10441.label = 1;
                objTapXY = webPort.tapXY(i, i2, c10441);
                if (objTapXY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTapXY);
        ActionResult actionResult = (ActionResult) objTapXY;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        C10111 c10111;
        if (continuation instanceof C10111) {
            c10111 = (C10111) continuation;
            if ((c10111.label & Integer.MIN_VALUE) != 0) {
                c10111.label -= Integer.MIN_VALUE;
            } else {
                c10111 = new C10111(continuation);
            }
        } else {
            c10111 = new C10111(continuation);
        }
        Object objDoubleTapRef = c10111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10111.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDoubleTapRef);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10111.label = 1;
                objDoubleTapRef = webPort.doubleTapRef(str, str2, c10111);
                if (objDoubleTapRef == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDoubleTapRef);
        ActionResult actionResult = (ActionResult) objDoubleTapRef;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        C10121 c10121;
        if (continuation instanceof C10121) {
            c10121 = (C10121) continuation;
            if ((c10121.label & Integer.MIN_VALUE) != 0) {
                c10121.label -= Integer.MIN_VALUE;
            } else {
                c10121 = new C10121(continuation);
            }
        } else {
            c10121 = new C10121(continuation);
        }
        Object objDoubleTapXY = c10121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c10121.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objDoubleTapXY);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10121.label = 1;
                objDoubleTapXY = webPort.doubleTapXY(i, i2, c10121);
                if (objDoubleTapXY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDoubleTapXY);
        ActionResult actionResult = (ActionResult) objDoubleTapXY;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        C10461 c10461;
        if (continuation instanceof C10461) {
            c10461 = (C10461) continuation;
            if ((c10461.label & Integer.MIN_VALUE) != 0) {
                c10461.label -= Integer.MIN_VALUE;
            } else {
                c10461 = new C10461(continuation);
            }
        } else {
            c10461 = new C10461(continuation);
        }
        Object objTypeText = c10461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10461.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTypeText);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10461.label = 1;
                objTypeText = webPort.typeText(str, str2, str3, c10461);
                if (objTypeText == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTypeText);
        ActionResult actionResult = (ActionResult) objTypeText;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
        C10091 c10091;
        if (continuation instanceof C10091) {
            c10091 = (C10091) continuation;
            if ((c10091.label & Integer.MIN_VALUE) != 0) {
                c10091.label -= Integer.MIN_VALUE;
            } else {
                c10091 = new C10091(continuation);
            }
        } else {
            c10091 = new C10091(continuation);
        }
        Object objClearText = c10091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10091.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objClearText);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10091.label = 1;
                objClearText = webPort.clearText(str, str2, c10091);
                if (objClearText == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objClearText);
        ActionResult actionResult = (ActionResult) objClearText;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
        C10451 c10451;
        if (continuation instanceof C10451) {
            c10451 = (C10451) continuation;
            if ((c10451.label & Integer.MIN_VALUE) != 0) {
                c10451.label -= Integer.MIN_VALUE;
            } else {
                c10451 = new C10451(continuation);
            }
        } else {
            c10451 = new C10451(continuation);
        }
        Object objTypeAt = c10451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c10451.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objTypeAt);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10451.label = 1;
                objTypeAt = webPort.typeAt(i, i2, str, c10451);
                if (objTypeAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTypeAt);
        ActionResult actionResult = (ActionResult) objTypeAt;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
        C10081 c10081;
        if (continuation instanceof C10081) {
            c10081 = (C10081) continuation;
            if ((c10081.label & Integer.MIN_VALUE) != 0) {
                c10081.label -= Integer.MIN_VALUE;
            } else {
                c10081 = new C10081(continuation);
            }
        } else {
            c10081 = new C10081(continuation);
        }
        Object objClearAt = c10081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c10081.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objClearAt);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10081.label = 1;
                objClearAt = webPort.clearAt(i, i2, c10081);
                if (objClearAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objClearAt);
        ActionResult actionResult = (ActionResult) objClearAt;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
        C10341 c10341;
        if (continuation instanceof C10341) {
            c10341 = (C10341) continuation;
            if ((c10341.label & Integer.MIN_VALUE) != 0) {
                c10341.label -= Integer.MIN_VALUE;
            } else {
                c10341 = new C10341(continuation);
            }
        } else {
            c10341 = new C10341(continuation);
        }
        Object objScroll = c10341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10341.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objScroll);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10341.label = 1;
                objScroll = webPort.scroll(str, str2, z, c10341);
                if (objScroll == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objScroll);
        ActionResult actionResult = (ActionResult) objScroll;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
        C10401 c10401;
        if (continuation instanceof C10401) {
            c10401 = (C10401) continuation;
            if ((c10401.label & Integer.MIN_VALUE) != 0) {
                c10401.label -= Integer.MIN_VALUE;
            } else {
                c10401 = new C10401(continuation);
            }
        } else {
            c10401 = new C10401(continuation);
        }
        C10401 c10402 = c10401;
        Object objSwipe = c10402.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c10402.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objSwipe);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10402.label = 1;
                objSwipe = webPort.swipe(i, i2, i3, i4, j, c10402);
                if (objSwipe == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSwipe);
        ActionResult actionResult = (ActionResult) objSwipe;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
        C10191 c10191;
        boolean zBooleanValue;
        if (continuation instanceof C10191) {
            c10191 = (C10191) continuation;
            if ((c10191.label & Integer.MIN_VALUE) != 0) {
                c10191.label -= Integer.MIN_VALUE;
            } else {
                c10191 = new C10191(continuation);
            }
        } else {
            c10191 = new C10191(continuation);
        }
        Object objIdleScroll = c10191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10191.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objIdleScroll);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10191.label = 1;
                objIdleScroll = webPort.idleScroll(d, c10191);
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
        C10161 c10161;
        if (continuation instanceof C10161) {
            c10161 = (C10161) continuation;
            if ((c10161.label & Integer.MIN_VALUE) != 0) {
                c10161.label -= Integer.MIN_VALUE;
            } else {
                c10161 = new C10161(continuation);
            }
        } else {
            c10161 = new C10161(continuation);
        }
        Object objGesture = c10161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10161.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objGesture);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10161.label = 1;
                objGesture = webPort.gesture(list, j, c10161);
                if (objGesture == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ActionResult.Failed("unsupported", null, 2, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objGesture);
        ActionResult actionResult = (ActionResult) objGesture;
        if (actionResult != null) {
            return actionResult;
        }
        return new ActionResult.Failed("unsupported", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        C10041 c10041;
        if (continuation instanceof C10041) {
            c10041 = (C10041) continuation;
            if ((c10041.label & Integer.MIN_VALUE) != 0) {
                c10041.label -= Integer.MIN_VALUE;
            } else {
                c10041 = new C10041(continuation);
            }
        } else {
            c10041 = new C10041(continuation);
        }
        Object objBack = c10041.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10041.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBack);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10041.label = 1;
                objBack = webPort.back(c10041);
                if (objBack == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objBack);
        ActionResult actionResult = (ActionResult) objBack;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object pressKey(int i, Continuation<? super ActionResult> continuation) {
        C10301 c10301;
        if (continuation instanceof C10301) {
            c10301 = (C10301) continuation;
            if ((c10301.label & Integer.MIN_VALUE) != 0) {
                c10301.label -= Integer.MIN_VALUE;
            } else {
                c10301 = new C10301(continuation);
            }
        } else {
            c10301 = new C10301(continuation);
        }
        Object objPressKey = c10301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10301.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPressKey);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10301.label = 1;
                objPressKey = webPort.pressKey(i, c10301);
                if (objPressKey == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objPressKey);
        ActionResult actionResult = (ActionResult) objPressKey;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
        C10231 c10231;
        if (continuation instanceof C10231) {
            c10231 = (C10231) continuation;
            if ((c10231.label & Integer.MIN_VALUE) != 0) {
                c10231.label -= Integer.MIN_VALUE;
            } else {
                c10231 = new C10231(continuation);
            }
        } else {
            c10231 = new C10231(continuation);
        }
        Object objOpenApp = c10231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10231.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOpenApp);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10231.label = 1;
                objOpenApp = webPort.openApp(str, z, c10231);
                if (objOpenApp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objOpenApp);
        ActionResult actionResult = (ActionResult) objOpenApp;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
        C10241 c10241;
        if (continuation instanceof C10241) {
            c10241 = (C10241) continuation;
            if ((c10241.label & Integer.MIN_VALUE) != 0) {
                c10241.label -= Integer.MIN_VALUE;
            } else {
                c10241 = new C10241(continuation);
            }
        } else {
            c10241 = new C10241(continuation);
        }
        Object objOpenAppCopy = c10241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objOpenAppCopy);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10241.label = 1;
                objOpenAppCopy = webPort.openAppCopy(str, i, z, c10241);
                if (objOpenAppCopy == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ActionResult.Failed("unsupported", null, 2, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objOpenAppCopy);
        ActionResult actionResult = (ActionResult) objOpenAppCopy;
        if (actionResult != null) {
            return actionResult;
        }
        return new ActionResult.Failed("unsupported", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
        C10021 c10021;
        if (continuation instanceof C10021) {
            c10021 = (C10021) continuation;
            if ((c10021.label & Integer.MIN_VALUE) != 0) {
                c10021.label -= Integer.MIN_VALUE;
            } else {
                c10021 = new C10021(continuation);
            }
        } else {
            c10021 = new C10021(continuation);
        }
        C10021 c10022 = c10021;
        Object objAwaitAppFree = c10022.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10022.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitAppFree);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10022.label = 1;
                objAwaitAppFree = webPort.awaitAppFree(str, num, j, c10022);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        C10251 c10251;
        if (continuation instanceof C10251) {
            c10251 = (C10251) continuation;
            if ((c10251.label & Integer.MIN_VALUE) != 0) {
                c10251.label -= Integer.MIN_VALUE;
            } else {
                c10251 = new C10251(continuation);
            }
        } else {
            c10251 = new C10251(continuation);
        }
        Object objOpenLink = c10251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10251.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOpenLink);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10251.label = 1;
                objOpenLink = webPort.openLink(str, str2, str3, c10251);
                if (objOpenLink == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ActionResult.Failed("unsupported", null, 2, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objOpenLink);
        ActionResult actionResult = (ActionResult) objOpenLink;
        if (actionResult != null) {
            return actionResult;
        }
        return new ActionResult.Failed("unsupported", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
        C10381 c10381;
        if (continuation instanceof C10381) {
            c10381 = (C10381) continuation;
            if ((c10381.label & Integer.MIN_VALUE) != 0) {
                c10381.label -= Integer.MIN_VALUE;
            } else {
                c10381 = new C10381(continuation);
            }
        } else {
            c10381 = new C10381(continuation);
        }
        Object objShareText = c10381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objShareText);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10381.label = 1;
                objShareText = webPort.shareText(str, str2, c10381);
                if (objShareText == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ActionResult.Failed("unsupported", null, 2, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objShareText);
        ActionResult actionResult = (ActionResult) objShareText;
        if (actionResult != null) {
            return actionResult;
        }
        return new ActionResult.Failed("unsupported", null, 2, null);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareAudio() {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.getCanShareAudio();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        C10371 c10371;
        if (continuation instanceof C10371) {
            c10371 = (C10371) continuation;
            if ((c10371.label & Integer.MIN_VALUE) != 0) {
                c10371.label -= Integer.MIN_VALUE;
            } else {
                c10371 = new C10371(continuation);
            }
        } else {
            c10371 = new C10371(continuation);
        }
        Object objShareAudio = c10371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10371.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objShareAudio);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10371.label = 1;
                objShareAudio = webPort.shareAudio(str, str2, str3, c10371);
                if (objShareAudio == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ActionResult.Failed("unsupported", null, 2, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objShareAudio);
        ActionResult actionResult = (ActionResult) objShareAudio;
        if (actionResult != null) {
            return actionResult;
        }
        return new ActionResult.Failed("unsupported", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
        C10411 c10411;
        if (continuation instanceof C10411) {
            c10411 = (C10411) continuation;
            if ((c10411.label & Integer.MIN_VALUE) != 0) {
                c10411.label -= Integer.MIN_VALUE;
            } else {
                c10411 = new C10411(continuation);
            }
        } else {
            c10411 = new C10411(continuation);
        }
        Object objSystemAction = c10411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10411.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSystemAction);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10411.label = 1;
                objSystemAction = webPort.systemAction(systemAction, c10411);
                if (objSystemAction == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new SystemActionResult(new ActionResult.Failed("unsupported", null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSystemAction);
        SystemActionResult systemActionResult = (SystemActionResult) objSystemAction;
        if (systemActionResult != null) {
            return systemActionResult;
        }
        return new SystemActionResult(new ActionResult.Failed("unsupported", null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        C10061 c10061;
        if (continuation instanceof C10061) {
            c10061 = (C10061) continuation;
            if ((c10061.label & Integer.MIN_VALUE) != 0) {
                c10061.label -= Integer.MIN_VALUE;
            } else {
                c10061 = new C10061(continuation);
            }
        } else {
            c10061 = new C10061(continuation);
        }
        Object objBulkCalendarInsert = c10061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10061.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBulkCalendarInsert);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10061.label = 1;
                objBulkCalendarInsert = webPort.bulkCalendarInsert(list, c10061);
                if (objBulkCalendarInsert == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new SystemActionResult(new ActionResult.Failed(SystemActionResult.NOT_SUPPORTED, null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objBulkCalendarInsert);
        SystemActionResult systemActionResult = (SystemActionResult) objBulkCalendarInsert;
        if (systemActionResult != null) {
            return systemActionResult;
        }
        return new SystemActionResult(new ActionResult.Failed(SystemActionResult.NOT_SUPPORTED, null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
        C10361 c10361;
        if (continuation instanceof C10361) {
            c10361 = (C10361) continuation;
            if ((c10361.label & Integer.MIN_VALUE) != 0) {
                c10361.label -= Integer.MIN_VALUE;
            } else {
                c10361 = new C10361(continuation);
            }
        } else {
            c10361 = new C10361(continuation);
        }
        Object wheel = c10361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10361.label;
        if (i == 0) {
            ResultKt.throwOnFailure(wheel);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10361.label = 1;
                wheel = webPort.setWheel(str, str2, str3, c10361);
                if (wheel == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "unsupported", null, 64, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(wheel);
        WheelOutcome wheelOutcome = (WheelOutcome) wheel;
        if (wheelOutcome != null) {
            return wheelOutcome;
        }
        return new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "unsupported", null, 64, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitStable(long j, Continuation<? super Boolean> continuation) {
        C10491 c10491;
        if (continuation instanceof C10491) {
            c10491 = (C10491) continuation;
            if ((c10491.label & Integer.MIN_VALUE) != 0) {
                c10491.label -= Integer.MIN_VALUE;
            } else {
                c10491 = new C10491(continuation);
            }
        } else {
            c10491 = new C10491(continuation);
        }
        Object objWaitStable = c10491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10491.label;
        boolean zBooleanValue = true;
        if (i == 0) {
            ResultKt.throwOnFailure(objWaitStable);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10491.label = 1;
                objWaitStable = webPort.waitStable(j, c10491);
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
        C10031 c10031;
        if (continuation instanceof C10031) {
            c10031 = (C10031) continuation;
            if ((c10031.label & Integer.MIN_VALUE) != 0) {
                c10031.label -= Integer.MIN_VALUE;
            } else {
                c10031 = new C10031(continuation);
            }
        } else {
            c10031 = new C10031(continuation);
        }
        Object objAwaitChange = c10031.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10031.label;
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
        WebPort webPort = this.port;
        if (webPort == null) {
            c10031.label = 2;
            objAwaitChange = WebPort.DefaultImpls.awaitChange(this, j, c10031);
            return objAwaitChange == coroutine_suspended ? coroutine_suspended : objAwaitChange;
        }
        c10031.label = 1;
        objAwaitChange = webPort.awaitChange(j, c10031);
        if (objAwaitChange == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Boxing.boxBoolean(((Boolean) objAwaitChange).booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
        C10481 c10481;
        boolean zBooleanValue;
        if (continuation instanceof C10481) {
            c10481 = (C10481) continuation;
            if ((c10481.label & Integer.MIN_VALUE) != 0) {
                c10481.label -= Integer.MIN_VALUE;
            } else {
                c10481 = new C10481(continuation);
            }
        } else {
            c10481 = new C10481(continuation);
        }
        C10481 c10482 = c10481;
        Object objWaitFor = c10482.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10482.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWaitFor);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10482.label = 1;
                objWaitFor = webPort.waitFor(str, str2, j, c10482);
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

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.nextEvent(str, str2, j, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
        C10501 c10501;
        if (continuation instanceof C10501) {
            c10501 = (C10501) continuation;
            if ((c10501.label & Integer.MIN_VALUE) != 0) {
                c10501.label -= Integer.MIN_VALUE;
            } else {
                c10501 = new C10501(continuation);
            }
        } else {
            c10501 = new C10501(continuation);
        }
        C10501 c10502 = c10501;
        Object objWatchEvents = c10502.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10502.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWatchEvents);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10502.label = 1;
                objWatchEvents = webPort.watchEvents(str, str2, j, i, c10502);
                if (objWatchEvents == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return CollectionsKt.emptyList();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objWatchEvents);
        List list = (List) objWatchEvents;
        if (list != null) {
            return list;
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.systemCommand(str, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        C10211 c10211;
        List list;
        if (continuation instanceof C10211) {
            c10211 = (C10211) continuation;
            if ((c10211.label & Integer.MIN_VALUE) != 0) {
                c10211.label -= Integer.MIN_VALUE;
            } else {
                c10211 = new C10211(continuation);
            }
        } else {
            c10211 = new C10211(continuation);
        }
        Object objListApps = c10211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10211.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objListApps);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10211.label = 1;
                objListApps = webPort.listApps(c10211);
                if (objListApps == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                list = null;
            }
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objListApps);
        list = (List) objListApps;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        C10261 c10261;
        Map map;
        if (continuation instanceof C10261) {
            c10261 = (C10261) continuation;
            if ((c10261.label & Integer.MIN_VALUE) != 0) {
                c10261.label -= Integer.MIN_VALUE;
            } else {
                c10261 = new C10261(continuation);
            }
        } else {
            c10261 = new C10261(continuation);
        }
        Object objOtherProfiles = c10261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10261.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOtherProfiles);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10261.label = 1;
                objOtherProfiles = webPort.otherProfiles(c10261);
                if (objOtherProfiles == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                map = null;
            }
            if (map == null) {
                return MapsKt.emptyMap();
            }
            return map;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objOtherProfiles);
        map = (Map) objOtherProfiles;
        if (map == null) {
            return MapsKt.emptyMap();
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        C10011 c10011;
        List list;
        if (continuation instanceof C10011) {
            c10011 = (C10011) continuation;
            if ((c10011.label & Integer.MIN_VALUE) != 0) {
                c10011.label -= Integer.MIN_VALUE;
            } else {
                c10011 = new C10011(continuation);
            }
        } else {
            c10011 = new C10011(continuation);
        }
        Object objAppCopies = c10011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10011.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAppCopies);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10011.label = 1;
                objAppCopies = webPort.appCopies(c10011);
                if (objAppCopies == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                list = null;
            }
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objAppCopies);
        list = (List) objAppCopies;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.getAfterTask();
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.checkScreen(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        C10201 c10201;
        boolean zBooleanValue;
        if (continuation instanceof C10201) {
            c10201 = (C10201) continuation;
            if ((c10201.label & Integer.MIN_VALUE) != 0) {
                c10201.label -= Integer.MIN_VALUE;
            } else {
                c10201 = new C10201(continuation);
            }
        } else {
            c10201 = new C10201(continuation);
        }
        Object objIsProtected = c10201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10201.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objIsProtected);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10201.label = 1;
                objIsProtected = webPort.isProtected(c10201);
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
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.frameGrid(continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object readPage(int i, int i2, boolean z, Continuation<? super PageText> continuation) {
        C10321 c10321;
        if (continuation instanceof C10321) {
            c10321 = (C10321) continuation;
            if ((c10321.label & Integer.MIN_VALUE) != 0) {
                c10321.label -= Integer.MIN_VALUE;
            } else {
                c10321 = new C10321(continuation);
            }
        } else {
            c10321 = new C10321(continuation);
        }
        Object page = c10321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c10321.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(page);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10321.label = 1;
                page = webPort.readPage(i, i2, z, c10321);
                if (page == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(page);
        PageText pageText = (PageText) page;
        if (pageText != null) {
            return pageText;
        }
        return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object read(PageRead pageRead, Continuation<? super PageText> continuation) throws Throwable {
        C10311 c10311;
        PageText pageText;
        if (continuation instanceof C10311) {
            c10311 = (C10311) continuation;
            if ((c10311.label & Integer.MIN_VALUE) != 0) {
                c10311.label -= Integer.MIN_VALUE;
            } else {
                c10311 = new C10311(continuation);
            }
        } else {
            c10311 = new C10311(continuation);
        }
        Object objBuilt = c10311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10311.label;
        if (i != 0) {
            if (i == 1) {
                pageRead = (PageRead) c10311.L$0;
                ResultKt.throwOnFailure(objBuilt);
                c10311.L$0 = null;
                c10311.label = 2;
                objBuilt = ((WebPort) objBuilt).read(pageRead, c10311);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objBuilt);
                    pageText = (PageText) objBuilt;
                    if (pageText != null) {
                        return pageText;
                    }
                    return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
                }
                ResultKt.throwOnFailure(objBuilt);
            }
            return objBuilt;
        }
        ResultKt.throwOnFailure(objBuilt);
        if (pageRead.getUrl() == null) {
            WebPort webPort = this.port;
            if (webPort != null) {
                c10311.label = 3;
                objBuilt = webPort.read(pageRead, c10311);
                if (objBuilt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageText = (PageText) objBuilt;
                if (pageText != null) {
                    return pageText;
                }
            }
            return new PageText("", "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, null, null, null, 384, null);
        }
        c10311.L$0 = pageRead;
        c10311.label = 1;
        objBuilt = built(c10311);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        c10311.L$0 = null;
        c10311.label = 2;
        objBuilt = ((WebPort) objBuilt).read(pageRead, c10311);
        if (objBuilt == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objBuilt;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object evaluate(String str, long j, JsonObject jsonObject, Continuation<? super EvalJs> continuation) {
        C10151 c10151;
        if (continuation instanceof C10151) {
            c10151 = (C10151) continuation;
            if ((c10151.label & Integer.MIN_VALUE) != 0) {
                c10151.label -= Integer.MIN_VALUE;
            } else {
                c10151 = new C10151(continuation);
            }
        } else {
            c10151 = new C10151(continuation);
        }
        C10151 c10152 = c10151;
        Object objEvaluate = c10152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10152.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objEvaluate);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10152.label = 1;
                objEvaluate = webPort.evaluate(str, j, jsonObject, c10152);
                if (objEvaluate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new EvalJs.Failed("no_tab_open", "No web page is open.");
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objEvaluate);
        EvalJs evalJs = (EvalJs) objEvaluate;
        if (evalJs != null) {
            return evalJs;
        }
        return new EvalJs.Failed("no_tab_open", "No web page is open.");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object tabs(Continuation<? super List<TabInfo>> continuation) {
        C10421 c10421;
        List list;
        if (continuation instanceof C10421) {
            c10421 = (C10421) continuation;
            if ((c10421.label & Integer.MIN_VALUE) != 0) {
                c10421.label -= Integer.MIN_VALUE;
            } else {
                c10421 = new C10421(continuation);
            }
        } else {
            c10421 = new C10421(continuation);
        }
        Object objTabs = c10421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10421.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTabs);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10421.label = 1;
                objTabs = webPort.tabs(c10421);
                if (objTabs == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                list = null;
            }
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objTabs);
        list = (List) objTabs;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object switchTab(String str, Continuation<? super TabInfo> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.switchTab(str, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object closeTab(String str, Continuation<? super Boolean> continuation) {
        C10101 c10101;
        boolean zBooleanValue;
        if (continuation instanceof C10101) {
            c10101 = (C10101) continuation;
            if ((c10101.label & Integer.MIN_VALUE) != 0) {
                c10101.label -= Integer.MIN_VALUE;
            } else {
                c10101 = new C10101(continuation);
            }
        } else {
            c10101 = new C10101(continuation);
        }
        Object objCloseTab = c10101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10101.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCloseTab);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10101.label = 1;
                objCloseTab = webPort.closeTab(str, c10101);
                if (objCloseTab == coroutine_suspended) {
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
        ResultKt.throwOnFailure(objCloseTab);
        zBooleanValue = ((Boolean) objCloseTab).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object downloads(Continuation<? super List<DownloadInfo>> continuation) {
        C10131 c10131;
        if (continuation instanceof C10131) {
            c10131 = (C10131) continuation;
            if ((c10131.label & Integer.MIN_VALUE) != 0) {
                c10131.label -= Integer.MIN_VALUE;
            } else {
                c10131 = new C10131(continuation);
            }
        } else {
            c10131 = new C10131(continuation);
        }
        Object objDownloads = c10131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10131.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDownloads);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10131.label = 1;
                objDownloads = webPort.downloads(c10131);
                if (objDownloads == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new UnsupportedOperationException(WebScreen.DOWNLOADS_UNAVAILABLE);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDownloads);
        List list = (List) objDownloads;
        if (list != null) {
            return list;
        }
        throw new UnsupportedOperationException(WebScreen.DOWNLOADS_UNAVAILABLE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object upload(String str, String str2, List<String> list, Continuation<? super ActionResult> continuation) {
        C10471 c10471;
        if (continuation instanceof C10471) {
            c10471 = (C10471) continuation;
            if ((c10471.label & Integer.MIN_VALUE) != 0) {
                c10471.label -= Integer.MIN_VALUE;
            } else {
                c10471 = new C10471(continuation);
            }
        } else {
            c10471 = new C10471(continuation);
        }
        Object objUpload = c10471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10471.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objUpload);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10471.label = 1;
                objUpload = webPort.upload(str, str2, list, c10471);
                if (objUpload == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objUpload);
        ActionResult actionResult = (ActionResult) objUpload;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object historyBack(Continuation<? super ActionResult> continuation) {
        C10171 c10171;
        if (continuation instanceof C10171) {
            c10171 = (C10171) continuation;
            if ((c10171.label & Integer.MIN_VALUE) != 0) {
                c10171.label -= Integer.MIN_VALUE;
            } else {
                c10171 = new C10171(continuation);
            }
        } else {
            c10171 = new C10171(continuation);
        }
        Object objHistoryBack = c10171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10171.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objHistoryBack);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10171.label = 1;
                objHistoryBack = webPort.historyBack(c10171);
                if (objHistoryBack == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objHistoryBack);
        ActionResult actionResult = (ActionResult) objHistoryBack;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object setSiteMode(boolean z, Continuation<? super SiteModeResult> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.setSiteMode(z, continuation);
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object siteMode(Continuation<? super String> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.siteMode(continuation);
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object keepOpen(boolean z, String str, Continuation<? super KeepOpenResult> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.keepOpen(z, str, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object runScript(String str, long j, ScriptBridge scriptBridge, Continuation<? super ScriptRun> continuation) {
        C10331 c10331;
        if (continuation instanceof C10331) {
            c10331 = (C10331) continuation;
            if ((c10331.label & Integer.MIN_VALUE) != 0) {
                c10331.label -= Integer.MIN_VALUE;
            } else {
                c10331 = new C10331(continuation);
            }
        } else {
            c10331 = new C10331(continuation);
        }
        C10331 c10332 = c10331;
        Object objRunScript = c10332.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10332.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRunScript);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10332.label = 1;
                objRunScript = webPort.runScript(str, j, scriptBridge, c10332);
                if (objRunScript == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ScriptRun.Failed("no_tab_open", "No web page is open.", null, 4, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objRunScript);
        ScriptRun scriptRun = (ScriptRun) objRunScript;
        if (scriptRun != null) {
            return scriptRun;
        }
        return new ScriptRun.Failed("no_tab_open", "No web page is open.", null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object hover(WebPoint webPoint, Continuation<? super ActionResult> continuation) {
        C10181 c10181;
        if (continuation instanceof C10181) {
            c10181 = (C10181) continuation;
            if ((c10181.label & Integer.MIN_VALUE) != 0) {
                c10181.label -= Integer.MIN_VALUE;
            } else {
                c10181 = new C10181(continuation);
            }
        } else {
            c10181 = new C10181(continuation);
        }
        Object objHover = c10181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10181.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objHover);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10181.label = 1;
                objHover = webPort.hover(webPoint, c10181);
                if (objHover == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objHover);
        ActionResult actionResult = (ActionResult) objHover;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object drag(WebPoint webPoint, WebPoint webPoint2, int i, Continuation<? super ActionResult> continuation) {
        C10141 c10141;
        if (continuation instanceof C10141) {
            c10141 = (C10141) continuation;
            if ((c10141.label & Integer.MIN_VALUE) != 0) {
                c10141.label -= Integer.MIN_VALUE;
            } else {
                c10141 = new C10141(continuation);
            }
        } else {
            c10141 = new C10141(continuation);
        }
        Object objDrag = c10141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDrag);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10141.label = 1;
                objDrag = webPort.drag(webPoint, webPoint2, i, c10141);
                if (objDrag == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDrag);
        ActionResult actionResult = (ActionResult) objDrag;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object selectOption(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        C10351 c10351;
        if (continuation instanceof C10351) {
            c10351 = (C10351) continuation;
            if ((c10351.label & Integer.MIN_VALUE) != 0) {
                c10351.label -= Integer.MIN_VALUE;
            } else {
                c10351 = new C10351(continuation);
            }
        } else {
            c10351 = new C10351(continuation);
        }
        Object objSelectOption = c10351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10351.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSelectOption);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10351.label = 1;
                objSelectOption = webPort.selectOption(str, str2, str3, c10351);
                if (objSelectOption == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSelectOption);
        ActionResult actionResult = (ActionResult) objSelectOption;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object pressCombo(KeyCombo keyCombo, Continuation<? super ActionResult> continuation) {
        C10291 c10291;
        if (continuation instanceof C10291) {
            c10291 = (C10291) continuation;
            if ((c10291.label & Integer.MIN_VALUE) != 0) {
                c10291.label -= Integer.MIN_VALUE;
            } else {
                c10291 = new C10291(continuation);
            }
        } else {
            c10291 = new C10291(continuation);
        }
        Object objPressCombo = c10291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10291.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPressCombo);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10291.label = 1;
                objPressCombo = webPort.pressCombo(keyCombo, c10291);
                if (objPressCombo == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objPressCombo);
        ActionResult actionResult = (ActionResult) objPressCombo;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object answerDialog(boolean z, String str, Continuation<? super ActionResult> continuation) {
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
        Object objAnswerDialog = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAnswerDialog);
            WebPort webPort = this.port;
            if (webPort != null) {
                anonymousClass1.label = 1;
                objAnswerDialog = webPort.answerDialog(z, str, anonymousClass1);
                if (objAnswerDialog == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return NO_TAB;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objAnswerDialog);
        ActionResult actionResult = (ActionResult) objAnswerDialog;
        if (actionResult != null) {
            return actionResult;
        }
        return NO_TAB;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object captures(String str, String str2, boolean z, Continuation<? super List<CapturedResponse>> continuation) {
        C10071 c10071;
        List list;
        if (continuation instanceof C10071) {
            c10071 = (C10071) continuation;
            if ((c10071.label & Integer.MIN_VALUE) != 0) {
                c10071.label -= Integer.MIN_VALUE;
            } else {
                c10071 = new C10071(continuation);
            }
        } else {
            c10071 = new C10071(continuation);
        }
        Object objCaptures = c10071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10071.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCaptures);
            WebPort webPort = this.port;
            if (webPort != null) {
                c10071.label = 1;
                objCaptures = webPort.captures(str, str2, z, c10071);
                if (objCaptures == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                list = null;
            }
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objCaptures);
        list = (List) objCaptures;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object capture(String str, Continuation<? super CapturedResponse> continuation) {
        WebPort webPort = this.port;
        if (webPort != null) {
            return webPort.capture(str, continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051 A[PHI: r9
  0x0051: PHI (r9v1 com.wangzan101.mika.core.cap.web.WaitKind) = (r9v0 com.wangzan101.mika.core.cap.web.WaitKind), (r9v2 com.wangzan101.mika.core.cap.web.WaitKind) binds: [B:15:0x003d, B:20:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.web.WebPort
    public Object waitFor(WaitKind waitKind, String str, long j, Continuation<? super WaitOutcome> continuation) {
        AnonymousClass2 anonymousClass2;
        WaitOutcome waitOutcome;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        AnonymousClass2 anonymousClass3 = anonymousClass2;
        Object objWaitFor = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass3.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWaitFor);
            WebPort webPort = this.port;
            if (webPort != null) {
                anonymousClass3.L$0 = waitKind;
                anonymousClass3.label = 1;
                objWaitFor = webPort.waitFor(waitKind, str, j, anonymousClass3);
                if (objWaitFor == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                waitOutcome = new WaitOutcome(waitKind == WaitKind.TEXT_ABSENT, 0L, null);
            }
            return waitOutcome;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        waitKind = (WaitKind) anonymousClass3.L$0;
        ResultKt.throwOnFailure(objWaitFor);
        waitOutcome = (WaitOutcome) objWaitFor;
        if (waitOutcome == null) {
            waitOutcome = new WaitOutcome(waitKind == WaitKind.TEXT_ABSENT, 0L, null);
        }
        return waitOutcome;
    }

    /* JADX INFO: compiled from: LazyWebPort.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/cap/web/LazyWebPort$Companion;", "", "<init>", "()V", "UNAVAILABLE", "", "NO_TAB_CODE", "NO_TAB", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "getNO_TAB", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "EMPTY", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "getEMPTY", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ActionResult.Failed getNO_TAB() {
            return LazyWebPort.NO_TAB;
        }

        public final ScreenSnapshot getEMPTY() {
            return LazyWebPort.EMPTY;
        }
    }
}
