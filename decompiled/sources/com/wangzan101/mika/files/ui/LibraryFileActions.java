package com.wangzan101.mika.files.ui;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.chat.AttachFilesProvider;
import com.wangzan101.mika.chat.SharedDraftCopy;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.chat.ui.AttachFiles;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.chat.ui.PendingAttachment;
import com.wangzan101.mika.core.cap.sandbox.ShareRules;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.viewer.FileViewer;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonCancellable;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001:B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ^\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u001428\b\u0002\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\b0\u0016H\u0086@¢\u0006\u0002\u0010\u001cJ.\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0082@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0014H\u0002J.\u0010%\u001a\u00020&2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010+Jn\u0010,\u001a\u00020-2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u001428\b\u0002\u0010\u0015\u001a2\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\b0\u0016H\u0086@¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020*2\u0006\u0010\f\u001a\u00020\rH\u0002J8\u00100\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0018\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b0\u0016H\u0082@¢\u0006\u0002\u00102J\u0015\u00103\u001a\u00020*2\u0006\u00104\u001a\u00020*H\u0000¢\u0006\u0002\b5J(\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u00108\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u00109R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryFileActions;", "", "<init>", "()V", "startupLock", "orphanCleanupDone", "", "cleanupOrphanedDraftCopies", "", "context", "Landroid/content/Context;", "isAvailable", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "(Landroid/content/Context;Lcom/wangzan101/mika/files/ui/LibraryFileHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preview", "share", "shareAll", "Lcom/wangzan101/mika/files/ui/LibraryShareOutcome;", "sources", "", "onProgress", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "done", "total", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareShare", "Landroid/net/Uri;", "staged", "", "Ljava/io/File;", "(Landroid/content/Context;Lcom/wangzan101/mika/files/ui/LibraryFileHandle;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startShare", "uris", "addToDraft", "Lcom/wangzan101/mika/files/ui/LibraryAttachmentResult;", "viewModel", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "targetConversationId", "", "(Landroid/content/Context;Lcom/wangzan101/mika/chat/ui/ChatViewModel;Ljava/lang/String;Lcom/wangzan101/mika/files/ui/LibraryFileHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAllToDraft", "Lcom/wangzan101/mika/files/ui/LibraryBatchOutcome;", "(Landroid/content/Context;Lcom/wangzan101/mika/chat/ui/ChatViewModel;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nameOf", "show", AbstractCircuitBreaker.PROPERTY_NAME, "(Landroid/content/Context;Lcom/wangzan101/mika/files/ui/LibraryFileHandle;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyName", "raw", "copyName$app_release", "stage", "Lcom/wangzan101/mika/files/ui/LibraryFileActions$Copy;", "forDraft", "(Landroid/content/Context;Lcom/wangzan101/mika/files/ui/LibraryFileHandle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Copy", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryFileActions {
    private static boolean orphanCleanupDone;
    public static final LibraryFileActions INSTANCE = new LibraryFileActions();
    private static final Object startupLock = new Object();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$prepareShare$1, reason: invalid class name */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions", f = "LibraryFileActions.kt", i = {0, 1}, l = {164, 166}, m = "prepareShare", n = {TaskService.EXTRA_SOURCE, "staged"}, s = {"L$0", "L$0"})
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
            return LibraryFileActions.this.prepareShare(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions", f = "LibraryFileActions.kt", i = {0, 0}, l = {272, 274, 285}, m = "show", n = {TaskService.EXTRA_SOURCE, AbstractCircuitBreaker.PROPERTY_NAME}, s = {"L$0", "L$1"})
    static final class C15301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15301(Continuation<? super C15301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LibraryFileActions.this.show(null, null, null, this);
        }
    }

    private LibraryFileActions() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanupOrphanedDraftCopies(Context context) {
        synchronized (startupLock) {
            if (!orphanCleanupDone) {
                File[] fileArrListFiles = new File(context.getFilesDir(), "library-attachments").listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        Intrinsics.checkNotNull(file);
                        FilesKt.deleteRecursively(file);
                    }
                }
                orphanCleanupDone = true;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$isAvailable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$isAvailable$2", f = "LibraryFileActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ LibraryFileHandle $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15282(LibraryFileHandle libraryFileHandle, Context context, Continuation<? super C15282> continuation) {
            super(2, continuation);
            this.$source = libraryFileHandle;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15282(this.$source, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                LibraryFileHandle libraryFileHandle = this.$source;
                if (libraryFileHandle instanceof LibraryFileHandle.Workspace) {
                    if (StringsKt.isBlank(((LibraryFileHandle.Workspace) libraryFileHandle).getConversationId())) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    String strRelative = AttachFiles.INSTANCE.relative(((LibraryFileHandle.Workspace) this.$source).getPath());
                    if (strRelative == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    SandboxDirs sandboxDirs = new SandboxDirs(this.$context);
                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(sandboxDirs.getGate(), sandboxDirs.workspace(WorkspaceResolver.INSTANCE.resolveFor(this.$context, ((LibraryFileHandle.Workspace) this.$source).getConversationId())), strRelative, null, 4, null);
                    try {
                        gatedFileOpenRead$default.input().read();
                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                            throw th2;
                        }
                    }
                } else {
                    if (!(libraryFileHandle instanceof LibraryFileHandle.Exported)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Uri uri = Uri.parse(((LibraryFileHandle.Exported) libraryFileHandle).getFile().getUri());
                    if (!Intrinsics.areEqual(uri.getScheme(), "content") || !Intrinsics.areEqual(uri.getAuthority(), "media")) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    InputStream inputStreamOpenInputStream = this.$context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    InputStream inputStream = inputStreamOpenInputStream;
                    try {
                        inputStream.read();
                        CloseableKt.closeFinally(inputStream, null);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStream, th3);
                            throw th4;
                        }
                    }
                }
                z = true;
            } catch (Exception unused) {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
    }

    public final Object isAvailable(Context context, LibraryFileHandle libraryFileHandle, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15282(libraryFileHandle, context, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit preview$lambda$2(Context context, Uri uri, String name) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        FileViewer.INSTANCE.open(context, uri, name);
        return Unit.INSTANCE;
    }

    public final Object preview(final Context context, LibraryFileHandle libraryFileHandle, Continuation<? super Boolean> continuation) {
        return show(context, libraryFileHandle, new Function2() { // from class: com.wangzan101.mika.files.ui.LibraryFileActions$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LibraryFileActions.preview$lambda$2(context, (Uri) obj, (String) obj2);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit share$lambda$3(Context context, Uri uri, String name) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(name, "name");
        FileViewer.INSTANCE.share(context, uri, name);
        return Unit.INSTANCE;
    }

    public final Object share(final Context context, LibraryFileHandle libraryFileHandle, Continuation<? super Boolean> continuation) {
        return show(context, libraryFileHandle, new Function2() { // from class: com.wangzan101.mika.files.ui.LibraryFileActions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LibraryFileActions.share$lambda$3(context, (Uri) obj, (String) obj2);
            }
        }, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object shareAll$default(LibraryFileActions libraryFileActions, Context context, List list, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = new Function2() { // from class: com.wangzan101.mika.files.ui.LibraryFileActions$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LibraryFileActions.shareAll$lambda$4(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
        }
        return libraryFileActions.shareAll(context, list, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareAll$lambda$4(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$shareAll$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/files/ui/LibraryShareOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$shareAll$3", f = "LibraryFileActions.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3}, l = {130, 133, 135, 138}, m = "invokeSuspend", n = {"$this$withContext", "uris", "failed", "$this$withContext", "uris", "failed", TaskService.EXTRA_SOURCE, "index$iv", "index", "$this$withContext", "uris", "failed", "index$iv", "$this$withContext", "uris", "failed"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$9", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2"})
    static final class C15293 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LibraryShareOutcome>, Object> {
        final /* synthetic */ CoroutineContext $caller;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function2<Integer, Integer, Unit> $onProgress;
        final /* synthetic */ Ref.BooleanRef $opened;
        final /* synthetic */ List<LibraryFileHandle> $sources;
        final /* synthetic */ List<File> $staged;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C15293(List<? extends LibraryFileHandle> list, List<File> list2, Ref.BooleanRef booleanRef, Function2<? super Integer, ? super Integer, Unit> function2, CoroutineContext coroutineContext, Context context, Continuation<? super C15293> continuation) {
            super(2, continuation);
            this.$sources = list;
            this.$staged = list2;
            this.$opened = booleanRef;
            this.$onProgress = function2;
            this.$caller = coroutineContext;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15293 c15293 = new C15293(this.$sources, this.$staged, this.$opened, this.$onProgress, this.$caller, this.$context, continuation);
            c15293.L$0 = obj;
            return c15293;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LibraryShareOutcome> continuation) {
            return ((C15293) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:143:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:34:0x0122 A[Catch: CancellationException -> 0x00bc, Exception -> 0x028d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x028d, blocks: (B:9:0x0023, B:14:0x0059, B:29:0x0114, B:31:0x011a, B:34:0x0122, B:35:0x0125, B:66:0x01de, B:17:0x0093, B:20:0x00b8, B:28:0x0102, B:25:0x00c9), top: B:142:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:39:0x014d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x014e  */
        /* JADX WARN: Code duplicated, block: B:43:0x015e A[Catch: Exception -> 0x01b8, CancellationException -> 0x01bb, TryCatch #3 {CancellationException -> 0x01bb, blocks: (B:31:0x011a, B:35:0x0125, B:37:0x0145, B:41:0x015a, B:43:0x015e, B:45:0x0171, B:47:0x017e, B:48:0x0181, B:50:0x0196, B:51:0x0198, B:44:0x016b, B:62:0x01c6), top: B:143:0x011a }] */
        /* JADX WARN: Code duplicated, block: B:44:0x016b A[Catch: Exception -> 0x01b8, CancellationException -> 0x01bb, TryCatch #3 {CancellationException -> 0x01bb, blocks: (B:31:0x011a, B:35:0x0125, B:37:0x0145, B:41:0x015a, B:43:0x015e, B:45:0x0171, B:47:0x017e, B:48:0x0181, B:50:0x0196, B:51:0x0198, B:44:0x016b, B:62:0x01c6), top: B:143:0x011a }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01a3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:54:0x01a4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01a4 -> B:55:0x01ad). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 828
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.files.ui.LibraryFileActions.C15293.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$shareAll$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: LibraryFileActions.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$shareAll$3$1", f = "LibraryFileActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<Integer, Integer, Unit> $onProgress;
            final /* synthetic */ List<LibraryFileHandle> $sources;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function2<? super Integer, ? super Integer, Unit> function2, List<? extends LibraryFileHandle> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onProgress = function2;
                this.$sources = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onProgress, this.$sources, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onProgress.invoke(Boxing.boxInt(0), Boxing.boxInt(this.$sources.size()));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepareShare(Context context, LibraryFileHandle libraryFileHandle, List<File> list, Continuation<? super Uri> continuation) {
        AnonymousClass1 anonymousClass1;
        Copy copy;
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
        Object objStage = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                libraryFileHandle = (LibraryFileHandle) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objStage);
                if (((Boolean) objStage).booleanValue()) {
                    return Uri.parse(((LibraryFileHandle.Exported) libraryFileHandle).getFile().getUri());
                }
                return null;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objStage);
            copy = (Copy) objStage;
            if (copy == null) {
                return null;
            }
            list.add(copy.getFile());
            return Uri.parse(copy.getAttachment().getUri());
        }
        ResultKt.throwOnFailure(objStage);
        if (libraryFileHandle instanceof LibraryFileHandle.Exported) {
            anonymousClass1.L$0 = libraryFileHandle;
            anonymousClass1.label = 1;
            objStage = isAvailable(context, libraryFileHandle, anonymousClass1);
            if (objStage == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objStage).booleanValue()) {
                return Uri.parse(((LibraryFileHandle.Exported) libraryFileHandle).getFile().getUri());
            }
            return null;
        }
        if (!(libraryFileHandle instanceof LibraryFileHandle.Workspace)) {
            throw new NoWhenBranchMatchedException();
        }
        anonymousClass1.L$0 = list;
        anonymousClass1.label = 2;
        objStage = stage(context, libraryFileHandle, false, anonymousClass1);
        if (objStage == coroutine_suspended) {
            return coroutine_suspended;
        }
        copy = (Copy) objStage;
        if (copy == null) {
            return null;
        }
        list.add(copy.getFile());
        return Uri.parse(copy.getAttachment().getUri());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean startShare(Context context, List<? extends Uri> uris) {
        Intent intentPutParcelableArrayListExtra;
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        try {
            if (uris.size() == 1) {
                intentPutParcelableArrayListExtra = new Intent("android.intent.action.SEND").putExtra("android.intent.extra.STREAM", (Parcelable) CollectionsKt.first((List) uris));
            } else {
                intentPutParcelableArrayListExtra = new Intent("android.intent.action.SEND_MULTIPLE").putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(uris));
            }
            List<? extends Uri> list = uris;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Uri uri : list) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(context.getContentResolver().getType(uri));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                    objM9749constructorimpl2 = null;
                }
                arrayList.add((String) objM9749constructorimpl2);
            }
            Intent intentAddFlags = intentPutParcelableArrayListExtra.setType(LibraryFileActionsKt.shareMime(arrayList)).addFlags(1);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
            try {
                Result.Companion companion3 = Result.INSTANCE;
                LibraryFileActions libraryFileActions = this;
                objM9749constructorimpl = Result.m9749constructorimpl(ClipData.newUri(context.getContentResolver(), "", (Uri) CollectionsKt.first((List) uris)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                objM9749constructorimpl = ClipData.newRawUri("", (Uri) CollectionsKt.first((List) uris));
            }
            ClipData clipData = (ClipData) objM9749constructorimpl;
            Iterator it = CollectionsKt.drop(uris, 1).iterator();
            while (it.hasNext()) {
                clipData.addItem(new ClipData.Item((Uri) it.next()));
            }
            intentAddFlags.setClipData(clipData);
            context.startActivity(Intent.createChooser(intentAddFlags, context.getString(R.string.file_library_share)).addFlags(268435456));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$addToDraft$2, reason: invalid class name */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/files/ui/LibraryAttachmentResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$addToDraft$2", f = "LibraryFileActions.kt", i = {1, 1}, l = {199, 202}, m = "invokeSuspend", n = {"copy", HelperHandoff.KEY_ACCEPTED}, s = {"L$0", "I$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LibraryAttachmentResult>, Object> {
        final /* synthetic */ CoroutineContext $caller;
        final /* synthetic */ Context $context;
        final /* synthetic */ LibraryFileHandle $source;
        final /* synthetic */ String $targetConversationId;
        final /* synthetic */ ChatViewModel $viewModel;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, LibraryFileHandle libraryFileHandle, CoroutineContext coroutineContext, ChatViewModel chatViewModel, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$source = libraryFileHandle;
            this.$caller = coroutineContext;
            this.$viewModel = chatViewModel;
            this.$targetConversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$source, this.$caller, this.$viewModel, this.$targetConversationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LibraryAttachmentResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i;
            Throwable th;
            Copy copy;
            File parentFile;
            LibraryAttachmentResult libraryAttachmentResult;
            File parentFile2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = LibraryFileActions.INSTANCE.stage(this.$context, this.$source, true, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.I$0;
                    copy = (Copy) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        libraryAttachmentResult = (LibraryAttachmentResult) obj;
                        if (libraryAttachmentResult != LibraryAttachmentResult.Added && (parentFile2 = copy.getFile().getParentFile()) != null) {
                            Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile2));
                        }
                        return libraryAttachmentResult;
                    } catch (Throwable th2) {
                        th = th2;
                        if (i == 0 && (parentFile = copy.getFile().getParentFile()) != null) {
                            Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile));
                        }
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
            }
            Copy copy2 = (Copy) obj;
            if (copy2 == null) {
                return LibraryAttachmentResult.Failed;
            }
            try {
                this.L$0 = copy2;
                this.I$0 = 0;
                this.label = 2;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new LibraryFileActions$addToDraft$2$result$1(this.$caller, this.$viewModel, this.$targetConversationId, copy2, this.$source, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithContext;
                copy = copy2;
                libraryAttachmentResult = (LibraryAttachmentResult) obj;
                if (libraryAttachmentResult != LibraryAttachmentResult.Added) {
                    Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile2));
                }
                return libraryAttachmentResult;
            } catch (Throwable th3) {
                i = 0;
                th = th3;
                copy = copy2;
                if (i == 0) {
                    Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile));
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object addAllToDraft$default(LibraryFileActions libraryFileActions, Context context, ChatViewModel chatViewModel, String str, List list, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            function2 = new Function2() { // from class: com.wangzan101.mika.files.ui.LibraryFileActions$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LibraryFileActions.addAllToDraft$lambda$10(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                }
            };
        }
        return libraryFileActions.addAllToDraft(context, chatViewModel, str, list, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addAllToDraft$lambda$10(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$addAllToDraft$3, reason: invalid class name */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/files/ui/LibraryBatchOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$addAllToDraft$3", f = "LibraryFileActions.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {227, 236, 239, 242, 244}, m = "invokeSuspend", n = {"$this$withContext", "$this$withContext", "plan", "staged", "failed", "committed", "$this$withContext", "plan", "staged", "failed", "committed", TaskService.EXTRA_SOURCE, "index$iv", "index", "$this$withContext", "plan", "staged", "failed", "committed", "index$iv", "$this$withContext", "plan", "staged", "failed", "committed"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$9", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LibraryBatchOutcome>, Object> {
        final /* synthetic */ CoroutineContext $caller;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function2<Integer, Integer, Unit> $onProgress;
        final /* synthetic */ List<LibraryFileHandle> $sources;
        final /* synthetic */ String $targetConversationId;
        final /* synthetic */ ChatViewModel $viewModel;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(CoroutineContext coroutineContext, ChatViewModel chatViewModel, String str, List<? extends LibraryFileHandle> list, Function2<? super Integer, ? super Integer, Unit> function2, Context context, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$caller = coroutineContext;
            this.$viewModel = chatViewModel;
            this.$targetConversationId = str;
            this.$sources = list;
            this.$onProgress = function2;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$caller, this.$viewModel, this.$targetConversationId, this.$sources, this.$onProgress, this.$context, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LibraryBatchOutcome> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x01a5 A[Catch: Exception -> 0x00f0, CancellationException -> 0x00f6, TryCatch #16 {CancellationException -> 0x00f6, Exception -> 0x00f0, blocks: (B:50:0x019f, B:52:0x01a5, B:54:0x01ad, B:55:0x01b0, B:73:0x0269, B:30:0x00eb, B:49:0x018e), top: B:112:0x00eb }] */
        /* JADX WARN: Code duplicated, block: B:54:0x01ad A[Catch: Exception -> 0x00f0, CancellationException -> 0x00f6, TryCatch #16 {CancellationException -> 0x00f6, Exception -> 0x00f0, blocks: (B:50:0x019f, B:52:0x01a5, B:54:0x01ad, B:55:0x01b0, B:73:0x0269, B:30:0x00eb, B:49:0x018e), top: B:112:0x00eb }] */
        /* JADX WARN: Code duplicated, block: B:57:0x01d9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x01da  */
        /* JADX WARN: Code duplicated, block: B:61:0x01eb A[Catch: Exception -> 0x0260, CancellationException -> 0x0264, TryCatch #11 {CancellationException -> 0x0264, Exception -> 0x0260, blocks: (B:59:0x01e7, B:61:0x01eb, B:63:0x0218, B:62:0x01fe), top: B:122:0x01e7 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x01fe A[Catch: Exception -> 0x0260, CancellationException -> 0x0264, TryCatch #11 {CancellationException -> 0x0264, Exception -> 0x0260, blocks: (B:59:0x01e7, B:61:0x01eb, B:63:0x0218, B:62:0x01fe), top: B:122:0x01e7 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0250 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:67:0x0251  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0251 -> B:68:0x025b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 856
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.files.ui.LibraryFileActions.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$addAllToDraft$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: LibraryFileActions.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$addAllToDraft$3$1", f = "LibraryFileActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<Integer, Integer, Unit> $onProgress;
            final /* synthetic */ LibraryAddPlan $plan;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function2<? super Integer, ? super Integer, Unit> function2, LibraryAddPlan libraryAddPlan, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onProgress = function2;
                this.$plan = libraryAddPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onProgress, this.$plan, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onProgress.invoke(Boxing.boxInt(0), Boxing.boxInt(this.$plan.getAccepted().size()));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(Copy copy) {
            File parentFile = copy.getFile().getParentFile();
            if (parentFile != null) {
                FilesKt.deleteRecursively(parentFile);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String nameOf(LibraryFileHandle source) {
        if (source instanceof LibraryFileHandle.Workspace) {
            return StringsKt.substringAfterLast$default(((LibraryFileHandle.Workspace) source).getPath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        }
        if (source instanceof LibraryFileHandle.Exported) {
            return ((LibraryFileHandle.Exported) source).getFile().getName();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: CancellationException -> 0x003e, Exception -> 0x008f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x003e, Exception -> 0x008f, blocks: (B:16:0x003a, B:30:0x006f), top: B:42:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object show(Context context, LibraryFileHandle libraryFileHandle, Function2<? super Uri, ? super String, Unit> function2, Continuation<? super Boolean> continuation) {
        C15301 c15301;
        MainCoroutineDispatcher immediate;
        C15312 c15312;
        if (continuation instanceof C15301) {
            c15301 = (C15301) continuation;
            if ((c15301.label & Integer.MIN_VALUE) != 0) {
                c15301.label -= Integer.MIN_VALUE;
            } else {
                c15301 = new C15301(continuation);
            }
        } else {
            c15301 = new C15301(continuation);
        }
        Object objWithContext = c15301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15301.label;
        boolean z = false;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                if (libraryFileHandle instanceof LibraryFileHandle.Exported) {
                    c15301.L$0 = libraryFileHandle;
                    c15301.L$1 = function2;
                    c15301.label = 1;
                    objWithContext = isAvailable(context, libraryFileHandle, c15301);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) objWithContext).booleanValue()) {
                        return Boxing.boxBoolean(false);
                    }
                    immediate = Dispatchers.getMain().getImmediate();
                    c15312 = new C15312(function2, libraryFileHandle, null);
                    c15301.L$0 = null;
                    c15301.L$1 = null;
                    c15301.label = 2;
                    if (BuildersKt.withContext(immediate, c15312, c15301) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    CoroutineContext context2 = c15301.getContext();
                    NonCancellable nonCancellable = NonCancellable.INSTANCE;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(context, libraryFileHandle, context2, function2, null);
                    c15301.label = 3;
                    objWithContext = BuildersKt.withContext(nonCancellable, anonymousClass4, c15301);
                    return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
                }
            } else if (i == 1) {
                function2 = (Function2) c15301.L$1;
                libraryFileHandle = (LibraryFileHandle) c15301.L$0;
                ResultKt.throwOnFailure(objWithContext);
                if (!((Boolean) objWithContext).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                immediate = Dispatchers.getMain().getImmediate();
                c15312 = new C15312(function2, libraryFileHandle, null);
                c15301.L$0 = null;
                c15301.L$1 = null;
                c15301.label = 2;
                if (BuildersKt.withContext(immediate, c15312, c15301) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(objWithContext);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            z = true;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$show$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$show$2", f = "LibraryFileActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Uri, String, Unit> $open;
        final /* synthetic */ LibraryFileHandle $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C15312(Function2<? super Uri, ? super String, Unit> function2, LibraryFileHandle libraryFileHandle, Continuation<? super C15312> continuation) {
            super(2, continuation);
            this.$open = function2;
            this.$source = libraryFileHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15312(this.$open, this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15312) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function2<Uri, String, Unit> function2 = this.$open;
            Uri uri = Uri.parse(((LibraryFileHandle.Exported) this.$source).getFile().getUri());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            function2.invoke(uri, ((LibraryFileHandle.Exported) this.$source).getFile().getName());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$show$4, reason: invalid class name */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$show$4", f = "LibraryFileActions.kt", i = {1, 1}, l = {286, 289}, m = "invokeSuspend", n = {"copy", "opened"}, s = {"L$0", "I$0"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CoroutineContext $caller;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function2<Uri, String, Unit> $open;
        final /* synthetic */ LibraryFileHandle $source;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Context context, LibraryFileHandle libraryFileHandle, CoroutineContext coroutineContext, Function2<? super Uri, ? super String, Unit> function2, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$source = libraryFileHandle;
            this.$caller = coroutineContext;
            this.$open = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$context, this.$source, this.$caller, this.$open, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x009a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            Copy copy;
            int i;
            CancellationException e;
            File parentFile;
            File parentFile2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            boolean z = true;
            int i3 = 0;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = LibraryFileActions.INSTANCE.stage(this.$context, this.$source, false, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.I$0;
                    copy = (Copy) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (CancellationException e2) {
                        e = e2;
                        i3 = i;
                        try {
                            throw e;
                        } catch (Throwable th2) {
                            th = th2;
                            if (i3 == 0 && (parentFile2 = copy.getFile().getParentFile()) != null) {
                                Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile2));
                            }
                            throw th;
                        }
                    } catch (Exception unused) {
                        if (i == 0) {
                            Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile));
                        }
                        z = false;
                    } catch (Throwable th3) {
                        th = th3;
                        i3 = i;
                        if (i3 == 0) {
                            Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile2));
                        }
                        throw th;
                    }
                    return Boxing.boxBoolean(z);
                }
                ResultKt.throwOnFailure(obj);
            }
            Copy copy2 = (Copy) obj;
            if (copy2 == null) {
                return Boxing.boxBoolean(false);
            }
            try {
                this.L$0 = copy2;
                this.I$0 = 0;
                this.label = 2;
                if (BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new AnonymousClass1(this.$caller, this.$open, copy2, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancellationException e3) {
                e = e3;
                copy = copy2;
                throw e;
            } catch (Exception unused2) {
                copy = copy2;
                i = 0;
                if (i == 0 && (parentFile = copy.getFile().getParentFile()) != null) {
                    Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile));
                }
                z = false;
            } catch (Throwable th4) {
                th = th4;
                copy = copy2;
                if (i3 == 0) {
                    Boxing.boxBoolean(FilesKt.deleteRecursively(parentFile2));
                }
                throw th;
            }
            return Boxing.boxBoolean(z);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$show$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: LibraryFileActions.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$show$4$1", f = "LibraryFileActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineContext $caller;
            final /* synthetic */ Copy $copy;
            final /* synthetic */ Function2<Uri, String, Unit> $open;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(CoroutineContext coroutineContext, Function2<? super Uri, ? super String, Unit> function2, Copy copy, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$caller = coroutineContext;
                this.$open = function2;
                this.$copy = copy;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$caller, this.$open, this.$copy, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                JobKt.ensureActive(this.$caller);
                Function2<Uri, String, Unit> function2 = this.$open;
                Uri uri = Uri.parse(this.$copy.getAttachment().getUri());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                function2.invoke(uri, this.$copy.getAttachment().getName());
                return Unit.INSTANCE;
            }
        }
    }

    public final String copyName$app_release(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strFitName$default = ShareRules.fitName$default(ShareRules.INSTANCE, new Regex("[\\\\/\\u0000-\\u001f]").replace(raw, "_"), 0, 0, 6, null);
        if (StringsKt.isBlank(strFitName$default) || Intrinsics.areEqual(strFitName$default, ".") || Intrinsics.areEqual(strFitName$default, "..")) {
            strFitName$default = null;
        }
        return strFitName$default == null ? "attachment" : strFitName$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryFileActions$Copy;", "", "file", "Ljava/io/File;", "attachment", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/chat/ui/PendingAttachment;)V", "getFile", "()Ljava/io/File;", "getAttachment", "()Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Copy {
        private final PendingAttachment attachment;
        private final File file;

        public static /* synthetic */ Copy copy$default(Copy copy, File file, PendingAttachment pendingAttachment, int i, Object obj) {
            if ((i & 1) != 0) {
                file = copy.file;
            }
            if ((i & 2) != 0) {
                pendingAttachment = copy.attachment;
            }
            return copy.copy(file, pendingAttachment);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PendingAttachment getAttachment() {
            return this.attachment;
        }

        public final Copy copy(File file, PendingAttachment attachment) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(attachment, "attachment");
            return new Copy(file, attachment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Copy)) {
                return false;
            }
            Copy copy = (Copy) other;
            return Intrinsics.areEqual(this.file, copy.file) && Intrinsics.areEqual(this.attachment, copy.attachment);
        }

        public int hashCode() {
            return (this.file.hashCode() * 31) + this.attachment.hashCode();
        }

        public String toString() {
            return "Copy(file=" + this.file + ", attachment=" + this.attachment + ")";
        }

        public Copy(File file, PendingAttachment attachment) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(attachment, "attachment");
            this.file = file;
            this.attachment = attachment;
        }

        public final PendingAttachment getAttachment() {
            return this.attachment;
        }

        public final File getFile() {
            return this.file;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.LibraryFileActions$stage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LibraryFileActions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/files/ui/LibraryFileActions$Copy;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$stage$2", f = "LibraryFileActions.kt", i = {0, 0, 0, 1, 1, 1}, l = {338, TarConstants.XSTAR_PREFIX_OFFSET}, m = "invokeSuspend", n = {"name", "dir", "file", "name", "dir", "file"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C15322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Copy>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $forDraft;
        final /* synthetic */ LibraryFileHandle $source;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15322(Context context, LibraryFileHandle libraryFileHandle, boolean z, Continuation<? super C15322> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$source = libraryFileHandle;
            this.$forDraft = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15322(this.$context, this.$source, this.$forDraft, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Copy> continuation) {
            return ((C15322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 23, insn: 0x01f1: MOVE (r12 I:??[OBJECT, ARRAY]) = (r23 I:??[OBJECT, ARRAY]), block:B:80:0x01f1 */
        /* JADX WARN: Type inference failed for: r12v0 */
        /* JADX WARN: Type inference failed for: r12v1, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r12v10, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r12v11 */
        /* JADX WARN: Type inference failed for: r12v2, types: [java.io.File, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v9 */
        /* JADX WARN: Type inference failed for: r19v10 */
        /* JADX WARN: Type inference failed for: r19v11 */
        /* JADX WARN: Type inference failed for: r19v12 */
        /* JADX WARN: Type inference failed for: r19v9 */
        /* JADX WARN: Type inference failed for: r23v4 */
        /* JADX WARN: Type inference failed for: r23v5 */
        /* JADX WARN: Type inference failed for: r23v6 */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v16 */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v24 */
        /* JADX WARN: Type inference failed for: r3v26, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r3v28, types: [java.io.File] */
        /* JADX WARN: Type inference failed for: r3v29 */
        /* JADX WARN: Type inference failed for: r3v30 */
        /* JADX WARN: Type inference failed for: r3v31 */
        /* JADX WARN: Type inference failed for: r3v32 */
        /* JADX WARN: Type inference failed for: r3v4 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ?? file;
            String name;
            Object obj2;
            GatedFile gatedFile;
            ?? r23;
            Throwable th;
            Closeable closeable;
            File file2;
            Object objCopy;
            String str;
            Closeable closeable2;
            ?? r3;
            InputStream inputStream;
            ?? r19;
            Throwable th2;
            Closeable closeable3;
            File file3;
            Object objCopy2;
            String str2;
            Closeable closeable4;
            ?? r4;
            Throwable th3;
            String str3;
            File file4;
            Throwable th4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ?? r5 = 1;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LibraryFileActions.INSTANCE.cleanupOrphanedDraftCopies(this.$context);
                    LibraryFileActions libraryFileActions = LibraryFileActions.INSTANCE;
                    LibraryFileHandle libraryFileHandle = this.$source;
                    if (libraryFileHandle instanceof LibraryFileHandle.Workspace) {
                        name = StringsKt.substringAfterLast$default(((LibraryFileHandle.Workspace) libraryFileHandle).getPath(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
                    } else {
                        if (!(libraryFileHandle instanceof LibraryFileHandle.Exported)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        name = ((LibraryFileHandle.Exported) libraryFileHandle).getFile().getName();
                    }
                    String strCopyName$app_release = libraryFileActions.copyName$app_release(name);
                    File file5 = this.$forDraft ? new File(this.$context.getFilesDir(), "library-attachments") : new File(this.$context.getCacheDir(), "library-viewing");
                    if (!this.$forDraft) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
                        File[] fileArrListFiles = file5.listFiles();
                        if (fileArrListFiles != null) {
                            ArrayList<File> arrayList = new ArrayList();
                            for (File file6 : fileArrListFiles) {
                                if (file6.lastModified() < jCurrentTimeMillis) {
                                    arrayList.add(file6);
                                }
                            }
                            for (File file7 : arrayList) {
                                Intrinsics.checkNotNull(file7);
                                FilesKt.deleteRecursively(file7);
                            }
                        }
                    }
                    file = new File(file5, UUID.randomUUID().toString());
                    try {
                        try {
                            if (!file.mkdirs()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            File file8 = new File((File) file, strCopyName$app_release);
                            File file9 = new File((File) file, strCopyName$app_release + ".tmp");
                            LibraryFileHandle libraryFileHandle2 = this.$source;
                            if (libraryFileHandle2 instanceof LibraryFileHandle.Workspace) {
                                try {
                                    try {
                                        if (StringsKt.isBlank(((LibraryFileHandle.Workspace) libraryFileHandle2).getConversationId())) {
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                        String strRelative = AttachFiles.INSTANCE.relative(((LibraryFileHandle.Workspace) this.$source).getPath());
                                        if (strRelative == null) {
                                            throw new IllegalArgumentException("Required value was null.".toString());
                                        }
                                        SandboxDirs sandboxDirs = new SandboxDirs(this.$context);
                                        GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(sandboxDirs.getGate(), sandboxDirs.workspace(WorkspaceResolver.INSTANCE.resolveFor(this.$context, ((LibraryFileHandle.Workspace) this.$source).getConversationId())), strRelative, null, 4, null);
                                        try {
                                            SharedDraftCopy sharedDraftCopy = SharedDraftCopy.INSTANCE;
                                            InputStream inputStreamInput = gatedFileOpenRead$default.input();
                                            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.files.ui.LibraryFileActions$stage$2$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Long.valueOf(file.getUsableSpace());
                                                }
                                            };
                                            this.L$0 = strCopyName$app_release;
                                            this.L$1 = file;
                                            this.L$2 = file8;
                                            this.L$3 = gatedFileOpenRead$default;
                                            this.label = 1;
                                            gatedFile = gatedFileOpenRead$default;
                                            file2 = file8;
                                            r23 = file;
                                            try {
                                                objCopy = sharedDraftCopy.copy(inputStreamInput, file9, file8, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function0, this);
                                                if (objCopy == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                str = strCopyName$app_release;
                                                closeable2 = gatedFile;
                                                r3 = r23;
                                                ((Number) objCopy).longValue();
                                                CloseableKt.closeFinally(closeable2, null);
                                                file = r3;
                                                str3 = str;
                                                file4 = file2;
                                                file.setLastModified(System.currentTimeMillis());
                                                Context context = this.$context;
                                                AttachFilesProvider.Companion companion = AttachFilesProvider.INSTANCE;
                                                String packageName = this.$context.getPackageName();
                                                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                                String string = FileProvider.getUriForFile(context, companion.authority(packageName), file4).toString();
                                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                return new Copy(file4, new PendingAttachment(string, str3, file4.length(), false, null, null, 56, null));
                                            } catch (Throwable th5) {
                                                th = th5;
                                                th = th;
                                                closeable = gatedFile;
                                                r5 = r23;
                                                throw th;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            gatedFile = gatedFileOpenRead$default;
                                            r23 = file;
                                        }
                                    } catch (Exception unused) {
                                        file = obj2;
                                    }
                                } catch (Exception unused2) {
                                }
                            } else {
                                try {
                                    if (!(libraryFileHandle2 instanceof LibraryFileHandle.Exported)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Uri uri = Uri.parse(((LibraryFileHandle.Exported) libraryFileHandle2).getFile().getUri());
                                    if (!Intrinsics.areEqual(uri.getScheme(), "content") || !Intrinsics.areEqual(uri.getAuthority(), "media")) {
                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                    }
                                    InputStream inputStreamOpenInputStream = this.$context.getContentResolver().openInputStream(uri);
                                    if (inputStreamOpenInputStream == null) {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                    InputStream inputStream2 = inputStreamOpenInputStream;
                                    try {
                                        InputStream inputStream3 = inputStream2;
                                        SharedDraftCopy sharedDraftCopy2 = SharedDraftCopy.INSTANCE;
                                        try {
                                            Function0 function1 = new Function0() { // from class: com.wangzan101.mika.files.ui.LibraryFileActions$stage$2$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Long.valueOf(file.getUsableSpace());
                                                }
                                            };
                                            this.L$0 = strCopyName$app_release;
                                            this.L$1 = file;
                                            this.L$2 = file8;
                                            this.L$3 = inputStream2;
                                            this.label = 2;
                                            file3 = file8;
                                            r19 = file;
                                            inputStream = inputStream2;
                                            try {
                                                objCopy2 = sharedDraftCopy2.copy(inputStream3, file9, file8, (24 & 8) != 0 ? 209715200L : 0L, (24 & 16) != 0 ? 524288000L : 0L, function1, this);
                                                if (objCopy2 == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                str2 = strCopyName$app_release;
                                                closeable4 = inputStream;
                                                r4 = r19;
                                                ((Number) objCopy2).longValue();
                                                CloseableKt.closeFinally(closeable4, null);
                                                file = r4;
                                                str3 = str2;
                                                file4 = file3;
                                                file.setLastModified(System.currentTimeMillis());
                                                Context context2 = this.$context;
                                                AttachFilesProvider.Companion companion2 = AttachFilesProvider.INSTANCE;
                                                String packageName2 = this.$context.getPackageName();
                                                Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                                                String string2 = FileProvider.getUriForFile(context2, companion2.authority(packageName2), file4).toString();
                                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                                return new Copy(file4, new PendingAttachment(string2, str3, file4.length(), false, null, null, 56, null));
                                            } catch (Throwable th7) {
                                                th = th7;
                                                th2 = th;
                                                closeable3 = inputStream;
                                                r5 = r19;
                                                throw th2;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            r19 = file;
                                            inputStream = inputStream2;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        inputStream = inputStream2;
                                        r19 = file;
                                    }
                                } catch (Exception unused3) {
                                    file = file;
                                }
                            }
                        } catch (Exception unused4) {
                        }
                    } catch (Exception unused5) {
                    }
                    FilesKt.deleteRecursively(file);
                    return null;
                }
                if (i == 1) {
                    closeable = (Closeable) this.L$3;
                    File file10 = (File) this.L$2;
                    r3 = (File) this.L$1;
                    str = (String) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        file2 = file10;
                        closeable2 = closeable;
                        objCopy = obj;
                        r3 = r3;
                        try {
                            ((Number) objCopy).longValue();
                            CloseableKt.closeFinally(closeable2, null);
                            file = r3;
                            str3 = str;
                            file4 = file2;
                            file.setLastModified(System.currentTimeMillis());
                            Context context3 = this.$context;
                            AttachFilesProvider.Companion companion3 = AttachFilesProvider.INSTANCE;
                            String packageName3 = this.$context.getPackageName();
                            Intrinsics.checkNotNullExpressionValue(packageName3, "getPackageName(...)");
                            String string3 = FileProvider.getUriForFile(context3, companion3.authority(packageName3), file4).toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            return new Copy(file4, new PendingAttachment(string3, str3, file4.length(), false, null, null, 56, null));
                        } catch (Throwable th10) {
                            th3 = th10;
                            closeable = closeable2;
                            th = th3;
                            r5 = r3;
                            try {
                                throw th;
                            } catch (Throwable th11) {
                                CloseableKt.closeFinally(closeable, th);
                                throw th11;
                            }
                        }
                    } catch (Throwable th12) {
                        th3 = th12;
                        th = th3;
                        r5 = r3;
                        throw th;
                    }
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable3 = (Closeable) this.L$3;
                File file11 = (File) this.L$2;
                r4 = (File) this.L$1;
                str2 = (String) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    file3 = file11;
                    closeable4 = closeable3;
                    objCopy2 = obj;
                    r4 = r4;
                    try {
                        ((Number) objCopy2).longValue();
                        CloseableKt.closeFinally(closeable4, null);
                        file = r4;
                        str3 = str2;
                        file4 = file3;
                        try {
                            file.setLastModified(System.currentTimeMillis());
                            Context context4 = this.$context;
                            AttachFilesProvider.Companion companion4 = AttachFilesProvider.INSTANCE;
                            String packageName4 = this.$context.getPackageName();
                            Intrinsics.checkNotNullExpressionValue(packageName4, "getPackageName(...)");
                            String string4 = FileProvider.getUriForFile(context4, companion4.authority(packageName4), file4).toString();
                            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                            return new Copy(file4, new PendingAttachment(string4, str3, file4.length(), false, null, null, 56, null));
                        } catch (Exception unused6) {
                        }
                    } catch (Throwable th13) {
                        th4 = th13;
                        closeable3 = closeable4;
                        th2 = th4;
                        r5 = r4;
                        try {
                            throw th2;
                        } catch (Throwable th14) {
                            CloseableKt.closeFinally(closeable3, th2);
                            throw th14;
                        }
                    }
                } catch (Throwable th15) {
                    th4 = th15;
                    th2 = th4;
                    r5 = r4;
                    throw th2;
                }
            } catch (Exception unused7) {
                file = r5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object stage(Context context, LibraryFileHandle libraryFileHandle, boolean z, Continuation<? super Copy> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO().plus(NonCancellable.INSTANCE), new C15322(context, libraryFileHandle, z, null), continuation);
    }

    public final Object shareAll(Context context, List<? extends LibraryFileHandle> list, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super LibraryShareOutcome> continuation) {
        CoroutineContext context2 = continuation.getContext();
        return BuildersKt.withContext(NonCancellable.INSTANCE, new C15293(list, new ArrayList(), new Ref.BooleanRef(), function2, context2, context, null), continuation);
    }

    public final Object addToDraft(Context context, ChatViewModel chatViewModel, String str, LibraryFileHandle libraryFileHandle, Continuation<? super LibraryAttachmentResult> continuation) {
        return BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass2(context, libraryFileHandle, continuation.getContext(), chatViewModel, str, null), continuation);
    }

    public final Object addAllToDraft(Context context, ChatViewModel chatViewModel, String str, List<? extends LibraryFileHandle> list, Function2<? super Integer, ? super Integer, Unit> function2, Continuation<? super LibraryBatchOutcome> continuation) {
        return BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(continuation.getContext(), chatViewModel, str, list, function2, context, null), continuation);
    }
}
