package com.wangzan101.mika.core.screen.uistate;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.InputHints;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.core.screen.vision.LocateRegistry;
import com.wangzan101.mika.core.screen.vision.Locator;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.screen.visual.FrameDiff;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.core.screen.visual.Recall;
import com.wangzan101.mika.core.screen.visual.Shots;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.UntilOutcome;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.NavAnim;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009f\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001C\b\u0000\u0018\u00002\u00020\u0001:\u0002¬\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 2\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H 0#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0086@¢\u0006\u0002\u0010$J\u0006\u0010U\u001a\u00020VJ\u0018\u0010X\u001a\u00020V2\b\b\u0002\u0010Y\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010ZJ\u000e\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\nJ\u0006\u0010b\u001a\u00020VJ\u0018\u0010c\u001a\u0002042\b\b\u0002\u0010d\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010ZJ\u0010\u0010e\u001a\u00020\u00052\u0006\u0010f\u001a\u000204H\u0002J\u0010\u0010g\u001a\u0004\u0018\u000104H\u0086@¢\u0006\u0002\u0010hJ*\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020\u00052\b\b\u0002\u0010l\u001a\u00020\u00052\b\b\u0002\u0010m\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010nJ\u0010\u0010o\u001a\u0004\u0018\u00010pH\u0086@¢\u0006\u0002\u0010hJ\u001c\u0010q\u001a\u0010\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\u0017\u0018\u00010rH\u0086@¢\u0006\u0002\u0010hJ\u0010\u0010s\u001a\u0004\u0018\u00010tH\u0086@¢\u0006\u0002\u0010hJ\u0016\u0010u\u001a\u00020j2\u0006\u0010v\u001a\u00020jH\u0086@¢\u0006\u0002\u0010wJ\u0016\u0010x\u001a\u00020j2\u0006\u0010v\u001a\u00020jH\u0086@¢\u0006\u0002\u0010wJ\u0006\u0010{\u001a\u00020VJ\u000e\u0010|\u001a\u00020VH\u0086@¢\u0006\u0002\u0010hJ\u0006\u0010~\u001a\u00020VJ\u001b\u0010\u007f\u001a\u00020z2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0003\u0010\u0080\u0001J\u0012\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0082@¢\u0006\u0002\u0010hJ\\\u0010\u0083\u0001\u001a\u00020j2\u0006\u0010v\u001a\u00020j2\u0006\u0010\u007f\u001a\u00020z2\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u00172\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\u0010\u0010\u0089\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u008a\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0003\u0010\u008c\u0001J\u000f\u0010\u008f\u0001\u001a\u00020\u00052\u0006\u0010f\u001a\u000204J\u0019\u0010\u0090\u0001\u001a\u00020V2\u0007\u0010\u0091\u0001\u001a\u00020?H\u0082@¢\u0006\u0003\u0010\u0092\u0001J\u0014\u0010\u0093\u0001\u001a\u00030\u0094\u00012\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002J\u0013\u0010\u0097\u0001\u001a\u0004\u0018\u00010\n2\u0006\u0010f\u001a\u000204H\u0002J&\u0010\u0098\u0001\u001a\u00020\n2\u0006\u0010f\u001a\u0002042\b\u0010\u0099\u0001\u001a\u00030\u008e\u00012\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010\nH\u0002J%\u0010\u009b\u0001\u001a\u00030\u009c\u00012\u0006\u0010f\u001a\u0002042\u0011\b\u0002\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u008a\u0001H\u0002J\u0019\u0010\u009f\u0001\u001a\u00030 \u00012\u0006\u0010f\u001a\u000204H\u0082@¢\u0006\u0003\u0010¡\u0001J9\u0010¢\u0001\u001a\u001a\u0012\u000e\u0012\f\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u008a\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0r2\u0006\u0010f\u001a\u0002042\u0007\u0010£\u0001\u001a\u00020?H\u0082@¢\u0006\u0003\u0010¤\u0001J\u0015\u0010¥\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0099\u0001\u001a\u00030\u008e\u0001H\u0002J\"\u0010¦\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u0099\u0001\u001a\u00030\u008e\u00012\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010\nH\u0002J?\u0010§\u0001\u001a\u00030¨\u00012\u0006\u0010k\u001a\u00020\u00052$\b\u0002\u0010©\u0001\u001a\u001d\b\u0001\u0012\r\u0012\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u009c\u00010#\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\"H\u0086@¢\u0006\u0003\u0010ª\u0001J\u0014\u0010«\u0001\u001a\u00030\u0094\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0,X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0017\u00109\u001a\b\u0012\u0004\u0012\u0002040:¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001d\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020?0>¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0010\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0004\n\u0002\u0010DR\u0011\u0010E\u001a\u00020F¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001d\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020J0>¢\u0006\b\n\u0000\u001a\u0004\bK\u0010AR\u001a\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0013\u0010Q\u001a\u0004\u0018\u00010R¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u000e\u0010W\u001a\u00020?X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010^\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0019R\u001e\u0010`\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\ba\u0010NR\u0010\u0010y\u001a\u0004\u0018\u00010zX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010}\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000204\u0018\u00010rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u00ad\u0001"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", "", "surface", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "stableRefs", "", "visionEnabled", "recordFrames", "lastRead", "Lkotlin/Function0;", "", "shots", "Lcom/wangzan101/mika/core/screen/visual/Shots;", "vision", "Lcom/wangzan101/mika/core/screen/vision/VisionService;", "adaptiveVision", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/Surface;ZZZLkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/screen/visual/Shots;Lcom/wangzan101/mika/core/screen/vision/VisionService;Z)V", "getSurface", "()Lcom/wangzan101/mika/core/screen/uistate/Surface;", "getShots", "()Lcom/wangzan101/mika/core/screen/visual/Shots;", "modelElementsLimit", "", "getModelElementsLimit", "()I", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "getScreen", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "textOnlyDepth", "textOnly", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stabilizer", "Lcom/wangzan101/mika/core/screen/uistate/RefStabilizer;", "getStabilizer", "()Lcom/wangzan101/mika/core/screen/uistate/RefStabilizer;", "shown", "Lcom/wangzan101/mika/core/screen/uistate/ModelSnapshot;", "chain", "", "visible", "", "getVisible", "()Ljava/util/Set;", "setVisible", "(Ljava/util/Set;)V", "lastSnapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "getLastSnapshot", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "setLastSnapshot", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;)V", "recentSnapshots", "Lkotlin/collections/ArrayDeque;", "getRecentSnapshots", "()Lkotlin/collections/ArrayDeque;", "readAt", "", "", "getReadAt", "()Ljava/util/Map;", "issued", "com/wangzan101/mika/core/screen/uistate/ScreenSession$issued$1", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSession$issued$1;", "located", "Lcom/wangzan101/mika/core/screen/vision/LocateRegistry;", "getLocated", "()Lcom/wangzan101/mika/core/screen/vision/LocateRegistry;", "locatedInfo", "Lcom/wangzan101/mika/core/screen/uistate/Located;", "getLocatedInfo", "described", "getDescribed", "()Z", "setDescribed", "(Z)V", "locator", "Lcom/wangzan101/mika/core/screen/vision/Locator;", "getLocator", "()Lcom/wangzan101/mika/core/screen/vision/Locator;", "clearLocated", "", "accessRevision", "checkAppAccess", "current", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "owns", "snapshotId", "value", "reads", "getReads", "stale", "getStale", "movedByMika", "snapshot", "internal", "blankTree", "s", "peek", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observe", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "withImage", "adaptiveImage", "recordFrame", "(ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playbackFrame", "", "currentFrame", "Lkotlin/Pair;", "currentView", "Lcom/wangzan101/mika/core/tool/ToolDispatcher$Glance;", "withFrame", "r", "(Lcom/wangzan101/mika/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withScreen", "pendingProbe", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSession$EffectProbe;", "probeDone", "reprobe", "primed", "clearPrimed", ProviderStore.PROBE_ID, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "grid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "withEffect", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "readsAtAction", "target", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", VoiceVendors.F_REGION, "", "typed", "(Lcom/wangzan101/mika/core/tool/ToolExecution;Lcom/wangzan101/mika/core/screen/uistate/ScreenSession$EffectProbe;Lcom/wangzan101/mika/core/tool/Verb;ILcom/wangzan101/mika/core/screen/uistate/UiElement;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastTree", "Lcom/wangzan101/mika/core/screen/uistate/TreeCheck;", "treeBlind", "settle", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openedJson", "Lkotlinx/serialization/json/JsonObject;", "o", "Lcom/wangzan101/mika/core/screen/uistate/OpenedElsewhere;", BlobChunks.UNREADABLE, "unreadableHint", "tree", "ocrStatus", "interfaceRead", "Lcom/wangzan101/mika/core/screen/observation/Observation;", OptionalModuleUtils.OCR, "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "readTree", "Lcom/wangzan101/mika/core/screen/uistate/TreeRead;", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleText", "waitMs", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quality", "treeHint", "freshLook", "Lcom/wangzan101/mika/core/screen/observation/Look;", "extra", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSurface", "EffectProbe", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenSession {
    private long accessRevision;
    private final boolean adaptiveVision;
    private final List<String> chain;
    private boolean described;
    private final ScreenSession$issued$1 issued;
    private final Function0<String> lastRead;
    private ScreenSnapshot lastSnapshot;
    private TreeCheck lastTree;
    private final LocateRegistry located;
    private final Map<String, Located> locatedInfo;
    private final Locator locator;
    private EffectProbe pendingProbe;
    private Pair<String, ScreenSnapshot> primed;
    private final Map<String, Long> readAt;
    private int reads;
    private final ArrayDeque<ScreenSnapshot> recentSnapshots;
    private final boolean recordFrames;
    private final Shots shots;
    private ModelSnapshot shown;
    private final RefStabilizer stabilizer;
    private boolean stale;
    private final Surface surface;
    private int textOnlyDepth;
    private Set<String> visible;
    private final boolean visionEnabled;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$currentFrame$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {1, 2}, l = {249, 252, 252}, m = "currentFrame", n = {"s", "s"}, s = {"L$0", "L$0"})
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
            return ScreenSession.this.currentFrame(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$currentView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {4, 4, 5, 5}, l = {264, 267, 272, 277, NavAnim.MS, NavAnim.MS}, m = "currentView", n = {"obs", "shotId", "obs", "shotId"}, s = {"L$0", "I$0", "L$0", "I$0"})
    static final class C14751 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14751(Continuation<? super C14751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.currentView(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$freshLook$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3}, l = {565, 567, 570, 571}, m = "freshLook", n = {"extra", "withImage", "extra", "s", "extra", "s", "png", "s", "png", "seen"}, s = {"L$0", "Z$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C14761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14761(Continuation<? super C14761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.freshLook(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$grid$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {}, l = {411}, m = "grid", n = {}, s = {})
    static final class C14771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14771(Continuation<? super C14771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.grid(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$observe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {181, 182, 225}, m = "observe", n = {"withImage", "adaptiveImage", "recordFrame", "s", "withImage", "adaptiveImage", "recordFrame", "s", OptionalModuleUtils.OCR, "seen", "content", "sendImage", "shotId"}, s = {"Z$0", "Z$1", "Z$2", "L$0", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    static final class C14781 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        int label;
        /* synthetic */ Object result;

        C14781(Continuation<? super C14781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.observe(false, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {}, l = {178}, m = "peek", n = {}, s = {})
    static final class C14791 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14791(Continuation<? super C14791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.peek(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$probe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 1, 1}, l = {402, 407}, m = ProviderStore.PROBE_ID, n = {"ready", "frame", "before", "frame"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C14801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14801(Continuation<? super C14801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.probe(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$readTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0}, l = {522}, m = "readTree", n = {"tree"}, s = {"L$0"})
    static final class C14821 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14821(Continuation<? super C14821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.readTree(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$settle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {}, l = {485}, m = "settle", n = {}, s = {})
    static final class C14841 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14841(Continuation<? super C14841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.settle(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$snapshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 1, 1, 2, 2}, l = {147, 150, 151}, m = "snapshot", n = {"internal", "first", "internal", "first", "internal"}, s = {"Z$0", "L$0", "Z$0", "L$0", "Z$0"})
    static final class C14851 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14851(Continuation<? super C14851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.snapshot(false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$textOnly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {}, l = {81}, m = "textOnly", n = {}, s = {})
    static final class C14861<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14861(Continuation<? super C14861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.textOnly(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$visibleText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0}, l = {539}, m = "visibleText", n = {"s", "timedOut"}, s = {"L$0", "L$1"})
    static final class C14871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14871(Continuation<? super C14871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.visibleText(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$withEffect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {441}, m = "withEffect", n = {"r", ProviderStore.PROBE_ID, "verb", "target", VoiceVendors.F_REGION, "c", "opened", "effect", "limit"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    static final class C14881 extends ContinuationImpl {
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

        C14881(Continuation<? super C14881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.withEffect(null, null, null, 0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$withFrame$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0}, l = {291}, m = "withFrame", n = {"r"}, s = {"L$0"})
    static final class C14901 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14901(Continuation<? super C14901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.withFrame(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$withScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession", f = "ScreenSession.kt", i = {0, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {303, 304, 317, 352}, m = "withScreen", n = {"r", "r", "r", "cur", "s", "seen", "r", "s", "diff", "text", "read", "imageReason", "shotId", "sendImage"}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"})
    static final class C14911 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C14911(Continuation<? super C14911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenSession.this.withScreen(null, this);
        }
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [com.wangzan101.mika.core.screen.uistate.ScreenSession$issued$1] */
    public ScreenSession(Surface surface, boolean z, boolean z2, boolean z3, Function0<String> lastRead, Shots shots, VisionService visionService, boolean z4) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(lastRead, "lastRead");
        Intrinsics.checkNotNullParameter(shots, "shots");
        this.surface = surface;
        this.visionEnabled = z2;
        this.recordFrames = z3;
        this.lastRead = lastRead;
        this.shots = shots;
        this.adaptiveVision = z4;
        this.stabilizer = z ? new RefStabilizer(surface.getFamily().getSnapshotPrefix()) : null;
        this.chain = new ArrayList();
        this.recentSnapshots = new ArrayDeque<>();
        this.readAt = new LinkedHashMap();
        this.issued = new LinkedHashMap<String, Unit>() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenSession$issued$1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof String) {
                    return containsKey((String) obj);
                }
                return false;
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof Unit) {
                    return containsValue((Unit) obj);
                }
                return false;
            }

            public /* bridge */ boolean containsValue(Unit unit) {
                return super.containsValue((Object) unit);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Unit>> entrySet() {
                return getEntries();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Unit get(Object obj) {
                if (obj instanceof String) {
                    return get((String) obj);
                }
                return null;
            }

            public /* bridge */ Unit get(String str) {
                return (Unit) super.get((Object) str);
            }

            public /* bridge */ Set<Map.Entry<String, Unit>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                getOrDefault((String) obj, (Unit) obj2);
                return Unit.INSTANCE;
            }

            public final /* bridge */ void getOrDefault(Object obj, Unit unit) {
                if (obj instanceof String) {
                    getOrDefault((String) obj, unit);
                }
            }

            public /* bridge */ void getOrDefault(String str, Unit unit) {
                super.getOrDefault((Object) str, unit);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Unit> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Unit remove(Object obj) {
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return null;
            }

            public /* bridge */ Unit remove(String str) {
                return (Unit) super.remove((Object) str);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof String) && (obj2 instanceof Unit)) {
                    return remove((String) obj, (Unit) obj2);
                }
                return false;
            }

            public /* bridge */ boolean remove(String str, Unit unit) {
                return super.remove((Object) str, (Object) unit);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Unit> values() {
                return getValues();
            }

            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, Unit> eldest) {
                return size() > 256;
            }
        };
        LocateRegistry locateRegistry = new LocateRegistry(0, 1, null);
        this.located = locateRegistry;
        this.locatedInfo = new LinkedHashMap();
        this.locator = visionService != null ? new Locator(getScreen(), visionService, locateRegistry, surface.getFamily()) : null;
        this.accessRevision = getScreen().getAppAccess().current().getRevision();
    }

    public /* synthetic */ ScreenSession(Surface surface, boolean z, boolean z2, boolean z3, Function0 function0, Shots shots, VisionService visionService, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(surface, z, z2, z3, function0, shots, (i & 64) != 0 ? null : visionService, (i & 128) != 0 ? false : z4);
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final Shots getShots() {
        return this.shots;
    }

    private final int getModelElementsLimit() {
        return Intrinsics.areEqual(this.surface.getId(), "phone") ? Integer.MAX_VALUE : 200;
    }

    public final ScreenPort getScreen() {
        return this.surface.getScreen();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object textOnly(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C14861 c14861;
        if (continuation instanceof C14861) {
            c14861 = (C14861) continuation;
            if ((c14861.label & Integer.MIN_VALUE) != 0) {
                c14861.label -= Integer.MIN_VALUE;
            } else {
                c14861 = new C14861(continuation);
            }
        } else {
            c14861 = new C14861(continuation);
        }
        Object objInvoke = c14861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14861.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                this.textOnlyDepth++;
                c14861.label = 1;
                objInvoke = function1.invoke(c14861);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            this.textOnlyDepth--;
            return objInvoke;
        } catch (Throwable th) {
            this.textOnlyDepth--;
            throw th;
        }
    }

    public final RefStabilizer getStabilizer() {
        return this.stabilizer;
    }

    public final Set<String> getVisible() {
        return this.visible;
    }

    public final void setVisible(Set<String> set) {
        this.visible = set;
    }

    public final ScreenSnapshot getLastSnapshot() {
        return this.lastSnapshot;
    }

    public final void setLastSnapshot(ScreenSnapshot screenSnapshot) {
        this.lastSnapshot = screenSnapshot;
    }

    public final ArrayDeque<ScreenSnapshot> getRecentSnapshots() {
        return this.recentSnapshots;
    }

    public final Map<String, Long> getReadAt() {
        return this.readAt;
    }

    public final LocateRegistry getLocated() {
        return this.located;
    }

    public final Map<String, Located> getLocatedInfo() {
        return this.locatedInfo;
    }

    public final boolean getDescribed() {
        return this.described;
    }

    public final void setDescribed(boolean z) {
        this.described = z;
    }

    public final Locator getLocator() {
        return this.locator;
    }

    public final void clearLocated() {
        this.located.clear();
        this.locatedInfo.clear();
        this.described = false;
    }

    public static /* synthetic */ Object checkAppAccess$default(ScreenSession screenSession, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return screenSession.checkAppAccess(z, continuation);
    }

    public final Object checkAppAccess(boolean z, Continuation<? super Unit> continuation) {
        AppAccessState appAccessStateCurrent = getScreen().getAppAccess().current();
        if (appAccessStateCurrent.getRevision() != this.accessRevision) {
            clearLocated();
            clearPrimed();
            this.lastSnapshot = null;
            this.recentSnapshots.clear();
            this.readAt.clear();
            this.shown = null;
            this.chain.clear();
            this.stale = true;
            this.accessRevision = appAccessStateCurrent.getRevision();
        }
        if (z) {
            Object objCheckAppAccess = getScreen().checkAppAccess(continuation);
            return objCheckAppAccess == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckAppAccess : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final boolean owns(String snapshotId) {
        Intrinsics.checkNotNullParameter(snapshotId, "snapshotId");
        return containsKey((Object) snapshotId) || this.located.has(snapshotId);
    }

    public final int getReads() {
        return this.reads;
    }

    public final boolean getStale() {
        return this.stale;
    }

    public final void movedByMika() {
        this.stale = true;
    }

    public static /* synthetic */ Object snapshot$default(ScreenSession screenSession, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return screenSession.snapshot(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff A[LOOP:0: B:62:0x00f5->B:64:0x00ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object snapshot(boolean z, Continuation<? super ScreenSnapshot> continuation) throws Exception {
        C14851 c14851;
        ScreenSnapshot screenSnapshot;
        ScreenSnapshot screenSnapshot2;
        Exception e;
        Object objSnapshot;
        ScreenSnapshot screenSnapshot3;
        RefStabilizer refStabilizer;
        ScreenSnapshot screen;
        ModelSnapshot next;
        if (continuation instanceof C14851) {
            c14851 = (C14851) continuation;
            if ((c14851.label & Integer.MIN_VALUE) != 0) {
                c14851.label -= Integer.MIN_VALUE;
            } else {
                c14851 = new C14851(continuation);
            }
        } else {
            c14851 = new C14851(continuation);
        }
        Object objSnapshot2 = c14851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14851.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSnapshot2);
                ScreenPort screen2 = getScreen();
                c14851.Z$0 = z;
                c14851.label = 1;
                objSnapshot2 = screen2.snapshot(c14851);
                if (objSnapshot2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                z = c14851.Z$0;
                ResultKt.throwOnFailure(objSnapshot2);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = c14851.Z$0;
                    screenSnapshot2 = (ScreenSnapshot) c14851.L$0;
                    try {
                        ResultKt.throwOnFailure(objSnapshot2);
                        screenSnapshot3 = (ScreenSnapshot) objSnapshot2;
                    } catch (Exception e2) {
                        e = e2;
                        AppAccessFallbackKt.rethrowAppAccess(e);
                        screenSnapshot3 = null;
                    }
                    if (screenSnapshot3 != null || blankTree(screenSnapshot3)) {
                        screenSnapshot3 = screenSnapshot2;
                    }
                    refStabilizer = this.stabilizer;
                    if (refStabilizer != null || (next = refStabilizer.next(screenSnapshot3)) == null || (screen = next.getScreen()) == null) {
                        screen = screenSnapshot3;
                    }
                    this.primed = z ? TuplesKt.to(screen.getSnapshotId(), screenSnapshot3) : null;
                    this.reads++;
                    if (!z) {
                        this.stale = false;
                    }
                    this.lastSnapshot = screen;
                    this.recentSnapshots.addLast(screen);
                    this.readAt.put(screen.getSnapshotId(), Boxing.boxLong(System.currentTimeMillis()));
                    put(screen.getSnapshotId(), Unit.INSTANCE);
                    while (this.recentSnapshots.size() > 8) {
                        this.readAt.remove(this.recentSnapshots.removeFirst().getSnapshotId());
                    }
                    return screen;
                }
                z = c14851.Z$0;
                ScreenSnapshot screenSnapshot4 = (ScreenSnapshot) c14851.L$0;
                ResultKt.throwOnFailure(objSnapshot2);
                screenSnapshot = screenSnapshot4;
                try {
                    ScreenPort screen3 = getScreen();
                    c14851.L$0 = screenSnapshot;
                    c14851.Z$0 = z;
                    c14851.label = 3;
                    objSnapshot = screen3.snapshot(c14851);
                    if (objSnapshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot2 = screenSnapshot;
                    objSnapshot2 = objSnapshot;
                    screenSnapshot3 = (ScreenSnapshot) objSnapshot2;
                    if (screenSnapshot3 != null) {
                        screenSnapshot3 = screenSnapshot2;
                    } else {
                        screenSnapshot3 = screenSnapshot2;
                    }
                    refStabilizer = this.stabilizer;
                    if (refStabilizer != null) {
                        screen = screenSnapshot3;
                    } else {
                        screen = screenSnapshot3;
                    }
                    this.primed = z ? TuplesKt.to(screen.getSnapshotId(), screenSnapshot3) : null;
                    this.reads++;
                    if (!z) {
                        this.stale = false;
                    }
                    this.lastSnapshot = screen;
                    this.recentSnapshots.addLast(screen);
                    this.readAt.put(screen.getSnapshotId(), Boxing.boxLong(System.currentTimeMillis()));
                    put(screen.getSnapshotId(), Unit.INSTANCE);
                    while (this.recentSnapshots.size() > 8) {
                        this.readAt.remove(this.recentSnapshots.removeFirst().getSnapshotId());
                    }
                    return screen;
                } catch (Exception e3) {
                    screenSnapshot2 = screenSnapshot;
                    e = e3;
                    AppAccessFallbackKt.rethrowAppAccess(e);
                    screenSnapshot3 = null;
                }
            }
            screenSnapshot = (ScreenSnapshot) objSnapshot2;
            if (blankTree(screenSnapshot)) {
                c14851.L$0 = screenSnapshot;
                c14851.Z$0 = z;
                c14851.label = 2;
                if (DelayKt.delay(300L, c14851) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ScreenPort screen4 = getScreen();
                c14851.L$0 = screenSnapshot;
                c14851.Z$0 = z;
                c14851.label = 3;
                objSnapshot = screen4.snapshot(c14851);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot2 = screenSnapshot;
                objSnapshot2 = objSnapshot;
                screenSnapshot3 = (ScreenSnapshot) objSnapshot2;
                if (screenSnapshot3 != null) {
                    screenSnapshot3 = screenSnapshot2;
                } else {
                    screenSnapshot3 = screenSnapshot2;
                }
                refStabilizer = this.stabilizer;
                if (refStabilizer != null) {
                    screen = screenSnapshot3;
                } else {
                    screen = screenSnapshot3;
                }
                this.primed = z ? TuplesKt.to(screen.getSnapshotId(), screenSnapshot3) : null;
                this.reads++;
                if (!z) {
                    this.stale = false;
                }
                this.lastSnapshot = screen;
                this.recentSnapshots.addLast(screen);
                this.readAt.put(screen.getSnapshotId(), Boxing.boxLong(System.currentTimeMillis()));
                put(screen.getSnapshotId(), Unit.INSTANCE);
                while (this.recentSnapshots.size() > 8) {
                    this.readAt.remove(this.recentSnapshots.removeFirst().getSnapshotId());
                }
                return screen;
            }
            screenSnapshot2 = screenSnapshot;
            screenSnapshot3 = null;
            if (screenSnapshot3 != null) {
                screenSnapshot3 = screenSnapshot2;
            } else {
                screenSnapshot3 = screenSnapshot2;
            }
            refStabilizer = this.stabilizer;
            if (refStabilizer != null) {
                screen = screenSnapshot3;
            } else {
                screen = screenSnapshot3;
            }
            this.primed = z ? TuplesKt.to(screen.getSnapshotId(), screenSnapshot3) : null;
            this.reads++;
            if (!z) {
                this.stale = false;
            }
            this.lastSnapshot = screen;
            this.recentSnapshots.addLast(screen);
            this.readAt.put(screen.getSnapshotId(), Boxing.boxLong(System.currentTimeMillis()));
            put(screen.getSnapshotId(), Unit.INSTANCE);
            while (this.recentSnapshots.size() > 8) {
                this.readAt.remove(this.recentSnapshots.removeFirst().getSnapshotId());
            }
            return screen;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    private final boolean blankTree(ScreenSnapshot s) {
        int i;
        if (s.getProtected() || s.getUnreadableApp() != null || !s.getHasWindow()) {
            return false;
        }
        List<UiElement> elements = s.getElements();
        if ((elements instanceof Collection) && elements.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = elements.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!StringsKt.isBlank(((UiElement) it.next()).getName()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return s.getElements().isEmpty() || (i == 0 && s.getElements().size() <= 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object peek(Continuation<? super ScreenSnapshot> continuation) throws Exception {
        C14791 c14791;
        if (continuation instanceof C14791) {
            c14791 = (C14791) continuation;
            if ((c14791.label & Integer.MIN_VALUE) != 0) {
                c14791.label -= Integer.MIN_VALUE;
            } else {
                c14791 = new C14791(continuation);
            }
        } else {
            c14791 = new C14791(continuation);
        }
        Object objPeek = c14791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14791.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objPeek);
                ScreenPort screen = getScreen();
                c14791.label = 1;
                objPeek = screen.peek(c14791);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objPeek);
            }
            return (ScreenSnapshot) objPeek;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AppAccessFallbackKt.rethrowAppAccess(e2);
            return null;
        }
    }

    public static /* synthetic */ Object observe$default(ScreenSession screenSession, boolean z, boolean z2, boolean z3, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        return screenSession.observe(z, z2, z3, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0189  */
    /* JADX WARN: Code duplicated, block: B:68:0x018f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object observe(boolean z, boolean z2, boolean z3, Continuation<? super ToolExecution> continuation) throws Exception {
        C14781 c14781;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objSnapshot$default;
        boolean z7;
        ScreenSnapshot screenSnapshot;
        boolean z8;
        boolean z9;
        final List<VisibleTextLine> listComponent2;
        final String reason;
        int i;
        RefStabilizer refStabilizer;
        List<VisibleTextLine> listEmptyList;
        final int next;
        Observation observation;
        int i2;
        ScreenSnapshot screenSnapshot2;
        JsonObject jsonObjectOkObj;
        int i3;
        JsonObject jsonObject;
        ScreenSnapshot screenSnapshot3;
        List<VisibleTextLine> listEmptyList2;
        byte[] bArr;
        ScreenSnapshot screenSnapshot4;
        List<VisibleTextLine> list;
        int i4;
        Observation observation2;
        ModelSnapshot latest;
        int i5;
        byte[] bArr2;
        byte[] bArr3;
        Integer numBoxInt;
        if (continuation instanceof C14781) {
            c14781 = (C14781) continuation;
            if ((c14781.label & Integer.MIN_VALUE) != 0) {
                c14781.label -= Integer.MIN_VALUE;
            } else {
                c14781 = new C14781(continuation);
            }
        } else {
            c14781 = new C14781(continuation);
        }
        C14781 c14782 = c14781;
        Object objScreenshotPng = c14782.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c14782.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objScreenshotPng);
            z4 = z;
            c14782.Z$0 = z4;
            z5 = z2;
            c14782.Z$1 = z5;
            z6 = z3;
            c14782.Z$2 = z6;
            c14782.label = 1;
            objSnapshot$default = snapshot$default(this, false, c14782, 1, null);
            if (objSnapshot$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 == 1) {
                boolean z10 = c14782.Z$2;
                boolean z11 = c14782.Z$1;
                boolean z12 = c14782.Z$0;
                ResultKt.throwOnFailure(objScreenshotPng);
                objSnapshot$default = objScreenshotPng;
                z4 = z12;
                z6 = z10;
                z5 = z11;
            } else {
                if (i6 == 2) {
                    boolean z13 = c14782.Z$2;
                    z9 = c14782.Z$1;
                    z8 = c14782.Z$0;
                    ScreenSnapshot screenSnapshot5 = (ScreenSnapshot) c14782.L$0;
                    ResultKt.throwOnFailure(objScreenshotPng);
                    z7 = z13;
                    screenSnapshot = screenSnapshot5;
                    TreeRead treeRead = (TreeRead) objScreenshotPng;
                    final TreeCheck tree = treeRead.getTree();
                    listComponent2 = treeRead.component2();
                    final String ocrStatus = treeRead.getOcrStatus();
                    if (z9 || !tree.getPoor()) {
                        reason = null;
                    } else {
                        reason = tree.getReason();
                    }
                    if (z8 && reason == null) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    refStabilizer = this.stabilizer;
                    if (refStabilizer != null && (latest = refStabilizer.getLatest()) != null) {
                        this.shown = latest;
                        this.chain.clear();
                        this.chain.add(latest.getSnapshotId());
                    }
                    if (listComponent2 == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = listComponent2;
                    }
                    Observation observationInterfaceRead = interfaceRead(screenSnapshot, listEmptyList);
                    Pair<JsonArray, Integer> pairElements = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit());
                    final JsonArray jsonArrayComponent1 = pairElements.component1();
                    final int iIntValue = pairElements.component2().intValue();
                    next = this.shots.next();
                    final ScreenSnapshot screenSnapshot6 = screenSnapshot;
                    observation = observationInterfaceRead;
                    i2 = i;
                    screenSnapshot2 = screenSnapshot;
                    jsonObjectOkObj = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenSession$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScreenSession.observe$lambda$19(screenSnapshot6, next, reason, this, tree, ocrStatus, listComponent2, jsonArrayComponent1, iIntValue, (JsonObjectBuilder) obj);
                        }
                    });
                    if (((i2 == 0 && this.textOnlyDepth == 0) || (this.recordFrames && z7 && this.textOnlyDepth == 0)) && !screenSnapshot2.getProtected() && screenSnapshot2.getCaptureError() == null) {
                        ScreenPort screen = getScreen();
                        screenSnapshot4 = screenSnapshot2;
                        c14782.L$0 = screenSnapshot4;
                        c14782.L$1 = listComponent2;
                        c14782.L$2 = observation;
                        c14782.L$3 = jsonObjectOkObj;
                        c14782.I$0 = i2;
                        i3 = next;
                        c14782.I$1 = i3;
                        c14782.label = 3;
                        objScreenshotPng = screen.screenshotPng(c14782);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list = listComponent2;
                        i4 = i2;
                        observation2 = observation;
                    } else {
                        i3 = next;
                        jsonObject = jsonObjectOkObj;
                        screenSnapshot3 = screenSnapshot2;
                        listEmptyList2 = listComponent2;
                        bArr = null;
                    }
                    i5 = i3;
                    if (bArr == null && this.visionEnabled) {
                        bArr2 = bArr;
                    } else {
                        bArr2 = null;
                    }
                    Shots shots = this.shots;
                    int step = this.shots.getStep();
                    String packageName = screenSnapshot3.getPackageName();
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    shots.remember(new Recall(i5, step, packageName, bArr2, ScreenSessionKt.observationText(screenSnapshot3, listEmptyList2)));
                    if (i2 != 0) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = null;
                    }
                    if (bArr3 != null) {
                        numBoxInt = Boxing.boxInt(i5);
                    } else {
                        numBoxInt = null;
                    }
                    return new ToolExecution(jsonObject, bArr3, null, null, bArr, null, null, null, CollectionsKt.listOfNotNull(numBoxInt), CollectionsKt.listOf(observation), null, 0L, null, null, 15596, null);
                }
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c14782.I$1;
                i4 = c14782.I$0;
                jsonObjectOkObj = (JsonObject) c14782.L$3;
                observation2 = (Observation) c14782.L$2;
                list = (List) c14782.L$1;
                screenSnapshot4 = (ScreenSnapshot) c14782.L$0;
                ResultKt.throwOnFailure(objScreenshotPng);
            }
            bArr = (byte[]) objScreenshotPng;
            i2 = i4;
            jsonObject = jsonObjectOkObj;
            observation = observation2;
            listEmptyList2 = list;
            screenSnapshot3 = screenSnapshot4;
            i5 = i3;
            if (bArr == null) {
                bArr2 = null;
            } else {
                bArr2 = null;
            }
            Shots shots2 = this.shots;
            int step2 = this.shots.getStep();
            String packageName2 = screenSnapshot3.getPackageName();
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            shots2.remember(new Recall(i5, step2, packageName2, bArr2, ScreenSessionKt.observationText(screenSnapshot3, listEmptyList2)));
            if (i2 != 0) {
                bArr3 = bArr;
            } else {
                bArr3 = null;
            }
            if (bArr3 != null) {
                numBoxInt = Boxing.boxInt(i5);
            } else {
                numBoxInt = null;
            }
            return new ToolExecution(jsonObject, bArr3, null, null, bArr, null, null, null, CollectionsKt.listOfNotNull(numBoxInt), CollectionsKt.listOf(observation), null, 0L, null, null, 15596, null);
        }
        ScreenSnapshot screenSnapshot7 = (ScreenSnapshot) objSnapshot$default;
        c14782.L$0 = screenSnapshot7;
        c14782.Z$0 = z4;
        c14782.Z$1 = z5;
        c14782.Z$2 = z6;
        c14782.label = 2;
        Object tree2 = readTree(screenSnapshot7, c14782);
        if (tree2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        z7 = z6;
        screenSnapshot = screenSnapshot7;
        z8 = z4;
        objScreenshotPng = tree2;
        z9 = z5;
        TreeRead treeRead2 = (TreeRead) objScreenshotPng;
        final TreeCheck tree3 = treeRead2.getTree();
        listComponent2 = treeRead2.component2();
        final String ocrStatus2 = treeRead2.getOcrStatus();
        if (z9) {
            reason = null;
        } else {
            reason = null;
        }
        if (z8) {
            i = 1;
        } else {
            i = 1;
        }
        refStabilizer = this.stabilizer;
        if (refStabilizer != null) {
            this.shown = latest;
            this.chain.clear();
            this.chain.add(latest.getSnapshotId());
        }
        if (listComponent2 == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = listComponent2;
        }
        Observation observationInterfaceRead2 = interfaceRead(screenSnapshot, listEmptyList);
        Pair<JsonArray, Integer> pairElements2 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit());
        final JsonArray jsonArrayComponent2 = pairElements2.component1();
        final int iIntValue2 = pairElements2.component2().intValue();
        next = this.shots.next();
        final ScreenSnapshot screenSnapshot8 = screenSnapshot;
        observation = observationInterfaceRead2;
        i2 = i;
        screenSnapshot2 = screenSnapshot;
        jsonObjectOkObj = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.ScreenSession$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenSession.observe$lambda$19(screenSnapshot8, next, reason, this, tree3, ocrStatus2, listComponent2, jsonArrayComponent2, iIntValue2, (JsonObjectBuilder) obj);
            }
        });
        if (i2 == 0) {
        }
        i3 = next;
        jsonObject = jsonObjectOkObj;
        screenSnapshot3 = screenSnapshot2;
        listEmptyList2 = listComponent2;
        bArr = null;
        i5 = i3;
        if (bArr == null) {
            bArr2 = null;
        } else {
            bArr2 = null;
        }
        Shots shots3 = this.shots;
        int step3 = this.shots.getStep();
        String packageName3 = screenSnapshot3.getPackageName();
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        shots3.remember(new Recall(i5, step3, packageName3, bArr2, ScreenSessionKt.observationText(screenSnapshot3, listEmptyList2)));
        if (i2 != 0) {
            bArr3 = bArr;
        } else {
            bArr3 = null;
        }
        if (bArr3 != null) {
            numBoxInt = Boxing.boxInt(i5);
        } else {
            numBoxInt = null;
        }
        return new ToolExecution(jsonObject, bArr3, null, null, bArr, null, null, null, CollectionsKt.listOfNotNull(numBoxInt), CollectionsKt.listOf(observation), null, 0L, null, null, 15596, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$19(ScreenSnapshot screenSnapshot, int i, String str, ScreenSession screenSession, TreeCheck treeCheck, String str2, List list, JsonArray jsonArray, int i2, JsonObjectBuilder okObj) {
        List list2;
        PageDialog dialog;
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        WebInfo web = screenSnapshot.getWeb();
        if (web == null) {
            String packageName = screenSnapshot.getPackageName();
            if (packageName == null) {
                packageName = screenSnapshot.getUnreadableApp();
            }
            JsonElementBuildersKt.put(okObj, ScreenFamily.APP_PLACE, packageName);
        } else {
            JsonElementBuildersKt.put(okObj, ScreenFamily.SITE_PLACE, UrlHost.INSTANCE.of(web.getUrl()));
            JsonElementBuildersKt.put(okObj, ImagesContract.URL, web.getUrl());
            JsonElementBuildersKt.put(okObj, TerminalActivity.EXTRA_TITLE, web.getTitle());
            JsonElementBuildersKt.put(okObj, "tabId", web.getTabId());
        }
        if (web != null && (dialog = web.getDialog()) != null) {
            okObj.put("dialog", ScreenSessionKt.dialogJson(dialog));
        }
        JsonElementBuildersKt.put(okObj, "snapshotId", screenSnapshot.getSnapshotId());
        JsonElementBuildersKt.put(okObj, "screenshotId", Integer.valueOf(i));
        if (str != null) {
            JsonElementBuildersKt.put(okObj, "imageReason", str);
        }
        String strQuality = screenSession.quality(treeCheck);
        if (strQuality != null) {
            JsonElementBuildersKt.put(okObj, "treeQuality", strQuality);
        }
        if (str2 != null) {
            JsonElementBuildersKt.put(okObj, OptionalModuleUtils.OCR, str2);
        }
        JsonElementBuildersKt.put(okObj, "screenChangedDuringRead", Boolean.valueOf(screenSnapshot.getChangedDuringRead()));
        if (screenSnapshot.getChangedDuringRead()) {
            JsonElementBuildersKt.put(okObj, AppsAfterTask.KEY_NOTE, ToolResultsKt.getNOTE_CHANGED_DURING_READ());
        }
        OpenedElsewhere opened = screenSnapshot.getOpened();
        if (opened != null) {
            okObj.put("opened", screenSession.openedJson(opened));
        }
        boolean z = true;
        if (screenSnapshot.getCaptureError() != null) {
            JsonElementBuildersKt.put(okObj, "captureError", screenSnapshot.getCaptureError());
            JsonElementBuildersKt.put(okObj, "hint", ToolResultsKt.getHINT_DISPLAY_CAPTURE());
        } else if (screenSnapshot.getProtected()) {
            JsonElementBuildersKt.put(okObj, "protected", (Boolean) true);
            JsonElementBuildersKt.put(okObj, "hint", ToolResultsKt.getHINT_PROTECTED());
        } else if (screenSession.unreadable(screenSnapshot) != null && ((list2 = list) == null || list2.isEmpty())) {
            JsonElementBuildersKt.put(okObj, "readable", (Boolean) false);
            JsonElementBuildersKt.put(okObj, "hint", screenSession.unreadableHint(screenSnapshot, treeCheck, str2));
        } else if (screenSnapshot.getPackageName() == null && screenSnapshot.getElements().isEmpty() && !screenSnapshot.getHasWindow()) {
            JsonElementBuildersKt.put(okObj, "hint", Feedback.INSTANCE.get(screenSession.surface.getFamily().getEmptyHint()));
        } else {
            String strTreeHint = screenSession.treeHint(treeCheck, str2);
            if (strTreeHint != null) {
                JsonElementBuildersKt.put(okObj, "hint", strTreeHint);
            }
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "width", Integer.valueOf(screenSnapshot.getWidth()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "height", Integer.valueOf(screenSnapshot.getHeight()));
        Unit unit = Unit.INSTANCE;
        okObj.put("viewport", jsonObjectBuilder.build());
        okObj.put("elements", jsonArray);
        if (Intrinsics.areEqual(screenSession.surface.getId(), "phone") && !screenSnapshot.getWindows().isEmpty()) {
            okObj.put("tree", UiTreeJson.INSTANCE.windows(screenSnapshot));
        }
        if (list != null) {
            okObj.put("visibleText", VisibleText.INSTANCE.json(list));
        }
        if (Intrinsics.areEqual(screenSession.surface.getId(), "phone")) {
            ScreenMap screenMap = ScreenMap.INSTANCE;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            JsonObject jsonObjectJson = screenMap.json(screenSnapshot, list);
            if (jsonObjectJson != null) {
                okObj.put("screenMap", jsonObjectJson);
            }
        }
        WebInfo web2 = screenSnapshot.getWeb();
        int omitted = web2 != null ? web2.getOmitted() : 0;
        if (i2 <= 0 && omitted <= 0) {
            z = false;
        }
        JsonElementBuildersKt.put(okObj, "truncated", Boolean.valueOf(z));
        if (omitted > 0) {
            JsonElementBuildersKt.put(okObj, "omitted", Integer.valueOf(i2 + omitted));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$playbackFrame$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession$playbackFrame$2", f = "ScreenSession.kt", i = {}, l = {241, 242, 243, 243}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenSession.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0099  */
        /* JADX WARN: Code duplicated, block: B:47:0x009a A[Catch: Exception -> 0x003a, CancellationException -> 0x003d, TryCatch #2 {CancellationException -> 0x003d, Exception -> 0x003a, blocks: (B:8:0x0015, B:50:0x00a9, B:13:0x0026, B:44:0x0091, B:47:0x009a, B:16:0x002e, B:37:0x0074, B:39:0x007c, B:41:0x0082, B:19:0x0036, B:34:0x0065, B:31:0x0056), top: B:56:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00a8 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            ScreenSession screenSession;
            ScreenSnapshot screenSnapshot;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        screenSession = (ScreenSession) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        screenSession = (ScreenSession) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        screenSnapshot = (ScreenSnapshot) obj;
                        if (screenSnapshot.getProtected() && screenSnapshot.getHasWindow()) {
                            ScreenPort screen = screenSession.getScreen();
                            this.L$0 = screenSession;
                            this.label = 3;
                            obj = screen.isProtected(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Boolean) obj).booleanValue()) {
                                return null;
                            }
                            ScreenPort screen2 = screenSession.getScreen();
                            this.L$0 = null;
                            this.label = 4;
                            obj = screen2.screenshotPng(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (i == 3) {
                        screenSession = (ScreenSession) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) obj).booleanValue()) {
                            return null;
                        }
                        ScreenPort screen3 = screenSession.getScreen();
                        this.L$0 = null;
                        this.label = 4;
                        obj = screen3.screenshotPng(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (byte[]) obj;
                }
                ResultKt.throwOnFailure(obj);
                if (!ScreenSession.this.recordFrames || ScreenSession.this.textOnlyDepth != 0) {
                    return null;
                }
                screenSession = ScreenSession.this;
                ScreenPort screen4 = screenSession.getScreen();
                this.L$0 = screenSession;
                this.label = 1;
                if (screen4.checkAppAccess(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ScreenPort screen5 = screenSession.getScreen();
                this.L$0 = screenSession;
                this.label = 2;
                obj = screen5.peek(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenSnapshot = (ScreenSnapshot) obj;
                return screenSnapshot.getProtected() ? null : null;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                AppAccessFallbackKt.rethrowAppAccess(e2);
                return null;
            }
        }
    }

    public final Object playbackFrame(Continuation<? super byte[]> continuation) {
        return TimeoutKt.withTimeoutOrNull(1000L, new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9 A[Catch: Exception -> 0x004a, CancellationException -> 0x004e, TRY_LEAVE, TryCatch #1 {Exception -> 0x004a, blocks: (B:21:0x0045, B:60:0x00b0, B:63:0x00b9), top: B:82:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object currentFrame(Continuation<? super Pair<byte[], Integer>> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ScreenSnapshot screenSnapshot;
        ScreenSnapshot screenSnapshot2;
        Exception e;
        ScreenSnapshot screenSnapshot3;
        byte[] bArr;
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
        Object objScreenshotPng = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objScreenshotPng);
                    if (!this.visionEnabled) {
                        return null;
                    }
                    ScreenPort screen = getScreen();
                    anonymousClass1.label = 1;
                    objScreenshotPng = screen.peek(anonymousClass1);
                    if (objScreenshotPng == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(objScreenshotPng);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        screenSnapshot2 = (ScreenSnapshot) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(objScreenshotPng);
                            bArr = (byte[]) objScreenshotPng;
                            screenSnapshot3 = screenSnapshot2;
                        } catch (Exception e2) {
                            e = e2;
                            AppAccessFallbackKt.rethrowAppAccess(e);
                            screenSnapshot3 = screenSnapshot2;
                            bArr = null;
                        }
                        if (bArr == null) {
                            return null;
                        }
                        int next = this.shots.next();
                        this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot3.getPackageName(), bArr, ScreenSessionKt.screenText(screenSnapshot3)));
                        return TuplesKt.to(bArr, Boxing.boxInt(next));
                    }
                    screenSnapshot3 = (ScreenSnapshot) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objScreenshotPng);
                        if (((Boolean) objScreenshotPng).booleanValue()) {
                            bArr = null;
                            if (bArr == null) {
                                return null;
                            }
                            int next2 = this.shots.next();
                            this.shots.remember(new Recall(next2, this.shots.getStep(), screenSnapshot3.getPackageName(), bArr, ScreenSessionKt.screenText(screenSnapshot3)));
                            return TuplesKt.to(bArr, Boxing.boxInt(next2));
                        }
                        ScreenPort screen2 = getScreen();
                        anonymousClass1.L$0 = screenSnapshot3;
                        anonymousClass1.label = 3;
                        objScreenshotPng = screen2.screenshotPng(anonymousClass1);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = screenSnapshot3;
                        bArr = (byte[]) objScreenshotPng;
                        screenSnapshot3 = screenSnapshot2;
                        if (bArr == null) {
                            return null;
                        }
                        int next3 = this.shots.next();
                        this.shots.remember(new Recall(next3, this.shots.getStep(), screenSnapshot3.getPackageName(), bArr, ScreenSessionKt.screenText(screenSnapshot3)));
                        return TuplesKt.to(bArr, Boxing.boxInt(next3));
                    } catch (Exception e3) {
                        e = e3;
                        screenSnapshot2 = screenSnapshot3;
                        AppAccessFallbackKt.rethrowAppAccess(e);
                        screenSnapshot3 = screenSnapshot2;
                    }
                }
                screenSnapshot = (ScreenSnapshot) objScreenshotPng;
            } catch (CancellationException e4) {
                throw e4;
            }
        } catch (CancellationException e5) {
            throw e5;
        } catch (Exception e6) {
            AppAccessFallbackKt.rethrowAppAccess(e6);
            screenSnapshot = null;
        }
        if (screenSnapshot == null || screenSnapshot.getProtected() || screenSnapshot.getCaptureError() != null) {
            return null;
        }
        if (screenSnapshot.getPackageName() == null && screenSnapshot.getElements().isEmpty() && !screenSnapshot.getHasWindow()) {
            return null;
        }
        try {
            ScreenPort screen3 = getScreen();
            anonymousClass1.L$0 = screenSnapshot;
            anonymousClass1.label = 2;
            Object objIsProtected = screen3.isProtected(anonymousClass1);
            if (objIsProtected == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshot3 = screenSnapshot;
            objScreenshotPng = objIsProtected;
            if (((Boolean) objScreenshotPng).booleanValue()) {
                bArr = null;
                if (bArr == null) {
                    return null;
                }
                int next4 = this.shots.next();
                this.shots.remember(new Recall(next4, this.shots.getStep(), screenSnapshot3.getPackageName(), bArr, ScreenSessionKt.screenText(screenSnapshot3)));
                return TuplesKt.to(bArr, Boxing.boxInt(next4));
            }
            ScreenPort screen4 = getScreen();
            anonymousClass1.L$0 = screenSnapshot3;
            anonymousClass1.label = 3;
            objScreenshotPng = screen4.screenshotPng(anonymousClass1);
            if (objScreenshotPng == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshot2 = screenSnapshot3;
            bArr = (byte[]) objScreenshotPng;
            screenSnapshot3 = screenSnapshot2;
            if (bArr == null) {
                return null;
            }
            int next5 = this.shots.next();
            this.shots.remember(new Recall(next5, this.shots.getStep(), screenSnapshot3.getPackageName(), bArr, ScreenSessionKt.screenText(screenSnapshot3)));
            return TuplesKt.to(bArr, Boxing.boxInt(next5));
        } catch (Exception e7) {
            screenSnapshot2 = screenSnapshot;
            e = e7;
            AppAccessFallbackKt.rethrowAppAccess(e);
            screenSnapshot3 = screenSnapshot2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:104:0x013c  */
    /* JADX WARN: Code duplicated, block: B:105:0x013f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0142  */
    /* JADX WARN: Code duplicated, block: B:115:0x0171  */
    /* JADX WARN: Code duplicated, block: B:118:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x018b A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x019d  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e6 A[Catch: Exception -> 0x004a, CancellationException -> 0x004e, TRY_LEAVE, TryCatch #4 {Exception -> 0x004a, blocks: (B:18:0x0045, B:147:0x01dc, B:150:0x01e6), top: B:186:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x01f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:153:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:165:0x0218  */
    /* JADX WARN: Code duplicated, block: B:168:0x0229  */
    /* JADX WARN: Code duplicated, block: B:174:0x0248  */
    /* JADX WARN: Code duplicated, block: B:176:0x024b  */
    /* JADX WARN: Code duplicated, block: B:193:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[LOOP:0: B:166:0x0223->B:195:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114 A[Catch: Exception -> 0x0061, CancellationException -> 0x0064, TRY_ENTER, TryCatch #9 {CancellationException -> 0x0064, Exception -> 0x0061, blocks: (B:30:0x005c, B:97:0x0126, B:94:0x0114), top: B:188:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0125 A[RETURN] */
    public final Object currentView(Continuation<? super ToolDispatcher.Glance> continuation) throws Exception {
        C14751 c14751;
        ToolExecution toolExecution;
        ScreenSnapshot screenSnapshot;
        ToolExecution toolExecution2;
        ToolExecution toolExecution3;
        Object obj;
        JsonPrimitive jsonPrimitive;
        String content;
        Integer intOrNull;
        Object obj2;
        JsonPrimitive jsonPrimitive2;
        String content2;
        Integer intOrNull2;
        ScreenSnapshot screenSnapshot2;
        Object obj3;
        JsonPrimitive jsonPrimitive3;
        String content3;
        Integer intOrNull3;
        int iIntValue;
        int i;
        byte[] bArr;
        int i2;
        ToolExecution toolExecution4;
        Exception e;
        byte[] frame;
        ToolExecution toolExecution5;
        ArrayDeque<Recall> recalls;
        ListIterator<Recall> listIterator;
        int iNextIndex;
        Integer num;
        if (continuation instanceof C14751) {
            c14751 = (C14751) continuation;
            if ((c14751.label & Integer.MIN_VALUE) != 0) {
                c14751.label -= Integer.MIN_VALUE;
            } else {
                c14751 = new C14751(continuation);
            }
        } else {
            c14751 = new C14751(continuation);
        }
        Object objObserve$default = c14751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    try {
                        try {
                            switch (c14751.label) {
                                case 0:
                                    ResultKt.throwOnFailure(objObserve$default);
                                    if (!this.visionEnabled && !this.adaptiveVision) {
                                        return null;
                                    }
                                    ScreenPort screen = getScreen();
                                    c14751.label = 1;
                                    objObserve$default = screen.peek(c14751);
                                    if (objObserve$default == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    screenSnapshot = (ScreenSnapshot) objObserve$default;
                                    if (screenSnapshot == null) {
                                        return null;
                                    }
                                    if (screenSnapshot.getPackageName() != null && screenSnapshot.getElements().isEmpty() && !screenSnapshot.getHasWindow()) {
                                        return null;
                                    }
                                    if (this.textOnlyDepth > 0) {
                                        c14751.label = 2;
                                        objObserve$default = observe$default(this, false, false, false, c14751, 2, null);
                                        if (objObserve$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        toolExecution3 = (ToolExecution) objObserve$default;
                                        if (toolExecution3 == null) {
                                            return null;
                                        }
                                        obj = toolExecution3.getContent().get((Object) "screenshotId");
                                        if (obj instanceof JsonPrimitive) {
                                            jsonPrimitive = (JsonPrimitive) obj;
                                        } else {
                                            jsonPrimitive = null;
                                        }
                                        if (jsonPrimitive != null || (content = jsonPrimitive.getContent()) == null || (intOrNull = StringsKt.toIntOrNull(content)) == null) {
                                            return null;
                                        }
                                        return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution3.getContent(), "ok")), null, intOrNull.intValue(), toolExecution3.getObservations());
                                    }
                                    if (this.adaptiveVision) {
                                        boolean z = this.visionEnabled;
                                        c14751.label = 3;
                                        objObserve$default = observe$default(this, false, z, false, c14751, 4, null);
                                        if (objObserve$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        toolExecution = (ToolExecution) objObserve$default;
                                        if (toolExecution == null) {
                                            return null;
                                        }
                                        obj2 = toolExecution.getContent().get((Object) "screenshotId");
                                        if (obj2 instanceof JsonPrimitive) {
                                            jsonPrimitive2 = (JsonPrimitive) obj2;
                                        } else {
                                            jsonPrimitive2 = null;
                                        }
                                        if (jsonPrimitive2 != null || (content2 = jsonPrimitive2.getContent()) == null || (intOrNull2 = StringsKt.toIntOrNull(content2)) == null) {
                                            return null;
                                        }
                                        return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution.getContent(), "ok")), toolExecution.getImage(), intOrNull2.intValue(), toolExecution.getObservations());
                                    }
                                    c14751.label = 4;
                                    objObserve$default = observe$default(this, false, false, false, c14751, 6, null);
                                    if (objObserve$default == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    toolExecution2 = (ToolExecution) objObserve$default;
                                    if (toolExecution2 != null || (screenSnapshot2 = this.lastSnapshot) == null) {
                                        return null;
                                    }
                                    obj3 = toolExecution2.getContent().get((Object) "screenshotId");
                                    if (obj3 instanceof JsonPrimitive) {
                                        jsonPrimitive3 = (JsonPrimitive) obj3;
                                    } else {
                                        jsonPrimitive3 = null;
                                    }
                                    if (jsonPrimitive3 != null || (content3 = jsonPrimitive3.getContent()) == null || (intOrNull3 = StringsKt.toIntOrNull(content3)) == null) {
                                        return null;
                                    }
                                    iIntValue = intOrNull3.intValue();
                                    if (screenSnapshot2.getProtected() || screenSnapshot2.getCaptureError() != null) {
                                        i = iIntValue;
                                        bArr = null;
                                    } else {
                                        try {
                                            frame = toolExecution2.getFrame();
                                            if (frame == null) {
                                                ScreenPort screen2 = getScreen();
                                                c14751.L$0 = toolExecution2;
                                                c14751.I$0 = iIntValue;
                                                c14751.label = 5;
                                                Object objIsProtected = screen2.isProtected(c14751);
                                                if (objIsProtected == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                toolExecution5 = toolExecution2;
                                                objObserve$default = objIsProtected;
                                                i2 = iIntValue;
                                                if (((Boolean) objObserve$default).booleanValue()) {
                                                    toolExecution2 = toolExecution5;
                                                    iIntValue = i2;
                                                    frame = null;
                                                } else {
                                                    ScreenPort screen3 = getScreen();
                                                    c14751.L$0 = toolExecution5;
                                                    c14751.I$0 = i2;
                                                    c14751.label = 6;
                                                    objObserve$default = screen3.screenshotPng(c14751);
                                                    if (objObserve$default == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    toolExecution4 = toolExecution5;
                                                    iIntValue = i2;
                                                    frame = (byte[]) objObserve$default;
                                                    toolExecution2 = toolExecution4;
                                                }
                                            }
                                        } catch (Exception e2) {
                                            i2 = iIntValue;
                                            toolExecution4 = toolExecution2;
                                            e = e2;
                                            AppAccessFallbackKt.rethrowAppAccess(e);
                                            toolExecution2 = toolExecution4;
                                        }
                                        bArr = frame;
                                        i = iIntValue;
                                    }
                                    recalls = this.shots.getRecalls();
                                    if (bArr != null) {
                                        ArrayDeque<Recall> arrayDeque = recalls;
                                        listIterator = arrayDeque.listIterator(arrayDeque.size());
                                        while (true) {
                                            if (listIterator.hasPrevious()) {
                                                iNextIndex = -1;
                                            } else if (listIterator.previous().getId() == i) {
                                                iNextIndex = listIterator.nextIndex();
                                            }
                                        }
                                        Integer numBoxInt = Boxing.boxInt(iNextIndex);
                                        num = numBoxInt.intValue() >= 0 ? numBoxInt : null;
                                        if (num != null) {
                                            int iIntValue2 = num.intValue();
                                            Recall recall = recalls.get(iIntValue2);
                                            recalls.set(iIntValue2, new Recall(recall.getId(), recall.getStep(), recall.getApp(), bArr, recall.getElementsText()));
                                        }
                                    }
                                    return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution2.getContent(), "ok")), bArr, i, toolExecution2.getObservations());
                                case 1:
                                    ResultKt.throwOnFailure(objObserve$default);
                                    screenSnapshot = (ScreenSnapshot) objObserve$default;
                                    if (screenSnapshot == null) {
                                        return null;
                                    }
                                    if (screenSnapshot.getPackageName() != null) {
                                        break;
                                    }
                                    if (this.textOnlyDepth > 0) {
                                        c14751.label = 2;
                                        objObserve$default = observe$default(this, false, false, false, c14751, 2, null);
                                        if (objObserve$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        toolExecution3 = (ToolExecution) objObserve$default;
                                        if (toolExecution3 == null) {
                                            return null;
                                        }
                                        obj = toolExecution3.getContent().get((Object) "screenshotId");
                                        if (obj instanceof JsonPrimitive) {
                                            jsonPrimitive = (JsonPrimitive) obj;
                                        } else {
                                            jsonPrimitive = null;
                                        }
                                        if (jsonPrimitive != null) {
                                            break;
                                        }
                                        return null;
                                    }
                                    if (this.adaptiveVision) {
                                        boolean z2 = this.visionEnabled;
                                        c14751.label = 3;
                                        objObserve$default = observe$default(this, false, z2, false, c14751, 4, null);
                                        if (objObserve$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        toolExecution = (ToolExecution) objObserve$default;
                                        if (toolExecution == null) {
                                            return null;
                                        }
                                        obj2 = toolExecution.getContent().get((Object) "screenshotId");
                                        if (obj2 instanceof JsonPrimitive) {
                                            jsonPrimitive2 = (JsonPrimitive) obj2;
                                        } else {
                                            jsonPrimitive2 = null;
                                        }
                                        if (jsonPrimitive2 != null) {
                                            break;
                                        }
                                        return null;
                                    }
                                    c14751.label = 4;
                                    objObserve$default = observe$default(this, false, false, false, c14751, 6, null);
                                    if (objObserve$default == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    toolExecution2 = (ToolExecution) objObserve$default;
                                    if (toolExecution2 != null) {
                                        return null;
                                    }
                                    obj3 = toolExecution2.getContent().get((Object) "screenshotId");
                                    if (obj3 instanceof JsonPrimitive) {
                                        jsonPrimitive3 = (JsonPrimitive) obj3;
                                    } else {
                                        jsonPrimitive3 = null;
                                    }
                                    if (jsonPrimitive3 != null) {
                                        break;
                                    }
                                    return null;
                                case 2:
                                    ResultKt.throwOnFailure(objObserve$default);
                                    toolExecution3 = (ToolExecution) objObserve$default;
                                    if (toolExecution3 == null) {
                                        return null;
                                    }
                                    obj = toolExecution3.getContent().get((Object) "screenshotId");
                                    if (obj instanceof JsonPrimitive) {
                                        jsonPrimitive = (JsonPrimitive) obj;
                                    } else {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        break;
                                    }
                                    return null;
                                case 3:
                                    ResultKt.throwOnFailure(objObserve$default);
                                    toolExecution = (ToolExecution) objObserve$default;
                                    if (toolExecution == null) {
                                        return null;
                                    }
                                    obj2 = toolExecution.getContent().get((Object) "screenshotId");
                                    if (obj2 instanceof JsonPrimitive) {
                                        jsonPrimitive2 = (JsonPrimitive) obj2;
                                    } else {
                                        jsonPrimitive2 = null;
                                    }
                                    if (jsonPrimitive2 != null) {
                                        break;
                                    }
                                    return null;
                                case 4:
                                    ResultKt.throwOnFailure(objObserve$default);
                                    toolExecution2 = (ToolExecution) objObserve$default;
                                    if (toolExecution2 != null) {
                                        return null;
                                    }
                                    obj3 = toolExecution2.getContent().get((Object) "screenshotId");
                                    if (obj3 instanceof JsonPrimitive) {
                                        jsonPrimitive3 = (JsonPrimitive) obj3;
                                    } else {
                                        jsonPrimitive3 = null;
                                    }
                                    if (jsonPrimitive3 != null) {
                                        break;
                                    }
                                    return null;
                                case 5:
                                    i2 = c14751.I$0;
                                    toolExecution5 = (ToolExecution) c14751.L$0;
                                    try {
                                        ResultKt.throwOnFailure(objObserve$default);
                                        if (((Boolean) objObserve$default).booleanValue()) {
                                            toolExecution2 = toolExecution5;
                                            iIntValue = i2;
                                            frame = null;
                                            bArr = frame;
                                            i = iIntValue;
                                            recalls = this.shots.getRecalls();
                                            if (bArr != null) {
                                                ArrayDeque<Recall> arrayDeque2 = recalls;
                                                listIterator = arrayDeque2.listIterator(arrayDeque2.size());
                                                while (true) {
                                                    if (listIterator.hasPrevious()) {
                                                        iNextIndex = -1;
                                                    } else if (listIterator.previous().getId() == i) {
                                                        iNextIndex = listIterator.nextIndex();
                                                    }
                                                }
                                                Integer numBoxInt2 = Boxing.boxInt(iNextIndex);
                                                if (numBoxInt2.intValue() >= 0) {
                                                }
                                                if (num != null) {
                                                    int iIntValue3 = num.intValue();
                                                    Recall recall2 = recalls.get(iIntValue3);
                                                    recalls.set(iIntValue3, new Recall(recall2.getId(), recall2.getStep(), recall2.getApp(), bArr, recall2.getElementsText()));
                                                }
                                            }
                                            return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution2.getContent(), "ok")), bArr, i, toolExecution2.getObservations());
                                        }
                                        ScreenPort screen4 = getScreen();
                                        c14751.L$0 = toolExecution5;
                                        c14751.I$0 = i2;
                                        c14751.label = 6;
                                        objObserve$default = screen4.screenshotPng(c14751);
                                        if (objObserve$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        toolExecution4 = toolExecution5;
                                        iIntValue = i2;
                                        frame = (byte[]) objObserve$default;
                                        toolExecution2 = toolExecution4;
                                        bArr = frame;
                                        i = iIntValue;
                                        recalls = this.shots.getRecalls();
                                        if (bArr != null) {
                                            ArrayDeque<Recall> arrayDeque3 = recalls;
                                            listIterator = arrayDeque3.listIterator(arrayDeque3.size());
                                            while (true) {
                                                if (listIterator.hasPrevious()) {
                                                    iNextIndex = -1;
                                                } else if (listIterator.previous().getId() == i) {
                                                    iNextIndex = listIterator.nextIndex();
                                                }
                                            }
                                            Integer numBoxInt3 = Boxing.boxInt(iNextIndex);
                                            if (numBoxInt3.intValue() >= 0) {
                                            }
                                            if (num != null) {
                                                int iIntValue4 = num.intValue();
                                                Recall recall3 = recalls.get(iIntValue4);
                                                recalls.set(iIntValue4, new Recall(recall3.getId(), recall3.getStep(), recall3.getApp(), bArr, recall3.getElementsText()));
                                            }
                                        }
                                        return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution2.getContent(), "ok")), bArr, i, toolExecution2.getObservations());
                                    } catch (Exception e3) {
                                        e = e3;
                                        toolExecution4 = toolExecution5;
                                        AppAccessFallbackKt.rethrowAppAccess(e);
                                        toolExecution2 = toolExecution4;
                                    }
                                    break;
                                case 6:
                                    i2 = c14751.I$0;
                                    toolExecution4 = (ToolExecution) c14751.L$0;
                                    try {
                                        ResultKt.throwOnFailure(objObserve$default);
                                        iIntValue = i2;
                                        frame = (byte[]) objObserve$default;
                                        toolExecution2 = toolExecution4;
                                    } catch (Exception e4) {
                                        e = e4;
                                        AppAccessFallbackKt.rethrowAppAccess(e);
                                        toolExecution2 = toolExecution4;
                                        iIntValue = i2;
                                        frame = null;
                                    }
                                    bArr = frame;
                                    i = iIntValue;
                                    recalls = this.shots.getRecalls();
                                    if (bArr != null) {
                                        ArrayDeque<Recall> arrayDeque4 = recalls;
                                        listIterator = arrayDeque4.listIterator(arrayDeque4.size());
                                        while (true) {
                                            if (listIterator.hasPrevious()) {
                                                iNextIndex = -1;
                                            } else if (listIterator.previous().getId() == i) {
                                                iNextIndex = listIterator.nextIndex();
                                            }
                                        }
                                        Integer numBoxInt4 = Boxing.boxInt(iNextIndex);
                                        if (numBoxInt4.intValue() >= 0) {
                                        }
                                        if (num != null) {
                                            int iIntValue5 = num.intValue();
                                            Recall recall4 = recalls.get(iIntValue5);
                                            recalls.set(iIntValue5, new Recall(recall4.getId(), recall4.getStep(), recall4.getApp(), bArr, recall4.getElementsText()));
                                        }
                                    }
                                    return new ToolDispatcher.Glance(new JsonObject(MapsKt.minus(toolExecution2.getContent(), "ok")), bArr, i, toolExecution2.getObservations());
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (CancellationException e5) {
                            throw e5;
                        }
                    } catch (CancellationException e6) {
                        throw e6;
                    } catch (Exception e7) {
                        AppAccessFallbackKt.rethrowAppAccess(e7);
                        toolExecution3 = null;
                    }
                } catch (CancellationException e8) {
                    throw e8;
                } catch (Exception e9) {
                    AppAccessFallbackKt.rethrowAppAccess(e9);
                    toolExecution2 = null;
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                AppAccessFallbackKt.rethrowAppAccess(e11);
                screenSnapshot = null;
            }
        } catch (CancellationException e12) {
            throw e12;
        } catch (Exception e13) {
            AppAccessFallbackKt.rethrowAppAccess(e13);
            toolExecution = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object withFrame(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) throws Exception {
        C14901 c14901;
        ToolExecution toolExecution2;
        if (continuation instanceof C14901) {
            c14901 = (C14901) continuation;
            if ((c14901.label & Integer.MIN_VALUE) != 0) {
                c14901.label -= Integer.MIN_VALUE;
            } else {
                c14901 = new C14901(continuation);
            }
        } else {
            c14901 = new C14901(continuation);
        }
        Object obj = c14901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14901.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c14901.L$0 = toolExecution;
            c14901.label = 1;
            Object objCurrentView = currentView(c14901);
            if (objCurrentView == coroutine_suspended) {
                return coroutine_suspended;
            }
            toolExecution2 = toolExecution;
            obj = objCurrentView;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ToolExecution toolExecution3 = (ToolExecution) c14901.L$0;
            ResultKt.throwOnFailure(obj);
            toolExecution2 = toolExecution3;
        }
        ToolDispatcher.Glance glance = (ToolDispatcher.Glance) obj;
        if (glance == null) {
            return toolExecution2;
        }
        JsonObject jsonObject = new JsonObject(MapsKt.plus(MapsKt.plus(toolExecution2.getContent(), TuplesKt.to("screen", glance.getContent())), TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(glance.getImageId())))));
        List listListOfNotNull = CollectionsKt.listOfNotNull(glance.getImage());
        Object obj2 = glance.getContent().get((Object) "elements");
        JsonArray screenElements = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (screenElements == null) {
            screenElements = toolExecution2.getScreenElements();
        }
        return ToolExecution.with$default(toolExecution2, jsonObject, null, null, listListOfNotNull, null, screenElements, glance.getImage() != null ? CollectionsKt.listOf(Boxing.boxInt(glance.getImageId())) : CollectionsKt.emptyList(), CollectionsKt.plus((Collection) toolExecution2.getObservations(), (Iterable) glance.getObservations()), null, 0L, null, null, 3862, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0262  */
    /* JADX WARN: Code duplicated, block: B:105:0x0278  */
    /* JADX WARN: Code duplicated, block: B:108:0x0286  */
    /* JADX WARN: Code duplicated, block: B:110:0x0296  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02be  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:129:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x0321  */
    /* JADX WARN: Code duplicated, block: B:133:0x0327  */
    /* JADX WARN: Code duplicated, block: B:134:0x0334  */
    /* JADX WARN: Code duplicated, block: B:137:0x0344  */
    /* JADX WARN: Code duplicated, block: B:138:0x0349  */
    /* JADX WARN: Code duplicated, block: B:141:0x035a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x035c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0366  */
    /* JADX WARN: Code duplicated, block: B:147:0x036b  */
    /* JADX WARN: Code duplicated, block: B:152:0x037b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0380  */
    /* JADX WARN: Code duplicated, block: B:159:0x0388  */
    /* JADX WARN: Code duplicated, block: B:162:0x038d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x038f  */
    /* JADX WARN: Code duplicated, block: B:172:0x03be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:184:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:187:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:190:0x0400 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x040d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0411  */
    /* JADX WARN: Code duplicated, block: B:200:0x0446  */
    /* JADX WARN: Code duplicated, block: B:201:0x0448  */
    /* JADX WARN: Code duplicated, block: B:204:0x044f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0452  */
    /* JADX WARN: Code duplicated, block: B:207:0x0456  */
    /* JADX WARN: Code duplicated, block: B:209:0x045c  */
    /* JADX WARN: Code duplicated, block: B:212:0x0476  */
    /* JADX WARN: Code duplicated, block: B:213:0x047f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0116  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0183  */
    /* JADX WARN: Code duplicated, block: B:69:0x018b  */
    /* JADX WARN: Code duplicated, block: B:70:0x018d  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202  */
    /* JADX WARN: Code duplicated, block: B:87:0x0209  */
    /* JADX WARN: Code duplicated, block: B:89:0x0215  */
    /* JADX WARN: Code duplicated, block: B:92:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x0236  */
    /* JADX WARN: Code duplicated, block: B:96:0x0244  */
    /* JADX WARN: Code duplicated, block: B:98:0x0254  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v4, types: [com.wangzan101.mika.core.tool.ToolExecution] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24, types: [com.wangzan101.mika.core.tool.ToolExecution] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r34v0, types: [com.wangzan101.mika.core.screen.uistate.ScreenSession] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    public final Object withScreen(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) throws Exception {
        C14911 c14911;
        ToolExecution toolExecution2;
        ModelSnapshot latest;
        int i;
        ScreenSnapshot screen;
        Object tree;
        int i2;
        ?? r4;
        TreeCheck tree2;
        List<VisibleTextLine> listComponent2;
        String ocrStatus;
        int next;
        boolean z;
        JsonObject jsonObjectBetween;
        Map mapEmptyMap;
        Map mapEmptyMap2;
        Map mapEmptyMap3;
        OpenedElsewhere opened;
        Map mapEmptyMap4;
        WebInfo web;
        Map mapEmptyMap5;
        String strQuality;
        Map mapEmptyMap6;
        Map mapEmptyMap7;
        String captureError;
        String strUnreadable;
        String strTreeHint;
        Map mapEmptyMap8;
        List<VisibleTextLine> list;
        JsonObject jsonObject;
        PageDialog dialog;
        List<VisibleTextLine> listEmptyList;
        JsonObject jsonObjectJson;
        List<VisibleTextLine> listEmptyList2;
        String strObservationText;
        Observation observationInterfaceRead;
        String reason;
        int i3;
        ?? r2;
        int i4;
        ?? r17;
        JsonObject jsonObject2;
        ScreenSnapshot screenSnapshot;
        byte[] bArr;
        byte[] bArr2;
        byte[] frame;
        byte[] bArr3;
        List<byte[]> images;
        List<Integer> imageIds;
        ?? r3;
        if (continuation instanceof C14911) {
            c14911 = (C14911) continuation;
            if ((c14911.label & Integer.MIN_VALUE) != 0) {
                c14911.label -= Integer.MIN_VALUE;
            } else {
                c14911 = new C14911(continuation);
            }
        } else {
            c14911 = new C14911(continuation);
        }
        Object objScreenshotPng = c14911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = c14911.label;
        try {
            try {
                try {
                    if (r5 == 0) {
                        ResultKt.throwOnFailure(objScreenshotPng);
                        try {
                            ScreenPort screen2 = getScreen();
                            ToolExecution toolExecution3 = toolExecution;
                            c14911.L$0 = toolExecution3;
                            c14911.label = 1;
                            toolExecution2 = toolExecution3;
                            if (screen2.waitStable(1500L, c14911) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Exception e) {
                            e = e;
                            r5 = toolExecution;
                            AppAccessFallbackKt.rethrowAppAccess(e);
                            return r5;
                        }
                    } else {
                        if (r5 != 1) {
                            if (r5 != 2) {
                                if (r5 != 3) {
                                    if (r5 != 4) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    i3 = c14911.I$1;
                                    i4 = c14911.I$0;
                                    reason = (String) c14911.L$5;
                                    observationInterfaceRead = (Observation) c14911.L$4;
                                    strObservationText = (String) c14911.L$3;
                                    jsonObject = (JsonObject) c14911.L$2;
                                    screen = (ScreenSnapshot) c14911.L$1;
                                    r2 = (ToolExecution) c14911.L$0;
                                    try {
                                        ResultKt.throwOnFailure(objScreenshotPng);
                                        r2 = r2;
                                        bArr = (byte[]) objScreenshotPng;
                                        next = i4;
                                        r3 = r2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        AppAccessFallbackKt.rethrowAppAccess(e);
                                        next = i4;
                                        bArr = null;
                                        r3 = r2;
                                    }
                                    r17 = r3;
                                    jsonObject2 = jsonObject;
                                    screenSnapshot = screen;
                                    String str = strObservationText;
                                    if (bArr == null && this.visionEnabled) {
                                        bArr2 = bArr;
                                    } else {
                                        bArr2 = null;
                                    }
                                    Observation observation = observationInterfaceRead;
                                    this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str));
                                    if (bArr2 != null || i3 == 0 || !r17.getImages().isEmpty()) {
                                        bArr2 = null;
                                    }
                                    if (reason != null) {
                                        jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                                    }
                                    JsonObject jsonObject3 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                                    frame = r17.getFrame();
                                    if (frame == null) {
                                        bArr3 = frame;
                                    } else if (bArr == null && this.recordFrames) {
                                        bArr3 = bArr;
                                    } else {
                                        bArr3 = null;
                                    }
                                    if (bArr2 != null || (images = CollectionsKt.listOf(bArr2)) == null) {
                                        images = r17.getImages();
                                    }
                                    List<byte[]> list2 = images;
                                    JsonArray first = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                                    if (bArr2 != null) {
                                        imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                                    } else {
                                        imageIds = r17.getImageIds();
                                    }
                                    return ToolExecution.with$default(r17, jsonObject3, null, bArr3, list2, null, first, imageIds, null, null, 0L, null, null, 3986, null).observing(observation);
                                }
                                int i5 = c14911.I$0;
                                ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) c14911.L$2;
                                latest = (ModelSnapshot) c14911.L$1;
                                ToolExecution toolExecution4 = (ToolExecution) c14911.L$0;
                                ResultKt.throwOnFailure(objScreenshotPng);
                                i2 = i5;
                                r4 = toolExecution4;
                                screen = screenSnapshot2;
                                TreeRead treeRead = (TreeRead) objScreenshotPng;
                                tree2 = treeRead.getTree();
                                listComponent2 = treeRead.component2();
                                ocrStatus = treeRead.getOcrStatus();
                                next = this.shots.next();
                                if (screen.getProtected()) {
                                    this.shown = null;
                                    this.chain.clear();
                                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", latest.getSnapshotId());
                                    JsonElementBuildersKt.put(jsonObjectBuilder, ScreenFamily.APP_PLACE, screen.getPackageName());
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "full", Boxing.boxBoolean(false));
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "protected", Boxing.boxBoolean(true));
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "hint", ToolResultsKt.getHINT_PROTECTED());
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "screenshotId", Boxing.boxInt(next));
                                    jsonObject = jsonObjectBuilder.build();
                                } else {
                                    InterfaceUpdate interfaceUpdate = InterfaceUpdate.INSTANCE;
                                    ModelSnapshot modelSnapshot = this.shown;
                                    if (i2 != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    jsonObjectBetween = interfaceUpdate.between(modelSnapshot, latest, z, getModelElementsLimit());
                                    this.shown = latest;
                                    if (Intrinsics.areEqual(jsonObjectBetween.get((Object) "full"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                        this.chain.clear();
                                    }
                                    this.chain.add(latest.getSnapshotId());
                                    Map mapPlus = MapsKt.plus(jsonObjectBetween, TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(next))));
                                    if (listComponent2 != null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("visibleText", VisibleText.INSTANCE.json(listComponent2)))) == null) {
                                        mapEmptyMap = MapsKt.emptyMap();
                                    }
                                    Map mapPlus2 = MapsKt.plus(mapPlus, mapEmptyMap);
                                    if (Intrinsics.areEqual(this.surface.getId(), "phone")) {
                                        ScreenMap screenMap = ScreenMap.INSTANCE;
                                        if (listComponent2 == null) {
                                            listEmptyList = CollectionsKt.emptyList();
                                        } else {
                                            listEmptyList = listComponent2;
                                        }
                                        jsonObjectJson = screenMap.json(screen, listEmptyList);
                                        if (jsonObjectJson != null || (mapEmptyMap2 = MapsKt.mapOf(TuplesKt.to("screenMap", jsonObjectJson))) == null) {
                                            mapEmptyMap2 = MapsKt.emptyMap();
                                        }
                                    } else {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus3 = MapsKt.plus(mapPlus2, mapEmptyMap2);
                                    if (screen.getChangedDuringRead()) {
                                        mapEmptyMap3 = MapsKt.mapOf(TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ToolResultsKt.getNOTE_CHANGED_DURING_READ())));
                                    } else {
                                        mapEmptyMap3 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus4 = MapsKt.plus(mapPlus3, mapEmptyMap3);
                                    opened = screen.getOpened();
                                    if (opened != null || (mapEmptyMap4 = MapsKt.mapOf(TuplesKt.to("opened", openedJson(opened)))) == null) {
                                        mapEmptyMap4 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus5 = MapsKt.plus(mapPlus4, mapEmptyMap4);
                                    web = screen.getWeb();
                                    if (web != null || (dialog = web.getDialog()) == null || (mapEmptyMap5 = MapsKt.mapOf(TuplesKt.to("dialog", ScreenSessionKt.dialogJson(dialog)))) == null) {
                                        mapEmptyMap5 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus6 = MapsKt.plus(mapPlus5, mapEmptyMap5);
                                    strQuality = quality(tree2);
                                    if (strQuality != null || (mapEmptyMap6 = MapsKt.mapOf(TuplesKt.to("treeQuality", JsonElementKt.JsonPrimitive(strQuality)))) == null) {
                                        mapEmptyMap6 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus7 = MapsKt.plus(mapPlus6, mapEmptyMap6);
                                    if (ocrStatus != null || (mapEmptyMap7 = MapsKt.mapOf(TuplesKt.to(OptionalModuleUtils.OCR, JsonElementKt.JsonPrimitive(ocrStatus)))) == null) {
                                        mapEmptyMap7 = MapsKt.emptyMap();
                                    }
                                    Map mapPlus8 = MapsKt.plus(mapPlus7, mapEmptyMap7);
                                    captureError = screen.getCaptureError();
                                    if (captureError != null || (mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("captureError", JsonElementKt.JsonPrimitive(captureError)), TuplesKt.to("hint", JsonElementKt.JsonPrimitive(ToolResultsKt.getHINT_DISPLAY_CAPTURE())))) == null) {
                                        strUnreadable = unreadable(screen);
                                        if (strUnreadable == null) {
                                            strTreeHint = treeHint(tree2, ocrStatus);
                                            if (strTreeHint != null) {
                                                mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                            } else {
                                                mapEmptyMap8 = MapsKt.emptyMap();
                                            }
                                        } else {
                                            list = listComponent2;
                                            if (list != null && !list.isEmpty()) {
                                                strUnreadable = null;
                                            }
                                            if (strUnreadable != null || (mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("readable", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))), TuplesKt.to("hint", JsonElementKt.JsonPrimitive(unreadableHint(screen, tree2, ocrStatus))))) == null) {
                                                strTreeHint = treeHint(tree2, ocrStatus);
                                                if (strTreeHint != null) {
                                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                                } else {
                                                    mapEmptyMap8 = MapsKt.emptyMap();
                                                }
                                            }
                                        }
                                    }
                                    jsonObject = new JsonObject(MapsKt.plus(mapPlus8, mapEmptyMap8));
                                }
                                if (listComponent2 == null) {
                                    listEmptyList2 = CollectionsKt.emptyList();
                                } else {
                                    listEmptyList2 = listComponent2;
                                }
                                strObservationText = ScreenSessionKt.observationText(screen, listEmptyList2);
                                if (Intrinsics.areEqual(this.lastRead.invoke(), strObservationText)) {
                                    observationInterfaceRead = null;
                                } else {
                                    if (listComponent2 == null) {
                                        listComponent2 = CollectionsKt.emptyList();
                                    }
                                    observationInterfaceRead = interfaceRead(screen, listComponent2);
                                }
                                if (!this.adaptiveVision && this.visionEnabled && tree2.getPoor()) {
                                    reason = tree2.getReason();
                                } else {
                                    reason = null;
                                }
                                if (this.visionEnabled || (this.adaptiveVision && reason == null)) {
                                    i3 = 0;
                                } else {
                                    i3 = 1;
                                }
                                if (!(this.recordFrames && i3 == 0) && this.textOnlyDepth == 0 && !screen.getProtected() && screen.getCaptureError() == null) {
                                    try {
                                        ScreenPort screen3 = getScreen();
                                        c14911.L$0 = r4;
                                        c14911.L$1 = screen;
                                        c14911.L$2 = jsonObject;
                                        c14911.L$3 = strObservationText;
                                        c14911.L$4 = observationInterfaceRead;
                                        c14911.L$5 = reason;
                                        c14911.I$0 = next;
                                        c14911.I$1 = i3;
                                        c14911.label = 4;
                                        objScreenshotPng = screen3.screenshotPng(c14911);
                                        if (objScreenshotPng == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r2 = r4;
                                        i4 = next;
                                        bArr = (byte[]) objScreenshotPng;
                                        next = i4;
                                        r3 = r2;
                                        r17 = r3;
                                        jsonObject2 = jsonObject;
                                        screenSnapshot = screen;
                                    } catch (Exception e3) {
                                        e = e3;
                                        r2 = r4;
                                        i4 = next;
                                        AppAccessFallbackKt.rethrowAppAccess(e);
                                        next = i4;
                                        bArr = null;
                                        r3 = r2;
                                    }
                                } else {
                                    r17 = r4;
                                    jsonObject2 = jsonObject;
                                    screenSnapshot = screen;
                                    bArr = null;
                                }
                                String str2 = strObservationText;
                                if (bArr == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                Observation observation2 = observationInterfaceRead;
                                this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str2));
                                if (bArr2 != null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                if (reason != null) {
                                    jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                                }
                                JsonObject jsonObject4 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                                frame = r17.getFrame();
                                if (frame == null) {
                                    bArr3 = frame;
                                } else if (bArr == null) {
                                    bArr3 = null;
                                } else {
                                    bArr3 = null;
                                }
                                if (bArr2 != null) {
                                    images = r17.getImages();
                                } else {
                                    images = r17.getImages();
                                }
                                List<byte[]> list3 = images;
                                JsonArray first2 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                                if (bArr2 != null) {
                                    imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                                } else {
                                    imageIds = r17.getImageIds();
                                }
                                return ToolExecution.with$default(r17, jsonObject4, null, bArr3, list3, null, first2, imageIds, null, null, 0L, null, null, 3986, null).observing(observation2);
                            }
                            ToolExecution toolExecution5 = (ToolExecution) c14911.L$0;
                            ResultKt.throwOnFailure(objScreenshotPng);
                            r5 = toolExecution5;
                            RefStabilizer refStabilizer = this.stabilizer;
                            Intrinsics.checkNotNull(refStabilizer);
                            latest = refStabilizer.getLatest();
                            Intrinsics.checkNotNull(latest);
                            Set<String> set = this.visible;
                            if (!this.chain.isEmpty() || this.chain.size() - 1 >= 5) {
                                i = 0;
                            } else {
                                if (set != null) {
                                    List<String> list4 = this.chain;
                                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                        Iterator it = list4.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (!set.contains((String) it.next())) {
                                                    i = 0;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = 1;
                            }
                            screen = latest.getScreen();
                            c14911.L$0 = r5;
                            c14911.L$1 = latest;
                            c14911.L$2 = screen;
                            c14911.I$0 = i;
                            c14911.label = 3;
                            tree = readTree(screen, c14911);
                            if (tree == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i2 = i;
                            objScreenshotPng = tree;
                            r4 = r5;
                            TreeRead treeRead2 = (TreeRead) objScreenshotPng;
                            tree2 = treeRead2.getTree();
                            listComponent2 = treeRead2.component2();
                            ocrStatus = treeRead2.getOcrStatus();
                            next = this.shots.next();
                            if (screen.getProtected()) {
                                this.shown = null;
                                this.chain.clear();
                                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(jsonObjectBuilder2, "snapshotId", latest.getSnapshotId());
                                JsonElementBuildersKt.put(jsonObjectBuilder2, ScreenFamily.APP_PLACE, screen.getPackageName());
                                JsonElementBuildersKt.put(jsonObjectBuilder2, "full", Boxing.boxBoolean(false));
                                JsonElementBuildersKt.put(jsonObjectBuilder2, "protected", Boxing.boxBoolean(true));
                                JsonElementBuildersKt.put(jsonObjectBuilder2, "hint", ToolResultsKt.getHINT_PROTECTED());
                                JsonElementBuildersKt.put(jsonObjectBuilder2, "screenshotId", Boxing.boxInt(next));
                                jsonObject = jsonObjectBuilder2.build();
                            } else {
                                InterfaceUpdate interfaceUpdate2 = InterfaceUpdate.INSTANCE;
                                ModelSnapshot modelSnapshot2 = this.shown;
                                if (i2 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                jsonObjectBetween = interfaceUpdate2.between(modelSnapshot2, latest, z, getModelElementsLimit());
                                this.shown = latest;
                                if (Intrinsics.areEqual(jsonObjectBetween.get((Object) "full"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                    this.chain.clear();
                                }
                                this.chain.add(latest.getSnapshotId());
                                Map mapPlus9 = MapsKt.plus(jsonObjectBetween, TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(next))));
                                if (listComponent2 != null) {
                                    mapEmptyMap = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap = MapsKt.emptyMap();
                                }
                                Map mapPlus10 = MapsKt.plus(mapPlus9, mapEmptyMap);
                                if (Intrinsics.areEqual(this.surface.getId(), "phone")) {
                                    ScreenMap screenMap2 = ScreenMap.INSTANCE;
                                    if (listComponent2 == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    } else {
                                        listEmptyList = listComponent2;
                                    }
                                    jsonObjectJson = screenMap2.json(screen, listEmptyList);
                                    if (jsonObjectJson != null) {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    } else {
                                        mapEmptyMap2 = MapsKt.emptyMap();
                                    }
                                } else {
                                    mapEmptyMap2 = MapsKt.emptyMap();
                                }
                                Map mapPlus11 = MapsKt.plus(mapPlus10, mapEmptyMap2);
                                if (screen.getChangedDuringRead()) {
                                    mapEmptyMap3 = MapsKt.mapOf(TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ToolResultsKt.getNOTE_CHANGED_DURING_READ())));
                                } else {
                                    mapEmptyMap3 = MapsKt.emptyMap();
                                }
                                Map mapPlus12 = MapsKt.plus(mapPlus11, mapEmptyMap3);
                                opened = screen.getOpened();
                                if (opened != null) {
                                    mapEmptyMap4 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap4 = MapsKt.emptyMap();
                                }
                                Map mapPlus13 = MapsKt.plus(mapPlus12, mapEmptyMap4);
                                web = screen.getWeb();
                                if (web != null) {
                                    mapEmptyMap5 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap5 = MapsKt.emptyMap();
                                }
                                Map mapPlus14 = MapsKt.plus(mapPlus13, mapEmptyMap5);
                                strQuality = quality(tree2);
                                if (strQuality != null) {
                                    mapEmptyMap6 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap6 = MapsKt.emptyMap();
                                }
                                Map mapPlus15 = MapsKt.plus(mapPlus14, mapEmptyMap6);
                                if (ocrStatus != null) {
                                    mapEmptyMap7 = MapsKt.emptyMap();
                                } else {
                                    mapEmptyMap7 = MapsKt.emptyMap();
                                }
                                Map mapPlus16 = MapsKt.plus(mapPlus15, mapEmptyMap7);
                                captureError = screen.getCaptureError();
                                if (captureError != null) {
                                    strUnreadable = unreadable(screen);
                                    if (strUnreadable == null) {
                                        strTreeHint = treeHint(tree2, ocrStatus);
                                        if (strTreeHint != null) {
                                            mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                        } else {
                                            mapEmptyMap8 = MapsKt.emptyMap();
                                        }
                                    } else {
                                        list = listComponent2;
                                        if (list != null) {
                                            strUnreadable = null;
                                        }
                                        if (strUnreadable != null) {
                                            strTreeHint = treeHint(tree2, ocrStatus);
                                            if (strTreeHint != null) {
                                                mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                            } else {
                                                mapEmptyMap8 = MapsKt.emptyMap();
                                            }
                                        } else {
                                            strTreeHint = treeHint(tree2, ocrStatus);
                                            if (strTreeHint != null) {
                                                mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                            } else {
                                                mapEmptyMap8 = MapsKt.emptyMap();
                                            }
                                        }
                                    }
                                } else {
                                    strUnreadable = unreadable(screen);
                                    if (strUnreadable == null) {
                                        strTreeHint = treeHint(tree2, ocrStatus);
                                        if (strTreeHint != null) {
                                            mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                        } else {
                                            mapEmptyMap8 = MapsKt.emptyMap();
                                        }
                                    } else {
                                        list = listComponent2;
                                        if (list != null) {
                                            strUnreadable = null;
                                        }
                                        if (strUnreadable != null) {
                                            strTreeHint = treeHint(tree2, ocrStatus);
                                            if (strTreeHint != null) {
                                                mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                            } else {
                                                mapEmptyMap8 = MapsKt.emptyMap();
                                            }
                                        } else {
                                            strTreeHint = treeHint(tree2, ocrStatus);
                                            if (strTreeHint != null) {
                                                mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                            } else {
                                                mapEmptyMap8 = MapsKt.emptyMap();
                                            }
                                        }
                                    }
                                }
                                jsonObject = new JsonObject(MapsKt.plus(mapPlus16, mapEmptyMap8));
                            }
                            if (listComponent2 == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            } else {
                                listEmptyList2 = listComponent2;
                            }
                            strObservationText = ScreenSessionKt.observationText(screen, listEmptyList2);
                            if (Intrinsics.areEqual(this.lastRead.invoke(), strObservationText)) {
                                if (listComponent2 == null) {
                                    listComponent2 = CollectionsKt.emptyList();
                                }
                                observationInterfaceRead = interfaceRead(screen, listComponent2);
                            } else {
                                observationInterfaceRead = null;
                            }
                            if (!this.adaptiveVision) {
                                reason = null;
                            } else {
                                reason = null;
                            }
                            if (this.visionEnabled) {
                                i3 = 0;
                            } else {
                                i3 = 0;
                            }
                            if (this.recordFrames) {
                                ScreenPort screen4 = getScreen();
                                c14911.L$0 = r4;
                                c14911.L$1 = screen;
                                c14911.L$2 = jsonObject;
                                c14911.L$3 = strObservationText;
                                c14911.L$4 = observationInterfaceRead;
                                c14911.L$5 = reason;
                                c14911.I$0 = next;
                                c14911.I$1 = i3;
                                c14911.label = 4;
                                objScreenshotPng = screen4.screenshotPng(c14911);
                                if (objScreenshotPng == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r4;
                                i4 = next;
                                bArr = (byte[]) objScreenshotPng;
                                next = i4;
                                r3 = r2;
                                r17 = r3;
                                jsonObject2 = jsonObject;
                                screenSnapshot = screen;
                                String str3 = strObservationText;
                                if (bArr == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                Observation observation3 = observationInterfaceRead;
                                this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str3));
                                if (bArr2 != null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = null;
                                }
                                if (reason != null) {
                                    jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                                }
                                JsonObject jsonObject5 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                                frame = r17.getFrame();
                                if (frame == null) {
                                    bArr3 = frame;
                                } else if (bArr == null) {
                                    bArr3 = null;
                                } else {
                                    bArr3 = null;
                                }
                                if (bArr2 != null) {
                                    images = r17.getImages();
                                } else {
                                    images = r17.getImages();
                                }
                                List<byte[]> list5 = images;
                                JsonArray first3 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                                if (bArr2 != null) {
                                    imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                                } else {
                                    imageIds = r17.getImageIds();
                                }
                                return ToolExecution.with$default(r17, jsonObject5, null, bArr3, list5, null, first3, imageIds, null, null, 0L, null, null, 3986, null).observing(observation3);
                            }
                            ScreenPort screen5 = getScreen();
                            c14911.L$0 = r4;
                            c14911.L$1 = screen;
                            c14911.L$2 = jsonObject;
                            c14911.L$3 = strObservationText;
                            c14911.L$4 = observationInterfaceRead;
                            c14911.L$5 = reason;
                            c14911.I$0 = next;
                            c14911.I$1 = i3;
                            c14911.label = 4;
                            objScreenshotPng = screen5.screenshotPng(c14911);
                            if (objScreenshotPng == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r2 = r4;
                            i4 = next;
                            bArr = (byte[]) objScreenshotPng;
                            next = i4;
                            r3 = r2;
                            r17 = r3;
                            jsonObject2 = jsonObject;
                            screenSnapshot = screen;
                            String str4 = strObservationText;
                            if (bArr == null) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            Observation observation4 = observationInterfaceRead;
                            this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str4));
                            if (bArr2 != null) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            if (reason != null) {
                                jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                            }
                            JsonObject jsonObject6 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                            frame = r17.getFrame();
                            if (frame == null) {
                                bArr3 = frame;
                            } else if (bArr == null) {
                                bArr3 = null;
                            } else {
                                bArr3 = null;
                            }
                            if (bArr2 != null) {
                                images = r17.getImages();
                            } else {
                                images = r17.getImages();
                            }
                            List<byte[]> list6 = images;
                            JsonArray first4 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                            if (bArr2 != null) {
                                imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                            } else {
                                imageIds = r17.getImageIds();
                            }
                            return ToolExecution.with$default(r17, jsonObject6, null, bArr3, list6, null, first4, imageIds, null, null, 0L, null, null, 3986, null).observing(observation4);
                            r17 = r4;
                            jsonObject2 = jsonObject;
                            screenSnapshot = screen;
                            bArr = null;
                            String str5 = strObservationText;
                            if (bArr == null) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            Observation observation5 = observationInterfaceRead;
                            this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str5));
                            if (bArr2 != null) {
                                bArr2 = null;
                            } else {
                                bArr2 = null;
                            }
                            if (reason != null) {
                                jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                            }
                            JsonObject jsonObject7 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                            frame = r17.getFrame();
                            if (frame == null) {
                                bArr3 = frame;
                            } else if (bArr == null) {
                                bArr3 = null;
                            } else {
                                bArr3 = null;
                            }
                            if (bArr2 != null) {
                                images = r17.getImages();
                            } else {
                                images = r17.getImages();
                            }
                            List<byte[]> list7 = images;
                            JsonArray first5 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                            if (bArr2 != null) {
                                imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                            } else {
                                imageIds = r17.getImageIds();
                            }
                            return ToolExecution.with$default(r17, jsonObject7, null, bArr3, list7, null, first5, imageIds, null, null, 0L, null, null, 3986, null).observing(observation5);
                        }
                        ToolExecution toolExecution6 = (ToolExecution) c14911.L$0;
                        ResultKt.throwOnFailure(objScreenshotPng);
                        toolExecution2 = toolExecution6;
                    }
                    c14911.L$0 = toolExecution2;
                    c14911.label = 2;
                    r5 = toolExecution2;
                    if (snapshot$default(this, false, c14911, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    RefStabilizer refStabilizer2 = this.stabilizer;
                    Intrinsics.checkNotNull(refStabilizer2);
                    latest = refStabilizer2.getLatest();
                    Intrinsics.checkNotNull(latest);
                    Set<String> set2 = this.visible;
                    if (this.chain.isEmpty()) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    screen = latest.getScreen();
                    c14911.L$0 = r5;
                    c14911.L$1 = latest;
                    c14911.L$2 = screen;
                    c14911.I$0 = i;
                    c14911.label = 3;
                    tree = readTree(screen, c14911);
                    if (tree == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i2 = i;
                    objScreenshotPng = tree;
                    r4 = r5;
                    TreeRead treeRead3 = (TreeRead) objScreenshotPng;
                    tree2 = treeRead3.getTree();
                    listComponent2 = treeRead3.component2();
                    ocrStatus = treeRead3.getOcrStatus();
                    next = this.shots.next();
                    if (screen.getProtected()) {
                        this.shown = null;
                        this.chain.clear();
                        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "snapshotId", latest.getSnapshotId());
                        JsonElementBuildersKt.put(jsonObjectBuilder3, ScreenFamily.APP_PLACE, screen.getPackageName());
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "full", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "protected", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "hint", ToolResultsKt.getHINT_PROTECTED());
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "screenshotId", Boxing.boxInt(next));
                        jsonObject = jsonObjectBuilder3.build();
                    } else {
                        InterfaceUpdate interfaceUpdate3 = InterfaceUpdate.INSTANCE;
                        ModelSnapshot modelSnapshot3 = this.shown;
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        jsonObjectBetween = interfaceUpdate3.between(modelSnapshot3, latest, z, getModelElementsLimit());
                        this.shown = latest;
                        if (Intrinsics.areEqual(jsonObjectBetween.get((Object) "full"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            this.chain.clear();
                        }
                        this.chain.add(latest.getSnapshotId());
                        Map mapPlus17 = MapsKt.plus(jsonObjectBetween, TuplesKt.to("screenshotId", JsonElementKt.JsonPrimitive(Boxing.boxInt(next))));
                        if (listComponent2 != null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        Map mapPlus18 = MapsKt.plus(mapPlus17, mapEmptyMap);
                        if (Intrinsics.areEqual(this.surface.getId(), "phone")) {
                            ScreenMap screenMap3 = ScreenMap.INSTANCE;
                            if (listComponent2 == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                listEmptyList = listComponent2;
                            }
                            jsonObjectJson = screenMap3.json(screen, listEmptyList);
                            if (jsonObjectJson != null) {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            } else {
                                mapEmptyMap2 = MapsKt.emptyMap();
                            }
                        } else {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                        Map mapPlus19 = MapsKt.plus(mapPlus18, mapEmptyMap2);
                        if (screen.getChangedDuringRead()) {
                            mapEmptyMap3 = MapsKt.mapOf(TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ToolResultsKt.getNOTE_CHANGED_DURING_READ())));
                        } else {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        }
                        Map mapPlus110 = MapsKt.plus(mapPlus19, mapEmptyMap3);
                        opened = screen.getOpened();
                        if (opened != null) {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap4 = MapsKt.emptyMap();
                        }
                        Map mapPlus111 = MapsKt.plus(mapPlus110, mapEmptyMap4);
                        web = screen.getWeb();
                        if (web != null) {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap5 = MapsKt.emptyMap();
                        }
                        Map mapPlus112 = MapsKt.plus(mapPlus111, mapEmptyMap5);
                        strQuality = quality(tree2);
                        if (strQuality != null) {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap6 = MapsKt.emptyMap();
                        }
                        Map mapPlus113 = MapsKt.plus(mapPlus112, mapEmptyMap6);
                        if (ocrStatus != null) {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap7 = MapsKt.emptyMap();
                        }
                        Map mapPlus114 = MapsKt.plus(mapPlus113, mapEmptyMap7);
                        captureError = screen.getCaptureError();
                        if (captureError != null) {
                            strUnreadable = unreadable(screen);
                            if (strUnreadable == null) {
                                strTreeHint = treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        } else {
                            strUnreadable = unreadable(screen);
                            if (strUnreadable == null) {
                                strTreeHint = treeHint(tree2, ocrStatus);
                                if (strTreeHint != null) {
                                    mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                } else {
                                    mapEmptyMap8 = MapsKt.emptyMap();
                                }
                            } else {
                                list = listComponent2;
                                if (list != null) {
                                    strUnreadable = null;
                                }
                                if (strUnreadable != null) {
                                    strTreeHint = treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                } else {
                                    strTreeHint = treeHint(tree2, ocrStatus);
                                    if (strTreeHint != null) {
                                        mapEmptyMap8 = MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(strTreeHint)));
                                    } else {
                                        mapEmptyMap8 = MapsKt.emptyMap();
                                    }
                                }
                            }
                        }
                        jsonObject = new JsonObject(MapsKt.plus(mapPlus114, mapEmptyMap8));
                    }
                    if (listComponent2 == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    } else {
                        listEmptyList2 = listComponent2;
                    }
                    strObservationText = ScreenSessionKt.observationText(screen, listEmptyList2);
                    if (Intrinsics.areEqual(this.lastRead.invoke(), strObservationText)) {
                        if (listComponent2 == null) {
                            listComponent2 = CollectionsKt.emptyList();
                        }
                        observationInterfaceRead = interfaceRead(screen, listComponent2);
                    } else {
                        observationInterfaceRead = null;
                    }
                    if (!this.adaptiveVision) {
                        reason = null;
                    } else {
                        reason = null;
                    }
                    if (this.visionEnabled) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                    if (this.recordFrames) {
                        ScreenPort screen6 = getScreen();
                        c14911.L$0 = r4;
                        c14911.L$1 = screen;
                        c14911.L$2 = jsonObject;
                        c14911.L$3 = strObservationText;
                        c14911.L$4 = observationInterfaceRead;
                        c14911.L$5 = reason;
                        c14911.I$0 = next;
                        c14911.I$1 = i3;
                        c14911.label = 4;
                        objScreenshotPng = screen6.screenshotPng(c14911);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = r4;
                        i4 = next;
                        bArr = (byte[]) objScreenshotPng;
                        next = i4;
                        r3 = r2;
                        r17 = r3;
                        jsonObject2 = jsonObject;
                        screenSnapshot = screen;
                        String str6 = strObservationText;
                        if (bArr == null) {
                            bArr2 = null;
                        } else {
                            bArr2 = null;
                        }
                        Observation observation6 = observationInterfaceRead;
                        this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str6));
                        if (bArr2 != null) {
                            bArr2 = null;
                        } else {
                            bArr2 = null;
                        }
                        if (reason != null) {
                            jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                        }
                        JsonObject jsonObject8 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                        frame = r17.getFrame();
                        if (frame == null) {
                            bArr3 = frame;
                        } else if (bArr == null) {
                            bArr3 = null;
                        } else {
                            bArr3 = null;
                        }
                        if (bArr2 != null) {
                            images = r17.getImages();
                        } else {
                            images = r17.getImages();
                        }
                        List<byte[]> list8 = images;
                        JsonArray first6 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                        if (bArr2 != null) {
                            imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                        } else {
                            imageIds = r17.getImageIds();
                        }
                        return ToolExecution.with$default(r17, jsonObject8, null, bArr3, list8, null, first6, imageIds, null, null, 0L, null, null, 3986, null).observing(observation6);
                    }
                    ScreenPort screen7 = getScreen();
                    c14911.L$0 = r4;
                    c14911.L$1 = screen;
                    c14911.L$2 = jsonObject;
                    c14911.L$3 = strObservationText;
                    c14911.L$4 = observationInterfaceRead;
                    c14911.L$5 = reason;
                    c14911.I$0 = next;
                    c14911.I$1 = i3;
                    c14911.label = 4;
                    objScreenshotPng = screen7.screenshotPng(c14911);
                    if (objScreenshotPng == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r4;
                    i4 = next;
                    bArr = (byte[]) objScreenshotPng;
                    next = i4;
                    r3 = r2;
                    r17 = r3;
                    jsonObject2 = jsonObject;
                    screenSnapshot = screen;
                    String str7 = strObservationText;
                    if (bArr == null) {
                        bArr2 = null;
                    } else {
                        bArr2 = null;
                    }
                    Observation observation7 = observationInterfaceRead;
                    this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str7));
                    if (bArr2 != null) {
                        bArr2 = null;
                    } else {
                        bArr2 = null;
                    }
                    if (reason != null) {
                        jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                    }
                    JsonObject jsonObject9 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                    frame = r17.getFrame();
                    if (frame == null) {
                        bArr3 = frame;
                    } else if (bArr == null) {
                        bArr3 = null;
                    } else {
                        bArr3 = null;
                    }
                    if (bArr2 != null) {
                        images = r17.getImages();
                    } else {
                        images = r17.getImages();
                    }
                    List<byte[]> list9 = images;
                    JsonArray first7 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                    if (bArr2 != null) {
                        imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                    } else {
                        imageIds = r17.getImageIds();
                    }
                    return ToolExecution.with$default(r17, jsonObject9, null, bArr3, list9, null, first7, imageIds, null, null, 0L, null, null, 3986, null).observing(observation7);
                    r17 = r4;
                    jsonObject2 = jsonObject;
                    screenSnapshot = screen;
                    bArr = null;
                    String str8 = strObservationText;
                    if (bArr == null) {
                        bArr2 = null;
                    } else {
                        bArr2 = null;
                    }
                    Observation observation8 = observationInterfaceRead;
                    this.shots.remember(new Recall(next, this.shots.getStep(), screenSnapshot.getPackageName(), bArr2, str8));
                    if (bArr2 != null) {
                        bArr2 = null;
                    } else {
                        bArr2 = null;
                    }
                    if (reason != null) {
                        jsonObject2 = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("imageReason", JsonElementKt.JsonPrimitive(reason))));
                    }
                    JsonObject jsonObject10 = new JsonObject(MapsKt.plus(r17.getContent(), TuplesKt.to("screen", onSurface(jsonObject2))));
                    frame = r17.getFrame();
                    if (frame == null) {
                        bArr3 = frame;
                    } else if (bArr == null) {
                        bArr3 = null;
                    } else {
                        bArr3 = null;
                    }
                    if (bArr2 != null) {
                        images = r17.getImages();
                    } else {
                        images = r17.getImages();
                    }
                    List<byte[]> list10 = images;
                    JsonArray first8 = ScreenJson.INSTANCE.elements(screenSnapshot, getModelElementsLimit()).getFirst();
                    if (bArr2 != null) {
                        imageIds = CollectionsKt.listOf(Boxing.boxInt(next));
                    } else {
                        imageIds = r17.getImageIds();
                    }
                    return ToolExecution.with$default(r17, jsonObject10, null, bArr3, list10, null, first8, imageIds, null, null, 0L, null, null, 3986, null).observing(observation8);
                } catch (CancellationException e4) {
                    throw e4;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenSession$EffectProbe;", "", "before", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "frame", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;Lcom/wangzan101/mika/core/screen/visual/FrameGrid;)V", "value", "getBefore", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "setBefore$core", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;)V", "getFrame", "()Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "setFrame$core", "(Lcom/wangzan101/mika/core/screen/visual/FrameGrid;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EffectProbe {
        private ScreenSnapshot before;
        private FrameGrid frame;

        public EffectProbe(ScreenSnapshot screenSnapshot, FrameGrid frameGrid) {
            this.before = screenSnapshot;
            this.frame = frameGrid;
        }

        public final ScreenSnapshot getBefore() {
            return this.before;
        }

        public final void setBefore$core(ScreenSnapshot screenSnapshot) {
            this.before = screenSnapshot;
        }

        public final FrameGrid getFrame() {
            return this.frame;
        }

        public final void setFrame$core(FrameGrid frameGrid) {
            this.frame = frameGrid;
        }
    }

    public final void probeDone() {
        this.pendingProbe = null;
    }

    public final Object reprobe(Continuation<? super Unit> continuation) {
        EffectProbe effectProbe = this.pendingProbe;
        if (effectProbe == null) {
            return Unit.INSTANCE;
        }
        this.stale = true;
        return TimeoutKt.withTimeoutOrNull(1000L, new C14832(effectProbe, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$reprobe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession$reprobe$2", f = "ScreenSession.kt", i = {}, l = {385, 385}, m = "invokeSuspend", n = {}, s = {})
    static final class C14832 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EffectProbe $p;
        Object L$0;
        int label;
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14832(EffectProbe effectProbe, ScreenSession screenSession, Continuation<? super C14832> continuation) {
            super(2, continuation);
            this.$p = effectProbe;
            this.this$0 = screenSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14832(this.$p, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14832) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            EffectProbe effectProbe;
            EffectProbe effectProbe2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    effectProbe = (EffectProbe) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    effectProbe2 = (EffectProbe) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                effectProbe2.setFrame$core((FrameGrid) obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            effectProbe = this.$p;
            this.L$0 = effectProbe;
            this.label = 1;
            obj = this.this$0.peek(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            effectProbe.setBefore$core((ScreenSnapshot) obj);
            EffectProbe effectProbe3 = this.$p;
            this.L$0 = effectProbe3;
            this.label = 2;
            Object objGrid = this.this$0.grid(this);
            if (objGrid == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objGrid;
            effectProbe2 = effectProbe3;
            effectProbe2.setFrame$core((FrameGrid) obj);
            return Unit.INSTANCE;
        }
    }

    public final void clearPrimed() {
        this.primed = null;
    }

    public static /* synthetic */ Object probe$default(ScreenSession screenSession, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return screenSession.probe(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object probe(String str, Continuation<? super EffectProbe> continuation) {
        C14801 c14801;
        ScreenSnapshot second;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        ScreenSnapshot screenSnapshot;
        Ref.ObjectRef objectRef3;
        if (continuation instanceof C14801) {
            c14801 = (C14801) continuation;
            if ((c14801.label & Integer.MIN_VALUE) != 0) {
                c14801.label -= Integer.MIN_VALUE;
            } else {
                c14801 = new C14801(continuation);
            }
        } else {
            c14801 = new C14801(continuation);
        }
        Object obj = c14801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14801.label;
        if (i != 0) {
            if (i == 1) {
                objectRef3 = (Ref.ObjectRef) c14801.L$1;
                screenSnapshot = (ScreenSnapshot) c14801.L$0;
                ResultKt.throwOnFailure(obj);
                EffectProbe effectProbe = new EffectProbe(screenSnapshot, (FrameGrid) objectRef3.element);
                this.pendingProbe = effectProbe;
                return effectProbe;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) c14801.L$1;
            objectRef = (Ref.ObjectRef) c14801.L$0;
            ResultKt.throwOnFailure(obj);
            EffectProbe effectProbe2 = new EffectProbe((ScreenSnapshot) objectRef.element, (FrameGrid) objectRef2.element);
            this.pendingProbe = effectProbe2;
            return effectProbe2;
        }
        ResultKt.throwOnFailure(obj);
        Pair<String, ScreenSnapshot> pair = this.primed;
        if (pair == null) {
            second = null;
        } else {
            if (!Intrinsics.areEqual(pair.getFirst(), str)) {
                pair = null;
            }
            if (pair != null) {
                second = pair.getSecond();
            } else {
                second = null;
            }
        }
        this.primed = null;
        if (second != null) {
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            C14812 c14812 = new C14812(objectRef4, this, null);
            c14801.L$0 = second;
            c14801.L$1 = objectRef4;
            c14801.label = 1;
            if (TimeoutKt.withTimeoutOrNull(1000L, c14812, c14801) == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshot = second;
            objectRef3 = objectRef4;
            EffectProbe effectProbe3 = new EffectProbe(screenSnapshot, (FrameGrid) objectRef3.element);
            this.pendingProbe = effectProbe3;
            return effectProbe3;
        }
        Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(objectRef5, this, objectRef6, null);
        c14801.L$0 = objectRef5;
        c14801.L$1 = objectRef6;
        c14801.label = 2;
        if (TimeoutKt.withTimeoutOrNull(1000L, anonymousClass4, c14801) == coroutine_suspended) {
            return coroutine_suspended;
        }
        objectRef = objectRef5;
        objectRef2 = objectRef6;
        EffectProbe effectProbe4 = new EffectProbe((ScreenSnapshot) objectRef.element, (FrameGrid) objectRef2.element);
        this.pendingProbe = effectProbe4;
        return effectProbe4;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$probe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession$probe$2", f = "ScreenSession.kt", i = {}, l = {402}, m = "invokeSuspend", n = {}, s = {})
    static final class C14812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<FrameGrid> $frame;
        Object L$0;
        int label;
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14812(Ref.ObjectRef<FrameGrid> objectRef, ScreenSession screenSession, Continuation<? super C14812> continuation) {
            super(2, continuation);
            this.$frame = objectRef;
            this.this$0 = screenSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14812(this.$frame, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            T t;
            Ref.ObjectRef<FrameGrid> objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<FrameGrid> objectRef2 = this.$frame;
                this.L$0 = objectRef2;
                this.label = 1;
                Object objGrid = this.this$0.grid(this);
                if (objGrid == coroutine_suspended) {
                    return coroutine_suspended;
                }
                t = objGrid;
                objectRef = objectRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t = obj;
            }
            objectRef.element = t;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$probe$4, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession$probe$4", f = "ScreenSession.kt", i = {}, l = {407, 407}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<ScreenSnapshot> $before;
        final /* synthetic */ Ref.ObjectRef<FrameGrid> $frame;
        Object L$0;
        int label;
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Ref.ObjectRef<ScreenSnapshot> objectRef, ScreenSession screenSession, Ref.ObjectRef<FrameGrid> objectRef2, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$before = objectRef;
            this.this$0 = screenSession;
            this.$frame = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$before, this.this$0, this.$frame, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Ref.ObjectRef<ScreenSnapshot> objectRef;
            T t;
            T t2;
            Ref.ObjectRef<FrameGrid> objectRef2;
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
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objectRef = this.$before;
            this.L$0 = objectRef;
            this.label = 1;
            Object objPeek = this.this$0.peek(this);
            t = objPeek;
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef.element = t;
            Ref.ObjectRef<FrameGrid> objectRef3 = this.$frame;
            this.L$0 = objectRef3;
            this.label = 2;
            Object objGrid = this.this$0.grid(this);
            if (objGrid == coroutine_suspended) {
                return coroutine_suspended;
            }
            t2 = objGrid;
            objectRef2 = objectRef3;
            objectRef2.element = t2;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object grid(Continuation<? super FrameGrid> continuation) throws Exception {
        C14771 c14771;
        if (continuation instanceof C14771) {
            c14771 = (C14771) continuation;
            if ((c14771.label & Integer.MIN_VALUE) != 0) {
                c14771.label -= Integer.MIN_VALUE;
            } else {
                c14771 = new C14771(continuation);
            }
        } else {
            c14771 = new C14771(continuation);
        }
        Object objFrameGrid = c14771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14771.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objFrameGrid);
                ScreenPort screen = getScreen();
                c14771.label = 1;
                objFrameGrid = screen.frameGrid(c14771);
                if (objFrameGrid == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFrameGrid);
            }
            return (FrameGrid) objFrameGrid;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AppAccessFallbackKt.rethrowAppAccess(e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, com.wangzan101.mika.core.screen.uistate.ActionEffect] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v8 */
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
    public final Object withEffect(ToolExecution toolExecution, EffectProbe effectProbe, Verb verb, int i, UiElement uiElement, List<Integer> list, String str, Continuation<? super ToolExecution> continuation) {
        C14881 c14881;
        String content;
        UiElement uiElement2;
        List<Integer> list2;
        JsonObject jsonObject;
        int i2;
        ToolExecution toolExecution2;
        Ref.ObjectRef objectRef;
        EffectProbe effectProbe2;
        Ref.ObjectRef objectRef2;
        Verb verb2;
        JsonObject jsonObject2;
        String str2;
        Map mapEmptyMap;
        TreeQuality quality;
        if (continuation instanceof C14881) {
            c14881 = (C14881) continuation;
            if ((c14881.label & Integer.MIN_VALUE) != 0) {
                c14881.label -= Integer.MIN_VALUE;
            } else {
                c14881 = new C14881(continuation);
            }
        } else {
            c14881 = new C14881(continuation);
        }
        C14881 c14882 = c14881;
        Object obj = c14882.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c14882.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            JsonObject content2 = toolExecution.getContent();
            Object obj2 = content2.get("opened");
            JsonObject jsonObject3 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            Boolean changed = toolExecution.getChanged();
            Object obj3 = content2.get(UntilOutcome.APP_SWITCHED);
            JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            String content3 = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
            boolean zAreEqual = Intrinsics.areEqual(content2.get("verification"), JsonElementKt.JsonPrimitive("match"));
            boolean zAreEqual2 = Intrinsics.areEqual(content2.get("settled"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)));
            if (jsonObject3 == null) {
                content = null;
            } else {
                JsonObject jsonObject4 = Intrinsics.areEqual(jsonObject3.get((Object) "onUserScreen"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) ? jsonObject3 : null;
                if (jsonObject4 != null) {
                    Object obj4 = jsonObject4.get((Object) MainScreenWatch.KEY_PACKAGE);
                    JsonPrimitive jsonPrimitive2 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                    content = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
                } else {
                    content = null;
                }
            }
            PortFacts portFacts = new PortFacts(changed, content3, zAreEqual, zAreEqual2, content);
            boolean z = toolExecution.getChanged() != null || content2.containsKey((Object) "settled");
            boolean z2 = this.reads > i;
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = withEffect$judge(verb, effectProbe, portFacts, list, uiElement, str, content2, null, null);
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            JsonObject jsonObject5 = jsonObject3;
            C14892 c14892 = new C14892(z2, z, this, objectRef4, effectProbe, objectRef3, verb, portFacts, list, uiElement, str, content2, null);
            c14882.L$0 = toolExecution;
            c14882.L$1 = effectProbe;
            c14882.L$2 = verb;
            uiElement2 = uiElement;
            c14882.L$3 = uiElement2;
            list2 = list;
            c14882.L$4 = list2;
            jsonObject = content2;
            c14882.L$5 = jsonObject;
            c14882.L$6 = jsonObject5;
            c14882.L$7 = objectRef3;
            c14882.L$8 = objectRef4;
            i2 = 1;
            c14882.label = 1;
            if (TimeoutKt.withTimeoutOrNull(2500L, c14892, c14882) == coroutine_suspended) {
                return coroutine_suspended;
            }
            toolExecution2 = toolExecution;
            objectRef = objectRef4;
            effectProbe2 = effectProbe;
            objectRef2 = objectRef3;
            verb2 = verb;
            jsonObject2 = jsonObject5;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) c14882.L$8;
            objectRef2 = (Ref.ObjectRef) c14882.L$7;
            jsonObject2 = (JsonObject) c14882.L$6;
            JsonObject jsonObject6 = (JsonObject) c14882.L$5;
            list2 = (List) c14882.L$4;
            UiElement uiElement3 = (UiElement) c14882.L$3;
            verb2 = (Verb) c14882.L$2;
            effectProbe2 = (EffectProbe) c14882.L$1;
            ToolExecution toolExecution3 = (ToolExecution) c14882.L$0;
            ResultKt.throwOnFailure(obj);
            toolExecution2 = toolExecution3;
            i2 = 1;
            jsonObject = jsonObject6;
            uiElement2 = uiElement3;
        }
        ActionEffect actionEffectCopy$default = (ActionEffect) objectRef2.element;
        if (actionEffectCopy$default != null) {
            if (Intrinsics.areEqual(this.surface.getId(), "phone")) {
                ScreenSnapshot before = effectProbe2.getBefore();
                if (before == null || (quality = TreeAdequacy.INSTANCE.ofTree(before).getQuality()) == null) {
                    TreeCheck treeCheck = this.lastTree;
                    quality = treeCheck != null ? treeCheck.getQuality() : null;
                }
                if (actionEffectCopy$default.getKind() == EffectKind.NoEffect) {
                    if (ActionEffect.INSTANCE.treeBlind$core(verb2, quality, effectProbe2.getBefore(), uiElement2, list2)) {
                        actionEffectCopy$default = ActionEffect.copy$default(actionEffectCopy$default, null, null, null, null, null, false, true, 63, null);
                    }
                }
            }
            ActionEffect actionEffect = actionEffectCopy$default;
            if (actionEffect != null) {
                JsonObject jsonObject7 = jsonObject;
                if (!jsonObject7.containsKey((Object) "screen") && actionEffect.getKind() != EffectKind.NoEffect) {
                    this.stale = i2;
                }
                boolean z3 = actionEffect.getKind() != EffectKind.NoEffect ? i2 : 0;
                String[] strArr = new String[4];
                String str3 = (String) objectRef.element;
                if (str3 != null) {
                    Feedback feedback = Feedback.INSTANCE;
                    Pair<String, ? extends Object>[] pairArr = new Pair[i2];
                    pairArr[0] = TuplesKt.to("text", StringsKt.take(str3, 120));
                    str2 = feedback.format("effect.limit_reached", pairArr);
                } else {
                    str2 = null;
                }
                strArr[0] = str2;
                strArr[i2] = EffectFeedback.INSTANCE.hint(actionEffect, verb2, (jsonObject7.containsKey((Object) UntilOutcome.APP_SWITCHED) || jsonObject2 != null) ? i2 : 0);
                String str4 = Feedback.INSTANCE.get("effect.stale");
                if (!this.stale || actionEffect.getKind() == EffectKind.SmallChange) {
                    str4 = null;
                }
                strArr[2] = str4;
                Object obj5 = jsonObject.get("hint");
                JsonPrimitive jsonPrimitive3 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                strArr[3] = jsonPrimitive3 != null ? jsonPrimitive3.getContent() : null;
                List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
                Map mapPlus = MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.plus(MapsKt.minus(jsonObject7, "hint"), TuplesKt.to("effect", actionEffect.toJson())), jsonObject7.containsKey((Object) "changed") ? MapsKt.mapOf(TuplesKt.to("changed", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z3)))) : MapsKt.emptyMap()), (verb2 == Verb.Scroll && actionEffect.getKind() == EffectKind.NoEffect) ? MapsKt.mapOf(TuplesKt.to("atEnd", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(i2)))) : MapsKt.emptyMap()), this.stale ? MapsKt.mapOf(TuplesKt.to("interfaceStale", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(i2)))) : MapsKt.emptyMap());
                String str5 = (String) objectRef.element;
                if (str5 == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("limitReached", JsonElementKt.JsonPrimitive(StringsKt.take(str5, 120))))) == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                return ToolExecution.with$default(toolExecution2, new JsonObject(MapsKt.plus(MapsKt.plus(mapPlus, mapEmptyMap), !listListOfNotNull.isEmpty() ? MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null)))) : MapsKt.emptyMap())), Boxing.boxBoolean(z3), null, null, null, null, null, null, null, 0L, null, null, 4092, null);
            }
        }
        return toolExecution2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionEffect withEffect$judge(Verb verb, EffectProbe effectProbe, PortFacts portFacts, List<Integer> list, UiElement uiElement, String str, JsonObject jsonObject, ScreenSnapshot screenSnapshot, FrameGrid frameGrid) {
        return ActionEffect.INSTANCE.classify(verb, effectProbe.getBefore(), screenSnapshot, portFacts, FrameDiff.INSTANCE.compare(effectProbe.getFrame(), frameGrid, list), uiElement, str, Intrinsics.areEqual(jsonObject.get("pressedEnter"), JsonElementKt.JsonPrimitive((Boolean) true)), Intrinsics.areEqual(jsonObject.get("secret"), JsonElementKt.JsonPrimitive((Boolean) true)));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenSession$withEffect$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenSession$withEffect$2", f = "ScreenSession.kt", i = {}, l = {442, 443, 445, 448, 449, 451}, m = "invokeSuspend", n = {}, s = {})
    static final class C14892 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ JsonObject $c;
        final /* synthetic */ Ref.ObjectRef<ActionEffect> $effect;
        final /* synthetic */ boolean $fresh;
        final /* synthetic */ Ref.ObjectRef<String> $limit;
        final /* synthetic */ PortFacts $port;
        final /* synthetic */ boolean $portWaited;
        final /* synthetic */ EffectProbe $probe;
        final /* synthetic */ List<Integer> $region;
        final /* synthetic */ UiElement $target;
        final /* synthetic */ String $typed;
        final /* synthetic */ Verb $verb;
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
        final /* synthetic */ ScreenSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14892(boolean z, boolean z2, ScreenSession screenSession, Ref.ObjectRef<String> objectRef, EffectProbe effectProbe, Ref.ObjectRef<ActionEffect> objectRef2, Verb verb, PortFacts portFacts, List<Integer> list, UiElement uiElement, String str, JsonObject jsonObject, Continuation<? super C14892> continuation) {
            super(2, continuation);
            this.$fresh = z;
            this.$portWaited = z2;
            this.this$0 = screenSession;
            this.$limit = objectRef;
            this.$probe = effectProbe;
            this.$effect = objectRef2;
            this.$verb = verb;
            this.$port = portFacts;
            this.$region = list;
            this.$target = uiElement;
            this.$typed = str;
            this.$c = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14892(this.$fresh, this.$portWaited, this.this$0, this.$limit, this.$probe, this.$effect, this.$verb, this.$port, this.$region, this.$target, this.$typed, this.$c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14892) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:24:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:26:0x00cf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x0112 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x0125  */
        /* JADX WARN: Code duplicated, block: B:34:0x012a  */
        /* JADX WARN: Code duplicated, block: B:37:0x012f  */
        /* JADX WARN: Code duplicated, block: B:39:0x014f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x015e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x0169  */
        /* JADX WARN: Code duplicated, block: B:48:0x01a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x01a8  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, com.wangzan101.mika.core.screen.uistate.ActionEffect] */
        /* JADX WARN: Type inference failed for: r2v16, types: [T, com.wangzan101.mika.core.screen.uistate.ActionEffect] */
        /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objPeek;
            ScreenSnapshot lastSnapshot;
            Ref.ObjectRef<ActionEffect> objectRef;
            Verb verb;
            EffectProbe effectProbe;
            PortFacts portFacts;
            List<Integer> list;
            UiElement uiElement;
            String str;
            JsonObject jsonObject;
            Object objGrid;
            ActionEffect actionEffect;
            EffectKind kind;
            Object objPeek2;
            ScreenSnapshot screenSnapshot;
            String str2;
            T tFind;
            Ref.ObjectRef<ActionEffect> objectRef2;
            Verb verb2;
            EffectProbe effectProbe2;
            PortFacts portFacts2;
            List<Integer> list2;
            UiElement uiElement2;
            String str3;
            JsonObject jsonObject2;
            Object objGrid2;
            ScreenSnapshot screenSnapshot2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!this.$fresh && !this.$portWaited) {
                        this.label = 1;
                        if (this.this$0.settle(1500L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (this.$fresh) {
                        lastSnapshot = this.this$0.getLastSnapshot();
                    } else {
                        this.label = 2;
                        objPeek = this.this$0.peek(this);
                        if (objPeek == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lastSnapshot = (ScreenSnapshot) objPeek;
                    }
                    this.$limit.element = LimitNotice.INSTANCE.find(this.$probe.getBefore(), lastSnapshot);
                    objectRef = this.$effect;
                    verb = this.$verb;
                    effectProbe = this.$probe;
                    portFacts = this.$port;
                    list = this.$region;
                    uiElement = this.$target;
                    str = this.$typed;
                    jsonObject = this.$c;
                    this.L$0 = objectRef;
                    this.L$1 = verb;
                    this.L$2 = effectProbe;
                    this.L$3 = portFacts;
                    this.L$4 = list;
                    this.L$5 = uiElement;
                    this.L$6 = str;
                    this.L$7 = jsonObject;
                    this.L$8 = lastSnapshot;
                    this.label = 3;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef.element = ScreenSession.withEffect$judge(verb, effectProbe, portFacts, list, uiElement, str, jsonObject, lastSnapshot, (FrameGrid) objGrid);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef3 = this.$limit;
                        str2 = objectRef3.element;
                        tFind = str2;
                        if (str2 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot);
                        }
                        objectRef3.element = tFind;
                        objectRef2 = this.$effect;
                        verb2 = this.$verb;
                        effectProbe2 = this.$probe;
                        portFacts2 = this.$port;
                        list2 = this.$region;
                        uiElement2 = this.$target;
                        str3 = this.$typed;
                        jsonObject2 = this.$c;
                        this.L$0 = objectRef2;
                        this.L$1 = verb2;
                        this.L$2 = effectProbe2;
                        this.L$3 = portFacts2;
                        this.L$4 = list2;
                        this.L$5 = uiElement2;
                        this.L$6 = str3;
                        this.L$7 = jsonObject2;
                        this.L$8 = screenSnapshot;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = screenSnapshot;
                        objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str3, jsonObject2, screenSnapshot2, (FrameGrid) objGrid2);
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    if (this.$fresh) {
                        lastSnapshot = this.this$0.getLastSnapshot();
                    } else {
                        this.label = 2;
                        objPeek = this.this$0.peek(this);
                        if (objPeek == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        lastSnapshot = (ScreenSnapshot) objPeek;
                    }
                    this.$limit.element = LimitNotice.INSTANCE.find(this.$probe.getBefore(), lastSnapshot);
                    objectRef = this.$effect;
                    verb = this.$verb;
                    effectProbe = this.$probe;
                    portFacts = this.$port;
                    list = this.$region;
                    uiElement = this.$target;
                    str = this.$typed;
                    jsonObject = this.$c;
                    this.L$0 = objectRef;
                    this.L$1 = verb;
                    this.L$2 = effectProbe;
                    this.L$3 = portFacts;
                    this.L$4 = list;
                    this.L$5 = uiElement;
                    this.L$6 = str;
                    this.L$7 = jsonObject;
                    this.L$8 = lastSnapshot;
                    this.label = 3;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef.element = ScreenSession.withEffect$judge(verb, effectProbe, portFacts, list, uiElement, str, jsonObject, lastSnapshot, (FrameGrid) objGrid);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef4 = this.$limit;
                        str2 = objectRef4.element;
                        tFind = str2;
                        if (str2 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot);
                        }
                        objectRef4.element = tFind;
                        objectRef2 = this.$effect;
                        verb2 = this.$verb;
                        effectProbe2 = this.$probe;
                        portFacts2 = this.$port;
                        list2 = this.$region;
                        uiElement2 = this.$target;
                        str3 = this.$typed;
                        jsonObject2 = this.$c;
                        this.L$0 = objectRef2;
                        this.L$1 = verb2;
                        this.L$2 = effectProbe2;
                        this.L$3 = portFacts2;
                        this.L$4 = list2;
                        this.L$5 = uiElement2;
                        this.L$6 = str3;
                        this.L$7 = jsonObject2;
                        this.L$8 = screenSnapshot;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = screenSnapshot;
                        objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str3, jsonObject2, screenSnapshot2, (FrameGrid) objGrid2);
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    objPeek = obj;
                    lastSnapshot = (ScreenSnapshot) objPeek;
                    this.$limit.element = LimitNotice.INSTANCE.find(this.$probe.getBefore(), lastSnapshot);
                    objectRef = this.$effect;
                    verb = this.$verb;
                    effectProbe = this.$probe;
                    portFacts = this.$port;
                    list = this.$region;
                    uiElement = this.$target;
                    str = this.$typed;
                    jsonObject = this.$c;
                    this.L$0 = objectRef;
                    this.L$1 = verb;
                    this.L$2 = effectProbe;
                    this.L$3 = portFacts;
                    this.L$4 = list;
                    this.L$5 = uiElement;
                    this.L$6 = str;
                    this.L$7 = jsonObject;
                    this.L$8 = lastSnapshot;
                    this.label = 3;
                    objGrid = this.this$0.grid(this);
                    if (objGrid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef.element = ScreenSession.withEffect$judge(verb, effectProbe, portFacts, list, uiElement, str, jsonObject, lastSnapshot, (FrameGrid) objGrid);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef5 = this.$limit;
                        str2 = objectRef5.element;
                        tFind = str2;
                        if (str2 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot);
                        }
                        objectRef5.element = tFind;
                        objectRef2 = this.$effect;
                        verb2 = this.$verb;
                        effectProbe2 = this.$probe;
                        portFacts2 = this.$port;
                        list2 = this.$region;
                        uiElement2 = this.$target;
                        str3 = this.$typed;
                        jsonObject2 = this.$c;
                        this.L$0 = objectRef2;
                        this.L$1 = verb2;
                        this.L$2 = effectProbe2;
                        this.L$3 = portFacts2;
                        this.L$4 = list2;
                        this.L$5 = uiElement2;
                        this.L$6 = str3;
                        this.L$7 = jsonObject2;
                        this.L$8 = screenSnapshot;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = screenSnapshot;
                        objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str3, jsonObject2, screenSnapshot2, (FrameGrid) objGrid2);
                    }
                    return Unit.INSTANCE;
                case 3:
                    lastSnapshot = (ScreenSnapshot) this.L$8;
                    jsonObject = (JsonObject) this.L$7;
                    str = (String) this.L$6;
                    uiElement = (UiElement) this.L$5;
                    list = (List) this.L$4;
                    portFacts = (PortFacts) this.L$3;
                    effectProbe = (EffectProbe) this.L$2;
                    verb = (Verb) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objGrid = obj;
                    objectRef.element = ScreenSession.withEffect$judge(verb, effectProbe, portFacts, list, uiElement, str, jsonObject, lastSnapshot, (FrameGrid) objGrid);
                    actionEffect = this.$effect.element;
                    if (actionEffect != null) {
                        kind = actionEffect.getKind();
                    } else {
                        kind = null;
                    }
                    if (kind == EffectKind.NoEffect) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 4;
                        if (DelayKt.delay(700L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.label = 5;
                        objPeek2 = this.this$0.peek(this);
                        if (objPeek2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot = (ScreenSnapshot) objPeek2;
                        Ref.ObjectRef<String> objectRef6 = this.$limit;
                        str2 = objectRef6.element;
                        tFind = str2;
                        if (str2 == null) {
                            tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot);
                        }
                        objectRef6.element = tFind;
                        objectRef2 = this.$effect;
                        verb2 = this.$verb;
                        effectProbe2 = this.$probe;
                        portFacts2 = this.$port;
                        list2 = this.$region;
                        uiElement2 = this.$target;
                        str3 = this.$typed;
                        jsonObject2 = this.$c;
                        this.L$0 = objectRef2;
                        this.L$1 = verb2;
                        this.L$2 = effectProbe2;
                        this.L$3 = portFacts2;
                        this.L$4 = list2;
                        this.L$5 = uiElement2;
                        this.L$6 = str3;
                        this.L$7 = jsonObject2;
                        this.L$8 = screenSnapshot;
                        this.label = 6;
                        objGrid2 = this.this$0.grid(this);
                        if (objGrid2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSnapshot2 = screenSnapshot;
                        objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str3, jsonObject2, screenSnapshot2, (FrameGrid) objGrid2);
                    }
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    this.label = 5;
                    objPeek2 = this.this$0.peek(this);
                    if (objPeek2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot = (ScreenSnapshot) objPeek2;
                    Ref.ObjectRef<String> objectRef7 = this.$limit;
                    str2 = objectRef7.element;
                    tFind = str2;
                    if (str2 == null) {
                        tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot);
                    }
                    objectRef7.element = tFind;
                    objectRef2 = this.$effect;
                    verb2 = this.$verb;
                    effectProbe2 = this.$probe;
                    portFacts2 = this.$port;
                    list2 = this.$region;
                    uiElement2 = this.$target;
                    str3 = this.$typed;
                    jsonObject2 = this.$c;
                    this.L$0 = objectRef2;
                    this.L$1 = verb2;
                    this.L$2 = effectProbe2;
                    this.L$3 = portFacts2;
                    this.L$4 = list2;
                    this.L$5 = uiElement2;
                    this.L$6 = str3;
                    this.L$7 = jsonObject2;
                    this.L$8 = screenSnapshot;
                    this.label = 6;
                    objGrid2 = this.this$0.grid(this);
                    if (objGrid2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot2 = screenSnapshot;
                    objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str3, jsonObject2, screenSnapshot2, (FrameGrid) objGrid2);
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    objPeek2 = obj;
                    screenSnapshot = (ScreenSnapshot) objPeek2;
                    Ref.ObjectRef<String> objectRef8 = this.$limit;
                    str2 = objectRef8.element;
                    tFind = str2;
                    if (str2 == null) {
                        tFind = LimitNotice.INSTANCE.find(this.$probe.getBefore(), screenSnapshot);
                    }
                    objectRef8.element = tFind;
                    objectRef2 = this.$effect;
                    verb2 = this.$verb;
                    effectProbe2 = this.$probe;
                    portFacts2 = this.$port;
                    list2 = this.$region;
                    uiElement2 = this.$target;
                    str3 = this.$typed;
                    jsonObject2 = this.$c;
                    this.L$0 = objectRef2;
                    this.L$1 = verb2;
                    this.L$2 = effectProbe2;
                    this.L$3 = portFacts2;
                    this.L$4 = list2;
                    this.L$5 = uiElement2;
                    this.L$6 = str3;
                    this.L$7 = jsonObject2;
                    this.L$8 = screenSnapshot;
                    this.label = 6;
                    objGrid2 = this.this$0.grid(this);
                    if (objGrid2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSnapshot2 = screenSnapshot;
                    objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str3, jsonObject2, screenSnapshot2, (FrameGrid) objGrid2);
                    return Unit.INSTANCE;
                case 6:
                    ScreenSnapshot screenSnapshot3 = (ScreenSnapshot) this.L$8;
                    JsonObject jsonObject3 = (JsonObject) this.L$7;
                    String str4 = (String) this.L$6;
                    uiElement2 = (UiElement) this.L$5;
                    list2 = (List) this.L$4;
                    portFacts2 = (PortFacts) this.L$3;
                    effectProbe2 = (EffectProbe) this.L$2;
                    verb2 = (Verb) this.L$1;
                    Ref.ObjectRef<ActionEffect> objectRef9 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    screenSnapshot2 = screenSnapshot3;
                    jsonObject2 = jsonObject3;
                    str3 = str4;
                    objectRef2 = objectRef9;
                    objGrid2 = obj;
                    objectRef2.element = ScreenSession.withEffect$judge(verb2, effectProbe2, portFacts2, list2, uiElement2, str3, jsonObject2, screenSnapshot2, (FrameGrid) objGrid2);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final boolean treeBlind(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (Intrinsics.areEqual(this.surface.getId(), "phone")) {
            TreeQuality quality = TreeAdequacy.INSTANCE.ofTree(s).getQuality();
            if (quality == null) {
                TreeCheck treeCheck = this.lastTree;
                quality = treeCheck != null ? treeCheck.getQuality() : null;
            }
            if (quality == TreeQuality.Partial || quality == TreeQuality.Unusable) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object settle(long j, Continuation<? super Unit> continuation) throws Exception {
        C14841 c14841;
        if (continuation instanceof C14841) {
            c14841 = (C14841) continuation;
            if ((c14841.label & Integer.MIN_VALUE) != 0) {
                c14841.label -= Integer.MIN_VALUE;
            } else {
                c14841 = new C14841(continuation);
            }
        } else {
            c14841 = new C14841(continuation);
        }
        Object objWaitStable = c14841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14841.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWaitStable);
                ScreenPort screen = getScreen();
                c14841.label = 1;
                objWaitStable = screen.waitStable(j, c14841);
                if (objWaitStable == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWaitStable);
            }
            Boxing.boxBoolean(((Boolean) objWaitStable).booleanValue());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AppAccessFallbackKt.rethrowAppAccess(e2);
        }
        return Unit.INSTANCE;
    }

    private final JsonObject openedJson(OpenedElsewhere o) {
        return new JsonObject(MapsKt.plus(o.toJson(), TuplesKt.to(AppsAfterTask.KEY_NOTE, JsonElementKt.JsonPrimitive(ScreenContextKt.openedHint(o)))));
    }

    private final String unreadable(ScreenSnapshot s) {
        String unreadableApp = s.getUnreadableApp();
        if (unreadableApp == null) {
            return null;
        }
        List<UiElement> elements = s.getElements();
        if (!(elements instanceof Collection) || !elements.isEmpty()) {
            Iterator<T> it = elements.iterator();
            while (it.hasNext()) {
                if (((UiElement) it.next()).getMeaningful()) {
                    return null;
                }
            }
        }
        return Feedback.INSTANCE.format("unreadable_window", TuplesKt.to(KnowledgeIndex.APP, unreadableApp));
    }

    private final String unreadableHint(ScreenSnapshot s, TreeCheck tree, String ocrStatus) {
        String strTreeHint = treeHint(tree, ocrStatus);
        if (strTreeHint == null) {
            String strUnreadable = unreadable(s);
            Intrinsics.checkNotNull(strUnreadable);
            return strUnreadable;
        }
        Feedback feedback = Feedback.INSTANCE;
        String unreadableApp = s.getUnreadableApp();
        Intrinsics.checkNotNull(unreadableApp);
        return feedback.format("unreadable_window.fallback", TuplesKt.to(KnowledgeIndex.APP, unreadableApp), TuplesKt.to("fallback", strTreeHint));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Observation interfaceRead$default(ScreenSession screenSession, ScreenSnapshot screenSnapshot, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return screenSession.interfaceRead(screenSnapshot, list);
    }

    private final Observation interfaceRead(ScreenSnapshot s, List<VisibleTextLine> ocr) {
        Place place;
        String url;
        InputFields inputFields = ScreenSessionKt.inputFields(s);
        WebInfo web = s.getWeb();
        if (web == null || (url = web.getUrl()) == null || (placeApp = Place.INSTANCE.page(url)) == null) {
            String packageName = s.getPackageName();
            if (packageName != null) {
                Place placeApp = Place.INSTANCE.app(packageName);
                place = placeApp;
            } else {
                place = null;
            }
        } else {
            place = placeApp;
        }
        ObsKind obsKind = ObsKind.Read;
        String strObservationText = ScreenSessionKt.observationText(s, ocr);
        String id = this.surface.getId();
        WebInfo web2 = s.getWeb();
        return new Observation(obsKind, strObservationText, id, place, web2 != null ? web2.getTitle() : null, null, s.getWeb() != null ? Trust.Untrusted : Trust.Trusted, null, new InputHints(inputFields.getNames(), inputFields.getFocused()), 0, 0L, 0, 3744, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readTree(ScreenSnapshot screenSnapshot, Continuation<? super TreeRead> continuation) throws Exception {
        C14821 c14821;
        TreeCheck treeCheck;
        List<VisibleTextLine> list;
        if (continuation instanceof C14821) {
            c14821 = (C14821) continuation;
            if ((c14821.label & Integer.MIN_VALUE) != 0) {
                c14821.label -= Integer.MIN_VALUE;
            } else {
                c14821 = new C14821(continuation);
            }
        } else {
            c14821 = new C14821(continuation);
        }
        Object obj = c14821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14821.label;
        String str = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TreeCheck treeCheckOfTree = TreeAdequacy.INSTANCE.ofTree(screenSnapshot);
            if (treeCheckOfTree.getQuality() == TreeQuality.Adequate || treeCheckOfTree.getQuality() == TreeQuality.Protected) {
                TreeRead treeRead = new TreeRead(treeCheckOfTree, null, null);
                this.lastTree = treeRead.getTree();
                return treeRead;
            }
            long j = treeCheckOfTree.getPoor() ? 5000L : 2000L;
            c14821.L$0 = treeCheckOfTree;
            c14821.label = 1;
            Object objVisibleText = visibleText(screenSnapshot, j, c14821);
            if (objVisibleText == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objVisibleText;
            treeCheck = treeCheckOfTree;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            treeCheck = (TreeCheck) c14821.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        List<VisibleTextLine> list2 = (List) pair.component1();
        String str2 = (String) pair.component2();
        TreeCheck treeCheckWithText = TreeAdequacy.INSTANCE.withText(treeCheck, list2);
        this.lastTree = treeCheckWithText;
        if (quality(treeCheckWithText) != null && ((list = list2) == null || list.isEmpty())) {
            str = str2;
        }
        return new TreeRead(treeCheckWithText, list2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object visibleText(ScreenSnapshot screenSnapshot, long j, Continuation<? super Pair<? extends List<VisibleTextLine>, String>> continuation) throws Exception {
        C14871 c14871;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof C14871) {
            c14871 = (C14871) continuation;
            if ((c14871.label & Integer.MIN_VALUE) != 0) {
                c14871.label -= Integer.MIN_VALUE;
            } else {
                c14871 = new C14871(continuation);
            }
        } else {
            c14871 = new C14871(continuation);
        }
        Object obj = c14871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14871.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(this.surface.getId(), "phone") || screenSnapshot.getProtected() || screenSnapshot.getCaptureError() != null || !screenSnapshot.getHasWindow()) {
                    return TuplesKt.to(null, null);
                }
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                booleanRef2.element = true;
                ScreenSession$visibleText$raw$1 screenSession$visibleText$raw$1 = new ScreenSession$visibleText$raw$1(this, booleanRef2, null);
                c14871.L$0 = screenSnapshot;
                c14871.L$1 = booleanRef2;
                c14871.label = 1;
                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, screenSession$visibleText$raw$1, c14871);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithTimeoutOrNull;
                booleanRef = booleanRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) c14871.L$1;
                screenSnapshot = (ScreenSnapshot) c14871.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List<VisibleTextLine> list = (List) obj;
            if (list == null) {
                return TuplesKt.to(null, booleanRef.element ? "timeout" : "unavailable");
            }
            if (list.isEmpty()) {
                return TuplesKt.to(list, "empty");
            }
            List<VisibleTextLine> listLegible = VisibleText.INSTANCE.legible(list);
            return listLegible.isEmpty() ? TuplesKt.to(listLegible, "illegible") : TuplesKt.to(VisibleText.INSTANCE.missing(screenSnapshot, listLegible), null);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AppAccessFallbackKt.rethrowAppAccess(e2);
            return TuplesKt.to(null, "failed");
        }
    }

    private final String quality(TreeCheck tree) {
        TreeQuality quality = tree.getQuality();
        if (quality == null) {
            return null;
        }
        if (!Intrinsics.areEqual(this.surface.getId(), "phone") || !tree.getPoor()) {
            quality = null;
        }
        if (quality != null) {
            return quality.getWire();
        }
        return null;
    }

    static /* synthetic */ String treeHint$default(ScreenSession screenSession, TreeCheck treeCheck, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return screenSession.treeHint(treeCheck, str);
    }

    private final String treeHint(TreeCheck tree, String ocrStatus) {
        if (quality(tree) == null) {
            return null;
        }
        if (ocrStatus != null && this.locator != null) {
            return Feedback.INSTANCE.format("tree_poor.no_text.visual", TuplesKt.to(OptionalModuleUtils.OCR, ocrStatus));
        }
        if (ocrStatus != null) {
            return Feedback.INSTANCE.format("tree_poor.no_text", TuplesKt.to(OptionalModuleUtils.OCR, ocrStatus));
        }
        return this.locator != null ? Feedback.INSTANCE.format("tree_poor.visual", TuplesKt.to("tree_poor", Feedback.INSTANCE.get("tree_poor"))) : Feedback.INSTANCE.get("tree_poor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object freshLook$default(ScreenSession screenSession, boolean z, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        return screenSession.freshLook(z, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x010e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114 A[PHI: r10 r11 r12
  0x0114: PHI (r10v9 com.wangzan101.mika.core.screen.uistate.ScreenSnapshot) = 
  (r10v6 com.wangzan101.mika.core.screen.uistate.ScreenSnapshot)
  (r10v13 com.wangzan101.mika.core.screen.uistate.ScreenSnapshot)
 binds: [B:54:0x00d5, B:68:0x0112] A[DONT_GENERATE, DONT_INLINE]
  0x0114: PHI (r11v18 byte[]) = (r11v14 byte[]), (r11v21 byte[]) binds: [B:54:0x00d5, B:68:0x0112] A[DONT_GENERATE, DONT_INLINE]
  0x0114: PHI (r12v16 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.observation.Observation>, ? extends java.lang.Object>) = 
  (r12v10 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.observation.Observation>, ? extends java.lang.Object>)
  (r12v22 kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.observation.Observation>, ? extends java.lang.Object>)
 binds: [B:54:0x00d5, B:68:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0142  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    public final Object freshLook(boolean z, Function1<? super Continuation<? super Observation>, ? extends Object> function1, Continuation<? super Look> continuation) throws Exception {
        C14761 c14761;
        Function1<? super Continuation<? super Observation>, ? extends Object> function2;
        boolean z2;
        ScreenSnapshot screenSnapshot;
        byte[] bArr;
        Exception e;
        Function1<? super Continuation<? super Observation>, ? extends Object> function3;
        byte[] bArr2;
        Object tree;
        Function1<? super Continuation<? super Observation>, ? extends Object> function4;
        ScreenSnapshot screenSnapshot2;
        Observation observationInterfaceRead;
        ScreenSnapshot screenSnapshot3;
        byte[] bArr3;
        List<VisibleTextLine> ocr;
        if (continuation instanceof C14761) {
            c14761 = (C14761) continuation;
            if ((c14761.label & Integer.MIN_VALUE) != 0) {
                c14761.label -= Integer.MIN_VALUE;
            } else {
                c14761 = new C14761(continuation);
            }
        } else {
            c14761 = new C14761(continuation);
        }
        Object objInvoke = c14761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14761.label;
        Observation observation = null;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objInvoke);
                    ScreenPort screen = getScreen();
                    c14761.L$0 = function1;
                    c14761.Z$0 = z;
                    c14761.label = 1;
                    objInvoke = screen.snapshot(c14761);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        z = c14761.Z$0;
                        function1 = (Function1) c14761.L$0;
                        ResultKt.throwOnFailure(objInvoke);
                    } else {
                        if (i == 2) {
                            screenSnapshot = (ScreenSnapshot) c14761.L$1;
                            function3 = (Function1) c14761.L$0;
                            try {
                                ResultKt.throwOnFailure(objInvoke);
                                bArr2 = (byte[]) objInvoke;
                            } catch (Exception e2) {
                                e = e2;
                                AppAccessFallbackKt.rethrowAppAccess(e);
                                bArr2 = null;
                            }
                            byte[] bArr4 = bArr2;
                            function2 = function3;
                            bArr = bArr4;
                            if (screenSnapshot != null) {
                                c14761.L$0 = function2;
                                c14761.L$1 = screenSnapshot;
                                c14761.L$2 = bArr;
                                c14761.L$3 = screenSnapshot;
                                c14761.L$4 = this;
                                c14761.label = 3;
                                tree = readTree(screenSnapshot, c14761);
                                if (tree == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function4 = function2;
                                objInvoke = tree;
                                screenSnapshot2 = screenSnapshot;
                                ocr = ((TreeRead) objInvoke).getOcr();
                                if (ocr == null) {
                                    ocr = CollectionsKt.emptyList();
                                }
                                observationInterfaceRead = this.interfaceRead(screenSnapshot, ocr);
                                if (observationInterfaceRead == null) {
                                    screenSnapshot = screenSnapshot2;
                                    function2 = function4;
                                    function4 = function2;
                                    observationInterfaceRead = null;
                                    byte[] bArr5 = bArr;
                                    screenSnapshot3 = screenSnapshot;
                                    bArr3 = bArr5;
                                } else if (observationInterfaceRead.getText().length() > 0) {
                                    bArr3 = bArr;
                                    screenSnapshot3 = screenSnapshot2;
                                } else {
                                    bArr3 = bArr;
                                    screenSnapshot3 = screenSnapshot2;
                                    observationInterfaceRead = null;
                                }
                            } else {
                                function4 = function2;
                                observationInterfaceRead = null;
                                byte[] bArr6 = bArr;
                                screenSnapshot3 = screenSnapshot;
                                bArr3 = bArr6;
                            }
                            if (screenSnapshot3 != null) {
                                c14761.L$0 = screenSnapshot3;
                                c14761.L$1 = bArr3;
                                c14761.L$2 = observationInterfaceRead;
                                c14761.L$3 = null;
                                c14761.L$4 = null;
                                c14761.label = 4;
                                objInvoke = function4.invoke(c14761);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return new Look(CollectionsKt.listOfNotNull((Object[]) new Observation[]{observationInterfaceRead, observation}), bArr3, screenSnapshot3 == null && screenSnapshot3.getProtected());
                        }
                        if (i == 3) {
                            this = (ScreenSession) c14761.L$4;
                            screenSnapshot = (ScreenSnapshot) c14761.L$3;
                            bArr = (byte[]) c14761.L$2;
                            screenSnapshot2 = (ScreenSnapshot) c14761.L$1;
                            function4 = (Function1) c14761.L$0;
                            ResultKt.throwOnFailure(objInvoke);
                            ocr = ((TreeRead) objInvoke).getOcr();
                            if (ocr == null) {
                                ocr = CollectionsKt.emptyList();
                            }
                            observationInterfaceRead = this.interfaceRead(screenSnapshot, ocr);
                            if (observationInterfaceRead == null) {
                                screenSnapshot = screenSnapshot2;
                                function2 = function4;
                                function4 = function2;
                                observationInterfaceRead = null;
                                byte[] bArr7 = bArr;
                                screenSnapshot3 = screenSnapshot;
                                bArr3 = bArr7;
                            } else if (observationInterfaceRead.getText().length() > 0) {
                                bArr3 = bArr;
                                screenSnapshot3 = screenSnapshot2;
                            } else {
                                bArr3 = bArr;
                                screenSnapshot3 = screenSnapshot2;
                                observationInterfaceRead = null;
                            }
                            if (screenSnapshot3 != null && function4 != null) {
                                c14761.L$0 = screenSnapshot3;
                                c14761.L$1 = bArr3;
                                c14761.L$2 = observationInterfaceRead;
                                c14761.L$3 = null;
                                c14761.L$4 = null;
                                c14761.label = 4;
                                objInvoke = function4.invoke(c14761);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return new Look(CollectionsKt.listOfNotNull((Object[]) new Observation[]{observationInterfaceRead, observation}), bArr3, screenSnapshot3 == null && screenSnapshot3.getProtected());
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        observationInterfaceRead = (Observation) c14761.L$2;
                        bArr3 = (byte[]) c14761.L$1;
                        screenSnapshot3 = (ScreenSnapshot) c14761.L$0;
                        ResultKt.throwOnFailure(objInvoke);
                    }
                    observation = (Observation) objInvoke;
                    return new Look(CollectionsKt.listOfNotNull((Object[]) new Observation[]{observationInterfaceRead, observation}), bArr3, screenSnapshot3 == null && screenSnapshot3.getProtected());
                }
                Function1<? super Continuation<? super Observation>, ? extends Object> function5 = function1;
                z2 = z;
                screenSnapshot = (ScreenSnapshot) objInvoke;
                function2 = function5;
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            AppAccessFallbackKt.rethrowAppAccess(e5);
            function2 = function1;
            z2 = z;
            screenSnapshot = null;
        }
        if (!z2 || screenSnapshot == null || screenSnapshot.getProtected() || screenSnapshot.getCaptureError() != null) {
            bArr = null;
        } else {
            try {
                ScreenPort screen2 = getScreen();
                c14761.L$0 = function2;
                c14761.L$1 = screenSnapshot;
                c14761.label = 2;
                Object objScreenshotPng = screen2.screenshotPng(c14761);
                if (objScreenshotPng == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Function1<? super Continuation<? super Observation>, ? extends Object> function6 = function2;
                objInvoke = objScreenshotPng;
                function3 = function6;
                bArr2 = (byte[]) objInvoke;
                byte[] bArr8 = bArr2;
                function2 = function3;
                bArr = bArr8;
            } catch (Exception e6) {
                Function1<? super Continuation<? super Observation>, ? extends Object> function7 = function2;
                e = e6;
                function3 = function7;
                AppAccessFallbackKt.rethrowAppAccess(e);
                bArr2 = null;
            }
        }
        if (screenSnapshot != null) {
            c14761.L$0 = function2;
            c14761.L$1 = screenSnapshot;
            c14761.L$2 = bArr;
            c14761.L$3 = screenSnapshot;
            c14761.L$4 = this;
            c14761.label = 3;
            tree = readTree(screenSnapshot, c14761);
            if (tree == coroutine_suspended) {
                return coroutine_suspended;
            }
            function4 = function2;
            objInvoke = tree;
            screenSnapshot2 = screenSnapshot;
            ocr = ((TreeRead) objInvoke).getOcr();
            if (ocr == null) {
                ocr = CollectionsKt.emptyList();
            }
            observationInterfaceRead = this.interfaceRead(screenSnapshot, ocr);
            if (observationInterfaceRead == null) {
                screenSnapshot = screenSnapshot2;
                function2 = function4;
                function4 = function2;
                observationInterfaceRead = null;
                byte[] bArr9 = bArr;
                screenSnapshot3 = screenSnapshot;
                bArr3 = bArr9;
            } else if (observationInterfaceRead.getText().length() > 0) {
                bArr3 = bArr;
                screenSnapshot3 = screenSnapshot2;
            } else {
                bArr3 = bArr;
                screenSnapshot3 = screenSnapshot2;
                observationInterfaceRead = null;
            }
        } else {
            function4 = function2;
            observationInterfaceRead = null;
            byte[] bArr10 = bArr;
            screenSnapshot3 = screenSnapshot;
            bArr3 = bArr10;
        }
        if (screenSnapshot3 != null) {
            c14761.L$0 = screenSnapshot3;
            c14761.L$1 = bArr3;
            c14761.L$2 = observationInterfaceRead;
            c14761.L$3 = null;
            c14761.L$4 = null;
            c14761.label = 4;
            objInvoke = function4.invoke(c14761);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            observation = (Observation) objInvoke;
        }
        return new Look(CollectionsKt.listOfNotNull((Object[]) new Observation[]{observationInterfaceRead, observation}), bArr3, screenSnapshot3 == null && screenSnapshot3.getProtected());
    }

    private final JsonObject onSurface(JsonObject o) {
        String placeKey = this.surface.getFamily().getPlaceKey();
        if (Intrinsics.areEqual(placeKey, ScreenFamily.APP_PLACE)) {
            return o;
        }
        JsonObject jsonObject = o;
        if (!jsonObject.containsKey((Object) ScreenFamily.APP_PLACE)) {
            return o;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), ScreenFamily.APP_PLACE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        JsonNull jsonNull = (JsonElement) o.get(ScreenFamily.APP_PLACE);
        if (jsonNull == null) {
            jsonNull = JsonNull.INSTANCE;
        }
        return new JsonObject(MapsKt.plus(linkedHashMap2, TuplesKt.to(placeKey, jsonNull)));
    }
}
