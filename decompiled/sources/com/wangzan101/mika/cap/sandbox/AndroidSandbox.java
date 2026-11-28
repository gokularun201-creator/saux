package com.wangzan101.mika.cap.sandbox;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.UploadStaging;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.sandbox.CommandResult;
import com.wangzan101.mika.core.cap.sandbox.FolderFiles;
import com.wangzan101.mika.core.cap.sandbox.PhoneCommandHandler;
import com.wangzan101.mika.core.cap.sandbox.SandboxPort;
import com.wangzan101.mika.core.cap.sandbox.SandboxProcess;
import com.wangzan101.mika.core.cap.sandbox.SandboxShell;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.cap.sandbox.ShareRules;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.learn.knowledge.ScriptEntry;
import com.wangzan101.mika.core.learn.knowledge.ScriptManifest;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.core.workspace.WorkspacePathCheck;
import com.wangzan101.mika.settings.NetProxyStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0085\u00012\u00020\u0001:\u0004\u0084\u0001\u0085\u0001B\u0099\u0002\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012,\b\u0002\u0010\r\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000e\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u001e\b\u0002\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014\u0012\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190\u00180\u0005\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0005\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"B/\b\u0016\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b!\u0010'J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\tH\u0002J\b\u00108\u001a\u00020\u0006H\u0016J\b\u00109\u001a\u00020\u000bH\u0016J\u0016\u0010:\u001a\u00020\u00062\u0006\u0010;\u001a\u00020<H\u0096@¢\u0006\u0002\u0010=JJ\u0010>\u001a\u00020?2\u0006\u00107\u001a\u00020\t2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010A\u001a\u0004\u0018\u00010\t2\u0006\u0010;\u001a\u00020<2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0002\u0010CJT\u0010D\u001a\u00020?2\u0006\u00107\u001a\u00020\t2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010A\u001a\u0004\u0018\u00010\t2\u0006\u0010;\u001a\u00020<2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010E\u001a\u0004\u0018\u00010FH\u0096@¢\u0006\u0002\u0010GJB\u0010H\u001a\u00020I2\u0006\u00107\u001a\u00020\t2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010A\u001a\u0004\u0018\u00010\t2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0018H\u0096@¢\u0006\u0002\u0010KJ*\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\b\b\u0002\u0010P\u001a\u00020Q2\b\b\u0002\u0010R\u001a\u00020QH\u0086@¢\u0006\u0002\u0010SJ&\u0010L\u001a\u00020M2\u0006\u00107\u001a\u00020\t2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020QH\u0096@¢\u0006\u0002\u0010TJ\"\u0010U\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u00020\t2\u0006\u0010V\u001a\u00020\t2\u0006\u0010W\u001a\u00020\u000bH\u0016J.\u0010\\\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\t\u0018\u00010]2\u0006\u00107\u001a\u00020\t2\u0006\u0010^\u001a\u00020\t2\u0006\u0010W\u001a\u00020\u000bH\u0016J\u0016\u0010_\u001a\u00020`2\u0006\u0010N\u001a\u00020O2\u0006\u0010V\u001a\u00020\tJ\u0016\u0010_\u001a\u00020`2\u0006\u00107\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tJ\u001e\u0010a\u001a\u00020\t2\u0006\u0010b\u001a\u0002062\u0006\u0010c\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010dJ\u0010\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020fH\u0002J\u001e\u0010h\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\t\u0018\u00010]2\u0006\u0010b\u001a\u000206H\u0002J\b\u0010i\u001a\u00020<H\u0016J\u000e\u0010j\u001a\u00020<2\u0006\u0010N\u001a\u00020OJ\u0010\u0010j\u001a\u00020<2\u0006\u00107\u001a\u00020\tH\u0016J\u0018\u0010k\u001a\u00020\t2\u0006\u00107\u001a\u00020\t2\u0006\u0010l\u001a\u00020\tH\u0016J\u0016\u0010m\u001a\b\u0012\u0004\u0012\u00020n0\b2\u0006\u0010o\u001a\u00020\tH\u0016J\u000e\u0010p\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010qJ\b\u0010w\u001a\u00020\u0015H\u0002J\u001e\u0010x\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020\t2\u0006\u0010b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010yJ6\u0010z\u001a\u00020{2\u0006\u00107\u001a\u00020\t2\u0006\u0010|\u001a\u00020\u000b2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010E\u001a\u0004\u0018\u00010FH\u0002J'\u0010}\u001a\u00020\u000b2\u0006\u0010~\u001a\u00020Q2\u0006\u0010\u007f\u001a\u00020<2\u0007\u0010\u0080\u0001\u001a\u00020QH\u0000¢\u0006\u0003\b\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\t\u0010\u0083\u0001\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\r\u001a&\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R \u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00190\u00180\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u0004\u0018\u00010 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010X\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u001d\u0010r\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bs\u0010t¨\u0006\u0086\u0001"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "currentStatus", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "dnsServers", "", "", "bridges", "", "version", "exporter", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/workspace/GatedFile;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/chat/SharedFile;", "", "onShared", "Lkotlin/Function1;", "", "sync", "skillFiles", "", "", "startPreparing", "Lkotlinx/coroutines/Job;", "allowNetwork", "proxy", "clientScript", "folderFiles", "Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;)V", "context", "Landroid/content/Context;", "state", "Lcom/wangzan101/mika/cap/sandbox/SandboxState;", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/sandbox/SandboxState;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "getFolderFiles", "()Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "getTree", "()Lcom/wangzan101/mika/core/workspace/SandboxTree;", "quota", "Lcom/wangzan101/mika/cap/sandbox/ShareQuota;", "sizes", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox$SizeEntry;", "dir", "Ljava/io/File;", VoiceVendors.F_WORKSPACE, NotificationCompat.CATEGORY_STATUS, "networkAllowed", "awaitReady", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/wangzan101/mika/core/cap/sandbox/CommandResult;", "argv", "cwd", "onProgress", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runWithPhone", "phone", "Lcom/wangzan101/mika/core/cap/sandbox/PhoneCommandHandler;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/cap/sandbox/PhoneCommandHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openProcess", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxProcess;", "environment", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openShell", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxShell;", "key", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "cols", "", "rows", "(Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hostPath", "sandboxPath", "forWrite", "files", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "getFiles", "()Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "hostRoot", "Lkotlin/Pair;", "normalized", "uploadCheck", "Lcom/wangzan101/mika/core/workspace/WorkspacePathCheck;", "share", "file", "name", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapExportError", "", "e", "workspaceOf", "freeBytes", "workspaceBytes", "saveOutput", "text", "scriptManifest", "Lcom/wangzan101/mika/core/learn/knowledge/ScriptEntry;", "skillPath", "prepare", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bundledClient", "getBundledClient", "()[B", "bundledClient$delegate", "Lkotlin/Lazy;", "syncClientScript", "verifyScript", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bridgeFor", "Lcom/wangzan101/mika/cap/sandbox/SandboxBridge;", "network", "launcherTimedOut", "exitCode", "durationMs", "timeoutSec", "launcherTimedOut$app_release", "standIns", "writeResolvConf", "SizeEntry", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSandbox implements SandboxPort {
    private final Function0<Boolean> allowNetwork;
    private final boolean bridges;

    /* JADX INFO: renamed from: bundledClient$delegate, reason: from kotlin metadata */
    private final Lazy bundledClient;
    private final Function0<byte[]> clientScript;
    private final Function0<SandboxStatus> currentStatus;
    private final SandboxDirs dirs;
    private final Function0<List<String>> dnsServers;
    private final Function3<GatedFile, String, Continuation<? super SharedFile>, Object> exporter;
    private final FolderFiles folderFiles;
    private final Function1<SharedFile, Unit> onShared;
    private final Function0<String> proxy;
    private final ShareQuota quota;
    private final ConcurrentHashMap<String, SizeEntry> sizes;
    private final Function0<Map<String, byte[]>> skillFiles;
    private final Function0<Job> startPreparing;
    private final Function1<Continuation<? super Unit>, Object> sync;
    private final String version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex OUT_NAME = new Regex("^out-(\\d+)\\.txt$");

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$awaitReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {}, l = {154}, m = "awaitReady", n = {}, s = {})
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
            return AndroidSandbox.this.awaitReady(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$openProcess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2}, l = {225, 227, 229}, m = "openProcess", n = {VoiceVendors.F_WORKSPACE, "argv", "environment", "rel", "network", VoiceVendors.F_WORKSPACE, "argv", "environment", "rel", "started", "network", "started", "lease"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1"})
    static final class C09891 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C09891(Continuation<? super C09891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.openProcess(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$openShell$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {277, 282, 287}, m = "openShell", n = {VoiceVendors.F_WORKSPACE, "network", "c", "r", VoiceVendors.F_WORKSPACE, "sizeFile", "started", "revoked", "exited", "network", "c", "r", "sizeFile", "started", "revoked", "exited", "lease"}, s = {"L$0", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C09902 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09902(Continuation<? super C09902> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.openShell((String) null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {}, l = {444}, m = "prepare", n = {}, s = {})
    static final class C09911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09911(Continuation<? super C09911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.prepare(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$runWithPhone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {171, 174}, m = "runWithPhone", n = {VoiceVendors.F_WORKSPACE, "argv", "onProgress", "phone", "rel", "timeoutMs", "network", VoiceVendors.F_WORKSPACE, "network", "timeoutSec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C09921 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C09921(Continuation<? super C09921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.runWithPhone(null, null, null, 0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$share$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 1, 1, 2}, l = {368, 370, 375}, m = "share", n = {"name", "export", "name", "export", "reserved"}, s = {"L$0", "L$1", "L$0", "L$1", "J$0"})
    static final class C09931 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09931(Continuation<? super C09931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.share(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$verifyScript$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox", f = "AndroidSandbox.kt", i = {0, 0, 1, 1}, l = {462, 463, TarConstants.XSTAR_MULTIVOLUME_OFFSET}, m = "verifyScript", n = {"rel", "expected", "rel", "expected"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C09951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C09951(Continuation<? super C09951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSandbox.this.verifyScript(null, null, this);
        }
    }

    public final boolean launcherTimedOut$app_release(int exitCode, long durationMs, int timeoutSec) {
        return exitCode == 124 && durationMs >= (((long) timeoutSec) * 1000) - 500;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSandbox(SandboxDirs dirs, Function0<? extends SandboxStatus> currentStatus, Function0<? extends List<String>> dnsServers, boolean z, String version, Function3<? super GatedFile, ? super String, ? super Continuation<? super SharedFile>, ? extends Object> function3, Function1<? super SharedFile, Unit> onShared, Function1<? super Continuation<? super Unit>, ? extends Object> sync, Function0<? extends Map<String, byte[]>> skillFiles, Function0<? extends Job> startPreparing, Function0<Boolean> function0, Function0<String> proxy, Function0<byte[]> clientScript, FolderFiles folderFiles) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(currentStatus, "currentStatus");
        Intrinsics.checkNotNullParameter(dnsServers, "dnsServers");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(onShared, "onShared");
        Intrinsics.checkNotNullParameter(sync, "sync");
        Intrinsics.checkNotNullParameter(skillFiles, "skillFiles");
        Intrinsics.checkNotNullParameter(startPreparing, "startPreparing");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(clientScript, "clientScript");
        this.dirs = dirs;
        this.currentStatus = currentStatus;
        this.dnsServers = dnsServers;
        this.bridges = z;
        this.version = version;
        this.exporter = function3;
        this.onShared = onShared;
        this.sync = sync;
        this.skillFiles = skillFiles;
        this.startPreparing = startPreparing;
        this.allowNetwork = function0;
        this.proxy = proxy;
        this.clientScript = clientScript;
        this.folderFiles = folderFiles;
        this.quota = new ShareQuota(0, 0L, 3, null);
        this.sizes = new ConcurrentHashMap<>();
        this.bundledClient = LazyKt.lazy(clientScript);
    }

    public /* synthetic */ AndroidSandbox(SandboxDirs sandboxDirs, Function0 function0, Function0 function1, boolean z, String str, Function3 function3, Function1 function2, Function1 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, FolderFiles folderFiles, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxDirs, function0, function1, (i & 8) != 0 ? false : z, (i & 16) != 0 ? "" : str, (i & 32) != 0 ? null : function3, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSandbox._init_$lambda$0((SharedFile) obj);
            }
        } : function2, (i & 128) != 0 ? new AnonymousClass2(null) : function4, (i & 256) != 0 ? new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapsKt.emptyMap();
            }
        } : function5, (i & 512) != 0 ? new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox.4
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function6, (i & 1024) != 0 ? null : function7, (i & 2048) != 0 ? new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$2();
            }
        } : function8, (i & 4096) != 0 ? new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox.6
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function9, (i & 8192) != 0 ? null : folderFiles);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(SharedFile it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$2", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$2() {
        return "";
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public FolderFiles getFolderFiles() {
        return this.folderFiles;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public SandboxTree getTree() {
        return this.dirs.getTree();
    }

    public /* synthetic */ AndroidSandbox(Context context, SandboxState sandboxState, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, sandboxState, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSandbox._init_$lambda$3((SharedFile) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(SharedFile it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$10, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function3<GatedFile, String, Continuation<? super SharedFile>, Object>, SuspendFunction {
        AnonymousClass10(Object obj) {
            super(3, obj, ShareExporter.class, "export", "export(Lcom/wangzan101/mika/core/workspace/GatedFile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(GatedFile gatedFile, String str, Continuation<? super SharedFile> continuation) {
            return ((ShareExporter) this.receiver).export(gatedFile, str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$11, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$11", f = "AndroidSandbox.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass11 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ SandboxState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(Context context, SandboxState sandboxState, Continuation<? super AnonymousClass11> continuation) {
            super(1, continuation);
            this.$context = context;
            this.$state = sandboxState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass11(this.$context, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(SandboxState sandboxState) {
            return sandboxState.getStatus().getValue() instanceof SandboxStatus.Ready;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SkillsSync skillsSync = SkillsSync.INSTANCE;
                SandboxDirs sandboxDirs = new SandboxDirs(this.$context);
                final SandboxState sandboxState = this.$state;
                this.label = 1;
                if (SkillsSync.sync$default(skillsSync, sandboxDirs, null, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$11$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(AndroidSandbox.AnonymousClass11.invokeSuspend$lambda$0(sandboxState));
                    }
                }, this, 2, null) == coroutine_suspended) {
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

    public AndroidSandbox(final Context context, final SandboxState state, Function1<? super SharedFile, Unit> onShared) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onShared, "onShared");
        SandboxDirs sandboxDirs = new SandboxDirs(context);
        Function0 function0 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$4(state);
            }
        };
        Function0 function1 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$5(context);
            }
        };
        String strVersionOf = INSTANCE.versionOf(context);
        AnonymousClass10 anonymousClass10 = new AnonymousClass10(new ShareExporter(context));
        AnonymousClass11 anonymousClass11 = new AnonymousClass11(context, state, null);
        Function0 function2 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$6();
            }
        };
        Function0 function3 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$7(context);
            }
        };
        Function0 function4 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(state.getNetworkAllowed());
            }
        };
        Function0 function5 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$9(context);
            }
        };
        Function0 function6 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox._init_$lambda$11(context);
            }
        };
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this(sandboxDirs, function0, function1, true, strVersionOf, anonymousClass10, onShared, anonymousClass11, function2, function3, function4, function5, function6, new GrantedFolderFiles(applicationContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SandboxStatus _init_$lambda$4(SandboxState sandboxState) {
        return sandboxState.getStatus().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$5(Context context) {
        return INSTANCE.dns$app_release(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map _init_$lambda$6() {
        return SkillsSync.INSTANCE.getBundled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job _init_$lambda$7(Context context) {
        return RuntimePreparer.INSTANCE.ensure(context, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$9(Context context) {
        return NetProxyStore.INSTANCE.get(context).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] _init_$lambda$11(Context context) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("sandbox/mika");
        try {
            InputStream inputStream = inputStreamOpen;
            Intrinsics.checkNotNull(inputStream);
            byte[] bytes = ByteStreamsKt.readBytes(inputStream);
            CloseableKt.closeFinally(inputStreamOpen, null);
            return bytes;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox$SizeEntry;", "", "bytes", "", MainScreenWatch.KEY_AT, "<init>", "(JJ)V", "getBytes", "()J", "getAt", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class SizeEntry {
        private final long at;
        private final long bytes;

        public SizeEntry(long j, long j2) {
            this.bytes = j;
            this.at = j2;
        }

        public final long getAt() {
            return this.at;
        }

        public final long getBytes() {
            return this.bytes;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File dir(String workspace) {
        return this.dirs.workspace(WorkspaceKey.INSTANCE.parse(workspace));
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public SandboxStatus status() {
        return this.currentStatus.invoke();
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public boolean networkAllowed() {
        Function0<Boolean> function0 = this.allowNetwork;
        return function0 != null ? function0.invoke().booleanValue() : SandboxPort.DefaultImpls.networkAllowed(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Object awaitReady(long j, Continuation<? super SandboxStatus> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SandboxStatus sandboxStatusStatus = status();
            if ((sandboxStatusStatus instanceof SandboxStatus.Ready) || (sandboxStatusStatus instanceof SandboxStatus.Unsupported)) {
                return sandboxStatusStatus;
            }
            Job jobInvoke = this.startPreparing.invoke();
            if (jobInvoke == null) {
                return status();
            }
            C09872 c09872 = new C09872(jobInvoke, null);
            anonymousClass1.label = 1;
            if (TimeoutKt.withTimeoutOrNull(j, c09872, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return status();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$awaitReady$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$awaitReady$2", f = "AndroidSandbox.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    static final class C09872 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Job $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09872(Job job, Continuation<? super C09872> continuation) {
            super(2, continuation);
            this.$job = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09872(this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09872) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$job.join(this) == coroutine_suspended) {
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

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Object run(String str, List<String> list, String str2, long j, Function1<? super String, Unit> function1, Continuation<? super CommandResult> continuation) {
        return runWithPhone(str, list, str2, j, function1, null, continuation);
    }

    /* JADX WARN: Failed to calculate best type for var: r22v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r22v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r22v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r29v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r29v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public java.lang.Object runWithPhone(java.lang.String r31, java.util.List<java.lang.String> r32, java.lang.String r33, long r34, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, com.wangzan101.mika.core.cap.sandbox.PhoneCommandHandler r37, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.cap.sandbox.CommandResult> r38) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.sandbox.AndroidSandbox.runWithPhone(java.lang.String, java.util.List, java.lang.String, long, kotlin.jvm.functions.Function1, com.wangzan101.mika.core.cap.sandbox.PhoneCommandHandler, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:64:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0185  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Object openProcess(String str, List<String> list, String str2, Map<String, String> map, Continuation<? super SandboxProcess> continuation) throws Throwable {
        C09891 c09891;
        int i;
        String strTrimStart;
        String str3;
        String str4;
        List<String> list2;
        Map<String, String> map2;
        AtomicReference atomicReference;
        int i2;
        String str5;
        String str6;
        SandboxTree.Lease lease;
        SandboxTree.Lease lease2;
        SandboxTree.Lease lease3;
        AtomicReference atomicReference2;
        Process process;
        if (continuation instanceof C09891) {
            c09891 = (C09891) continuation;
            if ((c09891.label & Integer.MIN_VALUE) != 0) {
                c09891.label -= Integer.MIN_VALUE;
            } else {
                c09891 = new C09891(continuation);
            }
        } else {
            c09891 = new C09891(continuation);
        }
        C09891 c09892 = c09891;
        Object objShared = c09892.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c09892.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objShared);
            SandboxStatus sandboxStatusStatus = status();
            SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
            i = (ready == null || !ready.getNetwork()) ? 0 : 1;
            if (str2 == null) {
                strTrimStart = null;
            } else {
                String str7 = str2.length() > 0 ? str2 : null;
                if (str7 != null) {
                    String strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, str7, null, 2, null);
                    if (strNormalize$default != null) {
                        if (!SandboxPaths.INSTANCE.isWritable(strNormalize$default)) {
                            strNormalize$default = null;
                        }
                        if (strNormalize$default != null) {
                            strTrimStart = StringsKt.trimStart(StringsKt.removePrefix(strNormalize$default, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX);
                        }
                    }
                    throw new SandboxError(WorkspaceFileGate.OUTSIDE, "cwd must be a directory inside /workspace.", true);
                }
                strTrimStart = null;
            }
            if (strTrimStart == null) {
                strTrimStart = "";
            }
            str3 = strTrimStart;
            str4 = str;
            c09892.L$0 = str4;
            list2 = list;
            c09892.L$1 = list2;
            map2 = map;
            c09892.L$2 = map2;
            c09892.L$3 = str3;
            c09892.I$0 = i;
            c09892.label = 1;
            if (prepare(c09892) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i3 == 1) {
            int i4 = c09892.I$0;
            str3 = (String) c09892.L$3;
            Map<String, String> map3 = (Map) c09892.L$2;
            List<String> list3 = (List) c09892.L$1;
            String str8 = (String) c09892.L$0;
            ResultKt.throwOnFailure(objShared);
            i = i4;
            str4 = str8;
            map2 = map3;
            list2 = list3;
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lease3 = (SandboxTree.Lease) c09892.L$1;
                atomicReference2 = (AtomicReference) c09892.L$0;
                try {
                    ResultKt.throwOnFailure(objShared);
                    Process process2 = (Process) objShared;
                    Intrinsics.checkNotNull(process2);
                    return new SandboxProcessHandle(process2, lease3);
                } catch (Throwable th) {
                    th = th;
                    process = (Process) atomicReference2.get();
                    if (process != null) {
                        AndroidSandboxKt.stopNow(process);
                    }
                    lease3.close();
                    throw th;
                }
            }
            i2 = c09892.I$0;
            AtomicReference atomicReference3 = (AtomicReference) c09892.L$4;
            String str9 = (String) c09892.L$3;
            Map<String, String> map4 = (Map) c09892.L$2;
            List<String> list4 = (List) c09892.L$1;
            String str10 = (String) c09892.L$0;
            ResultKt.throwOnFailure(objShared);
            atomicReference = atomicReference3;
            str5 = str9;
            str6 = str10;
            map2 = map4;
            list2 = list4;
            lease = (SandboxTree.Lease) objShared;
            try {
                SandboxTree tree = getTree();
                lease2 = lease;
                try {
                    AndroidSandbox$openProcess$process$1 androidSandbox$openProcess$process$1 = new AndroidSandbox$openProcess$process$1(this, str5, i2 != 0, list2, str6, map2, atomicReference, lease, null);
                    c09892.L$0 = atomicReference;
                    c09892.L$1 = lease2;
                    c09892.L$2 = null;
                    c09892.L$3 = null;
                    c09892.L$4 = null;
                    c09892.label = 3;
                    objShared = tree.shared(androidSandbox$openProcess$process$1, c09892);
                    if (objShared == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lease3 = lease2;
                    atomicReference2 = atomicReference;
                    Process process3 = (Process) objShared;
                    Intrinsics.checkNotNull(process3);
                    return new SandboxProcessHandle(process3, lease3);
                } catch (Throwable th2) {
                    th = th2;
                    lease3 = lease2;
                    atomicReference2 = atomicReference;
                    process = (Process) atomicReference2.get();
                    if (process != null) {
                        AndroidSandboxKt.stopNow(process);
                    }
                    lease3.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                lease2 = lease;
            }
        }
        final AtomicReference atomicReference4 = new AtomicReference(null);
        SandboxTree tree2 = getTree();
        Function0<Unit> function0 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox.openProcess$lambda$18(atomicReference4);
            }
        };
        c09892.L$0 = str4;
        c09892.L$1 = list2;
        c09892.L$2 = map2;
        c09892.L$3 = str3;
        c09892.L$4 = atomicReference4;
        c09892.I$0 = i;
        c09892.label = 2;
        Object objLease = tree2.lease(function0, c09892);
        if (objLease == coroutine_suspended) {
            return coroutine_suspended;
        }
        atomicReference = atomicReference4;
        String str11 = str4;
        i2 = i;
        objShared = objLease;
        str5 = str3;
        str6 = str11;
        lease = (SandboxTree.Lease) objShared;
        SandboxTree tree3 = getTree();
        lease2 = lease;
        AndroidSandbox$openProcess$process$1 androidSandbox$openProcess$process$2 = new AndroidSandbox$openProcess$process$1(this, str5, i2 != 0, list2, str6, map2, atomicReference, lease, null);
        c09892.L$0 = atomicReference;
        c09892.L$1 = lease2;
        c09892.L$2 = null;
        c09892.L$3 = null;
        c09892.L$4 = null;
        c09892.label = 3;
        objShared = tree3.shared(androidSandbox$openProcess$process$2, c09892);
        if (objShared == coroutine_suspended) {
            return coroutine_suspended;
        }
        lease3 = lease2;
        atomicReference2 = atomicReference;
        Process process4 = (Process) objShared;
        Intrinsics.checkNotNull(process4);
        return new SandboxProcessHandle(process4, lease3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openProcess$lambda$18(AtomicReference atomicReference) throws InterruptedException {
        Process process = (Process) atomicReference.get();
        if (process != null) {
            AndroidSandboxKt.stopNow(process);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object openShell$default(AndroidSandbox androidSandbox, WorkspaceKey workspaceKey, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 80;
        }
        if ((i3 & 4) != 0) {
            i2 = 24;
        }
        return androidSandbox.openShell(workspaceKey, i, i2, (Continuation<? super SandboxShell>) continuation);
    }

    public final Object openShell(WorkspaceKey workspaceKey, int i, int i2, Continuation<? super SandboxShell> continuation) {
        return openShell(workspaceKey.getWire(), i, i2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0174  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Object openShell(String str, int i, int i2, Continuation<? super SandboxShell> continuation) throws Throwable {
        C09902 c09902;
        boolean network;
        int iCoerceIn;
        int iCoerceIn2;
        String str2;
        MutableStateFlow mutableStateFlow;
        CompletableDeferred completableDeferred;
        int i3;
        AtomicReference atomicReference;
        String str3;
        int i4;
        boolean z;
        File file;
        SandboxTree.Lease lease;
        SandboxTree.Lease lease2;
        File file2;
        Throwable th;
        SandboxTree.Lease lease3;
        File file3;
        AtomicReference atomicReference2;
        Process process;
        if (continuation instanceof C09902) {
            c09902 = (C09902) continuation;
            if ((c09902.label & Integer.MIN_VALUE) != 0) {
                c09902.label -= Integer.MIN_VALUE;
            } else {
                c09902 = new C09902(continuation);
            }
        } else {
            c09902 = new C09902(continuation);
        }
        C09902 c09903 = c09902;
        Object objShared = c09903.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c09903.label;
        if (i5 != 0) {
            if (i5 == 1) {
                iCoerceIn2 = c09903.I$1;
                iCoerceIn = c09903.I$0;
                network = c09903.Z$0;
                String str4 = (String) c09903.L$0;
                ResultKt.throwOnFailure(objShared);
                str2 = str4;
            } else if (i5 == 2) {
                int i6 = c09903.I$1;
                int i7 = c09903.I$0;
                boolean z2 = c09903.Z$0;
                CompletableDeferred completableDeferred2 = (CompletableDeferred) c09903.L$4;
                MutableStateFlow mutableStateFlow2 = (MutableStateFlow) c09903.L$3;
                AtomicReference atomicReference3 = (AtomicReference) c09903.L$2;
                File file4 = (File) c09903.L$1;
                String str5 = (String) c09903.L$0;
                ResultKt.throwOnFailure(objShared);
                completableDeferred = completableDeferred2;
                mutableStateFlow = mutableStateFlow2;
                atomicReference = atomicReference3;
                file = file4;
                str3 = str5;
                i4 = i6;
                i3 = i7;
                z = z2;
                lease = (SandboxTree.Lease) objShared;
                try {
                    SandboxTree tree = getTree();
                    file2 = file;
                    try {
                        AndroidSandbox$openShell$process$1 androidSandbox$openShell$process$1 = new AndroidSandbox$openShell$process$1(this, z, i3, i4, file, str3, lease, atomicReference, null);
                        c09903.L$0 = file2;
                        c09903.L$1 = atomicReference;
                        c09903.L$2 = mutableStateFlow;
                        c09903.L$3 = completableDeferred;
                        lease2 = lease;
                        try {
                            c09903.L$4 = lease2;
                            c09903.label = 3;
                            objShared = tree.shared(androidSandbox$openShell$process$1, c09903);
                            if (objShared == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            lease3 = lease2;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            file3 = file2;
                            atomicReference2 = atomicReference;
                            process = (Process) atomicReference2.get();
                            if (process != null) {
                                AndroidSandboxKt.stopNow(process);
                            }
                            lease2.close();
                            Result.Companion companion = Result.INSTANCE;
                            Result.m9749constructorimpl(Boxing.boxBoolean(file3.delete()));
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        lease2 = lease;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    lease2 = lease;
                    file2 = file;
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lease2 = (SandboxTree.Lease) c09903.L$4;
                CompletableDeferred completableDeferred3 = (CompletableDeferred) c09903.L$3;
                MutableStateFlow mutableStateFlow3 = (MutableStateFlow) c09903.L$2;
                atomicReference2 = (AtomicReference) c09903.L$1;
                file3 = (File) c09903.L$0;
                try {
                    ResultKt.throwOnFailure(objShared);
                    lease3 = lease2;
                    completableDeferred = completableDeferred3;
                    mutableStateFlow = mutableStateFlow3;
                    atomicReference = atomicReference2;
                    file2 = file3;
                } catch (Throwable th5) {
                    th = th5;
                    process = (Process) atomicReference2.get();
                    if (process != null) {
                        AndroidSandboxKt.stopNow(process);
                    }
                    lease2.close();
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(Boxing.boxBoolean(file3.delete()));
                        throw th;
                    } catch (Throwable th6) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th6));
                        throw th;
                    }
                }
            }
            try {
                final Process process2 = (Process) objShared;
                final SandboxTree.Lease lease4 = lease3;
                final File file5 = file2;
                final CompletableDeferred completableDeferred4 = completableDeferred;
                ThreadsKt.thread$default(false, true, null, "mika-terminal-wait", 0, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AndroidSandbox.openShell$lambda$25(this.f$0, lease4, file5, completableDeferred4, process2);
                    }
                }, 21, null);
                Intrinsics.checkNotNull(process2);
                return new SandboxShellHandle(process2, completableDeferred, FlowKt.asStateFlow(mutableStateFlow), file2);
            } catch (Throwable th7) {
                th = th7;
                lease2 = lease3;
                file3 = file2;
                atomicReference2 = atomicReference;
                process = (Process) atomicReference2.get();
                if (process != null) {
                    AndroidSandboxKt.stopNow(process);
                }
                lease2.close();
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(Boxing.boxBoolean(file3.delete()));
                throw th;
            }
        }
        ResultKt.throwOnFailure(objShared);
        SandboxStatus sandboxStatusStatus = status();
        SandboxStatus.Ready ready = sandboxStatusStatus instanceof SandboxStatus.Ready ? (SandboxStatus.Ready) sandboxStatusStatus : null;
        if (ready == null) {
            throw new SandboxError("sandbox_unavailable", "The Linux environment is not ready yet.", true);
        }
        if (freeBytes() < 524288000) {
            throw new SandboxError("storage_low", "The phone has less than 500 MB free, so the terminal cannot open.", false);
        }
        network = ready.getNetwork();
        iCoerceIn = RangesKt.coerceIn(i, 1, 1000);
        iCoerceIn2 = RangesKt.coerceIn(i2, 1, 1000);
        str2 = str;
        c09903.L$0 = str2;
        c09903.Z$0 = network;
        c09903.I$0 = iCoerceIn;
        c09903.I$1 = iCoerceIn2;
        c09903.label = 1;
        if (prepare(c09903) == coroutine_suspended) {
            return coroutine_suspended;
        }
        File file6 = new File(this.dirs.getTmp(), "pty-" + UUID.randomUUID() + ".size");
        final AtomicReference atomicReference4 = new AtomicReference(null);
        final MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boxing.boxBoolean(false));
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        SandboxTree tree2 = getTree();
        Function0<Unit> function0 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox.openShell$lambda$21(MutableStateFlow, atomicReference4);
            }
        };
        c09903.L$0 = str2;
        c09903.L$1 = file6;
        c09903.L$2 = atomicReference4;
        c09903.L$3 = MutableStateFlow;
        c09903.L$4 = completableDeferredCompletableDeferred$default;
        c09903.Z$0 = network;
        c09903.I$0 = iCoerceIn;
        c09903.I$1 = iCoerceIn2;
        c09903.label = 2;
        Object objLease = tree2.lease(function0, c09903);
        if (objLease == coroutine_suspended) {
            return coroutine_suspended;
        }
        mutableStateFlow = MutableStateFlow;
        completableDeferred = completableDeferredCompletableDeferred$default;
        i3 = iCoerceIn;
        atomicReference = atomicReference4;
        str3 = str2;
        i4 = iCoerceIn2;
        objShared = objLease;
        z = network;
        file = file6;
        lease = (SandboxTree.Lease) objShared;
        SandboxTree tree3 = getTree();
        file2 = file;
        AndroidSandbox$openShell$process$1 androidSandbox$openShell$process$2 = new AndroidSandbox$openShell$process$1(this, z, i3, i4, file, str3, lease, atomicReference, null);
        c09903.L$0 = file2;
        c09903.L$1 = atomicReference;
        c09903.L$2 = mutableStateFlow;
        c09903.L$3 = completableDeferred;
        lease2 = lease;
        c09903.L$4 = lease2;
        c09903.label = 3;
        objShared = tree3.shared(androidSandbox$openShell$process$2, c09903);
        if (objShared == coroutine_suspended) {
            return coroutine_suspended;
        }
        lease3 = lease2;
        final Process process3 = (Process) objShared;
        final SandboxTree.Lease lease5 = lease3;
        final File file7 = file2;
        final CompletableDeferred completableDeferred5 = completableDeferred;
        ThreadsKt.thread$default(false, true, null, "mika-terminal-wait", 0, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox.openShell$lambda$25(this.f$0, lease5, file7, completableDeferred5, process3);
            }
        }, 21, null);
        Intrinsics.checkNotNull(process3);
        return new SandboxShellHandle(process3, completableDeferred, FlowKt.asStateFlow(mutableStateFlow), file2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openShell$lambda$21(MutableStateFlow mutableStateFlow, AtomicReference atomicReference) throws InterruptedException {
        mutableStateFlow.setValue(true);
        Process process = (Process) atomicReference.get();
        if (process != null) {
            AndroidSandboxKt.stopNow(process);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openShell$lambda$25(AndroidSandbox androidSandbox, SandboxTree.Lease lease, File file, CompletableDeferred completableDeferred, Process process) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(process.waitFor()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        int iIntValue = ((Number) objM9749constructorimpl).intValue();
        lease.close();
        synchronized (file) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m9749constructorimpl(Boolean.valueOf(file.delete()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
        completableDeferred.complete(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public File hostPath(String workspace, String sandboxPath, boolean forWrite) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(sandboxPath, "sandboxPath");
        String strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, sandboxPath, null, 2, null);
        if (strNormalize$default == null) {
            return null;
        }
        if (SandboxPaths.INSTANCE.isWritable(strNormalize$default)) {
            return SandboxPaths.INSTANCE.resolveHost(dir(workspace), StringsKt.trimStart(StringsKt.removePrefix(strNormalize$default, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX));
        }
        if (forWrite) {
            return null;
        }
        return SandboxPaths.INSTANCE.resolveHost(this.dirs.getSkills(), StringsKt.trimStart(StringsKt.removePrefix(strNormalize$default, (CharSequence) SandboxPaths.SKILLS), IOUtils.DIR_SEPARATOR_UNIX));
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public WorkspaceFileGate getFiles() {
        return this.dirs.getGate();
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Pair<File, String> hostRoot(String workspace, String normalized, boolean forWrite) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        if (!SandboxPaths.INSTANCE.isWritable(normalized)) {
            if (forWrite) {
                return null;
            }
            return TuplesKt.to(this.dirs.getSkills(), StringsKt.trimStart(StringsKt.removePrefix(normalized, (CharSequence) SandboxPaths.SKILLS), IOUtils.DIR_SEPARATOR_UNIX));
        }
        File fileDir = dir(workspace);
        if (forWrite) {
            fileDir.mkdirs();
        }
        return TuplesKt.to(fileDir, StringsKt.trimStart(StringsKt.removePrefix(normalized, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX));
    }

    public final WorkspacePathCheck uploadCheck(WorkspaceKey key, String sandboxPath) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sandboxPath, "sandboxPath");
        return uploadCheck(key.getWire(), sandboxPath);
    }

    public final WorkspacePathCheck uploadCheck(String workspace, String sandboxPath) {
        String strNormalize$default;
        Pair<File, String> pairHostRoot;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(sandboxPath, "sandboxPath");
        if (hostPath(workspace, sandboxPath, true) != null && (strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, sandboxPath, null, 2, null)) != null && (pairHostRoot = hostRoot(workspace, strNormalize$default, false)) != null) {
            try {
                WorkspaceFileGate.openRead$default(getFiles(), pairHostRoot.component1(), pairHostRoot.component2(), null, 4, null).close();
                return WorkspacePathCheck.Ok;
            } catch (SandboxError e) {
                return Intrinsics.areEqual(e.getCode(), WorkspaceFileGate.OUTSIDE) ? WorkspacePathCheck.Outside : WorkspacePathCheck.NotFound;
            }
        }
        return WorkspacePathCheck.Outside;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Object share(File file, String str, Continuation<? super String> continuation) throws IOException, SandboxError {
        C09931 c09931;
        Throwable th;
        ?? r7;
        String str2;
        Function3<GatedFile, String, Continuation<? super SharedFile>, Object> function3;
        String str3;
        GatedFile gatedFile;
        long size;
        long j;
        Closeable closeable;
        if (continuation instanceof C09931) {
            c09931 = (C09931) continuation;
            if ((c09931.label & Integer.MIN_VALUE) != 0) {
                c09931.label -= Integer.MIN_VALUE;
            } else {
                c09931 = new C09931(continuation);
            }
        } else {
            c09931 = new C09931(continuation);
        }
        Object objWithContext = c09931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09931.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                Function3<GatedFile, String, Continuation<? super SharedFile>, Object> function4 = this.exporter;
                if (function4 == null) {
                    throw new SandboxError("share_unavailable", "Saving files to Downloads is not available in this version.", false, 4, null);
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C09942 c09942 = new C09942(file, null);
                c09931.L$0 = str;
                c09931.L$1 = function4;
                c09931.label = 1;
                Object objWithContext2 = BuildersKt.withContext(io2, c09942, c09931);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                function3 = function4;
                objWithContext = objWithContext2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = c09931.J$0;
                        Closeable closeable2 = (Closeable) c09931.L$0;
                        try {
                            ResultKt.throwOnFailure(objWithContext);
                            closeable = closeable2;
                            SharedFile sharedFile = (SharedFile) objWithContext;
                            this.quota.settle(j, sharedFile.getSize());
                            this.onShared.invoke(sharedFile);
                            String savedAs = sharedFile.getSavedAs();
                            CloseableKt.closeFinally(closeable, null);
                            return savedAs;
                        } catch (Throwable th2) {
                            th = th2;
                            this.quota.release(j);
                            throw mapExportError(th);
                        }
                    }
                    function3 = (Function3) c09931.L$1;
                    str3 = (String) c09931.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    gatedFile = (GatedFile) objWithContext;
                    try {
                        GatedFile gatedFile2 = gatedFile;
                        size = gatedFile2.getSize();
                        this.quota.reserve(size);
                        try {
                            c09931.L$0 = gatedFile;
                            c09931.L$1 = null;
                            c09931.J$0 = size;
                            c09931.label = 3;
                            objWithContext = function3.invoke(gatedFile2, str3, c09931);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            closeable = gatedFile;
                            j = size;
                            SharedFile sharedFile2 = (SharedFile) objWithContext;
                            this.quota.settle(j, sharedFile2.getSize());
                            this.onShared.invoke(sharedFile2);
                            String savedAs2 = sharedFile2.getSavedAs();
                            CloseableKt.closeFinally(closeable, null);
                            return savedAs2;
                        } catch (Throwable th3) {
                            th = th3;
                            j = size;
                            this.quota.release(j);
                            throw mapExportError(th);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r7 = gatedFile;
                        try {
                            throw th;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(r7, th);
                            throw th5;
                        }
                    }
                }
                function3 = (Function3) c09931.L$1;
                str2 = (String) c09931.L$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            Pair pair = (Pair) objWithContext;
            if (pair == null) {
                throw new SandboxError(WorkspaceFileGate.OUTSIDE, "Only files inside /workspace can be shared.", true);
            }
            File file2 = (File) pair.component1();
            String str4 = (String) pair.component2();
            CoroutineDispatcher io3 = Dispatchers.getIO();
            AndroidSandbox$share$opened$1 androidSandbox$share$opened$1 = new AndroidSandbox$share$opened$1(this, file2, str4, null);
            c09931.L$0 = str2;
            c09931.L$1 = function3;
            c09931.label = 2;
            objWithContext = BuildersKt.withContext(io3, androidSandbox$share$opened$1, c09931);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str2;
            gatedFile = (GatedFile) objWithContext;
            GatedFile gatedFile3 = gatedFile;
            size = gatedFile3.getSize();
            this.quota.reserve(size);
            c09931.L$0 = gatedFile;
            c09931.L$1 = null;
            c09931.J$0 = size;
            c09931.label = 3;
            objWithContext = function3.invoke(gatedFile3, str3, c09931);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            closeable = gatedFile;
            j = size;
            SharedFile sharedFile3 = (SharedFile) objWithContext;
            this.quota.settle(j, sharedFile3.getSize());
            this.onShared.invoke(sharedFile3);
            String savedAs3 = sharedFile3.getSavedAs();
            CloseableKt.closeFinally(closeable, null);
            return savedAs3;
        } catch (Throwable th6) {
            th = th6;
            r7 = c09931;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$share$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$share$2", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09942 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends String>>, Object> {
        final /* synthetic */ File $file;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09942(File file, Continuation<? super C09942> continuation) {
            super(2, continuation);
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSandbox.this.new C09942(this.$file, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<? extends File, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, String>> continuation) {
            return ((C09942) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return AndroidSandbox.this.workspaceOf(this.$file);
        }
    }

    private final Throwable mapExportError(Throwable e) {
        if ((e instanceof CancellationException) || (e instanceof SandboxError)) {
            return e;
        }
        if (e instanceof FileTooLarge) {
            return new SandboxError(UploadStaging.FILE_TOO_LARGE, "At most 100 MB can be shared.", true);
        }
        if (!(e instanceof Exception)) {
            return e;
        }
        Log.w("AndroidSandbox", "export to Downloads failed", e);
        return new SandboxError("share_failed", "Saving to Downloads failed.", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<File, String> workspaceOf(File file) throws IOException {
        File canonicalFile = this.dirs.getWork().getCanonicalFile();
        File canonicalFile2 = file.getCanonicalFile();
        Intrinsics.checkNotNullExpressionValue(canonicalFile2, "getCanonicalFile(...)");
        Intrinsics.checkNotNull(canonicalFile);
        String relativeString = FilesKt.toRelativeString(canonicalFile2, canonicalFile);
        if (StringsKt.startsWith$default(relativeString, "..", false, 2, (Object) null) || relativeString.length() <= 0 || new File(relativeString).isAbsolute()) {
            relativeString = null;
        }
        if (relativeString == null) {
            return null;
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(relativeString, File.separatorChar, (String) null, 2, (Object) null);
        if (Intrinsics.areEqual(strSubstringBefore$default, relativeString)) {
            return null;
        }
        return TuplesKt.to(new File(canonicalFile, strSubstringBefore$default), StringsKt.replace$default(StringsKt.substringAfter$default(relativeString, File.separatorChar, (String) null, 2, (Object) null), File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null));
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public long freeBytes() {
        File root = this.dirs.getRoot();
        if (!root.exists()) {
            root = null;
        }
        if (root != null) {
            return root.getUsableSpace();
        }
        File parentFile = this.dirs.getRoot().getParentFile();
        if (parentFile != null) {
            return parentFile.getUsableSpace();
        }
        return 0L;
    }

    public final long workspaceBytes(WorkspaceKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return workspaceBytes(key.getWire());
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public long workspaceBytes(String workspace) throws IOException {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        File fileDir = dir(workspace);
        String name = fileDir.getName();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SizeEntry sizeEntry = this.sizes.get(name);
        if (sizeEntry != null) {
            if (jCurrentTimeMillis - sizeEntry.getAt() >= 60000) {
                sizeEntry = null;
            }
            if (sizeEntry != null) {
                return sizeEntry.getBytes();
            }
        }
        Companion companion = INSTANCE;
        Path path = fileDir.toPath();
        Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
        long jTreeBytes$app_release = companion.treeBytes$app_release(path);
        this.sizes.put(name, new SizeEntry(jTreeBytes$app_release, jCurrentTimeMillis));
        return jTreeBytes$app_release;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public synchronized String saveOutput(String workspace, String text) {
        String str;
        List<String> groupValues;
        String str2;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(text, "text");
        File fileDir = dir(workspace);
        fileDir.mkdirs();
        List<String> list = getFiles().list(fileDir, ".mika");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            Integer intOrNull = null;
            if (!it.hasNext()) {
                break;
            }
            MatchResult matchResultMatchEntire = OUT_NAME.matchEntire((String) it.next());
            if (matchResultMatchEntire != null && (groupValues = matchResultMatchEntire.getGroupValues()) != null && (str2 = groupValues.get(1)) != null) {
                intOrNull = StringsKt.toIntOrNull(str2);
            }
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        Integer num = (Integer) CollectionsKt.maxOrNull((Iterable) arrayList);
        int iIntValue = (num != null ? num.intValue() : 0) + 1;
        for (int i = 0; i < 100; i++) {
            str = ".mika/out-" + iIntValue + ".txt";
            try {
                GatedFile gatedFileCreateNew = getFiles().createNew(fileDir, str, ".mika");
                try {
                    byte[] bytes = text.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    gatedFileCreateNew.write(bytes);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(gatedFileCreateNew, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(gatedFileCreateNew, th);
                        throw th2;
                    }
                }
            } catch (SandboxError e) {
                if (!Intrinsics.areEqual(e.getCode(), WorkspaceFileGate.FILE_EXISTS)) {
                    throw new IOException("cannot save output: " + e.getCode());
                }
                iIntValue++;
            }
        }
        throw new IOException("cannot save output: too many files");
        return WebLimitsKt.WORKSPACE_PREFIX + str;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public List<ScriptEntry> scriptManifest(String skillPath) {
        Intrinsics.checkNotNullParameter(skillPath, "skillPath");
        byte[] bArr = this.skillFiles.invoke().get(skillPath + "/scripts/manifest.json");
        return bArr == null ? CollectionsKt.emptyList() : ScriptManifest.INSTANCE.parse(new String(bArr, Charsets.UTF_8));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Object prepare(Continuation<? super Unit> continuation) {
        C09911 c09911;
        if (continuation instanceof C09911) {
            c09911 = (C09911) continuation;
            if ((c09911.label & Integer.MIN_VALUE) != 0) {
                c09911.label -= Integer.MIN_VALUE;
            } else {
                c09911 = new C09911(continuation);
            }
        } else {
            c09911 = new C09911(continuation);
        }
        Object obj = c09911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09911.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.sync;
                c09911.label = 1;
                if (function1.invoke(c09911) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("AndroidSandbox", "skill sync failed", e2);
        }
        return Unit.INSTANCE;
    }

    private final byte[] getBundledClient() {
        return (byte[]) this.bundledClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncClientScript() throws SandboxError {
        Object objM9749constructorimpl;
        byte[] bundledClient = getBundledClient();
        if (bundledClient == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSandbox androidSandbox = this;
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.dirs.getGate(), this.dirs.getRootfs(), "usr/local/bin/mika", null, 4, null);
            try {
                GatedFile gatedFile = gatedFileOpenRead$default;
                boolean z = gatedFile.getSize() == ((long) bundledClient.length) && Arrays.equals(gatedFile.read(0L, bundledClient.length), bundledClient);
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        if (((Boolean) objM9749constructorimpl).booleanValue() && new File(this.dirs.getRootfs(), "usr/local/bin/mika").canExecute()) {
            return;
        }
        this.dirs.getGate().replace(this.dirs.getRootfs(), "usr/local/bin/mika", bundledClient, UnixStat.DEFAULT_DIR_PERM);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxPort
    public Object verifyScript(String str, String str2, Continuation<? super Boolean> continuation) {
        C09951 c09951;
        String str3;
        byte[] bArr;
        if (continuation instanceof C09951) {
            c09951 = (C09951) continuation;
            if ((c09951.label & Integer.MIN_VALUE) != 0) {
                c09951.label -= Integer.MIN_VALUE;
            } else {
                c09951 = new C09951(continuation);
            }
        } else {
            c09951 = new C09951(continuation);
        }
        Object objWithContext = c09951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09951.label;
        if (i != 0) {
            if (i == 1) {
                bArr = (byte[]) c09951.L$1;
                str3 = (String) c09951.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else if (i == 2) {
                bArr = (byte[]) c09951.L$1;
                str3 = (String) c09951.L$0;
                ResultKt.throwOnFailure(objWithContext);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(str3, bArr, null);
                c09951.L$0 = null;
                c09951.L$1 = null;
                c09951.label = 3;
                objWithContext = BuildersKt.withContext(io2, anonymousClass3, c09951);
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
        ResultKt.throwOnFailure(objWithContext);
        String str4 = str + "/" + str2;
        byte[] bArr2 = this.skillFiles.invoke().get(str4);
        if (bArr2 == null) {
            return Boxing.boxBoolean(false);
        }
        CoroutineDispatcher io3 = Dispatchers.getIO();
        C09962 c09962 = new C09962(str4, bArr2, null);
        c09951.L$0 = str4;
        c09951.L$1 = bArr2;
        c09951.label = 1;
        objWithContext = BuildersKt.withContext(io3, c09962, c09951);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = str4;
        bArr = bArr2;
        if (((Boolean) objWithContext).booleanValue()) {
            return Boxing.boxBoolean(true);
        }
        c09951.L$0 = str3;
        c09951.L$1 = bArr;
        c09951.label = 2;
        if (prepare(c09951) == coroutine_suspended) {
            return coroutine_suspended;
        }
        CoroutineDispatcher io4 = Dispatchers.getIO();
        AnonymousClass3 anonymousClass4 = new AnonymousClass3(str3, bArr, null);
        c09951.L$0 = null;
        c09951.L$1 = null;
        c09951.label = 3;
        objWithContext = BuildersKt.withContext(io4, anonymousClass4, c09951);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objWithContext;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$verifyScript$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$verifyScript$2", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ byte[] $expected;
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09962(String str, byte[] bArr, Continuation<? super C09962> continuation) {
            super(2, continuation);
            this.$rel = str;
            this.$expected = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSandbox.this.new C09962(this.$rel, this.$expected, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(SkillsSync.INSTANCE.matches$app_release(AndroidSandbox.this.dirs, this.$rel, this.$expected));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$verifyScript$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$verifyScript$3", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ byte[] $expected;
        final /* synthetic */ String $rel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, byte[] bArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$rel = str;
            this.$expected = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSandbox.this.new AnonymousClass3(this.$rel, this.$expected, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(SkillsSync.INSTANCE.matches$app_release(AndroidSandbox.this.dirs, this.$rel, this.$expected));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$bridgeFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "path", "name"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$bridgeFor$1", f = "AndroidSandbox.kt", i = {}, l = {472, 473}, m = "invokeSuspend", n = {}, s = {})
    static final class C09881 extends SuspendLambda implements Function3<String, String, Continuation<? super String>, Object> {
        final /* synthetic */ String $workspace;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09881(String str, Continuation<? super C09881> continuation) {
            super(3, continuation);
            this.$workspace = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, String str2, Continuation<? super String> continuation) {
            C09881 c09881 = AndroidSandbox.this.new C09881(this.$workspace, continuation);
            c09881.L$0 = str;
            c09881.L$1 = str2;
            return c09881.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.AndroidSandbox$bridgeFor$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidSandbox.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.AndroidSandbox$bridgeFor$1$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends String>>, Object> {
            final /* synthetic */ String $name;
            final /* synthetic */ String $path;
            final /* synthetic */ String $workspace;
            int label;
            final /* synthetic */ AndroidSandbox this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01711(AndroidSandbox androidSandbox, String str, String str2, String str3, Continuation<? super C01711> continuation) {
                super(2, continuation);
                this.this$0 = androidSandbox;
                this.$workspace = str;
                this.$path = str2;
                this.$name = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01711(this.this$0, this.$workspace, this.$path, this.$name, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, ? extends String>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Pair<? extends File, String>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, String>> continuation) {
                return ((C01711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return ShareRules.INSTANCE.check(this.this$0, this.$workspace, this.$path, this.$name);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException, SandboxError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new C01711(AndroidSandbox.this, this.$workspace, str, str2, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            Pair pair = (Pair) obj;
            File file = (File) pair.component1();
            String str3 = (String) pair.component2();
            this.label = 2;
            obj = AndroidSandbox.this.share(file, str3, this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SandboxBridge bridgeFor(String workspace, final boolean network, Function1<? super String, Unit> onProgress, PhoneCommandHandler phone) {
        return new SandboxBridge(onProgress, new C09881(workspace, null), new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidSandbox.bridgeFor$lambda$41(this.f$0, network);
            }
        }, phone != null ? new AndroidSandbox$bridgeFor$3$1(phone, null) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> standIns() {
        String[] list = this.dirs.getProcStandIns().list();
        List<String> listSorted = list != null ? ArraysKt.sorted(list) : null;
        return listSorted == null ? CollectionsKt.emptyList() : listSorted;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeResolvConf() throws SandboxError {
        Object objM9749constructorimpl;
        Function0<List<String>> function0 = this.dnsServers;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        List<String> listEmptyList = (List) objM9749constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<String> fallback_dns = listEmptyList;
        if (fallback_dns.isEmpty()) {
            fallback_dns = AndroidSandboxKt.getFALLBACK_DNS();
        }
        WorkspaceFileGate files = getFiles();
        File rootfs = this.dirs.getRootfs();
        byte[] bytes = CollectionsKt.joinToString$default(fallback_dns, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidSandbox.writeResolvConf$lambda$44((String) obj);
            }
        }, 30, null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        WorkspaceFileGate.replace$default(files, rootfs, "etc/resolv.conf", bytes, 0, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence writeResolvConf$lambda$44(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "nameserver " + it + StringUtils.LF;
    }

    /* JADX INFO: compiled from: AndroidSandbox.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011JP\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0080@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox$Companion;", "", "<init>", "()V", "OUT_NAME", "Lkotlin/text/Regex;", "versionOf", "", "context", "Landroid/content/Context;", "dns", "", "dns$app_release", "treeBytes", "", "root", "Ljava/nio/file/Path;", "treeBytes$app_release", "launch", "Lcom/wangzan101/mika/cap/sandbox/ProcOutcome;", "cmd", "env", "", "limitMs", RootControl.KEY_START, "Lkotlin/Function1;", "Ljava/lang/ProcessBuilder;", "Ljava/lang/Process;", "launch$app_release", "(Ljava/util/List;Ljava/util/Map;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "abandon", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String versionOf(Context context) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            String str = (String) objM9749constructorimpl;
            return str == null ? "" : str;
        }

        public final List<String> dns$app_release(Context context) {
            Network activeNetwork;
            LinkProperties linkProperties;
            Intrinsics.checkNotNullParameter(context, "context");
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                List<InetAddress> dnsServers = linkProperties.getDnsServers();
                Intrinsics.checkNotNullExpressionValue(dnsServers, "getDnsServers(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = dnsServers.iterator();
                while (it.hasNext()) {
                    String hostAddress = ((InetAddress) it.next()).getHostAddress();
                    if (hostAddress != null) {
                        arrayList.add(hostAddress);
                    }
                }
                return arrayList;
            }
            return CollectionsKt.emptyList();
        }

        public final long treeBytes$app_release(Path root) throws IOException {
            Intrinsics.checkNotNullParameter(root, "root");
            if (!Files.isDirectory(root, LinkOption.NOFOLLOW_LINKS)) {
                return 0L;
            }
            final Ref.LongRef longRef = new Ref.LongRef();
            Files.walkFileTree(root, new SimpleFileVisitor<Path>() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$treeBytes$1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    if (attrs.isRegularFile()) {
                        longRef.element += attrs.size();
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(exc, "exc");
                    return FileVisitResult.CONTINUE;
                }
            });
            return longRef.element;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x012d A[Catch: CancellationException -> 0x007f, TryCatch #0 {CancellationException -> 0x007f, blocks: (B:22:0x0067, B:49:0x0155, B:25:0x007a, B:42:0x0125, B:44:0x012d, B:45:0x0130), top: B:70:0x002a }] */
        /* JADX WARN: Code duplicated, block: B:47:0x014d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:48:0x014e  */
        /* JADX WARN: Code duplicated, block: B:51:0x017a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x017b  */
        /* JADX WARN: Code duplicated, block: B:76:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v11 */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v13 */
        /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.lang.Process] */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r25v0, types: [com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion] */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Process] */
        /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Process] */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Process] */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r4v0, types: [int] */
        /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.lang.Process] */
        public final Object launch$app_release(List<String> list, Map<String, String> map, long j, Function1<? super ProcessBuilder, ? extends Process> function1, Continuation<? super ProcOutcome> continuation) throws IOException {
            AndroidSandbox$Companion$launch$1 androidSandbox$Companion$launch$1;
            ?? r2;
            long jNanoTime;
            Ref.ObjectRef objectRef;
            final long j2;
            final OutputCollector outputCollector;
            Thread threadThread$default;
            OutputCollector outputCollector2;
            final ?? r11;
            Thread thread;
            long j3;
            boolean zBooleanValue;
            Object objRunInterruptible;
            boolean z;
            final Thread thread2;
            long j4;
            ?? r12;
            int iIntValue;
            CoroutineDispatcher io2;
            Function0 function0;
            int i;
            Thread thread3;
            long j5;
            OutputCollector outputCollector3;
            if (continuation instanceof AndroidSandbox$Companion$launch$1) {
                androidSandbox$Companion$launch$1 = (AndroidSandbox$Companion$launch$1) continuation;
                if ((androidSandbox$Companion$launch$1.label & Integer.MIN_VALUE) != 0) {
                    androidSandbox$Companion$launch$1.label -= Integer.MIN_VALUE;
                } else {
                    androidSandbox$Companion$launch$1 = new AndroidSandbox$Companion$launch$1(this, continuation);
                }
            } else {
                androidSandbox$Companion$launch$1 = new AndroidSandbox$Companion$launch$1(this, continuation);
            }
            Object obj = androidSandbox$Companion$launch$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            final ?? r4 = androidSandbox$Companion$launch$1.label;
            try {
                try {
                    try {
                        if (r4 == 0) {
                            ResultKt.throwOnFailure(obj);
                            jNanoTime = System.nanoTime();
                            objectRef = new Ref.ObjectRef();
                            CoroutineContext coroutineContextPlus = AndroidSandboxKt.launcherThread.plus(NonCancellable.INSTANCE);
                            AndroidSandbox$Companion$launch$3 androidSandbox$Companion$launch$3 = new AndroidSandbox$Companion$launch$3(objectRef, function1, list, map, null);
                            androidSandbox$Companion$launch$1.L$0 = objectRef;
                            androidSandbox$Companion$launch$1.J$0 = j;
                            androidSandbox$Companion$launch$1.J$1 = jNanoTime;
                            androidSandbox$Companion$launch$1.label = 1;
                            if (BuildersKt.withContext(coroutineContextPlus, androidSandbox$Companion$launch$3, androidSandbox$Companion$launch$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            j2 = j;
                        } else {
                            if (r4 != 1) {
                                if (r4 == 2) {
                                    j3 = androidSandbox$Companion$launch$1.J$0;
                                    thread = (Thread) androidSandbox$Companion$launch$1.L$2;
                                    outputCollector2 = (OutputCollector) androidSandbox$Companion$launch$1.L$1;
                                    Process process = (Process) androidSandbox$Companion$launch$1.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    r11 = process;
                                    zBooleanValue = ((Boolean) obj).booleanValue();
                                    if (!zBooleanValue) {
                                        r11.destroyForcibly();
                                    }
                                    CoroutineDispatcher io3 = Dispatchers.getIO();
                                    Function0 function2 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Integer.valueOf(r11.waitFor());
                                        }
                                    };
                                    androidSandbox$Companion$launch$1.L$0 = r11;
                                    androidSandbox$Companion$launch$1.L$1 = outputCollector2;
                                    androidSandbox$Companion$launch$1.L$2 = thread;
                                    androidSandbox$Companion$launch$1.J$0 = j3;
                                    androidSandbox$Companion$launch$1.Z$0 = zBooleanValue;
                                    androidSandbox$Companion$launch$1.label = 3;
                                    objRunInterruptible = InterruptibleKt.runInterruptible(io3, function2, androidSandbox$Companion$launch$1);
                                    if (objRunInterruptible == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    long j6 = j3;
                                    z = zBooleanValue;
                                    obj = objRunInterruptible;
                                    thread2 = thread;
                                    j4 = j6;
                                    r12 = r11;
                                    iIntValue = ((Number) obj).intValue();
                                    io2 = Dispatchers.getIO();
                                    function0 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AndroidSandbox.Companion.launch$lambda$7(thread2);
                                        }
                                    };
                                    androidSandbox$Companion$launch$1.L$0 = r12;
                                    androidSandbox$Companion$launch$1.L$1 = outputCollector2;
                                    androidSandbox$Companion$launch$1.L$2 = thread2;
                                    androidSandbox$Companion$launch$1.J$0 = j4;
                                    androidSandbox$Companion$launch$1.Z$0 = z;
                                    androidSandbox$Companion$launch$1.I$0 = iIntValue;
                                    androidSandbox$Companion$launch$1.label = 4;
                                    if (InterruptibleKt.runInterruptible(io2, function0, androidSandbox$Companion$launch$1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r2 = r12;
                                    i = iIntValue;
                                    long j7 = j4;
                                    thread3 = thread2;
                                    j5 = j7;
                                    outputCollector3 = outputCollector2;
                                    if (thread3.isAlive()) {
                                        Result.Companion companion = Result.INSTANCE;
                                        r2.getInputStream().close();
                                        Result.m9749constructorimpl(Unit.INSTANCE);
                                    }
                                    Pair<byte[], Long> pairSnapshot = outputCollector3.snapshot();
                                    return new ProcOutcome(i, pairSnapshot.component1(), pairSnapshot.component2().longValue(), !z, (System.nanoTime() - j5) / ((long) 1000000));
                                }
                                if (r4 != 3) {
                                    if (r4 != 4) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    int i2 = androidSandbox$Companion$launch$1.I$0;
                                    z = androidSandbox$Companion$launch$1.Z$0;
                                    j5 = androidSandbox$Companion$launch$1.J$0;
                                    thread3 = (Thread) androidSandbox$Companion$launch$1.L$2;
                                    outputCollector3 = (OutputCollector) androidSandbox$Companion$launch$1.L$1;
                                    r2 = (Process) androidSandbox$Companion$launch$1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        i = i2;
                                        r2 = r2;
                                        if (thread3.isAlive()) {
                                            try {
                                                Result.Companion companion2 = Result.INSTANCE;
                                                r2.getInputStream().close();
                                                Result.m9749constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                Result.Companion companion3 = Result.INSTANCE;
                                                Result.m9749constructorimpl(ResultKt.createFailure(th));
                                            }
                                        }
                                        Pair<byte[], Long> pairSnapshot2 = outputCollector3.snapshot();
                                        return new ProcOutcome(i, pairSnapshot2.component1(), pairSnapshot2.component2().longValue(), !z, (System.nanoTime() - j5) / ((long) 1000000));
                                    } catch (CancellationException e) {
                                        e = e;
                                        abandon(r2);
                                        throw e;
                                    }
                                }
                                z = androidSandbox$Companion$launch$1.Z$0;
                                j4 = androidSandbox$Companion$launch$1.J$0;
                                thread2 = (Thread) androidSandbox$Companion$launch$1.L$2;
                                outputCollector2 = (OutputCollector) androidSandbox$Companion$launch$1.L$1;
                                Process process2 = (Process) androidSandbox$Companion$launch$1.L$0;
                                ResultKt.throwOnFailure(obj);
                                r12 = process2;
                                iIntValue = ((Number) obj).intValue();
                                io2 = Dispatchers.getIO();
                                function0 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AndroidSandbox.Companion.launch$lambda$7(thread2);
                                    }
                                };
                                androidSandbox$Companion$launch$1.L$0 = r12;
                                androidSandbox$Companion$launch$1.L$1 = outputCollector2;
                                androidSandbox$Companion$launch$1.L$2 = thread2;
                                androidSandbox$Companion$launch$1.J$0 = j4;
                                androidSandbox$Companion$launch$1.Z$0 = z;
                                androidSandbox$Companion$launch$1.I$0 = iIntValue;
                                androidSandbox$Companion$launch$1.label = 4;
                                if (InterruptibleKt.runInterruptible(io2, function0, androidSandbox$Companion$launch$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r2 = r12;
                                i = iIntValue;
                                long j8 = j4;
                                thread3 = thread2;
                                j5 = j8;
                                outputCollector3 = outputCollector2;
                                if (thread3.isAlive()) {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    r2.getInputStream().close();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                }
                                Pair<byte[], Long> pairSnapshot3 = outputCollector3.snapshot();
                                return new ProcOutcome(i, pairSnapshot3.component1(), pairSnapshot3.component2().longValue(), !z, (System.nanoTime() - j5) / ((long) 1000000));
                            }
                            jNanoTime = androidSandbox$Companion$launch$1.J$1;
                            j2 = androidSandbox$Companion$launch$1.J$0;
                            objectRef = (Ref.ObjectRef) androidSandbox$Companion$launch$1.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        JobKt.ensureActive(androidSandbox$Companion$launch$1.get$context());
                        r4.getOutputStream().close();
                        CoroutineDispatcher io4 = Dispatchers.getIO();
                        Function0 function3 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(AndroidSandbox.Companion.launch$lambda$5(r4, j2));
                            }
                        };
                        androidSandbox$Companion$launch$1.L$0 = r4;
                        androidSandbox$Companion$launch$1.L$1 = outputCollector;
                        androidSandbox$Companion$launch$1.L$2 = threadThread$default;
                        androidSandbox$Companion$launch$1.J$0 = jNanoTime;
                        androidSandbox$Companion$launch$1.label = 2;
                        Object objRunInterruptible2 = InterruptibleKt.runInterruptible(io4, function3, androidSandbox$Companion$launch$1);
                        if (objRunInterruptible2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        long j9 = jNanoTime;
                        outputCollector2 = outputCollector;
                        r11 = r4;
                        obj = objRunInterruptible2;
                        thread = threadThread$default;
                        j3 = j9;
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        if (!zBooleanValue) {
                            r11.destroyForcibly();
                        }
                        CoroutineDispatcher io5 = Dispatchers.getIO();
                        Function0 function4 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(r11.waitFor());
                            }
                        };
                        androidSandbox$Companion$launch$1.L$0 = r11;
                        androidSandbox$Companion$launch$1.L$1 = outputCollector2;
                        androidSandbox$Companion$launch$1.L$2 = thread;
                        androidSandbox$Companion$launch$1.J$0 = j3;
                        androidSandbox$Companion$launch$1.Z$0 = zBooleanValue;
                        androidSandbox$Companion$launch$1.label = 3;
                        objRunInterruptible = InterruptibleKt.runInterruptible(io5, function4, androidSandbox$Companion$launch$1);
                        if (objRunInterruptible == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        long j10 = j3;
                        z = zBooleanValue;
                        obj = objRunInterruptible;
                        thread2 = thread;
                        j4 = j10;
                        r12 = r11;
                        iIntValue = ((Number) obj).intValue();
                        io2 = Dispatchers.getIO();
                        function0 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AndroidSandbox.Companion.launch$lambda$7(thread2);
                            }
                        };
                        androidSandbox$Companion$launch$1.L$0 = r12;
                        androidSandbox$Companion$launch$1.L$1 = outputCollector2;
                        androidSandbox$Companion$launch$1.L$2 = thread2;
                        androidSandbox$Companion$launch$1.J$0 = j4;
                        androidSandbox$Companion$launch$1.Z$0 = z;
                        androidSandbox$Companion$launch$1.I$0 = iIntValue;
                        androidSandbox$Companion$launch$1.label = 4;
                        if (InterruptibleKt.runInterruptible(io2, function0, androidSandbox$Companion$launch$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = r12;
                        i = iIntValue;
                        long j11 = j4;
                        thread3 = thread2;
                        j5 = j11;
                        outputCollector3 = outputCollector2;
                        if (thread3.isAlive()) {
                            Result.Companion companion5 = Result.INSTANCE;
                            r2.getInputStream().close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        }
                        Pair<byte[], Long> pairSnapshot4 = outputCollector3.snapshot();
                        return new ProcOutcome(i, pairSnapshot4.component1(), pairSnapshot4.component2().longValue(), !z, (System.nanoTime() - j5) / ((long) 1000000));
                    } catch (CancellationException e2) {
                        e = e2;
                        r2 = r4;
                        abandon(r2);
                        throw e;
                    }
                    Object obj2 = objectRef.element;
                    Intrinsics.checkNotNull(obj2);
                    r4 = (Process) obj2;
                    outputCollector = new OutputCollector(0, 1, null);
                    threadThread$default = ThreadsKt.thread$default(false, true, null, "mika-sandbox-output", 0, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AndroidSandbox.Companion.launch$lambda$4(r4, outputCollector);
                        }
                    }, 21, null);
                } catch (CancellationException e3) {
                    e = e3;
                    r2 = r12;
                }
            } catch (CancellationException e4) {
                Process process3 = (Process) r4.element;
                if (process3 != null) {
                    abandon(process3);
                }
                throw e4;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object launch$app_release$default(Companion companion, List list, Map map, long j, Function1 function1, Continuation continuation, int i, Object obj) {
            if ((i & 8) != 0) {
                function1 = AndroidSandbox$Companion$launch$2.INSTANCE;
            }
            return companion.launch$app_release(list, map, j, function1, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit launch$lambda$4(Process process, OutputCollector outputCollector) {
            Companion companion = AndroidSandbox.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                InputStream inputStream = process.getInputStream();
                try {
                    outputCollector.drain(inputStream);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStream, null);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean launch$lambda$5(Process process, long j) {
            return process.waitFor(j, TimeUnit.MILLISECONDS);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit launch$lambda$7(Thread thread) throws InterruptedException {
            thread.join(2000L);
            return Unit.INSTANCE;
        }

        private final void abandon(final Process p) {
            p.destroy();
            ThreadsKt.thread$default(false, true, null, "mika-sandbox-reaper", 0, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.AndroidSandbox$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AndroidSandbox.Companion.abandon$lambda$9(p);
                }
            }, 21, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit abandon$lambda$9(Process process) {
            if (!process.waitFor(3000L, TimeUnit.MILLISECONDS)) {
                process.destroyForcibly();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject bridgeFor$lambda$41(AndroidSandbox androidSandbox, boolean z) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", androidSandbox.version);
        JsonElementBuildersKt.put(jsonObjectBuilder, "network", Boolean.valueOf(z));
        JsonElementBuildersKt.put(jsonObjectBuilder, VoiceVendors.F_WORKSPACE, SandboxPaths.WORKSPACE);
        return jsonObjectBuilder.build();
    }
}
