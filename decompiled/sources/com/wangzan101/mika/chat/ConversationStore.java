package com.wangzan101.mika.chat;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.NoticeTurn;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.core.learn.memory.NoteKind;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.core.model.usage.ConversationMeter;
import com.wangzan101.mika.core.model.usage.ConversationUsage;
import com.wangzan101.mika.core.model.usage.RequestComposition;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunMetricsStore;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.PersonaStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ConversationStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0017\b\u0007\u0018\u0000 »\u00012\u00020\u0001:\n·\u0001¸\u0001¹\u0001º\u0001»\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\tJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\tJ\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0015\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001eJ$\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\t2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\bH\u0002J\b\u00101\u001a\u0004\u0018\u00010,J\u0010\u00102\u001a\u00020 2\b\u00103\u001a\u0004\u0018\u00010,J\n\u00104\u001a\u0004\u0018\u00010,H\u0002J\u0016\u00105\u001a\b\u0012\u0004\u0012\u000207062\b\b\u0002\u00108\u001a\u000209J6\u0010>\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u000207062\b\b\u0002\u00108\u001a\u000209J\u0014\u0010C\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010A\u001a\u00020@J\u0012\u0010G\u001a\u0004\u0018\u00010\t2\u0006\u0010H\u001a\u00020\u0003H\u0002J\u0010\u0010I\u001a\u0004\u0018\u00010\t2\u0006\u0010J\u001a\u00020\tJ\u0010\u0010P\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u000e\u0010Q\u001a\u00020 2\u0006\u0010J\u001a\u00020\tJ\u0016\u0010R\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020\tJ\u0016\u0010S\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020\tJ\u0018\u0010T\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020\tH\u0002J\u0015\u0010U\u001a\u0004\u0018\u00010\u00062\u0006\u0010J\u001a\u00020\t¢\u0006\u0002\u0010VJ \u0010W\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\u0006\u0010X\u001a\u0002092\b\b\u0002\u0010Y\u001a\u00020\u0006J\u0015\u0010Z\u001a\u0004\u0018\u00010\u00062\u0006\u0010J\u001a\u00020\t¢\u0006\u0002\u0010VJ\u0015\u0010[\u001a\u0004\u0018\u00010\u00062\u0006\u0010J\u001a\u00020\t¢\u0006\u0002\u0010VJ \u0010\\\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\u0006\u0010]\u001a\u0002092\b\b\u0002\u0010Y\u001a\u00020\u0006J\u0017\u0010^\u001a\u0004\u0018\u00010\u00062\u0006\u0010H\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010_J\u0013\u0010`\u001a\b\u0012\u0004\u0012\u00020a06H\u0000¢\u0006\u0002\bbJ;\u0010c\u001a\u0002092\u0006\u0010d\u001a\u00020a2\u0006\u0010e\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00062\u0014\b\u0002\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002090\bH\u0000¢\u0006\u0002\bgJ\u0010\u0010h\u001a\u0004\u0018\u00010i2\u0006\u0010J\u001a\u00020\tJ\u0016\u0010j\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\u0006\u0010k\u001a\u00020iJ\u0010\u0010l\u001a\u0004\u0018\u00010m2\u0006\u0010J\u001a\u00020\tJ\"\u0010n\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\b\u0010o\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010Y\u001a\u00020\u0006J\u0010\u0010p\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\tJ\u0016\u0010r\u001a\u00020 2\u0006\u0010s\u001a\u00020\t2\u0006\u0010t\u001a\u00020\tJ\u0010\u0010u\u001a\u0002092\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0010\u0010v\u001a\u0004\u0018\u00010\t2\u0006\u0010J\u001a\u00020\tJ\u0018\u0010w\u001a\u0002092\u0006\u0010J\u001a\u00020\t2\b\u0010v\u001a\u0004\u0018\u00010\tJ6\u0010x\u001a\u0002092\u0006\u0010y\u001a\u00020\t2\u0006\u0010z\u001a\u00020\t2\u0006\u0010{\u001a\u00020@2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010|J6\u0010}\u001a\u0002092\u0006\u0010y\u001a\u00020\t2\u0006\u0010z\u001a\u00020\t2\u0006\u0010~\u001a\u00020@2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010|J>\u0010\u007f\u001a\u0002092\u0006\u0010y\u001a\u00020\t2\u0006\u0010z\u001a\u00020\t2\u0007\u0010\u0080\u0001\u001a\u00020@2\u0007\u0010\u0081\u0001\u001a\u0002092\b\u0010I\u001a\u0004\u0018\u00010\t2\b\u0010k\u001a\u0004\u0018\u00010|H\u0002J\u0011\u0010\u0082\u0001\u001a\u0004\u0018\u00010|2\u0006\u0010J\u001a\u00020\tJ\u0019\u0010\u0083\u0001\u001a\u00020 2\u0006\u0010J\u001a\u00020\t2\u0006\u0010k\u001a\u00020|H\u0002J\u0016\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u0001062\u0006\u0010J\u001a\u00020\tJ\u0011\u0010\u0086\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0016\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u0001062\u0006\u0010J\u001a\u00020\tJ\u0019\u0010\u008a\u0001\u001a\u00020 2\u0006\u0010J\u001a\u00020\t2\b\u0010\u008b\u0001\u001a\u00030\u0089\u0001J\u001c\u0010\u008c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u0001060\u00172\u0006\u0010J\u001a\u00020\tJ\u000f\u0010\u008d\u0001\u001a\u0002092\u0006\u0010J\u001a\u00020\tJ*\u0010\u008e\u0001\u001a\u001d\u0012\u0019\u0012\u0017\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0090\u0001060\u008f\u0001062\u0006\u0010J\u001a\u00020\tJ\u0010\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0000¢\u0006\u0003\b\u0093\u0001J.\u0010\u0094\u0001\u001a\u001f\u0012\u0019\u0012\u0017\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0090\u0001060\u008f\u0001\u0018\u0001062\u0006\u0010H\u001a\u00020\u0003H\u0002J\u0016\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0090\u00012\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\u0016\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0002J\u0016\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009d\u00012\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0002J+\u0010\u009e\u0001\u001a\u00020 2\u0006\u0010J\u001a\u00020\t2\b\u0010\u0080\u0001\u001a\u00030\u0085\u00012\u0010\b\u0002\u0010\u009f\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u000106J/\u0010 \u0001\u001a\u00020 2\u0006\u0010J\u001a\u00020\t2\u0007\u0010¡\u0001\u001a\u00020\t2\u0015\u0010¢\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u0085\u00010\bJ\u0019\u0010£\u0001\u001a\u00020 2\u0010\u0010¤\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010¥\u0001J5\u0010¦\u0001\u001a\u00020 2\u0006\u0010J\u001a\u00020\t2\"\u0010§\u0001\u001a\u001d\u0012\u0019\u0012\u0017\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0090\u0001060\u008f\u000106H\u0002J#\u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u0001062\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u0007\u0010©\u0001\u001a\u00020\tH\u0002J\u001e\u0010ª\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u009a\u0001\u001a\u00030\u009b\u00012\u0007\u0010©\u0001\u001a\u00020\tH\u0002J\u0011\u0010«\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010¬\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010\u00ad\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010®\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010¯\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010°\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010±\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010²\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010³\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010´\u0001\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002J\t\u0010µ\u0001\u001a\u00020\u0003H\u0002J\u0011\u0010¶\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0%¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0016\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010:\u001a\u00020;¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001a\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020F0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020\t0LX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060EX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020O0EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020\t0LX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¼\u0001"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationStore;", "", "dir", "Ljava/io/File;", "clock", "Lkotlin/Function0;", "", "readConversation", "Lkotlin/Function1;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "newConversation", "usageRevision", "Lkotlinx/coroutines/flow/MutableStateFlow;", "metrics", "Lcom/wangzan101/mika/core/run/record/RunMetricsStore;", "usageJson", "Lkotlinx/serialization/json/Json;", "observeUsage", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/core/model/usage/ConversationUsage;", "id", "meter", "Lcom/wangzan101/mika/core/model/usage/ConversationMeter;", "usageFile", "usageSnapshot", "usageSnapshot$app_release", "updateUsage", "", "change", "_changes", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "changes", "Lkotlinx/coroutines/flow/SharedFlow;", "getChanges", "()Lkotlinx/coroutines/flow/SharedFlow;", "_deletions", "deletions", "getDeletions", "_current", "Lcom/wangzan101/mika/chat/CurrentChat;", "current", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrent", "()Lkotlinx/coroutines/flow/StateFlow;", "currentChat", "setCurrent", "chat", "readCurrent", "list", "", "Lcom/wangzan101/mika/chat/ConversationSummary;", "includeArchived", "", "search", "Lcom/wangzan101/mika/chat/ConversationSearch;", "getSearch", "()Lcom/wangzan101/mika/chat/ConversationSearch;", "listPage", "offset", "", "limit", "pending", "listForConsole", "firstMessages", "", "Lcom/wangzan101/mika/chat/ConversationStore$FirstMessage;", "firstMessage", "f", TerminalActivity.EXTRA_TITLE, TerminalActivity.EXTRA_CONVERSATION, "deleted", "", "archiveVersions", "messageTimes", "Lcom/wangzan101/mika/chat/ConversationStore$MessageTime;", "bumpArchiveVersion", "delete", "setTitle", "rename", "writeTitle", "pinnedAt", "(Ljava/lang/String;)Ljava/lang/Long;", "setPinned", "pinned", MainScreenWatch.KEY_AT, "archivedAt", HelperHandoff.KEY_RESTORED_AT, "setArchived", "archived", "lastMessageAt", "(Ljava/io/File;)Ljava/lang/Long;", "autoArchiveCandidates", "Lcom/wangzan101/mika/chat/ConversationStore$ArchiveCandidate;", "autoArchiveCandidates$app_release", "archiveIfStillEligible", "candidate", "cutoff", "isRunning", "archiveIfStillEligible$app_release", "pageOrigin", "Lcom/wangzan101/mika/chat/PageOrigin;", "setPageOrigin", "origin", "persona", "Lcom/wangzan101/mika/chat/PersonaBinding;", "setPersona", "personaId", "deskParent", "liveDeskParents", "setDeskParent", "child", "parent", "hiddenDeskChild", "projectId", "setProject", "branch", "sourceId", "targetId", "throughTurn", "Lcom/wangzan101/mika/chat/BranchOrigin;", "branchBefore", "beforeTurn", "copyBranch", "turn", "includeTurn", "branchOrigin", "writeBranchOrigin", "turns", "Lcom/wangzan101/mika/core/agent/Turn;", "callsFile", "callsJson", "calls", "Lcom/wangzan101/mika/chat/ConversationCall;", "recordCall", NotificationCompat.CATEGORY_CALL, "observeCalls", "exists", "records", "Lkotlin/Pair;", "Lcom/wangzan101/mika/chat/SharedFile;", "allRecords", "Lcom/wangzan101/mika/chat/ConversationStore$RecordsSnapshot;", "allRecords$app_release", "read", "fileOf", "e", "Lkotlinx/serialization/json/JsonElement;", "audioOf", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "o", "Lkotlinx/serialization/json/JsonObject;", "photoOf", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "append", "files", "updateTurn", "runId", "transform", "stripMemory", "ids", "", "write", McpCategory.ALL, "objects", "k", "str", "file", "titleFile", "pinFile", "pageFile", "branchFile", "archiveFile", "restoreFile", "personaFile", "projectFile", "deskParentFile", "currentFile", "safe", "FirstMessage", "MessageTime", "ArchiveCandidate", "RecordsSnapshot", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConversationStore {
    private static final String CURRENT_FRESH = "fresh";
    private static final int MAX_PERSONA_HISTORY = 50;
    private final MutableSharedFlow<String> _changes;
    private final MutableStateFlow<CurrentChat> _current;
    private final MutableSharedFlow<String> _deletions;
    private final Map<String, Long> archiveVersions;
    private final Json callsJson;
    private final SharedFlow<String> changes;
    private final Function0<Long> clock;
    private final StateFlow<CurrentChat> current;
    private final Set<String> deleted;
    private final SharedFlow<String> deletions;
    private final File dir;
    private final Map<String, FirstMessage> firstMessages;
    private final Set<String> liveDeskParents;
    private final Map<String, MessageTime> messageTimes;
    private final RunMetricsStore metrics;
    private final Function1<File, String> readConversation;
    private final ConversationSearch search;
    private final Json usageJson;
    private final MutableStateFlow<Long> usageRevision;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean archiveIfStillEligible$lambda$45(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationStore(File dir, Function0<Long> clock, Function1<? super File, String> readConversation) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(readConversation, "readConversation");
        this.dir = dir;
        this.clock = clock;
        this.readConversation = readConversation;
        this.usageRevision = StateFlowKt.MutableStateFlow(0L);
        this.metrics = new RunMetricsStore(new File(dir.getParentFile(), RunMetricsStore.FILE_NAME), 0, 2, null);
        this.usageJson = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationStore.usageJson$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        MutableSharedFlow<String> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, null);
        this._changes = mutableSharedFlowMutableSharedFlow$default;
        this.changes = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<String> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 16, BufferOverflow.DROP_OLDEST, 1, null);
        this._deletions = mutableSharedFlowMutableSharedFlow$default2;
        this.deletions = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
        MutableStateFlow<CurrentChat> MutableStateFlow = StateFlowKt.MutableStateFlow(readCurrent());
        this._current = MutableStateFlow;
        this.current = FlowKt.asStateFlow(MutableStateFlow);
        this.search = new ConversationSearch(new ConversationStore$search$1(this), new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationStore.search$lambda$14(this.f$0, (File) obj);
            }
        });
        this.firstMessages = new LinkedHashMap();
        this.deleted = new LinkedHashSet();
        this.archiveVersions = new LinkedHashMap();
        this.messageTimes = new LinkedHashMap();
        this.liveDeskParents = new LinkedHashSet();
        this.callsJson = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationStore.callsJson$lambda$91((JsonBuilder) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ ConversationStore(File file, AnonymousClass1 anonymousClass1, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationStore._init_$lambda$0((File) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FilesKt.readText$default(it, null, 1, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConversationStore(Context context) {
        this(new File(context.getFilesDir(), "conversations"), null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String newConversation() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit usageJson$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final Flow<ConversationUsage> observeUsage(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        final MutableStateFlow<Long> mutableStateFlow = this.usageRevision;
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(new Flow<ConversationUsage>() { // from class: com.wangzan101.mika.chat.ConversationStore$observeUsage$$inlined$map$1

            /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$observeUsage$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $id$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ ConversationStore this$0;

                /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$observeUsage$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationStore$observeUsage$$inlined$map$1$2", f = "ConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, ConversationStore conversationStore, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = conversationStore;
                    this.$id$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ((Number) obj).longValue();
                        ConversationUsage conversationUsageUsageSnapshot$app_release = this.this$0.usageSnapshot$app_release(this.$id$inlined);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(conversationUsageUsageSnapshot$app_release, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ConversationUsage> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector, this, id), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }), Dispatchers.getIO());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit meter$lambda$3(ConversationStore conversationStore, String str, Function1 change) {
        Intrinsics.checkNotNullParameter(change, "change");
        conversationStore.updateUsage(str, change);
        return Unit.INSTANCE;
    }

    public final ConversationMeter meter(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new ConversationMeter(new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationStore.meter$lambda$3(this.f$0, id, (Function1) obj);
            }
        });
    }

    private final File usageFile(String id) {
        return new File(this.dir, file(id).getName() + ".usage");
    }

    public final synchronized ConversationUsage usageSnapshot$app_release(String id) {
        int parentTurn;
        Intrinsics.checkNotNullParameter(id, "id");
        File fileUsageFile = usageFile(id);
        if (fileUsageFile.isFile()) {
            return (ConversationUsage) this.usageJson.decodeFromString(ConversationUsage.INSTANCE.serializer(), FilesKt.readText$default(fileUsageFile, null, 1, null));
        }
        BranchOrigin branchOrigin = branchOrigin(id);
        if (branchOrigin != null) {
            parentTurn = branchOrigin.getParentTurn() + (branchOrigin.getAfterTurn() ? 1 : 0);
        } else {
            parentTurn = 0;
        }
        List listDrop = CollectionsKt.drop(turns(id), parentTurn);
        NoticeTurn noticeTurn = NoticeTurn.INSTANCE;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listDrop) {
            if (!noticeTurn.isNotice((Turn) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return new ConversationUsage(0L, 0L, 0L, 0L, false, (RequestComposition) null, 63, (DefaultConstructorMarker) null);
        }
        RunMetricsStore runMetricsStore = this.metrics;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String runId = ((Turn) it.next()).getRunId();
            if (runId != null) {
                arrayList3.add(runId);
            }
        }
        Collection<RunMetrics> collectionValues = runMetricsStore.byIds(CollectionsKt.toSet(arrayList3)).values();
        long jLongValue = 0;
        for (RunMetrics runMetrics : collectionValues) {
            Long allInputTokens = runMetrics.getAllInputTokens();
            jLongValue += allInputTokens != null ? allInputTokens.longValue() : runMetrics.getInputTokens();
        }
        long jLongValue2 = 0;
        for (RunMetrics runMetrics2 : collectionValues) {
            Long allOutputTokens = runMetrics2.getAllOutputTokens();
            jLongValue2 += allOutputTokens != null ? allOutputTokens.longValue() : runMetrics2.getOutputTokens();
        }
        return new ConversationUsage(jLongValue, jLongValue2, 0L, 0L, true, (RequestComposition) null, 44, (DefaultConstructorMarker) null);
    }

    private final synchronized void updateUsage(String id, Function1<? super ConversationUsage, ConversationUsage> change) {
        if (this.deleted.contains(safe(id))) {
            return;
        }
        ConversationUsage conversationUsageUsageSnapshot$app_release = usageSnapshot$app_release(id);
        ConversationUsage conversationUsageInvoke = change.invoke(conversationUsageUsageSnapshot$app_release);
        if (Intrinsics.areEqual(conversationUsageUsageSnapshot$app_release, conversationUsageInvoke)) {
            return;
        }
        this.dir.mkdirs();
        File fileUsageFile = usageFile(id);
        File file = new File(this.dir, fileUsageFile.getName() + ".tmp");
        FilesKt.writeText$default(file, this.usageJson.encodeToString(ConversationUsage.INSTANCE.serializer(), conversationUsageInvoke), null, 2, null);
        Files.move(file.toPath(), fileUsageFile.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        MutableStateFlow<Long> mutableStateFlow = this.usageRevision;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
    }

    public final SharedFlow<String> getChanges() {
        return this.changes;
    }

    public final SharedFlow<String> getDeletions() {
        return this.deletions;
    }

    public final StateFlow<CurrentChat> getCurrent() {
        return this.current;
    }

    public final CurrentChat currentChat() {
        return this._current.getValue();
    }

    public final synchronized void setCurrent(CurrentChat chat) {
        Object objValueOf;
        if (chat instanceof CurrentChat.Open) {
            chat = this.deleted.contains(safe(((CurrentChat.Open) chat).getId())) ? null : (CurrentChat.Open) chat;
        }
        if (Intrinsics.areEqual(chat, this._current.getValue())) {
            return;
        }
        this.dir.mkdirs();
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            if (chat == null) {
                objValueOf = Boolean.valueOf(currentFile().delete());
            } else if (Intrinsics.areEqual(chat, CurrentChat.Fresh.INSTANCE)) {
                FilesKt.writeText$default(currentFile(), CURRENT_FRESH, null, 2, null);
                objValueOf = Unit.INSTANCE;
            } else {
                if (!(chat instanceof CurrentChat.Open)) {
                    throw new NoWhenBranchMatchedException();
                }
                FilesKt.writeText$default(currentFile(), safe(((CurrentChat.Open) chat).getId()), null, 2, null);
                objValueOf = Unit.INSTANCE;
            }
            Result.m9749constructorimpl(objValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        this._current.setValue(chat);
    }

    private final CurrentChat readCurrent() throws IOException {
        Object objM9749constructorimpl;
        File fileCurrentFile = currentFile();
        if (!fileCurrentFile.isFile()) {
            fileCurrentFile = null;
        }
        if (fileCurrentFile == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(StringsKt.trim((CharSequence) FilesKt.readText$default(fileCurrentFile, null, 1, null)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            return null;
        }
        if (Intrinsics.areEqual(str, CURRENT_FRESH)) {
            return CurrentChat.Fresh.INSTANCE;
        }
        String strSafe = safe(str);
        if (strSafe.length() <= 0) {
            strSafe = null;
        }
        return strSafe != null ? new CurrentChat.Open(strSafe) : null;
    }

    public static /* synthetic */ List list$default(ConversationStore conversationStore, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return conversationStore.list(z);
    }

    public final List<ConversationSummary> list(boolean includeArchived) {
        return listPage$default(this, 0, Integer.MAX_VALUE, null, includeArchived, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List search$lambda$14(ConversationStore conversationStore, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Pair<Turn, List<SharedFile>>> list = conversationStore.read(it);
        if (list == null) {
            return null;
        }
        List<Pair<Turn, List<SharedFile>>> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add((Turn) ((Pair) it2.next()).getFirst());
        }
        return arrayList;
    }

    public final ConversationSearch getSearch() {
        return this.search;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List listPage$default(ConversationStore conversationStore, int i, int i2, List list, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        return conversationStore.listPage(i, i2, list, z);
    }

    public final synchronized List<ConversationSummary> listPage(int offset, int limit, List<ConversationSummary> pending, final boolean includeArchived) {
        Sequence sequenceFilterNot;
        ArrayList arrayList;
        final Comparator comparator;
        Intrinsics.checkNotNullParameter(pending, "pending");
        sequenceFilterNot = SequencesKt.filterNot(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(pending), new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConversationStore.listPage$lambda$15(this.f$0, (ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConversationStore.listPage$lambda$16(includeArchived, this, (ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConversationStore.listPage$lambda$17(this.f$0, (ConversationSummary) obj));
            }
        });
        File[] fileArrListFiles = this.dir.listFiles(new FileFilter() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda14
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return ConversationStore.listPage$lambda$18(file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(TuplesKt.to(file, Long.valueOf(file.lastModified())));
        }
        comparator = new Comparator() { // from class: com.wangzan101.mika.chat.ConversationStore$listPage$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) ((Pair) t2).getSecond(), (Comparable) ((Pair) t).getSecond());
            }
        };
        return SequencesKt.toList(SequencesKt.take(SequencesKt.drop(SequencesKt.plus(sequenceFilterNot, SequencesKt.mapNotNull(CollectionsKt.asSequence(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.chat.ConversationStore$listPage$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((File) ((Pair) t).getFirst()).getName(), ((File) ((Pair) t2).getFirst()).getName());
            }
        })), new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationStore.listPage$lambda$22(this.f$0, includeArchived, (Pair) obj);
            }
        })), offset), limit));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listPage$lambda$15(ConversationStore conversationStore, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return conversationStore.firstMessage(conversationStore.file(it.getId())) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listPage$lambda$16(boolean z, ConversationStore conversationStore, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return z || conversationStore.archivedAt(it.getId()) == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listPage$lambda$17(ConversationStore conversationStore, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return conversationStore.hiddenDeskChild(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listPage$lambda$18(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".json", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationSummary listPage$lambda$22(ConversationStore conversationStore, boolean z, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        File file = (File) pair.component1();
        long jLongValue = ((Number) pair.component2()).longValue();
        Intrinsics.checkNotNull(file);
        String strFirstMessage = conversationStore.firstMessage(file);
        if (strFirstMessage == null) {
            return null;
        }
        String nameWithoutExtension = FilesKt.getNameWithoutExtension(file);
        if (conversationStore.hiddenDeskChild(nameWithoutExtension)) {
            return null;
        }
        Long lArchivedAt = conversationStore.archivedAt(nameWithoutExtension);
        if (!z && lArchivedAt != null) {
            return null;
        }
        String strTitle = conversationStore.title(nameWithoutExtension);
        return new ConversationSummary(nameWithoutExtension, strTitle == null ? strFirstMessage : strTitle, jLongValue, conversationStore.pinnedAt(nameWithoutExtension), conversationStore.pageOrigin(nameWithoutExtension), conversationStore.branchOrigin(nameWithoutExtension), lArchivedAt, conversationStore.restoredAt(nameWithoutExtension), conversationStore.projectId(nameWithoutExtension), 0, 512, null);
    }

    public final synchronized List<ConversationSummary> listForConsole(int limit) {
        ArrayList arrayList;
        List<ConversationSummary> listListPage$default = listPage$default(this, 0, limit, null, false, 12, null);
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListPage$default, 10));
        for (ConversationSummary conversationSummary : listListPage$default) {
            List<Pair<Turn, List<SharedFile>>> list = read(file(conversationSummary.getId()));
            arrayList.add(conversationSummary.copy((511 & 1) != 0 ? conversationSummary.id : null, (511 & 2) != 0 ? conversationSummary.title : null, (511 & 4) != 0 ? conversationSummary.updatedAt : 0L, (511 & 8) != 0 ? conversationSummary.pinnedAt : null, (511 & 16) != 0 ? conversationSummary.page : null, (511 & 32) != 0 ? conversationSummary.branchOf : null, (511 & 64) != 0 ? conversationSummary.archivedAt : null, (511 & 128) != 0 ? conversationSummary.restoredAt : null, (511 & 256) != 0 ? conversationSummary.projectId : null, (511 & 512) != 0 ? conversationSummary.turnCount : list != null ? list.size() : 0));
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: ConversationStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationStore$FirstMessage;", "", "modified", "", "size", "text", "", "<init>", "(JJLjava/lang/String;)V", "getModified", "()J", "getSize", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class FirstMessage {
        private final long modified;
        private final long size;
        private final String text;

        public static /* synthetic */ FirstMessage copy$default(FirstMessage firstMessage, long j, long j2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = firstMessage.modified;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = firstMessage.size;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                str = firstMessage.text;
            }
            return firstMessage.copy(j3, j4, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getModified() {
            return this.modified;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final FirstMessage copy(long modified, long size, String text) {
            return new FirstMessage(modified, size, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirstMessage)) {
                return false;
            }
            FirstMessage firstMessage = (FirstMessage) other;
            return this.modified == firstMessage.modified && this.size == firstMessage.size && Intrinsics.areEqual(this.text, firstMessage.text);
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.modified) * 31) + Long.hashCode(this.size)) * 31;
            String str = this.text;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "FirstMessage(modified=" + this.modified + ", size=" + this.size + ", text=" + this.text + ")";
        }

        public FirstMessage(long j, long j2, String str) {
            this.modified = j;
            this.size = j2;
            this.text = str;
        }

        public final long getModified() {
            return this.modified;
        }

        public final long getSize() {
            return this.size;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final String firstMessage(File f) {
        Pair pair;
        Turn turn;
        String userText = null;
        if (!f.isFile()) {
            return null;
        }
        long jLastModified = f.lastModified();
        long length = f.length();
        FirstMessage firstMessage = this.firstMessages.get(f.getName());
        if (firstMessage != null && firstMessage.getModified() == jLastModified && firstMessage.getSize() == length) {
            return firstMessage.getText();
        }
        List<Pair<Turn, List<SharedFile>>> list = read(f);
        if (list != null && (pair = (Pair) CollectionsKt.firstOrNull((List) list)) != null && (turn = (Turn) pair.getFirst()) != null) {
            userText = turn.getUserText();
        }
        this.firstMessages.put(f.getName(), new FirstMessage(jLastModified, length, userText));
        return userText;
    }

    public final synchronized String title(String conversationId) {
        String str;
        Object objM9749constructorimpl;
        String text$default;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        str = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File fileTitleFile = titleFile(conversationId);
            if (!fileTitleFile.isFile()) {
                fileTitleFile = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl((fileTitleFile == null || (text$default = FilesKt.readText$default(fileTitleFile, null, 1, null)) == null) ? null : StringsKt.trim((CharSequence) text$default).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str2 = (String) objM9749constructorimpl;
        if (str2 != null && str2.length() > 0) {
            str = str2;
        }
        return str;
    }

    /* JADX INFO: compiled from: ConversationStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationStore$MessageTime;", "", "modified", "", "size", "time", "<init>", "(JJLjava/lang/Long;)V", "getModified", "()J", "getSize", "getTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(JJLjava/lang/Long;)Lcom/wangzan101/mika/chat/ConversationStore$MessageTime;", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class MessageTime {
        private final long modified;
        private final long size;
        private final Long time;

        public static /* synthetic */ MessageTime copy$default(MessageTime messageTime, long j, long j2, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                j = messageTime.modified;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = messageTime.size;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                l = messageTime.time;
            }
            return messageTime.copy(j3, j4, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getModified() {
            return this.modified;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getTime() {
            return this.time;
        }

        public final MessageTime copy(long modified, long size, Long time) {
            return new MessageTime(modified, size, time);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageTime)) {
                return false;
            }
            MessageTime messageTime = (MessageTime) other;
            return this.modified == messageTime.modified && this.size == messageTime.size && Intrinsics.areEqual(this.time, messageTime.time);
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.modified) * 31) + Long.hashCode(this.size)) * 31;
            Long l = this.time;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            return "MessageTime(modified=" + this.modified + ", size=" + this.size + ", time=" + this.time + ")";
        }

        public MessageTime(long j, long j2, Long l) {
            this.modified = j;
            this.size = j2;
            this.time = l;
        }

        public final long getModified() {
            return this.modified;
        }

        public final long getSize() {
            return this.size;
        }

        public final Long getTime() {
            return this.time;
        }
    }

    private final void bumpArchiveVersion(String id) throws IOException {
        String strSafe = safe(id);
        Map<String, Long> map = this.archiveVersions;
        Long l = map.get(strSafe);
        map.put(strSafe, Long.valueOf((l != null ? l.longValue() : 0L) + 1));
    }

    public final synchronized void delete(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        bumpArchiveVersion(conversationId);
        final String name = file(conversationId).getName();
        final Set of = SetsKt.setOf((Object[]) new String[]{titleFile(conversationId).getName(), pinFile(conversationId).getName(), pageFile(conversationId).getName(), branchFile(conversationId).getName(), archiveFile(conversationId).getName(), restoreFile(conversationId).getName(), personaFile(conversationId).getName(), personaFile(conversationId).getName() + ".tmp", projectFile(conversationId).getName(), projectFile(conversationId).getName() + ".tmp", deskParentFile(conversationId).getName()});
        File[] fileArrListFiles = this.dir.listFiles(new FileFilter() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda10
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return ConversationStore.delete$lambda$28(name, of, file);
            }
        });
        if (fileArrListFiles == null) {
            if (!Files.notExists(this.dir.toPath(), new LinkOption[0])) {
                throw new IOException("Cannot list conversation files");
            }
            fileArrListFiles = new File[0];
        }
        for (File file : ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.chat.ConversationStore$delete$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(Intrinsics.areEqual(((File) t).getName(), name)), Boolean.valueOf(Intrinsics.areEqual(((File) t2).getName(), name)));
            }
        })) {
            Path path = file.toPath();
            if (Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
                throw new IOException("Unexpected conversation directory: " + file.getName());
            }
            Files.deleteIfExists(path);
        }
        MutableStateFlow<Long> mutableStateFlow = this.usageRevision;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        this.deleted.add(safe(conversationId));
        this.firstMessages.remove(name);
        this.messageTimes.remove(name);
        if (Intrinsics.areEqual(this._current.getValue(), new CurrentChat.Open(safe(conversationId)))) {
            setCurrent(null);
        }
        this._changes.tryEmit(conversationId);
        this._deletions.tryEmit(conversationId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean delete$lambda$28(String str, Set set, File file) {
        if (!Intrinsics.areEqual(file.getName(), str)) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!StringsKt.startsWith$default(name, str + ".", false, 2, (Object) null) && !set.contains(file.getName())) {
                return false;
            }
        }
        return true;
    }

    public final synchronized boolean setTitle(String conversationId, String title) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        if (title(conversationId) != null) {
            return false;
        }
        return writeTitle(conversationId, title);
    }

    public final synchronized boolean rename(String conversationId, String title) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(title, "title");
        return writeTitle(conversationId, title);
    }

    private final boolean writeTitle(String conversationId, String title) {
        Object objM9749constructorimpl;
        String string = StringsKt.trim((CharSequence) title).toString();
        if (string.length() == 0 || this.deleted.contains(safe(conversationId))) {
            return false;
        }
        this.dir.mkdirs();
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            FilesKt.writeText$default(titleFile(conversationId), string, null, 2, null);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        boolean zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
        if (zM9756isSuccessimpl) {
            this._changes.tryEmit(conversationId);
        }
        return zM9756isSuccessimpl;
    }

    public final synchronized Long pinnedAt(String conversationId) {
        Object obj;
        Object objM9749constructorimpl;
        String text$default;
        String string;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File filePinFile = pinFile(conversationId);
            if (!filePinFile.isFile()) {
                filePinFile = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl((filePinFile == null || (text$default = FilesKt.readText$default(filePinFile, null, 1, null)) == null || (string = StringsKt.trim((CharSequence) text$default).toString()) == null) ? null : StringsKt.toLongOrNull(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (Long) obj;
    }

    public static /* synthetic */ boolean setPinned$default(ConversationStore conversationStore, String str, boolean z, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return conversationStore.setPinned(str, z, j);
    }

    public final synchronized boolean setPinned(String conversationId, boolean pinned, long at) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        boolean zM9756isSuccessimpl = false;
        if (this.deleted.contains(safe(conversationId))) {
            return false;
        }
        bumpArchiveVersion(conversationId);
        File filePinFile = pinFile(conversationId);
        if (pinned) {
            this.dir.mkdirs();
            try {
                Result.Companion companion = Result.INSTANCE;
                ConversationStore conversationStore = this;
                FilesKt.writeText$default(filePinFile, String.valueOf(at), null, 2, null);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
        } else if (!filePinFile.exists() || filePinFile.delete()) {
            zM9756isSuccessimpl = true;
        }
        if (zM9756isSuccessimpl) {
            this._changes.tryEmit(conversationId);
        }
        return zM9756isSuccessimpl;
    }

    public final synchronized Long archivedAt(String conversationId) {
        Object obj;
        Object objM9749constructorimpl;
        String text$default;
        String string;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File fileArchiveFile = archiveFile(conversationId);
            if (!fileArchiveFile.isFile()) {
                fileArchiveFile = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl((fileArchiveFile == null || (text$default = FilesKt.readText$default(fileArchiveFile, null, 1, null)) == null || (string = StringsKt.trim((CharSequence) text$default).toString()) == null) ? null : StringsKt.toLongOrNull(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (Long) obj;
    }

    public final synchronized Long restoredAt(String conversationId) {
        Object obj;
        Object objM9749constructorimpl;
        String text$default;
        String string;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File fileRestoreFile = restoreFile(conversationId);
            if (!fileRestoreFile.isFile()) {
                fileRestoreFile = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl((fileRestoreFile == null || (text$default = FilesKt.readText$default(fileRestoreFile, null, 1, null)) == null || (string = StringsKt.trim((CharSequence) text$default).toString()) == null) ? null : StringsKt.toLongOrNull(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (Long) obj;
    }

    public static /* synthetic */ boolean setArchived$default(ConversationStore conversationStore, String str, boolean z, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return conversationStore.setArchived(str, z, j);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082 A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:8:0x0015, B:10:0x0020, B:15:0x0043, B:30:0x0082, B:14:0x0039, B:16:0x0048, B:18:0x004e, B:22:0x0057, B:27:0x0076, B:24:0x005f, B:11:0x0025), top: B:40:0x0001, inners: #0, #1 }] */
    public final synchronized boolean setArchived(String conversationId, boolean archived, long at) {
        boolean zM9756isSuccessimpl;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (this.deleted.contains(safe(conversationId))) {
            return false;
        }
        bumpArchiveVersion(conversationId);
        File fileArchiveFile = archiveFile(conversationId);
        if (archived) {
            this.dir.mkdirs();
            try {
                Result.Companion companion = Result.INSTANCE;
                ConversationStore conversationStore = this;
                FilesKt.writeText$default(fileArchiveFile, String.valueOf(at), null, 2, null);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
            if (zM9756isSuccessimpl) {
                this._changes.tryEmit(conversationId);
            }
            return zM9756isSuccessimpl;
        }
        boolean z = !fileArchiveFile.exists() || fileArchiveFile.delete();
        if (z && this.dir.isDirectory()) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ConversationStore conversationStore2 = this;
                FilesKt.writeText$default(restoreFile(conversationId), String.valueOf(at), null, 2, null);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
        zM9756isSuccessimpl = z;
        if (zM9756isSuccessimpl) {
            this._changes.tryEmit(conversationId);
        }
        return zM9756isSuccessimpl;
        throw th;
    }

    private final Long lastMessageAt(File f) {
        List<Pair<Turn, List<SharedFile>>> list = read(f);
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Long atMs = ((Turn) ((Pair) it.next()).getFirst()).getAtMs();
                Long lValueOf = Long.valueOf(atMs != null ? atMs.longValue() : f.lastModified());
                while (it.hasNext()) {
                    Long atMs2 = ((Turn) ((Pair) it.next()).getFirst()).getAtMs();
                    Long lValueOf2 = Long.valueOf(atMs2 != null ? atMs2.longValue() : f.lastModified());
                    if (lValueOf.compareTo(lValueOf2) < 0) {
                        lValueOf = lValueOf2;
                    }
                }
                return lValueOf;
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: ConversationStore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationStore$ArchiveCandidate;", "", "id", "", "version", "", "<init>", "(Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getVersion", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ArchiveCandidate {
        public static final int $stable = 0;
        private final String id;
        private final long version;

        public static /* synthetic */ ArchiveCandidate copy$default(ArchiveCandidate archiveCandidate, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = archiveCandidate.id;
            }
            if ((i & 2) != 0) {
                j = archiveCandidate.version;
            }
            return archiveCandidate.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getVersion() {
            return this.version;
        }

        public final ArchiveCandidate copy(String id, long version) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new ArchiveCandidate(id, version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ArchiveCandidate)) {
                return false;
            }
            ArchiveCandidate archiveCandidate = (ArchiveCandidate) other;
            return Intrinsics.areEqual(this.id, archiveCandidate.id) && this.version == archiveCandidate.version;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + Long.hashCode(this.version);
        }

        public String toString() {
            return "ArchiveCandidate(id=" + this.id + ", version=" + this.version + ")";
        }

        public ArchiveCandidate(String id, long j) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.version = j;
        }

        public final String getId() {
            return this.id;
        }

        public final long getVersion() {
            return this.version;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean autoArchiveCandidates$lambda$43(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".json", false, 2, (Object) null);
    }

    public final synchronized List<ArchiveCandidate> autoArchiveCandidates$app_release() {
        ArrayList arrayList;
        File[] fileArrListFiles = this.dir.listFiles(new FileFilter() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda4
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return ConversationStore.autoArchiveCandidates$lambda$43(file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNull(file);
            String nameWithoutExtension = FilesKt.getNameWithoutExtension(file);
            Long l = this.archiveVersions.get(nameWithoutExtension);
            arrayList.add(new ArchiveCandidate(nameWithoutExtension, l != null ? l.longValue() : 0L));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean archiveIfStillEligible$app_release$default(ConversationStore conversationStore, ArchiveCandidate archiveCandidate, long j, long j2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(ConversationStore.archiveIfStillEligible$lambda$45((String) obj2));
                }
            };
        }
        return conversationStore.archiveIfStillEligible$app_release(archiveCandidate, j, j2, function1);
    }

    public final boolean archiveIfStillEligible$app_release(ArchiveCandidate candidate, long cutoff, long at, Function1<? super String, Boolean> isRunning) throws IOException {
        Object objM9749constructorimpl;
        Long time;
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(isRunning, "isRunning");
        String id = candidate.getId();
        File file = file(id);
        synchronized (this) {
            if (archiveIfStillEligible$eligible(isRunning, id, this, candidate, cutoff) && file.isFile()) {
                long jLastModified = file.lastModified();
                long length = file.length();
                MessageTime messageTime = this.messageTimes.get(file.getName());
                if (messageTime == null || messageTime.getModified() != jLastModified || messageTime.getSize() != length) {
                    messageTime = null;
                }
                Pair pair = TuplesKt.to(messageTime == null ? new MessageTime(jLastModified, length, null) : messageTime, Boolean.valueOf(messageTime != null));
                MessageTime messageTime2 = (MessageTime) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                    time = messageTime2.getTime();
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ConversationStore conversationStore = this;
                        objM9749constructorimpl = Result.m9749constructorimpl(lastMessageAt(file));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    time = (Long) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
                }
                synchronized (this) {
                    if (!archiveIfStillEligible$eligible(isRunning, id, this, candidate, cutoff) || !file.isFile() || file.lastModified() != messageTime2.getModified() || file.length() != messageTime2.getSize()) {
                        return false;
                    }
                    if (time == null) {
                        return false;
                    }
                    this.messageTimes.put(file.getName(), MessageTime.copy$default(messageTime2, 0L, 0L, time, 3, null));
                    if (time.longValue() >= cutoff) {
                        return false;
                    }
                    return setArchived(id, true, at);
                }
            }
            return false;
        }
    }

    private static final boolean archiveIfStillEligible$eligible(Function1<? super String, Boolean> function1, String str, ConversationStore conversationStore, ArchiveCandidate archiveCandidate, long j) {
        Long lRestoredAt;
        if (!function1.invoke(str).booleanValue()) {
            Long l = conversationStore.archiveVersions.get(str);
            if ((l != null ? l.longValue() : 0L) == archiveCandidate.getVersion() && conversationStore.pinnedAt(str) == null && conversationStore.archivedAt(str) == null && (((lRestoredAt = conversationStore.restoredAt(str)) == null || lRestoredAt.longValue() < j) && !Intrinsics.areEqual(conversationStore.currentChat(), new CurrentChat.Open(str)))) {
                return true;
            }
        }
        return false;
    }

    public final synchronized PageOrigin pageOrigin(String conversationId) {
        Object obj;
        Object objM9749constructorimpl;
        String str;
        String str2;
        PageOrigin pageOrigin;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File filePageFile = pageFile(conversationId);
            if (!filePageFile.isFile()) {
                filePageFile = null;
            }
            if (filePageFile == null) {
                pageOrigin = null;
            } else {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(filePageFile, null, 1, null));
                JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                if (jsonObject == null || (str = str(jsonObject, ImagesContract.URL)) == null || (str2 = str(jsonObject, "host")) == null) {
                    pageOrigin = null;
                } else {
                    String str3 = str(jsonObject, TerminalActivity.EXTRA_TITLE);
                    if (str3 == null) {
                        str3 = "";
                    }
                    pageOrigin = new PageOrigin(str, str2, str3);
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(pageOrigin);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (PageOrigin) obj;
    }

    public final synchronized boolean setPageOrigin(String conversationId, PageOrigin origin) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (this.deleted.contains(safe(conversationId))) {
            return false;
        }
        this.dir.mkdirs();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, origin.getUrl());
        JsonElementBuildersKt.put(jsonObjectBuilder, "host", origin.getHost());
        JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, origin.getTitle());
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            FilesKt.writeText$default(pageFile(conversationId), jsonObjectBuild.toString(), null, 2, null);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        boolean zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
        if (zM9756isSuccessimpl) {
            this._changes.tryEmit(conversationId);
        }
        return zM9756isSuccessimpl;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public final synchronized PersonaBinding persona(String conversationId) {
        Object obj;
        Object objM9749constructorimpl;
        String str;
        PersonaBinding personaBinding;
        PersonaSwitch personaSwitch;
        String contentOrNull;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File filePersonaFile = personaFile(conversationId);
            if (!filePersonaFile.isFile()) {
                filePersonaFile = null;
            }
            if (filePersonaFile == null) {
                personaBinding = null;
            } else {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(filePersonaFile, null, 1, null));
                JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                if (jsonObject == null || (str = str(jsonObject, "current")) == null) {
                    personaBinding = null;
                } else {
                    if (!PersonaStore.INSTANCE.isValidId(str)) {
                        str = null;
                    }
                    if (str == null) {
                        personaBinding = null;
                    } else {
                        List<JsonObject> listObjects = objects(jsonObject, "history");
                        ArrayList arrayList = new ArrayList();
                        for (JsonObject jsonObject2 : listObjects) {
                            String str2 = str(jsonObject2, "to");
                            if (str2 == null) {
                                personaSwitch = null;
                            } else {
                                if (!PersonaStore.INSTANCE.isValidId(str2)) {
                                    str2 = null;
                                }
                                if (str2 != null) {
                                    Object obj2 = jsonObject2.get(MainScreenWatch.KEY_AT);
                                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                                    if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (longOrNull = StringsKt.toLongOrNull(contentOrNull)) != null) {
                                        long jLongValue = longOrNull.longValue();
                                        String str3 = str(jsonObject2, MainScreenWatch.KEY_FROM);
                                        if (str3 == null || !PersonaStore.INSTANCE.isValidId(str3)) {
                                            str3 = null;
                                        }
                                        personaSwitch = new PersonaSwitch(jLongValue, str3, str2);
                                    }
                                }
                                personaSwitch = null;
                            }
                            if (personaSwitch != null) {
                                arrayList.add(personaSwitch);
                            }
                        }
                        personaBinding = new PersonaBinding(str, CollectionsKt.takeLast(arrayList, 50));
                    }
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(personaBinding);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (PersonaBinding) obj;
    }

    public static /* synthetic */ boolean setPersona$default(ConversationStore conversationStore, String str, String str2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = System.currentTimeMillis();
        }
        return conversationStore.setPersona(str, str2, j);
    }

    public final synchronized boolean setPersona(String conversationId, String personaId, long at) {
        Object objM9749constructorimpl;
        String personaId2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (this.deleted.contains(safe(conversationId))) {
            return false;
        }
        File filePersonaFile = personaFile(conversationId);
        if (personaId == null) {
            boolean z = !filePersonaFile.exists() || filePersonaFile.delete();
            if (z) {
                this._changes.tryEmit(conversationId);
            }
            return z;
        }
        if (!PersonaStore.INSTANCE.isValidId(personaId)) {
            return false;
        }
        PersonaBinding personaBindingPersona = persona(conversationId);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List<PersonaSwitch> history = personaBindingPersona != null ? personaBindingPersona.getHistory() : null;
        if (history == null) {
            history = CollectionsKt.emptyList();
        }
        listCreateListBuilder.addAll(history);
        if (personaBindingPersona != null && (personaId2 = personaBindingPersona.getPersonaId()) != null) {
            if (Intrinsics.areEqual(personaId2, personaId)) {
                personaId2 = null;
            }
            if (personaId2 != null) {
                listCreateListBuilder.add(new PersonaSwitch(at, personaId2, personaId));
            }
        }
        List<PersonaSwitch> listTakeLast = CollectionsKt.takeLast(CollectionsKt.build(listCreateListBuilder), 50);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "current", personaId);
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (PersonaSwitch personaSwitch : listTakeLast) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, MainScreenWatch.KEY_AT, Long.valueOf(personaSwitch.getAt()));
            String from = personaSwitch.getFrom();
            if (from != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, MainScreenWatch.KEY_FROM, from);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder2, "to", personaSwitch.getTo());
            jsonArrayBuilder.add(jsonObjectBuilder2.build());
        }
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("history", jsonArrayBuilder.build());
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        this.dir.mkdirs();
        File file = new File(this.dir, filePersonaFile.getName() + ".tmp");
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            FilesKt.writeText$default(file, jsonObjectBuild.toString(), null, 2, null);
            if (!file.renameTo(filePersonaFile)) {
                FilesKt.writeText$default(filePersonaFile, jsonObjectBuild.toString(), null, 2, null);
                file.delete();
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        boolean zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
        if (zM9756isSuccessimpl) {
            this._changes.tryEmit(conversationId);
        }
        return zM9756isSuccessimpl;
    }

    public final synchronized String deskParent(String id) {
        String str;
        Object objM9749constructorimpl;
        String strSafe;
        String text$default;
        Intrinsics.checkNotNullParameter(id, "id");
        str = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File fileDeskParentFile = deskParentFile(id);
            if (!fileDeskParentFile.isFile()) {
                fileDeskParentFile = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl((fileDeskParentFile == null || (text$default = FilesKt.readText$default(fileDeskParentFile, null, 1, null)) == null) ? null : StringsKt.trim((CharSequence) text$default).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str2 = (String) objM9749constructorimpl;
        if (str2 != null && (strSafe = safe(str2)) != null && strSafe.length() > 0) {
            str = strSafe;
        }
        return str;
    }

    public final synchronized void setDeskParent(String child, String parent) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!this.deleted.contains(safe(child)) && safe(parent).length() != 0) {
            this.dir.mkdirs();
            this.liveDeskParents.add(safe(parent));
            try {
                Result.Companion companion = Result.INSTANCE;
                ConversationStore conversationStore = this;
                FilesKt.writeText$default(deskParentFile(child), safe(parent), null, 2, null);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                this._changes.tryEmit(child);
            }
        }
    }

    private final boolean hiddenDeskChild(String id) {
        String strDeskParent = deskParent(id);
        if (strDeskParent == null || this.deleted.contains(strDeskParent)) {
            return false;
        }
        return file(strDeskParent).isFile() || this.liveDeskParents.contains(strDeskParent);
    }

    public final synchronized String projectId(String conversationId) {
        String str;
        Object objM9749constructorimpl;
        String text$default;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        str = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File fileProjectFile = projectFile(conversationId);
            if (!fileProjectFile.isFile()) {
                fileProjectFile = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl((fileProjectFile == null || (text$default = FilesKt.readText$default(fileProjectFile, null, 1, null)) == null) ? null : StringsKt.trim((CharSequence) text$default).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str2 = (String) objM9749constructorimpl;
        if (str2 != null && ProjectStore.INSTANCE.isValidId(str2)) {
            str = str2;
        }
        return str;
    }

    public final synchronized boolean setProject(String conversationId, String projectId) {
        Object objM9749constructorimpl;
        Object objMove;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (this.deleted.contains(safe(conversationId))) {
            return false;
        }
        File fileProjectFile = projectFile(conversationId);
        if (projectId == null) {
            boolean zExists = fileProjectFile.exists();
            boolean z = !zExists || fileProjectFile.delete();
            if (zExists && z) {
                this._changes.tryEmit(conversationId);
            }
            return z;
        }
        if (!ProjectStore.INSTANCE.isValidId(projectId)) {
            return false;
        }
        this.dir.mkdirs();
        File file = new File(this.dir, fileProjectFile.getName() + ".tmp");
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            FilesKt.writeText$default(file, projectId, null, 2, null);
            try {
                objMove = Files.move(file.toPath(), fileProjectFile.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception unused) {
                if (!file.renameTo(fileProjectFile)) {
                    FilesKt.writeText$default(fileProjectFile, projectId, null, 2, null);
                    file.delete();
                }
                objMove = Unit.INSTANCE;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(objMove);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        boolean zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
        if (zM9756isSuccessimpl) {
            this._changes.tryEmit(conversationId);
        }
        return zM9756isSuccessimpl;
    }

    public final synchronized boolean branch(String sourceId, String targetId, int throughTurn, String title, BranchOrigin origin) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        return copyBranch(sourceId, targetId, throughTurn, true, title, origin);
    }

    public final synchronized boolean branchBefore(String sourceId, String targetId, int beforeTurn, String title, BranchOrigin origin) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        return copyBranch(sourceId, targetId, beforeTurn, false, title, origin);
    }

    private final boolean copyBranch(String sourceId, String targetId, int turn, boolean includeTurn, String title, BranchOrigin origin) throws IOException {
        List<Pair<Turn, List<SharedFile>>> list;
        File file = file(sourceId);
        if (!file.isFile() || (list = read(file)) == null || turn < 0 || turn >= list.size() || file(targetId).exists()) {
            return false;
        }
        this.deleted.remove(safe(targetId));
        List<Pair<Turn, List<SharedFile>>> list2 = list;
        if (includeTurn) {
            turn++;
        }
        write(targetId, CollectionsKt.take(list2, turn));
        if (title != null) {
            writeTitle(targetId, title);
        }
        PageOrigin pageOrigin = pageOrigin(sourceId);
        if (pageOrigin != null) {
            setPageOrigin(targetId, pageOrigin);
        }
        PersonaBinding personaBindingPersona = persona(sourceId);
        if (personaBindingPersona != null) {
            setPersona$default(this, targetId, personaBindingPersona.getPersonaId(), 0L, 4, null);
        }
        String strProjectId = projectId(sourceId);
        if (strProjectId != null) {
            setProject(targetId, strProjectId);
        }
        if (origin == null) {
            return true;
        }
        writeBranchOrigin(targetId, origin);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public final synchronized BranchOrigin branchOrigin(String conversationId) {
        Object obj;
        Object objM9749constructorimpl;
        String str;
        String contentOrNull;
        Integer intOrNull;
        String contentOrNull2;
        Boolean booleanStrictOrNull;
        String contentOrNull3;
        Long longOrNull;
        BranchOrigin branchOrigin;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File fileBranchFile = branchFile(conversationId);
            if (!fileBranchFile.isFile()) {
                fileBranchFile = null;
            }
            if (fileBranchFile == null) {
                branchOrigin = null;
            } else {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(fileBranchFile, null, 1, null));
                JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                if (jsonObject == null || (str = str(jsonObject, "parent")) == null) {
                    branchOrigin = null;
                } else {
                    String str2 = str.length() > 0 ? str : null;
                    if (str2 != null) {
                        Object obj2 = jsonObject.get("turn");
                        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (intOrNull = StringsKt.toIntOrNull(contentOrNull)) != null) {
                            if (intOrNull.intValue() < 0) {
                                intOrNull = null;
                            }
                            if (intOrNull != null) {
                                int iIntValue = intOrNull.intValue();
                                Object obj3 = jsonObject.get("after");
                                JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                if (jsonPrimitive2 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null && (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(contentOrNull2)) != null) {
                                    boolean zBooleanValue = booleanStrictOrNull.booleanValue();
                                    Object obj4 = jsonObject.get(MainScreenWatch.KEY_AT);
                                    JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                    if (jsonPrimitive3 != null && (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null && (longOrNull = StringsKt.toLongOrNull(contentOrNull3)) != null) {
                                        branchOrigin = new BranchOrigin(str2, iIntValue, zBooleanValue, longOrNull.longValue());
                                    }
                                }
                            }
                        }
                    }
                    branchOrigin = null;
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(branchOrigin);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (BranchOrigin) obj;
    }

    private final void writeBranchOrigin(String conversationId, BranchOrigin origin) throws IOException {
        this.dir.mkdirs();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "parent", origin.getParentId());
        JsonElementBuildersKt.put(jsonObjectBuilder, "turn", Integer.valueOf(origin.getParentTurn()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "after", Boolean.valueOf(origin.getAfterTurn()));
        JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_AT, Long.valueOf(origin.getAt()));
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        File fileBranchFile = branchFile(conversationId);
        File file = new File(this.dir, fileBranchFile.getName() + ".tmp");
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            FilesKt.writeText$default(file, jsonObjectBuild.toString(), null, 2, null);
            if (!file.renameTo(fileBranchFile)) {
                FilesKt.writeText$default(fileBranchFile, jsonObjectBuild.toString(), null, 2, null);
                file.delete();
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized List<Turn> turns(String conversationId) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        List<Pair<Turn, List<SharedFile>>> listRecords = records(conversationId);
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRecords, 10));
        Iterator<T> it = listRecords.iterator();
        while (it.hasNext()) {
            arrayList.add((Turn) ((Pair) it.next()).getFirst());
        }
        return arrayList;
    }

    private final File callsFile(String id) {
        return new File(this.dir, file(id).getName() + ".calls");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit callsJson$lambda$91(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final List<ConversationCall> calls(String conversationId) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            File fileCallsFile = callsFile(conversationId);
            if (!fileCallsFile.isFile()) {
                fileCallsFile = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(fileCallsFile == null ? CollectionsKt.emptyList() : (List) this.callsJson.decodeFromString(BuiltinSerializersKt.ListSerializer(ConversationCall.INSTANCE.serializer()), FilesKt.readText$default(fileCallsFile, null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return (List) objM9749constructorimpl;
    }

    public final synchronized void recordCall(String conversationId, ConversationCall call) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.deleted.contains(safe(conversationId))) {
            return;
        }
        List<ConversationCall> listUpsert = ConversationCallKt.upsert(calls(conversationId), call);
        this.dir.mkdirs();
        File fileCallsFile = callsFile(conversationId);
        File file = new File(this.dir, fileCallsFile.getName() + ".tmp");
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationStore conversationStore = this;
            FilesKt.writeText$default(file, this.callsJson.encodeToString(BuiltinSerializersKt.ListSerializer(ConversationCall.INSTANCE.serializer()), listUpsert), null, 2, null);
            objM9749constructorimpl = Result.m9749constructorimpl(Files.move(file.toPath(), fileCallsFile.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
            this._changes.tryEmit(conversationId);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$observeCalls$3, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/wangzan101/mika/chat/ConversationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationStore$observeCalls$3", f = "ConversationStore.kt", i = {}, l = {638}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends ConversationCall>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$conversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = ConversationStore.this.new AnonymousClass3(this.$conversationId, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends ConversationCall>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<ConversationCall>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<ConversationCall>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(ConversationStore.this.calls(this.$conversationId), this) == coroutine_suspended) {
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

    public final Flow<List<ConversationCall>> observeCalls(final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        final SharedFlow<String> sharedFlow = this.changes;
        final Flow<String> flow = new Flow<String>() { // from class: com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector, conversationId), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $conversationId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$filter$1$2", f = "ConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$conversationId$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (Intrinsics.areEqual((String) obj, this.$conversationId$inlined)) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.onStart(new Flow<List<? extends ConversationCall>>() { // from class: com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends ConversationCall>> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, this, conversationId), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ String $conversationId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ ConversationStore this$0;

                /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationStore$observeCalls$$inlined$map$1$2", f = "ConversationStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, ConversationStore conversationStore, String str) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = conversationStore;
                    this.$conversationId$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List<ConversationCall> listCalls = this.this$0.calls(this.$conversationId$inlined);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(listCalls, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new AnonymousClass3(conversationId, null))), Dispatchers.getIO());
    }

    public final synchronized boolean exists(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return file(conversationId).isFile();
    }

    public final synchronized List<Pair<Turn, List<SharedFile>>> records(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        File file = file(conversationId);
        if (!file.isFile()) {
            return CollectionsKt.emptyList();
        }
        List<Pair<Turn, List<SharedFile>>> listEmptyList = read(file);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    /* JADX INFO: compiled from: ConversationStore.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BA\u00120\u0010\u0002\u001a,\u0012(\u0012&\u0012\u0004\u0012\u00020\u0005\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u00030\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0010\u001a,\u0012(\u0012&\u0012\u0004\u0012\u00020\u0005\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u00030\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\tHÆ\u0003JG\u0010\u0012\u001a\u00020\u000022\b\u0002\u0010\u0002\u001a,\u0012(\u0012&\u0012\u0004\u0012\u00020\u0005\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u00030\u00040\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R;\u0010\u0002\u001a,\u0012(\u0012&\u0012\u0004\u0012\u00020\u0005\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00040\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationStore$RecordsSnapshot;", "", "conversations", "", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/agent/Turn;", "Lcom/wangzan101/mika/chat/SharedFile;", "hasReadFailures", "", "<init>", "(Ljava/util/List;Z)V", "getConversations", "()Ljava/util/List;", "getHasReadFailures", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RecordsSnapshot {
        public static final int $stable = 8;
        private final List<Pair<String, List<Pair<Turn, List<SharedFile>>>>> conversations;
        private final boolean hasReadFailures;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecordsSnapshot copy$default(RecordsSnapshot recordsSnapshot, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = recordsSnapshot.conversations;
            }
            if ((i & 2) != 0) {
                z = recordsSnapshot.hasReadFailures;
            }
            return recordsSnapshot.copy(list, z);
        }

        public final List<Pair<String, List<Pair<Turn, List<SharedFile>>>>> component1() {
            return this.conversations;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getHasReadFailures() {
            return this.hasReadFailures;
        }

        public final RecordsSnapshot copy(List<? extends Pair<String, ? extends List<? extends Pair<Turn, ? extends List<SharedFile>>>>> conversations, boolean hasReadFailures) {
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            return new RecordsSnapshot(conversations, hasReadFailures);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordsSnapshot)) {
                return false;
            }
            RecordsSnapshot recordsSnapshot = (RecordsSnapshot) other;
            return Intrinsics.areEqual(this.conversations, recordsSnapshot.conversations) && this.hasReadFailures == recordsSnapshot.hasReadFailures;
        }

        public int hashCode() {
            return (this.conversations.hashCode() * 31) + Boolean.hashCode(this.hasReadFailures);
        }

        public String toString() {
            return "RecordsSnapshot(conversations=" + this.conversations + ", hasReadFailures=" + this.hasReadFailures + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RecordsSnapshot(List<? extends Pair<String, ? extends List<? extends Pair<Turn, ? extends List<SharedFile>>>>> conversations, boolean z) {
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            this.conversations = conversations;
            this.hasReadFailures = z;
        }

        public final List<Pair<String, List<Pair<Turn, List<SharedFile>>>>> getConversations() {
            return this.conversations;
        }

        public final boolean getHasReadFailures() {
            return this.hasReadFailures;
        }
    }

    public final synchronized RecordsSnapshot allRecords$app_release() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        Pair pair;
        try {
            try {
                Result.Companion companion = Result.INSTANCE;
                ConversationStore conversationStore = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.dir.exists()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                return new RecordsSnapshot(CollectionsKt.emptyList(), true);
            }
            boolean z = false;
            if (!((Boolean) objM9749constructorimpl).booleanValue()) {
                return new RecordsSnapshot(CollectionsKt.emptyList(), false);
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ConversationStore conversationStore2 = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl(this.dir.listFiles(new FileFilter() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda3
                    @Override // java.io.FileFilter
                    public final boolean accept(File file) {
                        return ConversationStore.allRecords$lambda$100$lambda$99(file);
                    }
                }));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            File[] fileArr = (File[]) objM9749constructorimpl2;
            if (fileArr == null) {
                return new RecordsSnapshot(CollectionsKt.emptyList(), true);
            }
            List<File> listSortedWith = ArraysKt.sortedWith(fileArr, new Comparator() { // from class: com.wangzan101.mika.chat.ConversationStore$allRecords$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                }
            });
            ArrayList arrayList = new ArrayList();
            for (File file : listSortedWith) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    ConversationStore conversationStore3 = this;
                    Intrinsics.checkNotNull(file);
                    objM9749constructorimpl3 = Result.m9749constructorimpl(read(file));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                    objM9749constructorimpl3 = null;
                }
                List list = (List) objM9749constructorimpl3;
                if (list == null) {
                    z = true;
                    pair = null;
                } else {
                    Intrinsics.checkNotNull(file);
                    pair = TuplesKt.to(FilesKt.getNameWithoutExtension(file), list);
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return new RecordsSnapshot(arrayList, z);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean allRecords$lambda$100$lambda$99(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".json", false, 2, (Object) null);
    }

    private final List<Pair<Turn, List<SharedFile>>> read(File f) {
        String str;
        Iterator<JsonElement> it;
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        List listEmptyList4;
        List listEmptyList5;
        List listEmptyList6;
        List listEmptyList7;
        Pair pair;
        Iterator<JsonElement> it2;
        NoteKind next;
        String str2;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(this.readConversation.invoke(f));
            JsonArray jsonArray = toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null;
            if (jsonArray != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<JsonElement> it3 = jsonArray.iterator();
                while (it3.hasNext()) {
                    JsonElement next2 = it3.next();
                    JsonObject jsonObject = next2 instanceof JsonObject ? (JsonObject) next2 : null;
                    if (jsonObject == null || (str = read$lambda$117$field(jsonObject, "userText")) == null) {
                        it = it3;
                        arrayList = arrayList;
                        pair = null;
                    } else {
                        String str3 = read$lambda$117$field(jsonObject, "outcome");
                        String str4 = "";
                        String str5 = str3 == null ? "" : str3;
                        String str6 = read$lambda$117$field(jsonObject, NotificationCompat.CATEGORY_STATUS);
                        if (str6 == null) {
                            it = it3;
                            arrayList = arrayList;
                            pair = null;
                        } else {
                            String str7 = read$lambda$117$field(jsonObject, AppsAfterTask.KEY_NOTE);
                            String str8 = read$lambda$117$field(jsonObject, "runId");
                            List<JsonObject> listObjects = objects(jsonObject, "memoryNotes");
                            ArrayList arrayList2 = new ArrayList();
                            for (JsonObject jsonObject2 : listObjects) {
                                Iterator<NoteKind> it4 = NoteKind.getEntries().iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        it2 = it3;
                                        next = null;
                                        break;
                                    }
                                    next = it4.next();
                                    it2 = it3;
                                    if (Intrinsics.areEqual(next.name(), str(jsonObject2, "kind"))) {
                                        break;
                                    }
                                    it3 = it2;
                                }
                                NoteKind noteKind = next;
                                MemoryNote memoryNote = (noteKind == null || (str2 = str(jsonObject2, "memoryId")) == null) ? null : new MemoryNote(noteKind, str2, str(jsonObject2, "undoToken"), str(jsonObject2, "pendingId"));
                                if (memoryNote != null) {
                                    arrayList2.add(memoryNote);
                                }
                                it3 = it2;
                            }
                            it = it3;
                            ArrayList arrayList3 = arrayList2;
                            Object obj = jsonObject.get("usedMemory");
                            JsonArray jsonArray2 = obj instanceof JsonArray ? (JsonArray) obj : null;
                            if (jsonArray2 == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                for (JsonElement jsonElement : jsonArray2) {
                                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                                    String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                                    if (contentOrNull != null) {
                                        arrayList4.add(contentOrNull);
                                    }
                                }
                                listEmptyList = arrayList4;
                            }
                            List<JsonObject> listObjects2 = objects(jsonObject, "skillNotes");
                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listObjects2, 10));
                            Iterator it5 = listObjects2.iterator();
                            while (it5.hasNext()) {
                                JsonObject jsonObject3 = (JsonObject) it5.next();
                                String str9 = str(jsonObject3, "text");
                                Iterator it6 = it5;
                                if (str9 == null) {
                                    str9 = str4;
                                }
                                arrayList5.add(new SkillNote(str9, str(jsonObject3, "draftId"), str(jsonObject3, "suspended")));
                                it5 = it6;
                                str4 = str4;
                            }
                            String str10 = str4;
                            ArrayList arrayList6 = arrayList5;
                            Object obj2 = jsonObject.get("unconfirmed");
                            JsonArray jsonArray3 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                            if (jsonArray3 == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            } else {
                                ArrayList arrayList7 = new ArrayList();
                                for (JsonElement jsonElement2 : jsonArray3) {
                                    JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                                    String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                                    if (contentOrNull2 != null) {
                                        arrayList7.add(contentOrNull2);
                                    }
                                }
                                listEmptyList2 = arrayList7;
                            }
                            String str11 = read$lambda$117$field(jsonObject, "result");
                            Object obj3 = jsonObject.get("steers");
                            JsonArray jsonArray4 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
                            if (jsonArray4 == null) {
                                listEmptyList3 = CollectionsKt.emptyList();
                            } else {
                                ArrayList arrayList8 = new ArrayList();
                                Iterator<JsonElement> it7 = jsonArray4.iterator();
                                while (it7.hasNext()) {
                                    JsonElement next3 = it7.next();
                                    Iterator<JsonElement> it8 = it7;
                                    JsonPrimitive jsonPrimitive3 = next3 instanceof JsonPrimitive ? (JsonPrimitive) next3 : null;
                                    String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                                    if (contentOrNull3 != null) {
                                        arrayList8.add(contentOrNull3);
                                    }
                                    it7 = it8;
                                }
                                listEmptyList3 = arrayList8;
                            }
                            Object obj4 = jsonObject.get("interruptedReplies");
                            JsonArray jsonArray5 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
                            if (jsonArray5 == null) {
                                listEmptyList4 = CollectionsKt.emptyList();
                            } else {
                                JsonArray jsonArray6 = jsonArray5;
                                ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray6, 10));
                                for (JsonElement jsonElement3 : jsonArray6) {
                                    JsonPrimitive jsonPrimitive4 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                                    String contentOrNull4 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                                    if (contentOrNull4 == null) {
                                        contentOrNull4 = str10;
                                    }
                                    arrayList9.add(contentOrNull4);
                                }
                                listEmptyList4 = arrayList9;
                            }
                            Object obj5 = jsonObject.get("finishedReplies");
                            JsonArray jsonArray7 = obj5 instanceof JsonArray ? (JsonArray) obj5 : null;
                            if (jsonArray7 == null) {
                                listEmptyList5 = CollectionsKt.emptyList();
                            } else {
                                JsonArray jsonArray8 = jsonArray7;
                                ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray8, 10));
                                Iterator<JsonElement> it9 = jsonArray8.iterator();
                                while (it9.hasNext()) {
                                    JsonElement next4 = it9.next();
                                    Iterator<JsonElement> it10 = it9;
                                    JsonPrimitive jsonPrimitive5 = next4 instanceof JsonPrimitive ? (JsonPrimitive) next4 : null;
                                    String contentOrNull5 = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                                    if (contentOrNull5 == null) {
                                        contentOrNull5 = str10;
                                    }
                                    arrayList10.add(contentOrNull5);
                                    it9 = it10;
                                }
                                listEmptyList5 = arrayList10;
                            }
                            Object obj6 = jsonObject.get("groups");
                            JsonArray jsonArray9 = obj6 instanceof JsonArray ? (JsonArray) obj6 : null;
                            if (jsonArray9 == null) {
                                listEmptyList6 = CollectionsKt.emptyList();
                            } else {
                                ArrayList arrayList11 = new ArrayList();
                                Iterator<JsonElement> it11 = jsonArray9.iterator();
                                while (it11.hasNext()) {
                                    JsonElement next5 = it11.next();
                                    Iterator<JsonElement> it12 = it11;
                                    JsonPrimitive jsonPrimitive6 = next5 instanceof JsonPrimitive ? (JsonPrimitive) next5 : null;
                                    String contentOrNull6 = jsonPrimitive6 != null ? JsonElementKt.getContentOrNull(jsonPrimitive6) : null;
                                    if (contentOrNull6 != null) {
                                        arrayList11.add(contentOrNull6);
                                    }
                                    it11 = it12;
                                }
                                listEmptyList6 = arrayList11;
                            }
                            String str12 = read$lambda$117$field(jsonObject, "keptPage");
                            String str13 = read$lambda$117$field(jsonObject, "keptPageClosed");
                            String str14 = read$lambda$117$field(jsonObject, "atMs");
                            Long longOrNull = str14 != null ? StringsKt.toLongOrNull(str14) : null;
                            List<JsonObject> listObjects3 = objects(jsonObject, "audios");
                            ArrayList arrayList12 = new ArrayList();
                            Iterator<T> it13 = listObjects3.iterator();
                            while (it13.hasNext()) {
                                GeneratedAudio generatedAudioAudioOf = audioOf((JsonObject) it13.next());
                                if (generatedAudioAudioOf != null) {
                                    arrayList12.add(generatedAudioAudioOf);
                                }
                            }
                            ArrayList arrayList13 = arrayList12;
                            List<JsonObject> listObjects4 = objects(jsonObject, "photos");
                            ArrayList arrayList14 = new ArrayList();
                            Iterator<T> it14 = listObjects4.iterator();
                            while (it14.hasNext()) {
                                GeneratedPhoto generatedPhotoPhotoOf = photoOf((JsonObject) it14.next());
                                if (generatedPhotoPhotoOf != null) {
                                    arrayList14.add(generatedPhotoPhotoOf);
                                }
                            }
                            ArrayList arrayList15 = arrayList14;
                            String str15 = read$lambda$117$field(jsonObject, "verified");
                            Boolean booleanStrictOrNull = str15 != null ? StringsKt.toBooleanStrictOrNull(str15) : null;
                            String str16 = read$lambda$117$field(jsonObject, "remoteTaskId");
                            String str17 = read$lambda$117$field(jsonObject, "outcomeSystemType");
                            Object obj7 = jsonObject.get("deskTasks");
                            JsonArray jsonArray10 = obj7 instanceof JsonArray ? (JsonArray) obj7 : null;
                            if (jsonArray10 == null) {
                                listEmptyList7 = CollectionsKt.emptyList();
                            } else {
                                ArrayList arrayList16 = new ArrayList();
                                Iterator<JsonElement> it15 = jsonArray10.iterator();
                                while (it15.hasNext()) {
                                    JsonElement next6 = it15.next();
                                    Iterator<JsonElement> it16 = it15;
                                    JsonPrimitive jsonPrimitive7 = next6 instanceof JsonPrimitive ? (JsonPrimitive) next6 : null;
                                    String contentOrNull7 = jsonPrimitive7 != null ? JsonElementKt.getContentOrNull(jsonPrimitive7) : null;
                                    if (contentOrNull7 != null) {
                                        arrayList16.add(contentOrNull7);
                                    }
                                    it15 = it16;
                                }
                                listEmptyList7 = arrayList16;
                            }
                            Turn turn = new Turn(str, str5, str6, str7, str8, arrayList3, listEmptyList, arrayList6, listEmptyList2, str11, listEmptyList3, listEmptyList4, listEmptyList5, listEmptyList6, str12, str13, arrayList13, arrayList15, longOrNull, booleanStrictOrNull, str16, str17, listEmptyList7, read$lambda$117$field(jsonObject, "callId"));
                            Object obj8 = jsonObject.get("files");
                            JsonArray jsonArrayEmptyList = obj8 instanceof JsonArray ? (JsonArray) obj8 : null;
                            if (jsonArrayEmptyList == null) {
                                jsonArrayEmptyList = CollectionsKt.emptyList();
                            }
                            ArrayList arrayList17 = new ArrayList();
                            Iterator it17 = jsonArrayEmptyList.iterator();
                            while (it17.hasNext()) {
                                SharedFile sharedFileFileOf = fileOf((JsonElement) it17.next());
                                if (sharedFileFileOf != null) {
                                    arrayList17.add(sharedFileFileOf);
                                }
                            }
                            pair = TuplesKt.to(turn, arrayList17);
                        }
                    }
                    if (pair != null) {
                        arrayList = arrayList;
                        arrayList.add(pair);
                    } else {
                        arrayList = arrayList;
                    }
                    it3 = it;
                }
                return arrayList;
            }
        } catch (SerializationException unused) {
        }
        return null;
    }

    private static final String read$lambda$117$field(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final SharedFile fileOf(JsonElement e) {
        String strFileOf$field$118;
        Long longOrNull;
        JsonObject jsonObject = e instanceof JsonObject ? (JsonObject) e : null;
        if (jsonObject == null || (strFileOf$field$118 = fileOf$field$118(jsonObject, "name")) == null) {
            return null;
        }
        String strFileOf$field$119 = fileOf$field$118(jsonObject, "size");
        long jLongValue = (strFileOf$field$119 == null || (longOrNull = StringsKt.toLongOrNull(strFileOf$field$119)) == null) ? 0L : longOrNull.longValue();
        String strFileOf$field$1110 = fileOf$field$118(jsonObject, "savedAs");
        String str = strFileOf$field$1110 == null ? "" : strFileOf$field$1110;
        String strFileOf$field$1111 = fileOf$field$118(jsonObject, "uri");
        return new SharedFile(strFileOf$field$118, jLongValue, str, strFileOf$field$1111 == null ? "" : strFileOf$field$1111, fileOf$field$118(jsonObject, "sha256"));
    }

    private static final String fileOf$field$118(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final GeneratedAudio audioOf(JsonObject o) {
        String str = str(o, "path");
        if (str == null) {
            return null;
        }
        String str2 = str(o, "durationMs");
        Long longOrNull = str2 != null ? StringsKt.toLongOrNull(str2) : null;
        String str3 = str(o, "text");
        String str4 = str(o, "atMs");
        return new GeneratedAudio(str, longOrNull, str3, str4 != null ? StringsKt.toLongOrNull(str4) : null);
    }

    private final GeneratedPhoto photoOf(JsonObject o) {
        Integer intOrNull;
        Integer intOrNull2;
        String str = str(o, "path");
        if (str == null) {
            return null;
        }
        String str2 = str(o, "width");
        int iIntValue = (str2 == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull2.intValue();
        String str3 = str(o, "height");
        int iIntValue2 = (str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? 0 : intOrNull.intValue();
        String str4 = str(o, PageDialog.PROMPT);
        String str5 = str(o, "atMs");
        return new GeneratedPhoto(str, iIntValue, iIntValue2, str4, str5 != null ? StringsKt.toLongOrNull(str5) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void append$default(ConversationStore conversationStore, String str, Turn turn, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        conversationStore.append(str, turn, list);
    }

    public final synchronized void append(String conversationId, Turn turn, List<SharedFile> files) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(turn, "turn");
        Intrinsics.checkNotNullParameter(files, "files");
        bumpArchiveVersion(conversationId);
        this.deleted.remove(safe(conversationId));
        archiveFile(conversationId).delete();
        File file = file(conversationId);
        List<Pair<Turn, List<SharedFile>>> listEmptyList = file.isFile() ? read(file) : CollectionsKt.emptyList();
        if (listEmptyList == null) {
            file.renameTo(new File(this.dir, file.getName() + ".corrupt-" + System.currentTimeMillis()));
        }
        Turn turnCopy = turn.getAtMs() == null ? turn.copy((16777213 & 1) != 0 ? turn.userText : null, (16777213 & 2) != 0 ? turn.outcome : null, (16777213 & 4) != 0 ? turn.status : null, (16777213 & 8) != 0 ? turn.note : null, (16777213 & 16) != 0 ? turn.runId : null, (16777213 & 32) != 0 ? turn.memoryNotes : null, (16777213 & 64) != 0 ? turn.usedMemory : null, (16777213 & 128) != 0 ? turn.skillNotes : null, (16777213 & 256) != 0 ? turn.unconfirmed : null, (16777213 & 512) != 0 ? turn.result : null, (16777213 & 1024) != 0 ? turn.steers : null, (16777213 & 2048) != 0 ? turn.interruptedReplies : null, (16777213 & 4096) != 0 ? turn.finishedReplies : null, (16777213 & 8192) != 0 ? turn.groups : null, (16777213 & 16384) != 0 ? turn.keptPage : null, (16777213 & 32768) != 0 ? turn.keptPageClosed : null, (16777213 & 65536) != 0 ? turn.audios : null, (16777213 & 131072) != 0 ? turn.photos : null, (16777213 & 262144) != 0 ? turn.atMs : this.clock.invoke(), (16777213 & 524288) != 0 ? turn.verified : null, (16777213 & 1048576) != 0 ? turn.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn.deskTasks : null, (16777213 & 8388608) != 0 ? turn.callId : null) : turn;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        write(conversationId, CollectionsKt.plus((Collection<? extends Pair>) listEmptyList, TuplesKt.to(turnCopy, files)));
    }

    public final synchronized void updateTurn(String conversationId, String runId, Function1<? super Turn, Turn> transform) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(transform, "transform");
        File file = file(conversationId);
        if (file.isFile()) {
            List<Pair<Turn, List<SharedFile>>> list = read(file);
            if (list == null) {
                return;
            }
            List<Pair<Turn, List<SharedFile>>> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((Turn) ((Pair) it.next()).getFirst()).getRunId(), runId)) {
                        List<Pair<Turn, List<SharedFile>>> list3 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            Pair pair = (Pair) it2.next();
                            Turn turnInvoke = (Turn) pair.component1();
                            List list4 = (List) pair.component2();
                            if (Intrinsics.areEqual(turnInvoke.getRunId(), runId)) {
                                turnInvoke = transform.invoke(turnInvoke);
                            }
                            arrayList.add(TuplesKt.to(turnInvoke, list4));
                        }
                        write(conversationId, arrayList);
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stripMemory$lambda$121(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".json", false, 2, (Object) null);
    }

    public final synchronized void stripMemory(Set<String> ids) {
        File[] fileArrListFiles = this.dir.listFiles(new FileFilter() { // from class: com.wangzan101.mika.chat.ConversationStore$$ExternalSyntheticLambda2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return ConversationStore.stripMemory$lambda$121(file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            Intrinsics.checkNotNull(file);
            List<Pair<Turn, List<SharedFile>>> list = read(file);
            if (list != null) {
                List<Pair<Turn, List<SharedFile>>> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    Turn turn = (Turn) pair.component1();
                    List list3 = (List) pair.component2();
                    List<MemoryNote> memoryNotes = turn.getMemoryNotes();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : memoryNotes) {
                        if (stripMemory$lambda$125$keep(ids, ((MemoryNote) obj).getMemoryId())) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    List<String> usedMemory = turn.getUsedMemory();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : usedMemory) {
                        if (stripMemory$lambda$125$keep(ids, (String) obj2)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList.add(TuplesKt.to(turn.copy((16777213 & 1) != 0 ? turn.userText : null, (16777213 & 2) != 0 ? turn.outcome : null, (16777213 & 4) != 0 ? turn.status : null, (16777213 & 8) != 0 ? turn.note : null, (16777213 & 16) != 0 ? turn.runId : null, (16777213 & 32) != 0 ? turn.memoryNotes : arrayList3, (16777213 & 64) != 0 ? turn.usedMemory : arrayList4, (16777213 & 128) != 0 ? turn.skillNotes : null, (16777213 & 256) != 0 ? turn.unconfirmed : null, (16777213 & 512) != 0 ? turn.result : null, (16777213 & 1024) != 0 ? turn.steers : null, (16777213 & 2048) != 0 ? turn.interruptedReplies : null, (16777213 & 4096) != 0 ? turn.finishedReplies : null, (16777213 & 8192) != 0 ? turn.groups : null, (16777213 & 16384) != 0 ? turn.keptPage : null, (16777213 & 32768) != 0 ? turn.keptPageClosed : null, (16777213 & 65536) != 0 ? turn.audios : null, (16777213 & 131072) != 0 ? turn.photos : null, (16777213 & 262144) != 0 ? turn.atMs : null, (16777213 & 524288) != 0 ? turn.verified : null, (16777213 & 1048576) != 0 ? turn.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn.deskTasks : null, (16777213 & 8388608) != 0 ? turn.callId : null), list3));
                }
                ArrayList arrayList5 = arrayList;
                if (!Intrinsics.areEqual(arrayList5, list)) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    write(StringsKt.removeSuffix(name, (CharSequence) ".json"), arrayList5);
                }
            }
        }
    }

    private static final boolean stripMemory$lambda$125$keep(Set<String> set, String str) {
        return (set == null || set.contains(str)) ? false : true;
    }

    private final void write(String conversationId, List<? extends Pair<Turn, ? extends List<SharedFile>>> all) throws IOException {
        bumpArchiveVersion(conversationId);
        this.messageTimes.remove(file(conversationId).getName());
        this.dir.mkdirs();
        List<? extends Pair<Turn, ? extends List<SharedFile>>> list = all;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Turn turn = (Turn) pair.component1();
            List list2 = (List) pair.component2();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "userText", turn.getUserText());
            JsonElementBuildersKt.put(jsonObjectBuilder, "outcome", turn.getOutcome());
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, turn.getStatus());
            String note = turn.getNote();
            if (note != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, note);
            }
            String runId = turn.getRunId();
            if (runId != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "runId", runId);
            }
            String result = turn.getResult();
            if (result != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "result", result);
            }
            Boolean verified = turn.getVerified();
            if (verified != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "verified", Boolean.valueOf(verified.booleanValue()));
            }
            String remoteTaskId = turn.getRemoteTaskId();
            if (remoteTaskId != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "remoteTaskId", remoteTaskId);
            }
            String outcomeSystemType = turn.getOutcomeSystemType();
            if (outcomeSystemType != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "outcomeSystemType", outcomeSystemType);
            }
            if (!turn.getMemoryNotes().isEmpty()) {
                List<MemoryNote> memoryNotes = turn.getMemoryNotes();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(memoryNotes, 10));
                for (MemoryNote memoryNote : memoryNotes) {
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "kind", memoryNote.getKind().name());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "memoryId", memoryNote.getMemoryId());
                    String undoToken = memoryNote.getUndoToken();
                    if (undoToken != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "undoToken", undoToken);
                    }
                    String pendingId = memoryNote.getPendingId();
                    if (pendingId != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "pendingId", pendingId);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    arrayList2.add(jsonObjectBuilder2.build());
                }
                jsonObjectBuilder.put("memoryNotes", new JsonArray(arrayList2));
            }
            if (!turn.getUsedMemory().isEmpty()) {
                List<String> usedMemory = turn.getUsedMemory();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(usedMemory, 10));
                Iterator<T> it2 = usedMemory.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(JsonElementKt.JsonPrimitive((String) it2.next()));
                }
                jsonObjectBuilder.put("usedMemory", new JsonArray(arrayList3));
            }
            if (!turn.getUnconfirmed().isEmpty()) {
                List<String> unconfirmed = turn.getUnconfirmed();
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(unconfirmed, 10));
                Iterator<T> it3 = unconfirmed.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(JsonElementKt.JsonPrimitive((String) it3.next()));
                }
                jsonObjectBuilder.put("unconfirmed", new JsonArray(arrayList4));
            }
            if (!turn.getSteers().isEmpty()) {
                List<String> steers = turn.getSteers();
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers, 10));
                Iterator<T> it4 = steers.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(JsonElementKt.JsonPrimitive((String) it4.next()));
                }
                jsonObjectBuilder.put("steers", new JsonArray(arrayList5));
            }
            List<String> interruptedReplies = turn.getInterruptedReplies();
            if (!(interruptedReplies instanceof Collection) || !interruptedReplies.isEmpty()) {
                Iterator<T> it5 = interruptedReplies.iterator();
                while (it5.hasNext()) {
                    if (((String) it5.next()).length() > 0) {
                        List<String> interruptedReplies2 = turn.getInterruptedReplies();
                        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(interruptedReplies2, 10));
                        Iterator<T> it6 = interruptedReplies2.iterator();
                        while (it6.hasNext()) {
                            arrayList6.add(JsonElementKt.JsonPrimitive((String) it6.next()));
                        }
                        jsonObjectBuilder.put("interruptedReplies", new JsonArray(arrayList6));
                        break;
                    }
                }
            }
            List<String> finishedReplies = turn.getFinishedReplies();
            if (!(finishedReplies instanceof Collection) || !finishedReplies.isEmpty()) {
                Iterator<T> it7 = finishedReplies.iterator();
                while (it7.hasNext()) {
                    if (((String) it7.next()).length() > 0) {
                        List<String> finishedReplies2 = turn.getFinishedReplies();
                        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(finishedReplies2, 10));
                        Iterator<T> it8 = finishedReplies2.iterator();
                        while (it8.hasNext()) {
                            arrayList7.add(JsonElementKt.JsonPrimitive((String) it8.next()));
                        }
                        jsonObjectBuilder.put("finishedReplies", new JsonArray(arrayList7));
                        break;
                    }
                }
            }
            if (!turn.getGroups().isEmpty()) {
                List<String> groups = turn.getGroups();
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(groups, 10));
                Iterator<T> it9 = groups.iterator();
                while (it9.hasNext()) {
                    arrayList8.add(JsonElementKt.JsonPrimitive((String) it9.next()));
                }
                jsonObjectBuilder.put("groups", new JsonArray(arrayList8));
            }
            if (!turn.getDeskTasks().isEmpty()) {
                List<String> deskTasks = turn.getDeskTasks();
                ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(deskTasks, 10));
                Iterator<T> it10 = deskTasks.iterator();
                while (it10.hasNext()) {
                    arrayList9.add(JsonElementKt.JsonPrimitive((String) it10.next()));
                }
                jsonObjectBuilder.put("deskTasks", new JsonArray(arrayList9));
            }
            String callId = turn.getCallId();
            if (callId != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "callId", callId);
            }
            String keptPage = turn.getKeptPage();
            if (keptPage != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "keptPage", keptPage);
            }
            String keptPageClosed = turn.getKeptPageClosed();
            if (keptPageClosed != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "keptPageClosed", keptPageClosed);
            }
            Long atMs = turn.getAtMs();
            if (atMs != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "atMs", Long.valueOf(atMs.longValue()));
            }
            if (!turn.getAudios().isEmpty()) {
                List<GeneratedAudio> audios = turn.getAudios();
                ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(audios, 10));
                for (GeneratedAudio generatedAudio : audios) {
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "path", generatedAudio.getPath());
                    Long durationMs = generatedAudio.getDurationMs();
                    if (durationMs != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "durationMs", Long.valueOf(durationMs.longValue()));
                    }
                    String text = generatedAudio.getText();
                    if (text != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "text", text);
                    }
                    Long atMs2 = generatedAudio.getAtMs();
                    if (atMs2 != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "atMs", Long.valueOf(atMs2.longValue()));
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    arrayList10.add(jsonObjectBuilder3.build());
                }
                jsonObjectBuilder.put("audios", new JsonArray(arrayList10));
            }
            if (!turn.getPhotos().isEmpty()) {
                List<GeneratedPhoto> photos = turn.getPhotos();
                ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(photos, 10));
                for (GeneratedPhoto generatedPhoto : photos) {
                    JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "path", generatedPhoto.getPath());
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "width", Integer.valueOf(generatedPhoto.getWidth()));
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "height", Integer.valueOf(generatedPhoto.getHeight()));
                    String prompt = generatedPhoto.getPrompt();
                    if (prompt != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder4, PageDialog.PROMPT, prompt);
                    }
                    Long atMs3 = generatedPhoto.getAtMs();
                    if (atMs3 != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "atMs", Long.valueOf(atMs3.longValue()));
                        Unit unit5 = Unit.INSTANCE;
                        Unit unit6 = Unit.INSTANCE;
                    }
                    arrayList11.add(jsonObjectBuilder4.build());
                }
                jsonObjectBuilder.put("photos", new JsonArray(arrayList11));
            }
            if (!turn.getSkillNotes().isEmpty()) {
                List<SkillNote> skillNotes = turn.getSkillNotes();
                ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(skillNotes, 10));
                for (SkillNote skillNote : skillNotes) {
                    JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder5, "text", skillNote.getText());
                    String draftId = skillNote.getDraftId();
                    if (draftId != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder5, "draftId", draftId);
                    }
                    String suspended = skillNote.getSuspended();
                    if (suspended != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder5, "suspended", suspended);
                        Unit unit7 = Unit.INSTANCE;
                        Unit unit8 = Unit.INSTANCE;
                    }
                    arrayList12.add(jsonObjectBuilder5.build());
                }
                jsonObjectBuilder.put("skillNotes", new JsonArray(arrayList12));
            }
            if (!list2.isEmpty()) {
                List<SharedFile> list3 = list2;
                ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (SharedFile sharedFile : list3) {
                    JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder6, "name", sharedFile.getName());
                    JsonElementBuildersKt.put(jsonObjectBuilder6, "size", Long.valueOf(sharedFile.getSize()));
                    JsonElementBuildersKt.put(jsonObjectBuilder6, "savedAs", sharedFile.getSavedAs());
                    JsonElementBuildersKt.put(jsonObjectBuilder6, "uri", sharedFile.getUri());
                    String sha256 = sharedFile.getSha256();
                    if (sha256 != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder6, "sha256", sha256);
                        Unit unit9 = Unit.INSTANCE;
                        Unit unit10 = Unit.INSTANCE;
                    }
                    arrayList13.add(jsonObjectBuilder6.build());
                }
                jsonObjectBuilder.put("files", new JsonArray(arrayList13));
            }
            arrayList.add(jsonObjectBuilder.build());
        }
        JsonArray jsonArray = new JsonArray(arrayList);
        File file = new File(this.dir, file(conversationId).getName() + ".tmp");
        FilesKt.writeText$default(file, jsonArray.toString(), null, 2, null);
        if (!file.renameTo(file(conversationId))) {
            FilesKt.writeText$default(file(conversationId), jsonArray.toString(), null, 2, null);
            file.delete();
        }
        this.firstMessages.remove(file(conversationId).getName());
        this._changes.tryEmit(conversationId);
    }

    private final List<JsonObject> objects(JsonObject o, String k) {
        Object obj = o.get((Object) k);
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject != null) {
                arrayList.add(jsonObject);
            }
        }
        return arrayList;
    }

    private final String str(JsonObject o, String k) {
        Object obj = o.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: compiled from: ConversationStore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationStore$Companion;", "", "<init>", "()V", "shared", "Lcom/wangzan101/mika/chat/ConversationStore;", "context", "Landroid/content/Context;", "CURRENT_FRESH", "", "MAX_PERSONA_HISTORY", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ConversationStore shared(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            return ((MikaApp) applicationContext).getConversations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File file(String id) throws IOException {
        return new File(this.dir, safe(id) + ".json");
    }

    private final File titleFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".title");
    }

    private final File pinFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".pin");
    }

    private final File pageFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".page");
    }

    private final File branchFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".branch");
    }

    private final File archiveFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".archive");
    }

    private final File restoreFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".restored");
    }

    private final File personaFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".persona");
    }

    private final File projectFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".project");
    }

    private final File deskParentFile(String id) throws IOException {
        return new File(this.dir, safe(id) + ".desk_parent");
    }

    private final File currentFile() {
        return new File(this.dir, "current");
    }

    private final String safe(String id) throws IOException {
        String str = id;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '-' || cCharAt == '_') {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
