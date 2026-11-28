package com.wangzan101.mika.task;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.AttachmentLimits;
import com.wangzan101.mika.cap.sandbox.Attachments;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.remote.PendingUploads;
import com.wangzan101.mika.core.remote.RemoteTask;
import com.wangzan101.mika.core.remote.RemoteTaskError;
import com.wangzan101.mika.core.remote.RemoteTaskFiles;
import com.wangzan101.mika.core.remote.TaskFile;
import com.wangzan101.mika.core.remote.Upload;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PhoneTaskFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ:\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00072\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0005H\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/task/PhoneTaskFiles;", "Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "context", "Landroid/content/Context;", "exported", "Lkotlin/Function1;", "", "", "Lcom/wangzan101/mika/chat/SharedFile;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "uploads", "Lcom/wangzan101/mika/core/remote/PendingUploads;", "getUploads", "()Lcom/wangzan101/mika/core/remote/PendingUploads;", "uploads$delegate", "Lkotlin/Lazy;", RootControl.KEY_START, "Lcom/wangzan101/mika/core/remote/RemoteTask;", TaskService.EXTRA_CONVERSATION, TaskService.EXTRA_GOAL, "files", "Lcom/wangzan101/mika/core/remote/Upload;", "launch", "read", "", "taskId", "file", "Lcom/wangzan101/mika/core/remote/TaskFile;", "offset", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneTaskFiles implements RemoteTaskFiles {
    public static final int $stable = 8;
    private final Context context;
    private final Function1<String, List<SharedFile>> exported;

    /* JADX INFO: renamed from: uploads$delegate, reason: from kotlin metadata */
    private final Lazy uploads;

    /* JADX WARN: Multi-variable type inference failed */
    public PhoneTaskFiles(Context context, Function1<? super String, ? extends List<SharedFile>> exported) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exported, "exported");
        this.context = context;
        this.exported = exported;
        this.uploads = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.PhoneTaskFiles$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneTaskFiles.uploads_delegate$lambda$0(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public RemoteTaskFiles scope(String str) {
        return RemoteTaskFiles.DefaultImpls.scope(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PendingUploads uploads_delegate$lambda$0(PhoneTaskFiles phoneTaskFiles) {
        return new PendingUploads(new File(phoneTaskFiles.context.getCacheDir(), "remote-uploads"), 524288000L, null, 4, null);
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public PendingUploads getUploads() {
        return (PendingUploads) this.uploads.getValue();
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public RemoteTask start(String conversation, String goal, List<Upload> files, Function1<? super String, RemoteTask> launch) throws IOException {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(launch, "launch");
        SandboxDirs sandboxDirs = new SandboxDirs(this.context);
        AndroidSandbox androidSandbox = new AndroidSandbox(this.context, SandboxState.INSTANCE.get(this.context), null, 4, null);
        WorkspaceKey workspaceKeyResolveFor = WorkspaceResolver.INSTANCE.resolveFor(this.context, conversation);
        Iterator<T> it = files.iterator();
        long size = 0;
        while (it.hasNext()) {
            size += ((Upload) it.next()).getSize();
        }
        if (androidSandbox.freeBytes() - size < 524288000 || androidSandbox.workspaceBytes(workspaceKeyResolveFor) + size > 4294967296L) {
            throw new IOException("Not enough space for attachments");
        }
        return (RemoteTask) BuildersKt.runBlocking(Dispatchers.getIO(), new AnonymousClass1(files, sandboxDirs, workspaceKeyResolveFor, androidSandbox, launch, goal, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.PhoneTaskFiles$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneTaskFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.PhoneTaskFiles$start$1", f = "PhoneTaskFiles.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RemoteTask>, Object> {
        final /* synthetic */ SandboxDirs $dirs;
        final /* synthetic */ List<Upload> $files;
        final /* synthetic */ String $goal;
        final /* synthetic */ WorkspaceKey $key;
        final /* synthetic */ Function1<String, RemoteTask> $launch;
        final /* synthetic */ AndroidSandbox $sandbox;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<Upload> list, SandboxDirs sandboxDirs, WorkspaceKey workspaceKey, AndroidSandbox androidSandbox, Function1<? super String, RemoteTask> function1, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$files = list;
            this.$dirs = sandboxDirs;
            this.$key = workspaceKey;
            this.$sandbox = androidSandbox;
            this.$launch = function1;
            this.$goal = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$files, this.$dirs, this.$key, this.$sandbox, this.$launch, this.$goal, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RemoteTask> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Attachments attachments = Attachments.INSTANCE;
                    List<Upload> list = this.$files;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (Upload upload : list) {
                        arrayList.add(TuplesKt.to(upload.getName(), upload.getPath()));
                    }
                    ArrayList arrayList2 = arrayList;
                    File fileWorkspace = this.$dirs.workspace(this.$key);
                    WorkspaceFileGate gate = this.$dirs.getGate();
                    SandboxTree tree = this.$dirs.getTree();
                    final AndroidSandbox androidSandbox = this.$sandbox;
                    final WorkspaceKey workspaceKey = this.$key;
                    Function0 function0 = new Function0() { // from class: com.wangzan101.mika.task.PhoneTaskFiles$start$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(PhoneTaskFiles.AnonymousClass1.invokeSuspend$lambda$1(androidSandbox, workspaceKey));
                        }
                    };
                    final Function1<String, RemoteTask> function1 = this.$launch;
                    final String str = this.$goal;
                    this.label = 1;
                    obj = attachments.withTaskFiles(arrayList2, fileWorkspace, gate, tree, function0, (32 & 32) != 0 ? AttachmentLimits.INSTANCE.getDEFAULT() : null, new Function1() { // from class: com.wangzan101.mika.task.PhoneTaskFiles$start$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return PhoneTaskFiles.AnonymousClass1.invokeSuspend$lambda$2(function1, str, (List) obj2);
                        }
                    }, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (RemoteTask) obj;
            } catch (SandboxError e) {
                throw new IOException("Cannot import into this workspace", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(AndroidSandbox androidSandbox, WorkspaceKey workspaceKey) {
            return androidSandbox.freeBytes() >= 524288000 && androidSandbox.workspaceBytes(workspaceKey) <= 4294967296L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RemoteTask invokeSuspend$lambda$2(Function1 function1, String str, List list) {
            return (RemoteTask) function1.invoke(AttachmentLines.INSTANCE.composeBytes(str, list));
        }
    }

    @Override // com.wangzan101.mika.core.remote.RemoteTaskFiles
    public byte[] read(String taskId, TaskFile file, long offset) throws IOException, RemoteTaskError.General {
        Object next;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(file, "file");
        Iterator<T> it = this.exported.invoke(taskId).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(PhoneTaskFilesKt.remoteFile((SharedFile) next).getId(), file.getId()));
        SharedFile sharedFile = (SharedFile) next;
        if (sharedFile == null) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.NOT_FOUND, "No such result file");
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.context.getContentResolver().openFileDescriptor(Uri.parse(sharedFile.getUri()), "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IOException("Export is unavailable");
            }
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorOpenFileDescriptor);
            try {
                ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream2 = autoCloseInputStream;
                if (autoCloseInputStream2.getChannel().size() != file.getSize()) {
                    throw new IOException("Export size changed");
                }
                autoCloseInputStream2.getChannel().position(offset);
                byte[] bArr = new byte[(int) Math.min(file.getSize() - offset, 131072L)];
                new DataInputStream(autoCloseInputStream2).readFully(bArr);
                CloseableKt.closeFinally(autoCloseInputStream, null);
                return bArr;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(autoCloseInputStream, th);
                    throw th2;
                }
            }
        } catch (SecurityException e) {
            throw new IOException("Export is no longer readable", e);
        }
    }
}
