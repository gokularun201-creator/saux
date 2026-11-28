package com.wangzan101.mika.core.tool;

import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.capability.PromptSections;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.knowledge.Link;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.safety.verify.Evidence;
import com.wangzan101.mika.core.safety.verify.EvidenceLedger;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.screen.user.ScreenLine;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.screen.vision.ImageOps;
import com.wangzan101.mika.core.screen.vision.ModelImage;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.screen.visual.Recall;
import com.wangzan101.mika.core.screen.visual.Shots;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ToolDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u0080\u00022\u00020\u0001:\u0004ÿ\u0001\u0080\u0002B½\u0001\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u001a\b\u0002\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0010\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010#\u001a\u0004\u0018\u00010\u00112\u0006\u0010$\u001a\u00020\u0006H\u0002J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0011J\"\u00107\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u00108\u001a\u00020\u00112\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110:J\u000e\u0010;\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u0011J\u000e\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0002J&\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00032\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00032\b\b\u0002\u0010A\u001a\u000205J\u0010\u0010^\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010_J\u0006\u0010`\u001a\u000205J$\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\f\u0010b\u001a\b\u0012\u0004\u0012\u00020?0\u00032\b\b\u0002\u0010A\u001a\u000205J\b\u0010c\u001a\u0004\u0018\u00010dJ\f\u0010e\u001a\b\u0012\u0004\u0012\u00020?0\u0003J\u000e\u0010f\u001a\u0002052\u0006\u0010g\u001a\u00020\u0011J\u000e\u0010h\u001a\u0002052\u0006\u0010g\u001a\u00020\u0011J\u0018\u0010i\u001a\u0004\u0018\u00010\u00112\u0006\u0010g\u001a\u00020\u00112\u0006\u0010j\u001a\u00020kJ\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003J\u0012\u0010q\u001a\u0004\u0018\u00010r2\b\u0010g\u001a\u0004\u0018\u00010\u0011J\u0010\u0010s\u001a\u0004\u0018\u00010\u00112\u0006\u0010g\u001a\u00020\u0011J\u000e\u0010t\u001a\u0002052\u0006\u0010g\u001a\u00020\u0011J\u0010\u0010u\u001a\u0004\u0018\u00010v2\u0006\u0010g\u001a\u00020\u0011J\u0014\u0010w\u001a\u00020x2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016J\u0016\u0010z\u001a\u00020x2\u0006\u0010g\u001a\u00020\u00112\u0006\u0010j\u001a\u00020kJ\u000e\u0010{\u001a\u00020x2\u0006\u0010|\u001a\u000205J\u0018\u0010}\u001a\u0004\u0018\u00010~2\u0006\u0010g\u001a\u00020\u00112\u0006\u0010j\u001a\u00020kJ'\u0010\u007f\u001a\u00020~2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\f\b\u0002\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0086@¢\u0006\u0003\u0010\u0084\u0001J@\u0010\u0085\u0001\u001a\u00020~2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\f\b\u0002\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\f\b\u0002\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0086@¢\u0006\u0003\u0010\u008a\u0001J2\u0010\u0094\u0001\u001a\u00020~2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0082@¢\u0006\u0003\u0010\u0095\u0001JZ\u0010\u0096\u0001\u001a\u0003H\u0097\u0001\"\u0005\b\u0000\u0010\u0097\u00012\u0006\u0010g\u001a\u00020\u00112\u0014\u0010\u0098\u0001\u001a\u000f\u0012\u0005\u0012\u0003H\u0097\u0001\u0012\u0004\u0012\u0002050\f2\u001f\u0010\u0099\u0001\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u0003H\u0097\u00010\u009a\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0080@¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J2\u0010\u009d\u0001\u001a\u00020~2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0082@¢\u0006\u0003\u0010\u0095\u0001J;\u0010\u009e\u0001\u001a\u00020~2\u0007\u0010\u009f\u0001\u001a\u00020\u00062\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0082@¢\u0006\u0003\u0010 \u0001JD\u0010¡\u0001\u001a\u00020~2\u0007\u0010\u009f\u0001\u001a\u00020\u00062\u0007\u0010j\u001a\u00030¢\u00012\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00012\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0082@¢\u0006\u0003\u0010£\u0001J+\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u00010\u00032\u000e\u0010¦\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u00010\u00032\t\u0010§\u0001\u001a\u0004\u0018\u00010\u0011H\u0002J#\u0010\u00ad\u0001\u001a\u00020x2\u001a\u0010®\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020x0¯\u00010\fJ\u0019\u0010°\u0001\u001a\u00020~2\u0006\u0010g\u001a\u00020\u00112\u0006\u0010j\u001a\u00020kH\u0002J\b\u0010±\u0001\u001a\u00030\u0083\u0001J\u0011\u0010²\u0001\u001a\u0002052\b\u0010³\u0001\u001a\u00030\u0083\u0001J\u0019\u0010´\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010g\u001a\u00020\u0011H\u0000¢\u0006\u0003\bµ\u0001J\u0012\u0010¶\u0001\u001a\u0005\u0018\u00010·\u00012\u0006\u0010g\u001a\u00020\u0011J\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u00012\u0006\u0010g\u001a\u00020\u00112\b\b\u0002\u0010j\u001a\u00020kJ\u0011\u0010º\u0001\u001a\u00020x2\b\u0010»\u0001\u001a\u00030¼\u0001J\u0019\u0010½\u0001\u001a\u00020x2\u0007\u0010¾\u0001\u001a\u00020\u00112\u0007\u0010¿\u0001\u001a\u00020\u0011J'\u0010À\u0001\u001a\u00030Á\u00012\t\b\u0002\u0010Â\u0001\u001a\u0002052\t\b\u0002\u0010Ã\u0001\u001a\u000205H\u0086@¢\u0006\u0003\u0010Ä\u0001J\u0018\u0010Ê\u0001\u001a\u00020k2\u0007\u0010\u009f\u0001\u001a\u00020\u00112\u0006\u0010j\u001a\u00020kJ\u001a\u0010Ë\u0001\u001a\u00020x2\b\u0010Ì\u0001\u001a\u00030Í\u0001H\u0086@¢\u0006\u0003\u0010Î\u0001J\u0015\u0010Ï\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003H\u0086@¢\u0006\u0002\u0010_J<\u0010Ð\u0001\u001a\u00030Ñ\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\u000f\u0010Ô\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010¯\u00012\u000e\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u0002050¯\u0001H\u0086@¢\u0006\u0003\u0010Ö\u0001J\u0010\u0010×\u0001\u001a\u00020x2\u0007\u0010Ø\u0001\u001a\u00020\u0011J\u0019\u0010Ù\u0001\u001a\u00020x2\u0007\u0010Ø\u0001\u001a\u00020\u00112\u0007\u0010Ú\u0001\u001a\u000205J&\u0010Û\u0001\u001a\u00030Ü\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u00112\u0007\u0010Ý\u0001\u001a\u000205H\u0080@¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J!\u0010à\u0001\u001a\u00020x2\u0007\u0010\u009f\u0001\u001a\u00020\u00112\u0007\u0010á\u0001\u001a\u00020kH\u0000¢\u0006\u0003\bâ\u0001J\u001a\u0010ã\u0001\u001a\u00020x2\u0007\u0010ä\u0001\u001a\u00020\u00112\b\u0010å\u0001\u001a\u00030æ\u0001J\t\u0010ç\u0001\u001a\u00020\u0011H\u0002J$\u0010è\u0001\u001a\u00030é\u00012\b\u0010ê\u0001\u001a\u00030ë\u00012\n\u0010ì\u0001\u001a\u0005\u0018\u00010\u0083\u0001¢\u0006\u0003\u0010í\u0001J \u0010î\u0001\u001a\u0013\u0012\u0005\u0012\u00030ë\u0001\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010ï\u0001H\u0086@¢\u0006\u0002\u0010_J\u0012\u0010ð\u0001\u001a\u0005\u0018\u00010ñ\u0001H\u0086@¢\u0006\u0002\u0010_J(\u0010ò\u0001\u001a\u0002052\t\u0010ó\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010ô\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010õ\u0001\u001a\u0004\u0018\u00010\u0011J\u0017\u0010ö\u0001\u001a\u00020x2\u000e\u0010÷\u0001\u001a\t\u0012\u0005\u0012\u00030ø\u00010\u0003J\u000f\u0010ý\u0001\u001a\u000205H\u0000¢\u0006\u0003\bþ\u0001R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00110(j\b\u0012\u0004\u0012\u00020\u0011`)X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00110(j\b\u0012\u0004\u0012\u00020\u0011`)X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b,\u0010-R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u00168F¢\u0006\u0006\u001a\u0004\b1\u0010-R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u00168F¢\u0006\u0006\u001a\u0004\b3\u0010-R\u0011\u0010B\u001a\u00020C¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010F\u001a\u0004\u0018\u00010G8F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0011\u0010J\u001a\u0002058F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010M\u001a\u0002058F¢\u0006\u0006\u001a\u0004\bN\u0010LR\u0013\u0010O\u001a\u0004\u0018\u00010P8F¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0016\u0010S\u001a\u0004\u0018\u00010T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0016\u0010W\u001a\u0004\u0018\u00010X8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0011\u0010[\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0011\u0010l\u001a\u00020m8F¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0010\u0010\u008b\u0001\u001a\u00030\u0083\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0010\u0010\u0092\u0001\u001a\u00030\u0093\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010¨\u0001\u001a\u0011\u0012\u0005\u0012\u00030¥\u0001\u0012\u0004\u0012\u00020x\u0018\u00010\fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R)\u0010Æ\u0001\u001a\u0002052\u0007\u0010Å\u0001\u001a\u0002058F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bÇ\u0001\u0010L\"\u0006\bÈ\u0001\u0010É\u0001R\u001b\u0010ù\u0001\u001a\t\u0012\u0005\u0012\u00030ú\u00010\u00038F¢\u0006\b\u001a\u0006\bû\u0001\u0010ü\u0001¨\u0006\u0081\u0002"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "", "capabilities", "", "Lcom/wangzan101/mika/core/capability/Capability;", "tools", "Lcom/wangzan101/mika/core/tool/AgentTool;", "sections", "Lcom/wangzan101/mika/core/capability/PromptSections;", "config", "Lcom/wangzan101/mika/core/tool/ToolConfig;", "surfaceLayer", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/tool/ToolContext;", "Lcom/wangzan101/mika/core/tool/SurfaceLayer;", "formerPrefix", "", "", "renamed", "retired", "moved", "dynamicCapabilities", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/tool/ToolConfig;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;)V", "evidenceLog", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", "shots", "Lcom/wangzan101/mika/core/screen/visual/Shots;", "ctx", "getCtx$core", "()Lcom/wangzan101/mika/core/tool/ToolContext;", "surfaces", "folding", "screenGroups", "groupOf", "t", "registry", "Lcom/wangzan101/mika/core/tool/ToolRegistry;", "opened", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "usedGroups", "entryless", "getEntryless", "()Ljava/util/Set;", "entryless$delegate", "Lkotlin/Lazy;", UiStates.EXPANDED, "getExpanded", "used", "getUsed", "expand", "", ProviderStore.USE_GROUP, "preload", "task", "previous", "", "userWords", "text", "openSet", "offeredNow", "Lcom/wangzan101/mika/core/model/ToolSpec;", "screenExtra", McpCategory.ALL, "legacy", "Lcom/wangzan101/mika/core/tool/LegacyNames;", "getLegacy", "()Lcom/wangzan101/mika/core/tool/LegacyNames;", "vision", "Lcom/wangzan101/mika/core/screen/vision/VisionService;", "getVision", "()Lcom/wangzan101/mika/core/screen/vision/VisionService;", "seesImages", "getSeesImages", "()Z", "inlineScreen", "getInlineScreen", "utterances", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "getUtterances", "()Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "imageOps", "Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "getImageOps", "()Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "skillCatalog", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "getSkillCatalog$core", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "surface", "getSurface", "()Ljava/lang/String;", "placeMode", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scriptsOffered", "promptSections", "specs", "offScreenGuard", "Lcom/wangzan101/mika/core/safety/guard/OffScreenGuard;", "definitions", "writesScreen", "name", "offScreen", "callReason", "args", "Lkotlinx/serialization/json/JsonObject;", "index", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "getIndex", "()Lcom/wangzan101/mika/core/tool/ToolIndex;", "batchable", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "surfaceOf", "composite", "gateTarget", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "setVisibleObservations", "", "readIds", "aim", "release", "succeeded", "misaimed", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "executeRead", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "step", "", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "pass", "Lcom/wangzan101/mika/core/tool/ActionPass;", "sub", "Lcom/wangzan101/mika/core/tool/SubActions;", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Lcom/wangzan101/mika/core/tool/ActionPass;Ljava/lang/Integer;Lcom/wangzan101/mika/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executed", "manualControl", "Lcom/wangzan101/mika/core/run/ManualControl;", "getManualControl", "()Lcom/wangzan101/mika/core/run/ManualControl;", "setManualControl", "(Lcom/wangzan101/mika/core/run/ManualControl;)V", "manualObserver", "Lcom/wangzan101/mika/core/run/ManualControl$Observer;", "dispatch", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Ljava/lang/Integer;Lcom/wangzan101/mika/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withScreenControl", ExifInterface.GPS_DIRECTION_TRUE, "successful", "block", "Lkotlin/coroutines/Continuation;", "withScreenControl$core", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchAutomatic", "dispatchTool", "tool", "(Lcom/wangzan101/mika/core/tool/AgentTool;Lcom/wangzan101/mika/core/model/Part$ToolCall;Ljava/lang/Integer;Lcom/wangzan101/mika/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/AgentTool;Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/model/Part$ToolCall;Ljava/lang/Integer;Lcom/wangzan101/mika/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remember", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "observations", PluginManifest.KIND_CAPABILITY, "observer", "getObserver", "()Lkotlin/jvm/functions/Function1;", "setObserver", "(Lkotlin/jvm/functions/Function1;)V", "observeMcpCalls", "onStarted", "Lkotlin/Function0;", EnvironmentCompat.MEDIA_UNKNOWN, "ledgerMark", "readSince", "mark", "declared", "declared$core", "declaredRisk", "Lcom/wangzan101/mika/core/tool/Risk;", "approvalRisk", "Lcom/wangzan101/mika/core/action/Risk;", "noteUserScreen", "screen", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "noteUserAnswer", PageDialog.PROMPT, TaskService.EXTRA_ANSWER, "evidence", "Lcom/wangzan101/mika/core/safety/verify/Evidence;", "withImage", "fresh", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "captureTargets", "getCaptureTargets", "setCaptureTargets", "(Z)V", "portRecord", "settle", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleText", "waitUntil", "Lcom/wangzan101/mika/core/tool/UntilOutcome;", "until", "Lcom/wangzan101/mika/core/tool/Until;", "clock", "interrupted", "(Lcom/wangzan101/mika/core/tool/Until;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outwardStart", KnowledgeIndex.SITE, "outwardEnd", "done", "beforeWrite", "Lcom/wangzan101/mika/core/capability/Paced;", "outward", "beforeWrite$core", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterWrite", "result", "afterWrite$core", "noteTakeover", HelperHandoff.KEY_REASON, "back", "Lcom/wangzan101/mika/core/tool/HandBack;", "stepLabel", "modelImage", "Lcom/wangzan101/mika/core/model/Part$Image;", "img", "", "screenshotId", "([BLjava/lang/Integer;)Lcom/wangzan101/mika/core/model/Part$Image;", "imageNow", "Lkotlin/Pair;", "lookNow", "Lcom/wangzan101/mika/core/tool/ToolDispatcher$Glance;", "linkAllowed", "action", "uri", "pkg", "allowLinks", "links", "Lcom/wangzan101/mika/core/learn/knowledge/Link;", "savedChanges", "Lcom/wangzan101/mika/core/learn/memory/Change;", "getSavedChanges", "()Ljava/util/List;", "keepsRecallImages", "keepsRecallImages$core", "Glance", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolDispatcher {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String MORE_TOOLS = "moreTools";
    private final List<Capability> capabilities;
    private final ToolContext ctx;

    /* JADX INFO: renamed from: entryless$delegate, reason: from kotlin metadata */
    private final Lazy entryless;
    private final EvidenceLog evidenceLog;
    private int executed;
    private final List<String> folding;
    private final LegacyNames legacy;
    private ManualControl manualControl;
    private final ManualControl.Observer manualObserver;
    private Function1<? super Observation, Unit> observer;
    private final LinkedHashSet<String> opened;
    private final ToolRegistry registry;
    private final Set<String> screenGroups;
    private final List<PromptSections> sections;
    private final Shots shots;
    private final SurfaceLayer surfaces;
    private final LinkedHashSet<String> usedGroups;

    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HandBackOutcome.values().length];
            try {
                iArr[HandBackOutcome.complete.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HandBackOutcome.skipped.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HandBackOutcome.timeout.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HandBackOutcome.aborted.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$dispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {}, l = {237}, m = "dispatch", n = {}, s = {})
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
            return ToolDispatcher.this.dispatch(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$dispatchAutomatic$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0}, l = {266}, m = "dispatchAutomatic", n = {"opening"}, s = {"L$0"})
    static final class C15101 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15101(Continuation<? super C15101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.dispatchAutomatic(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$dispatchTool$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0}, l = {291}, m = "dispatchTool", n = {"ok"}, s = {"L$0"})
    static final class C15111 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15111(Continuation<? super C15111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.dispatchTool(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$evidence$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0}, l = {409}, m = "evidence", n = {"e"}, s = {"L$0"})
    static final class C15121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15121(Continuation<? super C15121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.evidence(false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$lookNow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {}, l = {480}, m = "lookNow", n = {}, s = {})
    static final class C15131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15131(Continuation<? super C15131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.lookNow(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0, 0, 0, 0, 0}, l = {310}, m = "run", n = {"tool", "args", "mcpConnector", "outerWait", "outerIdle"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0"})
    static final class C15141 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C15141(Continuation<? super C15141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToolDispatcher.this.run(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ToolDispatcher(List<? extends Capability> capabilities, List<? extends AgentTool> tools, List<? extends PromptSections> sections, ToolConfig config, Function1<? super ToolContext, ? extends SurfaceLayer> surfaceLayer, Map<String, String> formerPrefix, Map<String, String> renamed, Map<String, String> retired, Map<String, ? extends List<String>> moved, Set<String> dynamicCapabilities) {
        BundledScripts bundledScripts;
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(surfaceLayer, "surfaceLayer");
        Intrinsics.checkNotNullParameter(formerPrefix, "formerPrefix");
        Intrinsics.checkNotNullParameter(renamed, "renamed");
        Intrinsics.checkNotNullParameter(retired, "retired");
        Intrinsics.checkNotNullParameter(moved, "moved");
        Intrinsics.checkNotNullParameter(dynamicCapabilities, "dynamicCapabilities");
        this.capabilities = capabilities;
        this.sections = sections;
        EvidenceLog evidenceLog = new EvidenceLog(null, 1, 0 == true ? 1 : 0);
        this.evidenceLog = evidenceLog;
        this.shots = new Shots();
        ToolIndex toolIndex = new ToolIndex(tools, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        Iterator it = capabilities.iterator();
        while (true) {
            if (!it.hasNext()) {
                bundledScripts = null;
                break;
            }
            BundledScripts scripts = ((Capability) it.next()).getScripts();
            if (scripts != null) {
                bundledScripts = scripts;
                break;
            }
        }
        ToolContext toolContext = new ToolContext(config, evidenceLog, toolIndex, bundledScripts, this.shots);
        this.ctx = toolContext;
        this.surfaces = surfaceLayer.invoke(toolContext);
        Iterator<T> it2 = this.capabilities.iterator();
        while (it2.hasNext()) {
            ((Capability) it2.next()).onTaskStart(this.ctx);
        }
        List<Capability> list = this.capabilities;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Capability) obj).getFolds()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Capability) it3.next()).getId());
        }
        this.folding = arrayList3;
        List<Capability> list2 = this.capabilities;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            Capability capability = (Capability) obj2;
            if (capability.getFolds() && capability.getFamily() != null) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((Capability) it4.next()).getId());
        }
        this.screenGroups = CollectionsKt.toSet(arrayList6);
        this.registry = new ToolRegistry(this.ctx, tools, new ToolDispatcher$registry$1(this), dynamicCapabilities);
        this.opened = new LinkedHashSet<>();
        this.usedGroups = new LinkedHashSet<>();
        this.entryless = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.tool.ToolDispatcher$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ToolDispatcher.entryless_delegate$lambda$7(this.f$0);
            }
        });
        this.legacy = new LegacyNames(this.ctx.getTools(), formerPrefix, renamed, retired, moved);
        this.manualObserver = new ManualControl.Observer();
    }

    public /* synthetic */ ToolDispatcher(List list, List list2, List list3, ToolConfig toolConfig, Function1 function1, Map map, Map map2, Map map3, Map map4, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, toolConfig, function1, (i & 32) != 0 ? MapsKt.emptyMap() : map, (i & 64) != 0 ? MapsKt.emptyMap() : map2, (i & 128) != 0 ? MapsKt.emptyMap() : map3, (i & 256) != 0 ? MapsKt.emptyMap() : map4, (i & 512) != 0 ? SetsKt.emptySet() : set);
    }

    /* JADX INFO: renamed from: getCtx$core, reason: from getter */
    public final ToolContext getCtx() {
        return this.ctx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String groupOf(AgentTool t) {
        if (CollectionsKt.contains(this.folding, t.getCapability())) {
            return t.getCapability();
        }
        if (!t.getWithScreens() || this.screenGroups.isEmpty()) {
            return null;
        }
        return "screens";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set entryless_delegate$lambda$7(ToolDispatcher toolDispatcher) {
        List<String> list = toolDispatcher.folding;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            if (!toolDispatcher.registry.members(str).isEmpty() && !toolDispatcher.registry.hasEntry(str)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    private final Set<String> getEntryless() {
        return (Set) this.entryless.getValue();
    }

    public final Set<String> getExpanded() {
        return SetsKt.plus((Set) getEntryless(), (Iterable) this.opened);
    }

    public final Set<String> getUsed() {
        return CollectionsKt.toSet(this.usedGroups);
    }

    public final boolean expand(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        return this.folding.contains(group) && !getEntryless().contains(group) && !this.registry.members(group).isEmpty() && this.opened.add(group);
    }

    public final List<String> preload(String task, Collection<String> previous) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(previous, "previous");
        List<Capability> list = this.capabilities;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Capability capability = (Capability) obj;
            if (capability.getFolds() && (previous.contains(capability.getId()) || capability.preload(task))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Capability) it.next()).getId());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (expand((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    public final String userWords(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Iterator<T> it = this.capabilities.iterator();
        while (it.hasNext()) {
            text = ((Capability) it.next()).userWords(text);
        }
        return text;
    }

    private final Set<String> openSet() {
        Set<String> expanded = getExpanded();
        Set<String> set = expanded;
        if ((set instanceof Collection) && set.isEmpty()) {
            return expanded;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (this.screenGroups.contains((String) it.next())) {
                return SetsKt.plus(expanded, "screens");
            }
        }
        return expanded;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List offeredNow$default(ToolDispatcher toolDispatcher, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return toolDispatcher.offeredNow(list, z);
    }

    public final List<ToolSpec> offeredNow(List<ToolSpec> screenExtra, boolean all) {
        Intrinsics.checkNotNullParameter(screenExtra, "screenExtra");
        List<ToolSpec> listLayered = this.registry.layered(all ? SetsKt.plus((Set<? extends String>) CollectionsKt.toSet(this.folding), "screens") : openSet(), this.screenGroups.isEmpty() ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to("screens", screenExtra)));
        return this.screenGroups.isEmpty() ? CollectionsKt.plus((Collection) listLayered, (Iterable) screenExtra) : listLayered;
    }

    public final LegacyNames getLegacy() {
        return this.legacy;
    }

    public final VisionService getVision() {
        return this.ctx.getConfig().getVision();
    }

    public final boolean getSeesImages() {
        return this.ctx.getConfig().getVisionEnabled();
    }

    public final boolean getInlineScreen() {
        return this.ctx.getConfig().getInlineScreen();
    }

    public final UserUtterances getUtterances() {
        return this.ctx.getConfig().getUtterances();
    }

    private final ImageOps getImageOps() {
        return this.ctx.getConfig().getImageOps();
    }

    public final GuideCatalog getSkillCatalog$core() {
        return this.ctx.getConfig().getSkills();
    }

    public final String getSurface() {
        return this.surfaces.getCurrent();
    }

    public final Object placeMode(Continuation<? super String> continuation) {
        return this.surfaces.mode(continuation);
    }

    public final boolean scriptsOffered() {
        BundledScripts scripts = this.ctx.getScripts();
        return scripts != null && scripts.offered();
    }

    public static /* synthetic */ List promptSections$default(ToolDispatcher toolDispatcher, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return toolDispatcher.promptSections(list, z);
    }

    public final List<String> promptSections(List<ToolSpec> specs, boolean all) {
        int i;
        Set set;
        Intrinsics.checkNotNullParameter(specs, "specs");
        List<ToolSpec> list = specs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ToolSpec) it.next()).getName());
        }
        Set set2 = CollectionsKt.toSet(arrayList);
        List<Capability> list2 = this.capabilities;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (((Capability) obj).getFamily() != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList<Capability> arrayList3 = arrayList2;
        int i2 = 0;
        if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
            i = 0;
        } else {
            int i3 = 0;
            for (Capability capability : arrayList3) {
                Set set3 = set2;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator it2 = set3.iterator();
                    while (it2.hasNext()) {
                        ToolInfo toolInfo = this.ctx.getTools().get((String) it2.next());
                        if (Intrinsics.areEqual(toolInfo != null ? toolInfo.getCapability() : null, capability.getId())) {
                            i3++;
                            if (i3 >= 0) {
                                break;
                            }
                            CollectionsKt.throwCountOverflow();
                            break;
                        }
                    }
                }
            }
            i = i3;
        }
        if (all) {
            set = null;
        } else {
            List<Capability> list3 = this.capabilities;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list3) {
                Capability capability2 = (Capability) obj2;
                if (!capability2.getFolds() || getExpanded().contains(capability2.getId())) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                arrayList6.add(((Capability) it3.next()).getId());
            }
            set = CollectionsKt.toSet(arrayList6);
        }
        List<Capability> list4 = this.capabilities;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : list4) {
            Capability capability3 = (Capability) obj3;
            if (capability3.getFamily() != null && (set == null || set.contains(capability3.getId()))) {
                arrayList7.add(obj3);
            }
        }
        ArrayList<Capability> arrayList8 = arrayList7;
        if (!(arrayList8 instanceof Collection) || !arrayList8.isEmpty()) {
            for (Capability capability4 : arrayList8) {
                Set set4 = set2;
                if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                    Iterator it4 = set4.iterator();
                    while (it4.hasNext()) {
                        ToolInfo toolInfo2 = this.ctx.getTools().get((String) it4.next());
                        if (Intrinsics.areEqual(toolInfo2 != null ? toolInfo2.getCapability() : null, capability4.getId())) {
                            i2++;
                            if (i2 >= 0) {
                                break;
                            }
                            CollectionsKt.throwCountOverflow();
                            break;
                        }
                    }
                }
            }
        }
        PromptEnv promptEnv = new PromptEnv(set2, getInlineScreen(), i, set, i2);
        List<PromptSections> list5 = this.sections;
        ArrayList arrayList9 = new ArrayList();
        Iterator<T> it5 = list5.iterator();
        while (it5.hasNext()) {
            CollectionsKt.addAll(arrayList9, ((PromptSections) it5.next()).sections(promptEnv));
        }
        return arrayList9;
    }

    public final OffScreenGuard offScreenGuard() {
        Iterator<T> it = this.capabilities.iterator();
        while (it.hasNext()) {
            OffScreenGuard offScreenGuardGuard = ((Capability) it.next()).guard();
            if (offScreenGuardGuard != null) {
                return offScreenGuardGuard;
            }
        }
        return null;
    }

    public final List<ToolSpec> definitions() {
        return this.registry.definitions();
    }

    public final boolean writesScreen(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        return agentToolDeclared != null && AgentToolKt.getWritesScreen(agentToolDeclared);
    }

    public final boolean offScreen(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        return agentToolDeclared != null && agentToolDeclared.getOffScreen();
    }

    public final String callReason(String name, JsonObject args) {
        String content;
        String string;
        ToolDef def;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        AgentTool agentToolDeclared = this.registry.declared(name);
        if (agentToolDeclared != null && (def = agentToolDeclared.getDef()) != null && def.getOwnReason()) {
            return null;
        }
        Object obj = args.get(HelperHandoff.KEY_REASON);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (string = StringsKt.trim((CharSequence) content).toString()) == null) {
            return null;
        }
        String str = string;
        return str.length() != 0 ? str : null;
    }

    public final ToolIndex getIndex() {
        return this.ctx.getTools();
    }

    public final List<String> batchable() {
        return this.registry.batchable();
    }

    public final Verb verb(String name) {
        return this.ctx.getTools().verb(name);
    }

    public final String surfaceOf(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.surfaces.surfaceOf(this.registry.declared(name));
    }

    public final boolean composite(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        return agentToolDeclared != null && agentToolDeclared.getComposite();
    }

    public final GateTarget gateTarget(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        if (agentToolDeclared == null) {
            return null;
        }
        if (agentToolDeclared.getRisk() != Risk.External) {
            agentToolDeclared = null;
        }
        if (agentToolDeclared != null) {
            return agentToolDeclared.getGateTarget();
        }
        return null;
    }

    public final void setVisibleObservations(Set<String> readIds) {
        Intrinsics.checkNotNullParameter(readIds, "readIds");
        this.surfaces.setVisible(readIds);
    }

    public final void aim(String name, JsonObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        SurfaceLayer surfaceLayer = this.surfaces;
        AgentTool agentToolDeclared = this.registry.declared(name);
        surfaceLayer.enter(agentToolDeclared != null ? agentToolDeclared.aimAt(args) : null);
    }

    public final void release(boolean succeeded) {
        this.surfaces.leave(succeeded);
    }

    public final ToolExecution misaimed(String name, JsonObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        AgentTool agentToolDeclared = this.registry.declared(name);
        if (agentToolDeclared != null) {
            return this.surfaces.misaimed(agentToolDeclared, args, this.ctx.getTools());
        }
        return null;
    }

    public static /* synthetic */ Object executeRead$default(ToolDispatcher toolDispatcher, Part.ToolCall toolCall, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return toolDispatcher.executeRead(toolCall, num, continuation);
    }

    public final Object executeRead(Part.ToolCall toolCall, Integer num, Continuation<? super ToolExecution> continuation) {
        AgentTool agentToolDeclared = this.registry.declared(toolCall.getName());
        return (agentToolDeclared == null || (AgentToolKt.getReadOnly(agentToolDeclared) && agentToolDeclared.readOnly(CallJsonKt.parseArgs(toolCall.getArgsJson())))) ? dispatch(toolCall, num, null, continuation) : ToolResultsKt.fail("not_a_read", Feedback.INSTANCE.format("not_a_read", TuplesKt.to("tool", toolCall.getName())), false);
    }

    public final Object execute(Part.ToolCall toolCall, ActionPass actionPass, Integer num, SubActions subActions, Continuation<? super ToolExecution> continuation) {
        return dispatch(toolCall, num, subActions, continuation);
    }

    public final ManualControl getManualControl() {
        return this.manualControl;
    }

    public final void setManualControl(ManualControl manualControl) {
        this.manualControl = manualControl;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.ToolDispatcher$dispatch$3, reason: invalid class name */
    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher$dispatch$3", f = "ToolDispatcher.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Part.ToolCall $call;
        final /* synthetic */ Integer $step;
        final /* synthetic */ SubActions $sub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Part.ToolCall toolCall, Integer num, SubActions subActions, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$call = toolCall;
            this.$step = num;
            this.$sub = subActions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ToolDispatcher.this.new AnonymousClass3(this.$call, this.$step, this.$sub, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ToolDispatcher.this.dispatchAutomatic(this.$call, this.$step, this.$sub, this);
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
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dispatch(Part.ToolCall toolCall, Integer num, SubActions subActions, Continuation<? super ToolExecution> continuation) {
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
        Object objWithScreenControl$core = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithScreenControl$core);
                String name = toolCall.getName();
                Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.tool.ToolDispatcher$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ToolDispatcher.dispatch$lambda$29((ToolExecution) obj));
                    }
                };
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(toolCall, num, subActions, null);
                anonymousClass1.label = 1;
                objWithScreenControl$core = withScreenControl$core(name, function1, anonymousClass3, anonymousClass1);
                if (objWithScreenControl$core == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithScreenControl$core);
            }
            return (ToolExecution) objWithScreenControl$core;
        } catch (ManualControl.Interrupted e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return ToolResultsKt.fail(ManualControl.CHANGED, message, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dispatch$lambda$29(ToolExecution it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !Intrinsics.areEqual(it.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) false));
    }

    public final <T> Object withScreenControl$core(String str, Function1<? super T, Boolean> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        ManualControl manualControl = this.manualControl;
        if (manualControl == null) {
            return function2.invoke(continuation);
        }
        if (offScreen(str) || composite(str)) {
            return function2.invoke(continuation);
        }
        Verb verb = verb(str);
        boolean zContains = CollectionsKt.contains(SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Screenshot, Verb.ReadPage}), verb);
        return manualControl.automatic(zContains, zContains && verb != Verb.ReadPage, function1, this.manualObserver, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object dispatchAutomatic(Part.ToolCall toolCall, Integer num, SubActions subActions, Continuation<? super ToolExecution> continuation) throws Throwable {
        C15101 c15101;
        String str;
        AgentTool agentTool;
        if (continuation instanceof C15101) {
            c15101 = (C15101) continuation;
            if ((c15101.label & Integer.MIN_VALUE) != 0) {
                c15101.label -= Integer.MIN_VALUE;
            } else {
                c15101 = new C15101(continuation);
            }
        } else {
            c15101 = new C15101(continuation);
        }
        C15101 c15102 = c15101;
        Object objDispatchTool = c15102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15102.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDispatchTool);
            this.surfaces.skip();
            AgentTool agentTool2 = this.registry.get(toolCall.getName());
            if (agentTool2 == null) {
                return unknown(toolCall.getName(), CallJsonKt.parseArgs(toolCall.getArgsJson()));
            }
            String strGroupOf = groupOf(agentTool2);
            if (strGroupOf != null && !Intrinsics.areEqual(strGroupOf, "screens") && agentTool2.getEntry() != Entry.Alone) {
                this.usedGroups.add(strGroupOf);
            }
            if (strGroupOf == null || agentTool2.getEntry() == Entry.Alone) {
                strGroupOf = null;
            } else if (Intrinsics.areEqual(strGroupOf, "screens")) {
                strGroupOf = this.surfaces.getCurrent();
                if (!this.screenGroups.contains(strGroupOf)) {
                    strGroupOf = null;
                }
            }
            String str2 = (strGroupOf == null || !expand(strGroupOf)) ? null : strGroupOf;
            c15102.L$0 = str2;
            c15102.label = 1;
            objDispatchTool = dispatchTool(agentTool2, toolCall, num, subActions, c15102);
            if (objDispatchTool == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c15102.L$0;
            ResultKt.throwOnFailure(objDispatchTool);
        }
        ToolExecution toolExecution = (ToolExecution) objDispatchTool;
        List<Verb> followUpTools = toolExecution.getFollowUpTools();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = followUpTools.iterator();
        while (it.hasNext()) {
            String strNameOf$default = ToolIndex.nameOf$default(this.ctx.getTools(), (Verb) it.next(), null, 2, null);
            String strGroupOf2 = (strNameOf$default == null || (agentTool = this.registry.get(strNameOf$default)) == null) ? null : groupOf(agentTool);
            if (strGroupOf2 != null) {
                arrayList.add(strGroupOf2);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listDistinct) {
            if (expand((String) obj)) {
                arrayList2.add(obj);
            }
        }
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(str), (Iterable) arrayList2);
        return listPlus.isEmpty() ? toolExecution : ToolExecution.with$default(toolExecution, new JsonObject(MapsKt.plus(toolExecution.getContent(), TuplesKt.to(MORE_TOOLS, JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(listPlus, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.tool.ToolDispatcher$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ToolDispatcher.dispatchAutomatic$lambda$37(this.f$0, (String) obj2);
            }
        }, 30, null))))), null, null, null, null, null, null, null, null, 0L, null, null, 4094, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence dispatchAutomatic$lambda$37(ToolDispatcher toolDispatcher, String opened) {
        Intrinsics.checkNotNullParameter(opened, "opened");
        Feedback feedback = Feedback.INSTANCE;
        Pair<String, ? extends Object>[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to(ProviderStore.USE_GROUP, opened);
        List<String> listMembers = toolDispatcher.registry.members(opened);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMembers) {
            AgentTool agentTool = toolDispatcher.registry.get((String) obj);
            if ((agentTool != null ? agentTool.getEntry() : null) == null) {
                arrayList.add(obj);
            }
        }
        pairArr[1] = TuplesKt.to("examples", CollectionsKt.joinToString$default(CollectionsKt.take(arrayList, 4), null, null, null, 0, null, null, 63, null));
        return feedback.format("group_opened", pairArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object dispatchTool(AgentTool agentTool, Part.ToolCall toolCall, Integer num, SubActions subActions, Continuation<? super ToolExecution> continuation) throws Throwable {
        C15111 c15111;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof C15111) {
            c15111 = (C15111) continuation;
            if ((c15111.label & Integer.MIN_VALUE) != 0) {
                c15111.label -= Integer.MIN_VALUE;
            } else {
                c15111 = new C15111(continuation);
            }
        } else {
            c15111 = new C15111(continuation);
        }
        C15111 c15112 = c15111;
        Object objRun = c15112.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15112.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRun);
            try {
                JsonObject jsonObject = StringsKt.isBlank(toolCall.getArgsJson()) ? new JsonObject(MapsKt.emptyMap()) : Json.INSTANCE.parseToJsonElement(toolCall.getArgsJson());
                ToolDef toolDefDef = agentTool.def(this.ctx);
                JsonObject jsonObject2 = jsonObject instanceof JsonObject ? (JsonObject) jsonObject : null;
                if (jsonObject2 != null) {
                    Args args = new Args(toolDefDef, jsonObject2);
                    ToolExecution toolExecutionIdAsSnapshot = this.shots.idAsSnapshot(args.getO());
                    if (toolExecutionIdAsSnapshot != null) {
                        return toolExecutionIdAsSnapshot;
                    }
                    ToolExecution toolExecutionMisaimed = misaimed(toolCall.getName(), args.getO());
                    if (toolExecutionMisaimed != null) {
                        return toolExecutionMisaimed;
                    }
                    aim(toolCall.getName(), args.getO());
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    try {
                        c15112.L$0 = booleanRef2;
                        c15112.label = 1;
                        objRun = run(agentTool, args, toolCall, num, subActions, c15112);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanRef = booleanRef2;
                    } catch (Throwable th) {
                        th = th;
                        booleanRef = booleanRef2;
                        release(booleanRef.element);
                        throw th;
                    }
                } else {
                    throw new ArgError("arguments", "must be a JSON object");
                }
            } catch (ArgError e) {
                return ToolResultsKt.invalid(e);
            } catch (SerializationException unused) {
                return ToolResultsKt.invalid(new ArgError("arguments", "not valid JSON"));
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) c15112.L$0;
            try {
                ResultKt.throwOnFailure(objRun);
            } catch (Throwable th2) {
                th = th2;
                release(booleanRef.element);
                throw th;
            }
        }
        booleanRef.element = Intrinsics.areEqual(((ToolExecution) objRun).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
        release(booleanRef.element);
        return objRun;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object run(AgentTool agentTool, Args args, Part.ToolCall toolCall, Integer num, SubActions subActions, Continuation<? super ToolExecution> continuation) {
        C15141 c15141;
        AgentTool agentTool2;
        Args args2;
        Ref.ObjectRef objectRef;
        int i;
        long j;
        JsonObject jsonObject;
        String strArgStr;
        if (continuation instanceof C15141) {
            c15141 = (C15141) continuation;
            if ((c15141.label & Integer.MIN_VALUE) != 0) {
                c15141.label -= Integer.MIN_VALUE;
            } else {
                c15141 = new C15141(continuation);
            }
        } else {
            c15141 = new C15141(continuation);
        }
        C15141 c15142 = c15141;
        Object objAround = c15142.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c15142.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAround);
            int iIntValue = this.executed + 1;
            this.executed = iIntValue;
            ToolContext toolContext = this.ctx;
            if (num != null) {
                iIntValue = num.intValue();
            }
            toolContext.setCurrentStep(iIntValue);
            this.evidenceLog.setStep(this.ctx.getCurrentStep());
            this.ctx.setCallId(toolCall.getId());
            this.ctx.setSub(subActions);
            long pacedWaitMs = this.ctx.getPacedWaitMs();
            int idleScrolls = this.ctx.getIdleScrolls();
            this.ctx.setPacedWaitMs(0L);
            this.ctx.setIdleScrolls(0);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            SurfaceLayer surfaceLayer = this.surfaces;
            JsonObject o = args.getO();
            boolean inlineScreen = getInlineScreen();
            ToolDispatcher$run$result$1 toolDispatcher$run$result$1 = new ToolDispatcher$run$result$1(this, agentTool, args, objectRef2, null);
            agentTool2 = agentTool;
            c15142.L$0 = agentTool2;
            args2 = args;
            c15142.L$1 = args2;
            c15142.L$2 = objectRef2;
            c15142.J$0 = pacedWaitMs;
            c15142.I$0 = idleScrolls;
            c15142.label = 1;
            objectRef = objectRef2;
            i = idleScrolls;
            j = pacedWaitMs;
            objAround = surfaceLayer.around(agentTool, o, inlineScreen, toolDispatcher$run$result$1, c15142);
            if (objAround == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c15142.I$0;
            long j2 = c15142.J$0;
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) c15142.L$2;
            Args args3 = (Args) c15142.L$1;
            AgentTool agentTool3 = (AgentTool) c15142.L$0;
            ResultKt.throwOnFailure(objAround);
            j = j2;
            objectRef = objectRef3;
            args2 = args3;
            i = i3;
            agentTool2 = agentTool3;
        }
        ToolExecution toolExecution = (ToolExecution) objAround;
        long pacedWaitMs2 = this.ctx.getPacedWaitMs();
        this.ctx.setPacedWaitMs(j + pacedWaitMs2);
        int idleScrolls2 = this.ctx.getIdleScrolls();
        this.ctx.setIdleScrolls(i + idleScrolls2);
        boolean zAreEqual = Intrinsics.areEqual(toolExecution.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
        if (agentTool2.getLogged()) {
            this.evidenceLog.logAction(stepLabel(), agentTool2.getName(), agentTool2.logTarget(args2.getO(), toolExecution, this.ctx), agentTool2.logTyped(args2.getO(), toolExecution), toolExecution, agentTool2.getWideTarget());
        }
        List<Observation> listRemember = remember(CollectionsKt.plus((Collection) toolExecution.getObservations(), (Iterable) agentTool2.observations(args2.getO(), toolExecution, this.evidenceLog)), agentTool2.getCapability());
        if (agentTool2.getVerb() == Verb.TypeText && zAreEqual && Intrinsics.areEqual(toolExecution.getContent().get("secret"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))) && (strArgStr = EvidenceLogKt.argStr(args2.getO(), "text")) != null) {
            this.evidenceLog.noteTyped(strArgStr);
        }
        if (idleScrolls2 == 0 && objectRef.element == 0) {
            jsonObject = toolExecution.getRecord();
        } else {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.putAll(toolExecution.getRecord());
            if (idleScrolls2 > 0) {
                mapCreateMapBuilder.put("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(idleScrolls2)));
            }
            String str = (String) objectRef.element;
            if (str != null) {
                mapCreateMapBuilder.put("mcpConnector", JsonElementKt.JsonPrimitive(str));
            }
            jsonObject = new JsonObject(MapsKt.build(mapCreateMapBuilder));
        }
        return ToolExecution.with$default(toolExecution, null, null, null, null, jsonObject, null, null, listRemember, CallJsonKt.placeAfter(agentTool2.getVerb(), toolExecution.getContent()), pacedWaitMs2, null, null, 3183, null);
    }

    private final List<Observation> remember(List<Observation> observations, String capability) {
        ArrayList arrayList = new ArrayList();
        for (Observation observationCopy : observations) {
            EvidenceLog evidenceLog = this.evidenceLog;
            if (observationCopy.getSource() == null) {
                observationCopy = observationCopy.copy((4091 & 1) != 0 ? observationCopy.kind : null, (4091 & 2) != 0 ? observationCopy.text : null, (4091 & 4) != 0 ? observationCopy.source : capability == null ? ObservationKt.CORE_SOURCE : capability, (4091 & 8) != 0 ? observationCopy.place : null, (4091 & 16) != 0 ? observationCopy.title : null, (4091 & 32) != 0 ? observationCopy.media : null, (4091 & 64) != 0 ? observationCopy.trust : null, (4091 & 128) != 0 ? observationCopy.authored : null, (4091 & 256) != 0 ? observationCopy.inputs : null, (4091 & 512) != 0 ? observationCopy.step : 0, (4091 & 1024) != 0 ? observationCopy.atMs : 0L, (4091 & 2048) != 0 ? observationCopy.id : 0);
            }
            Observation observationObserve = evidenceLog.observe(observationCopy);
            if (observationObserve != null) {
                Function1<? super Observation, Unit> function1 = this.observer;
                if (function1 != null) {
                    function1.invoke(observationObserve);
                }
            } else {
                observationObserve = null;
            }
            if (observationObserve != null) {
                arrayList.add(observationObserve);
            }
        }
        return arrayList;
    }

    public final Function1<Observation, Unit> getObserver() {
        return this.observer;
    }

    public final void setObserver(Function1<? super Observation, Unit> function1) {
        this.observer = function1;
    }

    public final void observeMcpCalls(Function1<? super String, ? extends Function0<Unit>> onStarted) {
        Intrinsics.checkNotNullParameter(onStarted, "onStarted");
        this.ctx.setOnMcpCallStarted(onStarted);
    }

    public final int ledgerMark() {
        return this.evidenceLog.getLedger().getSeq();
    }

    public final boolean readSince(int mark) {
        return this.evidenceLog.getLedger().readSince(mark);
    }

    public final AgentTool declared$core(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.registry.declared(name);
    }

    public final Risk declaredRisk(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AgentTool agentToolDeclared = this.registry.declared(name);
        if (agentToolDeclared != null) {
            return agentToolDeclared.getRisk();
        }
        return null;
    }

    public static /* synthetic */ com.wangzan101.mika.core.action.Risk approvalRisk$default(ToolDispatcher toolDispatcher, String str, JsonObject jsonObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        return toolDispatcher.approvalRisk(str, jsonObject);
    }

    public final com.wangzan101.mika.core.action.Risk approvalRisk(String name, JsonObject args) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(args, "args");
        AgentTool agentToolDeclared = this.registry.declared(name);
        if (agentToolDeclared != null) {
            return agentToolDeclared.approvalRisk(args);
        }
        return null;
    }

    public final void noteUserScreen(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (screen.getBlocked() || screen.getLines().isEmpty()) {
            return;
        }
        EvidenceLog evidenceLog = this.evidenceLog;
        ObsKind obsKind = ObsKind.Read;
        String strJoinToString$default = CollectionsKt.joinToString$default(screen.getLines(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.tool.ToolDispatcher$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ToolDispatcher.noteUserScreen$lambda$48((ScreenLine) obj);
            }
        }, 30, null);
        String packageName = screen.getPackageName();
        evidenceLog.observe(new Observation(obsKind, strJoinToString$default, ObservationKt.CORE_SOURCE, packageName != null ? Place.INSTANCE.app(packageName) : null, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4016, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence noteUserScreen$lambda$48(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final void noteUserAnswer(String prompt, String answer) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.evidenceLog.observe(new Observation(ObsKind.UserSaid, "问用户「" + StringsKt.take(prompt, 200) + "」,用户答:" + answer, ObservationKt.CORE_SOURCE, null, null, null, null, null, null, 0, 0L, 0, 4088, null));
        Iterator<T> it = this.capabilities.iterator();
        while (it.hasNext()) {
            ((Capability) it.next()).onUserAnswered(this.ctx);
        }
    }

    public static /* synthetic */ Object evidence$default(ToolDispatcher toolDispatcher, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return toolDispatcher.evidence(z, z2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object evidence(boolean z, boolean z2, Continuation<? super Evidence> continuation) {
        C15121 c15121;
        EvidenceLog evidenceLog;
        Look look;
        Object next;
        List<Observation> listEmptyList;
        boolean z3;
        if (continuation instanceof C15121) {
            c15121 = (C15121) continuation;
            if ((c15121.label & Integer.MIN_VALUE) != 0) {
                c15121.label -= Integer.MIN_VALUE;
            } else {
                c15121 = new C15121(continuation);
            }
        } else {
            c15121 = new C15121(continuation);
        }
        Object obj = c15121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15121.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EvidenceLog evidenceLog2 = this.evidenceLog;
            if (z2) {
                Iterator<T> it = this.capabilities.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((Capability) next).getId(), getSurface()));
                Capability capability = (Capability) next;
                if (capability != null) {
                    ToolContext toolContext = this.ctx;
                    c15121.L$0 = evidenceLog2;
                    c15121.label = 1;
                    Object objFreshLook = capability.freshLook(toolContext, z, c15121);
                    if (objFreshLook == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    evidenceLog = evidenceLog2;
                    obj = objFreshLook;
                }
                if (look != null) {
                    listEmptyList = look.getObservations();
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<Observation> list = listEmptyList;
                byte[] image = look != null ? look.getImage() : null;
                EvidenceLedger evidenceLedgerCopy = evidenceLog.getLedger().copy();
                List list2 = CollectionsKt.toList(evidenceLog.getActionLog());
                if (look == null && look.getProtected()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return new Evidence(list, image, evidenceLedgerCopy, list2, z3, this.ctx.getAppOpened(), CollectionsKt.toList(evidenceLog.getTakeovers()), CollectionsKt.toList(evidenceLog.getUserFacts()), 0L, null, 768, null);
            }
            evidenceLog = evidenceLog2;
            look = null;
            if (look != null) {
                listEmptyList = look.getObservations();
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<Observation> list3 = listEmptyList;
            byte[] image2 = look != null ? look.getImage() : null;
            EvidenceLedger evidenceLedgerCopy2 = evidenceLog.getLedger().copy();
            List list4 = CollectionsKt.toList(evidenceLog.getActionLog());
            if (look == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            return new Evidence(list3, image2, evidenceLedgerCopy2, list4, z3, this.ctx.getAppOpened(), CollectionsKt.toList(evidenceLog.getTakeovers()), CollectionsKt.toList(evidenceLog.getUserFacts()), 0L, null, 768, null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        evidenceLog = (EvidenceLog) c15121.L$0;
        ResultKt.throwOnFailure(obj);
        look = (Look) obj;
        if (look != null) {
            listEmptyList = look.getObservations();
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<Observation> list5 = listEmptyList;
        byte[] image3 = look != null ? look.getImage() : null;
        EvidenceLedger evidenceLedgerCopy3 = evidenceLog.getLedger().copy();
        List list6 = CollectionsKt.toList(evidenceLog.getActionLog());
        if (look == null) {
            z3 = false;
        } else {
            z3 = false;
        }
        return new Evidence(list5, image3, evidenceLedgerCopy3, list6, z3, this.ctx.getAppOpened(), CollectionsKt.toList(evidenceLog.getTakeovers()), CollectionsKt.toList(evidenceLog.getUserFacts()), 0L, null, 768, null);
    }

    public final boolean getCaptureTargets() {
        return this.surfaces.getCaptureTargets();
    }

    public final void setCaptureTargets(boolean z) {
        this.surfaces.setCaptureTargets(z);
    }

    public final JsonObject portRecord(String tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.surfaces.portRecord(this.registry.declared(tool), args);
    }

    public final Object settle(long j, Continuation<? super Unit> continuation) {
        Object obj = this.surfaces.settle(j, continuation);
        return obj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    public final Object visibleText(Continuation<? super List<String>> continuation) {
        return this.surfaces.visibleText(continuation);
    }

    public final Object waitUntil(Until until, Function0<Long> function0, Function0<Boolean> function1, Continuation<? super UntilOutcome> continuation) {
        return this.surfaces.waitUntil(until, function0, function1, continuation);
    }

    public final void outwardStart(String site) {
        Object next;
        Intrinsics.checkNotNullParameter(site, "site");
        Iterator<T> it = this.capabilities.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Capability) next).getId(), getSurface()));
        Capability capability = (Capability) next;
        if (capability != null) {
            capability.onOutwardStart(this.ctx, site);
        }
    }

    public final void outwardEnd(String site, boolean done) {
        Object next;
        Intrinsics.checkNotNullParameter(site, "site");
        Iterator<T> it = this.capabilities.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Capability) next).getId(), getSurface()));
        Capability capability = (Capability) next;
        if (capability != null) {
            capability.onOutwardEnd(this.ctx, site, done);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0084 A[PHI: r3
  0x0084: PHI (r3v9 java.lang.Object) = (r3v6 java.lang.Object), (r3v1 java.lang.Object) binds: [B:26:0x0081, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object beforeWrite$core(String str, boolean z, Continuation<? super Paced> continuation) {
        ToolDispatcher$beforeWrite$1 toolDispatcher$beforeWrite$1;
        String str2 = str;
        boolean z2 = z;
        if (continuation instanceof ToolDispatcher$beforeWrite$1) {
            toolDispatcher$beforeWrite$1 = (ToolDispatcher$beforeWrite$1) continuation;
            if ((toolDispatcher$beforeWrite$1.label & Integer.MIN_VALUE) != 0) {
                toolDispatcher$beforeWrite$1.label -= Integer.MIN_VALUE;
            } else {
                toolDispatcher$beforeWrite$1 = new ToolDispatcher$beforeWrite$1(this, continuation);
            }
        } else {
            toolDispatcher$beforeWrite$1 = new ToolDispatcher$beforeWrite$1(this, continuation);
        }
        Object objAutomatic$default = toolDispatcher$beforeWrite$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = toolDispatcher$beforeWrite$1.label;
        if (i != 0) {
            if (i == 1) {
                boolean z3 = toolDispatcher$beforeWrite$1.Z$0;
                String str3 = (String) toolDispatcher$beforeWrite$1.L$0;
                ResultKt.throwOnFailure(objAutomatic$default);
                z2 = z3;
                str2 = str3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAutomatic$default);
            }
            return objAutomatic$default;
        }
        ResultKt.throwOnFailure(objAutomatic$default);
        ManualControl manualControl = this.manualControl;
        if (manualControl != null) {
            ManualControl.Observer observer = this.manualObserver;
            ToolDispatcher$beforeWrite$2 toolDispatcher$beforeWrite$2 = new ToolDispatcher$beforeWrite$2(this, str2, z2, null);
            toolDispatcher$beforeWrite$1.L$0 = str2;
            toolDispatcher$beforeWrite$1.Z$0 = z2;
            toolDispatcher$beforeWrite$1.label = 1;
            objAutomatic$default = ManualControl.automatic$default(manualControl, false, false, null, observer, toolDispatcher$beforeWrite$2, toolDispatcher$beforeWrite$1, 7, null);
            if (objAutomatic$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        toolDispatcher$beforeWrite$1.L$0 = null;
        toolDispatcher$beforeWrite$1.label = 2;
        objAutomatic$default = beforeWrite$prepare(this, str2, z2, toolDispatcher$beforeWrite$1);
        if (objAutomatic$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objAutomatic$default;
        Paced paced = (Paced) objAutomatic$default;
        if (paced != null) {
            return paced;
        }
        toolDispatcher$beforeWrite$1.L$0 = null;
        toolDispatcher$beforeWrite$1.label = 2;
        objAutomatic$default = beforeWrite$prepare(this, str2, z2, toolDispatcher$beforeWrite$1);
        if (objAutomatic$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objAutomatic$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object beforeWrite$prepare(ToolDispatcher toolDispatcher, String str, boolean z, Continuation<? super Paced> continuation) {
        ToolDispatcher$beforeWrite$prepare$1 toolDispatcher$beforeWrite$prepare$1;
        Object next;
        if (continuation instanceof ToolDispatcher$beforeWrite$prepare$1) {
            toolDispatcher$beforeWrite$prepare$1 = (ToolDispatcher$beforeWrite$prepare$1) continuation;
            if ((toolDispatcher$beforeWrite$prepare$1.label & Integer.MIN_VALUE) != 0) {
                toolDispatcher$beforeWrite$prepare$1.label -= Integer.MIN_VALUE;
            } else {
                toolDispatcher$beforeWrite$prepare$1 = new ToolDispatcher$beforeWrite$prepare$1(continuation);
            }
        } else {
            toolDispatcher$beforeWrite$prepare$1 = new ToolDispatcher$beforeWrite$prepare$1(continuation);
        }
        Object objBeforeWrite = toolDispatcher$beforeWrite$prepare$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = toolDispatcher$beforeWrite$prepare$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBeforeWrite);
            Iterator<T> it = toolDispatcher.capabilities.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Capability) next).getId(), toolDispatcher.getSurface()));
            Capability capability = (Capability) next;
            if (capability != null) {
                ToolContext toolContext = toolDispatcher.ctx;
                Verb verb = toolDispatcher.verb(str);
                toolDispatcher$beforeWrite$prepare$1.label = 1;
                objBeforeWrite = capability.beforeWrite(toolContext, verb, z, toolDispatcher$beforeWrite$prepare$1);
                if (objBeforeWrite == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Paced.INSTANCE.getNONE();
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objBeforeWrite);
        Paced paced = (Paced) objBeforeWrite;
        if (paced != null) {
            return paced;
        }
        return Paced.INSTANCE.getNONE();
    }

    public final void afterWrite$core(String tool, JsonObject result) {
        Object next;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator<T> it = this.capabilities.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Capability) next).getId(), getSurface()));
        Capability capability = (Capability) next;
        if (capability != null) {
            capability.afterWrite(this.ctx, verb(tool), result);
        }
    }

    public final void noteTakeover(String reason, HandBack back) {
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(back, "back");
        int i = WhenMappings.$EnumSwitchMapping$0[back.getOutcome().ordinal()];
        if (i == 1) {
            str = back.getUserFinished() ? "用户说已自己办完(未核实)" : "用户已交回(未核实)";
        } else if (i == 2) {
            str = "接管被跳过";
        } else if (i == 3) {
            str = "接管超时,无人处理";
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "任务被取消";
        }
        this.evidenceLog.noteTakeover(stepLabel() + StringUtils.SPACE + ToolIndex.nameOf$default(this.ctx.getTools(), Verb.HandToUser, null, 2, null) + "(" + reason + ") " + str);
        if (back.getOutcome() == HandBackOutcome.complete) {
            Iterator<T> it = this.capabilities.iterator();
            while (it.hasNext()) {
                ((Capability) it.next()).onUserAnswered(this.ctx);
            }
        }
    }

    private final String stepLabel() {
        if (this.ctx.getCurrentStep() <= 0) {
            return "回放";
        }
        return "第" + this.ctx.getCurrentStep() + "步";
    }

    public final Part.Image modelImage(byte[] img, Integer screenshotId) {
        Intrinsics.checkNotNullParameter(img, "img");
        return ModelImage.INSTANCE.part(img, getImageOps(), screenshotId);
    }

    public final Object imageNow(Continuation<? super Pair<byte[], Integer>> continuation) {
        return this.surfaces.imageNow(continuation);
    }

    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolDispatcher$Glance;", "", "content", "Lkotlinx/serialization/json/JsonObject;", "image", "", "imageId", "", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "<init>", "(Lkotlinx/serialization/json/JsonObject;[BILjava/util/List;)V", "getContent", "()Lkotlinx/serialization/json/JsonObject;", "getImage", "()[B", "getImageId", "()I", "getObservations", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Glance {
        private final JsonObject content;
        private final byte[] image;
        private final int imageId;
        private final List<Observation> observations;

        public Glance(JsonObject content, byte[] bArr, int i, List<Observation> observations) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(observations, "observations");
            this.content = content;
            this.image = bArr;
            this.imageId = i;
            this.observations = observations;
        }

        public /* synthetic */ Glance(JsonObject jsonObject, byte[] bArr, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(jsonObject, bArr, i, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final JsonObject getContent() {
            return this.content;
        }

        public final byte[] getImage() {
            return this.image;
        }

        public final int getImageId() {
            return this.imageId;
        }

        public final List<Observation> getObservations() {
            return this.observations;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object lookNow(Continuation<? super Glance> continuation) {
        C15131 c15131;
        if (continuation instanceof C15131) {
            c15131 = (C15131) continuation;
            if ((c15131.label & Integer.MIN_VALUE) != 0) {
                c15131.label -= Integer.MIN_VALUE;
            } else {
                c15131 = new C15131(continuation);
            }
        } else {
            c15131 = new C15131(continuation);
        }
        Object objViewNow = c15131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15131.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objViewNow);
            SurfaceLayer surfaceLayer = this.surfaces;
            c15131.label = 1;
            objViewNow = surfaceLayer.viewNow(c15131);
            if (objViewNow == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objViewNow);
        }
        Glance glance = (Glance) objViewNow;
        if (glance != null) {
            return new Glance(glance.getContent(), glance.getImage(), glance.getImageId(), remember(glance.getObservations(), getSurface()));
        }
        return null;
    }

    public final boolean linkAllowed(String action, String uri, String pkg) {
        return LinkPolicy.INSTANCE.check(action, uri, pkg) == null && (action != null || CollectionsKt.contains(this.ctx.getAllowedLinks(), TuplesKt.to(uri, pkg)));
    }

    public final void allowLinks(List<Link> links) {
        Intrinsics.checkNotNullParameter(links, "links");
        for (Link link : links) {
            this.ctx.getAllowedLinks().add(TuplesKt.to(link.getUri(), link.getPackageName()));
        }
    }

    public final List<Change> getSavedChanges() {
        return this.ctx.getSavedChanges();
    }

    /* JADX INFO: compiled from: ToolDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolDispatcher$Companion;", "", "<init>", "()V", "MORE_TOOLS", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final boolean keepsRecallImages$core() {
        ArrayDeque<Recall> recalls = this.shots.getRecalls();
        if ((recalls instanceof Collection) && recalls.isEmpty()) {
            return false;
        }
        Iterator<Recall> it = recalls.iterator();
        while (it.hasNext()) {
            if (it.next().getPng() != null) {
                return true;
            }
        }
        return false;
    }

    private final ToolExecution unknown(String name, JsonObject args) {
        String str;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", "unknown_tool");
        JsonElementBuildersKt.put(jsonObjectBuilder, "tool", name);
        List<String> listReplacements = this.legacy.replacements(name, args);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listReplacements) {
            if (this.registry.get((String) obj) != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        String strRetiredAs = this.legacy.retiredAs(name);
        if (strRetiredAs != null) {
            str = Feedback.INSTANCE.format("unknown_tool_retired", TuplesKt.to("name", name), TuplesKt.to("instead", strRetiredAs));
        } else {
            str = !arrayList2.isEmpty() ? Feedback.INSTANCE.format("unknown_tool_renamed", TuplesKt.to("name", name), TuplesKt.to("tools", CollectionsKt.joinToString$default(arrayList2, " or ", null, null, 0, null, null, 62, null))) : Feedback.INSTANCE.format("unknown_tool", TuplesKt.to("name", name), TuplesKt.to("tools", CollectionsKt.joinToString$default(this.registry.listedNames(), null, null, null, 0, null, null, 63, null)));
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", (Boolean) true);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
