package com.wangzan101.mika.chat.ui;

import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.cap.sandbox.ImportResult;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.chat.BranchCopyResult;
import com.wangzan101.mika.chat.BranchWorkspace;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.chat.DeleteBatch;
import com.wangzan101.mika.chat.DeleteImpact;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.chat.ProjectDeleteImpact;
import com.wangzan101.mika.chat.ProjectStore;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.chat.SharedDraftAttachment;
import com.wangzan101.mika.chat.SharedDraftStore;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.core.learn.skills.SkillNote;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.files.ui.LibraryAddPlan;
import com.wangzan101.mika.files.ui.LibraryAttachmentResult;
import com.wangzan101.mika.files.ui.LibraryFileHandle;
import com.wangzan101.mika.files.ui.LibraryMergeResult;
import com.wangzan101.mika.files.ui.LibraryStaged;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.memory.RunNotes;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.task.QueuedSource;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.VoicePlayback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u001e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u009c\u00032\u00020\u0001:\u0002\u009c\u0003B\u0083\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005\u0012%\b\u0002\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010\u0012\u001e\b\u0002\u0010\u0018\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0019\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b\u0012\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d0\u0005\u0012\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001f0\u0005\u0012\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010\u0012\u001c\b\u0002\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0010\u0012\u001c\b\u0002\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00050\u0010\u0012\u001a\b\u0002\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020$0\u00190\u0005\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\u0014\b\u0002\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001f0\u0005\u0012\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u0014\b\u0002\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u001f0\u0005\u0012\u0014\b\u0002\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001f0\u0005\u0012\u0014\b\u0002\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u001f0\u0005\u0012N\b\u0002\u00100\u001aH\b\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u001f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(2\u0012\n\u0012\b\u0012\u0004\u0012\u00020403\u0012\u0006\u0012\u0004\u0018\u00010\u000101\u0012?\b\u0002\u00105\u001a9\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u001f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(2\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u001f03\u0012\u0006\u0012\u0004\u0018\u00010\u000106\u0012\b\b\u0002\u00108\u001a\u000209\u0012\u0014\b\u0002\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u001f0\u0005\u0012\u0014\b\u0002\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u001f0\u0005\u00128\b\u0002\u0010>\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\u000e06\u0012\u0014\b\u0002\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u001f0\u0005\u0012\u0014\b\u0002\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110C0\u0005\u0012\u000e\b\u0002\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u001b\u0012\u0014\b\u0002\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020G0\u0010\u0012$\b\u0002\u0010H\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000106\u0012\u0010\b\u0002\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0\u0005\u0012\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020I0\u001b\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010N\u0012\u0014\b\u0002\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010Q\u0012\u0014\b\u0002\u0010R\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010T\u001a\u00020U\u0012\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b\u0012\u000e\b\u0002\u0010W\u001a\b\u0012\u0004\u0012\u00020I0\u001b\u0012$\b\u0002\u0010X\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000106\u0012\u000e\b\u0002\u0010Y\u001a\b\u0012\u0004\u0012\u00020I0\u001b\u0012\u000e\b\u0002\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u0005\u0012\u000e\b\u0002\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u000e\b\u0002\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012*\b\u0002\u0010^\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000101\u0012\u0014\b\u0002\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020I0\u0010\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u00010a\u0012\u0014\b\u0002\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020c0\u0010\u0012$\b\u0002\u0010d\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000106\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u00010f\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u00010h¢\u0006\u0004\bi\u0010jJ\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Ë\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0003\bÏ\u0001J\u0010\u0010ì\u0001\u001a\u00020I2\u0007\u0010í\u0001\u001a\u00020\u0011J\u0007\u0010î\u0001\u001a\u00020IJ\u000f\u0010ó\u0001\u001a\u00020I2\u0006\u0010?\u001a\u00020\u0011J\u0007\u0010ô\u0001\u001a\u00020IJ\u000f\u0010^\u001a\u00020I2\u0007\u0010õ\u0001\u001a\u00020\u0011J\u0013\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u00112\b\u0010\u0086\u0002\u001a\u00030\u0087\u0002J\u0011\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0011J\u0007\u0010\u0089\u0002\u001a\u00020\u000eJ\u0007\u0010\u008a\u0002\u001a\u00020\u000eJ\u0007\u0010\u008b\u0002\u001a\u00020IJ\u000f\u0010\u008c\u0002\u001a\u00020I2\u0006\u0010\u0017\u001a\u00020\u0011J\u000f\u0010\u008d\u0002\u001a\u00020I2\u0006\u0010\u0017\u001a\u00020\u0011J\u000f\u0010\u008e\u0002\u001a\u00020I2\u0006\u0010\u0017\u001a\u00020\u0011J\u001a\u0010\u008f\u0002\u001a\u00020I2\u0007\u0010\u0090\u0002\u001a\u00020\u00112\b\u0010\u0091\u0002\u001a\u00030\u0092\u0002J\u001f\u0010\u0093\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0095\u00020\u001f0\u0094\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011J+\u0010\u0096\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00192\r\u0010\u0097\u0002\u001a\b\u0012\u0004\u0012\u00020\u00110\u001fH\u0086@¢\u0006\u0003\u0010\u0098\u0002J\u0011\u0010\u0099\u0002\u001a\u00020I2\b\u0010ø\u0001\u001a\u00030Ü\u0001J\u001f\u0010\u009a\u0002\u001a\f\u0012\u0005\u0012\u00030ç\u0001\u0018\u00010\u009b\u00022\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0003\b\u009c\u0002J(\u0010\u009d\u0002\u001a\f\u0012\u0005\u0012\u00030ç\u0001\u0018\u00010\u009b\u00022\u0007\u0010í\u0001\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0003\b\u009e\u0002J\u0010\u0010\u009f\u0002\u001a\u00020c2\u0007\u0010í\u0001\u001a\u00020\u0011J\u0010\u0010 \u0002\u001a\u00020I2\u0007\u0010í\u0001\u001a\u00020\u0011J\u0010\u0010¡\u0002\u001a\u00020I2\u0007\u0010\u0090\u0002\u001a\u00020\u0011J\u0014\u0010¢\u0002\u001a\u00020I2\u000b\b\u0002\u0010í\u0001\u001a\u0004\u0018\u00010\u0011J\u0007\u0010£\u0002\u001a\u00020\u000eJ\u0010\u0010¤\u0002\u001a\u00020G2\u0007\u0010\u0090\u0002\u001a\u00020\u0011J\u0010\u0010¥\u0002\u001a\u00020I2\u0007\u0010\u0090\u0002\u001a\u00020\u0011J\u0007\u0010¦\u0002\u001a\u00020IJ\u0017\u0010§\u0002\u001a\u00020I2\u000e\u0010\u0097\u0002\u001a\t\u0012\u0004\u0012\u00020\u00110¨\u0002J\u0019\u0010©\u0002\u001a\u00020I2\u0007\u0010\u0090\u0002\u001a\u00020\u00112\u0007\u0010ª\u0002\u001a\u00020\u0011J\u0019\u0010«\u0002\u001a\u00020I2\u0007\u0010\u0090\u0002\u001a\u00020\u00112\u0007\u0010¬\u0002\u001a\u00020\u000eJ\u0010\u0010\u00ad\u0002\u001a\u00020\u000e2\u0007\u0010\u0090\u0002\u001a\u00020\u0011J\u0010\u0010®\u0002\u001a\u00020I2\u0007\u0010\u0090\u0002\u001a\u00020\u0011J\u0017\u0010¯\u0002\u001a\u00020I2\u000e\u0010\u0097\u0002\u001a\t\u0012\u0004\u0012\u00020\u00110¨\u0002J\u0018\u0010°\u0002\u001a\u00030±\u00022\u000e\u0010\u0097\u0002\u001a\t\u0012\u0004\u0012\u00020\u00110¨\u0002J\u0019\u0010²\u0002\u001a\u0005\u0018\u00010±\u00022\u0007\u0010³\u0002\u001a\u00020\u0011¢\u0006\u0003\u0010´\u0002J\u0019\u0010µ\u0002\u001a\u0005\u0018\u00010±\u00022\u0007\u0010³\u0002\u001a\u00020\u0011¢\u0006\u0003\u0010´\u0002J\u0007\u0010¶\u0002\u001a\u00020IJ\u001c\u0010·\u0002\u001a\u0004\u0018\u00010\u00112\b\u0010¸\u0002\u001a\u00030±\u0002H\u0086@¢\u0006\u0003\u0010¹\u0002J\u001d\u0010º\u0002\u001a\u0005\u0018\u00010»\u00022\b\u0010¼\u0002\u001a\u00030±\u0002H\u0086@¢\u0006\u0003\u0010¹\u0002J!\u0010½\u0002\u001a\u00020I2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0011JU\u0010¾\u0002\u001a\u00020I2\u0006\u0010\u0017\u001a\u00020\u00112\r\u0010¿\u0002\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f2*\u0010À\u0002\u001a%\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Á\u000203\u0012\u0006\u0012\u0004\u0018\u00010\u000101H\u0000¢\u0006\u0006\bÂ\u0002\u0010Ã\u0002J\u0007\u0010Ä\u0002\u001a\u00020\u0011J\u0007\u0010Å\u0002\u001a\u00020\u0011J\"\u0010Æ\u0002\u001a\u0005\u0018\u00010Ç\u00022\u0006\u0010\u0017\u001a\u00020\u00112\u000e\u0010È\u0002\u001a\t\u0012\u0005\u0012\u00030É\u00020\u001fJ,\u0010Ê\u0002\u001a\u00030Ë\u00022\u0006\u0010\u0017\u001a\u00020\u00112\u000e\u0010Ì\u0002\u001a\t\u0012\u0005\u0012\u00030Í\u00020\u001f2\n\b\u0002\u0010Î\u0002\u001a\u00030±\u0002J8\u0010Ï\u0002\u001a\u00030Ð\u00022\u0006\u0010\u0017\u001a\u00020\u00112\u0007\u0010Ñ\u0002\u001a\u0002072\f\b\u0002\u0010Ò\u0002\u001a\u0005\u0018\u00010É\u00022\u000f\b\u0002\u0010Ó\u0002\u001a\b\u0012\u0004\u0012\u00020I0\u001bJ\u0010\u0010Ô\u0002\u001a\u00020\u000e2\u0007\u0010Ñ\u0002\u001a\u000207J\u0010\u0010Õ\u0002\u001a\u00020I2\u0007\u0010Ö\u0002\u001a\u00020\u0011J\u0007\u0010×\u0002\u001a\u00020IJ\u001e\u0010Ø\u0002\u001a\t\u0012\u0005\u0012\u00030û\u00010\u001f2\u000e\u0010Ù\u0002\u001a\t\u0012\u0005\u0012\u00030û\u00010\u001fJ\u000f\u0010Ú\u0002\u001a\u00020I2\u0006\u0010?\u001a\u00020\u0011J\u0015\u0010Û\u0002\u001a\b\u0012\u0004\u0012\u00020\u00110\u001fH\u0000¢\u0006\u0003\bÜ\u0002J\u001e\u0010Ý\u0002\u001a\u00020I2\r\u0010Þ\u0002\u001a\b\u0012\u0004\u0012\u00020\u00110\u001fH\u0000¢\u0006\u0003\bß\u0002J:\u0010à\u0002\u001a\u00020\u000e2\b\u0010á\u0002\u001a\u00030â\u00022\t\b\u0002\u0010ã\u0002\u001a\u00020\u000e2\u0010\b\u0002\u0010ä\u0002\u001a\t\u0012\u0005\u0012\u00030å\u00020\u001f2\n\b\u0002\u0010Î\u0002\u001a\u00030±\u0002J\u0007\u0010æ\u0002\u001a\u00020\u000eJ\u0007\u0010ç\u0002\u001a\u00020IJ\u0019\u0010è\u0002\u001a\u00020I2\b\u0010é\u0002\u001a\u00030ê\u00022\u0006\u0010?\u001a\u00020\u0011J\u0007\u0010ë\u0002\u001a\u00020IJ\u0019\u0010ì\u0002\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00112\b\u0010í\u0002\u001a\u00030î\u0002J\u0007\u0010ï\u0002\u001a\u00020IJ\u0010\u0010ð\u0002\u001a\u00020\u000e2\u0007\u0010\u0090\u0002\u001a\u00020\u0011J\u0012\u0010ñ\u0002\u001a\u0004\u0018\u00010\u00112\u0007\u0010\u0090\u0002\u001a\u00020\u0011J\u0010\u0010ò\u0002\u001a\u00020\u000e2\u0007\u0010ó\u0002\u001a\u00020\u0011J\u0012\u0010ô\u0002\u001a\u0004\u0018\u00010\u00112\u0007\u0010ó\u0002\u001a\u00020\u0011J\u0007\u0010õ\u0002\u001a\u00020IJ\u0007\u0010ö\u0002\u001a\u00020IJ\u0007\u0010÷\u0002\u001a\u00020IJ\u0007\u0010ø\u0002\u001a\u00020IJ\u0007\u0010ù\u0002\u001a\u00020IJ\u0007\u0010ú\u0002\u001a\u00020IJ\u0007\u0010û\u0002\u001a\u00020IJ\u000f\u0010ü\u0002\u001a\u00020I2\u0006\u0010?\u001a\u00020\u0011J\u0011\u0010ý\u0002\u001a\u00020I2\b\u0010³\u0002\u001a\u00030±\u0002J\u0011\u0010þ\u0002\u001a\u00020I2\b\u0010³\u0002\u001a\u00030±\u0002J\u0007\u0010ÿ\u0002\u001a\u00020IJ\u0007\u0010\u0080\u0003\u001a\u00020IJ\u0007\u0010\u0081\u0003\u001a\u00020IJ\u0007\u0010\u0082\u0003\u001a\u00020IJ\u0007\u0010\u0083\u0003\u001a\u00020IJ\u0007\u0010\u0084\u0003\u001a\u00020IJ\u0010\u0010\u0085\u0003\u001a\u00020I2\u0007\u0010\u0086\u0003\u001a\u00020\u0011J\u0010\u0010\u0087\u0003\u001a\u00020I2\u0007\u0010\u0086\u0003\u001a\u00020\u0011J\u0010\u0010\u0088\u0003\u001a\u00020I2\u0007\u0010\u0089\u0003\u001a\u00020\u000eJ\u0019\u0010\u008a\u0003\u001a\u00020I2\u0007\u0010\u0086\u0003\u001a\u00020\u00112\u0007\u0010\u008b\u0003\u001a\u00020\u0011J\u0010\u0010\u008c\u0003\u001a\u00020I2\u0007\u0010\u0086\u0003\u001a\u00020\u0011J\u0019\u0010\u008d\u0003\u001a\u00030\u008e\u00032\u0007\u0010\u0086\u0003\u001a\u00020\u0011H\u0000¢\u0006\u0003\b\u008f\u0003J\u0011\u0010\u0090\u0003\u001a\u00020\u00112\b\u0010\u0091\u0003\u001a\u00030\u0092\u0003J\u001a\u0010\u0093\u0003\u001a\u00020I2\u0007\u0010\u0094\u0003\u001a\u00020\u00112\b\u0010\u0091\u0003\u001a\u00030\u0092\u0003J\u001a\u0010\u0095\u0003\u001a\u00020I2\u0007\u0010\u0094\u0003\u001a\u00020\u00112\b\u0010\u0091\u0003\u001a\u00030\u0092\u0003J\u001a\u0010\u0096\u0003\u001a\u00020I2\u0007\u0010\u0094\u0003\u001a\u00020\u00112\b\u0010\u0091\u0003\u001a\u00030\u0092\u0003J\u001c\u0010\u0097\u0003\u001a\b\u0012\u0004\u0012\u00020\u00110\u001f2\r\u0010\u0097\u0002\u001a\b\u0012\u0004\u0012\u00020\u00110\u001fJ\u0011\u0010\u0098\u0003\u001a\u00020I2\b\u0010\u0091\u0003\u001a\u00030\u0099\u0003J\u001a\u0010\u009a\u0003\u001a\u00020I2\u0007\u0010\u0094\u0003\u001a\u00020\u00112\b\u0010\u0091\u0003\u001a\u00030\u0099\u0003J\u001a\u0010\u009b\u0003\u001a\u00020I2\u0007\u0010\u0094\u0003\u001a\u00020\u00112\b\u0010\u0091\u0003\u001a\u00030\u0099\u0003R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010lR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bq\u0010rR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010nR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010nR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bw\u0010nR1\u0010\u0014\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bx\u0010uR*\u0010\u0018\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0019\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\by\u0010nR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bz\u0010{R(\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001d0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b|\u0010nR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001f0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b}\u0010nR\"\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b~\u0010uR(\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010uR)\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00050\u0010X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010uR'\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020$0\u00190\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010nR\u0018\u0010%\u001a\u0004\u0018\u00010&X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R!\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001f0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010nR\u001b\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010nR!\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u001f0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010nR!\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001f0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010nR!\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u001f0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010nR_\u00100\u001aH\b\u0001\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u001f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(2\u0012\n\u0012\b\u0012\u0004\u0012\u00020403\u0012\u0006\u0012\u0004\u0018\u00010\u000101X\u0080\u0004¢\u0006\r\n\u0003\u0010\u008b\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001RP\u00105\u001a9\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u001f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(2\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u001f03\u0012\u0006\u0012\u0004\u0018\u00010\u000106X\u0080\u0004¢\u0006\r\n\u0003\u0010\u008e\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0016\u00108\u001a\u000209X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R!\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u001f0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010nR!\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u001f0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010nRF\u0010>\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\u000e06X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u008d\u0001R\u001a\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u001f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110C0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010nR\u001b\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u001bX\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010{R!\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020G0\u0010X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010uR5\u0010H\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000106X\u0080\u0004¢\u0006\r\n\u0003\u0010\u008e\u0001\u001a\u0006\b\u0097\u0001\u0010\u008d\u0001R\u001a\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010nR\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020I0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010M\u001a\u0004\u0018\u00010NX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R!\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010uR\u0018\u0010P\u001a\u0004\u0018\u00010QX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R!\u0010R\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u00110\u0010X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010uR\u0016\u0010T\u001a\u00020UX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bX\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b¡\u0001\u0010{R\u001b\u0010W\u001a\b\u0012\u0004\u0012\u00020I0\u001bX\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b¢\u0001\u0010{R-\u0010X\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000106X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008e\u0001R\u0014\u0010Y\u001a\b\u0012\u0004\u0012\u00020I0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b£\u0001\u0010nR3\u0010^\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000101X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008b\u0001R\u001a\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020I0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010`\u001a\u0004\u0018\u00010aX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¤\u0001\u0010¥\u0001R!\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020c0\u0010X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b¦\u0001\u0010uR5\u0010d\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020I03\u0012\u0006\u0012\u0004\u0018\u00010\u000106X\u0080\u0004¢\u0006\r\n\u0003\u0010\u008e\u0001\u001a\u0006\b§\u0001\u0010\u008d\u0001R\u0018\u0010e\u001a\u0004\u0018\u00010fX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010ª\u0001\u001a\u00030«\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u0018\u0010®\u0001\u001a\u00030¯\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b°\u0001\u0010±\u0001R\u0018\u0010²\u0001\u001a\u00030³\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b´\u0001\u0010µ\u0001R\u0018\u0010¶\u0001\u001a\u00030·\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010º\u0001\u001a\u00030»\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001R\u0018\u0010¾\u0001\u001a\u00030¿\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Â\u0001\u001a\u00030Ã\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010Æ\u0001\u001a\u00030Ç\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÈ\u0001\u0010É\u0001R\u001a\u0010Ê\u0001\u001a\u0005\u0018\u00010Ë\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÌ\u0001\u0010Í\u0001R7\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00118B@BX\u0082\u008e\u0002¢\u0006\u0018\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001*\u0006\bÒ\u0001\u0010Ó\u0001R\u0017\u0010Ø\u0001\u001a\n\u0012\u0005\u0012\u00030Ú\u00010Ù\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010Û\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ü\u00010Ù\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010Ý\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0005\u0012\u00030Þ\u00010\u00190Ù\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010ß\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110C0Ù\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010à\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110á\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010â\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010ã\u00010Ù\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010ä\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010å\u00010Ù\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010æ\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030ç\u00010\u001f0\u0005¢\u0006\t\n\u0000\u001a\u0005\bè\u0001\u0010nR\u001c\u0010é\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110C0Ù\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010ê\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110C0\u0005¢\u0006\t\n\u0000\u001a\u0005\bë\u0001\u0010nR\u0019\u0010ï\u0001\u001a\b\u0012\u0004\u0012\u00020[0\u00058F¢\u0006\u0007\u001a\u0005\bð\u0001\u0010nR\u0019\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00058F¢\u0006\u0007\u001a\u0005\bò\u0001\u0010nR\u001a\u0010ö\u0001\u001a\t\u0012\u0005\u0012\u00030Ú\u00010\u0005¢\u0006\t\n\u0000\u001a\u0005\b÷\u0001\u0010nR\u001c\u0010ø\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ü\u00010\u0005¢\u0006\t\n\u0000\u001a\u0005\bù\u0001\u0010nR \u0010ú\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030û\u00010\u001f0\u0005¢\u0006\t\n\u0000\u001a\u0005\bü\u0001\u0010nR\u001f\u0010ý\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110C0\u0005¢\u0006\t\n\u0000\u001a\u0005\bþ\u0001\u0010nR\u001c\u0010ÿ\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010ã\u00010\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0002\u0010nR\u001f\u0010\u0081\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001f0\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0002\u0010nR\u001c\u0010\u0083\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010å\u00010\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0002\u0010n¨\u0006\u009d\u0003"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "taskState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "takeoverStage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "actions", "Lcom/wangzan101/mika/chat/ui/TaskActions;", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "serviceBusy", "", "appLabel", "Lkotlin/Function1;", "", "screenOpen", "endedRunId", "liveRunId", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, "endedRunIds", "", "parallelFlag", "Lkotlin/Function0;", "shownTask", "Lkotlin/Pair;", "activeConversations", "", "runGoal", "runState", "runStage", "runNotes", "Lcom/wangzan101/mika/memory/RunNotes;", "learning", "Lcom/wangzan101/mika/chat/ui/LearningActions;", "memoryItems", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "sandboxReady", "sharedFiles", "Lcom/wangzan101/mika/chat/SharedFile;", "generatedAudios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "generatedPhotos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "importAttachments", "Lkotlin/Function3;", "uris", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/cap/sandbox/ImportResult;", "describeAttachments", "Lkotlin/Function2;", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "toolLabels", "Lcom/wangzan101/mika/ui/ToolLabels;", "activities", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "steers", "Lcom/wangzan101/mika/task/SteerNote;", "ownerAnswer", "text", "followUps", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "summarizing", "", "clock", "", "deletionImpact", "Lcom/wangzan101/mika/chat/DeleteImpact;", "removeConversation", "", "keptPage", "Lcom/wangzan101/mika/cap/web/KeptPage;", "closeKept", "branchWorkspace", "Lcom/wangzan101/mika/chat/BranchWorkspace;", "branchTitle", "sharedDrafts", "Lcom/wangzan101/mika/chat/SharedDraftStore;", "sharedDraftUri", "Lcom/wangzan101/mika/chat/SharedDraftAttachment;", PluginErrors.IO, "Lkotlin/coroutines/CoroutineContext;", "teaching", "onTeachingBlocked", "speakText", "stopVoice", "voicePlayback", "Lcom/wangzan101/mika/voice/VoicePlayback;", "voiceReady", "autoRead", "playAudio", "voiceFailed", "projectStore", "Lcom/wangzan101/mika/chat/ProjectStore;", "projectDeletionImpact", "Lcom/wangzan101/mika/chat/ProjectDeleteImpact;", "removeProject", "workspaceResolver", "Lcom/wangzan101/mika/chat/WorkspaceResolver;", DeskTurn.STATUS, "Lcom/wangzan101/mika/chat/ui/DeskChatDeps;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lcom/wangzan101/mika/chat/ui/TaskActions;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/flow/StateFlow;Lcom/wangzan101/mika/chat/ui/LearningActions;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/ui/ToolLabels;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/chat/BranchWorkspace;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/chat/SharedDraftStore;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/chat/ProjectStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/chat/WorkspaceResolver;Lcom/wangzan101/mika/chat/ui/DeskChatDeps;)V", "getScope$app_release", "()Lkotlinx/coroutines/CoroutineScope;", "getTakeoverStage$app_release", "()Lkotlinx/coroutines/flow/StateFlow;", "getActions$app_release", "()Lcom/wangzan101/mika/chat/ui/TaskActions;", "getStore$app_release", "()Lcom/wangzan101/mika/chat/ConversationStore;", "getServiceBusy$app_release", "getAppLabel$app_release", "()Lkotlin/jvm/functions/Function1;", "getScreenOpen$app_release", "getEndedRunId$app_release", "getLiveRunId$app_release", "getEndedRunIds$app_release", "getParallelFlag$app_release", "()Lkotlin/jvm/functions/Function0;", "getShownTask$app_release", "getActiveConversations$app_release", "getRunGoal$app_release", "getRunState$app_release", "getRunStage$app_release", "getRunNotes$app_release", "getLearning$app_release", "()Lcom/wangzan101/mika/chat/ui/LearningActions;", "getMemoryItems$app_release", "getSandboxReady$app_release", "getSharedFiles$app_release", "getGeneratedAudios$app_release", "getGeneratedPhotos$app_release", "getImportAttachments$app_release", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "getDescribeAttachments$app_release", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getToolLabels$app_release", "()Lcom/wangzan101/mika/ui/ToolLabels;", "getActivities$app_release", "getSteers$app_release", "getOwnerAnswer$app_release", "getSummarizing$app_release", "getClock$app_release", "getDeletionImpact$app_release", "getRemoveConversation$app_release", "getKeptPage", "getBranchWorkspace$app_release", "()Lcom/wangzan101/mika/chat/BranchWorkspace;", "getBranchTitle$app_release", "getSharedDrafts$app_release", "()Lcom/wangzan101/mika/chat/SharedDraftStore;", "getSharedDraftUri$app_release", "getIo$app_release", "()Lkotlin/coroutines/CoroutineContext;", "getTeaching$app_release", "getOnTeachingBlocked$app_release", "getAutoRead$app_release", "getProjectStore$app_release", "()Lcom/wangzan101/mika/chat/ProjectStore;", "getProjectDeletionImpact$app_release", "getRemoveProject$app_release", "getWorkspaceResolver$app_release", "()Lcom/wangzan101/mika/chat/WorkspaceResolver;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "getSession$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatSession;", "live", "Lcom/wangzan101/mika/chat/ui/ChatLiveFollow;", "getLive$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatLiveFollow;", "chats", "Lcom/wangzan101/mika/chat/ui/ChatConversationOps;", "getChats$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatConversationOps;", "branching", "Lcom/wangzan101/mika/chat/ui/ChatBranchOps;", "getBranching$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatBranchOps;", "attaching", "Lcom/wangzan101/mika/chat/ui/ChatAttachmentOps;", "getAttaching$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatAttachmentOps;", "drafting", "Lcom/wangzan101/mika/chat/ui/ChatDraftOps;", "getDrafting$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatDraftOps;", "sending", "Lcom/wangzan101/mika/chat/ui/ChatSendOps;", "getSending$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatSendOps;", "noting", "Lcom/wangzan101/mika/chat/ui/ChatNoteOps;", "getNoting$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatNoteOps;", "desking", "Lcom/wangzan101/mika/chat/ui/ChatDesk;", "getDesking$app_release", "()Lcom/wangzan101/mika/chat/ui/ChatDesk;", "deskFor", "deskFor$app_release", "<set-?>", "autoReadKey", "getAutoReadKey$delegate", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;)Ljava/lang/Object;", "getAutoReadKey", "()Ljava/lang/String;", "setAutoReadKey", "(Ljava/lang/String;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "_jump", "Lcom/wangzan101/mika/chat/ui/ChatJump;", "drafts", "Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "_deleted", "deleting", "", "_branchCopy", "Lcom/wangzan101/mika/chat/BranchCopyResult;", "_deleteBatch", "Lcom/wangzan101/mika/chat/DeleteBatch;", "projects", "Lcom/wangzan101/mika/chat/Project;", "getProjects", "_collapsedProjects", "collapsedProjects", "getCollapsedProjects", "toggleProjectCollapsed", "projectId", "closeKeptPage", "voice", "getVoice", "canSpeak", "getCanSpeak", "speak", "stopSpeaking", "path", "ui", "getUi", "jump", "getJump", "draftConversations", "Lcom/wangzan101/mika/chat/ConversationSummary;", "getDraftConversations", "deleted", "getDeleted", "branchCopy", "getBranchCopy", "otherRunning", "getOtherRunning", "deleteBatch", "getDeleteBatch", "livePlace", "ex", "Lcom/wangzan101/mika/chat/ui/Exchange;", "runningGoal", "canSwitch", "busy", "refresh", "switchTo", "openWorkflowConversation", "openPersonalTask", "openConversationAt", "id", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "calls", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/chat/ConversationCall;", "deskTaskTitles", "ids", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeJump", "createProject", "Lkotlin/Result;", "createProject-CmtIpJM", "renameProject", "renameProject-YNEx5aM", "projectDeleteImpact", "deleteProject", "openConversation", "newConversation", "currentRunning", "deleteImpact", "deleteConversation", "clearDeleteBatch", "deleteConversations", "", "renameConversation", TerminalActivity.EXTRA_TITLE, "setPinned", "pinned", "archiveConversation", "unarchiveConversation", "unarchiveConversations", "archiveConversations", "", "branchTurn", "key", "(Ljava/lang/String;)Ljava/lang/Integer;", "retryTurn", "clearBranchCopy", "branchFrom", "throughTurn", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "branchBefore", "Lcom/wangzan101/mika/chat/ui/BranchRetry;", "turn", HelperHandoff.METHOD_ATTACH, "importDeviceAttachments", "paths", "copy", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", "importDeviceAttachments$app_release", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "libraryTargetConversation", "claimConversation", "planLibraryAttachments", "Lcom/wangzan101/mika/files/ui/LibraryAddPlan;", "sources", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "addLibraryAttachments", "Lcom/wangzan101/mika/files/ui/LibraryMergeResult;", "items", "Lcom/wangzan101/mika/files/ui/LibraryStaged;", "overLimit", "addLibraryAttachment", "Lcom/wangzan101/mika/files/ui/LibraryAttachmentResult;", "item", TaskService.EXTRA_SOURCE, "release", "toggleAttachment", "removeAttachment", "uri", "dismissRejected", "withDrafts", "history", "input", "saveDraftTexts", "saveDraftTexts$app_release", "restoreDraftTexts", "saved", "restoreDraftTexts$app_release", "openSharedDraft", "prepared", "Lcom/wangzan101/mika/chat/SharedDraft;", "inCurrentConversation", "rejected", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "confirmPendingSharedDraft", "cancelPendingSharedDraft", "quote", MainScreenWatch.KEY_FROM, "Lcom/wangzan101/mika/core/agent/QuoteMessage$From;", "clearQuote", "send", "check", "Lcom/wangzan101/mika/settings/Prerequisites$Check;", "startQueued", "cancelQueued", "editQueued", "withdrawSteer", "messageId", "editSteer", "dismissBlocked", "cancel", "resume", "takeOver", "handBack", "finishedMyself", "skip", TaskService.EXTRA_ANSWER, "approve", "decline", "expandPip", "attendPip", "collapsePip", "closePip", "reopenPip", "togglePipSound", "showDeskScreen", "taskId", "togglePipSoundIn", "pageShown", "shown", "answerDeskTask", "words", "cancelDeskTask", "deskNeedOps", "Lcom/wangzan101/mika/chat/ui/NeedOps;", "deskNeedOps$app_release", "noteText", AppsAfterTask.KEY_NOTE, "Lcom/wangzan101/mika/core/learn/memory/MemoryNote;", "undoNote", "runId", "approveNote", "rejectNote", "usedMemoryTexts", "viewSkill", "Lcom/wangzan101/mika/core/learn/skills/SkillNote;", "restoreSkill", "deleteSkill", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatViewModel {
    public static final long DONE_LINGER_MS = 3000;
    private final MutableStateFlow<BranchCopyResult> _branchCopy;
    private final MutableStateFlow<Set<String>> _collapsedProjects;
    private final MutableStateFlow<DeleteBatch> _deleteBatch;
    private final MutableStateFlow<Set<String>> _deleted;
    private final MutableStateFlow<ChatJump> _jump;
    private final MutableStateFlow<ChatUi> _ui;
    private final TaskActions actions;
    private final StateFlow<List<String>> activeConversations;
    private final StateFlow<List<RunEvent.Activity>> activities;
    private final Function1<String, String> appLabel;
    private final ChatAttachmentOps attaching;
    private final StateFlow<Boolean> autoRead;
    private final StateFlow<BranchCopyResult> branchCopy;
    private final Function1<String, String> branchTitle;
    private final BranchWorkspace branchWorkspace;
    private final ChatBranchOps branching;
    private final ChatConversationOps chats;
    private final Function0<Long> clock;
    private final Function0<Unit> closeKept;
    private final StateFlow<Set<String>> collapsedProjects;
    private final StateFlow<DeleteBatch> deleteBatch;
    private final StateFlow<Set<String>> deleted;
    private final Set<String> deleting;
    private final Function1<String, DeleteImpact> deletionImpact;
    private final Function2<List<String>, Continuation<? super List<PendingAttachment>>, Object> describeAttachments;
    private final ChatDesk desking;
    private final StateFlow<List<ConversationSummary>> draftConversations;
    private final ChatDraftOps drafting;
    private final MutableStateFlow<Map<String, ComposerDraft>> drafts;
    private final StateFlow<String> endedRunId;
    private final StateFlow<Map<String, String>> endedRunIds;
    private final StateFlow<List<QueuedFollowUp>> followUps;
    private final StateFlow<List<GeneratedAudio>> generatedAudios;
    private final StateFlow<List<GeneratedPhoto>> generatedPhotos;
    private final Function3<String, List<String>, Continuation<? super ImportResult>, Object> importAttachments;
    private final CoroutineContext io;
    private final StateFlow<ChatJump> jump;
    private final StateFlow<KeptPage> keptPage;
    private final LearningActions learning;
    private final ChatLiveFollow live;
    private final Function1<String, String> liveRunId;
    private final StateFlow<List<MemoryItem>> memoryItems;
    private final ChatNoteOps noting;
    private final Function0<Unit> onTeachingBlocked;
    private final StateFlow<List<String>> otherRunning;
    private final Function2<String, String, Boolean> ownerAnswer;
    private final Function0<Boolean> parallelFlag;
    private final Function3<String, String, Continuation<? super Unit>, Object> playAudio;
    private final Function1<String, ProjectDeleteImpact> projectDeletionImpact;
    private final ProjectStore projectStore;
    private final StateFlow<List<Project>> projects;
    private final Function2<String, Continuation<? super Unit>, Object> removeConversation;
    private final Function2<String, Continuation<? super Unit>, Object> removeProject;
    private final Function1<String, String> runGoal;
    private final StateFlow<Map<String, RunNotes>> runNotes;
    private final Function1<String, StateFlow<Takeover.Stage>> runStage;
    private final Function1<String, StateFlow<TaskState>> runState;
    private final StateFlow<Boolean> sandboxReady;
    private final CoroutineScope scope;
    private final StateFlow<Boolean> screenOpen;
    private final ChatSendOps sending;
    private final StateFlow<Boolean> serviceBusy;
    private final ChatSession session;
    private final Function1<SharedDraftAttachment, String> sharedDraftUri;
    private final SharedDraftStore sharedDrafts;
    private final StateFlow<List<SharedFile>> sharedFiles;
    private final StateFlow<Pair<String, TaskState>> shownTask;
    private final Function2<String, Continuation<? super Unit>, Object> speakText;
    private final StateFlow<List<SteerNote>> steers;
    private final Function0<Unit> stopVoice;
    private final ConversationStore store;
    private final StateFlow<Set<String>> summarizing;
    private final StateFlow<Takeover.Stage> takeoverStage;
    private final Function0<Boolean> teaching;
    private final ToolLabels toolLabels;
    private final StateFlow<ChatUi> ui;
    private final Function1<String, Unit> voiceFailed;
    private final StateFlow<VoicePlayback> voicePlayback;
    private final StateFlow<Boolean> voiceReady;
    private final WorkspaceResolver workspaceResolver;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$7() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatViewModel(CoroutineScope scope, StateFlow<? extends TaskState> taskState, StateFlow<? extends Takeover.Stage> takeoverStage, TaskActions actions, ConversationStore store, StateFlow<Boolean> serviceBusy, Function1<? super String, String> appLabel, StateFlow<Boolean> screenOpen, StateFlow<String> endedRunId, Function1<? super String, String> liveRunId, StateFlow<? extends Map<String, String>> stateFlow, Function0<Boolean> parallelFlag, StateFlow<? extends Pair<String, ? extends TaskState>> shownTask, StateFlow<? extends List<String>> activeConversations, Function1<? super String, String> runGoal, Function1<? super String, ? extends StateFlow<? extends TaskState>> runState, Function1<? super String, ? extends StateFlow<? extends Takeover.Stage>> runStage, StateFlow<? extends Map<String, RunNotes>> runNotes, LearningActions learningActions, StateFlow<? extends List<MemoryItem>> memoryItems, StateFlow<Boolean> sandboxReady, StateFlow<? extends List<SharedFile>> sharedFiles, StateFlow<? extends List<GeneratedAudio>> generatedAudios, StateFlow<? extends List<GeneratedPhoto>> generatedPhotos, Function3<? super String, ? super List<String>, ? super Continuation<? super ImportResult>, ? extends Object> importAttachments, Function2<? super List<String>, ? super Continuation<? super List<PendingAttachment>>, ? extends Object> describeAttachments, ToolLabels toolLabels, StateFlow<? extends List<RunEvent.Activity>> activities, StateFlow<? extends List<SteerNote>> steers, Function2<? super String, ? super String, Boolean> ownerAnswer, StateFlow<? extends List<QueuedFollowUp>> followUps, StateFlow<? extends Set<String>> summarizing, Function0<Long> clock, Function1<? super String, DeleteImpact> deletionImpact, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> removeConversation, StateFlow<KeptPage> keptPage, Function0<Unit> closeKept, BranchWorkspace branchWorkspace, Function1<? super String, String> branchTitle, SharedDraftStore sharedDraftStore, Function1<? super SharedDraftAttachment, String> sharedDraftUri, CoroutineContext io2, Function0<Boolean> teaching, Function0<Unit> onTeachingBlocked, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> speakText, Function0<Unit> stopVoice, StateFlow<? extends VoicePlayback> voicePlayback, StateFlow<Boolean> voiceReady, StateFlow<Boolean> autoRead, Function3<? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> playAudio, Function1<? super String, Unit> voiceFailed, ProjectStore projectStore, Function1<? super String, ProjectDeleteImpact> projectDeletionImpact, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> removeProject, WorkspaceResolver workspaceResolver, DeskChatDeps deskChatDeps) {
        SharedDraft pending;
        List<SharedDraft> all;
        Map<String, ComposerDraft> value;
        MutableStateFlow projects;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(taskState, "taskState");
        Intrinsics.checkNotNullParameter(takeoverStage, "takeoverStage");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(serviceBusy, "serviceBusy");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        Intrinsics.checkNotNullParameter(screenOpen, "screenOpen");
        Intrinsics.checkNotNullParameter(endedRunId, "endedRunId");
        Intrinsics.checkNotNullParameter(liveRunId, "liveRunId");
        Intrinsics.checkNotNullParameter(parallelFlag, "parallelFlag");
        Intrinsics.checkNotNullParameter(shownTask, "shownTask");
        Intrinsics.checkNotNullParameter(activeConversations, "activeConversations");
        Intrinsics.checkNotNullParameter(runGoal, "runGoal");
        Intrinsics.checkNotNullParameter(runState, "runState");
        Intrinsics.checkNotNullParameter(runStage, "runStage");
        Intrinsics.checkNotNullParameter(runNotes, "runNotes");
        Intrinsics.checkNotNullParameter(memoryItems, "memoryItems");
        Intrinsics.checkNotNullParameter(sandboxReady, "sandboxReady");
        Intrinsics.checkNotNullParameter(sharedFiles, "sharedFiles");
        Intrinsics.checkNotNullParameter(generatedAudios, "generatedAudios");
        Intrinsics.checkNotNullParameter(generatedPhotos, "generatedPhotos");
        Intrinsics.checkNotNullParameter(importAttachments, "importAttachments");
        Intrinsics.checkNotNullParameter(describeAttachments, "describeAttachments");
        Intrinsics.checkNotNullParameter(toolLabels, "toolLabels");
        Intrinsics.checkNotNullParameter(activities, "activities");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(ownerAnswer, "ownerAnswer");
        Intrinsics.checkNotNullParameter(followUps, "followUps");
        Intrinsics.checkNotNullParameter(summarizing, "summarizing");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(deletionImpact, "deletionImpact");
        Intrinsics.checkNotNullParameter(removeConversation, "removeConversation");
        Intrinsics.checkNotNullParameter(keptPage, "keptPage");
        Intrinsics.checkNotNullParameter(closeKept, "closeKept");
        Intrinsics.checkNotNullParameter(branchTitle, "branchTitle");
        Intrinsics.checkNotNullParameter(sharedDraftUri, "sharedDraftUri");
        Intrinsics.checkNotNullParameter(io2, "io");
        Intrinsics.checkNotNullParameter(teaching, "teaching");
        Intrinsics.checkNotNullParameter(onTeachingBlocked, "onTeachingBlocked");
        Intrinsics.checkNotNullParameter(speakText, "speakText");
        Intrinsics.checkNotNullParameter(stopVoice, "stopVoice");
        Intrinsics.checkNotNullParameter(voicePlayback, "voicePlayback");
        Intrinsics.checkNotNullParameter(voiceReady, "voiceReady");
        Intrinsics.checkNotNullParameter(autoRead, "autoRead");
        Intrinsics.checkNotNullParameter(playAudio, "playAudio");
        Intrinsics.checkNotNullParameter(voiceFailed, "voiceFailed");
        Intrinsics.checkNotNullParameter(projectDeletionImpact, "projectDeletionImpact");
        Intrinsics.checkNotNullParameter(removeProject, "removeProject");
        this.scope = scope;
        this.takeoverStage = takeoverStage;
        this.actions = actions;
        this.store = store;
        this.serviceBusy = serviceBusy;
        this.appLabel = appLabel;
        this.screenOpen = screenOpen;
        this.endedRunId = endedRunId;
        this.liveRunId = liveRunId;
        this.endedRunIds = stateFlow;
        this.parallelFlag = parallelFlag;
        this.shownTask = shownTask;
        this.activeConversations = activeConversations;
        this.runGoal = runGoal;
        this.runState = runState;
        this.runStage = runStage;
        this.runNotes = runNotes;
        this.learning = learningActions;
        this.memoryItems = memoryItems;
        this.sandboxReady = sandboxReady;
        this.sharedFiles = sharedFiles;
        this.generatedAudios = generatedAudios;
        this.generatedPhotos = generatedPhotos;
        this.importAttachments = importAttachments;
        this.describeAttachments = describeAttachments;
        this.toolLabels = toolLabels;
        this.activities = activities;
        this.steers = steers;
        this.ownerAnswer = ownerAnswer;
        this.followUps = followUps;
        this.summarizing = summarizing;
        this.clock = clock;
        this.deletionImpact = deletionImpact;
        this.removeConversation = removeConversation;
        this.keptPage = keptPage;
        this.closeKept = closeKept;
        this.branchWorkspace = branchWorkspace;
        this.branchTitle = branchTitle;
        this.sharedDrafts = sharedDraftStore;
        this.sharedDraftUri = sharedDraftUri;
        this.io = io2;
        this.teaching = teaching;
        this.onTeachingBlocked = onTeachingBlocked;
        this.speakText = speakText;
        this.stopVoice = stopVoice;
        this.voicePlayback = voicePlayback;
        this.voiceReady = voiceReady;
        this.autoRead = autoRead;
        this.playAudio = playAudio;
        this.voiceFailed = voiceFailed;
        this.projectStore = projectStore;
        this.projectDeletionImpact = projectDeletionImpact;
        this.removeProject = removeProject;
        this.workspaceResolver = workspaceResolver;
        ChatSession chatSession = new ChatSession(this);
        this.session = chatSession;
        this.live = new ChatLiveFollow(this, chatSession);
        this.chats = new ChatConversationOps(this, chatSession);
        this.branching = new ChatBranchOps(this, chatSession);
        this.attaching = new ChatAttachmentOps(this, chatSession);
        this.drafting = new ChatDraftOps(this, chatSession);
        this.sending = new ChatSendOps(this, chatSession);
        this.noting = new ChatNoteOps(this, chatSession);
        SharedDraft sharedDraft = null;
        this.desking = deskChatDeps != null ? new ChatDesk(this, chatSession, deskChatDeps) : null;
        MutableStateFlow<ChatUi> mutableStateFlow = chatSession.get_ui();
        this._ui = mutableStateFlow;
        MutableStateFlow<ChatJump> mutableStateFlow2 = chatSession.get_jump();
        this._jump = mutableStateFlow2;
        MutableStateFlow<Map<String, ComposerDraft>> drafts = chatSession.getDrafts();
        this.drafts = drafts;
        MutableStateFlow<Set<String>> mutableStateFlow3 = chatSession.get_deleted();
        this._deleted = mutableStateFlow3;
        this.deleting = chatSession.getDeleting();
        MutableStateFlow<BranchCopyResult> mutableStateFlow4 = chatSession.get_branchCopy();
        this._branchCopy = mutableStateFlow4;
        this._deleteBatch = chatSession.get_deleteBatch();
        this.projects = (projectStore == null || (projects = projectStore.getProjects()) == null) ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : projects;
        MutableStateFlow<Set<String>> MutableStateFlow = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this._collapsedProjects = MutableStateFlow;
        this.collapsedProjects = FlowKt.asStateFlow(MutableStateFlow);
        this.ui = FlowKt.asStateFlow(mutableStateFlow);
        this.jump = FlowKt.asStateFlow(mutableStateFlow2);
        this.draftConversations = FlowKt.stateIn(FlowKt.combine(drafts, mutableStateFlow, new ChatViewModel$draftConversations$1(this, null)), scope, SharingStarted.INSTANCE.getEagerly(), CollectionsKt.emptyList());
        this.deleted = FlowKt.asStateFlow(mutableStateFlow3);
        this.branchCopy = FlowKt.asStateFlow(mutableStateFlow4);
        final MutableStateFlow<ChatUi> mutableStateFlow5 = mutableStateFlow;
        this.otherRunning = FlowKt.stateIn(FlowKt.combine(activeConversations, FlowKt.distinctUntilChanged(new Flow<String>() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow5.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$special$$inlined$map$1$2", f = "ChatViewModel.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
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
                        String conversationId = ((ChatUi) obj).getConversationId();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(conversationId, anonymousClass1) == coroutine_suspended) {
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
        }), new ChatViewModel$otherRunning$2(null)), scope, SharingStarted.INSTANCE.getEagerly(), CollectionsKt.emptyList());
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass24(taskState, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass25(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass26(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass27(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass28(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass29(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass30(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass31(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass32(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass33(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass34(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass35(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass36(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass37(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass38(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass39(null), 3, null);
        if (sharedDraftStore != null && (all = sharedDraftStore.readAll()) != null) {
            for (SharedDraft sharedDraft2 : all) {
                MutableStateFlow<Map<String, ComposerDraft>> mutableStateFlow6 = this.drafts;
                do {
                    value = mutableStateFlow6.getValue();
                } while (!mutableStateFlow6.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(sharedDraft2.getConversationId(), new ComposerDraft(sharedDraft2.getText(), this.session.sharedAttachments(sharedDraft2), null, sharedDraft2, false, null, 0, null, 244, null)))));
            }
            Unit unit = Unit.INSTANCE;
        }
        ChatDesk chatDesk = this.desking;
        if (chatDesk != null) {
            chatDesk.start();
            Unit unit2 = Unit.INSTANCE;
        }
        CurrentChat currentChat = this.store.currentChat();
        CurrentChat.Open open = currentChat instanceof CurrentChat.Open ? (CurrentChat.Open) currentChat : null;
        SharedDraftStore sharedDraftStore2 = this.sharedDrafts;
        if (sharedDraftStore2 != null && (pending = sharedDraftStore2.readPending()) != null && open != null && Intrinsics.areEqual(pending.getConversationId(), open.getId())) {
            sharedDraft = pending;
        }
        if (open != null && (this.drafts.getValue().containsKey(open.getId()) || sharedDraft != null)) {
            MutableStateFlow<ChatUi> mutableStateFlow7 = this._ui;
            ChatUi chatUiRestoreDraft = this.session.restoreDraft(ChatUiStateKt.rebuildForConversation(mutableStateFlow7.getValue(), open.getId(), (124 & 2) != 0 ? CollectionsKt.emptyList() : this.session.saved(open.getId()), (124 & 4) != 0 ? Takeover.Stage.None : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? CollectionsKt.emptyList() : null, (124 & 64) == 0 ? null : null));
            mutableStateFlow7.setValue(chatUiRestoreDraft.copy((512 & 1) != 0 ? chatUiRestoreDraft.conversationId : null, (512 & 2) != 0 ? chatUiRestoreDraft.exchanges : null, (512 & 4) != 0 ? chatUiRestoreDraft.projectId : null, (512 & 8) != 0 ? chatUiRestoreDraft.blocked : null, (512 & 16) != 0 ? chatUiRestoreDraft.pip : null, (512 & 32) != 0 ? chatUiRestoreDraft.composer : null, (512 & 64) != 0 ? chatUiRestoreDraft.queued : null, (512 & 128) != 0 ? chatUiRestoreDraft.deskTasks : null, (512 & 256) != 0 ? chatUiRestoreDraft.takeoverStage : null, (512 & 512) != 0 ? chatUiRestoreDraft.attachEnabled : false, (512 & 1024) != 0 ? chatUiRestoreDraft.input : null, (512 & 2048) != 0 ? chatUiRestoreDraft.attachments : null, (512 & 4096) != 0 ? chatUiRestoreDraft.importing : false, (512 & 8192) != 0 ? chatUiRestoreDraft.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiRestoreDraft.overLimit : 0, (512 & 32768) != 0 ? chatUiRestoreDraft.sharedDraft : null, (512 & 65536) != 0 ? chatUiRestoreDraft.pendingSharedDraft : sharedDraft, (512 & 131072) != 0 ? chatUiRestoreDraft.quote : null));
        }
        this.deleteBatch = FlowKt.asStateFlow(this._deleteBatch);
    }

    /* JADX INFO: renamed from: getScope$app_release, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final StateFlow<Takeover.Stage> getTakeoverStage$app_release() {
        return this.takeoverStage;
    }

    /* JADX INFO: renamed from: getActions$app_release, reason: from getter */
    public final TaskActions getActions() {
        return this.actions;
    }

    /* JADX INFO: renamed from: getStore$app_release, reason: from getter */
    public final ConversationStore getStore() {
        return this.store;
    }

    public /* synthetic */ ChatViewModel(CoroutineScope coroutineScope, StateFlow stateFlow, StateFlow stateFlow2, TaskActions taskActions, ConversationStore conversationStore, StateFlow stateFlow3, Function1 function1, StateFlow stateFlow4, StateFlow stateFlow5, Function1 function2, StateFlow stateFlow6, Function0 function0, StateFlow stateFlow7, StateFlow stateFlow8, Function1 function3, Function1 function4, Function1 function5, StateFlow stateFlow9, LearningActions learningActions, StateFlow stateFlow10, StateFlow stateFlow11, StateFlow stateFlow12, StateFlow stateFlow13, StateFlow stateFlow14, Function3 function6, Function2 function7, ToolLabels toolLabels, StateFlow stateFlow15, StateFlow stateFlow16, Function2 function8, StateFlow stateFlow17, StateFlow stateFlow18, Function0 function9, Function1 function10, Function2 function11, StateFlow stateFlow19, Function0 function12, BranchWorkspace branchWorkspace, Function1 function13, SharedDraftStore sharedDraftStore, Function1 function14, CoroutineContext coroutineContext, Function0 function15, Function0 function16, Function2 function17, Function0 function18, StateFlow stateFlow20, StateFlow stateFlow21, StateFlow stateFlow22, Function3 function19, Function1 function20, ProjectStore projectStore, Function1 function21, Function2 function22, WorkspaceResolver workspaceResolver, DeskChatDeps deskChatDeps, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, stateFlow, stateFlow2, taskActions, conversationStore, (i & 32) != 0 ? StateFlowKt.MutableStateFlow(false) : stateFlow3, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel._init_$lambda$0((String) obj);
            }
        } : function1, (i & 128) != 0 ? StateFlowKt.MutableStateFlow(false) : stateFlow4, (i & 256) != 0 ? StateFlowKt.MutableStateFlow(null) : stateFlow5, (i & 512) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.2
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function2, (i & 1024) != 0 ? null : stateFlow6, (i & 2048) != 0 ? new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatViewModel._init_$lambda$1());
            }
        } : function0, (i & 4096) != 0 ? StateFlowKt.MutableStateFlow(null) : stateFlow7, (i & 8192) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow8, (i & 16384) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.4
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function3, (i & 32768) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.5
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function4, (i & 65536) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.6
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function5, (i & 131072) != 0 ? StateFlowKt.MutableStateFlow(MapsKt.emptyMap()) : stateFlow9, (i & 262144) != 0 ? null : learningActions, (i & 524288) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow10, (i & 1048576) != 0 ? StateFlowKt.MutableStateFlow(false) : stateFlow11, (i & 2097152) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow12, (i & 4194304) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow13, (i & 8388608) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow14, (i & 16777216) != 0 ? new AnonymousClass7(null) : function6, (33554432 & i) != 0 ? new AnonymousClass8(null) : function7, (67108864 & i) != 0 ? new ToolLabels(TaskToolsKt.knownTools(), null, 2, null) : toolLabels, (134217728 & i) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow15, (268435456 & i) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow16, (536870912 & i) != 0 ? new Function2() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ChatViewModel._init_$lambda$2((String) obj, (String) obj2));
            }
        } : function8, (1073741824 & i) != 0 ? StateFlowKt.MutableStateFlow(CollectionsKt.emptyList()) : stateFlow17, (i & Integer.MIN_VALUE) != 0 ? StateFlowKt.MutableStateFlow(SetsKt.emptySet()) : stateFlow18, (i2 & 1) != 0 ? AnonymousClass10.INSTANCE : function9, (i2 & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel._init_$lambda$3((String) obj);
            }
        } : function10, (i2 & 4) != 0 ? new AnonymousClass12(null) : function11, (i2 & 8) != 0 ? StateFlowKt.MutableStateFlow(null) : stateFlow19, (i2 & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function12, (i2 & 32) != 0 ? null : branchWorkspace, (i2 & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel._init_$lambda$5((String) obj);
            }
        } : function13, (i2 & 128) != 0 ? null : sharedDraftStore, (i2 & 256) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel._init_$lambda$6((SharedDraftAttachment) obj);
            }
        } : function14, (i2 & 512) != 0 ? Dispatchers.getIO() : coroutineContext, (i2 & 1024) != 0 ? new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChatViewModel._init_$lambda$7());
            }
        } : function15, (i2 & 2048) != 0 ? new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function16, (i2 & 4096) != 0 ? new AnonymousClass18(null) : function17, (i2 & 8192) != 0 ? new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function18, (i2 & 16384) != 0 ? StateFlowKt.MutableStateFlow(VoicePlayback.Idle.INSTANCE) : stateFlow20, (32768 & i2) != 0 ? StateFlowKt.MutableStateFlow(false) : stateFlow21, (65536 & i2) != 0 ? StateFlowKt.MutableStateFlow(false) : stateFlow22, (i2 & 131072) != 0 ? new AnonymousClass20(null) : function19, (262144 & i2) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel._init_$lambda$10((String) obj);
            }
        } : function20, (524288 & i2) != 0 ? null : projectStore, (1048576 & i2) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel._init_$lambda$11((String) obj);
            }
        } : function21, (i2 & 2097152) != 0 ? new AnonymousClass23(null) : function22, (i2 & 4194304) != 0 ? null : workspaceResolver, (i2 & 8388608) != 0 ? null : deskChatDeps);
    }

    public final StateFlow<Boolean> getServiceBusy$app_release() {
        return this.serviceBusy;
    }

    public final Function1<String, String> getAppLabel$app_release() {
        return this.appLabel;
    }

    public final StateFlow<Boolean> getScreenOpen$app_release() {
        return this.screenOpen;
    }

    public final StateFlow<String> getEndedRunId$app_release() {
        return this.endedRunId;
    }

    public final Function1<String, String> getLiveRunId$app_release() {
        return this.liveRunId;
    }

    public final StateFlow<Map<String, String>> getEndedRunIds$app_release() {
        return this.endedRunIds;
    }

    public final Function0<Boolean> getParallelFlag$app_release() {
        return this.parallelFlag;
    }

    public final StateFlow<Pair<String, TaskState>> getShownTask$app_release() {
        return this.shownTask;
    }

    public final StateFlow<List<String>> getActiveConversations$app_release() {
        return this.activeConversations;
    }

    public final Function1<String, String> getRunGoal$app_release() {
        return this.runGoal;
    }

    public final Function1<String, StateFlow<TaskState>> getRunState$app_release() {
        return this.runState;
    }

    public final Function1<String, StateFlow<Takeover.Stage>> getRunStage$app_release() {
        return this.runStage;
    }

    public final StateFlow<Map<String, RunNotes>> getRunNotes$app_release() {
        return this.runNotes;
    }

    /* JADX INFO: renamed from: getLearning$app_release, reason: from getter */
    public final LearningActions getLearning() {
        return this.learning;
    }

    public final StateFlow<List<MemoryItem>> getMemoryItems$app_release() {
        return this.memoryItems;
    }

    public final StateFlow<Boolean> getSandboxReady$app_release() {
        return this.sandboxReady;
    }

    public final StateFlow<List<SharedFile>> getSharedFiles$app_release() {
        return this.sharedFiles;
    }

    public final StateFlow<List<GeneratedAudio>> getGeneratedAudios$app_release() {
        return this.generatedAudios;
    }

    public final StateFlow<List<GeneratedPhoto>> getGeneratedPhotos$app_release() {
        return this.generatedPhotos;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/sandbox/ImportResult;", "<unused var>", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$7", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass7 extends SuspendLambda implements Function3<String, List<? extends String>, Continuation<? super ImportResult>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(String str, List<? extends String> list, Continuation<? super ImportResult> continuation) {
            return invoke2(str, (List<String>) list, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(String str, List<String> list, Continuation<? super ImportResult> continuation) {
            return new AnonymousClass7(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new ImportResult(CollectionsKt.emptyList(), CollectionsKt.emptyList(), null, 4, null);
        }
    }

    public final Function3<String, List<String>, Continuation<? super ImportResult>, Object> getImportAttachments$app_release() {
        return this.importAttachments;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$8, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "uris", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$8", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super List<? extends PendingAttachment>>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super List<? extends PendingAttachment>> continuation) {
            return invoke2((List<String>) list, (Continuation<? super List<PendingAttachment>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<String> list, Continuation<? super List<PendingAttachment>> continuation) {
            return ((AnonymousClass8) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<String> list = (List) this.L$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                arrayList.add(new PendingAttachment(str, StringsKt.substringAfterLast$default(str, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), 0L, false, null, null, 56, null));
            }
            return arrayList;
        }
    }

    public final Function2<List<String>, Continuation<? super List<PendingAttachment>>, Object> getDescribeAttachments$app_release() {
        return this.describeAttachments;
    }

    /* JADX INFO: renamed from: getToolLabels$app_release, reason: from getter */
    public final ToolLabels getToolLabels() {
        return this.toolLabels;
    }

    public final StateFlow<List<RunEvent.Activity>> getActivities$app_release() {
        return this.activities;
    }

    public final StateFlow<List<SteerNote>> getSteers$app_release() {
        return this.steers;
    }

    public final Function2<String, String, Boolean> getOwnerAnswer$app_release() {
        return this.ownerAnswer;
    }

    public final StateFlow<Set<String>> getSummarizing$app_release() {
        return this.summarizing;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$10, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        AnonymousClass10() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final Function0<Long> getClock$app_release() {
        return this.clock;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeleteImpact _init_$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new DeleteImpact(false, 0);
    }

    public final Function1<String, DeleteImpact> getDeletionImpact$app_release() {
        return this.deletionImpact;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$12, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$12", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass12 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass12(Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass12(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass12) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public final Function2<String, Continuation<? super Unit>, Object> getRemoveConversation$app_release() {
        return this.removeConversation;
    }

    public final StateFlow<KeptPage> getKeptPage() {
        return this.keptPage;
    }

    /* JADX INFO: renamed from: getBranchWorkspace$app_release, reason: from getter */
    public final BranchWorkspace getBranchWorkspace() {
        return this.branchWorkspace;
    }

    public final Function1<String, String> getBranchTitle$app_release() {
        return this.branchTitle;
    }

    /* JADX INFO: renamed from: getSharedDrafts$app_release, reason: from getter */
    public final SharedDraftStore getSharedDrafts() {
        return this.sharedDrafts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$6(SharedDraftAttachment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFileName();
    }

    public final Function1<SharedDraftAttachment, String> getSharedDraftUri$app_release() {
        return this.sharedDraftUri;
    }

    /* JADX INFO: renamed from: getIo$app_release, reason: from getter */
    public final CoroutineContext getIo() {
        return this.io;
    }

    public final Function0<Boolean> getTeaching$app_release() {
        return this.teaching;
    }

    public final Function0<Unit> getOnTeachingBlocked$app_release() {
        return this.onTeachingBlocked;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$18, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$18", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass18 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass18(Continuation<? super AnonymousClass18> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass18(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass18) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public final StateFlow<Boolean> getAutoRead$app_release() {
        return this.autoRead;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$20, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$20", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass20 extends SuspendLambda implements Function3<String, String, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass20(Continuation<? super AnonymousClass20> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, String str2, Continuation<? super Unit> continuation) {
            return new AnonymousClass20(continuation).invokeSuspend(Unit.INSTANCE);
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
    public static final Unit _init_$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getProjectStore$app_release, reason: from getter */
    public final ProjectStore getProjectStore() {
        return this.projectStore;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$23, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$23", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass23 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass23(Continuation<? super AnonymousClass23> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass23(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass23) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public static final ProjectDeleteImpact _init_$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ProjectDeleteImpact(0, 0, 0);
    }

    public final Function1<String, ProjectDeleteImpact> getProjectDeletionImpact$app_release() {
        return this.projectDeletionImpact;
    }

    public final Function2<String, Continuation<? super Unit>, Object> getRemoveProject$app_release() {
        return this.removeProject;
    }

    /* JADX INFO: renamed from: getWorkspaceResolver$app_release, reason: from getter */
    public final WorkspaceResolver getWorkspaceResolver() {
        return this.workspaceResolver;
    }

    /* JADX INFO: renamed from: getSession$app_release, reason: from getter */
    public final ChatSession getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: getLive$app_release, reason: from getter */
    public final ChatLiveFollow getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: getChats$app_release, reason: from getter */
    public final ChatConversationOps getChats() {
        return this.chats;
    }

    /* JADX INFO: renamed from: getBranching$app_release, reason: from getter */
    public final ChatBranchOps getBranching() {
        return this.branching;
    }

    /* JADX INFO: renamed from: getAttaching$app_release, reason: from getter */
    public final ChatAttachmentOps getAttaching() {
        return this.attaching;
    }

    /* JADX INFO: renamed from: getDrafting$app_release, reason: from getter */
    public final ChatDraftOps getDrafting() {
        return this.drafting;
    }

    /* JADX INFO: renamed from: getSending$app_release, reason: from getter */
    public final ChatSendOps getSending() {
        return this.sending;
    }

    /* JADX INFO: renamed from: getNoting$app_release, reason: from getter */
    public final ChatNoteOps getNoting() {
        return this.noting;
    }

    /* JADX INFO: renamed from: getDesking$app_release, reason: from getter */
    public final ChatDesk getDesking() {
        return this.desking;
    }

    public final ChatDesk deskFor$app_release(String conversationId) {
        ChatDesk chatDesk = this.desking;
        if (chatDesk == null || !chatDesk.handles(conversationId)) {
            return null;
        }
        return chatDesk;
    }

    private final String getAutoReadKey() {
        return this.session.getAutoReadKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAutoReadKey(String str) {
        this.session.setAutoReadKey(str);
    }

    public final StateFlow<List<Project>> getProjects() {
        return this.projects;
    }

    public final StateFlow<Set<String>> getCollapsedProjects() {
        return this.collapsedProjects;
    }

    public final void toggleProjectCollapsed(String projectId) {
        Set<String> value;
        Set<String> set;
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        MutableStateFlow<Set<String>> mutableStateFlow = this._collapsedProjects;
        do {
            value = mutableStateFlow.getValue();
            set = value;
        } while (!mutableStateFlow.compareAndSet(value, set.contains(projectId) ? SetsKt.minus(set, projectId) : SetsKt.plus(set, projectId)));
    }

    public final void closeKeptPage() {
        this.closeKept.invoke();
    }

    public final StateFlow<VoicePlayback> getVoice() {
        return this.voicePlayback;
    }

    public final StateFlow<Boolean> getCanSpeak() {
        return this.voiceReady;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$speak$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$speak$1", f = "ChatViewModel.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    static final class C12091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12091(String str, Continuation<? super C12091> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C12091(this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v10 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = ChatViewModel.this.speakText;
                    String str = this.$text;
                    this.label = 1;
                    Object objInvoke = function2.invoke(str, this);
                    this = objInvoke;
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Function1 function1 = ChatViewModel.this.voiceFailed;
                int i2 = R.string.task_error;
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                function1.invoke(UiTextKt.tr(i2, message));
            }
            return Unit.INSTANCE;
        }
    }

    public final void speak(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C12091(text, null), 3, null);
    }

    public final void stopSpeaking() {
        this.stopVoice.invoke();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$playAudio$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$playAudio$1", f = "ChatViewModel.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$path = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass1(this.$id, this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function3 function3 = ChatViewModel.this.playAudio;
                String str = this.$id;
                String str2 = this.$path;
                this.label = 1;
                if (function3.invoke(str, str2, this) == coroutine_suspended) {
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

    public final void playAudio(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(conversationId, path, null), 3, null);
    }

    public final StateFlow<ChatUi> getUi() {
        return this.ui;
    }

    public final StateFlow<ChatJump> getJump() {
        return this.jump;
    }

    public final StateFlow<List<ConversationSummary>> getDraftConversations() {
        return this.draftConversations;
    }

    public final StateFlow<Set<String>> getDeleted() {
        return this.deleted;
    }

    public final StateFlow<BranchCopyResult> getBranchCopy() {
        return this.branchCopy;
    }

    public final StateFlow<List<String>> getOtherRunning() {
        return this.otherRunning;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$24, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$24", f = "ChatViewModel.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass24 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateFlow<TaskState> $taskState;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass24(StateFlow<? extends TaskState> stateFlow, ChatViewModel chatViewModel, Continuation<? super AnonymousClass24> continuation) {
            super(2, continuation);
            this.$taskState = stateFlow;
            this.this$0 = chatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass24(this.$taskState, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass24) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<TaskState> stateFlow = this.$taskState;
                final ChatViewModel chatViewModel = this.this$0;
                this.label = 1;
                if (stateFlow.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.24.1
                    public final Object emit(TaskState taskState, Continuation<? super Unit> continuation) {
                        if (!chatViewModel.getSession().parallel()) {
                            Pair<String, TaskState> value = chatViewModel.getShownTask$app_release().getValue();
                            ChatLiveFollow live = chatViewModel.getLive();
                            if (value != null) {
                                live.onShown(value.getFirst(), taskState);
                            } else {
                                live.onState(taskState);
                            }
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TaskState) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$25, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$25", f = "ChatViewModel.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass25 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass25(Continuation<? super AnonymousClass25> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass25(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass25) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Pair<String, TaskState>> shownTask$app_release = ChatViewModel.this.getShownTask$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (shownTask$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.25.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Pair<String, ? extends TaskState>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Pair<String, ? extends TaskState> pair, Continuation<? super Unit> continuation) {
                        if (pair != null && chatViewModel.getSession().parallel()) {
                            chatViewModel.getLive().onShown(pair.getFirst(), pair.getSecond());
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$26, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$26", f = "ChatViewModel.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass26 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass26(Continuation<? super AnonymousClass26> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass26(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass26) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$26$1, reason: invalid class name */
        /* JADX INFO: compiled from: ChatViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "list", "ui", "Lcom/wangzan101/mika/chat/ui/ChatUi;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$26$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends QueuedFollowUp>, ChatUi, Continuation<? super List<? extends QueuedFollowUp>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(List<? extends QueuedFollowUp> list, ChatUi chatUi, Continuation<? super List<? extends QueuedFollowUp>> continuation) {
                return invoke2((List<QueuedFollowUp>) list, chatUi, (Continuation<? super List<QueuedFollowUp>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<QueuedFollowUp> list, ChatUi chatUi, Continuation<? super List<QueuedFollowUp>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = chatUi;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list = (List) this.L$0;
                String conversationId = ((ChatUi) this.L$1).getConversationId();
                if (conversationId == null) {
                    return CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    QueuedFollowUp queuedFollowUp = (QueuedFollowUp) obj2;
                    if (Intrinsics.areEqual(queuedFollowUp.getConversationId(), conversationId) && !queuedFollowUp.getClaimed() && queuedFollowUp.getSource() == QueuedSource.Explicit) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(ChatViewModel.this.followUps, ChatViewModel.this._ui, new AnonymousClass1(null));
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.26.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<QueuedFollowUp>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(List<QueuedFollowUp> list, Continuation<? super Unit> continuation) {
                        Object value;
                        ChatUi chatUiCopy;
                        MutableStateFlow mutableStateFlow = chatViewModel._ui;
                        do {
                            value = mutableStateFlow.getValue();
                            chatUiCopy = (ChatUi) value;
                            if (!Intrinsics.areEqual(chatUiCopy.getQueued(), list)) {
                                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : list, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                            }
                        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$27, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$27", f = "ChatViewModel.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass27 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass27(Continuation<? super AnonymousClass27> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass27(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass27) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<String> changes = ChatViewModel.this.getStore().getChanges();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (changes.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.27.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        Object value;
                        if (Intrinsics.areEqual(str, ((ChatUi) chatViewModel._ui.getValue()).getConversationId())) {
                            chatViewModel.getLive().syncSaved(str);
                        }
                        if (((Set) chatViewModel._deleted.getValue()).contains(str) && !chatViewModel.deleting.contains(str) && !chatViewModel.getStore().turns(str).isEmpty()) {
                            MutableStateFlow mutableStateFlow = chatViewModel._deleted;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, SetsKt.minus((Set<? extends String>) value, str)));
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$28, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$28", f = "ChatViewModel.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass28 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass28(Continuation<? super AnonymousClass28> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass28(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass28) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Takeover.Stage> takeoverStage$app_release = ChatViewModel.this.getTakeoverStage$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (takeoverStage$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.28.1
                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(Takeover.Stage stage, Continuation<? super Unit> continuation) {
                        Object value;
                        ChatUi chatUi;
                        if (chatViewModel.getSession().ownTask()) {
                            MutableStateFlow mutableStateFlow = chatViewModel._ui;
                            do {
                                value = mutableStateFlow.getValue();
                                chatUi = (ChatUi) value;
                            } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : stage, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Takeover.Stage) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$29, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$29", f = "ChatViewModel.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass29 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass29(Continuation<? super AnonymousClass29> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass29(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass29) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> screenOpen$app_release = ChatViewModel.this.getScreenOpen$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (screenOpen$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.29.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (z && chatViewModel.getSession().ownTask()) {
                            chatViewModel.getLive().onScreenOpened();
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$30, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$30", f = "ChatViewModel.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass30 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass30(Continuation<? super AnonymousClass30> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass30(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass30) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> sandboxReady$app_release = ChatViewModel.this.getSandboxReady$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (sandboxReady$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.30.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        Object value;
                        ChatUi chatUi;
                        MutableStateFlow mutableStateFlow = chatViewModel._ui;
                        do {
                            value = mutableStateFlow.getValue();
                            chatUi = (ChatUi) value;
                        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : z, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$31, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$31", f = "ChatViewModel.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass31 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass31(Continuation<? super AnonymousClass31> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass31(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass31) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<SharedFile>> sharedFiles$app_release = ChatViewModel.this.getSharedFiles$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (sharedFiles$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.31.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<SharedFile>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<SharedFile> list, Continuation<? super Unit> continuation) {
                        if (chatViewModel.getSession().ownTask()) {
                            chatViewModel.getLive().onSharedFiles(list);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$32, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$32", f = "ChatViewModel.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass32 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass32(Continuation<? super AnonymousClass32> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass32(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass32) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> autoRead$app_release = ChatViewModel.this.getAutoRead$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (autoRead$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.32.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (!z) {
                            chatViewModel.setAutoReadKey(null);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$33, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$33", f = "ChatViewModel.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass33 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass33(Continuation<? super AnonymousClass33> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass33(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass33) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<GeneratedAudio>> generatedAudios$app_release = ChatViewModel.this.getGeneratedAudios$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (generatedAudios$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.33.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<GeneratedAudio>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<GeneratedAudio> list, Continuation<? super Unit> continuation) {
                        if (chatViewModel.getSession().ownTask()) {
                            chatViewModel.getLive().onAudios(list);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$34, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$34", f = "ChatViewModel.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass34 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass34(Continuation<? super AnonymousClass34> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass34(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass34) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<GeneratedPhoto>> generatedPhotos$app_release = ChatViewModel.this.getGeneratedPhotos$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (generatedPhotos$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.34.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<GeneratedPhoto>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<GeneratedPhoto> list, Continuation<? super Unit> continuation) {
                        if (chatViewModel.getSession().ownTask()) {
                            chatViewModel.getLive().onPhotos(list);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$35, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$35", f = "ChatViewModel.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass35 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass35(Continuation<? super AnonymousClass35> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass35(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass35) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Map<String, RunNotes>> runNotes$app_release = ChatViewModel.this.getRunNotes$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (runNotes$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.35.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Map<String, RunNotes>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(Map<String, RunNotes> map, Continuation<? super Unit> continuation) {
                        Object value;
                        ChatUi chatUi;
                        ArrayList arrayList;
                        MutableStateFlow mutableStateFlow = chatViewModel._ui;
                        ChatViewModel chatViewModel2 = chatViewModel;
                        do {
                            value = mutableStateFlow.getValue();
                            chatUi = (ChatUi) value;
                            List<Exchange> exchanges = chatUi.getExchanges();
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(exchanges, 10));
                            Iterator<T> it = exchanges.iterator();
                            while (it.hasNext()) {
                                arrayList.add(chatViewModel2.getSession().withNotes((Exchange) it.next(), map));
                            }
                        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : arrayList, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$36, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$36", f = "ChatViewModel.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass36 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass36(Continuation<? super AnonymousClass36> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass36(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass36) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<RunEvent.Activity>> activities$app_release = ChatViewModel.this.getActivities$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (activities$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.36.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<RunEvent.Activity>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<RunEvent.Activity> list, Continuation<? super Unit> continuation) {
                        if (chatViewModel.getSession().ownTask()) {
                            chatViewModel.getLive().onActivities(list);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$37, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$37", f = "ChatViewModel.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass37 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass37(Continuation<? super AnonymousClass37> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass37(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass37) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<SteerNote>> steers$app_release = ChatViewModel.this.getSteers$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (steers$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.37.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<SteerNote>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<SteerNote> list, Continuation<? super Unit> continuation) {
                        if (chatViewModel.getSession().ownTask()) {
                            chatViewModel.getLive().onSteers(list);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$38, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$38", f = "ChatViewModel.kt", i = {}, l = {MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass38 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass38(Continuation<? super AnonymousClass38> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass38(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass38) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<List<String>> activeConversations$app_release = ChatViewModel.this.getActiveConversations$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (activeConversations$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.38.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                        chatViewModel.getLive().fillGoal();
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$39, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$39", f = "ChatViewModel.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass39 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass39(Continuation<? super AnonymousClass39> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass39(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass39) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Set<String>> summarizing$app_release = ChatViewModel.this.getSummarizing$app_release();
                final ChatViewModel chatViewModel = ChatViewModel.this;
                this.label = 1;
                if (summarizing$app_release.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel.39.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Set<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                        Object value;
                        ChatUi chatUi;
                        ArrayList arrayList;
                        MutableStateFlow mutableStateFlow = chatViewModel._ui;
                        ChatViewModel chatViewModel2 = chatViewModel;
                        do {
                            value = mutableStateFlow.getValue();
                            chatUi = (ChatUi) value;
                            List<Exchange> exchanges = chatUi.getExchanges();
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(exchanges, 10));
                            Iterator<T> it = exchanges.iterator();
                            while (it.hasNext()) {
                                arrayList.add(chatViewModel2.getSession().withSummarizing((Exchange) it.next(), set));
                            }
                        } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : arrayList, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null)));
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final StateFlow<DeleteBatch> getDeleteBatch() {
        return this.deleteBatch;
    }

    public final String livePlace(Exchange ex) {
        RunEvent.Activity activityPrevious;
        String target;
        String target2;
        Intrinsics.checkNotNullParameter(ex, "ex");
        List<RunEvent.Activity> activities = ex.getActivities();
        ListIterator<RunEvent.Activity> listIterator = activities.listIterator(activities.size());
        do {
            if (!listIterator.hasPrevious()) {
                activityPrevious = null;
                break;
            }
            activityPrevious = listIterator.previous();
            target2 = activityPrevious.getTarget();
        } while (target2 == null || StringsKt.isBlank(target2));
        RunEvent.Activity activity = activityPrevious;
        if (activity == null || (target = activity.getTarget()) == null) {
            return null;
        }
        return ChatReduce.INSTANCE.where$app_release(target, this.appLabel);
    }

    public final String runningGoal(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.runGoal.invoke(conversationId);
    }

    public final boolean canSwitch() {
        return this.session.parallel() || !this.session.busy();
    }

    public final boolean busy() {
        return this.session.busy();
    }

    public final void refresh() {
        this.live.refresh();
    }

    public final void switchTo(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.chats.switchTo(conversationId);
    }

    public final void openWorkflowConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.chats.openWorkflowConversation(conversationId);
    }

    public final void openPersonalTask(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.chats.openPersonalTask(conversationId);
    }

    public final void openConversationAt(String id, ChatTarget target) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(target, "target");
        this.chats.openConversationAt(id, target);
    }

    public final Flow<List<ConversationCall>> calls(String conversationId) {
        Flow<List<ConversationCall>> flowObserveCalls;
        return (conversationId == null || (flowObserveCalls = this.store.observeCalls(conversationId)) == null) ? FlowKt.flowOf(CollectionsKt.emptyList()) : flowObserveCalls;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatViewModel$deskTaskTitles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatViewModel$deskTaskTitles$2", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C12082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
        final /* synthetic */ List<String> $ids;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12082(List<String> list, ChatViewModel chatViewModel, Continuation<? super C12082> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = chatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12082(this.$ids, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, String>> continuation) {
            return ((C12082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<String> list = this.$ids;
            ChatViewModel chatViewModel = this.this$0;
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                String strTitle = chatViewModel.getStore().title(str);
                Pair pair = strTitle != null ? TuplesKt.to(str, strTitle) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            return MapsKt.toMap(arrayList);
        }
    }

    public final Object deskTaskTitles(List<String> list, Continuation<? super Map<String, String>> continuation) {
        return BuildersKt.withContext(this.io, new C12082(list, this, null), continuation);
    }

    public final void consumeJump(ChatJump jump) {
        Intrinsics.checkNotNullParameter(jump, "jump");
        this.chats.consumeJump(jump);
    }

    /* JADX INFO: renamed from: createProject-CmtIpJM, reason: not valid java name */
    public final Result<Project> m7358createProjectCmtIpJM(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.chats.m7256createProjectCmtIpJM(name);
    }

    /* JADX INFO: renamed from: renameProject-YNEx5aM, reason: not valid java name */
    public final Result<Project> m7359renameProjectYNEx5aM(String projectId, String name) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        Intrinsics.checkNotNullParameter(name, "name");
        return this.chats.m7257renameProjectYNEx5aM(projectId, name);
    }

    public final ProjectDeleteImpact projectDeleteImpact(String projectId) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        return this.chats.projectDeleteImpact(projectId);
    }

    public final void deleteProject(String projectId) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        this.chats.deleteProject(projectId);
    }

    public final void openConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.chats.openConversation(id);
    }

    public static /* synthetic */ void newConversation$default(ChatViewModel chatViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        chatViewModel.newConversation(str);
    }

    public final void newConversation(String projectId) {
        this.chats.newConversation(projectId);
    }

    public final boolean currentRunning() {
        return this.chats.currentRunning();
    }

    public final DeleteImpact deleteImpact(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.chats.deleteImpact(id);
    }

    public final void deleteConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.chats.deleteConversation(id);
    }

    public final void clearDeleteBatch() {
        this.chats.clearDeleteBatch();
    }

    public final void deleteConversations(Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.chats.deleteConversations(ids);
    }

    public final void renameConversation(String id, String title) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.chats.renameConversation(id, title);
    }

    public final void setPinned(String id, boolean pinned) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.chats.setPinned(id, pinned);
    }

    public final boolean archiveConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.chats.archiveConversation(id);
    }

    public final void unarchiveConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.chats.unarchiveConversation(id);
    }

    public final void unarchiveConversations(Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.chats.unarchiveConversations(ids);
    }

    public final int archiveConversations(Collection<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.chats.archiveConversations(ids);
    }

    public final Integer branchTurn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.branching.branchTurn(key);
    }

    public final Integer retryTurn(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.branching.retryTurn(key);
    }

    public final void clearBranchCopy() {
        this.branching.clearBranchCopy();
    }

    public final Object branchFrom(int i, Continuation<? super String> continuation) {
        return this.branching.branchFrom(i, continuation);
    }

    public final Object branchBefore(int i, Continuation<? super BranchRetry> continuation) {
        return this.branching.branchBefore(i, continuation);
    }

    public static /* synthetic */ void attach$default(ChatViewModel chatViewModel, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = chatViewModel._ui.getValue().getConversationId();
        }
        chatViewModel.attach(list, str);
    }

    public final void attach(List<String> uris, String conversationId) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        this.attaching.attach(uris, conversationId);
    }

    public final void importDeviceAttachments$app_release(String conversationId, List<String> paths, Function3<? super String, ? super String, ? super Continuation<? super DeviceFileImport>, ? extends Object> copy) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(copy, "copy");
        this.attaching.importDeviceAttachments$app_release(conversationId, paths, copy);
    }

    public final String libraryTargetConversation() {
        return this.attaching.libraryTargetConversation();
    }

    public final String claimConversation() {
        return this.session.draftConversation();
    }

    public final LibraryAddPlan planLibraryAttachments(String conversationId, List<? extends LibraryFileHandle> sources) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(sources, "sources");
        return this.attaching.planLibraryAttachments(conversationId, sources);
    }

    public static /* synthetic */ LibraryMergeResult addLibraryAttachments$default(ChatViewModel chatViewModel, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return chatViewModel.addLibraryAttachments(str, list, i);
    }

    public final LibraryMergeResult addLibraryAttachments(String conversationId, List<LibraryStaged> items, int overLimit) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(items, "items");
        return this.attaching.addLibraryAttachments(conversationId, items, overLimit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryAttachmentResult addLibraryAttachment$default(ChatViewModel chatViewModel, String str, PendingAttachment pendingAttachment, LibraryFileHandle libraryFileHandle, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            libraryFileHandle = null;
        }
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return chatViewModel.addLibraryAttachment(str, pendingAttachment, libraryFileHandle, function0);
    }

    public final LibraryAttachmentResult addLibraryAttachment(String conversationId, PendingAttachment item, LibraryFileHandle source, Function0<Unit> release) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(release, "release");
        return this.attaching.addLibraryAttachment(conversationId, item, source, release);
    }

    public final boolean toggleAttachment(PendingAttachment item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.attaching.toggleAttachment(item);
    }

    public final void removeAttachment(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.attaching.removeAttachment(uri);
    }

    public final void dismissRejected() {
        this.attaching.dismissRejected();
    }

    public final List<ConversationSummary> withDrafts(List<ConversationSummary> history) {
        Intrinsics.checkNotNullParameter(history, "history");
        return this.drafting.withDrafts(history);
    }

    public final void input(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.drafting.input(text);
    }

    public final List<String> saveDraftTexts$app_release() {
        return this.drafting.saveDraftTexts$app_release();
    }

    public final void restoreDraftTexts$app_release(List<String> saved) {
        Intrinsics.checkNotNullParameter(saved, "saved");
        this.drafting.restoreDraftTexts$app_release(saved);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean openSharedDraft$default(ChatViewModel chatViewModel, SharedDraft sharedDraft, boolean z, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return chatViewModel.openSharedDraft(sharedDraft, z, list, i);
    }

    public final boolean openSharedDraft(SharedDraft prepared, boolean inCurrentConversation, List<AttachmentFailure> rejected, int overLimit) {
        Intrinsics.checkNotNullParameter(prepared, "prepared");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        return this.drafting.openSharedDraft(prepared, inCurrentConversation, rejected, overLimit);
    }

    public final boolean confirmPendingSharedDraft() {
        return this.drafting.confirmPendingSharedDraft();
    }

    public final void cancelPendingSharedDraft() {
        this.drafting.cancelPendingSharedDraft();
    }

    public final void quote(QuoteMessage.From from, String text) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(text, "text");
        this.sending.quote(from, text);
    }

    public final void clearQuote() {
        this.sending.clearQuote();
    }

    public final boolean send(String text, Prerequisites.Check check) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(check, "check");
        return this.sending.send(text, check);
    }

    public final void startQueued() {
        this.sending.startQueued();
    }

    public final boolean cancelQueued(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.sending.cancelQueued(id);
    }

    public final String editQueued(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.sending.editQueued(id);
    }

    public final boolean withdrawSteer(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        return this.sending.withdrawSteer(messageId);
    }

    public final String editSteer(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        return this.sending.editSteer(messageId);
    }

    public final void dismissBlocked() {
        this.sending.dismissBlocked();
    }

    public final void cancel() {
        this.sending.cancel();
    }

    public final void resume() {
        this.sending.resume();
    }

    public final void takeOver() {
        this.sending.takeOver();
    }

    public final void handBack() {
        this.sending.handBack();
    }

    public final void finishedMyself() {
        this.sending.finishedMyself();
    }

    public final void skip() {
        this.sending.skip();
    }

    public final void answer(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.sending.answer(text);
    }

    public final void approve(int key) {
        this.sending.approve(key);
    }

    public final void decline(int key) {
        this.sending.decline(key);
    }

    public final void expandPip() {
        this.sending.expandPip();
    }

    public final void attendPip() {
        this.sending.attendPip();
    }

    public final void collapsePip() {
        this.sending.collapsePip();
    }

    public final void closePip() {
        this.sending.closePip();
    }

    public final void reopenPip() {
        this.sending.reopenPip();
    }

    public final void togglePipSound() {
        this.sending.togglePipSound();
    }

    public final void showDeskScreen(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.actions.show(taskId);
    }

    public final void togglePipSoundIn(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.actions.togglePipSoundIn(taskId);
    }

    public final void pageShown(boolean shown) {
        ChatDesk chatDesk = this.desking;
        if (chatDesk != null) {
            chatDesk.pageShown(shown);
        }
    }

    public final void answerDeskTask(String taskId, String words) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(words, "words");
        ChatDesk chatDesk = this.desking;
        if (chatDesk != null) {
            chatDesk.answer(taskId, words);
        }
    }

    public final void cancelDeskTask(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        ChatDesk chatDesk = this.desking;
        if (chatDesk != null) {
            chatDesk.cancel(taskId);
        }
    }

    public final NeedOps deskNeedOps$app_release(final String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return new NeedOps(new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatViewModel.deskNeedOps$lambda$22(this.f$0, taskId);
            }
        }, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatViewModel.deskNeedOps$lambda$23(this.f$0, taskId);
            }
        }, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatViewModel.deskNeedOps$lambda$24(this.f$0, taskId);
            }
        }, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatViewModel.deskNeedOps$lambda$25(this.f$0, taskId);
            }
        }, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatViewModel.deskNeedOps$lambda$26(this.f$0, taskId);
            }
        }, new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatViewModel.deskNeedOps$lambda$27(this.f$0, taskId);
            }
        }, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel.deskNeedOps$lambda$28(this.f$0, taskId, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatViewModel.deskNeedOps$lambda$29(this.f$0, taskId, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$22(ChatViewModel chatViewModel, String str) {
        chatViewModel.cancelDeskTask(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$23(ChatViewModel chatViewModel, String str) {
        chatViewModel.actions.resumeIn(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$24(ChatViewModel chatViewModel, String str) {
        chatViewModel.actions.takeOverIn(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$25(ChatViewModel chatViewModel, String str) {
        chatViewModel.actions.handBackIn(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$26(ChatViewModel chatViewModel, String str) {
        chatViewModel.actions.finishedMyselfIn(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$27(ChatViewModel chatViewModel, String str) {
        chatViewModel.actions.skipIn(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$28(ChatViewModel chatViewModel, String str, int i) {
        chatViewModel.actions.approveIn(str, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deskNeedOps$lambda$29(ChatViewModel chatViewModel, String str, int i) {
        chatViewModel.actions.declineIn(str, i);
        return Unit.INSTANCE;
    }

    public final String noteText(MemoryNote note) {
        Intrinsics.checkNotNullParameter(note, "note");
        return this.noting.noteText(note);
    }

    public final void undoNote(String runId, MemoryNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        this.noting.undoNote(runId, note);
    }

    public final void approveNote(String runId, MemoryNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        this.noting.approveNote(runId, note);
    }

    public final void rejectNote(String runId, MemoryNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        this.noting.rejectNote(runId, note);
    }

    public final List<String> usedMemoryTexts(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.noting.usedMemoryTexts(ids);
    }

    public final void viewSkill(SkillNote note) {
        Intrinsics.checkNotNullParameter(note, "note");
        this.noting.viewSkill(note);
    }

    public final void restoreSkill(String runId, SkillNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        this.noting.restoreSkill(runId, note);
    }

    public final void deleteSkill(String runId, SkillNote note) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(note, "note");
        this.noting.deleteSkill(runId, note);
    }

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0002\b\u000fJ/\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u00140\u0013H\u0000¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatViewModel$Companion;", "", "<init>", "()V", "DONE_LINGER_MS", "", "reduce", "Lcom/wangzan101/mika/chat/ui/Exchange;", "ex", "s", "Lcom/wangzan101/mika/core/agent/TaskState;", "appLabel", "Lkotlin/Function1;", "", "toolLabel", "reduce$app_release", "withAttachments", "text", "files", "", "Lkotlin/Pair;", "withAttachments$app_release", "sizeLabel", "bytes", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String reduce$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String reduce$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Exchange reduce$app_release$default(Companion companion, Exchange exchange, TaskState taskState, Function1 function1, Function1 function2, int i, Object obj) {
            if ((i & 4) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatViewModel.Companion.reduce$lambda$0((String) obj2);
                    }
                };
            }
            if ((i & 8) != 0) {
                function2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatViewModel$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatViewModel.Companion.reduce$lambda$1((String) obj2);
                    }
                };
            }
            return companion.reduce$app_release(exchange, taskState, function1, function2);
        }

        public final Exchange reduce$app_release(Exchange ex, TaskState s, Function1<? super String, String> appLabel, Function1<? super String, String> toolLabel) {
            Intrinsics.checkNotNullParameter(ex, "ex");
            Intrinsics.checkNotNullParameter(s, "s");
            Intrinsics.checkNotNullParameter(appLabel, "appLabel");
            Intrinsics.checkNotNullParameter(toolLabel, "toolLabel");
            return ChatReduce.INSTANCE.reduce$app_release(ex, s, appLabel, toolLabel);
        }

        public final String withAttachments$app_release(String text, List<Pair<String, Long>> files) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(files, "files");
            return ChatReduce.INSTANCE.withAttachments$app_release(text, files);
        }

        public final String sizeLabel(long bytes) {
            return ChatReduce.INSTANCE.sizeLabel(bytes);
        }
    }
}
