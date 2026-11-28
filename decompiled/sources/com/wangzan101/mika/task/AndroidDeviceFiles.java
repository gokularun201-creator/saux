package com.wangzan101.mika.task;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.cap.phone.shell.HelperHub;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.AttachmentLimits;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.cap.devicefiles.DeviceDirectoryHint;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilePage;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.workspace.DeviceFileEntry;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.core.workspace.DeviceFileSearchQuery;
import com.wangzan101.mika.core.workspace.DeviceFileSearchResult;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.settings.AuthorizedDeviceDirectory;
import com.wangzan101.mika.settings.DeviceDirectory;
import com.wangzan101.mika.settings.DeviceDirectoryStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AndroidDeviceFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 >2\u00020\u0001:\u0001>B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tBm\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\b\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010#J*\u0010$\u001a\u00020%2\b\u0010!\u001a\u0004\u0018\u00010\u00122\b\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010'\u001a\u00020(H\u0096@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\u001e\u0010/\u001a\u0002002\u0006\u0010!\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010#J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002J\"\u00106\u001a\u0002H7\"\u0004\b\u0000\u001072\f\u00108\u001a\b\u0012\u0004\u0012\u0002H70\u0016H\u0082\b¢\u0006\u0002\u00109J\u0018\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/wangzan101/mika/task/AndroidDeviceFiles;", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilesPort;", "hub", "Lcom/wangzan101/mika/cap/phone/shell/HelperHub;", "directoryStore", "Lcom/wangzan101/mika/settings/DeviceDirectoryStore;", "copies", "Lcom/wangzan101/mika/task/DeviceWorkspaceImports;", "<init>", "(Lcom/wangzan101/mika/cap/phone/shell/HelperHub;Lcom/wangzan101/mika/settings/DeviceDirectoryStore;Lcom/wangzan101/mika/task/DeviceWorkspaceImports;)V", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;", "imports", "Lcom/wangzan101/mika/task/DeviceImportStore;", "resolveWorkspace", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "conversationIdFor", "limits", "Lkotlin/Function0;", "Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;", "(Lcom/wangzan101/mika/cap/phone/shell/HelperHub;Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;Lcom/wangzan101/mika/settings/DeviceDirectoryStore;Lcom/wangzan101/mika/task/DeviceImportStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "hint", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceDirectoryHint;", "directory", "Lcom/wangzan101/mika/settings/DeviceDirectory;", "listDirectoryHints", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDirectoryDescription", "path", "description", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilePage;", "cursor", "limit", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "search", "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", SearchIntents.EXTRA_QUERY, "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;", "(Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importFile", "Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", VoiceVendors.F_WORKSPACE, "requireOk", "", "response", "Landroid/os/Bundle;", "callHelper", ExifInterface.GPS_DIRECTION_TRUE, "block", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "failure", "Lcom/wangzan101/mika/core/workspace/SandboxError;", "code", "message", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidDeviceFiles implements DeviceFilesPort {
    private final DeviceWorkspaceImports copies;
    private final DeviceDirectoryStore directoryStore;
    private final HelperHub hub;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public AndroidDeviceFiles(HelperHub hub, DeviceDirectoryStore directoryStore, DeviceWorkspaceImports copies) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(directoryStore, "directoryStore");
        Intrinsics.checkNotNullParameter(copies, "copies");
        this.hub = hub;
        this.directoryStore = directoryStore;
        this.copies = copies;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.task.AndroidDeviceFiles$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidDeviceFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, WorkspaceKey> {
        AnonymousClass1(Object obj) {
            super(1, obj, WorkspaceKey.Companion.class, "parse", "parse(Ljava/lang/String;)Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final WorkspaceKey invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((WorkspaceKey.Companion) this.receiver).parse(p0);
        }
    }

    public /* synthetic */ AndroidDeviceFiles(HelperHub helperHub, SandboxDirs sandboxDirs, AndroidSandbox androidSandbox, DeviceDirectoryStore deviceDirectoryStore, DeviceImportStore deviceImportStore, Function1 function1, Function1 function2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(helperHub, sandboxDirs, androidSandbox, deviceDirectoryStore, deviceImportStore, (i & 32) != 0 ? new AnonymousClass1(WorkspaceKey.INSTANCE) : function1, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.task.AndroidDeviceFiles$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidDeviceFiles._init_$lambda$0((String) obj);
            }
        } : function2, (i & 128) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.AndroidDeviceFiles$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidDeviceFiles._init_$lambda$1();
            }
        } : function0);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.AndroidDeviceFiles$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidDeviceFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Long> {
        AnonymousClass4(Object obj) {
            super(0, obj, AndroidSandbox.class, "freeBytes", "freeBytes()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((AndroidSandbox) this.receiver).freeBytes());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachmentLimits _init_$lambda$1() {
        return AttachmentLimits.INSTANCE.getDEFAULT();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidDeviceFiles(HelperHub hub, SandboxDirs dirs, AndroidSandbox sandbox, DeviceDirectoryStore directoryStore, DeviceImportStore imports, Function1<? super String, ? extends WorkspaceKey> resolveWorkspace, Function1<? super String, String> conversationIdFor, Function0<AttachmentLimits> limits) {
        this(hub, directoryStore, new DeviceWorkspaceImports(dirs, new AnonymousClass4(sandbox), imports, resolveWorkspace, conversationIdFor, limits));
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(directoryStore, "directoryStore");
        Intrinsics.checkNotNullParameter(imports, "imports");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        Intrinsics.checkNotNullParameter(conversationIdFor, "conversationIdFor");
        Intrinsics.checkNotNullParameter(limits, "limits");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceDirectoryHint hint(DeviceDirectory directory) {
        String string;
        try {
            string = this.hub.listFiles(directory.getPath(), null, 1).getString(NotificationCompat.CATEGORY_STATUS);
            if (string == null) {
                string = "helper_error";
            }
        } catch (Exception unused) {
            string = "helper_unavailable";
        }
        return new DeviceDirectoryHint(directory.getPath(), directory.getName(), directory.getDescription(), directory.getSource(), string);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.AndroidDeviceFiles$listDirectoryHints$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceFiles.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceDirectoryHint;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.AndroidDeviceFiles$listDirectoryHints$2", f = "AndroidDeviceFiles.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends DeviceDirectoryHint>>, Object> {
        int label;

        C16962(Continuation<? super C16962> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDeviceFiles.this.new C16962(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends DeviceDirectoryHint>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<DeviceDirectoryHint>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<DeviceDirectoryHint>> continuation) {
            return ((C16962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<DeviceDirectory> listDirectories = AndroidDeviceFiles.this.directoryStore.directories();
                AndroidDeviceFiles androidDeviceFiles = AndroidDeviceFiles.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDirectories, 10));
                Iterator<T> it = listDirectories.iterator();
                while (it.hasNext()) {
                    arrayList.add(androidDeviceFiles.hint((DeviceDirectory) it.next()));
                }
                return arrayList;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort
    public Object listDirectoryHints(Continuation<? super List<DeviceDirectoryHint>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16962(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.AndroidDeviceFiles$updateDirectoryDescription$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceDirectoryHint;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.AndroidDeviceFiles$updateDirectoryDescription$2", f = "AndroidDeviceFiles.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceDirectoryHint>, Object> {
        final /* synthetic */ String $description;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16982(String str, String str2, Continuation<? super C16982> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$description = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDeviceFiles.this.new C16982(this.$path, this.$description, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeviceDirectoryHint> continuation) {
            return ((C16982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws SandboxError {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    return AndroidDeviceFiles.this.hint(AndroidDeviceFiles.this.directoryStore.updateDescription(this.$path, this.$description));
                } catch (IllegalArgumentException unused) {
                    throw AndroidDeviceFiles.this.failure("invalid", "Invalid directory description.");
                } catch (NoSuchElementException unused2) {
                    throw AndroidDeviceFiles.this.failure("not_found", "Directory hint not found.");
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort
    public Object updateDirectoryDescription(String str, String str2, Continuation<? super DeviceDirectoryHint> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16982(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.AndroidDeviceFiles$list$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidDeviceFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilePage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.AndroidDeviceFiles$list$2", f = "AndroidDeviceFiles.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceFilePage>, Object> {
        final /* synthetic */ String $cursor;
        final /* synthetic */ int $limit;
        final /* synthetic */ String $path;
        int label;
        final /* synthetic */ AndroidDeviceFiles this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, AndroidDeviceFiles androidDeviceFiles, String str2, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$path = str;
            this.this$0 = androidDeviceFiles;
            this.$cursor = str2;
            this.$limit = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$path, this.this$0, this.$cursor, this.$limit, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeviceFilePage> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:65:0x0190  */
        /* JADX WARN: Code duplicated, block: B:70:0x01a7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws SandboxError {
            Long lBoxLong;
            Long l;
            DeviceFileEntry deviceFileEntry;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$path;
            if (str == null) {
                List<AuthorizedDeviceDirectory> directories = this.this$0.directoryStore.authorizationSnapshot().getDirectories();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(directories, 10));
                Iterator<T> it = directories.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AuthorizedDeviceDirectory) it.next()).getPath());
                }
                Set set = CollectionsKt.toSet(arrayList);
                List<DeviceDirectory> listDirectories = this.this$0.directoryStore.directories();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listDirectories) {
                    if (set.contains(((DeviceDirectory) obj2).getPath())) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList<DeviceDirectory> arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (DeviceDirectory deviceDirectory : arrayList3) {
                    arrayList4.add(new DeviceFileEntry(deviceDirectory.getName(), deviceDirectory.getPath(), true, null, null, 24, null));
                }
                return new DeviceFilePage(arrayList4, null, 2, null);
            }
            AndroidDeviceFiles androidDeviceFiles = this.this$0;
            try {
                Bundle bundleListFiles = androidDeviceFiles.hub.listFiles(str, this.$cursor, RangesKt.coerceIn(this.$limit, 1, 128));
                this.this$0.requireOk(bundleListFiles);
                ArrayList<String> stringArrayList = bundleListFiles.getStringArrayList("names");
                if (stringArrayList == null) {
                    stringArrayList = new ArrayList<>();
                }
                int[] intArray = bundleListFiles.getIntArray("types");
                if (intArray == null) {
                    intArray = new int[0];
                }
                long[] longArray = bundleListFiles.getLongArray("sizes");
                if (longArray == null || longArray.length != stringArrayList.size()) {
                    longArray = null;
                }
                long[] longArray2 = bundleListFiles.getLongArray("modified");
                if (longArray2 == null || longArray2.length != stringArrayList.size()) {
                    longArray2 = null;
                }
                if (stringArrayList.size() != intArray.length) {
                    throw this.this$0.failure("helper_error", "Invalid directory response from phone helper.");
                }
                String str2 = this.$path;
                ArrayList arrayList5 = new ArrayList();
                int i = 0;
                for (Object obj3 : stringArrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str3 = (String) obj3;
                    int i3 = intArray[i];
                    if (i3 == 1 || i3 == 2) {
                        Intrinsics.checkNotNull(str3);
                        String str4 = StringsKt.trimEnd(str2, IOUtils.DIR_SEPARATOR_UNIX) + "/" + str3;
                        boolean z = intArray[i] == 2;
                        if (longArray != null) {
                            lBoxLong = Boxing.boxLong(longArray[i]);
                            if (lBoxLong.longValue() < 0 || intArray[i] != 1) {
                                lBoxLong = null;
                            }
                        } else {
                            lBoxLong = null;
                        }
                        if (longArray2 != null) {
                            Long lBoxLong2 = Boxing.boxLong(longArray2[i]);
                            if (lBoxLong2.longValue() >= 0) {
                                l = lBoxLong2;
                            } else {
                                l = null;
                            }
                        } else {
                            l = null;
                        }
                        deviceFileEntry = new DeviceFileEntry(str3, str4, z, lBoxLong, l);
                    } else {
                        deviceFileEntry = null;
                    }
                    if (deviceFileEntry != null) {
                        arrayList5.add(deviceFileEntry);
                    }
                    i = i2;
                }
                return new DeviceFilePage(arrayList5, bundleListFiles.getString(HelperHandoff.KEY_NEXT));
            } catch (Exception unused) {
                throw androidDeviceFiles.failure("helper_unavailable", "Phone helper is unavailable. Reconnect it and try again.");
            }
        }
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort
    public Object list(String str, String str2, int i, Continuation<? super DeviceFilePage> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, this, str2, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.AndroidDeviceFiles$search$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.AndroidDeviceFiles$search$2", f = "AndroidDeviceFiles.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceFileSearchResult>, Object> {
        final /* synthetic */ DeviceFileSearchQuery $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16972(DeviceFileSearchQuery deviceFileSearchQuery, Continuation<? super C16972> continuation) {
            super(2, continuation);
            this.$query = deviceFileSearchQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDeviceFiles.this.new C16972(this.$query, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeviceFileSearchResult> continuation) {
            return ((C16972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:61:0x010c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws SandboxError {
            Long lBoxLong;
            Long l;
            DeviceFileEntry deviceFileEntry;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AndroidDeviceFiles androidDeviceFiles = AndroidDeviceFiles.this;
            DeviceFileSearchQuery deviceFileSearchQuery = this.$query;
            try {
                HelperHub helperHub = androidDeviceFiles.hub;
                String path = deviceFileSearchQuery.getPath();
                String name = deviceFileSearchQuery.getName();
                String extension = deviceFileSearchQuery.getExtension();
                Long modifiedAfter = deviceFileSearchQuery.getModifiedAfter();
                long jLongValue = modifiedAfter != null ? modifiedAfter.longValue() : -1L;
                Long modifiedBefore = deviceFileSearchQuery.getModifiedBefore();
                Bundle bundleSearchFiles = helperHub.searchFiles(path, name, extension, jLongValue, modifiedBefore != null ? modifiedBefore.longValue() : -1L, deviceFileSearchQuery.getMaxDepth(), deviceFileSearchQuery.getMaxEntries(), deviceFileSearchQuery.getTimeoutMs());
                AndroidDeviceFiles.this.requireOk(bundleSearchFiles);
                ArrayList<String> stringArrayList = bundleSearchFiles.getStringArrayList("paths");
                if (stringArrayList == null) {
                    throw AndroidDeviceFiles.this.failure("helper_error", "Invalid search response from phone helper.");
                }
                int[] intArray = bundleSearchFiles.getIntArray("types");
                if (intArray == null || intArray.length != stringArrayList.size()) {
                    intArray = null;
                }
                long[] longArray = bundleSearchFiles.getLongArray("sizes");
                if (longArray == null || longArray.length != stringArrayList.size()) {
                    longArray = null;
                }
                long[] longArray2 = bundleSearchFiles.getLongArray("modified");
                if (longArray2 == null || longArray2.length != stringArrayList.size()) {
                    longArray2 = null;
                }
                DeviceFileSearchQuery deviceFileSearchQuery2 = this.$query;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj2 : stringArrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj2;
                    boolean z = intArray != null && intArray[i] == 2;
                    if (!z || deviceFileSearchQuery2.getIncludeDirectories()) {
                        String name2 = new File(str).getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        Intrinsics.checkNotNull(str);
                        if (longArray != null) {
                            lBoxLong = Boxing.boxLong(longArray[i]);
                            if (lBoxLong.longValue() < 0 || z) {
                                lBoxLong = null;
                            }
                        } else {
                            lBoxLong = null;
                        }
                        if (longArray2 != null) {
                            Long lBoxLong2 = Boxing.boxLong(longArray2[i]);
                            if (lBoxLong2.longValue() >= 0) {
                                l = lBoxLong2;
                            } else {
                                l = null;
                            }
                        } else {
                            l = null;
                        }
                        deviceFileEntry = new DeviceFileEntry(name2, str, z, lBoxLong, l);
                    } else {
                        deviceFileEntry = null;
                    }
                    if (deviceFileEntry != null) {
                        arrayList.add(deviceFileEntry);
                    }
                    i = i2;
                }
                return new DeviceFileSearchResult(arrayList, bundleSearchFiles.getInt("visited"), bundleSearchFiles.getBoolean("truncated"), bundleSearchFiles.getString(HelperHandoff.KEY_REASON));
            } catch (Exception unused) {
                throw androidDeviceFiles.failure("helper_unavailable", "Phone helper is unavailable. Reconnect it and try again.");
            }
        }
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort
    public Object search(DeviceFileSearchQuery deviceFileSearchQuery, Continuation<? super DeviceFileSearchResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16972(deviceFileSearchQuery, null), continuation);
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort
    public Object importFile(final String str, String str2, Continuation<? super DeviceFileImport> continuation) {
        return this.copies.fromHelper(str, str2, new Function0() { // from class: com.wangzan101.mika.task.AndroidDeviceFiles$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidDeviceFiles.importFile$lambda$3(this.f$0, str);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParcelFileDescriptor importFile$lambda$3(AndroidDeviceFiles androidDeviceFiles, String str) throws SandboxError {
        try {
            Bundle bundleOpenFile = androidDeviceFiles.hub.openFile(str);
            androidDeviceFiles.requireOk(bundleOpenFile);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundleOpenFile.getParcelable("fd");
            if (parcelFileDescriptor != null) {
                return parcelFileDescriptor;
            }
            throw androidDeviceFiles.failure("helper_error", "Phone helper did not return a file.");
        } catch (Exception unused) {
            throw androidDeviceFiles.failure("helper_unavailable", "Phone helper is unavailable. Reconnect it and try again.");
        }
    }

    /* JADX INFO: compiled from: AndroidDeviceFiles.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/task/AndroidDeviceFiles$Companion;", "", "<init>", "()V", "cleanupStaging", "", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Object cleanupStaging(SandboxDirs sandboxDirs, Continuation<? super Boolean> continuation) {
            return BuildersKt.withContext(Dispatchers.getIO(), new AndroidDeviceFiles$Companion$cleanupStaging$2(sandboxDirs, null), continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requireOk(Bundle response) throws SandboxError {
        String string = response.getString(NotificationCompat.CATEGORY_STATUS);
        if (string == null) {
            string = "helper_error";
        }
        if (!Intrinsics.areEqual(string, "ok")) {
            throw failure(string, "Could not access the device file (" + string + ").");
        }
    }

    private final <T> T callHelper(Function0<? extends T> block) throws SandboxError {
        try {
            return block.invoke();
        } catch (Exception unused) {
            throw failure("helper_unavailable", "Phone helper is unavailable. Reconnect it and try again.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SandboxError failure(String code, String message) {
        return new SandboxError(code, message, true);
    }
}
