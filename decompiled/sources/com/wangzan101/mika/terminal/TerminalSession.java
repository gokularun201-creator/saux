package com.wangzan101.mika.terminal;

import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.sandbox.SandboxShell;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TerminalSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001BB3\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u00103\u001a\u000204H\u0082@¢\u0006\u0002\u00105J\u000e\u00106\u001a\u0002042\u0006\u00107\u001a\u00020\u0003J\u000e\u00108\u001a\u0002042\u0006\u00109\u001a\u00020!J\u0016\u0010:\u001a\u0002042\u0006\u0010;\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u001aJ\u0006\u0010=\u001a\u00020!J\u0006\u0010>\u001a\u00020?J\u0006\u0010@\u001a\u000204J\b\u0010A\u001a\u000204H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\n 0*\u0004\u0018\u00010/0/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/wangzan101/mika/terminal/TerminalSession;", "", TerminalActivity.EXTRA_CONVERSATION, "", TerminalActivity.EXTRA_TITLE, "network", "", "shell", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxShell;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/core/cap/sandbox/SandboxShell;Lkotlinx/coroutines/CoroutineScope;)V", "getConversationId", "()Ljava/lang/String;", "getTitle", "getNetwork", "()Z", "_phase", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/terminal/TerminalSession$Phase;", "phase", "Lkotlinx/coroutines/flow/StateFlow;", "getPhase", "()Lkotlinx/coroutines/flow/StateFlow;", "_exitCode", "", "exitCode", "getExitCode", "ring", "Lcom/wangzan101/mika/terminal/TerminalRingBuffer;", "_output", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "output", "Lkotlinx/coroutines/flow/SharedFlow;", "getOutput", "()Lkotlinx/coroutines/flow/SharedFlow;", "history", "Lkotlin/collections/ArrayDeque;", "getHistory", "()Lkotlin/collections/ArrayDeque;", "echoInput", "getEchoInput", "shellClosed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "writer", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "lifecycle", "Lkotlinx/coroutines/Job;", "drainOutput", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "write", "line", "writeBytes", "bytes", "resize", "cols", "rows", "snapshot", "droppedBytes", "", AppAfterTask.CLOSE, "releaseShell", "Phase", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalSession {
    public static final int $stable = 8;
    private final MutableStateFlow<Integer> _exitCode;
    private final MutableSharedFlow<byte[]> _output;
    private final MutableStateFlow<Phase> _phase;
    private final String conversationId;
    private final boolean echoInput;
    private final StateFlow<Integer> exitCode;
    private final ArrayDeque<String> history;
    private final Job lifecycle;
    private final boolean network;
    private final SharedFlow<byte[]> output;
    private final StateFlow<Phase> phase;
    private final TerminalRingBuffer ring;
    private final SandboxShell shell;
    private final AtomicBoolean shellClosed;
    private final String title;
    private final ExecutorService writer;

    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/terminal/TerminalSession$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "Running", "Exited", "Revoked", "Closed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Phase {
        Running,
        Exited,
        Revoked,
        Closed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.terminal.TerminalSession$drainOutput$1, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.terminal.TerminalSession", f = "TerminalSession.kt", i = {0, 0}, l = {130}, m = "drainOutput", n = {"buf", "input"}, s = {"L$0", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return TerminalSession.this.drainOutput(this);
        }
    }

    public TerminalSession(String conversationId, String str, boolean z, SandboxShell shell, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.conversationId = conversationId;
        this.title = str;
        this.network = z;
        this.shell = shell;
        MutableStateFlow<Phase> MutableStateFlow = StateFlowKt.MutableStateFlow(Phase.Running);
        this._phase = MutableStateFlow;
        this.phase = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Integer> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._exitCode = MutableStateFlow2;
        this.exitCode = FlowKt.asStateFlow(MutableStateFlow2);
        this.ring = new TerminalRingBuffer(1048576);
        MutableSharedFlow<byte[]> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 64, null, 5, null);
        this._output = mutableSharedFlowMutableSharedFlow$default;
        this.output = mutableSharedFlowMutableSharedFlow$default;
        this.history = new ArrayDeque<>();
        this.shellClosed = new AtomicBoolean();
        this.writer = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.wangzan101.mika.terminal.TerminalSession$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return TerminalSession.writer$lambda$1(runnable);
            }
        });
        this.lifecycle = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TerminalSession$lifecycle$1(this, null), 3, null);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getNetwork() {
        return this.network;
    }

    public final StateFlow<Phase> getPhase() {
        return this.phase;
    }

    public final StateFlow<Integer> getExitCode() {
        return this.exitCode;
    }

    public final SharedFlow<byte[]> getOutput() {
        return this.output;
    }

    public final ArrayDeque<String> getHistory() {
        return this.history;
    }

    public final boolean getEchoInput() {
        return this.echoInput;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread writer$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "mika-terminal-write");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object drainOutput(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        InputStream output;
        InputStream inputStream;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    byte[] bArr2 = new byte[16384];
                    output = this.shell.getOutput();
                    inputStream = output;
                    bArr = bArr2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    inputStream = (InputStream) anonymousClass1.L$2;
                    output = (Closeable) anonymousClass1.L$1;
                    bArr = (byte[]) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 < 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(output, null);
                        break;
                    }
                    if (i2 != 0) {
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        this.ring.append(bArrCopyOf);
                        MutableSharedFlow<byte[]> mutableSharedFlow = this._output;
                        anonymousClass1.L$0 = bArr;
                        anonymousClass1.L$1 = output;
                        anonymousClass1.L$2 = inputStream;
                        anonymousClass1.label = 1;
                        if (mutableSharedFlow.emit(bArrCopyOf, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(output, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
        }
        return Unit.INSTANCE;
    }

    public final void write(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        if (line.length() > 0) {
            this.history.addLast(line);
            while (this.history.size() > 200) {
                this.history.removeFirst();
            }
        }
        byte[] bytes = (line + StringUtils.LF).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writeBytes(bytes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeBytes$lambda$5$lambda$4(TerminalSession terminalSession, byte[] bArr) {
        try {
            Result.Companion companion = Result.INSTANCE;
            terminalSession.shell.getInput().write(bArr);
            terminalSession.shell.getInput().flush();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void writeBytes(final byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            Result.Companion companion = Result.INSTANCE;
            TerminalSession terminalSession = this;
            this.writer.execute(new Runnable() { // from class: com.wangzan101.mika.terminal.TerminalSession$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TerminalSession.writeBytes$lambda$5$lambda$4(this.f$0, bytes);
                }
            });
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void resize(int cols, int rows) {
        if (1 > cols || cols >= 1001 || 1 > rows || rows >= 1001) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TerminalSession terminalSession = this;
            this.shell.resize(cols, rows);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final byte[] snapshot() {
        return this.ring.snapshot();
    }

    public final long droppedBytes() {
        return this.ring.droppedBytes();
    }

    public final void close() {
        this._phase.setValue(Phase.Closed);
        Job.DefaultImpls.cancel$default(this.lifecycle, (CancellationException) null, 1, (Object) null);
        releaseShell();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseShell() {
        if (this.shellClosed.compareAndSet(false, true)) {
            this.writer.shutdownNow();
            ThreadsKt.thread$default(false, true, null, "mika-terminal-close", 0, new Function0() { // from class: com.wangzan101.mika.terminal.TerminalSession$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalSession.releaseShell$lambda$8(this.f$0);
                }
            }, 21, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit releaseShell$lambda$8(TerminalSession terminalSession) {
        try {
            Result.Companion companion = Result.INSTANCE;
            terminalSession.shell.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
