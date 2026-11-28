package com.wangzan101.mika.core.cap.sandbox;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.UploadStaging;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.learn.knowledge.ScriptEntry;
import com.wangzan101.mika.core.learn.knowledge.ScriptManifest;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.OutputClip;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.core.workspace.DeviceFileSearchQuery;
import com.wangzan101.mika.core.workspace.DeviceFileSearchResult;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.io.path.PathsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u008f\u0001B£\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\bJa\u0010\u001d\u001a\u00020\u001e2Q\u0010\u001f\u001aM\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110$¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0&\u0012\u0006\u0012\u0004\u0018\u00010\u00010 ¢\u0006\u0002\b'H\u0086@¢\u0006\u0002\u0010(J\b\u0010.\u001a\u00020/H\u0002J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0086@¢\u0006\u0002\u00104J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u00108J\u0015\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;H\u0000¢\u0006\u0002\b<J\u0018\u0010=\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u00107\u001a\u00020\u0006H\u0002J(\u0010>\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u00107\u001a\u00020\u00062\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\bH\u0002J\u0010\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020FH\u0002JB\u0010G\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010#\u001a\u00020\u00062\b\b\u0002\u0010H\u001a\u00020\u00062\n\b\u0002\u0010I\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010LH\u0080@¢\u0006\u0004\bM\u0010NJJ\u0010O\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\b2\b\b\u0002\u0010H\u001a\u00020\u00062\n\b\u0002\u0010I\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010LH\u0080@¢\u0006\u0004\bQ\u0010RJ&\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010H\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010LH\u0002J\u0018\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060V2\b\u0010W\u001a\u0004\u0018\u00010XH\u0002J\n\u0010Y\u001a\u0004\u0018\u00010\u001eH\u0002J\u001e\u0010Z\u001a\u00020\u001e2\u0006\u0010[\u001a\u00020\\2\u0006\u0010#\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010]J\u0012\u0010^\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002J\"\u0010_\u001a\u0004\u0018\u00010`2\u0006\u0010#\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u00062\u0006\u0010b\u001a\u00020\bH\u0002J\u0018\u0010c\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u00062\u0006\u0010d\u001a\u00020eH\u0002J\u001d\u0010f\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010#\u001a\u00020\u0006H\u0000¢\u0006\u0002\bgJ\u001d\u0010h\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010#\u001a\u00020\u0006H\u0000¢\u0006\u0002\biJ\u0018\u0010j\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u00062\u0006\u0010k\u001a\u00020lH\u0002J(\u0010m\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u00062\u0006\u0010k\u001a\u00020l2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020oH\u0002J.\u0010q\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020o\u0018\u00010r2\u0006\u0010?\u001a\u00020@2\u0006\u0010s\u001a\u00020o2\u0006\u0010t\u001a\u00020\bH\u0002J\u001d\u0010u\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010#\u001a\u00020\u0006H\u0000¢\u0006\u0002\bvJ \u0010w\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010#\u001a\u00020\u0006H\u0080@¢\u0006\u0004\bx\u0010yJ \u0010z\u001a\u00020\u00062\u0006\u0010{\u001a\u00020\u00062\u0006\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020}H\u0002J!\u0010\u007f\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u0010#\u001a\u00020\u0006H\u0080@¢\u0006\u0005\b\u0080\u0001\u0010yJ,\u0010\u0081\u0001\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u00062\u0007\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u0083\u0001\u001a\u00020\u00062\u0007\u0010\u0084\u0001\u001a\u00020\u0006H\u0002J\u0012\u0010\u0085\u0001\u001a\u00020\u001e2\u0007\u0010\u0084\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u0086\u0001\u001a\u00020\u001eH\u0002J%\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0019\u0010\u0089\u0001\u001a\u0014\u0012\u0005\u0012\u00030\u008a\u0001\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b'H\u0002J&\u0010\u008b\u0001\u001a\u00020\u001e2\u0007\u0010\u008c\u0001\u001a\u00020\u00062\u0007\u0010\u008d\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u008e\u0001\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010)\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b-\u0010+R\u0012\u0010B\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010C¨\u0006\u0090\u0001"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/SandboxTools;", "", SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", VoiceVendors.F_WORKSPACE, "Lkotlin/Function0;", "", "visionEnabled", "", "search", "Lcom/wangzan101/mika/core/cap/sandbox/SearchLimits;", "onCommand", "Lkotlin/Function1;", "", "onProgress", "onPreparing", "onScript", "prepareWaitMs", "", "folderAccess", "folderFileImporter", "Lcom/wangzan101/mika/core/cap/sandbox/FolderFileImporter;", "<init>", "(Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;Lkotlin/jvm/functions/Function0;ZLcom/wangzan101/mika/core/cap/sandbox/SearchLimits;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JZLcom/wangzan101/mika/core/cap/sandbox/FolderFileImporter;)V", "available", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "getTree", "()Lcom/wangzan101/mika/core/workspace/SandboxTree;", "run", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "op", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "ws", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus$Ready;", "ready", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foldersAvailable", "getFoldersAvailable", "()Z", "folderImportAvailable", "getFolderImportAvailable", "folders", "Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;", "searchFolders", "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", SearchIntents.EXTRA_QUERY, "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;", "(Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importFolderFile", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", "path", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listFolders", "a", "Lcom/wangzan101/mika/core/tool/Args;", "listFolders$core", "readFolder", "writeFolder", "bytes", "", "append", "lastNetwork", "Ljava/lang/Boolean;", "describe", "s", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "runCommand", "callId", "sub", "Lcom/wangzan101/mika/core/tool/SubActions;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "runCommand$core", "(Lcom/wangzan101/mika/core/tool/Args;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/tool/SubActions;Lcom/wangzan101/mika/core/tool/ToolIndex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runScript", "network", "runScript$core", "(Lcom/wangzan101/mika/core/tool/Args;Ljava/lang/String;ZLjava/lang/String;Lcom/wangzan101/mika/core/tool/SubActions;Lcom/wangzan101/mika/core/tool/ToolIndex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phoneHandler", "Lcom/wangzan101/mika/core/cap/sandbox/PhoneCommandHandler;", "scriptArgs", "", "v", "Lkotlinx/serialization/json/JsonElement;", "storageLow", "commandResult", "r", "Lcom/wangzan101/mika/core/cap/sandbox/CommandResult;", "(Lcom/wangzan101/mika/core/cap/sandbox/CommandResult;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workspaceHint", "resolve", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxTools$Target;", "raw", "write", "refused", "e", "Lcom/wangzan101/mika/core/workspace/SandboxError;", "readFile", "readFile$core", "readImage", "readImage$core", "readImageOpened", "g", "Lcom/wangzan101/mika/core/workspace/GatedFile;", "readOpened", "offset", "", "limit", "decodeUtf8", "Lkotlin/Pair;", MainScreenWatch.KEY_FROM, "eof", "writeFile", "writeFile$core", "searchFiles", "searchFiles$core", "(Lcom/wangzan101/mika/core/tool/Args;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sandboxPathOf", "base", "root", "Ljava/nio/file/Path;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "shareFile", "shareFile$core", "notText", "size", "type", "why", "unavailable", "outside", "okObj", "Lkotlinx/serialization/json/JsonObject;", "b", "Lkotlinx/serialization/json/JsonObjectBuilder;", "fail", "error", "message", "recoverable", "Target", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxTools {
    private final boolean folderAccess;
    private final FolderFileImporter folderFileImporter;
    private Boolean lastNetwork;
    private final Function1<String, Unit> onCommand;
    private final Function0<Unit> onPreparing;
    private final Function1<String, Unit> onProgress;
    private final Function1<String, Unit> onScript;
    private final long prepareWaitMs;
    private final SandboxPort sandbox;
    private final SearchLimits search;
    private final boolean visionEnabled;
    private final Function0<String> workspace;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.sandbox.SandboxTools$commandResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.SandboxTools", f = "SandboxTools.kt", i = {0, 0, 0, 0}, l = {279}, m = "commandResult", n = {"r", "ws", "shown", "truncated"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTools.this.commandResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.sandbox.SandboxTools$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.SandboxTools", f = "SandboxTools.kt", i = {0, 1}, l = {118, 125}, m = "run", n = {"op", "ready"}, s = {"L$0", "L$0"})
    static final class C12981 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12981(Continuation<? super C12981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTools.this.run(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxTools(SandboxPort sandbox, Function0<String> workspace, boolean z, SearchLimits search, Function1<? super String, Unit> onCommand, Function1<? super String, Unit> onProgress, Function0<Unit> onPreparing, Function1<? super String, Unit> function1, long j, boolean z2, FolderFileImporter folderFileImporter) {
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(search, "search");
        Intrinsics.checkNotNullParameter(onCommand, "onCommand");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onPreparing, "onPreparing");
        this.sandbox = sandbox;
        this.workspace = workspace;
        this.visionEnabled = z;
        this.search = search;
        this.onCommand = onCommand;
        this.onProgress = onProgress;
        this.onPreparing = onPreparing;
        this.onScript = function1;
        this.prepareWaitMs = j;
        this.folderAccess = z2;
        this.folderFileImporter = folderFileImporter;
    }

    public /* synthetic */ SandboxTools(SandboxPort sandboxPort, Function0 function0, boolean z, SearchLimits searchLimits, Function1 function1, Function1 function2, Function0 function3, Function1 function4, long j, boolean z2, FolderFileImporter folderFileImporter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxPort, function0, z, (i & 8) != 0 ? new SearchLimits(0, 0L, 0L, 7, null) : searchLimits, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools._init_$lambda$0((String) obj);
            }
        } : function1, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools._init_$lambda$1((String) obj);
            }
        } : function2, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function3, (i & 128) != 0 ? null : function4, (i & 256) != 0 ? 120000L : j, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? null : folderFileImporter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final boolean available() {
        return !(this.sandbox.status() instanceof SandboxStatus.Unsupported);
    }

    public final SandboxTree getTree() {
        return this.sandbox.getTree();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(Function4<? super SandboxTools, ? super String, ? super SandboxStatus.Ready, ? super Continuation<? super ToolExecution>, ? extends Object> function4, Continuation<? super ToolExecution> continuation) {
        C12981 c12981;
        SandboxStatus sandboxStatusStatus;
        Function4<? super SandboxTools, ? super String, ? super SandboxStatus.Ready, ? super Continuation<? super ToolExecution>, ? extends Object> function5;
        SandboxStatus.Ready ready;
        SandboxStatus.Ready ready2;
        boolean z;
        String str;
        String message;
        ToolExecution toolExecutionFail;
        Boolean bool;
        if (continuation instanceof C12981) {
            c12981 = (C12981) continuation;
            if ((c12981.label & Integer.MIN_VALUE) != 0) {
                c12981.label -= Integer.MIN_VALUE;
            } else {
                c12981 = new C12981(continuation);
            }
        } else {
            c12981 = new C12981(continuation);
        }
        Object objAwaitReady = c12981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12981.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitReady);
            sandboxStatusStatus = this.sandbox.status();
            if ((sandboxStatusStatus instanceof SandboxStatus.Ready) || (sandboxStatusStatus instanceof SandboxStatus.Unsupported)) {
                function5 = function4;
            } else {
                this.onPreparing.invoke();
                SandboxPort sandboxPort = this.sandbox;
                long j = this.prepareWaitMs;
                function5 = function4;
                c12981.L$0 = function5;
                c12981.label = 1;
                objAwaitReady = sandboxPort.awaitReady(j, c12981);
                if (objAwaitReady == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (sandboxStatusStatus instanceof SandboxStatus.Ready) {
                ready = (SandboxStatus.Ready) sandboxStatusStatus;
            } else {
                ready = null;
            }
            if (ready == null) {
                z = sandboxStatusStatus instanceof SandboxStatus.Unsupported;
                if (z) {
                    str = "These tools are not supported on this device. Do the task without them.";
                } else {
                    str = "The Linux environment is not ready yet (" + describe(sandboxStatusStatus) + "). Try again in a minute, or do the task without these tools.";
                }
                return fail("sandbox_unavailable", str, !z);
            }
            String strInvoke = this.workspace.invoke();
            try {
                c12981.L$0 = ready;
                c12981.label = 2;
                objAwaitReady = function5.invoke(this, strInvoke, ready, c12981);
                if (objAwaitReady == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ready2 = ready;
                toolExecutionFail = (ToolExecution) objAwaitReady;
                bool = this.lastNetwork;
                this.lastNetwork = Boxing.boxBoolean(ready2.getNetwork());
                if (bool != null) {
                }
                return toolExecutionFail;
            } catch (SandboxError e) {
                e = e;
                ready2 = ready;
                String code = e.getCode();
                message = e.getMessage();
                if (message == null) {
                    message = e.getCode();
                }
                toolExecutionFail = fail(code, message, e.getRecoverable());
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ready2 = (SandboxStatus.Ready) c12981.L$0;
                try {
                    ResultKt.throwOnFailure(objAwaitReady);
                    toolExecutionFail = (ToolExecution) objAwaitReady;
                } catch (SandboxError e2) {
                    e = e2;
                    String code2 = e.getCode();
                    message = e.getMessage();
                    if (message == null) {
                        message = e.getCode();
                    }
                    toolExecutionFail = fail(code2, message, e.getRecoverable());
                }
                bool = this.lastNetwork;
                this.lastNetwork = Boxing.boxBoolean(ready2.getNetwork());
                if (bool != null || Intrinsics.areEqual(bool, Boxing.boxBoolean(ready2.getNetwork()))) {
                    return toolExecutionFail;
                }
                return new ToolExecution(new JsonObject(MapsKt.plus(toolExecutionFail.getContent(), TuplesKt.to("networkNote", JsonElementKt.JsonPrimitive(ready2.getNetwork() ? "Network access for the sandbox was turned on since your last sandbox call." : "Network access for the sandbox was turned off since your last sandbox call; commands can no longer reach the internet.")))), null, toolExecutionFail.getChanged(), toolExecutionFail.getOutcome(), toolExecutionFail.getFrame(), toolExecutionFail.getImages(), toolExecutionFail.getRecord(), toolExecutionFail.getScreenElements(), null, null, null, 0L, null, null, 16130, null);
            }
            function5 = (Function4) c12981.L$0;
            ResultKt.throwOnFailure(objAwaitReady);
        }
        sandboxStatusStatus = (SandboxStatus) objAwaitReady;
        if (sandboxStatusStatus instanceof SandboxStatus.Ready) {
            ready = (SandboxStatus.Ready) sandboxStatusStatus;
        } else {
            ready = null;
        }
        if (ready == null) {
            z = sandboxStatusStatus instanceof SandboxStatus.Unsupported;
            if (z) {
                str = "These tools are not supported on this device. Do the task without them.";
            } else {
                str = "The Linux environment is not ready yet (" + describe(sandboxStatusStatus) + "). Try again in a minute, or do the task without these tools.";
            }
            return fail("sandbox_unavailable", str, !z);
        }
        String strInvoke2 = this.workspace.invoke();
        c12981.L$0 = ready;
        c12981.label = 2;
        objAwaitReady = function5.invoke(this, strInvoke2, ready, c12981);
        if (objAwaitReady == coroutine_suspended) {
            return coroutine_suspended;
        }
        ready2 = ready;
        toolExecutionFail = (ToolExecution) objAwaitReady;
        bool = this.lastNetwork;
        this.lastNetwork = Boxing.boxBoolean(ready2.getNetwork());
        if (bool != null) {
        }
        return toolExecutionFail;
    }

    public final boolean getFoldersAvailable() {
        return this.folderAccess && available() && this.sandbox.getFolderFiles() != null;
    }

    public final boolean getFolderImportAvailable() {
        return getFoldersAvailable() && this.folderFileImporter != null;
    }

    private final FolderFiles folders() throws SandboxError {
        FolderFiles folderFiles = this.sandbox.getFolderFiles();
        if (folderFiles != null) {
            if (!this.folderAccess || !available()) {
                folderFiles = null;
            }
            if (folderFiles != null) {
                return folderFiles;
            }
        }
        throw new SandboxError("folder_access_denied", "Folder access is unavailable for this task.", true);
    }

    public final Object searchFolders(DeviceFileSearchQuery deviceFileSearchQuery, Continuation<? super DeviceFileSearchResult> continuation) {
        return folders().search(deviceFileSearchQuery, continuation);
    }

    public final Object importFolderFile(String str, Continuation<? super DeviceFileImport> continuation) throws SandboxError {
        FolderFileImporter folderFileImporter = this.folderFileImporter;
        if (folderFileImporter != null) {
            if (!getFoldersAvailable()) {
                folderFileImporter = null;
            }
            if (folderFileImporter != null) {
                return folderFileImporter.importFile(str, this.workspace.invoke(), continuation);
            }
        }
        throw new SandboxError("folder_access_denied", "Folder import is unavailable for this task.", true);
    }

    public final ToolExecution listFolders$core(Args a) {
        Intrinsics.checkNotNullParameter(a, "a");
        final String strStr$default = Args.str$default(a, "path", 0, 4096, 2, null);
        final FolderPage list = folders().list(strStr$default);
        return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.listFolders$lambda$9(list, strStr$default, (JsonObjectBuilder) obj);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit listFolders$lambda$9(FolderPage folderPage, String str, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        List<FolderEntry> entries = folderPage.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (FolderEntry folderEntry : entries) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "path", folderEntry.getPath());
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", folderEntry.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder, "isDirectory", Boolean.valueOf(folderEntry.getDirectory()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "writable", Boolean.valueOf(folderEntry.getWritable()));
            Long size = folderEntry.getSize();
            if (size != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "size", Long.valueOf(size.longValue()));
            }
            String displayLocation = folderEntry.getDisplayLocation();
            if (displayLocation != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "displayLocation", displayLocation);
            }
            arrayList.add(jsonObjectBuilder.build());
        }
        okObj.put("entries", new JsonArray(arrayList));
        JsonElementBuildersKt.put(okObj, "truncated", Boolean.valueOf(folderPage.getTruncated()));
        if (folderPage.getEntries().isEmpty() && !folderPage.getTruncated() && (str == null || Intrinsics.areEqual(str, "/folders"))) {
            JsonElementBuildersKt.put(okObj, "hint", "To grant a folder, use Mika settings > Device folders.");
        }
        return Unit.INSTANCE;
    }

    private final ToolExecution readFolder(Args a, final String path) throws ArgError {
        final byte[] bArr = folders().read(path);
        Integer numM7932int = a.m7932int("offset", 0, Integer.MAX_VALUE);
        int iIntValue = numM7932int != null ? numM7932int.intValue() : 0;
        Integer numM7932int2 = a.m7932int("limit", 1, 262144);
        long j = iIntValue;
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr, RangesKt.coerceAtMost(iIntValue, bArr.length), (int) RangesKt.coerceAtMost(((long) (numM7932int2 != null ? numM7932int2.intValue() : 65536)) + j, bArr.length));
        int i = 0;
        if (iIntValue > 0) {
            while (i < 3 && i < bArrCopyOfRange.length && (bArrCopyOfRange[i] & 192) == 128) {
                i++;
            }
        }
        Pair<String, Integer> pairDecodeUtf8 = decodeUtf8(bArrCopyOfRange, i, ((long) bArrCopyOfRange.length) + j >= ((long) bArr.length));
        if (pairDecodeUtf8 != null) {
            final String strComponent1 = pairDecodeUtf8.component1();
            final long jIntValue = j + ((long) i) + ((long) pairDecodeUtf8.component2().intValue());
            final int i2 = iIntValue;
            return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SandboxTools.readFolder$lambda$10(path, bArr, i2, strComponent1, jIntValue, (JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        return notText(path, bArr.length, "application/octet-stream", "Only UTF-8 text is supported in granted folders.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readFolder$lambda$10(String str, byte[] bArr, int i, String str2, long j, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", str);
        JsonElementBuildersKt.put(okObj, "size", Integer.valueOf(bArr.length));
        JsonElementBuildersKt.put(okObj, "offset", Integer.valueOf(i));
        JsonElementBuildersKt.put(okObj, "content", str2);
        JsonElementBuildersKt.put(okObj, "sha256", FolderFiles.INSTANCE.hash(bArr));
        JsonElementBuildersKt.put(okObj, "eof", Boolean.valueOf(j >= ((long) bArr.length)));
        if (j < bArr.length) {
            JsonElementBuildersKt.put(okObj, "nextOffset", Long.valueOf(j));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ToolExecution writeFolder(Args a, final String path, final byte[] bytes, boolean append) {
        if (bytes.length > 1048576) {
            return fail$default(this, UploadStaging.FILE_TOO_LARGE, "Granted-folder text files are limited to 1 MiB.", false, 4, null);
        }
        if (decodeUtf8(bytes, 0, true) == null) {
            return fail$default(this, "not_text", "Only UTF-8 text is supported in granted folders.", false, 4, null);
        }
        final byte[] bArrWrite = folders().write(path, bytes, Args.str$default(a, "expectedSha256", 0, 64, 2, null), append);
        return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.writeFolder$lambda$11(path, bytes, bArrWrite, (JsonObjectBuilder) obj);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeFolder$lambda$11(String str, byte[] bArr, byte[] bArr2, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", str);
        JsonElementBuildersKt.put(okObj, "bytesWritten", Integer.valueOf(bArr.length));
        JsonElementBuildersKt.put(okObj, "size", Integer.valueOf(bArr2.length));
        JsonElementBuildersKt.put(okObj, "sha256", FolderFiles.INSTANCE.hash(bArr2));
        return Unit.INSTANCE;
    }

    private final String describe(SandboxStatus s) {
        if (s instanceof SandboxStatus.Unsupported) {
            return "not supported on this device: " + ((SandboxStatus.Unsupported) s).getReason();
        }
        if (Intrinsics.areEqual(s, SandboxStatus.NotInstalled.INSTANCE)) {
            return "not installed";
        }
        if (s instanceof SandboxStatus.Installing) {
            return "installing, " + ((SandboxStatus.Installing) s).getPercent() + "%";
        }
        if (s instanceof SandboxStatus.Broken) {
            return "broken: " + ((SandboxStatus.Broken) s).getReason();
        }
        if (s instanceof SandboxStatus.Ready) {
            return "ready";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ Object runCommand$core$default(SandboxTools sandboxTools, Args args, String str, String str2, SubActions subActions, ToolIndex toolIndex, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = SandboxGroupKt.SANDBOX;
        }
        return sandboxTools.runCommand$core(args, str, str2, (i & 8) != 0 ? null : subActions, (i & 16) != 0 ? null : toolIndex, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object runCommand$core(Args args, String str, String str2, SubActions subActions, ToolIndex toolIndex, Continuation<? super ToolExecution> continuation) throws ArgError {
        SandboxTools$runCommand$1 sandboxTools$runCommand$1;
        String str3;
        String str4;
        SandboxTools sandboxTools = this;
        if (continuation instanceof SandboxTools$runCommand$1) {
            sandboxTools$runCommand$1 = (SandboxTools$runCommand$1) continuation;
            if ((sandboxTools$runCommand$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$runCommand$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$runCommand$1 = new SandboxTools$runCommand$1(sandboxTools, continuation);
            }
        } else {
            sandboxTools$runCommand$1 = new SandboxTools$runCommand$1(sandboxTools, continuation);
        }
        Object objRunWithPhone = sandboxTools$runCommand$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = sandboxTools$runCommand$1.label;
        if (i != 0) {
            if (i == 1) {
                sandboxTools = (SandboxTools) sandboxTools$runCommand$1.L$1;
                String str5 = (String) sandboxTools$runCommand$1.L$0;
                ResultKt.throwOnFailure(objRunWithPhone);
                str4 = str5;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRunWithPhone);
            }
        }
        ResultKt.throwOnFailure(objRunWithPhone);
        String strStr$default = Args.str$default(args, "command", 0, 20000, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        Integer numM7932int = args.m7932int("timeoutSec", 1, 600);
        int iIntValue = numM7932int != null ? numM7932int.intValue() : 60;
        String strStr$default2 = Args.str$default(args, "cwd", 0, 1000, 2, null);
        if (strStr$default2 != null) {
            String strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, strStr$default2, null, 2, null);
            if (strNormalize$default != null) {
                if (!SandboxPaths.INSTANCE.isWritable(strNormalize$default)) {
                    strNormalize$default = null;
                }
                if (strNormalize$default != null) {
                    String strTrimStart = StringsKt.trimStart(StringsKt.removePrefix(strNormalize$default, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX);
                    if (strTrimStart.length() == 0) {
                        strTrimStart = null;
                    }
                    str3 = strTrimStart;
                }
            }
            return outside();
        }
        str3 = null;
        ToolExecution toolExecutionStorageLow = storageLow();
        if (toolExecutionStorageLow != null) {
            return toolExecutionStorageLow;
        }
        sandboxTools.onCommand.invoke(strStr$default);
        Function1<String, Unit> function1 = sandboxTools.onProgress;
        PhoneCommandHandler phoneCommandHandlerPhoneHandler = sandboxTools.phoneHandler(str2, subActions, toolIndex);
        str4 = str;
        sandboxTools$runCommand$1.L$0 = str4;
        sandboxTools$runCommand$1.L$1 = sandboxTools;
        sandboxTools$runCommand$1.label = 1;
        objRunWithPhone = sandboxTools.sandbox.runWithPhone(str, CollectionsKt.listOf((Object[]) new String[]{"/bin/sh", "-lc", strStr$default}), str3, ((long) iIntValue) * 1000, function1, phoneCommandHandlerPhoneHandler, sandboxTools$runCommand$1);
        if (objRunWithPhone == coroutine_suspended) {
            return coroutine_suspended;
        }
        sandboxTools$runCommand$1.L$0 = null;
        sandboxTools$runCommand$1.L$1 = null;
        sandboxTools$runCommand$1.label = 2;
        objRunWithPhone = sandboxTools.commandResult((CommandResult) objRunWithPhone, str4, sandboxTools$runCommand$1);
        return objRunWithPhone == coroutine_suspended ? coroutine_suspended : objRunWithPhone;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:82:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:84:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:87:0x034b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x034c  */
    /* JADX WARN: Code duplicated, block: B:91:0x035d A[RETURN] */
    public final Object runScript$core(Args args, String str, boolean z, String str2, SubActions subActions, ToolIndex toolIndex, Continuation<? super ToolExecution> continuation) throws ArgError {
        SandboxTools$runScript$1 sandboxTools$runScript$1;
        List<String> listScriptArgs;
        String strRemovePrefix;
        String str3;
        SubActions subActions2;
        ToolIndex toolIndex2;
        boolean z2;
        String str4;
        int i;
        String str5;
        String str6;
        String str7;
        String str8;
        Object obj;
        Object next;
        String str9;
        SubActions subActions3;
        List<String> list;
        ToolIndex toolIndex3;
        String str10;
        String str11;
        String str12;
        Function1<String, Unit> function1;
        String str13;
        SandboxTools sandboxTools = this;
        if (continuation instanceof SandboxTools$runScript$1) {
            sandboxTools$runScript$1 = (SandboxTools$runScript$1) continuation;
            if ((sandboxTools$runScript$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$runScript$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$runScript$1 = new SandboxTools$runScript$1(sandboxTools, continuation);
            }
        } else {
            sandboxTools$runScript$1 = new SandboxTools$runScript$1(sandboxTools, continuation);
        }
        Object objRunWithPhone = sandboxTools$runScript$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sandboxTools$runScript$1.label;
        String str14 = "/";
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRunWithPhone);
            String strStr$default = Args.str$default(args, TaskService.EXTRA_SOURCE, 0, 300, 2, null);
            Intrinsics.checkNotNull(strStr$default);
            String strStr$default2 = Args.str$default(args, "script", 0, 500, 2, null);
            Intrinsics.checkNotNull(strStr$default2);
            listScriptArgs = sandboxTools.scriptArgs((JsonElement) args.getO().get("args"));
            Integer numM7932int = args.m7932int("timeoutSec", 1, 600);
            int iIntValue = numM7932int != null ? numM7932int.intValue() : 60;
            String strNormalize = SandboxPaths.INSTANCE.normalize(strStr$default, SandboxPaths.SKILLS);
            if (strNormalize != null) {
                if (!StringsKt.startsWith$default(strNormalize, "/opt/mika/skills/", false, 2, (Object) null)) {
                    strNormalize = null;
                }
                if (strNormalize != null) {
                    String strNormalize2 = SandboxPaths.INSTANCE.normalize(strStr$default2, strNormalize);
                    if (strNormalize2 != null) {
                        if (!StringsKt.startsWith$default(strNormalize2, strNormalize + "/", false, 2, (Object) null)) {
                            strNormalize2 = null;
                        }
                        if (strNormalize2 != null) {
                            strRemovePrefix = StringsKt.removePrefix(strNormalize, (CharSequence) "/opt/mika/skills/");
                            String strRemovePrefix2 = StringsKt.removePrefix(strNormalize2, (CharSequence) (strNormalize + "/"));
                            String strInterpreterFor = ScriptManifest.INSTANCE.interpreterFor(strRemovePrefix2);
                            if (strInterpreterFor == null) {
                                return sandboxTools.unavailable("only .py, .mjs, .js and .sh scripts can be run.");
                            }
                            SandboxPort sandboxPort = sandboxTools.sandbox;
                            sandboxTools$runScript$1.L$0 = str;
                            str3 = str2;
                            sandboxTools$runScript$1.L$1 = str3;
                            subActions2 = subActions;
                            sandboxTools$runScript$1.L$2 = subActions2;
                            toolIndex2 = toolIndex;
                            sandboxTools$runScript$1.L$3 = toolIndex2;
                            sandboxTools$runScript$1.L$4 = listScriptArgs;
                            sandboxTools$runScript$1.L$5 = strNormalize2;
                            sandboxTools$runScript$1.L$6 = strRemovePrefix;
                            sandboxTools$runScript$1.L$7 = strRemovePrefix2;
                            sandboxTools$runScript$1.L$8 = strInterpreterFor;
                            z2 = z;
                            sandboxTools$runScript$1.Z$0 = z2;
                            sandboxTools$runScript$1.I$0 = iIntValue;
                            sandboxTools$runScript$1.label = 1;
                            if (sandboxPort.prepare(sandboxTools$runScript$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str4 = strNormalize2;
                            i = iIntValue;
                            str5 = strInterpreterFor;
                            str6 = str;
                            str7 = strRemovePrefix2;
                        }
                    }
                    return sandboxTools.unavailable("script must be a path inside the source directory, e.g. scripts/tool.py.");
                }
            }
            return sandboxTools.unavailable("source must be a directory under /opt/mika/skills, e.g. skills/documents.");
        }
        if (i2 == 1) {
            i = sandboxTools$runScript$1.I$0;
            boolean z3 = sandboxTools$runScript$1.Z$0;
            String str15 = (String) sandboxTools$runScript$1.L$8;
            String str16 = (String) sandboxTools$runScript$1.L$7;
            String str17 = (String) sandboxTools$runScript$1.L$6;
            String str18 = (String) sandboxTools$runScript$1.L$5;
            List<String> list2 = (List) sandboxTools$runScript$1.L$4;
            ToolIndex toolIndex4 = (ToolIndex) sandboxTools$runScript$1.L$3;
            SubActions subActions4 = (SubActions) sandboxTools$runScript$1.L$2;
            String str19 = (String) sandboxTools$runScript$1.L$1;
            str6 = (String) sandboxTools$runScript$1.L$0;
            ResultKt.throwOnFailure(objRunWithPhone);
            str4 = str18;
            str7 = str16;
            strRemovePrefix = str17;
            str5 = str15;
            z2 = z3;
            listScriptArgs = list2;
            str3 = str19;
            toolIndex2 = toolIndex4;
            subActions2 = subActions4;
        } else if (i2 == 2) {
            i = sandboxTools$runScript$1.I$0;
            str5 = (String) sandboxTools$runScript$1.L$8;
            str7 = (String) sandboxTools$runScript$1.L$7;
            str11 = (String) sandboxTools$runScript$1.L$6;
            str9 = (String) sandboxTools$runScript$1.L$5;
            list = (List) sandboxTools$runScript$1.L$4;
            toolIndex3 = (ToolIndex) sandboxTools$runScript$1.L$3;
            subActions3 = (SubActions) sandboxTools$runScript$1.L$2;
            str12 = (String) sandboxTools$runScript$1.L$1;
            str10 = (String) sandboxTools$runScript$1.L$0;
            ResultKt.throwOnFailure(objRunWithPhone);
            str8 = "/";
            if (!((Boolean) objRunWithPhone).booleanValue()) {
                return sandboxTools.unavailable(str7 + " differs from the copy that comes with Mika and could not be restored, so it was not run.");
            }
            function1 = sandboxTools.onScript;
            if (function1 == null) {
                function1 = sandboxTools.onCommand;
            }
            List<String> list3 = list;
            function1.invoke(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(str11 + str8 + str7), (Iterable) list3), StringUtils.SPACE, null, null, 0, null, null, 62, null));
            Function1<String, Unit> function2 = sandboxTools.onProgress;
            PhoneCommandHandler phoneCommandHandlerPhoneHandler = sandboxTools.phoneHandler(str12, subActions3, toolIndex3);
            sandboxTools$runScript$1.L$0 = str10;
            sandboxTools$runScript$1.L$1 = sandboxTools;
            sandboxTools$runScript$1.L$2 = null;
            sandboxTools$runScript$1.L$3 = null;
            sandboxTools$runScript$1.L$4 = null;
            sandboxTools$runScript$1.L$5 = null;
            sandboxTools$runScript$1.L$6 = null;
            sandboxTools$runScript$1.L$7 = null;
            sandboxTools$runScript$1.L$8 = null;
            sandboxTools$runScript$1.label = 3;
            objRunWithPhone = sandboxTools.sandbox.runWithPhone(str10, CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{str5, str9}), (Iterable) list3), null, ((long) i) * 1000, function2, phoneCommandHandlerPhoneHandler, sandboxTools$runScript$1);
            if (objRunWithPhone == coroutine_suspended) {
                return coroutine_suspended;
            }
            str13 = str10;
            sandboxTools$runScript$1.L$0 = null;
            sandboxTools$runScript$1.L$1 = null;
            sandboxTools$runScript$1.label = 4;
            objRunWithPhone = sandboxTools.commandResult((CommandResult) objRunWithPhone, str13, sandboxTools$runScript$1);
            if (objRunWithPhone == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 3) {
            sandboxTools = (SandboxTools) sandboxTools$runScript$1.L$1;
            str13 = (String) sandboxTools$runScript$1.L$0;
            ResultKt.throwOnFailure(objRunWithPhone);
            sandboxTools$runScript$1.L$0 = null;
            sandboxTools$runScript$1.L$1 = null;
            sandboxTools$runScript$1.label = 4;
            objRunWithPhone = sandboxTools.commandResult((CommandResult) objRunWithPhone, str13, sandboxTools$runScript$1);
            if (objRunWithPhone == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRunWithPhone);
        }
        return objRunWithPhone;
        Iterator it = sandboxTools.sandbox.scriptManifest(strRemovePrefix).iterator();
        while (true) {
            if (!it.hasNext()) {
                str8 = str14;
                obj = coroutine_suspended;
                next = null;
                break;
            }
            next = it.next();
            ScriptEntry scriptEntry = (ScriptEntry) next;
            Iterator it2 = it;
            if (Intrinsics.areEqual(scriptEntry.getFile(), str7)) {
                str8 = str14;
                obj = coroutine_suspended;
                break;
            }
            String file = scriptEntry.getFile();
            str8 = str14;
            obj = coroutine_suspended;
            if (Intrinsics.areEqual("scripts/" + file, str7)) {
                break;
            }
            it = it2;
            str14 = str8;
            coroutine_suspended = obj;
        }
        ScriptEntry scriptEntry2 = (ScriptEntry) next;
        if (scriptEntry2 == null) {
            return sandboxTools.unavailable(str7 + " is not listed as a runnable script of " + strRemovePrefix + " (knowledge_read or skill_read lists its scripts).");
        }
        Pair<Boolean, String> pairEffectiveRunnable = ScriptManifest.INSTANCE.effectiveRunnable(scriptEntry2, z2);
        boolean zBooleanValue = pairEffectiveRunnable.component1().booleanValue();
        String strComponent2 = pairEffectiveRunnable.component2();
        if (!zBooleanValue) {
            return sandboxTools.unavailable(str7 + " is not runnable now: " + strComponent2 + ".");
        }
        File fileHostPath = sandboxTools.sandbox.hostPath(str6, str4, false);
        if (fileHostPath == null || !fileHostPath.isFile()) {
            return sandboxTools.unavailable(str7 + " is missing from the source directory.");
        }
        ToolExecution toolExecutionStorageLow = storageLow();
        if (toolExecutionStorageLow != null) {
            return toolExecutionStorageLow;
        }
        SandboxPort sandboxPort2 = sandboxTools.sandbox;
        sandboxTools$runScript$1.L$0 = str6;
        sandboxTools$runScript$1.L$1 = str3;
        sandboxTools$runScript$1.L$2 = subActions2;
        sandboxTools$runScript$1.L$3 = toolIndex2;
        sandboxTools$runScript$1.L$4 = listScriptArgs;
        sandboxTools$runScript$1.L$5 = str4;
        sandboxTools$runScript$1.L$6 = strRemovePrefix;
        sandboxTools$runScript$1.L$7 = str7;
        sandboxTools$runScript$1.L$8 = str5;
        sandboxTools$runScript$1.I$0 = i;
        sandboxTools$runScript$1.label = 2;
        Object objVerifyScript = sandboxPort2.verifyScript(strRemovePrefix, str7, sandboxTools$runScript$1);
        coroutine_suspended = obj;
        if (objVerifyScript == coroutine_suspended) {
            return coroutine_suspended;
        }
        str9 = str4;
        objRunWithPhone = objVerifyScript;
        subActions3 = subActions2;
        list = listScriptArgs;
        toolIndex3 = toolIndex2;
        str10 = str6;
        String str20 = str3;
        str11 = strRemovePrefix;
        str12 = str20;
        if (!((Boolean) objRunWithPhone).booleanValue()) {
            return sandboxTools.unavailable(str7 + " differs from the copy that comes with Mika and could not be restored, so it was not run.");
        }
        function1 = sandboxTools.onScript;
        if (function1 == null) {
            function1 = sandboxTools.onCommand;
        }
        List<String> list4 = list;
        function1.invoke(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(str11 + str8 + str7), (Iterable) list4), StringUtils.SPACE, null, null, 0, null, null, 62, null));
        Function1<String, Unit> function3 = sandboxTools.onProgress;
        PhoneCommandHandler phoneCommandHandlerPhoneHandler2 = sandboxTools.phoneHandler(str12, subActions3, toolIndex3);
        sandboxTools$runScript$1.L$0 = str10;
        sandboxTools$runScript$1.L$1 = sandboxTools;
        sandboxTools$runScript$1.L$2 = null;
        sandboxTools$runScript$1.L$3 = null;
        sandboxTools$runScript$1.L$4 = null;
        sandboxTools$runScript$1.L$5 = null;
        sandboxTools$runScript$1.L$6 = null;
        sandboxTools$runScript$1.L$7 = null;
        sandboxTools$runScript$1.L$8 = null;
        sandboxTools$runScript$1.label = 3;
        objRunWithPhone = sandboxTools.sandbox.runWithPhone(str10, CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{str5, str9}), (Iterable) list4), null, ((long) i) * 1000, function3, phoneCommandHandlerPhoneHandler2, sandboxTools$runScript$1);
        if (objRunWithPhone == coroutine_suspended) {
            return coroutine_suspended;
        }
        str13 = str10;
        sandboxTools$runScript$1.L$0 = null;
        sandboxTools$runScript$1.L$1 = null;
        sandboxTools$runScript$1.label = 4;
        objRunWithPhone = sandboxTools.commandResult((CommandResult) objRunWithPhone, str13, sandboxTools$runScript$1);
        if (objRunWithPhone == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objRunWithPhone;
    }

    private final PhoneCommandHandler phoneHandler(String callId, SubActions sub, ToolIndex tools) {
        if (sub != null) {
            return new SandboxTools$phoneHandler$1$1(tools, sub, callId, new AtomicInteger());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<String> scriptArgs(JsonElement v) throws ArgError {
        if (v == 0 || (v instanceof JsonNull)) {
            return CollectionsKt.emptyList();
        }
        if (!(v instanceof JsonArray)) {
            throw new ArgError("args", "must be an array of strings");
        }
        if (((JsonArray) v).size() > 50) {
            throw new ArgError("args", "must have at most 50 items");
        }
        Iterable<JsonElement> iterable = (Iterable) v;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (JsonElement jsonElement : iterable) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null || !jsonPrimitive.getIsString() || jsonPrimitive.getContent().length() > 10000) {
                throw new ArgError("args", "items must be strings up to 10000 characters");
            }
            arrayList.add(jsonPrimitive.getContent());
        }
        return arrayList;
    }

    private final ToolExecution storageLow() {
        if (this.sandbox.freeBytes() < 524288000) {
            return fail("storage_low", "The phone has less than 500 MB free, so sandbox commands are refused. Tell the user to free up space.", false);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:58:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    /* JADX WARN: Code duplicated, block: B:70:0x018f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0192  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object commandResult(CommandResult commandResult, String str, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        int i;
        String str3;
        Throwable th;
        Object objM9749constructorimpl;
        String str4;
        String str5;
        String str6;
        List listListOfNotNull;
        JsonObjectBuilder jsonObjectBuilder;
        boolean z;
        String str7;
        CommandResult commandResult2 = commandResult;
        String str8 = str;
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
        Object objShared = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objShared);
            Pair pairClip$default = OutputClip.clip$default(OutputClip.INSTANCE, commandResult.getOutput(), 0, 0, 6, null);
            str2 = (String) pairClip$default.component1();
            boolean zBooleanValue = ((Boolean) pairClip$default.component2()).booleanValue();
            i = (zBooleanValue || commandResult.getDroppedBytes() > 0) ? 1 : 0;
            if (zBooleanValue) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SandboxTools sandboxTools = this;
                    SandboxTree tree = this.sandbox.getTree();
                    SandboxTools$commandResult$full$1$1 sandboxTools$commandResult$full$1$1 = new SandboxTools$commandResult$full$1$1(this, str8, commandResult2, null);
                    anonymousClass1.L$0 = commandResult2;
                    anonymousClass1.L$1 = str8;
                    anonymousClass1.L$2 = str2;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 1;
                    objShared = tree.shared(sandboxTools$commandResult$full$1$1, anonymousClass1);
                    if (objShared == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                str3 = null;
            }
            String[] strArr = new String[5];
            if (commandResult2.getTimedOut()) {
                str4 = "The command hit its time limit and was stopped. Use a larger timeoutSec (up to 600) or do less per command.";
            } else {
                str4 = null;
            }
            strArr[0] = str4;
            if (commandResult2.getKilledBySystem()) {
                str5 = "Killed by the system (out of memory): the system killed the command, most likely for lack of memory. Use a lighter approach (smaller inputs, process in parts).";
            } else {
                str5 = null;
            }
            strArr[1] = str5;
            if (str3 != null) {
                str6 = "The output was clipped to its head and tail. The full output is in fullOutputPath; read it with read_file (offset/limit).";
            } else {
                str6 = null;
            }
            strArr[2] = str6;
            strArr[3] = commandResult2.getDroppedBytes() > 0 ? "Only the first 1 MB of output was kept. Write large output to a file instead of printing it." : null;
            strArr[4] = workspaceHint(str8);
            listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
            jsonObjectBuilder = new JsonObjectBuilder();
            if (commandResult2.getExitCode() == 0 || commandResult2.getTimedOut()) {
                z = false;
            } else {
                z = true;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(z));
            JsonElementBuildersKt.put(jsonObjectBuilder, "exitCode", Boxing.boxInt(commandResult2.getExitCode()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "timedOut", Boxing.boxBoolean(commandResult2.getTimedOut()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "killedBySystem", Boxing.boxBoolean(commandResult2.getKilledBySystem()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "durationMs", Boxing.boxLong(commandResult2.getDurationMs()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "output", str2);
            JsonElementBuildersKt.put(jsonObjectBuilder, "outputTruncated", Boxing.boxBoolean(i != 0));
            if (str3 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "fullOutputPath", str3);
            }
            if (commandResult2.getDroppedBytes() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "droppedBytes", Boxing.boxLong(commandResult2.getDroppedBytes()));
            }
            if (commandResult2.getNetwork()) {
                str7 = "on";
            } else {
                str7 = "off";
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "network", str7);
            if (!listListOfNotNull.isEmpty()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "hint", CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null));
            }
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i3 = anonymousClass1.I$0;
        String str9 = (String) anonymousClass1.L$2;
        String str10 = (String) anonymousClass1.L$1;
        CommandResult commandResult3 = (CommandResult) anonymousClass1.L$0;
        try {
            ResultKt.throwOnFailure(objShared);
            i = i3;
            str2 = str9;
            commandResult2 = commandResult3;
            str8 = str10;
        } catch (Throwable th3) {
            th = th3;
            i = i3;
            str2 = str9;
            commandResult2 = commandResult3;
            str8 = str10;
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        objM9749constructorimpl = Result.m9749constructorimpl((String) objShared);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        str3 = (String) objM9749constructorimpl;
        String[] strArr2 = new String[5];
        if (commandResult2.getTimedOut()) {
            str4 = "The command hit its time limit and was stopped. Use a larger timeoutSec (up to 600) or do less per command.";
        } else {
            str4 = null;
        }
        strArr2[0] = str4;
        if (commandResult2.getKilledBySystem()) {
            str5 = "Killed by the system (out of memory): the system killed the command, most likely for lack of memory. Use a lighter approach (smaller inputs, process in parts).";
        } else {
            str5 = null;
        }
        strArr2[1] = str5;
        if (str3 != null) {
            str6 = "The output was clipped to its head and tail. The full output is in fullOutputPath; read it with read_file (offset/limit).";
        } else {
            str6 = null;
        }
        strArr2[2] = str6;
        strArr2[3] = commandResult2.getDroppedBytes() > 0 ? "Only the first 1 MB of output was kept. Write large output to a file instead of printing it." : null;
        strArr2[4] = workspaceHint(str8);
        listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr2);
        jsonObjectBuilder = new JsonObjectBuilder();
        if (commandResult2.getExitCode() == 0) {
            z = false;
        } else {
            z = false;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(z));
        JsonElementBuildersKt.put(jsonObjectBuilder, "exitCode", Boxing.boxInt(commandResult2.getExitCode()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "timedOut", Boxing.boxBoolean(commandResult2.getTimedOut()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "killedBySystem", Boxing.boxBoolean(commandResult2.getKilledBySystem()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "durationMs", Boxing.boxLong(commandResult2.getDurationMs()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "output", str2);
        JsonElementBuildersKt.put(jsonObjectBuilder, "outputTruncated", Boxing.boxBoolean(i != 0));
        if (str3 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "fullOutputPath", str3);
        }
        if (commandResult2.getDroppedBytes() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "droppedBytes", Boxing.boxLong(commandResult2.getDroppedBytes()));
        }
        if (commandResult2.getNetwork()) {
            str7 = "on";
        } else {
            str7 = "off";
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "network", str7);
        if (!listListOfNotNull.isEmpty()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "hint", CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null));
        }
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    private final String workspaceHint(String ws) {
        if (this.sandbox.workspaceBytes(ws) > 2147483648L) {
            return "The workspace uses more than 2 GB; delete files you no longer need (over 4 GB, writing is refused).";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SandboxTools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/SandboxTools$Target;", "", "path", "", "root", "Ljava/io/File;", "rel", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getRoot", "()Ljava/io/File;", "getRel", "host", "getHost", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Target {
        private final String path;
        private final String rel;
        private final File root;

        public Target(String path, File root, String rel) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(rel, "rel");
            this.path = path;
            this.root = root;
            this.rel = rel;
        }

        public final String getPath() {
            return this.path;
        }

        public final String getRel() {
            return this.rel;
        }

        public final File getRoot() {
            return this.root;
        }

        public final File getHost() {
            return this.rel.length() == 0 ? this.root : new File(this.root, this.rel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Target resolve(String ws, String raw, boolean write) {
        Pair<File, String> pairHostRoot;
        String strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, raw, null, 2, null);
        if (strNormalize$default == null) {
            return null;
        }
        if ((write && !SandboxPaths.INSTANCE.isWritable(strNormalize$default)) || this.sandbox.hostPath(ws, strNormalize$default, write) == null || (pairHostRoot = this.sandbox.hostRoot(ws, strNormalize$default, write)) == null) {
            return null;
        }
        return new Target(strNormalize$default, pairHostRoot.component1(), pairHostRoot.component2());
    }

    private final ToolExecution refused(String path, SandboxError e) {
        String code = e.getCode();
        int iHashCode = code.hashCode();
        if (iHashCode != -1616653946) {
            if (iHashCode != -784629535) {
                if (iHashCode == -690733037 && code.equals(WorkspaceFileGate.FILE_NOT_FOUND)) {
                    return fail$default(this, e.getCode(), path + " does not exist.", false, 4, null);
                }
            } else if (code.equals(WorkspaceFileGate.OUTSIDE)) {
                return outside();
            }
        } else if (code.equals(WorkspaceFileGate.NOT_A_FILE)) {
            return fail$default(this, e.getCode(), path + " is not a regular file (a directory, link or special file); list directories with run_command (ls). " + e.getMessage(), false, 4, null);
        }
        return fail(e.getCode(), path + ": " + e.getMessage(), e.getRecoverable());
    }

    public final ToolExecution readFile$core(Args a, String ws) throws IOException, ArgError {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(ws, "ws");
        String strStr$default = Args.str$default(a, "path", 0, 4096, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        if (FolderFiles.INSTANCE.owns(strStr$default)) {
            return readFolder(a, strStr$default);
        }
        Target targetResolve = resolve(ws, strStr$default, false);
        if (targetResolve == null) {
            return outside();
        }
        Integer numM7932int = a.m7932int("offset", 0, Integer.MAX_VALUE);
        int iIntValue = numM7932int != null ? numM7932int.intValue() : 0;
        Integer numM7932int2 = a.m7932int("limit", 1, 262144);
        int iIntValue2 = numM7932int2 != null ? numM7932int2.intValue() : 65536;
        try {
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.sandbox.getFiles(), targetResolve.getRoot(), targetResolve.getRel(), null, 4, null);
            GatedFile gatedFile = gatedFileOpenRead$default;
            try {
                ToolExecution opened = readOpened(targetResolve.getPath(), gatedFileOpenRead$default, iIntValue, iIntValue2);
                CloseableKt.closeFinally(gatedFile, null);
                return opened;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFile, th);
                    throw th2;
                }
            }
        } catch (SandboxError e) {
            return refused(targetResolve.getPath(), e);
        }
    }

    public final ToolExecution readImage$core(Args a, String ws) throws IOException {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(ws, "ws");
        String strStr$default = Args.str$default(a, "path", 0, 4096, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        Target targetResolve = resolve(ws, strStr$default, false);
        if (targetResolve == null) {
            return outside();
        }
        try {
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.sandbox.getFiles(), targetResolve.getRoot(), targetResolve.getRel(), null, 4, null);
            try {
                ToolExecution imageOpened = readImageOpened(targetResolve.getPath(), gatedFileOpenRead$default);
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                return imageOpened;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        } catch (SandboxError e) {
            return refused(targetResolve.getPath(), e);
        }
    }

    private final ToolExecution readImageOpened(final String path, GatedFile g) {
        final long size = g.getSize();
        String lowerCase = StringsKt.substringAfterLast(g.getName(), '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        final String str = (String) SandboxToolsKt.IMAGE_TYPES.get(lowerCase);
        if (str == null) {
            String str2 = (String) SandboxToolsKt.KNOWN_TYPES.get(lowerCase);
            if (str2 == null) {
                str2 = "application/octet-stream";
            }
            return notText(path, size, str2, "This file is not an image (png/jpg/webp).");
        }
        if (size > 5242880) {
            return fail$default(this, UploadStaging.FILE_TOO_LARGE, path + " is " + (size / 1048576) + " MB; images over 5 MB are not viewed. Make a smaller copy first.", false, 4, null);
        }
        return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.readImageOpened$lambda$31(path, size, str, (JsonObjectBuilder) obj);
            }
        }), g.read(0L, (int) size), null, null, null, null, null, null, null, null, null, 0L, null, null, 16380, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readImageOpened$lambda$31(String str, long j, String str2, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", str);
        JsonElementBuildersKt.put(okObj, "size", Long.valueOf(j));
        JsonElementBuildersKt.put(okObj, "type", str2);
        return Unit.INSTANCE;
    }

    private final ToolExecution readOpened(final String path, GatedFile g, final int offset, int limit) {
        final long size = g.getSize();
        String lowerCase = StringsKt.substringAfterLast(g.getName(), '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        final String str = (String) SandboxToolsKt.IMAGE_TYPES.get(lowerCase);
        if (str != null) {
            if (!this.visionEnabled) {
                return notText(path, size, str, "This is an image, and the current model cannot view images.");
            }
            if (size > 5242880) {
                return fail$default(this, UploadStaging.FILE_TOO_LARGE, path + " is " + (size / 1048576) + " MB; images over 5 MB are not returned. Make a smaller copy first.", false, 4, null);
            }
            return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SandboxTools.readOpened$lambda$33$lambda$32(path, size, str, (JsonObjectBuilder) obj);
                }
            }), g.read(0L, (int) size), null, null, null, null, null, null, null, null, null, 0L, null, null, 16380, null);
        }
        long j = offset;
        byte[] bArr = j >= size ? new byte[0] : g.read(j, (int) Math.min(limit, size - j));
        int i = 0;
        if (offset > 0) {
            while (i < 3 && i < bArr.length && (bArr[i] & 192) == 128) {
                i++;
            }
        }
        Pair<String, Integer> pairDecodeUtf8 = decodeUtf8(bArr, i, ((long) (bArr.length + offset)) >= size);
        if (pairDecodeUtf8 == null) {
            String str2 = (String) SandboxToolsKt.KNOWN_TYPES.get(lowerCase);
            if (str2 == null) {
                str2 = "application/octet-stream";
            }
            return notText(path, size, str2, "This file is not UTF-8 text.");
        }
        final String strComponent1 = pairDecodeUtf8.component1();
        final int iIntValue = i + offset + pairDecodeUtf8.component2().intValue();
        return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.readOpened$lambda$34(path, size, offset, strComponent1, iIntValue, (JsonObjectBuilder) obj);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readOpened$lambda$33$lambda$32(String str, long j, String str2, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", str);
        JsonElementBuildersKt.put(okObj, "size", Long.valueOf(j));
        JsonElementBuildersKt.put(okObj, "type", str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readOpened$lambda$34(String str, long j, int i, String str2, int i2, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", str);
        JsonElementBuildersKt.put(okObj, "size", Long.valueOf(j));
        JsonElementBuildersKt.put(okObj, "offset", Integer.valueOf(i));
        JsonElementBuildersKt.put(okObj, "content", str2);
        long j2 = i2;
        JsonElementBuildersKt.put(okObj, "eof", Boolean.valueOf(j2 >= j));
        if (j2 < j) {
            JsonElementBuildersKt.put(okObj, "nextOffset", Integer.valueOf(i2));
        }
        return Unit.INSTANCE;
    }

    private final Pair<String, Integer> decodeUtf8(byte[] bytes, int from, boolean eof) {
        CharsetDecoder charsetDecoderOnUnmappableCharacter = Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes, from, bytes.length - from);
        CharBuffer charBufferAllocate = CharBuffer.allocate(bytes.length);
        if (charsetDecoderOnUnmappableCharacter.decode(byteBufferWrap, charBufferAllocate, eof).isError()) {
            return null;
        }
        if (eof && (charsetDecoderOnUnmappableCharacter.flush(charBufferAllocate).isError() || byteBufferWrap.hasRemaining())) {
            return null;
        }
        charBufferAllocate.flip();
        String string = charBufferAllocate.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt.contains$default((CharSequence) string, (char) 0, false, 2, (Object) null)) {
            return null;
        }
        return TuplesKt.to(string, Integer.valueOf(byteBufferWrap.position() - from));
    }

    public final ToolExecution writeFile$core(Args a, String ws) throws Exception {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(ws, "ws");
        String strStr$default = Args.str$default(a, "path", 0, 4096, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        String strStr$default2 = Args.str$default(a, "content", 0, 0, 4, null);
        Intrinsics.checkNotNull(strStr$default2);
        final byte[] bytes = strStr$default2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        boolean zBool = a.bool("append", false);
        if (FolderFiles.INSTANCE.owns(strStr$default)) {
            return writeFolder(a, strStr$default, bytes, zBool);
        }
        Target targetResolve = resolve(ws, strStr$default, true);
        if (targetResolve == null) {
            return outside();
        }
        final String path = targetResolve.getPath();
        if (bytes.length > 1048576) {
            return fail$default(this, UploadStaging.FILE_TOO_LARGE, "content is " + bytes.length + " bytes; at most 1 MB per write. Write in parts with append.", false, 4, null);
        }
        if (this.sandbox.workspaceBytes(ws) > 4294967296L) {
            return fail("storage_low", "The workspace uses more than 4 GB, so writing is refused. Delete files you no longer need.", false);
        }
        try {
            GatedFile gatedFileOpenWrite = this.sandbox.getFiles().openWrite(targetResolve.getRoot(), targetResolve.getRel(), zBool);
            try {
                GatedFile gatedFile = gatedFileOpenWrite;
                gatedFile.write(bytes);
                final long jCurrentSize = gatedFile.currentSize();
                CloseableKt.closeFinally(gatedFileOpenWrite, null);
                final String strWorkspaceHint = workspaceHint(ws);
                return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.writeFile$lambda$37(path, bytes, jCurrentSize, strWorkspaceHint, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenWrite, th);
                    throw th2;
                }
            }
        } catch (SandboxError e) {
            if (!Intrinsics.areEqual(e.getCode(), WorkspaceFileGate.NOT_A_FILE)) {
                return refused(path, e);
            }
            return fail$default(this, e.getCode(), path + " exists and is not a regular file (a directory, link or special file). " + e.getMessage(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeFile$lambda$37(String str, byte[] bArr, long j, String str2, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", str);
        JsonElementBuildersKt.put(okObj, "bytesWritten", Integer.valueOf(bArr.length));
        JsonElementBuildersKt.put(okObj, "size", Long.valueOf(j));
        if (str2 != null) {
            JsonElementBuildersKt.put(okObj, "hint", str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0313  */
    /* JADX WARN: Code duplicated, block: B:112:0x031c A[PHI: r3 r18 r19 r21 r25 r26 r27
  0x031c: PHI (r3v13 java.util.stream.Stream<java.nio.file.Path>) = 
  (r3v12 java.util.stream.Stream<java.nio.file.Path>)
  (r3v23 java.util.stream.Stream<java.nio.file.Path>)
  (r3v23 java.util.stream.Stream<java.nio.file.Path>)
 binds: [B:111:0x0319, B:68:0x0258, B:74:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r18v3 int) = (r18v1 int), (r18v8 int), (r18v8 int) binds: [B:111:0x0319, B:68:0x0258, B:74:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r19v3 long) = (r19v1 long), (r19v7 long), (r19v7 long) binds: [B:111:0x0319, B:68:0x0258, B:74:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r21v7 kotlin.Pair) = (r21v6 kotlin.Pair), (r21v16 kotlin.Pair), (r21v16 kotlin.Pair) binds: [B:111:0x0319, B:68:0x0258, B:74:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r25v3 com.wangzan101.mika.core.cap.sandbox.SandboxTools$Target) = 
  (r3v9 com.wangzan101.mika.core.cap.sandbox.SandboxTools$Target)
  (r25v10 com.wangzan101.mika.core.cap.sandbox.SandboxTools$Target)
  (r25v10 com.wangzan101.mika.core.cap.sandbox.SandboxTools$Target)
 binds: [B:111:0x0319, B:68:0x0258, B:74:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r26v2 java.util.Iterator<java.nio.file.Path>) = 
  (r26v1 java.util.Iterator<java.nio.file.Path>)
  (r9v8 java.util.Iterator<java.nio.file.Path>)
  (r9v8 java.util.Iterator<java.nio.file.Path>)
 binds: [B:111:0x0319, B:68:0x0258, B:74:0x026b] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r27v2 java.lang.String) = (r2v4 java.lang.String), (r11v7 java.lang.String), (r11v7 java.lang.String) binds: [B:111:0x0319, B:68:0x0258, B:74:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:154:0x032d A[EDGE_INSN: B:154:0x032d->B:115:0x032d BREAK  A[LOOP:0: B:27:0x011a->B:113:0x031e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0245 A[Catch: all -> 0x0302, TRY_LEAVE, TryCatch #3 {all -> 0x0302, blocks: (B:62:0x023c, B:63:0x0245), top: B:136:0x023c }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02f7 A[Catch: all -> 0x0361, TryCatch #2 {all -> 0x0361, blocks: (B:66:0x0251, B:69:0x025a, B:71:0x0262, B:76:0x026f, B:77:0x027b, B:79:0x0281, B:81:0x029a, B:83:0x02a2, B:84:0x02a7, B:86:0x02bb, B:92:0x02f1, B:93:0x02f3, B:95:0x02f7, B:97:0x02ff, B:115:0x032d, B:107:0x030a, B:108:0x030d, B:104:0x0307), top: B:135:0x0251, inners: #9 }] */
    public final Object searchFiles$core(Args args, String str, Continuation<? super ToolExecution> continuation) throws Exception {
        Stream<Path> stream;
        Throwable th;
        Pair pair;
        String str2;
        Path fileName;
        ArrayList arrayList;
        GatedFile gatedFileOpenRead$default;
        byte[] bArr;
        Throwable th2;
        String str3 = "/";
        String strStr$default = Args.str$default(args, "pattern", 0, 1000, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        try {
            Regex regex = new Regex(strStr$default);
            String strStr$default2 = Args.str$default(args, "path", 0, 4096, 2, null);
            if (strStr$default2 == null) {
                strStr$default2 = SandboxPaths.WORKSPACE;
            }
            Target targetResolve = resolve(str, strStr$default2, false);
            if (targetResolve == null) {
                return outside();
            }
            String path = targetResolve.getPath();
            String strStr$default3 = Args.str$default(args, "glob", 0, 300, 2, null);
            Pair pair2 = strStr$default3 != null ? TuplesKt.to(FileSystems.getDefault().getPathMatcher("glob:" + strStr$default3), Boxing.boxBoolean(StringsKt.contains$default((CharSequence) strStr$default3, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null))) : null;
            Path path2 = targetResolve.getHost().toPath();
            int i = 1;
            if (!Files.exists(path2, LinkOption.NOFOLLOW_LINKS)) {
                return (targetResolve.getRel().length() == 0 && SandboxPaths.INSTANCE.isWritable(path)) ? new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.searchFiles$lambda$39((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null) : fail$default(this, WorkspaceFileGate.FILE_NOT_FOUND, path + " does not exist.", false, 4, null);
            }
            final ArrayList arrayList2 = new ArrayList();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            long jNanoTime = System.nanoTime() + (this.search.getTimeMs() * ((long) 1000000));
            Stream<Path> streamWalk = Files.walk(path2, new FileVisitOption[0]);
            try {
                Iterator<Path> it = streamWalk.iterator();
                String str4 = path;
                int i2 = 0;
                long j = 0;
                while (true) {
                    if (!it.hasNext()) {
                        stream = streamWalk;
                        break;
                    }
                    JobKt.ensureActive(continuation.get$context());
                    Path next = it.next();
                    LinkOption[] linkOptionArr = new LinkOption[i];
                    linkOptionArr[0] = LinkOption.NOFOLLOW_LINKS;
                    if (Files.isRegularFile(next, linkOptionArr)) {
                        try {
                            try {
                                try {
                                    if (pair2 != null) {
                                        try {
                                            PathMatcher pathMatcher = (PathMatcher) pair2.getFirst();
                                            if (((Boolean) pair2.getSecond()).booleanValue()) {
                                                Intrinsics.checkNotNull(next);
                                                Intrinsics.checkNotNull(path2);
                                                fileName = PathsKt.relativeTo(next, path2);
                                            } else {
                                                fileName = next.getFileName();
                                            }
                                            if (!pathMatcher.matches(fileName)) {
                                                pair = pair2;
                                            }
                                            stream = streamWalk;
                                            it = it;
                                            str2 = str4;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            stream = streamWalk;
                                            try {
                                                throw th;
                                            } catch (Throwable th4) {
                                                AutoCloseableKt.closeFinally(stream, th);
                                                throw th4;
                                            }
                                        }
                                    }
                                    CloseableKt.closeFinally(gatedFileOpenRead$default, th2);
                                    if (objectRef.element != 0) {
                                        break;
                                    }
                                    if (bArr != null) {
                                        Pair<String, Integer> pairDecodeUtf8 = decodeUtf8(bArr, 0, true);
                                        String first = pairDecodeUtf8 != null ? pairDecodeUtf8.getFirst() : null;
                                        if (first != null) {
                                            try {
                                                Iterator<String> it2 = StringsKt.lineSequence(first).iterator();
                                                int i3 = 0;
                                                while (it2.hasNext()) {
                                                    i3++;
                                                    String next2 = it2.next();
                                                    if (!regex.containsMatchIn(new Deadlined(next2, jNanoTime))) {
                                                        str2 = str4;
                                                    } else {
                                                        if (arrayList2.size() >= 100) {
                                                            objectRef.element = "matches";
                                                            break;
                                                        }
                                                        ArrayList arrayList3 = arrayList2;
                                                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                                                        Intrinsics.checkNotNull(path2);
                                                        Intrinsics.checkNotNull(next);
                                                        str2 = str4;
                                                        try {
                                                            JsonElementBuildersKt.put(jsonObjectBuilder, "file", sandboxPathOf(str2, path2, next));
                                                            JsonElementBuildersKt.put(jsonObjectBuilder, "line", Boxing.boxInt(i3));
                                                            JsonElementBuildersKt.put(jsonObjectBuilder, "text", StringsKt.take(next2, 300));
                                                            arrayList3.add(jsonObjectBuilder.build());
                                                        } catch (SearchTimeout unused) {
                                                            objectRef.element = "time";
                                                            if (objectRef.element != 0) {
                                                                break;
                                                            }
                                                            if (System.nanoTime() > jNanoTime) {
                                                                objectRef.element = "time";
                                                                break;
                                                            }
                                                            streamWalk = stream;
                                                            str4 = str2;
                                                            pair2 = pair;
                                                            targetResolve = targetResolve;
                                                            it = it;
                                                            str3 = str3;
                                                            i = 1;
                                                            Unit unit = Unit.INSTANCE;
                                                            AutoCloseableKt.closeFinally(stream, null);
                                                            return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda13
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return SandboxTools.searchFiles$lambda$46(arrayList2, objectRef, this, (JsonObjectBuilder) obj);
                                                                }
                                                            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                                                        }
                                                    }
                                                    it2 = it2;
                                                    str4 = str2;
                                                }
                                                str2 = str4;
                                            } catch (SearchTimeout unused2) {
                                                str2 = str4;
                                            }
                                            if (objectRef.element != 0) {
                                                break;
                                                break;
                                            }
                                            if (System.nanoTime() > jNanoTime) {
                                                objectRef.element = "time";
                                                break;
                                            }
                                        } else {
                                            str2 = str4;
                                        }
                                    } else {
                                        str2 = str4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    th = th;
                                    throw th;
                                }
                                GatedFile gatedFile = gatedFileOpenRead$default;
                                str3 = str3;
                                targetResolve = targetResolve;
                                long size = gatedFile.getSize();
                                if (size > 8388608) {
                                    stream = streamWalk;
                                    bArr = null;
                                    th2 = null;
                                } else {
                                    int i4 = i2 + 1;
                                    if (i4 <= this.search.getMaxFiles()) {
                                        long j2 = j + size;
                                        if (j2 > this.search.getMaxBytes()) {
                                            stream = streamWalk;
                                            objectRef.element = "size";
                                            i2 = i4;
                                            bArr = null;
                                        } else {
                                            stream = streamWalk;
                                            try {
                                                bArr = gatedFile.read(0L, (int) size);
                                                i2 = i4;
                                                j = j2;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                Throwable th7 = th;
                                                try {
                                                    throw th7;
                                                } catch (Throwable th8) {
                                                    CloseableKt.closeFinally(gatedFileOpenRead$default, th7);
                                                    throw th8;
                                                }
                                            }
                                        }
                                    } else {
                                        stream = streamWalk;
                                        objectRef.element = "size";
                                        i2 = i4;
                                        bArr = null;
                                    }
                                    th2 = null;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                stream = streamWalk;
                            }
                            gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.sandbox.getFiles(), targetResolve.getRoot(), CollectionsKt.joinToString$default(arrayList, str3, null, null, 0, null, null, 62, null), null, 4, null);
                        } catch (SandboxError unused3) {
                            stream = streamWalk;
                            it = it;
                        }
                        Path pathRelativize = path2.relativize(next);
                        pair = pair2;
                        Intrinsics.checkNotNullExpressionValue(pathRelativize, "relativize(...)");
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{targetResolve.getRel(), CollectionsKt.joinToString$default(pathRelativize, str3, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SandboxTools.searchFiles$lambda$45$lambda$40((Path) obj);
                            }
                        }, 30, null)});
                        arrayList = new ArrayList();
                        for (Object obj : listListOf) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        pair = pair2;
                        stream = streamWalk;
                        it = it;
                        str2 = str4;
                    }
                    streamWalk = stream;
                    str4 = str2;
                    pair2 = pair;
                    targetResolve = targetResolve;
                    it = it;
                    str3 = str3;
                    i = 1;
                }
                Unit unit2 = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(stream, null);
                return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SandboxTools.searchFiles$lambda$46(arrayList2, objectRef, this, (JsonObjectBuilder) obj2);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            } catch (Throwable th10) {
                th = th10;
                stream = streamWalk;
            }
        } catch (PatternSyntaxException e) {
            throw new ArgError("pattern", "not a valid regular expression: " + e.getDescription());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit searchFiles$lambda$39(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        okObj.put("matches", new JsonArray(CollectionsKt.emptyList()));
        JsonElementBuildersKt.put(okObj, "truncated", (Boolean) false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence searchFiles$lambda$45$lambda$40(Path path) {
        Intrinsics.checkNotNull(path);
        return PathsKt.getName(path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit searchFiles$lambda$46(List list, Ref.ObjectRef objectRef, SandboxTools sandboxTools, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        okObj.put("matches", new JsonArray(list));
        JsonElementBuildersKt.put(okObj, "truncated", Boolean.valueOf(objectRef.element != 0));
        String str = (String) objectRef.element;
        if (Intrinsics.areEqual(str, "size")) {
            JsonElementBuildersKt.put(okObj, "hint", "Stopped after searching " + sandboxTools.search.getMaxFiles() + " files or " + (sandboxTools.search.getMaxBytes() / 1048576) + " MB. Narrow it with path or glob.");
        } else if (Intrinsics.areEqual(str, "time")) {
            JsonElementBuildersKt.put(okObj, "hint", "Stopped after " + (sandboxTools.search.getTimeMs() / ((long) 1000)) + " seconds; the pattern may be too slow. Simplify it or narrow it with path or glob.");
        }
        return Unit.INSTANCE;
    }

    private final String sandboxPathOf(String base, Path root, Path p) {
        if (Intrinsics.areEqual(p, root)) {
            return base;
        }
        return base + "/" + CollectionsKt.joinToString$default(PathsKt.relativeTo(p, root), "/", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.sandboxPathOf$lambda$47((Path) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sandboxPathOf$lambda$47(Path path) {
        Intrinsics.checkNotNull(path);
        return PathsKt.getName(path);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object shareFile$core(Args args, String str, Continuation<? super ToolExecution> continuation) {
        SandboxTools$shareFile$1 sandboxTools$shareFile$1;
        Args args2;
        String str2 = str;
        if (continuation instanceof SandboxTools$shareFile$1) {
            sandboxTools$shareFile$1 = (SandboxTools$shareFile$1) continuation;
            if ((sandboxTools$shareFile$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$shareFile$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$shareFile$1 = new SandboxTools$shareFile$1(this, continuation);
            }
        } else {
            sandboxTools$shareFile$1 = new SandboxTools$shareFile$1(this, continuation);
        }
        SandboxTools$shareFile$1 sandboxTools$shareFile$2 = sandboxTools$shareFile$1;
        Object objWithContext = sandboxTools$shareFile$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = sandboxTools$shareFile$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            SandboxTools$shareFile$2 sandboxTools$shareFile$3 = new SandboxTools$shareFile$2(this, str2, args, null);
            sandboxTools$shareFile$2.L$0 = args;
            sandboxTools$shareFile$2.L$1 = str2;
            sandboxTools$shareFile$2.label = 1;
            objWithContext = BuildersKt.withContext(io2, sandboxTools$shareFile$3, sandboxTools$shareFile$2);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            args2 = args;
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objWithContext);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
                final String str3 = (String) objWithContext;
                return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.shareFile$lambda$49(str3, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            String str4 = (String) sandboxTools$shareFile$2.L$1;
            Args args3 = (Args) sandboxTools$shareFile$2.L$0;
            ResultKt.throwOnFailure(objWithContext);
            args2 = args3;
            str2 = str4;
        }
        Pair pair = (Pair) objWithContext;
        File file = (File) pair.component1();
        String str5 = (String) pair.component2();
        String strStr$default = Args.str$default(args2, "folderPath", 0, 4096, 2, null);
        if (strStr$default != null) {
            if (!FolderFiles.INSTANCE.owns(strStr$default)) {
                return fail$default(this, "invalid_folder_path", "folderPath must be under a granted /folders path.", false, 4, null);
            }
            SandboxTree tree = this.sandbox.getTree();
            SandboxTools$shareFile$3$1 sandboxTools$shareFile$3$1 = new SandboxTools$shareFile$3$1(this, str2, args2, strStr$default, null);
            sandboxTools$shareFile$2.L$0 = null;
            sandboxTools$shareFile$2.L$1 = null;
            sandboxTools$shareFile$2.label = 2;
            objWithContext = tree.shared(sandboxTools$shareFile$3$1, sandboxTools$shareFile$2);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
        SandboxPort sandboxPort = this.sandbox;
        sandboxTools$shareFile$2.L$0 = null;
        sandboxTools$shareFile$2.L$1 = null;
        sandboxTools$shareFile$2.label = 3;
        objWithContext = sandboxPort.share(file, str5, sandboxTools$shareFile$2);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        final String str6 = (String) objWithContext;
        return new ToolExecution(okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.shareFile$lambda$49(str6, (JsonObjectBuilder) obj);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareFile$lambda$49(String str, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "savedAs", str);
        return Unit.INSTANCE;
    }

    private final ToolExecution unavailable(String why) {
        return fail("script_unavailable", why, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ToolExecution outside() {
        return fail$default(this, WorkspaceFileGate.OUTSIDE, "Paths must stay inside /workspace (or /opt/mika/skills for reading); links that lead outside are refused.", false, 4, null);
    }

    static /* synthetic */ ToolExecution fail$default(SandboxTools sandboxTools, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return sandboxTools.fail(str, str2, z);
    }

    private final ToolExecution notText(String path, long size, String type, String why) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", "not_text");
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", why + StringUtils.SPACE + path + " is " + size + " bytes (" + type + "); its content is not returned.");
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", (Boolean) true);
        JsonElementBuildersKt.put(jsonObjectBuilder, "size", Long.valueOf(size));
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", type);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    private final JsonObject okObj(Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) true);
        b.invoke(jsonObjectBuilder);
        return jsonObjectBuilder.build();
    }

    private final ToolExecution fail(String error, String message, boolean recoverable) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", message);
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boolean.valueOf(recoverable));
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
