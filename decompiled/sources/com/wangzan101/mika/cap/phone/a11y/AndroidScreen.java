package com.wangzan101.mika.cap.phone.a11y;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.display.FrameMath;
import com.wangzan101.mika.cap.phone.display.LazyDisplay;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.cap.phone.GesturePacing;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.phone.TypingPacing;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginOutcome;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.uistate.AccuracyKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.AfterTaskMarks;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.core.screen.uistate.AppProfiles;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.ChoiceOption;
import com.wangzan101.mika.core.screen.uistate.ElementLocator;
import com.wangzan101.mika.core.screen.uistate.LaunchChoice;
import com.wangzan101.mika.core.screen.uistate.LaunchChooser;
import com.wangzan101.mika.core.screen.uistate.OpenedElsewhere;
import com.wangzan101.mika.core.screen.uistate.Relocation;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.screen.uistate.SystemCommandResult;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UserProfile;
import com.wangzan101.mika.core.screen.uistate.Verification;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.uistate.WheelOutcome;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.media.ShareableFile;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u0000 Ý\u00032\u00020\u0001:\u000e×\u0003Ø\u0003Ù\u0003Ú\u0003Û\u0003Ü\u0003Ý\u0003B¯\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u000b\u0012\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u0014\u00128\b\u0002\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\r0\u0014\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020 0\u000b\u0012:\b\u0002\u0010!\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014\u0012:\b\u0002\u0010$\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014\u0012\b\b\u0002\u0010%\u001a\u00020&\u00127\b\u0002\u0010'\u001a1\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b((\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0)\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u0014\u00127\b\u0002\u0010,\u001a1\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b((\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0)\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u0014\u0012:\b\u0002\u0010-\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\f0\u0014\u0012\u008b\u0001\b\u0002\u0010.\u001a\u0084\u0001\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0013\u0012\u001100¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(1\u0012)\u0012'\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0)\u0012\u0006\u0012\u0004\u0018\u00010+0\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(2\u0012\n\u0012\b\u0012\u0004\u0012\u0002030)\u0012\u0006\u0012\u0004\u0018\u00010+0/¢\u0006\u0004\b4\u00105J\u0017\u0010\u0081\u0001\u001a\n\u0012\u0005\u0012\u00030\u0083\u00010\u0082\u0001H\u0000¢\u0006\u0003\b\u0084\u0001J\u0010\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0000¢\u0006\u0003\b\u0087\u0001J\u000f\u0010\u0088\u0001\u001a\u000200H\u0000¢\u0006\u0003\b\u0089\u0001J\u0019\u0010\u008a\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0082\u0001H\u0086@¢\u0006\u0003\u0010\u008b\u0001J\u0010\u0010\u008c\u0001\u001a\u00020\rH\u0086@¢\u0006\u0003\u0010\u008b\u0001J\u0011\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u0011\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u001d\u0010\u0090\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u0091\u0001\u001a\u00020\fH\u0080@¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0003\b\u0095\u0001J\u000e\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020m0\u0097\u0001J\u0013\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\fH\u0000¢\u0006\u0003\b\u009b\u0001J\u001c\u0010\u009c\u0001\u001a\u00020\r2\u0007\u0010\u009d\u0001\u001a\u000200H\u0080@¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010 \u0001\u001a\f\u0012\u0005\u0012\u00030¡\u0001\u0018\u00010\u0082\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u0013\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u0011\u0010¤\u0001\u001a\u00030¥\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u0018\u0010¦\u0001\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0096@¢\u0006\u0003\u0010\u009f\u0001J\u0018\u0010§\u0001\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0096@¢\u0006\u0003\u0010\u009f\u0001J,\u0010¨\u0001\u001a\u00020\f2\u0007\u0010©\u0001\u001a\u00020\u00122\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u00122\u0006\u00101\u001a\u000200H\u0096@¢\u0006\u0003\u0010«\u0001J\"\u0010¬\u0001\u001a\u00020\f2\b\u0010\u00ad\u0001\u001a\u00030®\u00012\u0007\u0010¯\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0003\b°\u0001J.\u0010±\u0001\u001a\u0005\u0018\u00010²\u00012\u0007\u0010³\u0001\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u00101\u001a\u000200H\u0096@¢\u0006\u0003\u0010«\u0001J=\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010\u0082\u00012\u0007\u0010³\u0001\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u00122\u0007\u0010µ\u0001\u001a\u0002002\u0007\u0010¶\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010·\u0001J\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010Å\u0001J#\u0010Æ\u0001\u001a\u00030Ç\u00012\u0007\u0010È\u0001\u001a\u00020\u00122\u0007\u0010É\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010Ê\u0001J#\u0010Ë\u0001\u001a\u00030Ç\u00012\u0007\u0010Ì\u0001\u001a\u00020\u00152\u0007\u0010Í\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010Î\u0001J#\u0010Ï\u0001\u001a\u00030Ç\u00012\u0007\u0010È\u0001\u001a\u00020\u00122\u0007\u0010É\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010Ê\u0001J#\u0010Ð\u0001\u001a\u00030Ç\u00012\u0007\u0010Ì\u0001\u001a\u00020\u00152\u0007\u0010Í\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010Î\u0001J>\u0010Ñ\u0001\u001a\u00030Ç\u00012\u0007\u0010Ò\u0001\u001a\u00020\u00152\u0007\u0010Ó\u0001\u001a\u00020\u00152\u0007\u0010Ô\u0001\u001a\u00020\u00152\u0007\u0010Õ\u0001\u001a\u00020\u00152\u0007\u0010µ\u0001\u001a\u000200H\u0096@¢\u0006\u0003\u0010Ö\u0001J>\u0010×\u0001\u001a\u00030Ç\u00012\"\u0010Ø\u0001\u001a\u001d\u0012\u0018\u0012\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150Ù\u00010\u0082\u00010\u0082\u00012\u0007\u0010µ\u0001\u001a\u000200H\u0096@¢\u0006\u0003\u0010Ú\u0001J0\u0010Û\u0001\u001a\u00030Ç\u00012\t\u0010È\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010É\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010Ü\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010Ý\u0001J\u001a\u0010Þ\u0001\u001a\u00020\f2\b\u0010ß\u0001\u001a\u00030à\u0001H\u0096@¢\u0006\u0003\u0010á\u0001J\u0011\u0010â\u0001\u001a\u00030Ç\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u001a\u0010ã\u0001\u001a\u00030Ç\u00012\u0007\u0010ä\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010å\u0001J0\u0010ê\u0001\u001a\u00030Ç\u00012\t\u0010È\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010É\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010¯\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010ë\u0001J'\u0010ì\u0001\u001a\u00030Ç\u00012\t\u0010È\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010É\u0001\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0003\u0010Ê\u0001J,\u0010í\u0001\u001a\u00030Ç\u00012\u0007\u0010Ì\u0001\u001a\u00020\u00152\u0007\u0010Í\u0001\u001a\u00020\u00152\u0007\u0010¯\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010î\u0001J#\u0010ï\u0001\u001a\u00030Ç\u00012\u0007\u0010Ì\u0001\u001a\u00020\u00152\u0007\u0010Í\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010Î\u0001J\u0007\u0010ð\u0001\u001a\u00020\fJ5\u0010õ\u0001\u001a\u00020\f2\b\u0010ö\u0001\u001a\u00030÷\u00012\u0019\u0010ø\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0003\u0010ù\u0001J?\u0010ú\u0001\u001a\u00020\f2\b\u0010ö\u0001\u001a\u00030÷\u00012\b\u0010û\u0001\u001a\u00030ü\u00012\u0019\u0010ø\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0003\u0010ý\u0001J%\u0010þ\u0001\u001a\u00030ÿ\u00012\b\u0010ö\u0001\u001a\u00030÷\u00012\b\u0010û\u0001\u001a\u00030ü\u0001H\u0086@¢\u0006\u0003\u0010\u0080\u0002J?\u0010\u0081\u0002\u001a\u00020\f2\b\u0010ö\u0001\u001a\u00030÷\u00012\b\u0010û\u0001\u001a\u00030ü\u00012\u0019\u0010ø\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0003\u0010ý\u0001J5\u0010\u0082\u0002\u001a\u00020\f2\b\u0010ö\u0001\u001a\u00030÷\u00012\u0019\u0010ø\u0001\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0003\u0010ù\u0001J\"\u0010\u0087\u0002\u001a\u00030Ç\u00012\u0006\u0010\"\u001a\u00020\u00122\u0007\u0010\u0088\u0002\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010\u0089\u0002J+\u0010\u008a\u0002\u001a\u00030Ç\u00012\u0006\u0010\"\u001a\u00020\u00122\u0007\u0010\u008b\u0002\u001a\u00020\u00152\u0007\u0010\u0088\u0002\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010\u008c\u0002J+\u0010\u008d\u0002\u001a\u0002032\u0006\u0010\"\u001a\u00020\u00122\t\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u00152\u0006\u00101\u001a\u000200H\u0096@¢\u0006\u0003\u0010\u008e\u0002J\"\u0010\u008f\u0002\u001a\u00030Ç\u00012\u0006\u0010\"\u001a\u00020\u00122\u0007\u0010¯\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010Ê\u0001J,\u0010\u0090\u0002\u001a\u00030Ç\u00012\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0003\u0010ë\u0001J,\u0010\u0093\u0002\u001a\u00030Ç\u00012\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0003\u0010ë\u0001J\u001b\u0010\u0096\u0002\u001a\u00030Ç\u00012\b\u0010\u0097\u0002\u001a\u00030\u0098\u0002H\u0086@¢\u0006\u0003\u0010\u0099\u0002J1\u0010\u009a\u0002\u001a\u00030Ç\u00012\t\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u00122\t\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0003\u0010ë\u0001J'\u0010\u009d\u0002\u001a\u0004\u0018\u00010\u00122\t\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u00122\t\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0003\b\u009e\u0002J'\u0010\u009f\u0002\u001a\u0004\u0018\u00010\u00122\t\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u00122\t\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0003\b \u0002J#\u0010¡\u0002\u001a\u00020\u00122\t\u0010¢\u0002\u001a\u0004\u0018\u00010\u00122\u0007\u0010£\u0002\u001a\u00020\u0012H\u0000¢\u0006\u0003\b¤\u0002J\u0010\u0010¥\u0002\u001a\u00020\fH\u0086@¢\u0006\u0003\u0010\u008b\u0001J$\u0010¦\u0002\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120Ù\u00010\u0082\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u001b\u0010§\u0002\u001a\u00030¨\u00022\b\u0010\u009b\u0002\u001a\u00030©\u0002H\u0096@¢\u0006\u0003\u0010ª\u0002J\"\u0010«\u0002\u001a\u00030¨\u00022\u000f\u0010¬\u0002\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00020\u0082\u0001H\u0096@¢\u0006\u0003\u0010®\u0002J#\u0010¯\u0002\u001a\u00020\u00122\t\u0010¢\u0002\u001a\u0004\u0018\u00010\u00122\u0007\u0010£\u0002\u001a\u00020\u0012H\u0000¢\u0006\u0003\b°\u0002J,\u0010±\u0002\u001a\u00030²\u00022\u0007\u0010È\u0001\u001a\u00020\u00122\u0007\u0010É\u0001\u001a\u00020\u00122\u0007\u0010ª\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010ë\u0001J\u0011\u0010³\u0002\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0003\b´\u0002J%\u0010µ\u0002\u001a\u0005\u0018\u00010¶\u00022\u0006\u0010\"\u001a\u00020\u00122\t\u0010·\u0002\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0003\b¸\u0002J$\u0010¹\u0002\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020\u00122\t\u0010·\u0002\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0003\bº\u0002J\u0018\u0010¿\u0002\u001a\u00020\f2\u0007\u0010À\u0002\u001a\u00020\u0012H\u0000¢\u0006\u0003\bÁ\u0002J\u001a\u0010Â\u0002\u001a\u0004\u0018\u00010\u00122\u0007\u0010À\u0002\u001a\u00020\u0012H\u0000¢\u0006\u0003\bÃ\u0002J$\u0010Ê\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00120\u0082\u00010Å\u0002H\u0096@¢\u0006\u0003\u0010\u008b\u0001J%\u0010Ë\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00120\u0082\u0001\u0018\u00010Å\u0002H\u0000¢\u0006\u0003\bÌ\u0002J\u0018\u0010Í\u0002\u001a\n\u0012\u0005\u0012\u00030Î\u00020\u0082\u0001H\u0096@¢\u0006\u0003\u0010\u008b\u0001J\u0018\u0010Ó\u0002\u001a\u00020\u00152\u0007\u0010Ô\u0002\u001a\u00020\u0015H\u0000¢\u0006\u0003\bÕ\u0002Ju\u0010Ö\u0002\u001a\u00030Ç\u00012\u000b\b\u0002\u0010×\u0002\u001a\u0004\u0018\u00010\u00122(\b\u0002\u0010Ø\u0002\u001a!\b\u0001\u0012\u0005\u0012\u00030Ù\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0)\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u00142\t\b\u0002\u0010Ú\u0002\u001a\u00020\f2\u001d\u0010\u009b\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0)\u0012\u0006\u0012\u0004\u0018\u00010+0\u000bH\u0080@¢\u0006\u0006\bÛ\u0002\u0010Ü\u0002J\u0013\u0010ä\u0002\u001a\u0005\u0018\u00010å\u0002H\u0086@¢\u0006\u0003\u0010\u008b\u0001J\u001a\u0010æ\u0002\u001a\u00020\r2\b\u0010ç\u0002\u001a\u00030è\u0002H\u0086@¢\u0006\u0003\u0010é\u0002JU\u0010§\u0001\u001a\u00020\f2\b\u0010ê\u0002\u001a\u00030Ù\u00022\u0007\u0010ë\u0002\u001a\u0002002\n\u0010ì\u0002\u001a\u0005\u0018\u00010í\u00022!\b\u0002\u0010Ø\u0002\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0)\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u000bH\u0080@¢\u0006\u0006\bî\u0002\u0010ï\u0002J\u0012\u0010ð\u0002\u001a\u0005\u0018\u00010ñ\u0002H\u0000¢\u0006\u0003\bò\u0002J\u0015\u0010ó\u0002\u001a\u0004\u0018\u00010\u0012H\u0080@¢\u0006\u0006\bô\u0002\u0010\u008b\u0001Jo\u0010õ\u0002\u001a\u00030ö\u00022\u000b\b\u0002\u0010÷\u0002\u001a\u0004\u0018\u00010\f2\u000b\b\u0002\u0010×\u0002\u001a\u0004\u0018\u00010\u00122\f\b\u0002\u0010ø\u0002\u001a\u0005\u0018\u00010ù\u00022\u000b\b\u0002\u0010ú\u0002\u001a\u0004\u0018\u00010\u00122\t\b\u0002\u0010û\u0002\u001a\u00020\f2\f\b\u0002\u0010Ý\u0002\u001a\u0005\u0018\u00010ü\u00022\u000b\b\u0002\u0010ý\u0002\u001a\u0004\u0018\u00010\u0012H\u0080@¢\u0006\u0006\bþ\u0002\u0010ÿ\u0002J\u001e\u0010\u0086\u0003\u001a\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010Ù\u0001H\u0000¢\u0006\u0003\b\u0087\u0003J3\u0010\u0088\u0003\u001a\u0014\u0012\u0005\u0012\u00030\u0089\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010Ù\u00012\u0007\u0010È\u0001\u001a\u00020\u00122\u0007\u0010É\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0003\b\u008a\u0003J\u0019\u0010\u008b\u0003\u001a\u00020\f2\b\u0010\u008c\u0003\u001a\u00030\u008d\u0003H\u0000¢\u0006\u0003\b\u008e\u0003J5\u0010\u008f\u0003\u001a\u00030\u0090\u00032\t\u0010È\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010É\u0001\u001a\u0004\u0018\u00010\u00122\t\b\u0002\u0010\u0091\u0003\u001a\u00020\fH\u0080@¢\u0006\u0006\b\u0092\u0003\u0010Ý\u0001J#\u0010\u0093\u0003\u001a\u00020\f2\b\u0010\u0094\u0003\u001a\u00030\u0095\u00032\b\u0010\u0096\u0003\u001a\u00030\u0089\u0003H\u0000¢\u0006\u0003\b\u0097\u0003J\u0019\u0010\u0098\u0003\u001a\u00020\f2\b\u0010\u0096\u0003\u001a\u00030\u0089\u0003H\u0000¢\u0006\u0003\b\u0099\u0003J\u000f\u0010\u009a\u0003\u001a\u00020\fH\u0000¢\u0006\u0003\b\u009b\u0003J\u0012\u0010\u009c\u0003\u001a\u0005\u0018\u00010\u0089\u0003H\u0000¢\u0006\u0003\b\u009d\u0003J\u0019\u0010\u009e\u0003\u001a\u00020\f2\b\u0010\u00ad\u0001\u001a\u00030\u0089\u0003H\u0000¢\u0006\u0003\b\u009f\u0003J\u0010\u0010 \u0003\u001a\u00030\u0090\u0003H\u0000¢\u0006\u0003\b¡\u0003J\u0012\u0010¢\u0003\u001a\u0005\u0018\u00010\u0089\u0003H\u0000¢\u0006\u0003\b£\u0003J\u000f\u0010¤\u0003\u001a\u00020\fH\u0000¢\u0006\u0003\b¥\u0003J\u0019\u0010¦\u0003\u001a\u00020\f2\b\u0010\u00ad\u0001\u001a\u00030\u0089\u0003H\u0000¢\u0006\u0003\b§\u0003J+\u0010¨\u0003\u001a\u00020\f2\u0007\u0010Ì\u0001\u001a\u00020\u00152\u0007\u0010Í\u0001\u001a\u00020\u00152\b\u0010ê\u0002\u001a\u00030Ù\u0002H\u0000¢\u0006\u0003\b©\u0003J\u001d\u0010ª\u0003\u001a\u00020\f2\b\u0010\u00ad\u0001\u001a\u00030\u0089\u0003H\u0080@¢\u0006\u0006\b«\u0003\u0010¬\u0003J%\u0010\u00ad\u0003\u001a\u00020\f2\u0007\u0010Ì\u0001\u001a\u00020\u00152\u0007\u0010Í\u0001\u001a\u00020\u0015H\u0080@¢\u0006\u0006\b®\u0003\u0010Î\u0001J)\u0010¯\u0003\u001a\u00020\f2\u0014\u0010°\u0003\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150Ù\u0001H\u0080@¢\u0006\u0006\b±\u0003\u0010²\u0003JB\u0010³\u0003\u001a\u00020\f2\u001b\u0010´\u0003\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150Ù\u00010\u0082\u00012\u0007\u0010µ\u0001\u001a\u0002002\u0007\u0010µ\u0003\u001a\u00020\fH\u0080@¢\u0006\u0006\b¶\u0003\u0010·\u0003J \u0010¸\u0003\u001a\u00020\f2\u000f\u0010´\u0003\u001a\n\u0012\u0005\u0012\u00030¹\u00030\u0082\u0001H\u0000¢\u0006\u0003\bº\u0003J-\u0010»\u0003\u001a\u00030¼\u00032\u001b\u0010´\u0003\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150Ù\u00010\u0082\u0001H\u0000¢\u0006\u0003\b½\u0003J\u0019\u0010¾\u0003\u001a\u00020\f2\b\u0010\u00ad\u0001\u001a\u00030\u0089\u0003H\u0000¢\u0006\u0003\b¿\u0003J'\u0010À\u0003\u001a\u0004\u0018\u00010\u00152\b\u0010\u00ad\u0001\u001a\u00030\u0089\u00032\u0007\u0010¯\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0006\bÁ\u0003\u0010Â\u0003J,\u0010Ã\u0003\u001a\u0004\u0018\u00010\u00152\u0007\u0010¯\u0001\u001a\u00020\u00122\r\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00020\u00150\u001cH\u0000¢\u0006\u0006\bÄ\u0003\u0010Å\u0003J\"\u0010Æ\u0003\u001a\u00020\f2\b\u0010\u00ad\u0001\u001a\u00030\u0089\u00032\u0007\u0010¯\u0001\u001a\u00020\u0012H\u0000¢\u0006\u0003\bÇ\u0003J6\u0010È\u0003\u001a\u0005\u0018\u00010\u0089\u00032\b\u0010\u00ad\u0001\u001a\u00030\u0089\u00032\u0014\u0010É\u0003\u001a\u000f\u0012\u0005\u0012\u00030\u0089\u0003\u0012\u0004\u0012\u00020\f0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0003\bÊ\u0003J2\u0010Ë\u0003\u001a\u0005\u0018\u00010\u0089\u00032\b\u0010\u00ad\u0001\u001a\u00030\u0089\u00032\u0014\u0010É\u0003\u001a\u000f\u0012\u0005\u0012\u00030\u0089\u0003\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0003\bÌ\u0003J\u0012\u0010Í\u0003\u001a\u0005\u0018\u00010í\u0002H\u0000¢\u0006\u0003\bÎ\u0003J\u0014\u0010Ï\u0003\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0006\bÐ\u0003\u0010Ñ\u0003JB\u0010Ò\u0003\u001a\u0003HÓ\u0003\"\u0005\b\u0000\u0010Ó\u00032%\u0010Ô\u0003\u001a \b\u0001\u0012\u0005\u0012\u00030Ù\u0002\u0012\u000b\u0012\t\u0012\u0005\u0012\u0003HÓ\u00030)\u0012\u0006\u0012\u0004\u0018\u00010+0\u0014H\u0080@¢\u0006\u0006\bÕ\u0003\u0010Ö\u0003R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001e\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0014\u0010\u0010\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010=R&\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DRD\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\r0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010DR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0014\u0010\u001d\u001a\u00020\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\"\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020 0\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010=RF\u0010!\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010DRF\u0010$\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010DR\u0014\u0010%\u001a\u00020&X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NRE\u0010'\u001a1\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b((\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0)\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u0014X\u0080\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bO\u0010DRE\u0010,\u001a1\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b((\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010*0)\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010\u0014X\u0080\u0004¢\u0006\n\n\u0002\u0010P\u001a\u0004\bQ\u0010DRF\u0010-\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\f0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010DR\u0099\u0001\u0010.\u001a\u0084\u0001\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0013\u0012\u001100¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(1\u0012)\u0012'\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0)\u0012\u0006\u0012\u0004\u0018\u00010+0\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(2\u0012\n\u0012\b\u0012\u0004\u0012\u0002030)\u0012\u0006\u0012\u0004\u0018\u00010+0/X\u0080\u0004¢\u0006\n\n\u0002\u0010U\u001a\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010Y\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010AR\u0014\u0010[\u001a\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010XR\u0014\u0010]\u001a\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010XR\u0014\u0010_\u001a\u00020`X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u001c\u0010c\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010h\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010e\"\u0004\bj\u0010gR\u001c\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010m0lX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0019\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010m0q¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR!\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00120u8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bv\u0010wR\u001d\u0010z\u001a\u0004\u0018\u00010\u00128@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b|\u0010y\u001a\u0004\b{\u0010eR\u0015\u0010}\u001a\u00020~X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001R$\u0010¸\u0001\u001a\u0004\u0018\u000100X\u0080\u000e¢\u0006\u0015\n\u0003\u0010½\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u0018\u0010¾\u0001\u001a\u00030¿\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010æ\u0001\u001a\u00030ç\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bè\u0001\u0010é\u0001R\u0018\u0010ñ\u0001\u001a\u00030ò\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bó\u0001\u0010ô\u0001R\u0018\u0010\u0083\u0002\u001a\u00030\u0084\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0016\u0010\u0091\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0002\u0010AR\u0016\u0010\u0094\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0002\u0010AR$\u0010»\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0¼\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b½\u0002\u0010¾\u0002R5\u0010Ä\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00120\u0082\u0001\u0018\u00010Å\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÆ\u0002\u0010Ç\u0002\"\u0006\bÈ\u0002\u0010É\u0002R$\u0010Ï\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120uX\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bÐ\u0002\u0010w\"\u0006\bÑ\u0002\u0010Ò\u0002R\u0018\u0010Ý\u0002\u001a\u00030Þ\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bß\u0002\u0010à\u0002R\u001c\u0010á\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010â\u00020q8F¢\u0006\u0007\u001a\u0005\bã\u0002\u0010sR$\u0010\u0080\u0003\u001a\u0004\u0018\u00010\u0015X\u0080\u000e¢\u0006\u0015\n\u0003\u0010\u0085\u0003\u001a\u0006\b\u0081\u0003\u0010\u0082\u0003\"\u0006\b\u0083\u0003\u0010\u0084\u0003\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Þ\u0003"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "a11y", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "display", "Lcom/wangzan101/mika/cap/phone/display/LazyDisplay;", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "Lcom/wangzan101/mika/cap/phone/display/LazyAgentDisplay;", "clipHeld", "Lkotlin/Function1;", "", "", "clipLock", "Ljava/util/concurrent/locks/Lock;", "checkOtherTasks", "reserve", "", "reserveCopy", "Lkotlin/Function2;", "", "clipSaved", "Lkotlin/ParameterName;", "name", "original", "ours", "handedOver", "Lkotlin/Function0;", "pacing", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing;", "typing", "Lcom/wangzan101/mika/core/cap/phone/TypingPacing;", "beforeOpen", "packageName", "user", "notOpened", "appAccess", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "shareAudioFile", "path", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/media/ShareableFile;", "", "shareImageFile", "appFree", "awaitApp", "Lkotlin/Function5;", "", "timeoutMs", "free", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;Lcom/wangzan101/mika/shell/IMikaShell;Lcom/wangzan101/mika/cap/phone/display/LazyDisplay;Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/locks/Lock;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/cap/phone/GesturePacing;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "getA11y$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "getShell$app_release", "()Lcom/wangzan101/mika/shell/IMikaShell;", "getDisplay$app_release", "()Lcom/wangzan101/mika/cap/phone/display/LazyDisplay;", "getClipHeld$app_release", "()Lkotlin/jvm/functions/Function1;", "getClipLock$app_release", "()Ljava/util/concurrent/locks/Lock;", "getCheckOtherTasks$app_release", "()Z", "getReserve$app_release", "getReserveCopy$app_release", "()Lkotlin/jvm/functions/Function2;", "getClipSaved$app_release", "getHandedOver$app_release", "()Lkotlin/jvm/functions/Function0;", "getPacing$app_release", "()Lcom/wangzan101/mika/core/cap/phone/GesturePacing;", "getTyping$app_release", "getBeforeOpen$app_release", "getNotOpened$app_release", "getAppAccess", "()Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "getShareAudioFile$app_release", "Lkotlin/jvm/functions/Function2;", "getShareImageFile$app_release", "getAppFree$app_release", "getAwaitApp$app_release", "()Lkotlin/jvm/functions/Function5;", "Lkotlin/jvm/functions/Function5;", "displayId", "getDisplayId$app_release", "()I", "hasDisplay", "getHasDisplay$app_release", "screenWidth", "getScreenWidth$app_release", "screenHeight", "getScreenHeight$app_release", "ids", "Lcom/wangzan101/mika/cap/phone/a11y/NodeIds;", "getIds$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/NodeIds;", "targetPackage", "getTargetPackage$app_release", "()Ljava/lang/String;", "setTargetPackage$app_release", "(Ljava/lang/String;)V", "chooserPackage", "getChooserPackage$app_release", "setChooserPackage$app_release", "_target", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$TargetApp;", "get_target$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "target", "Lkotlinx/coroutines/flow/StateFlow;", "getTarget", "()Lkotlinx/coroutines/flow/StateFlow;", "systemPickers", "", "getSystemPickers$app_release", "()Ljava/util/Set;", "systemPickers$delegate", "Lkotlin/Lazy;", "settingsPackage", "getSettingsPackage$app_release", "settingsPackage$delegate", "capture", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenCapture;", "getCapture$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenCapture;", "windows", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "windows$app_release", "read", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;", "read$app_release", "treeHash", "treeHash$app_release", "accessPackages", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureDisplay", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "peek", "smsSnapshot", "register", "smsSnapshot$app_release", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundTaskPackage", "foregroundTaskPackage$app_release", "foregroundApps", "Lkotlinx/coroutines/flow/Flow;", "screenshotPng", "", "frameServable", "frameServable$app_release", "awaitFrameAfter", "startedAt", "awaitFrameAfter$app_release", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readVisibleText", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "waitStable", "awaitChange", "waitFor", "condition", "value", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "containsText", "node", "Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", "text", "containsText$app_release", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "watchEvents", "durationMs", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frameGuardSince", "getFrameGuardSince$app_release", "()Ljava/lang/Long;", "setFrameGuardSince$app_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "actions", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenActions;", "getActions$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenActions;", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapRef", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "swipe", "x1", "y1", "x2", "y2", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "textInput", "Lcom/wangzan101/mika/cap/phone/a11y/TextInput;", "getTextInput$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/TextInput;", "typeText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "keyboardUp", "smsLogin", "Lcom/wangzan101/mika/cap/phone/a11y/SmsLogin;", "getSmsLogin$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/SmsLogin;", "prepareSmsLogin", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", "authorize", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitSmsLogin", "code", "", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;[CLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "smsLoginOutcome", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginOutcome;", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;[CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fillSmsLoginCode", "requestSmsLoginCode", "opening", "Lcom/wangzan101/mika/cap/phone/a11y/AppOpening;", "getOpening$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/AppOpening;", "openApp", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareText", "shareAudio", "canShareAudio", "getCanShareAudio", "shareImage", "canShareImage", "getCanShareImage", "openOwnPage", "intent", "Landroid/content/Intent;", "(Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "action", "uri", "allowedLinkHandler", "allowedLinkHandler$app_release", "linkHandler", "linkHandler$app_release", "hintLinkElsewhere", "top", "expected", "hintLinkElsewhere$app_release", "awaitContent", "listApps", "systemAction", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "(Lcom/wangzan101/mika/core/screen/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hintNotInFront", "hintNotInFront$app_release", "setWheel", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "topWindowPackage", "topWindowPackage$app_release", "chooserOf", "Lcom/wangzan101/mika/core/screen/uistate/LaunchChoice;", "before", "chooserOf$app_release", "systemPickerOf", "systemPickerOf$app_release", "systemPackages", "Ljava/util/concurrent/ConcurrentHashMap;", "getSystemPackages$app_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "isSystemPackage", "pkg", "isSystemPackage$app_release", "appLabel", "appLabel$app_release", "profiles", "", "getProfiles$app_release", "()Ljava/util/Map;", "setProfiles$app_release", "(Ljava/util/Map;)V", "otherProfiles", "readProfiles", "readProfiles$app_release", "appCopies", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "copiedPackages", "getCopiedPackages$app_release", "setCopiedPackages$app_release", "(Ljava/util/Set;)V", "userOf", "task", "userOf$app_release", "verified", "relocatedTo", "fallback", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;", "retryWhenUnchanged", "verified$app_release", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spill", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill;", "getSpill$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill;", "userPick", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$UserPick;", "getUserPick", "awaitUserPick", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult;", "afterUserStep", "r", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clock", "beforeTree", "beforeFrame", "", "awaitChange$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;J[ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "switchedTo", "Lcom/wangzan101/mika/cap/phone/a11y/AppSwitch$Switch;", "switchedTo$app_release", "adoptTargetTask", "adoptTargetTask$app_release", "ok", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Ok;", "changed", "verification", "Lcom/wangzan101/mika/core/screen/uistate/Verification;", "hint", "secret", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Spill;", "inProfile", "ok$app_release", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/Verification;Ljava/lang/String;ZLcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Spill;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestedUser", "getRequestedUser$app_release", "()Ljava/lang/Integer;", "setRequestedUser$app_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "shownCopy", "shownCopy$app_release", "resolve", "Landroid/view/accessibility/AccessibilityNodeInfo;", "resolve$app_release", "unchanged", "entry", "Lcom/wangzan101/mika/cap/phone/a11y/NodeEntry;", "unchanged$app_release", "findField", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field;", "tapToFocus", "findField$app_release", "sameField", "a", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$FieldShape;", "n", "sameField$app_release", "looksLikeInputEntry", "looksLikeInputEntry$app_release", "somethingHoldsInputFocus", "somethingHoldsInputFocus$app_release", "focusedInput", "focusedInput$app_release", "visibleInputTarget", "visibleInputTarget$app_release", "focusedField", "focusedField$app_release", "focusedEditable", "focusedEditable$app_release", "blockedFocusedEditor", "blockedFocusedEditor$app_release", "isClickableTarget", "isClickableTarget$app_release", "clickNodeAt", "clickNodeAt$app_release", "click", "click$app_release", "(Landroid/view/accessibility/AccessibilityNodeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapAt", "tapAt$app_release", "touch", MainScreenWatch.KEY_AT, "touch$app_release", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drag", "points", "bow", "drag$app_release", "(Ljava/util/List;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "injectStroke", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Point;", "injectStroke$app_release", "pathOf", "Landroid/graphics/Path;", "pathOf$app_release", "inWebView", "inWebView$app_release", "inputText", "inputText$app_release", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Ljava/lang/Integer;", "withClipboardText", "withClipboardText$app_release", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Integer;", "setText", "setText$app_release", "ancestorOrSelf", "test", "ancestorOrSelf$app_release", "descendant", "descendant$app_release", "frameSignature", "frameSignature$app_release", "frameBlack", "frameBlack$app_release", "()Ljava/lang/Boolean;", "withEventClock", ExifInterface.GPS_DIRECTION_TRUE, "block", "withEventClock$app_release", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TargetApp", "UserPick", "PickResult", "Field", "FieldShape", "EventClock", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidScreen implements ScreenPort {
    public static final long ALARM_POLL_MS = 150;
    public static final long ALARM_WAIT_MS = 3000;
    public static final long CHECK_CAP_MS = 1500;
    public static final String COPY_NOT_FOUND = "copy_not_found";
    public static final String COPY_NOT_OPENED = "copy_not_opened";
    public static final String EDITOR_NOT_VISIBLE = "editor_not_visible";
    public static final long FOCUS_WAIT_MS = 2000;
    public static final float FULL_SCREEN_SHARE = 0.8f;
    public static final String HINT_COLD_IGNORED = "coldIgnored: app has a task outside Mika's screen, so it was not restarted (that would wipe the user's state there). It was opened as-is; navigate back to its start screen yourself if needed.";
    public static final String HINT_FIELD_REPLACED = "Tapping the field opened a new input in its place (often a separate search page), so the text went into the field that holds focus now. Check which field holds your text before submitting.";
    public static final String HINT_FOCUS_UNCONFIRMED = "The field did not confirm input focus after both focus and tap, so the text was written directly. Trust the readback verification, not the focus state.";
    public static final String HINT_PASTE_BLOCKED = "The clipboard could not be used safely right now. Call hand_to_user so the user can type in this field.";
    public static final String HINT_PASTE_UNAVAILABLE = "This field only receives real input (it needs a paste), but the clipboard could not be used safely, so the text may only be displayed and the app may not have received it. Check that the app reacted (e.g. its save button became enabled) before relying on it; if it did not, call hand_to_user so the user can type it.";
    public static final String HINT_READBACK_FROZEN = "The field keeps reporting the same text, so what was typed could not be read back; but new text containing it appeared on the screen after typing (e.g. suggestions), so the app seems to have received it. Observe to check before submitting.";
    public static final String HINT_SHARE_PICKER = "The system is asking which of the app's share screens to use (the screen lists them). Tap the one the task needs (for a message, the one that sends to a contact or chat); do not share again.";
    public static final String HINT_TAPPED_TO_FOCUS = "The element you gave is not a text field itself, so it was tapped first and the text went into the field that got focus after the tap (often a separate search page). Check which field holds your text before submitting.";
    public static final double IDLE_MIN_AREA = 0.5d;
    public static final int IDLE_MIN_PX = 8;
    public static final long IDLE_SCROLL_MS = 900;
    public static final int IGNORED_EVENTS = 4032384;
    public static final String INPUT_NOT_SENT = "input_not_sent";
    public static final long IN_USE_POLL_MS = 500;
    public static final long IN_USE_RETRY_MS = 3000;
    public static final long LAUNCH_WAIT_MS = 5000;
    public static final int MAX_ANCESTORS = 8;
    public static final int MAX_USER_TAPS = 32;
    public static final String NO_FOCUS = "no_focus";
    public static final long PASTE_MENU_MIN_HOLD_MS = 800;
    public static final long PASTE_MENU_WAIT_MS = 3000;
    public static final String PASTE_UNAVAILABLE = "paste_unavailable";
    public static final long PASTE_WAIT_MS = 1500;
    public static final int PER_USER_RANGE = 100000;
    public static final long PICK_POLL_MS = 300;
    public static final long PICK_READ_MS = 2000;
    public static final long PICK_SLACK_MS = 1000;
    public static final long PICK_WAIT_MS = 3000;
    public static final long POLL_MS = 100;
    public static final long POPUP_SETTLE_MS = 300;
    public static final long QUIET_MS = 500;
    public static final long READBACK_CAP_MS = 800;
    public static final long READBACK_QUIET_MS = 200;
    public static final double SAME_FIELD_SIZE = 0.03d;
    public static final long SECOND_LOOK_CAP_MS = 800;
    public static final long SECOND_LOOK_QUIET_MS = 300;
    public static final long SETTLE_CAP_MS = 2000;
    public static final long SPILL_WINDOW_MS = 6000;
    public static final int SYSTEM_ACTION_REQUEST = 90;
    public static final String TAG = "MikaScreen";
    public static final int TYPE_ATTEMPTS = 2;
    public static final String WEB_VIEW = "android.webkit.WebView";
    public static final long WHEEL_DRAG_MS = 1000;
    public static final long WHEEL_SWIPE_MS = 400;
    private final MutableStateFlow<TargetApp> _target;
    private final ScreenAccessibility a11y;
    private final ScreenActions actions;
    private final AppAccessPolicy appAccess;
    private final Function2<String, Integer, Boolean> appFree;
    private final Function5<String, Integer, Long, Function1<? super Continuation<? super Boolean>, ? extends Object>, Continuation<? super AppWait>, Object> awaitApp;
    private final Function2<String, Integer, Unit> beforeOpen;
    private final ScreenCapture capture;
    private final boolean checkOtherTasks;
    private volatile String chooserPackage;
    private final Function1<Boolean, Unit> clipHeld;
    private final Lock clipLock;
    private final Function2<String, String, Unit> clipSaved;
    private volatile Set<String> copiedPackages;
    private final LazyDisplay<AgentDisplay> display;
    private volatile Long frameGuardSince;
    private final Function0<Boolean> handedOver;
    private final NodeIds ids;
    private final Function2<String, Integer, Unit> notOpened;
    private final AppOpening opening;
    private final GesturePacing pacing;
    private volatile Map<String, ? extends List<String>> profiles;
    private volatile Integer requestedUser;
    private final Function1<String, Boolean> reserve;
    private final Function2<String, Integer, Boolean> reserveCopy;

    /* JADX INFO: renamed from: settingsPackage$delegate, reason: from kotlin metadata */
    private final Lazy settingsPackage;
    private final Function2<String, Continuation<? super ShareableFile>, Object> shareAudioFile;
    private final Function2<String, Continuation<? super ShareableFile>, Object> shareImageFile;
    private final IMikaShell shell;
    private final SmsLogin smsLogin;
    private final ScreenSpill spill;
    private final ConcurrentHashMap<String, Boolean> systemPackages;

    /* JADX INFO: renamed from: systemPickers$delegate, reason: from kotlin metadata */
    private final Lazy systemPickers;
    private final StateFlow<TargetApp> target;
    private volatile String targetPackage;
    private final TextInput textInput;
    private final Function1<String, TypingPacing> typing;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final ActionResult.Failed NO_APP_OPEN = new ActionResult.Failed("no_app_open", null, 2, null);
    private static final ActionResult.Failed IN_USE_BY_OTHER = new ActionResult.Failed(ScreenPortKt.APP_IN_USE_BY_OTHER_TASK, null, 2, null);
    private static final List<String> SEARCH_WORDS = CollectionsKt.listOf((Object[]) new String[]{"搜索", "搜一搜", "查找", "search"});

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$4() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$8(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidScreen(ScreenAccessibility a11y, IMikaShell shell, LazyDisplay<AgentDisplay> display, Function1<? super Boolean, Unit> clipHeld, Lock clipLock, boolean z, Function1<? super String, Boolean> reserve, Function2<? super String, ? super Integer, Boolean> reserveCopy, Function2<? super String, ? super String, Unit> clipSaved, Function0<Boolean> handedOver, GesturePacing pacing, Function1<? super String, TypingPacing> typing, Function2<? super String, ? super Integer, Unit> beforeOpen, Function2<? super String, ? super Integer, Unit> notOpened, AppAccessPolicy appAccess, Function2<? super String, ? super Continuation<? super ShareableFile>, ? extends Object> function2, Function2<? super String, ? super Continuation<? super ShareableFile>, ? extends Object> function3, Function2<? super String, ? super Integer, Boolean> appFree, Function5<? super String, ? super Integer, ? super Long, ? super Function1<? super Continuation<? super Boolean>, ? extends Object>, ? super Continuation<? super AppWait>, ? extends Object> awaitApp) {
        Intrinsics.checkNotNullParameter(a11y, "a11y");
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(clipHeld, "clipHeld");
        Intrinsics.checkNotNullParameter(clipLock, "clipLock");
        Intrinsics.checkNotNullParameter(reserve, "reserve");
        Intrinsics.checkNotNullParameter(reserveCopy, "reserveCopy");
        Intrinsics.checkNotNullParameter(clipSaved, "clipSaved");
        Intrinsics.checkNotNullParameter(handedOver, "handedOver");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(typing, "typing");
        Intrinsics.checkNotNullParameter(beforeOpen, "beforeOpen");
        Intrinsics.checkNotNullParameter(notOpened, "notOpened");
        Intrinsics.checkNotNullParameter(appAccess, "appAccess");
        Intrinsics.checkNotNullParameter(appFree, "appFree");
        Intrinsics.checkNotNullParameter(awaitApp, "awaitApp");
        this.a11y = a11y;
        this.shell = shell;
        this.display = display;
        this.clipHeld = clipHeld;
        this.clipLock = clipLock;
        this.checkOtherTasks = z;
        this.reserve = reserve;
        this.reserveCopy = reserveCopy;
        this.clipSaved = clipSaved;
        this.handedOver = handedOver;
        this.pacing = pacing;
        this.typing = typing;
        this.beforeOpen = beforeOpen;
        this.notOpened = notOpened;
        this.appAccess = appAccess;
        this.shareAudioFile = function2;
        this.shareImageFile = function3;
        this.appFree = appFree;
        this.awaitApp = awaitApp;
        this.ids = new NodeIds(0, 1, null);
        MutableStateFlow<TargetApp> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._target = MutableStateFlow;
        this.target = FlowKt.asStateFlow(MutableStateFlow);
        this.systemPickers = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidScreen.systemPickers_delegate$lambda$9(this.f$0);
            }
        });
        this.settingsPackage = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidScreen.settingsPackage_delegate$lambda$10(this.f$0);
            }
        });
        this.capture = new ScreenCapture(this);
        this.actions = new ScreenActions(this);
        this.textInput = new TextInput(this);
        this.smsLogin = new SmsLogin(this);
        this.opening = new AppOpening(this);
        this.systemPackages = new ConcurrentHashMap<>();
        this.copiedPackages = SetsKt.emptySet();
        this.spill = new ScreenSpill(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        return ScreenPort.DefaultImpls.checkAppAccess(this, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return ScreenPort.DefaultImpls.getAfterTask(this);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        return ScreenPort.DefaultImpls.isProtected(this, continuation);
    }

    /* JADX INFO: renamed from: getA11y$app_release, reason: from getter */
    public final ScreenAccessibility getA11y() {
        return this.a11y;
    }

    /* JADX INFO: renamed from: getShell$app_release, reason: from getter */
    public final IMikaShell getShell() {
        return this.shell;
    }

    public final LazyDisplay<AgentDisplay> getDisplay$app_release() {
        return this.display;
    }

    public /* synthetic */ AndroidScreen(ScreenAccessibility screenAccessibility, IMikaShell iMikaShell, LazyDisplay lazyDisplay, Function1 function1, Lock lock, boolean z, Function1 function2, Function2 function3, Function2 function4, Function0 function0, GesturePacing gesturePacing, Function1 function5, Function2 function6, Function2 function7, AppAccessPolicy appAccessPolicy, Function2 function8, Function2 function9, Function2 function10, Function5 function11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenAccessibility, iMikaShell, lazyDisplay, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidScreen._init_$lambda$0(((Boolean) obj).booleanValue());
            }
        } : function1, (i & 16) != 0 ? new ReentrantLock() : lock, (i & 32) != 0 ? false : z, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AndroidScreen._init_$lambda$1((String) obj));
            }
        } : function2, (i & 128) != 0 ? new Function2() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AndroidScreen._init_$lambda$2((String) obj, ((Integer) obj2).intValue()));
            }
        } : function3, (i & 256) != 0 ? new Function2() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AndroidScreen._init_$lambda$3((String) obj, (String) obj2);
            }
        } : function4, (i & 512) != 0 ? new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen._init_$lambda$4());
            }
        } : function0, (i & 1024) != 0 ? GesturePacing.Companion.human$default(GesturePacing.INSTANCE, null, null, 3, null) : gesturePacing, (i & 2048) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidScreen._init_$lambda$5((String) obj);
            }
        } : function5, (i & 4096) != 0 ? new Function2() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AndroidScreen._init_$lambda$6((String) obj, (Integer) obj2);
            }
        } : function6, (i & 8192) != 0 ? new Function2() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AndroidScreen._init_$lambda$7((String) obj, (Integer) obj2);
            }
        } : function7, (i & 16384) != 0 ? AppAccessPolicy.INSTANCE.getALLOW() : appAccessPolicy, (32768 & i) != 0 ? null : function8, (65536 & i) != 0 ? null : function9, (131072 & i) != 0 ? new Function2() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AndroidScreen._init_$lambda$8((String) obj, (Integer) obj2));
            }
        } : function10, (i & 262144) != 0 ? new AnonymousClass10(null) : function11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(boolean z) {
        return Unit.INSTANCE;
    }

    public final Function1<Boolean, Unit> getClipHeld$app_release() {
        return this.clipHeld;
    }

    /* JADX INFO: renamed from: getClipLock$app_release, reason: from getter */
    public final Lock getClipLock() {
        return this.clipLock;
    }

    /* JADX INFO: renamed from: getCheckOtherTasks$app_release, reason: from getter */
    public final boolean getCheckOtherTasks() {
        return this.checkOtherTasks;
    }

    public final Function1<String, Boolean> getReserve$app_release() {
        return this.reserve;
    }

    public final Function2<String, Integer, Boolean> getReserveCopy$app_release() {
        return this.reserveCopy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, String, Unit> getClipSaved$app_release() {
        return this.clipSaved;
    }

    public final Function0<Boolean> getHandedOver$app_release() {
        return this.handedOver;
    }

    /* JADX INFO: renamed from: getPacing$app_release, reason: from getter */
    public final GesturePacing getPacing() {
        return this.pacing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TypingPacing _init_$lambda$5(String str) {
        return TypingPacing.INSTANCE.getInstant();
    }

    public final Function1<String, TypingPacing> getTyping$app_release() {
        return this.typing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$6(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, Integer, Unit> getBeforeOpen$app_release() {
        return this.beforeOpen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$7(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, Integer, Unit> getNotOpened$app_release() {
        return this.notOpened;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        return this.appAccess;
    }

    public final Function2<String, Continuation<? super ShareableFile>, Object> getShareAudioFile$app_release() {
        return this.shareAudioFile;
    }

    public final Function2<String, Continuation<? super ShareableFile>, Object> getShareImageFile$app_release() {
        return this.shareImageFile;
    }

    public final Function2<String, Integer, Boolean> getAppFree$app_release() {
        return this.appFree;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0002\u001a\u00020\u00052\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "<unused var>", "", "", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$10", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass10 extends SuspendLambda implements Function5<String, Integer, Long, Function1<? super Continuation<? super Boolean>, ? extends Object>, Continuation<? super AppWait>, Object> {
        int label;

        AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(String str, Integer num, Long l, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
            return invoke(str, num, l.longValue(), function1, continuation);
        }

        public final Object invoke(String str, Integer num, long j, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
            return new AnonymousClass10(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return AppWait.Unsupported;
        }
    }

    public final Function5<String, Integer, Long, Function1<? super Continuation<? super Boolean>, ? extends Object>, Continuation<? super AppWait>, Object> getAwaitApp$app_release() {
        return this.awaitApp;
    }

    public final int getDisplayId$app_release() {
        AgentDisplay current = this.display.getCurrent();
        if (current != null) {
            return current.getDisplayId();
        }
        return -1;
    }

    public final boolean getHasDisplay$app_release() {
        return this.display.getCurrent() != null;
    }

    public final int getScreenWidth$app_release() {
        AgentDisplay current = this.display.getCurrent();
        return current != null ? current.getWidth() : this.display.getWidth();
    }

    public final int getScreenHeight$app_release() {
        AgentDisplay current = this.display.getCurrent();
        return current != null ? current.getHeight() : this.display.getHeight();
    }

    /* JADX INFO: renamed from: getIds$app_release, reason: from getter */
    public final NodeIds getIds() {
        return this.ids;
    }

    /* JADX INFO: renamed from: getTargetPackage$app_release, reason: from getter */
    public final String getTargetPackage() {
        return this.targetPackage;
    }

    public final void setTargetPackage$app_release(String str) {
        this.targetPackage = str;
    }

    /* JADX INFO: renamed from: getChooserPackage$app_release, reason: from getter */
    public final String getChooserPackage() {
        return this.chooserPackage;
    }

    public final void setChooserPackage$app_release(String str) {
        this.chooserPackage = str;
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$TargetApp;", "", "packageName", "", "taskId", "", "userId", "<init>", "(Ljava/lang/String;II)V", "getPackageName", "()Ljava/lang/String;", "getTaskId", "()I", "getUserId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TargetApp {
        public static final int $stable = 0;
        private final String packageName;
        private final int taskId;
        private final int userId;

        public static /* synthetic */ TargetApp copy$default(TargetApp targetApp, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = targetApp.packageName;
            }
            if ((i3 & 2) != 0) {
                i = targetApp.taskId;
            }
            if ((i3 & 4) != 0) {
                i2 = targetApp.userId;
            }
            return targetApp.copy(str, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUserId() {
            return this.userId;
        }

        public final TargetApp copy(String packageName, int taskId, int userId) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new TargetApp(packageName, taskId, userId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TargetApp)) {
                return false;
            }
            TargetApp targetApp = (TargetApp) other;
            return Intrinsics.areEqual(this.packageName, targetApp.packageName) && this.taskId == targetApp.taskId && this.userId == targetApp.userId;
        }

        public int hashCode() {
            return (((this.packageName.hashCode() * 31) + Integer.hashCode(this.taskId)) * 31) + Integer.hashCode(this.userId);
        }

        public String toString() {
            return "TargetApp(packageName=" + this.packageName + ", taskId=" + this.taskId + ", userId=" + this.userId + ")";
        }

        public TargetApp(String packageName, int i, int i2) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.packageName = packageName;
            this.taskId = i;
            this.userId = i2;
        }

        public /* synthetic */ TargetApp(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i3 & 4) != 0 ? -1 : i2);
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int getUserId() {
            return this.userId;
        }
    }

    public final MutableStateFlow<TargetApp> get_target$app_release() {
        return this._target;
    }

    public final StateFlow<TargetApp> getTarget() {
        return this.target;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set systemPickers_delegate$lambda$9(AndroidScreen androidScreen) {
        SystemPickers systemPickers = SystemPickers.INSTANCE;
        PackageManager packageManager = androidScreen.a11y.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return systemPickers.resolve(packageManager);
    }

    public final Set<String> getSystemPickers$app_release() {
        return (Set) this.systemPickers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String settingsPackage_delegate$lambda$10(AndroidScreen androidScreen) {
        SystemPickers systemPickers = SystemPickers.INSTANCE;
        PackageManager packageManager = androidScreen.a11y.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return systemPickers.settingsPackage(packageManager);
    }

    public final String getSettingsPackage$app_release() {
        return (String) this.settingsPackage.getValue();
    }

    /* JADX INFO: renamed from: getCapture$app_release, reason: from getter */
    public final ScreenCapture getCapture() {
        return this.capture;
    }

    public final List<AccessibilityWindowInfo> windows$app_release() {
        return this.capture.windows$app_release();
    }

    public final ScreenRead read$app_release() {
        return this.capture.read$app_release();
    }

    public final long treeHash$app_release() {
        return this.capture.treeHash$app_release();
    }

    public final Object accessPackages(Continuation<? super List<String>> continuation) {
        return this.capture.accessPackages(continuation);
    }

    public final Object ensureDisplay(Continuation<? super Unit> continuation) {
        Object objEnsureDisplay = this.capture.ensureDisplay(continuation);
        return objEnsureDisplay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEnsureDisplay : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        return this.capture.snapshot(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        return this.capture.peek(continuation);
    }

    public final Object smsSnapshot$app_release(boolean z, Continuation<? super ScreenSnapshot> continuation) {
        return this.capture.smsSnapshot$app_release(z, continuation);
    }

    public final String foregroundTaskPackage$app_release() {
        return this.capture.foregroundTaskPackage$app_release();
    }

    public final Flow<TargetApp> foregroundApps() {
        return this.capture.foregroundApps();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        return this.capture.screenshotPng(continuation);
    }

    public final boolean frameServable$app_release() {
        return this.capture.frameServable$app_release();
    }

    public final Object awaitFrameAfter$app_release(long j, Continuation<? super Unit> continuation) {
        Object objAwaitFrameAfter$app_release = this.capture.awaitFrameAfter$app_release(j, continuation);
        return objAwaitFrameAfter$app_release == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitFrameAfter$app_release : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        return this.capture.readVisibleText(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        return this.capture.frameGrid(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        return this.capture.checkScreen(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitStable(long j, Continuation<? super Boolean> continuation) {
        return this.capture.waitStable(j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitChange(long j, Continuation<? super Boolean> continuation) {
        return this.capture.awaitChange(j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
        return this.capture.waitFor(str, str2, j, continuation);
    }

    public final boolean containsText$app_release(UiTreeNode node, String text) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.capture.containsText$app_release(node, text);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
        return this.capture.nextEvent(str, str2, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
        return this.capture.watchEvents(str, str2, j, i, continuation);
    }

    /* JADX INFO: renamed from: getFrameGuardSince$app_release, reason: from getter */
    public final Long getFrameGuardSince() {
        return this.frameGuardSince;
    }

    public final void setFrameGuardSince$app_release(Long l) {
        this.frameGuardSince = l;
    }

    /* JADX INFO: renamed from: getActions$app_release, reason: from getter */
    public final ScreenActions getActions() {
        return this.actions;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
        return this.actions.systemCommand(str, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        return this.actions.tapRef(str, str2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        return this.actions.tapXY(i, i2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
        return this.actions.doubleTapRef(str, str2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
        return this.actions.doubleTapXY(i, i2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
        return this.actions.swipe(i, i2, i3, i4, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
        return this.actions.gesture(list, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
        return this.actions.scroll(str, str2, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
        return this.actions.idleScroll(d, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        return this.actions.back(continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object pressKey(int i, Continuation<? super ActionResult> continuation) {
        return this.actions.pressKey(i, continuation);
    }

    /* JADX INFO: renamed from: getTextInput$app_release, reason: from getter */
    public final TextInput getTextInput() {
        return this.textInput;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return this.textInput.typeText$app_release(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
        return this.textInput.clearText$app_release(str, str2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
        return this.textInput.typeAt$app_release(i, i2, str, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
        return this.textInput.clearAt$app_release(i, i2, continuation);
    }

    public final boolean keyboardUp() {
        return this.textInput.keyboardUp();
    }

    /* JADX INFO: renamed from: getSmsLogin$app_release, reason: from getter */
    public final SmsLogin getSmsLogin() {
        return this.smsLogin;
    }

    public final Object prepareSmsLogin(SmsLoginProfile smsLoginProfile, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return this.smsLogin.prepareSmsLogin(smsLoginProfile, function1, continuation);
    }

    public final Object submitSmsLogin(SmsLoginProfile smsLoginProfile, char[] cArr, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return this.smsLogin.submitSmsLogin(smsLoginProfile, cArr, function1, continuation);
    }

    public final Object smsLoginOutcome(SmsLoginProfile smsLoginProfile, char[] cArr, Continuation<? super SmsLoginOutcome> continuation) {
        return this.smsLogin.smsLoginOutcome(smsLoginProfile, cArr, continuation);
    }

    public final Object fillSmsLoginCode(SmsLoginProfile smsLoginProfile, char[] cArr, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return this.smsLogin.fillSmsLoginCode(smsLoginProfile, cArr, function1, continuation);
    }

    public final Object requestSmsLoginCode(SmsLoginProfile smsLoginProfile, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return this.smsLogin.requestSmsLoginCode(smsLoginProfile, function1, continuation);
    }

    /* JADX INFO: renamed from: getOpening$app_release, reason: from getter */
    public final AppOpening getOpening() {
        return this.opening;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
        return this.opening.openApp(str, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
        return this.opening.openAppCopy(str, i, z, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
        return this.opening.awaitAppFree(str, num, j, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
        return this.opening.shareText(str, str2, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return this.opening.shareAudio(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareAudio() {
        return this.opening.getCanShareAudio();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return this.opening.shareImage(str, str2, str3, continuation);
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public boolean getCanShareImage() {
        return this.opening.getCanShareImage();
    }

    public final Object openOwnPage(Intent intent, Continuation<? super ActionResult> continuation) {
        return this.opening.openOwnPage(intent, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$openLink$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$openLink$2", f = "AndroidScreen.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3}, l = {272, 298, 299, 302, 313}, m = "invokeSuspend", n = {"pinned", "expected", "before", "beforeTree", "startedAt", "deadline", "expected", "before", "beforeTree", "startedAt", "expected", "top"}, s = {"L$0", "L$0", "L$1", "J$0", "J$1", "J$2", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1"})
    static final class C08982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $action;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $uri;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AndroidScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08982(String str, AndroidScreen androidScreen, String str2, String str3, Continuation<? super C08982> continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.this$0 = androidScreen;
            this.$action = str2;
            this.$uri = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08982(this.$packageName, this.this$0, this.$action, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:102:0x0206  */
        /* JADX WARN: Code duplicated, block: B:106:0x0241  */
        /* JADX WARN: Code duplicated, block: B:109:0x0250  */
        /* JADX WARN: Code duplicated, block: B:112:0x0275 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x016a  */
        /* JADX WARN: Code duplicated, block: B:75:0x01a5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:76:0x01a6  */
        /* JADX WARN: Code duplicated, block: B:79:0x01b9  */
        /* JADX WARN: Code duplicated, block: B:85:0x01dc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:86:0x01dd  */
        /* JADX WARN: Code duplicated, block: B:89:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:91:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:92:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:94:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:95:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:97:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:98:0x01fb  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0188 -> B:72:0x018b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strAllowedLinkHandler$app_release;
            Object obj2;
            String settingsPackage$app_release;
            long jNanoTime;
            String str;
            long jUptimeMillis;
            String str2;
            long j;
            long j2;
            String str3;
            String str4;
            String str5;
            String strHintLinkElsewhere$app_release;
            Object objOk$app_release$default;
            AndroidScreen androidScreen;
            boolean zAreEqual;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                strAllowedLinkHandler$app_release = this.$packageName;
                if (strAllowedLinkHandler$app_release == null) {
                    strAllowedLinkHandler$app_release = this.this$0.allowedLinkHandler$app_release(this.$action, this.$uri);
                }
                this.L$0 = strAllowedLinkHandler$app_release;
                this.label = 1;
                obj2 = this.this$0.getDisplay$app_release().get(this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    strAllowedLinkHandler$app_release = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj;
                } else if (i == 2) {
                    jUptimeMillis = this.J$2;
                    long j3 = this.J$1;
                    long j4 = this.J$0;
                    str2 = (String) this.L$1;
                    String str6 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str6;
                    j = j4;
                    jNanoTime = j3;
                    if (invokeSuspend$landed(this.this$0, str, str2, j) && SystemClock.uptimeMillis() < jUptimeMillis) {
                        this.L$0 = str;
                        this.L$1 = str2;
                        this.J$0 = j;
                        this.J$1 = jNanoTime;
                        this.J$2 = jUptimeMillis;
                        this.label = 2;
                        if (DelayKt.delay(100L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (invokeSuspend$landed(this.this$0, str, str2, j)) {
                        }
                        this.L$0 = str;
                        this.L$1 = str2;
                        this.J$0 = j;
                        this.J$1 = jNanoTime;
                        this.label = 3;
                        if (this.this$0.waitStable(2000L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = jNanoTime;
                        str3 = ScreenReader.INSTANCE.topPackage(this.this$0.windows$app_release());
                        if (Intrinsics.areEqual(str3, str2)) {
                        }
                        this.L$0 = str;
                        this.L$1 = str3;
                        this.label = 4;
                        if (this.this$0.awaitFrameAfter$app_release(j2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = str3;
                    } else {
                        this.L$0 = str;
                        this.L$1 = str2;
                        this.J$0 = j;
                        this.J$1 = jNanoTime;
                        this.label = 3;
                        if (this.this$0.waitStable(2000L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = jNanoTime;
                        str3 = ScreenReader.INSTANCE.topPackage(this.this$0.windows$app_release());
                        if (Intrinsics.areEqual(str3, str2)) {
                        }
                        this.L$0 = str;
                        this.L$1 = str3;
                        this.label = 4;
                        if (this.this$0.awaitFrameAfter$app_release(j2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = str3;
                    }
                } else {
                    if (i == 3) {
                        j2 = this.J$1;
                        j = this.J$0;
                        str2 = (String) this.L$1;
                        String str7 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str7;
                        str3 = ScreenReader.INSTANCE.topPackage(this.this$0.windows$app_release());
                        if (Intrinsics.areEqual(str3, str2) || this.this$0.treeHash$app_release() != j) {
                            this.L$0 = str;
                            this.L$1 = str3;
                            this.label = 4;
                            if (this.this$0.awaitFrameAfter$app_release(j2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str4 = str3;
                        } else {
                            this.this$0.setFrameGuardSince$app_release(null);
                        }
                        if (str3 != null) {
                            androidScreen = this.this$0;
                            if (str != null) {
                                zAreEqual = Intrinsics.areEqual(str3, str);
                            } else if (androidScreen.getSystemPickers$app_release().contains(str3)) {
                                zAreEqual = false;
                            } else {
                                zAreEqual = true;
                            }
                            if (zAreEqual) {
                                str5 = str3;
                            } else {
                                str5 = null;
                            }
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            if (this.this$0.getCheckOtherTasks()) {
                                this.this$0.getReserve$app_release().invoke(str5);
                            }
                            this.this$0.setTargetPackage$app_release(str5);
                            this.this$0.setRequestedUser$app_release(null);
                            int i2 = this.this$0.getShell().topTaskId(this.this$0.getDisplayId$app_release());
                            this.this$0.get_target$app_release().setValue(new TargetApp(str5, i2, this.this$0.userOf$app_release(i2)));
                        }
                        AndroidScreen androidScreen2 = this.this$0;
                        if (str != null || Intrinsics.areEqual(str3, str)) {
                            strHintLinkElsewhere$app_release = null;
                        } else {
                            strHintLinkElsewhere$app_release = this.this$0.hintLinkElsewhere$app_release(str3, str);
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 5;
                        objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen2, null, null, null, strHintLinkElsewhere$app_release, false, null, null, this, 119, null);
                        if (objOk$app_release$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objOk$app_release$default;
                    }
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    str4 = (String) this.L$1;
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                str3 = str4;
                if (str3 != null) {
                    androidScreen = this.this$0;
                    if (str != null) {
                        zAreEqual = Intrinsics.areEqual(str3, str);
                    } else if (androidScreen.getSystemPickers$app_release().contains(str3)) {
                        zAreEqual = true;
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual) {
                        str5 = str3;
                    } else {
                        str5 = null;
                    }
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    if (this.this$0.getCheckOtherTasks()) {
                        this.this$0.getReserve$app_release().invoke(str5);
                    }
                    this.this$0.setTargetPackage$app_release(str5);
                    this.this$0.setRequestedUser$app_release(null);
                    int i3 = this.this$0.getShell().topTaskId(this.this$0.getDisplayId$app_release());
                    this.this$0.get_target$app_release().setValue(new TargetApp(str5, i3, this.this$0.userOf$app_release(i3)));
                }
                AndroidScreen androidScreen3 = this.this$0;
                if (str != null) {
                    strHintLinkElsewhere$app_release = null;
                } else {
                    strHintLinkElsewhere$app_release = null;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 5;
                objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen3, null, null, null, strHintLinkElsewhere$app_release, false, null, null, this, 119, null);
                if (objOk$app_release$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objOk$app_release$default;
            }
            int displayId = ((AgentDisplay) obj2).getDisplayId();
            if (strAllowedLinkHandler$app_release == null) {
                settingsPackage$app_release = this.this$0.getSettingsPackage$app_release();
                if (this.$action == null) {
                    settingsPackage$app_release = null;
                }
            } else {
                settingsPackage$app_release = strAllowedLinkHandler$app_release;
            }
            if (this.this$0.getCheckOtherTasks() && settingsPackage$app_release != null && !this.this$0.getReserve$app_release().invoke(settingsPackage$app_release).booleanValue()) {
                return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
            }
            String str8 = ScreenReader.INSTANCE.topPackage(this.this$0.windows$app_release());
            long jTreeHash$app_release = this.this$0.treeHash$app_release();
            jNanoTime = System.nanoTime();
            String strLinkHandler$app_release = settingsPackage$app_release == null ? this.this$0.linkHandler$app_release(this.$action, this.$uri) : settingsPackage$app_release;
            if (strLinkHandler$app_release != null) {
                this.this$0.getBeforeOpen$app_release().invoke(strLinkHandler$app_release, null);
            }
            int iStartView = this.this$0.getShell().startView(displayId, this.$action, this.$uri, strAllowedLinkHandler$app_release);
            if (iStartView != 0 && strLinkHandler$app_release != null) {
                this.this$0.getNotOpened$app_release().invoke(strLinkHandler$app_release, null);
            }
            if (iStartView != 0) {
                if (iStartView == 1) {
                    return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                }
                if (iStartView == 5) {
                    return new ActionResult.Failed("link_unresolved", null, 2, null);
                }
                if (iStartView == 6) {
                    return new ActionResult.Failed("invalid_link", null, 2, null);
                }
                if (iStartView == 7) {
                    return AndroidScreen.INSTANCE.getIN_USE_BY_OTHER();
                }
                return new ActionResult.Failed("launch_failed", null, 2, null);
            }
            this.this$0.setFrameGuardSince$app_release(Boxing.boxLong(jNanoTime));
            str = settingsPackage$app_release;
            jUptimeMillis = SystemClock.uptimeMillis() + 5000;
            str2 = str8;
            j = jTreeHash$app_release;
            if (invokeSuspend$landed(this.this$0, str, str2, j)) {
            }
            this.L$0 = str;
            this.L$1 = str2;
            this.J$0 = j;
            this.J$1 = jNanoTime;
            this.label = 3;
            if (this.this$0.waitStable(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = jNanoTime;
            str3 = ScreenReader.INSTANCE.topPackage(this.this$0.windows$app_release());
            if (Intrinsics.areEqual(str3, str2)) {
            }
            this.L$0 = str;
            this.L$1 = str3;
            this.label = 4;
            if (this.this$0.awaitFrameAfter$app_release(j2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str3;
            str3 = str4;
            if (str3 != null) {
                androidScreen = this.this$0;
                if (str != null) {
                    zAreEqual = Intrinsics.areEqual(str3, str);
                } else if (androidScreen.getSystemPickers$app_release().contains(str3)) {
                    zAreEqual = true;
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    str5 = str3;
                } else {
                    str5 = null;
                }
            } else {
                str5 = null;
            }
            if (str5 != null) {
                if (this.this$0.getCheckOtherTasks()) {
                    this.this$0.getReserve$app_release().invoke(str5);
                }
                this.this$0.setTargetPackage$app_release(str5);
                this.this$0.setRequestedUser$app_release(null);
                int i4 = this.this$0.getShell().topTaskId(this.this$0.getDisplayId$app_release());
                this.this$0.get_target$app_release().setValue(new TargetApp(str5, i4, this.this$0.userOf$app_release(i4)));
            }
            AndroidScreen androidScreen4 = this.this$0;
            if (str != null) {
                strHintLinkElsewhere$app_release = null;
            } else {
                strHintLinkElsewhere$app_release = null;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 5;
            objOk$app_release$default = AndroidScreen.ok$app_release$default(androidScreen4, null, null, null, strHintLinkElsewhere$app_release, false, null, null, this, 119, null);
            if (objOk$app_release$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objOk$app_release$default;
        }

        private static final boolean invokeSuspend$landed(AndroidScreen androidScreen, String str, String str2, long j) {
            String str3 = ScreenReader.INSTANCE.topPackage(androidScreen.windows$app_release());
            if (str != null) {
                return Intrinsics.areEqual(str3, str);
            }
            return (str3 == null || (Intrinsics.areEqual(str3, str2) && androidScreen.treeHash$app_release() == j)) ? false : true;
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08982(str3, this, str, str2, null), continuation);
    }

    public final String allowedLinkHandler$app_release(String action, String uri) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        ActivityInfo activityInfo;
        AppAccessDenied appAccessDeniedDenial;
        AppAccessState appAccessStateCurrent = getAppAccess().current();
        if (appAccessStateCurrent.getBlocked().isEmpty()) {
            return null;
        }
        if (action == null) {
            action = "android.intent.action.VIEW";
        }
        Intent intent = new Intent(action);
        if (uri != null) {
            intent.setData(Uri.parse(uri));
        }
        intent.addCategory("android.intent.category.DEFAULT");
        PackageManager packageManager = this.a11y.getPackageManager();
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            List<ResolveInfo> list = listQueryIntentActivities;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(CollectionsKt.distinct(arrayList));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        List list2 = (List) objM9749constructorimpl;
        if (list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (appAccessStateCurrent.denial((String) obj) == null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty() && (appAccessDeniedDenial = appAccessStateCurrent.denial((String) CollectionsKt.first(list2))) != null) {
            throw appAccessDeniedDenial;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            AndroidScreen androidScreen2 = this;
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
            objM9749constructorimpl2 = Result.m9749constructorimpl((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        String str = (String) objM9749constructorimpl2;
        if (str != null) {
            String str2 = arrayList3.contains(str) ? str : null;
            if (str2 != null) {
                return str2;
            }
        }
        return (String) CollectionsKt.first((List) arrayList3);
    }

    public final String linkHandler$app_release(String action, String uri) {
        Object objM9749constructorimpl;
        ActivityInfo activityInfo;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            if (action == null && uri != null) {
                Intent intentAddCategory = new Intent("android.intent.action.VIEW", Uri.parse(uri)).addCategory("android.intent.category.BROWSABLE");
                Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
                ResolveInfo resolveInfoResolveActivity = this.a11y.getPackageManager().resolveActivity(intentAddCategory, 65536);
                objM9749constructorimpl = Result.m9749constructorimpl((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                String str = (String) objM9749constructorimpl;
                if (str == null || getSystemPickers$app_release().contains(str)) {
                    return null;
                }
                return str;
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final String hintLinkElsewhere$app_release(String top, String expected) {
        Intrinsics.checkNotNullParameter(expected, "expected");
        if (top == null) {
            top = "no app yet";
        }
        return "The link opened, but the screen shows " + top + " instead of " + expected + ": a system chooser or a redirect page may have taken it. Observe before acting.";
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$awaitContent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$awaitContent$2", f = "AndroidScreen.kt", i = {0}, l = {354, 355}, m = "invokeSuspend", n = {"deadline"}, s = {"J$0"})
    static final class C08952 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        long J$0;
        int label;

        C08952(Continuation<? super C08952> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08952(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08952) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jUptimeMillis;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    jUptimeMillis = this.J$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(ScreenReader.INSTANCE.topPackage(AndroidScreen.this.windows$app_release()) != null);
            }
            ResultKt.throwOnFailure(obj);
            if (!AndroidScreen.this.getHasDisplay$app_release()) {
                return Boxing.boxBoolean(false);
            }
            jUptimeMillis = SystemClock.uptimeMillis() + 5000;
            while (ScreenReader.INSTANCE.topPackage(AndroidScreen.this.windows$app_release()) == null && SystemClock.uptimeMillis() < jUptimeMillis) {
                this.J$0 = jUptimeMillis;
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.label = 2;
            if (AndroidScreen.this.waitStable(2000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(ScreenReader.INSTANCE.topPackage(AndroidScreen.this.windows$app_release()) != null);
        }
    }

    public final Object awaitContent(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08952(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$listApps$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$listApps$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object> {
        int label;

        C08972(Continuation<? super C08972> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08972(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends String>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Pair<String, String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<String, String>>> continuation) {
            return ((C08972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PackageManager packageManager = AndroidScreen.this.getA11y().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = AndroidScreen.this.getA11y().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            return AndroidScreenKt.launchableApps(packageManager, packageName);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08972(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$systemAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$systemAction$2", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6}, l = {388, 415, 419, StatusLine.HTTP_MISDIRECTED_REQUEST, 427, 437, 437}, m = "invokeSuspend", n = {"$this$withContext", "intent", "pkg", "alarms", "alarmBefore", "$this$withContext", "pkg", "alarms", "alarmBefore", "topBefore", "w", "alarmAfter", "beforeTree", "startedAt", "deadline", "$this$withContext", "pkg", "alarmBefore", "topBefore", "w", "alarmAfter", "beforeTree", "startedAt", "deadline", "$this$withContext", "pkg", "alarmBefore", "topBefore", "w", "alarmAfter", "beforeTree", "startedAt", "$this$withContext", "pkg", "alarmBefore", "w", "alarmAfter", "landed", "showing", "pkg", "alarmBefore", "alarmAfter", "showing", "pkg", "alarmBefore", "alarmAfter", "showing"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class C09012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SystemActionResult>, Object> {
        final /* synthetic */ SystemAction $action;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        long J$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        final /* synthetic */ AndroidScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09012(SystemAction systemAction, AndroidScreen androidScreen, Continuation<? super C09012> continuation) {
            super(2, continuation);
            this.$action = systemAction;
            this.this$0 = androidScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09012 c09012 = new C09012(this.$action, this.this$0, continuation);
            c09012.L$0 = obj;
            return c09012;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SystemActionResult> continuation) {
            return ((C09012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:136:0x0459 A[Catch: all -> 0x046e, TryCatch #5 {all -> 0x046e, blocks: (B:134:0x0455, B:136:0x0459, B:138:0x045f, B:140:0x0469), top: B:249:0x0455 }] */
        /* JADX WARN: Code duplicated, block: B:139:0x0468  */
        /* JADX WARN: Code duplicated, block: B:146:0x047f  */
        /* JADX WARN: Code duplicated, block: B:149:0x0488  */
        /* JADX WARN: Code duplicated, block: B:150:0x048a  */
        /* JADX WARN: Code duplicated, block: B:153:0x0491  */
        /* JADX WARN: Code duplicated, block: B:155:0x04b8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:156:0x04b9  */
        /* JADX WARN: Code duplicated, block: B:249:0x0455 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v5 */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x04b9 -> B:157:0x04c0). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r36) {
            /*
                Method dump skipped, instruction units count: 1764
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.AndroidScreen.C09012.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        private static final String invokeSuspend$top(AndroidScreen androidScreen) {
            return ScreenReader.INSTANCE.topPackage(androidScreen.windows$app_release());
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09012(systemAction, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$bulkCalendarInsert$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$bulkCalendarInsert$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SystemActionResult>, Object> {
        final /* synthetic */ List<SystemAction.AddCalendarEvent> $events;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08962(List<SystemAction.AddCalendarEvent> list, Continuation<? super C08962> continuation) {
            super(2, continuation);
            this.$events = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08962(this.$events, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SystemActionResult> continuation) {
            return ((C08962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return CalendarBulkWriter.INSTANCE.insert(AndroidScreen.this.getA11y(), this.$events);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08962(list, null), continuation);
    }

    public final String hintNotInFront$app_release(String top, String expected) {
        Intrinsics.checkNotNullParameter(expected, "expected");
        if (top == null) {
            top = "no app yet";
        }
        return expected + " took the action, but the screen shows " + top + ". Observe before acting.";
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$setWheel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$setWheel$2", f = "AndroidScreen.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
    static final class C09002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WheelOutcome>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        final /* synthetic */ String $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09002(String str, String str2, String str3, Continuation<? super C09002> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$value = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09002 c09002 = AndroidScreen.this.new C09002(this.$ref, this.$snapshotId, this.$value, continuation);
            c09002.L$0 = obj;
            return c09002;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WheelOutcome> continuation) {
            return ((C09002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (!AndroidScreen.this.getHasDisplay$app_release()) {
                    return new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "no_app_open", null, 64, null);
                }
                Pair<AccessibilityNodeInfo, String> pairResolve$app_release = AndroidScreen.this.resolve$app_release(this.$ref, this.$snapshotId);
                if (pairResolve$app_release == null) {
                    return new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "ref_expired", null, 64, null);
                }
                AccessibilityNodeInfo accessibilityNodeInfoComponent1 = pairResolve$app_release.component1();
                int screenWidth$app_release = AndroidScreen.this.getScreenWidth$app_release();
                int screenHeight$app_release = AndroidScreen.this.getScreenHeight$app_release();
                AndroidScreen$setWheel$2$driver$1 androidScreen$setWheel$2$driver$1 = new AndroidScreen$setWheel$2$driver$1(AndroidScreen.this, null);
                AndroidScreen$setWheel$2$driver$2 androidScreen$setWheel$2$driver$2 = new AndroidScreen$setWheel$2$driver$2(AndroidScreen.this, null);
                AndroidScreen$setWheel$2$driver$3 androidScreen$setWheel$2$driver$3 = new AndroidScreen$setWheel$2$driver$3(AndroidScreen.this, null);
                final AndroidScreen androidScreen = AndroidScreen.this;
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$setWheel$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(AndroidScreen.C09002.invokeSuspend$lambda$0(androidScreen));
                    }
                };
                final AndroidScreen androidScreen2 = AndroidScreen.this;
                this.label = 1;
                obj = new WheelDriver(screenWidth$app_release, screenHeight$app_release, androidScreen$setWheel$2$driver$1, androidScreen$setWheel$2$driver$2, androidScreen$setWheel$2$driver$3, function0, new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$setWheel$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(AndroidScreen.C09002.invokeSuspend$lambda$2(coroutineScope, androidScreen2));
                    }
                }).set(accessibilityNodeInfoComponent1, this.$value, this);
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(AndroidScreen androidScreen) {
            return androidScreen.getTextInput().imeBox$app_release() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2(CoroutineScope coroutineScope, AndroidScreen androidScreen) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(androidScreen.getShell().injectKey(androidScreen.getDisplayId$app_release(), 4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09002(str, str2, str3, null), continuation);
    }

    public final String topWindowPackage$app_release() {
        String string;
        CharSequence packageName;
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(windows$app_release()).iterator();
        do {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it.next()).getRoot();
            if (root != null && (packageName = root.getPackageName()) != null) {
                string = packageName.toString();
            }
        } while (string == null);
        return string;
    }

    public final LaunchChoice chooserOf$app_release(String packageName, String before) {
        Object next;
        AccessibilityNodeInfo root;
        CharSequence packageName2;
        String string;
        String strAppLabel$app_release;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(windows$app_release()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AccessibilityWindowInfo) next).getRoot() == null);
        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
        if (accessibilityWindowInfo == null || (root = accessibilityWindowInfo.getRoot()) == null || (packageName2 = root.getPackageName()) == null || (string = packageName2.toString()) == null || Intrinsics.areEqual(string, packageName) || Intrinsics.areEqual(string, before) || !isSystemPackage$app_release(string) || (strAppLabel$app_release = appLabel$app_release(packageName)) == null) {
            return null;
        }
        List<NodeEntry> entries = ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), getScreenWidth$app_release(), getScreenHeight$app_release()).getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<T> it2 = entries.iterator();
        while (it2.hasNext()) {
            arrayList.add(((NodeEntry) it2.next()).getElement());
        }
        ArrayList arrayList2 = arrayList;
        LaunchChooser launchChooser = LaunchChooser.INSTANCE;
        Map<String, ? extends List<String>> map = this.profiles;
        List<String> listEmptyList = map != null ? map.get(packageName) : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<ChoiceOption> listOptions = launchChooser.options(strAppLabel$app_release, arrayList2, listEmptyList);
        if (listOptions == null) {
            return null;
        }
        return new LaunchChoice(string, listOptions);
    }

    public final String systemPickerOf$app_release(String packageName, String before) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String str = topWindowPackage$app_release();
        if (str == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, packageName) || Intrinsics.areEqual(str, before) || !isSystemPackage$app_release(str)) {
            return null;
        }
        return str;
    }

    public final ConcurrentHashMap<String, Boolean> getSystemPackages$app_release() {
        return this.systemPackages;
    }

    public final boolean isSystemPackage$app_release(String pkg) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (getSystemPickers$app_release().contains(pkg)) {
            return true;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.systemPackages;
        Boolean bool = concurrentHashMap.get(pkg);
        if (bool == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidScreen androidScreen = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.a11y.getPackageManager().getApplicationInfo(pkg, 0).flags));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Integer num = (Integer) objM9749constructorimpl;
            if (num != null) {
                zBooleanValue = (num.intValue() & 129) != 0;
            } else {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    AndroidScreen androidScreen2 = this;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(Boolean.valueOf(this.shell.isSystemPackage(pkg)));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                    objM9749constructorimpl2 = false;
                }
                zBooleanValue = ((Boolean) objM9749constructorimpl2).booleanValue();
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            Boolean boolPutIfAbsent = concurrentHashMap.putIfAbsent(pkg, boolValueOf);
            bool = boolPutIfAbsent == null ? boolValueOf : boolPutIfAbsent;
        }
        return bool.booleanValue();
    }

    public final String appLabel$app_release(String pkg) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            PackageManager packageManager = this.a11y.getPackageManager();
            objM9749constructorimpl = Result.m9749constructorimpl(packageManager.getApplicationLabel(packageManager.getApplicationInfo(pkg, 0)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final Map<String, List<String>> getProfiles$app_release() {
        return this.profiles;
    }

    public final void setProfiles$app_release(Map<String, ? extends List<String>> map) {
        this.profiles = map;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$otherProfiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$otherProfiles$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08992 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends List<? extends String>>>, Object> {
        int label;

        C08992(Continuation<? super C08992> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08992(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends List<? extends String>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, ? extends List<String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends List<String>>> continuation) {
            return ((C08992) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, List<String>> profiles$app_release = AndroidScreen.this.getProfiles$app_release();
            if (profiles$app_release != null) {
                return profiles$app_release;
            }
            Map<String, List<String>> profiles$app_release2 = AndroidScreen.this.readProfiles$app_release();
            if (profiles$app_release2 != null) {
                AndroidScreen.this.setProfiles$app_release(profiles$app_release2);
            } else {
                profiles$app_release2 = null;
            }
            return profiles$app_release2 == null ? MapsKt.emptyMap() : profiles$app_release2;
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08992(null), continuation);
    }

    public final Map<String, List<String>> readProfiles$app_release() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        int myUser = INSTANCE.getMyUser();
        AppProfiles appProfiles = AppProfiles.INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.shell.listUsers());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            return null;
        }
        List<UserProfile> users = appProfiles.parseUsers(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : users) {
            UserProfile userProfile = (UserProfile) obj;
            if (userProfile.getId() != myUser && userProfile.getRunning()) {
                arrayList.add(obj);
            }
        }
        AppProfiles appProfiles2 = AppProfiles.INSTANCE;
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj2 : arrayList2) {
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            UserProfile userProfile2 = (UserProfile) obj2;
            AppProfiles appProfiles3 = AppProfiles.INSTANCE;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                AndroidScreen androidScreen2 = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl(this.shell.listPackages(userProfile2.getId()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            String str2 = (String) objM9749constructorimpl2;
            if (str2 == null) {
                return null;
            }
            linkedHashMap2.put(obj2, appProfiles3.parsePackages(str2));
        }
        return appProfiles2.alsoIn(linkedHashMap);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$appCopies$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$appCopies$2", f = "AndroidScreen.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AppCopy>>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AndroidScreen.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AppCopy>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<AppCopy>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<AppCopy>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            AppCopyReader appCopyReader;
            IMikaShell iMikaShell;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AndroidScreen androidScreen = AndroidScreen.this;
                    Result.Companion companion = Result.INSTANCE;
                    AppCopyReader appCopyReader2 = AppCopyReader.INSTANCE;
                    IMikaShell shell = androidScreen.getShell();
                    this.L$0 = shell;
                    this.L$1 = appCopyReader2;
                    this.label = 1;
                    obj = androidScreen.listApps(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    appCopyReader = appCopyReader2;
                    iMikaShell = shell;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    appCopyReader = (AppCopyReader) this.L$1;
                    iMikaShell = (IMikaShell) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(appCopyReader.read(iMikaShell, (List) obj));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            List listEmptyList = (List) objM9749constructorimpl;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            AndroidScreen androidScreen2 = AndroidScreen.this;
            Set<String> copiedPackages$app_release = androidScreen2.getCopiedPackages$app_release();
            List list = listEmptyList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AppCopy) it.next()).getPackageName());
            }
            androidScreen2.setCopiedPackages$app_release(SetsKt.plus((Set) copiedPackages$app_release, (Iterable) arrayList));
            return listEmptyList;
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    public final Set<String> getCopiedPackages$app_release() {
        return this.copiedPackages;
    }

    public final void setCopiedPackages$app_release(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.copiedPackages = set;
    }

    public final int userOf$app_release(int task) {
        Object objM9749constructorimpl;
        if (task < 0) {
            return -1;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.shell.userOfTask(task)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        return ((Number) objM9749constructorimpl).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object verified$app_release$default(AndroidScreen androidScreen, String str, Function2 function2, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
        String str2 = (i & 1) != 0 ? null : str;
        Function2 function3 = (i & 2) != 0 ? null : function2;
        if ((i & 4) != 0) {
            z = true;
        }
        return androidScreen.verified$app_release(str2, function3, z, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x013b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0150 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:53:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x016c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:64:0x0186  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa A[PHI: r0
  0x01aa: PHI (r0v31 java.lang.Object) = (r0v28 java.lang.Object), (r0v1 java.lang.Object) binds: [B:67:0x01a7, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final Object verified$app_release(String str, Function2<? super EventClock, ? super Continuation<? super Boolean>, ? extends Object> function2, boolean z, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super ActionResult> continuation) {
        AndroidScreen$verified$1 androidScreen$verified$1;
        String str2;
        Function2<? super EventClock, ? super Continuation<? super Boolean>, ? extends Object> function3;
        Function1<? super Continuation<? super Boolean>, ? extends Object> function4;
        boolean z2;
        int i;
        ?? r1;
        Object obj;
        ScreenSpill.Watch watch;
        String str3;
        Boolean bool;
        boolean zBooleanValue;
        Object objAdoptFromAdopted$app_release;
        boolean z3;
        String str4;
        ScreenSpill.Watch watch2;
        ?? r2;
        String str5;
        Object objTakeSpill$app_release;
        String str6;
        String str7;
        ?? r3;
        ScreenSpill.Spill spill;
        boolean z4;
        boolean z5;
        Object obj2;
        OpenedElsewhere opened;
        if (continuation instanceof AndroidScreen$verified$1) {
            androidScreen$verified$1 = (AndroidScreen$verified$1) continuation;
            if ((androidScreen$verified$1.label & Integer.MIN_VALUE) != 0) {
                androidScreen$verified$1.label -= Integer.MIN_VALUE;
            } else {
                androidScreen$verified$1 = new AndroidScreen$verified$1(this, continuation);
            }
        } else {
            androidScreen$verified$1 = new AndroidScreen$verified$1(this, continuation);
        }
        AndroidScreen$verified$1 androidScreen$verified$2 = androidScreen$verified$1;
        Object objLateSpill$app_release = androidScreen$verified$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = androidScreen$verified$2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z2 = androidScreen$verified$2.Z$0;
                function4 = (Function1) androidScreen$verified$2.L$2;
                Function2<? super EventClock, ? super Continuation<? super Boolean>, ? extends Object> function5 = (Function2) androidScreen$verified$2.L$1;
                String str8 = (String) androidScreen$verified$2.L$0;
                ResultKt.throwOnFailure(objLateSpill$app_release);
                function3 = function5;
                str2 = str8;
            } else if (i2 == 2) {
                ScreenSpill.Watch watch3 = (ScreenSpill.Watch) androidScreen$verified$2.L$1;
                String str9 = (String) androidScreen$verified$2.L$0;
                ResultKt.throwOnFailure(objLateSpill$app_release);
                str3 = str9;
                obj = coroutine_suspended;
                watch = watch3;
                r1 = 0;
                i = 2;
                bool = (Boolean) objLateSpill$app_release;
                if (bool != null) {
                    return new ActionResult.Failed("action_failed", r1, i, r1);
                }
                zBooleanValue = bool.booleanValue();
                ScreenSpill screenSpill = this.spill;
                androidScreen$verified$2.L$0 = str3;
                androidScreen$verified$2.L$1 = watch;
                androidScreen$verified$2.Z$0 = zBooleanValue;
                androidScreen$verified$2.label = 3;
                objAdoptFromAdopted$app_release = screenSpill.adoptFromAdopted$app_release(watch, androidScreen$verified$2);
                if (objAdoptFromAdopted$app_release == obj) {
                    return obj;
                }
                ScreenSpill.Watch watch4 = watch;
                z3 = zBooleanValue;
                objLateSpill$app_release = objAdoptFromAdopted$app_release;
                str4 = str3;
                watch2 = watch4;
                r2 = r1;
                str5 = (String) objLateSpill$app_release;
                ScreenSpill screenSpill2 = this.spill;
                androidScreen$verified$2.L$0 = str4;
                androidScreen$verified$2.L$1 = str5;
                androidScreen$verified$2.Z$0 = z3;
                androidScreen$verified$2.label = 4;
                objTakeSpill$app_release = screenSpill2.takeSpill$app_release(watch2, androidScreen$verified$2);
                if (objTakeSpill$app_release == obj) {
                    return obj;
                }
                str6 = str5;
                objLateSpill$app_release = objTakeSpill$app_release;
                str7 = str4;
                r3 = r2;
                spill = (ScreenSpill.Spill) objLateSpill$app_release;
                if (z3) {
                    z4 = true;
                } else {
                    if (spill != null) {
                        z4 = true;
                        if (opened.getPulledBack()) {
                        }
                        Boolean boolBoxBoolean = Boxing.boxBoolean(z5);
                        androidScreen$verified$2.L$0 = r3;
                        androidScreen$verified$2.L$1 = r3;
                        androidScreen$verified$2.label = 5;
                        obj2 = obj;
                        objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                        if (objLateSpill$app_release == obj2) {
                            return obj2;
                        }
                    }
                    z5 = false;
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(z5);
                    androidScreen$verified$2.L$0 = r3;
                    androidScreen$verified$2.L$1 = r3;
                    androidScreen$verified$2.label = 5;
                    obj2 = obj;
                    objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean2, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                    if (objLateSpill$app_release == obj2) {
                        return obj2;
                    }
                }
                z5 = z4;
                Boolean boolBoxBoolean3 = Boxing.boxBoolean(z5);
                androidScreen$verified$2.L$0 = r3;
                androidScreen$verified$2.L$1 = r3;
                androidScreen$verified$2.label = 5;
                obj2 = obj;
                objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean3, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                if (objLateSpill$app_release == obj2) {
                    return obj2;
                }
            } else if (i2 == 3) {
                boolean z6 = androidScreen$verified$2.Z$0;
                ScreenSpill.Watch watch5 = (ScreenSpill.Watch) androidScreen$verified$2.L$1;
                String str10 = (String) androidScreen$verified$2.L$0;
                ResultKt.throwOnFailure(objLateSpill$app_release);
                str4 = str10;
                obj = coroutine_suspended;
                watch2 = watch5;
                z3 = z6;
                r2 = 0;
                str5 = (String) objLateSpill$app_release;
                ScreenSpill screenSpill3 = this.spill;
                androidScreen$verified$2.L$0 = str4;
                androidScreen$verified$2.L$1 = str5;
                androidScreen$verified$2.Z$0 = z3;
                androidScreen$verified$2.label = 4;
                objTakeSpill$app_release = screenSpill3.takeSpill$app_release(watch2, androidScreen$verified$2);
                if (objTakeSpill$app_release == obj) {
                    return obj;
                }
                str6 = str5;
                objLateSpill$app_release = objTakeSpill$app_release;
                str7 = str4;
                r3 = r2;
                spill = (ScreenSpill.Spill) objLateSpill$app_release;
                if (z3) {
                    if (spill != null) {
                        z4 = true;
                        if (opened.getPulledBack()) {
                        }
                        Boolean boolBoxBoolean4 = Boxing.boxBoolean(z5);
                        androidScreen$verified$2.L$0 = r3;
                        androidScreen$verified$2.L$1 = r3;
                        androidScreen$verified$2.label = 5;
                        obj2 = obj;
                        objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean4, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                        if (objLateSpill$app_release == obj2) {
                            return obj2;
                        }
                    }
                    z5 = false;
                    Boolean boolBoxBoolean5 = Boxing.boxBoolean(z5);
                    androidScreen$verified$2.L$0 = r3;
                    androidScreen$verified$2.L$1 = r3;
                    androidScreen$verified$2.label = 5;
                    obj2 = obj;
                    objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean5, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                    if (objLateSpill$app_release == obj2) {
                        return obj2;
                    }
                } else {
                    z4 = true;
                }
                z5 = z4;
                Boolean boolBoxBoolean6 = Boxing.boxBoolean(z5);
                androidScreen$verified$2.L$0 = r3;
                androidScreen$verified$2.L$1 = r3;
                androidScreen$verified$2.label = 5;
                obj2 = obj;
                objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean6, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                if (objLateSpill$app_release == obj2) {
                    return obj2;
                }
            } else if (i2 == 4) {
                boolean z7 = androidScreen$verified$2.Z$0;
                String str11 = (String) androidScreen$verified$2.L$1;
                str7 = (String) androidScreen$verified$2.L$0;
                ResultKt.throwOnFailure(objLateSpill$app_release);
                obj = coroutine_suspended;
                z3 = z7;
                r3 = 0;
                str6 = str11;
                spill = (ScreenSpill.Spill) objLateSpill$app_release;
                if (z3) {
                    if (spill != null && (opened = spill.getOpened()) != null) {
                        z4 = true;
                        if (opened.getPulledBack()) {
                        }
                        Boolean boolBoxBoolean7 = Boxing.boxBoolean(z5);
                        androidScreen$verified$2.L$0 = r3;
                        androidScreen$verified$2.L$1 = r3;
                        androidScreen$verified$2.label = 5;
                        obj2 = obj;
                        objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean7, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                        if (objLateSpill$app_release == obj2) {
                            return obj2;
                        }
                    }
                    z5 = false;
                    Boolean boolBoxBoolean8 = Boxing.boxBoolean(z5);
                    androidScreen$verified$2.L$0 = r3;
                    androidScreen$verified$2.L$1 = r3;
                    androidScreen$verified$2.label = 5;
                    obj2 = obj;
                    objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean8, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                    if (objLateSpill$app_release == obj2) {
                        return obj2;
                    }
                } else {
                    z4 = true;
                }
                z5 = z4;
                Boolean boolBoxBoolean9 = Boxing.boxBoolean(z5);
                androidScreen$verified$2.L$0 = r3;
                androidScreen$verified$2.L$1 = r3;
                androidScreen$verified$2.label = 5;
                obj2 = obj;
                objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean9, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                if (objLateSpill$app_release == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLateSpill$app_release);
            }
            return objLateSpill$app_release;
        }
        ResultKt.throwOnFailure(objLateSpill$app_release);
        ScreenSpill screenSpill4 = this.spill;
        androidScreen$verified$2.L$0 = str;
        androidScreen$verified$2.L$1 = function2;
        androidScreen$verified$2.L$2 = function1;
        androidScreen$verified$2.Z$0 = z;
        androidScreen$verified$2.label = 1;
        objLateSpill$app_release = screenSpill4.lateSpill$app_release(androidScreen$verified$2);
        if (objLateSpill$app_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        function3 = function2;
        function4 = function1;
        z2 = z;
        ScreenSpill.Spill spill2 = (ScreenSpill.Spill) objLateSpill$app_release;
        if (spill2 != null) {
            return new ActionResult.Failed("opened_elsewhere", this.spill.hintLateSpill$app_release(spill2.getOpened()));
        }
        long jTreeHash$app_release = treeHash$app_release();
        int[] iArrFrameSignature$app_release = frameSignature$app_release();
        Function2<? super EventClock, ? super Continuation<? super Boolean>, ? extends Object> function6 = (function3 == null || !z2) ? null : function3;
        String str12 = function6 != null ? ScreenReader.INSTANCE.topPackage(windows$app_release()) : null;
        Rect rectImeBounds$app_release = function6 != null ? this.textInput.imeBounds$app_release() : null;
        ScreenSpill.Watch watchArmSpillWatch$app_release = this.spill.armSpillWatch$app_release();
        String str13 = str2;
        i = 2;
        AndroidScreen$verified$changed$1 androidScreen$verified$changed$1 = new AndroidScreen$verified$changed$1(function4, function6, this, jTreeHash$app_release, iArrFrameSignature$app_release, function3, str12, rectImeBounds$app_release, null);
        androidScreen$verified$2.L$0 = str13;
        androidScreen$verified$2.L$1 = watchArmSpillWatch$app_release;
        r1 = 0;
        androidScreen$verified$2.L$2 = null;
        androidScreen$verified$2.label = 2;
        objLateSpill$app_release = withEventClock$app_release(androidScreen$verified$changed$1, androidScreen$verified$2);
        obj = coroutine_suspended;
        if (objLateSpill$app_release == obj) {
            return obj;
        }
        watch = watchArmSpillWatch$app_release;
        str3 = str13;
        bool = (Boolean) objLateSpill$app_release;
        if (bool != null) {
            return new ActionResult.Failed("action_failed", r1, i, r1);
        }
        zBooleanValue = bool.booleanValue();
        ScreenSpill screenSpill5 = this.spill;
        androidScreen$verified$2.L$0 = str3;
        androidScreen$verified$2.L$1 = watch;
        androidScreen$verified$2.Z$0 = zBooleanValue;
        androidScreen$verified$2.label = 3;
        objAdoptFromAdopted$app_release = screenSpill5.adoptFromAdopted$app_release(watch, androidScreen$verified$2);
        if (objAdoptFromAdopted$app_release == obj) {
            return obj;
        }
        ScreenSpill.Watch watch6 = watch;
        z3 = zBooleanValue;
        objLateSpill$app_release = objAdoptFromAdopted$app_release;
        str4 = str3;
        watch2 = watch6;
        r2 = r1;
        str5 = (String) objLateSpill$app_release;
        ScreenSpill screenSpill6 = this.spill;
        androidScreen$verified$2.L$0 = str4;
        androidScreen$verified$2.L$1 = str5;
        androidScreen$verified$2.Z$0 = z3;
        androidScreen$verified$2.label = 4;
        objTakeSpill$app_release = screenSpill6.takeSpill$app_release(watch2, androidScreen$verified$2);
        if (objTakeSpill$app_release == obj) {
            return obj;
        }
        str6 = str5;
        objLateSpill$app_release = objTakeSpill$app_release;
        str7 = str4;
        r3 = r2;
        spill = (ScreenSpill.Spill) objLateSpill$app_release;
        if (z3) {
            if (spill != null) {
                z4 = true;
                if (opened.getPulledBack()) {
                }
                Boolean boolBoxBoolean10 = Boxing.boxBoolean(z5);
                androidScreen$verified$2.L$0 = r3;
                androidScreen$verified$2.L$1 = r3;
                androidScreen$verified$2.label = 5;
                obj2 = obj;
                objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean10, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
                if (objLateSpill$app_release == obj2) {
                    return obj2;
                }
                return objLateSpill$app_release;
            }
            z5 = false;
            Boolean boolBoxBoolean11 = Boxing.boxBoolean(z5);
            androidScreen$verified$2.L$0 = r3;
            androidScreen$verified$2.L$1 = r3;
            androidScreen$verified$2.label = 5;
            obj2 = obj;
            objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean11, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
            if (objLateSpill$app_release == obj2) {
                return obj2;
            }
            return objLateSpill$app_release;
        }
        z4 = true;
        z5 = z4;
        Boolean boolBoxBoolean12 = Boxing.boxBoolean(z5);
        androidScreen$verified$2.L$0 = r3;
        androidScreen$verified$2.L$1 = r3;
        androidScreen$verified$2.label = 5;
        obj2 = obj;
        objLateSpill$app_release = ok$app_release$default(this, boolBoxBoolean12, str7, null, null, false, spill, str6, androidScreen$verified$2, 28, null);
        if (objLateSpill$app_release == obj2) {
            return obj2;
        }
        return objLateSpill$app_release;
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$UserPick;", "", "taskId", "", "packageName", "", KnowledgeIndex.APP, "topBefore", "agentTop", "since", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIJ)V", "getTaskId", "()I", "getPackageName", "()Ljava/lang/String;", "getApp", "getTopBefore", "getAgentTop", "getSince", "()J", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPick {
        public static final int $stable = 0;
        private final int agentTop;
        private final String app;
        private final String packageName;
        private final long since;
        private final int taskId;
        private final int topBefore;

        public UserPick(int i, String packageName, String str, int i2, int i3, long j) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.taskId = i;
            this.packageName = packageName;
            this.app = str;
            this.topBefore = i2;
            this.agentTop = i3;
            this.since = j;
        }

        public final int getAgentTop() {
            return this.agentTop;
        }

        public final String getApp() {
            return this.app;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final long getSince() {
            return this.since;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int getTopBefore() {
            return this.topBefore;
        }
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult;", "", "Settled", "NeedsUser", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$Settled;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PickResult {

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$Settled;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Settled implements PickResult {
            public static final int $stable = 0;
            public static final Settled INSTANCE = new Settled();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Settled)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1704017683;
            }

            public String toString() {
                return "Settled";
            }

            private Settled() {
            }
        }

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult;", "taskId", "", "packageName", "", KnowledgeIndex.APP, "userId", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getTaskId", "()I", "getPackageName", "()Ljava/lang/String;", "getApp", "getUserId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NeedsUser implements PickResult {
            public static final int $stable = 0;
            private final String app;
            private final String packageName;
            private final int taskId;
            private final int userId;

            public NeedsUser(int i, String packageName, String str, int i2) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                this.taskId = i;
                this.packageName = packageName;
                this.app = str;
                this.userId = i2;
            }

            public final String getApp() {
                return this.app;
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final int getTaskId() {
                return this.taskId;
            }

            public final int getUserId() {
                return this.userId;
            }
        }
    }

    /* JADX INFO: renamed from: getSpill$app_release, reason: from getter */
    public final ScreenSpill getSpill() {
        return this.spill;
    }

    public final StateFlow<UserPick> getUserPick() {
        return this.spill.getUserPick$app_release();
    }

    public final Object awaitUserPick(Continuation<? super PickResult> continuation) {
        return this.spill.awaitUserPick(continuation);
    }

    public final Object afterUserStep(PickResult.NeedsUser needsUser, Continuation<? super Unit> continuation) {
        Object objAfterUserStep = this.spill.afterUserStep(needsUser, continuation);
        return objAfterUserStep == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAfterUserStep : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object awaitChange$app_release$default(AndroidScreen androidScreen, EventClock eventClock, long j, int[] iArr, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return androidScreen.awaitChange$app_release(eventClock, j, iArr, function1, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$awaitChange$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.uptimeMillis());
        }
    }

    public final Object awaitChange$app_release(EventClock eventClock, final long j, int[] iArr, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super Boolean> continuation) {
        return ChangeWait.INSTANCE.awaitStableChange(AnonymousClass3.INSTANCE, new AnonymousClass4(null), new AnonymousClass5(this), new AnonymousClass6(eventClock), new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen.awaitChange$lambda$38(this.f$0, j));
            }
        }, iArr, function1, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$awaitChange$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen$awaitChange$4", f = "AndroidScreen.kt", i = {}, l = {615}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.J$0 = ((Number) obj).longValue();
            return anonymousClass4;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.J$0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$awaitChange$5, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<int[]> {
        AnonymousClass5(Object obj) {
            super(0, obj, AndroidScreen.class, "frameSignature", "frameSignature$app_release()[I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return ((AndroidScreen) this.receiver).frameSignature$app_release();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$awaitChange$6, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function0<Long> {
        AnonymousClass6(Object obj) {
            super(0, obj, EventClock.class, "quietForMs", "quietForMs()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((EventClock) this.receiver).quietForMs());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean awaitChange$lambda$38(AndroidScreen androidScreen, long j) {
        return androidScreen.treeHash$app_release() != j;
    }

    public final AppSwitch.Switch switchedTo$app_release() {
        Set<String> systemPickers$app_release;
        final TargetApp value = this._target.getValue();
        AppSwitch appSwitch = AppSwitch.INSTANCE;
        String str = this.targetPackage;
        String str2 = ScreenReader.INSTANCE.topPackage(windows$app_release());
        Function0<Boolean> function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen.switchedTo$lambda$40(this.f$0, value));
            }
        };
        String str3 = this.chooserPackage;
        if (str3 == null || (systemPickers$app_release = SetsKt.plus(getSystemPickers$app_release(), str3)) == null) {
            systemPickers$app_release = getSystemPickers$app_release();
        }
        return appSwitch.switchedTo(str, str2, function0, systemPickers$app_release, new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AndroidScreen.switchedTo$lambda$42(this.f$0, (String) obj));
            }
        }, new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen.switchedTo$lambda$46(value, this));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchedTo$lambda$40(AndroidScreen androidScreen, TargetApp targetApp) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(androidScreen.shell.topTaskId(androidScreen.getDisplayId$app_release())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        int iIntValue = ((Number) objM9749constructorimpl).intValue();
        return iIntValue >= 0 && ((targetApp != null && targetApp.getTaskId() == iIntValue) || androidScreen.spill.getAdopted$app_release().contains(Integer.valueOf(iIntValue)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchedTo$lambda$42(AndroidScreen androidScreen, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, androidScreen.getSettingsPackage$app_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchedTo$lambda$46(TargetApp targetApp, AndroidScreen androidScreen) {
        Object objM9749constructorimpl;
        int iUserOf$app_release;
        if (targetApp != null && targetApp.getUserId() >= 0 && (targetApp.getUserId() != INSTANCE.getMyUser() || androidScreen.copiedPackages.contains(targetApp.getPackageName()))) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(androidScreen.shell.topTaskId(androidScreen.getDisplayId$app_release())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = -1;
            }
            int iIntValue = ((Number) objM9749constructorimpl).intValue();
            if (iIntValue >= 0 && iIntValue != targetApp.getTaskId() && !androidScreen.spill.getAdopted$app_release().contains(Integer.valueOf(iIntValue)) && (iUserOf$app_release = androidScreen.userOf$app_release(iIntValue)) >= 0 && iUserOf$app_release != targetApp.getUserId()) {
                return true;
            }
        }
        return false;
    }

    public final Object adoptTargetTask$app_release(Continuation<? super String> continuation) {
        Object objM9749constructorimpl;
        TargetApp value = this._target.getValue();
        if (value == null || value.getTaskId() >= 0 || !Intrinsics.areEqual(foregroundTaskPackage$app_release(), value.getPackageName())) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(this.shell.topTaskId(getDisplayId$app_release())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Integer numBoxInt = Boxing.boxInt(-1);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = numBoxInt;
        }
        int iIntValue = ((Number) objM9749constructorimpl).intValue();
        if (iIntValue < 0) {
            return null;
        }
        int iUserOf$app_release = userOf$app_release(iIntValue);
        this._target.setValue(new TargetApp(value.getPackageName(), iIntValue, iUserOf$app_release));
        return this.spill.inProfileOf$app_release(value.getPackageName(), iUserOf$app_release, continuation);
    }

    public static /* synthetic */ Object ok$app_release$default(AndroidScreen androidScreen, Boolean bool, String str, Verification verification, String str2, boolean z, ScreenSpill.Spill spill, String str3, Continuation continuation, int i, Object obj) {
        return androidScreen.ok$app_release((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : verification, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : spill, (i & 64) != 0 ? null : str3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ok$app_release(Boolean bool, String str, Verification verification, String str2, boolean z, ScreenSpill.Spill spill, String str3, Continuation<? super ActionResult.Ok> continuation) {
        AndroidScreen$ok$1 androidScreen$ok$1;
        ScreenSpill.Spill spill2;
        String str4;
        Verification verification2;
        String str5;
        boolean z2;
        Boolean bool2;
        String str6;
        String str7;
        if (continuation instanceof AndroidScreen$ok$1) {
            androidScreen$ok$1 = (AndroidScreen$ok$1) continuation;
            if ((androidScreen$ok$1.label & Integer.MIN_VALUE) != 0) {
                androidScreen$ok$1.label -= Integer.MIN_VALUE;
            } else {
                androidScreen$ok$1 = new AndroidScreen$ok$1(this, continuation);
            }
        } else {
            androidScreen$ok$1 = new AndroidScreen$ok$1(this, continuation);
        }
        Object obj = androidScreen$ok$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = androidScreen$ok$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            androidScreen$ok$1.L$0 = bool;
            androidScreen$ok$1.L$1 = str;
            androidScreen$ok$1.L$2 = verification;
            androidScreen$ok$1.L$3 = str2;
            spill2 = spill;
            androidScreen$ok$1.L$4 = spill2;
            str4 = str3;
            androidScreen$ok$1.L$5 = str4;
            androidScreen$ok$1.Z$0 = z;
            androidScreen$ok$1.label = 1;
            Object objAdoptTargetTask$app_release = adoptTargetTask$app_release(androidScreen$ok$1);
            if (objAdoptTargetTask$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            verification2 = verification;
            str5 = str2;
            z2 = z;
            bool2 = bool;
            obj = objAdoptTargetTask$app_release;
            str6 = str;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = androidScreen$ok$1.Z$0;
            String str8 = (String) androidScreen$ok$1.L$5;
            ScreenSpill.Spill spill3 = (ScreenSpill.Spill) androidScreen$ok$1.L$4;
            String str9 = (String) androidScreen$ok$1.L$3;
            Verification verification3 = (Verification) androidScreen$ok$1.L$2;
            String str10 = (String) androidScreen$ok$1.L$1;
            Boolean bool3 = (Boolean) androidScreen$ok$1.L$0;
            ResultKt.throwOnFailure(obj);
            z2 = z3;
            str5 = str9;
            verification2 = verification3;
            str6 = str10;
            bool2 = bool3;
            str4 = str8;
            spill2 = spill3;
        }
        String first = (String) obj;
        Pair<String, Integer> pairShownCopy$app_release = shownCopy$app_release();
        if (first != null) {
            str7 = first;
        } else if (str4 != null) {
            str7 = str4;
        } else if (pairShownCopy$app_release != null) {
            first = pairShownCopy$app_release.getFirst();
            str7 = first;
        } else {
            str7 = null;
        }
        AppSwitch.Switch switchSwitchedTo$app_release = switchedTo$app_release();
        return new ActionResult.Ok(bool2, switchSwitchedTo$app_release != null ? switchSwitchedTo$app_release.getPackageName() : null, str6 != null, str6, switchSwitchedTo$app_release != null && switchSwitchedTo$app_release.getByTarget(), verification2, str5, z2, null, null, spill2 != null ? spill2.getChooser() : null, spill2 != null ? spill2.getOpened() : null, str7, pairShownCopy$app_release != null ? pairShownCopy$app_release.getSecond() : null, pairShownCopy$app_release != null ? this.requestedUser : null, 768, null);
    }

    /* JADX INFO: renamed from: getRequestedUser$app_release, reason: from getter */
    public final Integer getRequestedUser() {
        return this.requestedUser;
    }

    public final void setRequestedUser$app_release(Integer num) {
        this.requestedUser = num;
    }

    public final Pair<String, Integer> shownCopy$app_release() {
        Object objM9749constructorimpl;
        TargetApp value = this._target.getValue();
        if (value == null) {
            return null;
        }
        if ((this.requestedUser == null && !this.copiedPackages.contains(value.getPackageName()) && (value.getUserId() < 0 || value.getUserId() == INSTANCE.getMyUser())) || !Intrinsics.areEqual(foregroundTaskPackage$app_release(), value.getPackageName())) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.shell.topTaskId(getDisplayId$app_release())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        Integer numValueOf = Integer.valueOf(userOf$app_release(((Number) objM9749constructorimpl).intValue()));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        return TuplesKt.to(iIntValue == INSTANCE.getMyUser() ? "main" : "other", Integer.valueOf(iIntValue));
    }

    public final Pair<AccessibilityNodeInfo, String> resolve$app_release(String ref, String snapshotId) {
        Pair pair;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        NodeIds.Lookup lookup = this.ids.lookup(ref, snapshotId);
        if (lookup instanceof NodeIds.Lookup.Unknown) {
            return null;
        }
        if (lookup instanceof NodeIds.Lookup.Current) {
            NodeIds.Lookup.Current current = (NodeIds.Lookup.Current) lookup;
            if (unchanged$app_release(current.getEntry())) {
                return TuplesKt.to(current.getEntry().getNode(), null);
            }
            pair = TuplesKt.to(current.getEntry(), current.getSnapshot());
        } else {
            if (!(lookup instanceof NodeIds.Lookup.Old)) {
                throw new NoWhenBranchMatchedException();
            }
            NodeIds.Lookup.Old old = (NodeIds.Lookup.Old) lookup;
            pair = TuplesKt.to(old.getEntry(), old.getSnapshot());
        }
        NodeEntry nodeEntry = (NodeEntry) pair.component1();
        NodeSnapshot nodeSnapshot = (NodeSnapshot) pair.component2();
        ScreenRead screenRead = read$app_release();
        ElementLocator locator = nodeEntry.getLocator();
        List<ElementLocator> locators = nodeSnapshot.getLocators();
        List<NodeEntry> entries = screenRead.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(((NodeEntry) it.next()).getLocator());
        }
        Relocation relocationRelocate = AccuracyKt.relocate(locator, locators, arrayList, Math.min(getScreenWidth$app_release(), getScreenHeight$app_release()));
        if (!(relocationRelocate instanceof Relocation.Found)) {
            return null;
        }
        NodeEntry nodeEntry2 = screenRead.getEntries().get(((Relocation.Found) relocationRelocate).getIndex());
        return TuplesKt.to(nodeEntry2.getNode(), nodeEntry2.getElement().getName());
    }

    public final boolean unchanged$app_release(NodeEntry entry) {
        ElementLocator elementLocatorLocatorOf;
        Intrinsics.checkNotNullParameter(entry, "entry");
        AccessibilityNodeInfo node = entry.getNode();
        if (!node.refresh() || (elementLocatorLocatorOf = ScreenReader.INSTANCE.locatorOf(node, getScreenWidth$app_release(), getScreenHeight$app_release())) == null) {
            return false;
        }
        ElementLocator locator = entry.getLocator();
        return Intrinsics.areEqual(elementLocatorLocatorOf, locator.copy((223 & 1) != 0 ? locator.role : null, (223 & 2) != 0 ? locator.name : null, (223 & 4) != 0 ? locator.resourceId : null, (223 & 8) != 0 ? locator.centerX : 0, (223 & 16) != 0 ? locator.centerY : 0, (223 & 32) != 0 ? locator.context : null, (223 & 64) != 0 ? locator.hint : false, (223 & 128) != 0 ? locator.inList : false));
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field;", "", "Found", "Missing", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field$Found;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field$Missing;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Field {

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field$Found;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field;", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "tapped", "", "relocatedTo", "", "<init>", "(Landroid/view/accessibility/AccessibilityNodeInfo;ZLjava/lang/String;)V", "getNode", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "getTapped", "()Z", "getRelocatedTo", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Found implements Field {
            public static final int $stable = 8;
            private final AccessibilityNodeInfo node;
            private final String relocatedTo;
            private final boolean tapped;

            public Found(AccessibilityNodeInfo node, boolean z, String str) {
                Intrinsics.checkNotNullParameter(node, "node");
                this.node = node;
                this.tapped = z;
                this.relocatedTo = str;
            }

            public /* synthetic */ Found(AccessibilityNodeInfo accessibilityNodeInfo, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(accessibilityNodeInfo, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str);
            }

            public final AccessibilityNodeInfo getNode() {
                return this.node;
            }

            public final String getRelocatedTo() {
                return this.relocatedTo;
            }

            public final boolean getTapped() {
                return this.tapped;
            }
        }

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field$Missing;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Field;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Missing implements Field {
            public static final int $stable = 0;
            private final String reason;

            public Missing(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public static /* synthetic */ Object findField$app_release$default(AndroidScreen androidScreen, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return androidScreen.findField$app_release(str, str2, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object findField$app_release(String str, String str2, boolean z, Continuation<? super Field> continuation) {
        AndroidScreen$findField$1 androidScreen$findField$1;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str3;
        if (continuation instanceof AndroidScreen$findField$1) {
            androidScreen$findField$1 = (AndroidScreen$findField$1) continuation;
            if ((androidScreen$findField$1.label & Integer.MIN_VALUE) != 0) {
                androidScreen$findField$1.label -= Integer.MIN_VALUE;
            } else {
                androidScreen$findField$1 = new AndroidScreen$findField$1(this, continuation);
            }
        } else {
            androidScreen$findField$1 = new AndroidScreen$findField$1(this, continuation);
        }
        Object obj = androidScreen$findField$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = androidScreen$findField$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (str != null && str2 != null) {
                Pair<AccessibilityNodeInfo, String> pairResolve$app_release = resolve$app_release(str, str2);
                if (pairResolve$app_release == null) {
                    return new Field.Missing("ref_expired");
                }
                AccessibilityNodeInfo accessibilityNodeInfoComponent1 = pairResolve$app_release.component1();
                String strComponent2 = pairResolve$app_release.component2();
                AccessibilityNodeInfo accessibilityNodeInfoDescendant$app_release = ScreenReader.INSTANCE.canSetText(accessibilityNodeInfoComponent1) ? accessibilityNodeInfoComponent1 : descendant$app_release(accessibilityNodeInfoComponent1, new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(AndroidScreen.findField$lambda$53(this.f$0, (AccessibilityNodeInfo) obj2));
                    }
                });
                if (accessibilityNodeInfoDescendant$app_release != null) {
                    if (!accessibilityNodeInfoDescendant$app_release.refresh() || !visibleInputTarget$app_release(accessibilityNodeInfoDescendant$app_release)) {
                        return new Field.Missing(EDITOR_NOT_VISIBLE);
                    }
                    return new Field.Found(accessibilityNodeInfoDescendant$app_release, false, strComponent2, 2, null);
                }
                if (!z || !looksLikeInputEntry$app_release(accessibilityNodeInfoComponent1)) {
                    return new Field.Missing(WebScreen.NOT_EDITABLE);
                }
                AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable$app_release = focusedEditable$app_release();
                AndroidScreen$findField$clicked$1 androidScreen$findField$clicked$1 = new AndroidScreen$findField$clicked$1(this, accessibilityNodeInfoComponent1, null);
                androidScreen$findField$1.L$0 = strComponent2;
                androidScreen$findField$1.L$1 = accessibilityNodeInfoFocusedEditable$app_release;
                androidScreen$findField$1.label = 1;
                Object objWithEventClock$app_release = withEventClock$app_release(androidScreen$findField$clicked$1, androidScreen$findField$1);
                if (objWithEventClock$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                accessibilityNodeInfo = accessibilityNodeInfoFocusedEditable$app_release;
                obj = objWithEventClock$app_release;
                str3 = strComponent2;
            } else {
                return focusedField$app_release();
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            accessibilityNodeInfo = (AccessibilityNodeInfo) androidScreen$findField$1.L$1;
            str3 = (String) androidScreen$findField$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Field fieldFocusedField$app_release = focusedField$app_release();
        if (zBooleanValue && (fieldFocusedField$app_release instanceof Field.Found)) {
            Field.Found found = (Field.Found) fieldFocusedField$app_release;
            if (!Intrinsics.areEqual(found.getNode(), accessibilityNodeInfo)) {
                return new Field.Found(found.getNode(), true, str3);
            }
        }
        return (zBooleanValue && (fieldFocusedField$app_release instanceof Field.Missing) && Intrinsics.areEqual(((Field.Missing) fieldFocusedField$app_release).getReason(), EDITOR_NOT_VISIBLE)) ? fieldFocusedField$app_release : new Field.Missing(WebScreen.NOT_EDITABLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean findField$lambda$53(AndroidScreen androidScreen, AccessibilityNodeInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ScreenReader.INSTANCE.canSetText(it) && androidScreen.visibleInputTarget$app_release(it);
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$FieldShape;", "", "pkg", "", "windowId", "", "cls", "rid", "rect", "Landroid/graphics/Rect;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroid/graphics/Rect;)V", "getPkg", "()Ljava/lang/String;", "getWindowId", "()I", "getCls", "getRid", "getRect", "()Landroid/graphics/Rect;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FieldShape {
        private final String cls;
        private final String pkg;
        private final Rect rect;
        private final String rid;
        private final int windowId;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public static /* synthetic */ FieldShape copy$default(FieldShape fieldShape, String str, int i, String str2, String str3, Rect rect, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = fieldShape.pkg;
            }
            if ((i2 & 2) != 0) {
                i = fieldShape.windowId;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                str2 = fieldShape.cls;
            }
            String str4 = str2;
            if ((i2 & 8) != 0) {
                str3 = fieldShape.rid;
            }
            String str5 = str3;
            if ((i2 & 16) != 0) {
                rect = fieldShape.rect;
            }
            return fieldShape.copy(str, i3, str4, str5, rect);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPkg() {
            return this.pkg;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getWindowId() {
            return this.windowId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCls() {
            return this.cls;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRid() {
            return this.rid;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Rect getRect() {
            return this.rect;
        }

        public final FieldShape copy(String pkg, int windowId, String cls, String rid, Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return new FieldShape(pkg, windowId, cls, rid, rect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FieldShape)) {
                return false;
            }
            FieldShape fieldShape = (FieldShape) other;
            return Intrinsics.areEqual(this.pkg, fieldShape.pkg) && this.windowId == fieldShape.windowId && Intrinsics.areEqual(this.cls, fieldShape.cls) && Intrinsics.areEqual(this.rid, fieldShape.rid) && Intrinsics.areEqual(this.rect, fieldShape.rect);
        }

        public int hashCode() {
            String str = this.pkg;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.windowId)) * 31;
            String str2 = this.cls;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.rid;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.rect.hashCode();
        }

        public String toString() {
            return "FieldShape(pkg=" + this.pkg + ", windowId=" + this.windowId + ", cls=" + this.cls + ", rid=" + this.rid + ", rect=" + this.rect + ")";
        }

        public FieldShape(String str, int i, String str2, String str3, Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            this.pkg = str;
            this.windowId = i;
            this.cls = str2;
            this.rid = str3;
            this.rect = rect;
        }

        public final String getCls() {
            return this.cls;
        }

        public final String getPkg() {
            return this.pkg;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getRid() {
            return this.rid;
        }

        public final int getWindowId() {
            return this.windowId;
        }

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$FieldShape$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$FieldShape;", "n", "Landroid/view/accessibility/AccessibilityNodeInfo;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final FieldShape of(AccessibilityNodeInfo n) {
                Intrinsics.checkNotNullParameter(n, "n");
                CharSequence packageName = n.getPackageName();
                String string = packageName != null ? packageName.toString() : null;
                int windowId = n.getWindowId();
                CharSequence className = n.getClassName();
                String string2 = className != null ? className.toString() : null;
                String viewIdResourceName = n.getViewIdResourceName();
                Rect rect = new Rect();
                n.getBoundsInScreen(rect);
                Unit unit = Unit.INSTANCE;
                return new FieldShape(string, windowId, string2, viewIdResourceName, rect);
            }
        }
    }

    public final boolean sameField$app_release(FieldShape a, AccessibilityNodeInfo n) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(n, "n");
        FieldShape fieldShapeOf = FieldShape.INSTANCE.of(n);
        if (!Intrinsics.areEqual(a.getPkg(), fieldShapeOf.getPkg()) || a.getWindowId() != fieldShapeOf.getWindowId() || !Intrinsics.areEqual(a.getCls(), fieldShapeOf.getCls()) || !Intrinsics.areEqual(a.getRid(), fieldShapeOf.getRid())) {
            return false;
        }
        double dMin = Math.min(getScreenWidth$app_release(), getScreenHeight$app_release());
        double d = 0.03d * dMin;
        return ((double) Math.abs(a.getRect().width() - fieldShapeOf.getRect().width())) <= d && ((double) Math.abs(a.getRect().height() - fieldShapeOf.getRect().height())) <= d && Math.hypot((double) (a.getRect().centerX() - fieldShapeOf.getRect().centerX()), (double) (a.getRect().centerY() - fieldShapeOf.getRect().centerY())) <= dMin * 0.15d;
    }

    public final boolean looksLikeInputEntry$app_release(AccessibilityNodeInfo n) {
        CharSequence hintText;
        Intrinsics.checkNotNullParameter(n, "n");
        int i = 0;
        AccessibilityNodeInfo parent = n;
        while (true) {
            if (parent == null || i > 8) {
                parent = null;
                break;
            }
            if (parent.isClickable()) {
                break;
            }
            parent = parent.getParent();
            i++;
        }
        if (parent == null) {
            return false;
        }
        CharSequence className = parent.getClassName();
        String string = className != null ? className.toString() : null;
        if (string == null) {
            string = "";
        }
        if (StringsKt.endsWith$default(string, "Button", false, 2, (Object) null)) {
            return false;
        }
        if (ScreenReader.INSTANCE.placeholderOf(n) != null || ((hintText = n.getHintText()) != null && !StringsKt.isBlank(hintText))) {
            return true;
        }
        String strOwnLabel = ScreenReader.INSTANCE.ownLabel(n);
        if (strOwnLabel == null && (strOwnLabel = ScreenReader.INSTANCE.ownLabel(parent)) == null) {
            return false;
        }
        List<String> list = SEARCH_WORDS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains((CharSequence) strOwnLabel, (CharSequence) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean somethingHoldsInputFocus$app_release() {
        return (this.textInput.imeBounds$app_release() == null && focusedInput$app_release() == null) ? false : true;
    }

    public final AccessibilityNodeInfo focusedInput$app_release() {
        Object next;
        List<AccessibilityWindowInfo> listContentWindows = ScreenReader.INSTANCE.contentWindows(windows$app_release());
        Iterator<T> it = listContentWindows.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((AccessibilityWindowInfo) next).isFocused());
        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
        if (accessibilityWindowInfo != null) {
            AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
            if (root != null) {
                return root.findFocus(1);
            }
            return null;
        }
        Iterator<T> it2 = listContentWindows.iterator();
        while (it2.hasNext()) {
            AccessibilityNodeInfo root2 = ((AccessibilityWindowInfo) it2.next()).getRoot();
            AccessibilityNodeInfo accessibilityNodeInfoFindFocus = root2 != null ? root2.findFocus(1) : null;
            if (accessibilityNodeInfoFindFocus != null) {
                return accessibilityNodeInfoFindFocus;
            }
        }
        return null;
    }

    public final boolean visibleInputTarget$app_release(AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return node.isEnabled() && ScreenReader.INSTANCE.locatorOf(node, getScreenWidth$app_release(), getScreenHeight$app_release()) != null;
    }

    public final Field focusedField$app_release() {
        AccessibilityNodeInfo accessibilityNodeInfoFocusedInput$app_release = focusedInput$app_release();
        if (accessibilityNodeInfoFocusedInput$app_release == null) {
            return new Field.Missing("no_focus");
        }
        if (!ScreenReader.INSTANCE.canSetText(accessibilityNodeInfoFocusedInput$app_release) && (accessibilityNodeInfoFocusedInput$app_release = descendant$app_release(accessibilityNodeInfoFocusedInput$app_release, new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AndroidScreen.focusedField$lambda$58((AccessibilityNodeInfo) obj));
            }
        })) == null) {
            return new Field.Missing("no_focus");
        }
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoFocusedInput$app_release;
        return (accessibilityNodeInfo.refresh() && visibleInputTarget$app_release(accessibilityNodeInfo)) ? new Field.Found(accessibilityNodeInfo, false, null, 6, null) : new Field.Missing(EDITOR_NOT_VISIBLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean focusedField$lambda$58(AccessibilityNodeInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFocused() && ScreenReader.INSTANCE.canSetText(it);
    }

    public final AccessibilityNodeInfo focusedEditable$app_release() {
        Field fieldFocusedField$app_release = focusedField$app_release();
        Field.Found found = fieldFocusedField$app_release instanceof Field.Found ? (Field.Found) fieldFocusedField$app_release : null;
        if (found != null) {
            return found.getNode();
        }
        return null;
    }

    public final boolean blockedFocusedEditor$app_release() {
        Field fieldFocusedField$app_release = focusedField$app_release();
        Field.Missing missing = fieldFocusedField$app_release instanceof Field.Missing ? (Field.Missing) fieldFocusedField$app_release : null;
        return Intrinsics.areEqual(missing != null ? missing.getReason() : null, EDITOR_NOT_VISIBLE);
    }

    public final boolean isClickableTarget$app_release(AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.isEnabled()) {
            if (!node.isClickable()) {
                List<AccessibilityNodeInfo.AccessibilityAction> actionList = node.getActionList();
                Intrinsics.checkNotNullExpressionValue(actionList, "getActionList(...)");
                List<AccessibilityNodeInfo.AccessibilityAction> list = actionList;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((AccessibilityNodeInfo.AccessibilityAction) it.next()).getId() == 16) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean clickNodeAt$app_release(int x, int y, EventClock clock) {
        Rect rectImeBounds$app_release;
        Object next;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Rect rect;
        AndroidScreen androidScreen = this;
        Intrinsics.checkNotNullParameter(clock, "clock");
        int i = 0;
        if (!getHasDisplay$app_release() || androidScreen.handedOver.invoke().booleanValue() || ((rectImeBounds$app_release = androidScreen.textInput.imeBounds$app_release()) != null && rectImeBounds$app_release.contains(x, y))) {
            return false;
        }
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(windows$app_release()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            rect = new Rect();
            ((AccessibilityWindowInfo) next).getBoundsInScreen(rect);
        } while (!rect.contains(x, y));
        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
        if (accessibilityWindowInfo != null) {
            if (accessibilityWindowInfo.getType() != 1) {
                accessibilityWindowInfo = null;
            }
            if (accessibilityWindowInfo != null) {
                List<NodeEntry> entries = ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), getScreenWidth$app_release(), getScreenHeight$app_release()).getEntries();
                Rect rect2 = new Rect();
                ArrayList arrayList = new ArrayList();
                for (Object obj : entries) {
                    ((NodeEntry) obj).getNode().getBoundsInScreen(rect2);
                    if (rect2.intersect(0, 0, getScreenWidth$app_release(), getScreenHeight$app_release()) && rect2.contains(x, y)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList<NodeEntry> arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    return false;
                }
                ArrayList<NodeEntry> arrayList3 = arrayList2;
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    for (NodeEntry nodeEntry : arrayList3) {
                        if (ClickFallback.INSTANCE.mayBeOutward(nodeEntry.getElement().getName(), nodeEntry.getLocator().getResourceId(), nodeEntry.getElement().getClickable())) {
                            return false;
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                for (NodeEntry nodeEntry2 : arrayList2) {
                    AccessibilityNodeInfo node = nodeEntry2.getNode();
                    int i2 = i;
                    while (true) {
                        if (node == null || i2 > 8) {
                            accessibilityNodeInfo = null;
                            break;
                        }
                        if (androidScreen.isClickableTarget$app_release(node)) {
                            accessibilityNodeInfo = node;
                            break;
                        }
                        node = node.getParent();
                        i2++;
                    }
                    if (accessibilityNodeInfo != null) {
                        if (hashSet.add(accessibilityNodeInfo)) {
                            if (accessibilityNodeInfo.isVisibleToUser()) {
                                accessibilityNodeInfo.getBoundsInScreen(rect2);
                                if (rect2.intersect(i, i, getScreenWidth$app_release(), getScreenHeight$app_release())) {
                                    if (!rect2.isEmpty()) {
                                        ArrayList arrayList5 = arrayList4;
                                        int i3 = rect2.left;
                                        int i4 = rect2.top;
                                        int i5 = rect2.right;
                                        int i6 = rect2.bottom;
                                        String strLabelOf$default = ScreenReader.labelOf$default(ScreenReader.INSTANCE, accessibilityNodeInfo, null, 2, null);
                                        if (StringsKt.isBlank(strLabelOf$default)) {
                                            String name = nodeEntry2.getElement().getName();
                                            if (StringsKt.isBlank(name)) {
                                                name = null;
                                            }
                                            strLabelOf$default = name;
                                        }
                                        String str = strLabelOf$default;
                                        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                                        if (viewIdResourceName == null) {
                                            viewIdResourceName = nodeEntry2.getLocator().getResourceId();
                                        }
                                        arrayList5.add(new ClickFallback.Candidate(accessibilityNodeInfo, i3, i4, i5, i6, str, viewIdResourceName, accessibilityNodeInfo.isScrollable(), Intrinsics.areEqual(accessibilityNodeInfo.getClassName(), WEB_VIEW)));
                                        androidScreen = this;
                                        i = 0;
                                    }
                                }
                            }
                        }
                        androidScreen = this;
                    }
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) ClickFallback.INSTANCE.pickTarget(x, y, getScreenWidth$app_release(), getScreenHeight$app_release(), arrayList4);
                if (accessibilityNodeInfo2 == null) {
                    return false;
                }
                clock.mark();
                return accessibilityNodeInfo2.performAction(16);
            }
        }
        return false;
    }

    public final Object click$app_release(AccessibilityNodeInfo accessibilityNodeInfo, Continuation<? super Boolean> continuation) {
        int i = 0;
        AccessibilityNodeInfo parent = accessibilityNodeInfo;
        while (true) {
            if (parent == null || i > 8) {
                parent = null;
                break;
            }
            if (isClickableTarget$app_release(parent)) {
                break;
            }
            parent = parent.getParent();
            i++;
        }
        if (parent != null && parent.performAction(16)) {
            return Boxing.boxBoolean(true);
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        return touch$app_release(this.pacing.within(rect.left, rect.top, rect.right, rect.bottom), continuation);
    }

    public final Object tapAt$app_release(int i, int i2, Continuation<? super Boolean> continuation) {
        return touch$app_release(this.pacing.near(i, i2), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object touch$app_release(Pair<Integer, Integer> pair, Continuation<? super Boolean> continuation) {
        AndroidScreen$touch$1 androidScreen$touch$1;
        int i;
        int i2;
        long j;
        int i3;
        int i4;
        double d;
        double d2;
        if (continuation instanceof AndroidScreen$touch$1) {
            androidScreen$touch$1 = (AndroidScreen$touch$1) continuation;
            if ((androidScreen$touch$1.label & Integer.MIN_VALUE) != 0) {
                androidScreen$touch$1.label -= Integer.MIN_VALUE;
            } else {
                androidScreen$touch$1 = new AndroidScreen$touch$1(this, continuation);
            }
        } else {
            androidScreen$touch$1 = new AndroidScreen$touch$1(this, continuation);
        }
        AndroidScreen$touch$1 androidScreen$touch$2 = androidScreen$touch$1;
        Object obj = androidScreen$touch$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = androidScreen$touch$2.label;
        if (i5 != 0) {
            if (i5 == 1) {
                int i6 = androidScreen$touch$2.I$1;
                int i7 = androidScreen$touch$2.I$0;
                ResultKt.throwOnFailure(obj);
                i2 = i6;
                i = i7;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = androidScreen$touch$2.J$0;
                int i8 = androidScreen$touch$2.I$1;
                int i9 = androidScreen$touch$2.I$0;
                ResultKt.throwOnFailure(obj);
                j = j2;
                i4 = i8;
                i3 = i9;
            }
            if (((Boolean) obj).booleanValue()) {
                return Boxing.boxBoolean(true);
            }
            if (this.pacing.getPaced()) {
                d = i3;
                d2 = i4;
                if (injectStroke$app_release(CollectionsKt.listOf((Object[]) new GesturePacing.Point[]{new GesturePacing.Point(d, d2, 0L), new GesturePacing.Point(d, d2, j)}))) {
                    return Boxing.boxBoolean(true);
                }
            }
            return Boxing.boxBoolean(this.shell.injectTap(getDisplayId$app_release(), i3, i4));
        }
        ResultKt.throwOnFailure(obj);
        int iIntValue = pair.component1().intValue();
        int iIntValue2 = pair.component2().intValue();
        long jApproach = this.pacing.approach();
        androidScreen$touch$2.I$0 = iIntValue;
        androidScreen$touch$2.I$1 = iIntValue2;
        androidScreen$touch$2.label = 1;
        if (DelayKt.delay(jApproach, androidScreen$touch$2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        i = iIntValue;
        i2 = iIntValue2;
        long jPress = this.pacing.press();
        ScreenAccessibility screenAccessibility = this.a11y;
        int displayId$app_release = getDisplayId$app_release();
        Path path = new Path();
        path.moveTo(i, i2);
        Unit unit = Unit.INSTANCE;
        androidScreen$touch$2.I$0 = i;
        androidScreen$touch$2.I$1 = i2;
        androidScreen$touch$2.J$0 = jPress;
        androidScreen$touch$2.label = 2;
        Object objGesture = screenAccessibility.gesture(displayId$app_release, path, jPress, androidScreen$touch$2);
        if (objGesture == coroutine_suspended) {
            return coroutine_suspended;
        }
        j = jPress;
        i3 = i;
        i4 = i2;
        obj = objGesture;
        if (((Boolean) obj).booleanValue()) {
            return Boxing.boxBoolean(true);
        }
        if (this.pacing.getPaced()) {
            d = i3;
            d2 = i4;
            if (injectStroke$app_release(CollectionsKt.listOf((Object[]) new GesturePacing.Point[]{new GesturePacing.Point(d, d2, 0L), new GesturePacing.Point(d, d2, j)}))) {
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(this.shell.injectTap(getDisplayId$app_release(), i3, i4));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00aa A[LOOP:0: B:29:0x00a4->B:31:0x00aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:36:0x0103  */
    /* JADX WARN: Code duplicated, block: B:39:0x0126 A[LOOP:1: B:37:0x0120->B:39:0x0126, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x016c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object drag$app_release(List<Pair<Integer, Integer>> list, long j, boolean z, Continuation<? super Boolean> continuation) {
        AndroidScreen$drag$1 androidScreen$drag$1;
        List<Pair<Integer, Integer>> list2;
        boolean z2;
        long j2;
        ArrayList arrayList;
        Iterator<T> it;
        GesturePacing.Stroke stroke;
        ArrayList arrayList2;
        if (continuation instanceof AndroidScreen$drag$1) {
            androidScreen$drag$1 = (AndroidScreen$drag$1) continuation;
            if ((androidScreen$drag$1.label & Integer.MIN_VALUE) != 0) {
                androidScreen$drag$1.label -= Integer.MIN_VALUE;
            } else {
                androidScreen$drag$1 = new AndroidScreen$drag$1(this, continuation);
            }
        } else {
            androidScreen$drag$1 = new AndroidScreen$drag$1(this, continuation);
        }
        Object objGesture = androidScreen$drag$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = androidScreen$drag$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objGesture);
            if (!this.pacing.getPaced()) {
                ScreenAccessibility screenAccessibility = this.a11y;
                int displayId$app_release = getDisplayId$app_release();
                Path pathPathOf$app_release = pathOf$app_release(list);
                androidScreen$drag$1.label = 1;
                objGesture = screenAccessibility.gesture(displayId$app_release, pathPathOf$app_release, j, androidScreen$drag$1);
                return objGesture == coroutine_suspended ? coroutine_suspended : objGesture;
            }
            long jApproach = this.pacing.approach();
            list2 = list;
            androidScreen$drag$1.L$0 = list2;
            androidScreen$drag$1.J$0 = j;
            androidScreen$drag$1.Z$0 = z;
            androidScreen$drag$1.label = 2;
            if (DelayKt.delay(jApproach, androidScreen$drag$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z;
            j2 = j;
            GesturePacing gesturePacing = this.pacing;
            List<Pair<Integer, Integer>> list3 = list2;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            it = list3.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(TuplesKt.to(Boxing.boxDouble(((Number) pair.getFirst()).intValue()), Boxing.boxDouble(((Number) pair.getSecond()).intValue())));
            }
            stroke = gesturePacing.stroke(arrayList, j2, z2, TuplesKt.to(Boxing.boxInt(getScreenWidth$app_release()), Boxing.boxInt(getScreenHeight$app_release())));
            if (injectStroke$app_release(stroke.getPoints())) {
                return Boxing.boxBoolean(true);
            }
            ScreenAccessibility screenAccessibility2 = this.a11y;
            int displayId$app_release2 = getDisplayId$app_release();
            List<GesturePacing.Point> points = stroke.getPoints();
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points, 10));
            for (GesturePacing.Point point : points) {
                arrayList2.add(TuplesKt.to(Boxing.boxInt(MathKt.roundToInt(point.getX())), Boxing.boxInt(MathKt.roundToInt(point.getY()))));
            }
            Path pathPathOf$app_release2 = pathOf$app_release(arrayList2);
            long durationMs = stroke.getDurationMs();
            androidScreen$drag$1.L$0 = null;
            androidScreen$drag$1.label = 3;
            objGesture = screenAccessibility2.gesture(displayId$app_release2, pathPathOf$app_release2, durationMs, androidScreen$drag$1);
            if (objGesture == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(objGesture);
            }
            if (i == 2) {
                boolean z3 = androidScreen$drag$1.Z$0;
                long j3 = androidScreen$drag$1.J$0;
                List<Pair<Integer, Integer>> list4 = (List) androidScreen$drag$1.L$0;
                ResultKt.throwOnFailure(objGesture);
                z2 = z3;
                list2 = list4;
                j2 = j3;
                GesturePacing gesturePacing2 = this.pacing;
                List<Pair<Integer, Integer>> list5 = list2;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                it = list5.iterator();
                while (it.hasNext()) {
                    Pair pair2 = (Pair) it.next();
                    arrayList.add(TuplesKt.to(Boxing.boxDouble(((Number) pair2.getFirst()).intValue()), Boxing.boxDouble(((Number) pair2.getSecond()).intValue())));
                }
                stroke = gesturePacing2.stroke(arrayList, j2, z2, TuplesKt.to(Boxing.boxInt(getScreenWidth$app_release()), Boxing.boxInt(getScreenHeight$app_release())));
                if (injectStroke$app_release(stroke.getPoints())) {
                    return Boxing.boxBoolean(true);
                }
                ScreenAccessibility screenAccessibility3 = this.a11y;
                int displayId$app_release3 = getDisplayId$app_release();
                List<GesturePacing.Point> points2 = stroke.getPoints();
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(points2, 10));
                while (r5.hasNext()) {
                    arrayList2.add(TuplesKt.to(Boxing.boxInt(MathKt.roundToInt(point.getX())), Boxing.boxInt(MathKt.roundToInt(point.getY()))));
                }
                Path pathPathOf$app_release3 = pathOf$app_release(arrayList2);
                long durationMs2 = stroke.getDurationMs();
                androidScreen$drag$1.L$0 = null;
                androidScreen$drag$1.label = 3;
                objGesture = screenAccessibility3.gesture(displayId$app_release3, pathPathOf$app_release3, durationMs2, androidScreen$drag$1);
                if (objGesture == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objGesture);
            }
        }
        return objGesture;
    }

    public final boolean injectStroke$app_release(List<GesturePacing.Point> points) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(points, "points");
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            IMikaShell iMikaShell = this.shell;
            int displayId$app_release = getDisplayId$app_release();
            int size = points.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = MathKt.roundToInt(points.get(i).getX());
            }
            int size2 = points.size();
            int[] iArr2 = new int[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                iArr2[i2] = MathKt.roundToInt(points.get(i2).getY());
            }
            int size3 = points.size();
            long[] jArr = new long[size3];
            for (int i3 = 0; i3 < size3; i3++) {
                jArr[i3] = points.get(i3).getT();
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(iMikaShell.injectStroke(displayId$app_release, iArr, iArr2, jArr)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final Path pathOf$app_release(List<Pair<Integer, Integer>> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        Path path = new Path();
        path.moveTo(((Number) ((Pair) CollectionsKt.first((List) points)).getFirst()).intValue(), ((Number) ((Pair) CollectionsKt.first((List) points)).getSecond()).intValue());
        for (Pair pair : CollectionsKt.drop(points, 1)) {
            path.lineTo(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        }
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public final boolean inWebView$app_release(AccessibilityNodeInfo node) {
        Intrinsics.checkNotNullParameter(node, "node");
        for (int i = 0; node != null && i <= 8; i++) {
            if (Intrinsics.areEqual(node.getClassName(), WEB_VIEW)) {
                if (node != null) {
                    return true;
                }
                return false;
            }
            node = node.getParent();
        }
        node = null;
        if (node != null) {
            return true;
        }
        return false;
    }

    public final Integer inputText$app_release(final AccessibilityNodeInfo node, String text) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!node.refresh() || !visibleInputTarget$app_release(node)) {
            return 0;
        }
        CharSequence text2 = node.getText();
        final String string = text2 != null ? text2.toString() : null;
        if (string == null) {
            string = "";
        }
        if (text.length() == 0) {
            if (string.length() == 0) {
                return 1;
            }
            if (inputText$selectAll(node, this, string) && node.refresh() && visibleInputTarget$app_release(node)) {
                return this.shell.injectKey(getDisplayId$app_release(), 67) ? 1 : 2;
            }
            return 0;
        }
        return withClipboardText$app_release(text, new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AndroidScreen.inputText$lambda$77(node, this, string));
            }
        });
    }

    private static final boolean inputText$selectAll(AccessibilityNodeInfo accessibilityNodeInfo, AndroidScreen androidScreen, String str) {
        if (accessibilityNodeInfo.refresh() && androidScreen.visibleInputTarget$app_release(accessibilityNodeInfo)) {
            CharSequence text = accessibilityNodeInfo.getText();
            String string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            if (Intrinsics.areEqual(string, str)) {
                if (str.length() == 0) {
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putInt(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SELECTION_START_INT, 0);
                bundle.putInt(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SELECTION_END_INT, str.length());
                return accessibilityNodeInfo.performAction(131072, bundle);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int inputText$lambda$77(AccessibilityNodeInfo accessibilityNodeInfo, AndroidScreen androidScreen, String str) throws InterruptedException {
        if (!inputText$selectAll(accessibilityNodeInfo, androidScreen, str) || !accessibilityNodeInfo.refresh() || !androidScreen.visibleInputTarget$app_release(accessibilityNodeInfo)) {
            return 0;
        }
        if (!accessibilityNodeInfo.performAction(32768)) {
            return 2;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + 1500;
        while (SystemClock.uptimeMillis() < jUptimeMillis) {
            if (accessibilityNodeInfo.refresh()) {
                CharSequence text = accessibilityNodeInfo.getText();
                String string = text != null ? text.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (!Intrinsics.areEqual(string, str)) {
                    return 1;
                }
            }
            Thread.sleep(100L);
        }
        return 1;
    }

    public final Integer withClipboardText$app_release(String text, Function0<Integer> action) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        Object objM9749constructorimpl4;
        Object objM9749constructorimpl5;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        this.clipLock.lock();
        try {
            this.clipHeld.invoke(true);
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidScreen androidScreen = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl(Integer.valueOf(this.shell.setClipText(text)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = 2;
            }
            int iIntValue = ((Number) objM9749constructorimpl2).intValue();
            try {
                Result.Companion companion3 = Result.INSTANCE;
                AndroidScreen androidScreen2 = this;
                objM9749constructorimpl3 = Result.m9749constructorimpl(this.shell.savedClipText());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                objM9749constructorimpl3 = null;
            }
            String str = (String) objM9749constructorimpl3;
            if (str != null) {
                this.clipSaved.invoke(str, text);
            }
            if (iIntValue == 0) {
                Integer numInvoke = action.invoke();
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    AndroidScreen androidScreen3 = this;
                    objM9749constructorimpl5 = Result.m9749constructorimpl(Boolean.valueOf(this.shell.restoreClip()));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM9749constructorimpl5 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl5)) {
                    objM9749constructorimpl5 = false;
                }
                if (((Boolean) objM9749constructorimpl5).booleanValue()) {
                    try {
                        this.clipHeld.invoke(false);
                    } finally {
                        this.clipLock.unlock();
                    }
                }
                return numInvoke;
            }
            try {
                Result.Companion companion7 = Result.INSTANCE;
                AndroidScreen androidScreen4 = this;
                objM9749constructorimpl4 = Result.m9749constructorimpl(Boolean.valueOf(this.shell.restoreClip()));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                objM9749constructorimpl4 = false;
            }
            if (((Boolean) objM9749constructorimpl4).booleanValue()) {
                try {
                    this.clipHeld.invoke(false);
                } finally {
                    this.clipLock.unlock();
                }
            }
            return null;
        } catch (Throwable th5) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.shell.restoreClip()));
            } catch (Throwable th6) {
                Result.Companion companion10 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            if (((Boolean) objM9749constructorimpl).booleanValue()) {
                try {
                    this.clipHeld.invoke(false);
                } finally {
                    this.clipLock.unlock();
                }
            }
            throw th5;
        }
    }

    public final boolean setText$app_release(AccessibilityNodeInfo node, String text) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!node.refresh() || !visibleInputTarget$app_release(node)) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putCharSequence(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text);
        return node.performAction(2097152, bundle);
    }

    public final AccessibilityNodeInfo ancestorOrSelf$app_release(AccessibilityNodeInfo node, Function1<? super AccessibilityNodeInfo, Boolean> test) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(test, "test");
        for (int i = 0; node != null && i <= 8; i++) {
            if (test.invoke(node).booleanValue()) {
                return node;
            }
            node = node.getParent();
        }
        return null;
    }

    public final AccessibilityNodeInfo descendant$app_release(AccessibilityNodeInfo node, Function1<? super AccessibilityNodeInfo, Boolean> test) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(test, "test");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(node);
        int i = 0;
        while (!arrayDeque.isEmpty()) {
            int i2 = i + 1;
            if (i >= 500) {
                return null;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.removeFirst();
            if (test.invoke(accessibilityNodeInfo).booleanValue()) {
                return accessibilityNodeInfo;
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i3);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i = i2;
        }
        return null;
    }

    public final int[] frameSignature$app_release() {
        StateFlow<Bitmap> frames;
        Bitmap value;
        Object objM9749constructorimpl;
        AgentDisplay current = this.display.getCurrent();
        if (current == null || (frames = current.getFrames()) == null || (value = frames.getValue()) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM9749constructorimpl = Result.m9749constructorimpl(FrameMath.INSTANCE.lumaGrid(value.getWidth(), value.getHeight(), new AndroidScreen$frameSignature$1$1(value)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (int[]) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final Boolean frameBlack$app_release() {
        StateFlow<Bitmap> frames;
        Bitmap value;
        Object objM9749constructorimpl;
        AgentDisplay current = this.display.getCurrent();
        if (current == null || (frames = current.getFrames()) == null || (value = frames.getValue()) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(FrameMath.INSTANCE.isBlack(value.getWidth(), value.getHeight(), new AndroidScreen$frameBlack$1$1(value))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Boolean) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;", "", "<init>", "()V", "last", "Ljava/util/concurrent/atomic/AtomicLong;", "getLast$app_release", "()Ljava/util/concurrent/atomic/AtomicLong;", "mark", "", "quietForMs", "", "awaitQuiet", "", "quietMs", "capMs", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EventClock {
        public static final int $stable = 8;
        private final AtomicLong last = new AtomicLong(SystemClock.uptimeMillis());

        /* JADX INFO: renamed from: getLast$app_release, reason: from getter */
        public final AtomicLong getLast() {
            return this.last;
        }

        public final void mark() {
            this.last.set(SystemClock.uptimeMillis());
        }

        public final long quietForMs() {
            return SystemClock.uptimeMillis() - this.last.get();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        public final Object awaitQuiet(long j, long j2, Continuation<? super Boolean> continuation) {
            AndroidScreen$EventClock$awaitQuiet$1 androidScreen$EventClock$awaitQuiet$1;
            long jUptimeMillis;
            long j3;
            long jCoerceIn;
            if (continuation instanceof AndroidScreen$EventClock$awaitQuiet$1) {
                androidScreen$EventClock$awaitQuiet$1 = (AndroidScreen$EventClock$awaitQuiet$1) continuation;
                if ((androidScreen$EventClock$awaitQuiet$1.label & Integer.MIN_VALUE) != 0) {
                    androidScreen$EventClock$awaitQuiet$1.label -= Integer.MIN_VALUE;
                } else {
                    androidScreen$EventClock$awaitQuiet$1 = new AndroidScreen$EventClock$awaitQuiet$1(this, continuation);
                }
            } else {
                androidScreen$EventClock$awaitQuiet$1 = new AndroidScreen$EventClock$awaitQuiet$1(this, continuation);
            }
            Object obj = androidScreen$EventClock$awaitQuiet$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = androidScreen$EventClock$awaitQuiet$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                jUptimeMillis = SystemClock.uptimeMillis() + RangesKt.coerceAtLeast(j2, 0L);
                j3 = j;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jUptimeMillis = androidScreen$EventClock$awaitQuiet$1.J$1;
                long j4 = androidScreen$EventClock$awaitQuiet$1.J$0;
                ResultKt.throwOnFailure(obj);
                j3 = j4;
            }
            do {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                long j5 = jUptimeMillis2 - this.last.get();
                if (j5 >= j3) {
                    return Boxing.boxBoolean(true);
                }
                if (jUptimeMillis2 >= jUptimeMillis) {
                    return Boxing.boxBoolean(false);
                }
                jCoerceIn = RangesKt.coerceIn(Math.min(j3 - j5, jUptimeMillis - jUptimeMillis2), 10L, 100L);
                androidScreen$EventClock$awaitQuiet$1.J$0 = j3;
                androidScreen$EventClock$awaitQuiet$1.J$1 = jUptimeMillis;
                androidScreen$EventClock$awaitQuiet$1.label = 1;
            } while (DelayKt.delay(jCoerceIn, androidScreen$EventClock$awaitQuiet$1) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public final <T> Object withEventClock$app_release(Function2<? super EventClock, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return CoroutineScopeKt.coroutineScope(new AndroidScreen$withEventClock$2(function2, this, null), continuation);
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u000e\u0010\"\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020$X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050B¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$Companion;", "", "<init>", "()V", "TAG", "", "SPILL_WINDOW_MS", "", "FULL_SCREEN_SHARE", "", "POPUP_SETTLE_MS", "MAX_USER_TAPS", "", "PICK_WAIT_MS", "PICK_POLL_MS", "PICK_SLACK_MS", "PICK_READ_MS", "NO_APP_OPEN", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "getNO_APP_OPEN", "()Lcom/wangzan101/mika/core/screen/uistate/ActionResult$Failed;", "NO_FOCUS", "EDITOR_NOT_VISIBLE", "PER_USER_RANGE", "myUser", "getMyUser", "()I", "COPY_NOT_FOUND", "COPY_NOT_OPENED", "PASTE_UNAVAILABLE", "INPUT_NOT_SENT", "HINT_PASTE_BLOCKED", "IN_USE_BY_OTHER", "getIN_USE_BY_OTHER", "QUIET_MS", "IDLE_MIN_AREA", "", "IDLE_MIN_PX", "IDLE_SCROLL_MS", "CHECK_CAP_MS", "SECOND_LOOK_QUIET_MS", "SECOND_LOOK_CAP_MS", "SETTLE_CAP_MS", "READBACK_QUIET_MS", "READBACK_CAP_MS", "LAUNCH_WAIT_MS", "IN_USE_RETRY_MS", "IN_USE_POLL_MS", "POLL_MS", "ALARM_WAIT_MS", "ALARM_POLL_MS", "SYSTEM_ACTION_REQUEST", "WHEEL_DRAG_MS", "WHEEL_SWIPE_MS", "TYPE_ATTEMPTS", "WEB_VIEW", "PASTE_WAIT_MS", "PASTE_MENU_MIN_HOLD_MS", "PASTE_MENU_WAIT_MS", "HINT_PASTE_UNAVAILABLE", "HINT_TAPPED_TO_FOCUS", "HINT_FIELD_REPLACED", "HINT_FOCUS_UNCONFIRMED", "FOCUS_WAIT_MS", "SAME_FIELD_SIZE", "SEARCH_WORDS", "", "getSEARCH_WORDS", "()Ljava/util/List;", "HINT_READBACK_FROZEN", "HINT_SHARE_PICKER", "HINT_COLD_IGNORED", "MAX_ANCESTORS", "IGNORED_EVENTS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ActionResult.Failed getNO_APP_OPEN() {
            return AndroidScreen.NO_APP_OPEN;
        }

        public final int getMyUser() {
            return AppCopyReader.INSTANCE.getMyUser();
        }

        public final ActionResult.Failed getIN_USE_BY_OTHER() {
            return AndroidScreen.IN_USE_BY_OTHER;
        }

        public final List<String> getSEARCH_WORDS() {
            return AndroidScreen.SEARCH_WORDS;
        }
    }
}
