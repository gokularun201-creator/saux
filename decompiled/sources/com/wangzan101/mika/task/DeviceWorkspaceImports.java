package com.wangzan101.mika.task;

import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.cap.sandbox.AttachmentFailureReason;
import com.wangzan101.mika.cap.sandbox.AttachmentLimits;
import com.wangzan101.mika.cap.sandbox.Attachments;
import com.wangzan101.mika.cap.sandbox.ImportResult;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: DeviceWorkspaceImports.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 +2\u00020\u0001:\u0002*+B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00170\nH\u0086@¢\u0006\u0002\u0010\u0018J,\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0005H\u0086@¢\u0006\u0002\u0010\u001bJ,\u0010\u001c\u001a\u00020\u00132\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0082@¢\u0006\u0002\u0010\u001fJ>\u0010 \u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00052\u0010\b\u0002\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0005H\u0082@¢\u0006\u0002\u0010#J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\u001aH\u0002J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020)H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/task/DeviceWorkspaceImports;", "", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "freeBytes", "Lkotlin/Function0;", "", "imports", "Lcom/wangzan101/mika/task/DeviceImportStore;", "resolveWorkspace", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "conversationIdFor", "limits", "Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/task/DeviceImportStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "fromFolder", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", "path", VoiceVendors.F_WORKSPACE, AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/io/InputStream;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromHelper", "Landroid/os/ParcelFileDescriptor;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "locked", "block", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copy", "metadata", "Lcom/wangzan101/mika/task/DeviceWorkspaceImports$SourceMetadata;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fd", "readableCopy", "", "key", "record", "Lcom/wangzan101/mika/task/DeviceImportRecord;", "SourceMetadata", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceWorkspaceImports {
    private final Function1<String, String> conversationIdFor;
    private final SandboxDirs dirs;
    private final Function0<Long> freeBytes;
    private final DeviceImportStore imports;
    private final Function0<AttachmentLimits> limits;
    private final Function1<String, WorkspaceKey> resolveWorkspace;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Mutex importLock = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.task.DeviceWorkspaceImports$copy$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceWorkspaceImports.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.DeviceWorkspaceImports", f = "DeviceWorkspaceImports.kt", i = {}, l = {63}, m = "copy", n = {}, s = {})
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
            return DeviceWorkspaceImports.this.copy(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceWorkspaceImports(SandboxDirs dirs, Function0<Long> freeBytes, DeviceImportStore imports, Function1<? super String, ? extends WorkspaceKey> resolveWorkspace, Function1<? super String, String> conversationIdFor, Function0<AttachmentLimits> limits) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(freeBytes, "freeBytes");
        Intrinsics.checkNotNullParameter(imports, "imports");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        Intrinsics.checkNotNullParameter(conversationIdFor, "conversationIdFor");
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.dirs = dirs;
        this.freeBytes = freeBytes;
        this.imports = imports;
        this.resolveWorkspace = resolveWorkspace;
        this.conversationIdFor = conversationIdFor;
        this.limits = limits;
    }

    public static final /* synthetic */ SourceMetadata access$metadata(DeviceWorkspaceImports deviceWorkspaceImports, ParcelFileDescriptor parcelFileDescriptor) {
        return deviceWorkspaceImports.metadata(parcelFileDescriptor);
    }

    public /* synthetic */ DeviceWorkspaceImports(SandboxDirs sandboxDirs, Function0 function0, DeviceImportStore deviceImportStore, Function1 function1, Function1 function2, Function0 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxDirs, function0, deviceImportStore, function1, function2, (i & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceWorkspaceImports._init_$lambda$0();
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachmentLimits _init_$lambda$0() {
        return AttachmentLimits.INSTANCE.getDEFAULT();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.DeviceWorkspaceImports$fromFolder$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceWorkspaceImports.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.DeviceWorkspaceImports$fromFolder$2", f = "DeviceWorkspaceImports.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
    static final class C16992 extends SuspendLambda implements Function1<Continuation<? super DeviceFileImport>, Object> {
        final /* synthetic */ Function1<String, InputStream> $open;
        final /* synthetic */ String $path;
        final /* synthetic */ String $workspace;
        Object L$0;
        int label;
        final /* synthetic */ DeviceWorkspaceImports this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C16992(Function1<? super String, ? extends InputStream> function1, String str, DeviceWorkspaceImports deviceWorkspaceImports, String str2, Continuation<? super C16992> continuation) {
            super(1, continuation);
            this.$open = function1;
            this.$path = str;
            this.this$0 = deviceWorkspaceImports;
            this.$workspace = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream invokeSuspend$lambda$1$lambda$0(InputStream inputStream) {
            return inputStream;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C16992(this.$open, this.$path, this.this$0, this.$workspace, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super DeviceFileImport> continuation) {
            return ((C16992) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Throwable th;
            Closeable closeable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InputStream inputStreamInvoke = this.$open.invoke(this.$path);
                DeviceWorkspaceImports deviceWorkspaceImports = this.this$0;
                String str = this.$path;
                String str2 = this.$workspace;
                try {
                    final InputStream inputStream = inputStreamInvoke;
                    Function0 function0 = new Function0() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports$fromFolder$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceWorkspaceImports.C16992.invokeSuspend$lambda$1$lambda$0(inputStream);
                        }
                    };
                    this.L$0 = inputStreamInvoke;
                    this.label = 1;
                    Object objCopy$default = DeviceWorkspaceImports.copy$default(deviceWorkspaceImports, str, str2, function0, null, this, 8, null);
                    if (objCopy$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objCopy$default;
                    closeable = inputStreamInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = inputStreamInvoke;
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th4;
                    }
                }
            }
            DeviceFileImport deviceFileImport = (DeviceFileImport) obj;
            CloseableKt.closeFinally(closeable, null);
            return deviceFileImport;
        }
    }

    public final Object fromFolder(String str, String str2, Function1<? super String, ? extends InputStream> function1, Continuation<? super DeviceFileImport> continuation) {
        return locked(new C16992(function1, str, this, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.DeviceWorkspaceImports$fromHelper$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceWorkspaceImports.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.DeviceWorkspaceImports$fromHelper$2", f = "DeviceWorkspaceImports.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    static final class C17002 extends SuspendLambda implements Function1<Continuation<? super DeviceFileImport>, Object> {
        final /* synthetic */ Function0<ParcelFileDescriptor> $open;
        final /* synthetic */ String $path;
        final /* synthetic */ String $workspace;
        Object L$0;
        int label;
        final /* synthetic */ DeviceWorkspaceImports this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17002(Function0<? extends ParcelFileDescriptor> function0, DeviceWorkspaceImports deviceWorkspaceImports, String str, String str2, Continuation<? super C17002> continuation) {
            super(1, continuation);
            this.$open = function0;
            this.this$0 = deviceWorkspaceImports;
            this.$path = str;
            this.$workspace = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C17002(this.$open, this.this$0, this.$path, this.$workspace, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super DeviceFileImport> continuation) {
            return ((C17002) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Throwable th;
            Closeable closeable;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ParcelFileDescriptor parcelFileDescriptorInvoke = this.$open.invoke();
                final DeviceWorkspaceImports deviceWorkspaceImports = this.this$0;
                String str = this.$path;
                String str2 = this.$workspace;
                try {
                    final ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorInvoke;
                    Function0 function0 = new Function0() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports$fromHelper$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceWorkspaceImports.C17002.invokeSuspend$lambda$2$lambda$0(parcelFileDescriptor);
                        }
                    };
                    Function0 function1 = new Function0() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports$fromHelper$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceWorkspaceImports.access$metadata(deviceWorkspaceImports, parcelFileDescriptor);
                        }
                    };
                    this.L$0 = parcelFileDescriptorInvoke;
                    this.label = 1;
                    Object objCopy = deviceWorkspaceImports.copy(str, str2, function0, function1, this);
                    if (objCopy == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objCopy;
                    closeable = parcelFileDescriptorInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = parcelFileDescriptorInvoke;
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th4;
                    }
                }
            }
            DeviceFileImport deviceFileImport = (DeviceFileImport) obj;
            CloseableKt.closeFinally(closeable, null);
            return deviceFileImport;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream invokeSuspend$lambda$2$lambda$0(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptor.AutoCloseInputStream(ParcelFileDescriptor.dup(parcelFileDescriptor.getFileDescriptor()));
        }
    }

    public final Object fromHelper(String str, String str2, Function0<? extends ParcelFileDescriptor> function0, Continuation<? super DeviceFileImport> continuation) {
        return locked(new C17002(function0, this, str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.DeviceWorkspaceImports$locked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeviceWorkspaceImports.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.DeviceWorkspaceImports$locked$2", f = "DeviceWorkspaceImports.kt", i = {0, 1}, l = {112, 44}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C17012 extends SuspendLambda implements Function1<Continuation<? super DeviceFileImport>, Object> {
        final /* synthetic */ Function1<Continuation<? super DeviceFileImport>, Object> $block;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17012(Function1<? super Continuation<? super DeviceFileImport>, ? extends Object> function1, Continuation<? super C17012> continuation) {
            super(1, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C17012(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super DeviceFileImport> continuation) {
            return ((C17012) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex importLock;
            Function1<Continuation<? super DeviceFileImport>, Object> function1;
            Throwable th;
            Mutex mutex;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    importLock = DeviceWorkspaceImports.Companion.getImportLock();
                    function1 = this.$block;
                    this.L$0 = importLock;
                    this.L$1 = function1;
                    this.label = 1;
                    if (importLock.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            DeviceFileImport deviceFileImport = (DeviceFileImport) obj;
                            mutex.unlock(null);
                            return deviceFileImport;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    function1 = (Function1) this.L$1;
                    Mutex mutex2 = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    importLock = mutex2;
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                DeviceWorkspaceImports$locked$2$1$1 deviceWorkspaceImports$locked$2$1$1 = new DeviceWorkspaceImports$locked$2$1$1(function1, null);
                this.L$0 = importLock;
                this.L$1 = null;
                this.label = 2;
                Object objWithContext = BuildersKt.withContext(io2, deviceWorkspaceImports$locked$2$1$1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Mutex mutex3 = importLock;
                obj = objWithContext;
                mutex = mutex3;
                DeviceFileImport deviceFileImport2 = (DeviceFileImport) obj;
                mutex.unlock(null);
                return deviceFileImport2;
            } catch (Throwable th3) {
                Mutex mutex4 = importLock;
                th = th3;
                mutex = mutex4;
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object locked(Function1<? super Continuation<? super DeviceFileImport>, ? extends Object> function1, Continuation<? super DeviceFileImport> continuation) {
        return this.dirs.getTree().shared(new C17012(function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:57:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object copy(final String str, final String str2, Function0<? extends InputStream> function0, final Function0<SourceMetadata> function1, Continuation<? super DeviceFileImport> continuation) throws SandboxError {
        AnonymousClass1 anonymousClass1;
        Object next;
        String lowerCase;
        AttachmentFailureReason reason;
        String strName;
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
        Object objImportOne$app_release = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objImportOne$app_release);
            final WorkspaceKey workspaceKeyInvoke = this.resolveWorkspace.invoke(str2);
            final SourceMetadata sourceMetadataInvoke = function1.invoke();
            if (sourceMetadataInvoke != null) {
                try {
                    Iterator it = CollectionsKt.asReversed(this.imports.listByWorkspace(workspaceKeyInvoke.getWire())).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        DeviceImportRecord deviceImportRecord = (DeviceImportRecord) next;
                        if (Intrinsics.areEqual(deviceImportRecord.getSourcePath(), str) && deviceImportRecord.getSize() == sourceMetadataInvoke.getSize()) {
                            Long sourceModifiedSeconds = deviceImportRecord.getSourceModifiedSeconds();
                            long seconds = sourceMetadataInvoke.getSeconds();
                            if (sourceModifiedSeconds != null && sourceModifiedSeconds.longValue() == seconds) {
                                Long sourceModifiedNanos = deviceImportRecord.getSourceModifiedNanos();
                                long nanos = sourceMetadataInvoke.getNanos();
                                if (sourceModifiedNanos != null && sourceModifiedNanos.longValue() == nanos && readableCopy(workspaceKeyInvoke, deviceImportRecord)) {
                                    break;
                                }
                            }
                        }
                    }
                    DeviceImportRecord deviceImportRecord2 = (DeviceImportRecord) next;
                    if (deviceImportRecord2 != null) {
                        return new DeviceFileImport(deviceImportRecord2.getWorkspacePath(), deviceImportRecord2.getSize());
                    }
                } catch (Exception unused) {
                    throw new SandboxError("record_error", "Could not read device import records.", true);
                }
            }
            final File fileWorkspace = this.dirs.workspace(workspaceKeyInvoke);
            Attachments attachments = Attachments.INSTANCE;
            WorkspaceFileGate gate = this.dirs.getGate();
            String strSafeName = Attachments.INSTANCE.safeName(StringsKt.substringAfterLast$default(str, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null));
            Function0<Long> function2 = this.freeBytes;
            Function0<Long> function3 = new Function0() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(DeviceWorkspaceImports.copy$lambda$2(fileWorkspace));
                }
            };
            Function1<? super Pair<String, Long>, Unit> function4 = new Function1() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceWorkspaceImports.copy$lambda$4(sourceMetadataInvoke, this, str2, str, workspaceKeyInvoke, function1, (Pair) obj);
                }
            };
            Function1<? super Exception, Unit> function5 = new Function1() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceWorkspaceImports.copy$lambda$5((Exception) obj);
                }
            };
            AttachmentLimits attachmentLimitsInvoke = this.limits.invoke();
            anonymousClass2.label = 1;
            objImportOne$app_release = attachments.importOne$app_release(fileWorkspace, gate, strSafeName, function2, function3, function0, function4, function5, attachmentLimitsInvoke, anonymousClass2);
            if (objImportOne$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objImportOne$app_release);
        }
        ImportResult importResult = (ImportResult) objImportOne$app_release;
        Pair pair = (Pair) CollectionsKt.singleOrNull((List) importResult.getAdded());
        if (pair == null) {
            AttachmentFailure attachmentFailure = (AttachmentFailure) CollectionsKt.firstOrNull((List) importResult.getFailures());
            if (attachmentFailure == null || (reason = attachmentFailure.getReason()) == null || (strName = reason.name()) == null) {
                lowerCase = "io_error";
            } else {
                lowerCase = strName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null) {
                    lowerCase = "io_error";
                }
            }
            throw new SandboxError(lowerCase, "Could not copy the device file to the workspace (" + lowerCase + ").", true);
        }
        return new DeviceFileImport((String) pair.getFirst(), ((Number) pair.getSecond()).longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object copy$default(DeviceWorkspaceImports deviceWorkspaceImports, String str, String str2, Function0 function0, Function0 function1, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = new Function0() { // from class: com.wangzan101.mika.task.DeviceWorkspaceImports.copy.2
                @Override // kotlin.jvm.functions.Function0
                public final Void invoke() {
                    return null;
                }
            };
        }
        return deviceWorkspaceImports.copy(str, str2, function0, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long copy$lambda$2(File file) {
        AndroidSandbox.Companion companion = AndroidSandbox.INSTANCE;
        Path path = file.toPath();
        Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
        return companion.treeBytes$app_release(path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copy$lambda$4(SourceMetadata sourceMetadata, DeviceWorkspaceImports deviceWorkspaceImports, String str, String str2, WorkspaceKey workspaceKey, Function0 function0, Pair pair) throws SandboxError {
        SourceMetadata sourceMetadata2 = sourceMetadata;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str3 = (String) pair.component1();
        long jLongValue = ((Number) pair.component2()).longValue();
        if (sourceMetadata2 == null || !Intrinsics.areEqual(sourceMetadata2, function0.invoke()) || sourceMetadata.getSize() != jLongValue) {
            sourceMetadata2 = null;
        }
        try {
            DeviceImportStore deviceImportStore = deviceWorkspaceImports.imports;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            deviceImportStore.add$app_release(new DeviceImportRecord(string, deviceWorkspaceImports.conversationIdFor.invoke(str), str2, str3, jLongValue, System.currentTimeMillis(), sourceMetadata2 != null ? Long.valueOf(sourceMetadata2.getSeconds()) : null, sourceMetadata2 != null ? Long.valueOf(sourceMetadata2.getNanos()) : null, workspaceKey.getWire()));
            return Unit.INSTANCE;
        } catch (Exception unused) {
            throw new SandboxError("record_error", "Could not save the device import record.", true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copy$lambda$5(Exception error) throws SandboxError {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof SecurityException) {
            throw new SandboxError("device_access_denied", "Access to the device file was denied.", true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeviceWorkspaceImports.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/task/DeviceWorkspaceImports$SourceMetadata;", "", "size", "", "seconds", "nanos", "<init>", "(JJJ)V", "getSize", "()J", "getSeconds", "getNanos", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class SourceMetadata {
        private final long nanos;
        private final long seconds;
        private final long size;

        public static /* synthetic */ SourceMetadata copy$default(SourceMetadata sourceMetadata, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = sourceMetadata.size;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = sourceMetadata.seconds;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = sourceMetadata.nanos;
            }
            return sourceMetadata.copy(j4, j5, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSeconds() {
            return this.seconds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getNanos() {
            return this.nanos;
        }

        public final SourceMetadata copy(long size, long seconds, long nanos) {
            return new SourceMetadata(size, seconds, nanos);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SourceMetadata)) {
                return false;
            }
            SourceMetadata sourceMetadata = (SourceMetadata) other;
            return this.size == sourceMetadata.size && this.seconds == sourceMetadata.seconds && this.nanos == sourceMetadata.nanos;
        }

        public int hashCode() {
            return (((Long.hashCode(this.size) * 31) + Long.hashCode(this.seconds)) * 31) + Long.hashCode(this.nanos);
        }

        public String toString() {
            return "SourceMetadata(size=" + this.size + ", seconds=" + this.seconds + ", nanos=" + this.nanos + ")";
        }

        public SourceMetadata(long j, long j2, long j3) {
            this.size = j;
            this.seconds = j2;
            this.nanos = j3;
        }

        public final long getNanos() {
            return this.nanos;
        }

        public final long getSeconds() {
            return this.seconds;
        }

        public final long getSize() {
            return this.size;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SourceMetadata metadata(ParcelFileDescriptor fd) {
        try {
            StructStat structStatFstat = Os.fstat(fd.getFileDescriptor());
            if (OsConstants.S_ISREG(structStatFstat.st_mode) && structStatFstat.st_size >= 0) {
                return new SourceMetadata(structStatFstat.st_size, structStatFstat.st_mtim.tv_sec, structStatFstat.st_mtim.tv_nsec);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    private final boolean readableCopy(WorkspaceKey key, DeviceImportRecord record) {
        boolean z;
        if (!StringsKt.startsWith$default(record.getWorkspacePath(), "/workspace/inbox/", false, 2, (Object) null)) {
            return false;
        }
        String strRemovePrefix = StringsKt.removePrefix(record.getWorkspacePath(), (CharSequence) "/workspace/inbox/");
        String str = strRemovePrefix;
        if (str.length() == 0 || StringsKt.contains$default((CharSequence) str, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null) || Intrinsics.areEqual(strRemovePrefix, ".") || Intrinsics.areEqual(strRemovePrefix, "..")) {
            return false;
        }
        try {
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.dirs.getGate(), this.dirs.workspace(key), "inbox/" + strRemovePrefix, null, 4, null);
            try {
                GatedFile gatedFile = gatedFileOpenRead$default;
                if (gatedFile.currentSize() == record.getSize()) {
                    z = true;
                    if (record.getSize() != 0 && gatedFile.read(0L, 1).length != 1) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: DeviceWorkspaceImports.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/task/DeviceWorkspaceImports$Companion;", "", "<init>", "()V", "importLock", "Lkotlinx/coroutines/sync/Mutex;", "getImportLock", "()Lkotlinx/coroutines/sync/Mutex;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Mutex getImportLock() {
            return DeviceWorkspaceImports.importLock;
        }
    }
}
