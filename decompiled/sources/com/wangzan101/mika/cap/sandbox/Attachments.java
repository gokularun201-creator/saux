package com.wangzan101.mika.cap.sandbox;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.cap.sandbox.ShareRules;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: Attachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001CB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nJf\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050 2\b\b\u0002\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J.\u0010%\u001a\u0004\u0018\u00010&2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\"\u001a\u00020#H\u0002J\u0098\u0001\u0010'\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050 2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0 2 \b\u0002\u0010+\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050-\u0012\u0004\u0012\u00020.0,2\u0018\b\u0002\u0010/\u001a\u0012\u0012\b\u0012\u000600j\u0002`1\u0012\u0004\u0012\u00020.0,2\b\b\u0002\u0010\"\u001a\u00020#H\u0080@¢\u0006\u0004\b2\u00103J\u0084\u0001\u00104\u001a\u0002H5\"\u0004\b\u0000\u001052\u0018\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a0-0\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u00107\u001a\b\u0012\u0004\u0012\u0002080 2\b\b\u0002\u0010\"\u001a\u00020#2$\u00109\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050-0\u0017\u0012\u0004\u0012\u0002H50,H\u0086@¢\u0006\u0002\u0010:JN\u0010;\u001a\u00020<2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\f2\u000e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0 2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0 2\b\b\u0002\u0010=\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010>J\u0018\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050-*\u00020<H\u0002J\u001a\u0010A\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/Attachments;", "", "<init>", "()V", "MAX_BYTES", "", "MIN_FREE", "WORKSPACE_MAX", "CHECK_EVERY", "MAX_NAME", "", "TAG", "", "safeName", "display", "numbered", "name", "n", "importInto", "Lcom/wangzan101/mika/cap/sandbox/ImportResult;", "context", "Landroid/content/Context;", "uris", "", "Landroid/net/Uri;", VoiceVendors.F_WORKSPACE, "Ljava/io/File;", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "freeBytes", "Lkotlin/Function0;", "workspaceBytes", "limits", "Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;", "(Landroid/content/Context;Ljava/util/List;Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Lcom/wangzan101/mika/core/workspace/SandboxTree;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "roomFailure", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;", "importOne", "base", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/io/InputStream;", "onCopied", "Lkotlin/Function1;", "Lkotlin/Pair;", "", "logFailure", "Ljava/lang/Exception;", "Lkotlin/Exception;", "importOne$app_release", "(Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTaskFiles", ExifInterface.GPS_DIRECTION_TRUE, "sources", "room", "", "launch", "(Ljava/util/List;Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Lcom/wangzan101/mika/core/workspace/SandboxTree;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyOne", "Lcom/wangzan101/mika/core/workspace/GatedFile;", "maxFileBytes", "(Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "INBOX", "displayName", "uri", "AttachmentLimitException", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Attachments {
    public static final int $stable = 0;
    private static final long CHECK_EVERY = 16777216;
    private static final String INBOX = "inbox";
    public static final Attachments INSTANCE = new Attachments();
    public static final long MAX_BYTES = 209715200;
    private static final int MAX_NAME = 120;
    public static final long MIN_FREE = 524288000;
    private static final String TAG = "MikaAttachments";
    public static final long WORKSPACE_MAX = 4294967296L;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long importInto$lambda$2() {
        return 0L;
    }

    private Attachments() {
    }

    public final String safeName(String display) {
        Intrinsics.checkNotNullParameter(display, "display");
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        while (iCharCount < display.length()) {
            int iCodePointAt = display.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (iCodePointAt != 47 && iCodePointAt != 92 && !ShareRules.INSTANCE.hiddenChar(iCodePointAt)) {
                sb.appendCodePoint(iCodePointAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strTrimStart = StringsKt.trimStart(StringsKt.trim((CharSequence) string).toString(), '.');
        ShareRules shareRules = ShareRules.INSTANCE;
        String str = strTrimStart;
        if (str.length() == 0) {
            str = "attachment";
        }
        return ShareRules.fitName$default(shareRules, str, 0, 120, 2, null);
    }

    public final String numbered(String name, int n) {
        Intrinsics.checkNotNullParameter(name, "name");
        return WorkspaceFileGate.INSTANCE.numbered(name, n);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.Attachments$importInto$4, reason: invalid class name */
    /* JADX INFO: compiled from: Attachments.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/sandbox/ImportResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.Attachments$importInto$4", f = "Attachments.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super ImportResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Long> $freeBytes;
        final /* synthetic */ WorkspaceFileGate $gate;
        final /* synthetic */ AttachmentLimits $limits;
        final /* synthetic */ List<Uri> $uris;
        final /* synthetic */ File $workspace;
        final /* synthetic */ Function0<Long> $workspaceBytes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(List<? extends Uri> list, Context context, File file, WorkspaceFileGate workspaceFileGate, Function0<Long> function0, Function0<Long> function1, AttachmentLimits attachmentLimits, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$uris = list;
            this.$context = context;
            this.$workspace = file;
            this.$gate = workspaceFileGate;
            this.$freeBytes = function0;
            this.$workspaceBytes = function1;
            this.$limits = attachmentLimits;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass4(this.$uris, this.$context, this.$workspace, this.$gate, this.$freeBytes, this.$workspaceBytes, this.$limits, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ImportResult> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.Attachments$importInto$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: Attachments.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/sandbox/ImportResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.Attachments$importInto$4$1", f = "Attachments.kt", i = {0, 0}, l = {83}, m = "invokeSuspend", n = {"added", "failures"}, s = {"L$0", "L$1"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImportResult>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ Function0<Long> $freeBytes;
            final /* synthetic */ WorkspaceFileGate $gate;
            final /* synthetic */ AttachmentLimits $limits;
            final /* synthetic */ List<Uri> $uris;
            final /* synthetic */ File $workspace;
            final /* synthetic */ Function0<Long> $workspaceBytes;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(List<? extends Uri> list, Context context, File file, WorkspaceFileGate workspaceFileGate, Function0<Long> function0, Function0<Long> function1, AttachmentLimits attachmentLimits, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$uris = list;
                this.$context = context;
                this.$workspace = file;
                this.$gate = workspaceFileGate;
                this.$freeBytes = function0;
                this.$workspaceBytes = function1;
                this.$limits = attachmentLimits;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$uris, this.$context, this.$workspace, this.$gate, this.$freeBytes, this.$workspaceBytes, this.$limits, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImportResult> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x004a  */
            /* JADX WARN: Code duplicated, block: B:13:0x0061  */
            /* JADX WARN: Code duplicated, block: B:18:0x00a3 A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00a1 -> B:19:0x00a4). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x004a
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r24) {
                /*
                    Method dump skipped, instruction units count: 239
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.sandbox.Attachments.AnonymousClass4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final InputStream invokeSuspend$lambda$0(Context context, Uri uri) throws IOException {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    return inputStreamOpenInputStream;
                }
                throw new IOException("Cannot open attachment");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(String str, Exception exc) {
                Log.w(Attachments.TAG, "Attachment import failed for \"" + str + "\" (" + exc.getClass().getSimpleName() + ": " + exc.getMessage() + ")");
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$uris, this.$context, this.$workspace, this.$gate, this.$freeBytes, this.$workspaceBytes, this.$limits, null), this);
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

    public final Object importInto(Context context, List<? extends Uri> list, File file, WorkspaceFileGate workspaceFileGate, SandboxTree sandboxTree, Function0<Long> function0, Function0<Long> function1, AttachmentLimits attachmentLimits, Continuation<? super ImportResult> continuation) {
        return sandboxTree.shared(new AnonymousClass4(list, context, file, workspaceFileGate, function0, function1, attachmentLimits, null), continuation);
    }

    private final AttachmentFailureReason roomFailure(Function0<Long> freeBytes, Function0<Long> workspaceBytes, AttachmentLimits limits) {
        if (freeBytes.invoke().longValue() < 524288000) {
            return AttachmentFailureReason.LOW_DEVICE_SPACE;
        }
        if (workspaceBytes.invoke().longValue() > limits.getWorkspaceMaxBytes()) {
            return AttachmentFailureReason.WORKSPACE_LIMIT;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object importOne$app_release(File file, WorkspaceFileGate workspaceFileGate, String str, final Function0<Long> function0, final Function0<Long> function1, Function0<? extends InputStream> function2, Function1<? super Pair<String, Long>, Unit> function3, Function1<? super Exception, Unit> function4, final AttachmentLimits attachmentLimits, Continuation<? super ImportResult> continuation) {
        Attachments$importOne$1 attachments$importOne$1;
        Function1<? super Exception, Unit> function5;
        String str2;
        Function1<? super Pair<String, Long>, Unit> function6;
        Function1<? super Exception, Unit> function7;
        GatedFile gatedFile;
        GatedFile gatedFile2;
        ImportResult importResultImportOne$failure;
        if (continuation instanceof Attachments$importOne$1) {
            attachments$importOne$1 = (Attachments$importOne$1) continuation;
            if ((attachments$importOne$1.label & Integer.MIN_VALUE) != 0) {
                attachments$importOne$1.label -= Integer.MIN_VALUE;
            } else {
                attachments$importOne$1 = new Attachments$importOne$1(this, continuation);
            }
        } else {
            attachments$importOne$1 = new Attachments$importOne$1(this, continuation);
        }
        Attachments$importOne$1 attachments$importOne$2 = attachments$importOne$1;
        Object objCopyOne = attachments$importOne$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = attachments$importOne$2.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objCopyOne);
                    try {
                        AttachmentFailureReason attachmentFailureReasonRoomFailure = roomFailure(function0, function1, attachmentLimits);
                        if (attachmentFailureReasonRoomFailure != null) {
                            throw new AttachmentLimitException(attachmentFailureReasonRoomFailure);
                        }
                        Function0<? extends AttachmentFailureReason> function8 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.Attachments$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Attachments.importOne$lambda$6(function0, function1, attachmentLimits);
                            }
                        };
                        long maxFileBytes = attachmentLimits.getMaxFileBytes();
                        str2 = str;
                        try {
                            attachments$importOne$2.L$0 = str2;
                            function6 = function3;
                            attachments$importOne$2.L$1 = function6;
                            function7 = function4;
                            attachments$importOne$2.L$2 = function7;
                            attachments$importOne$2.label = 1;
                            objCopyOne = copyOne(file, workspaceFileGate, str, function8, function2, maxFileBytes, attachments$importOne$2);
                            if (objCopyOne == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            gatedFile = (GatedFile) objCopyOne;
                            gatedFile2 = gatedFile;
                            JobKt.ensureActive(attachments$importOne$2.getContext());
                            Pair<String, Long> pairEntry = INSTANCE.entry(gatedFile2);
                            function6.invoke(pairEntry);
                            importResultImportOne$failure = new ImportResult(CollectionsKt.listOf(pairEntry), CollectionsKt.emptyList(), null, 4, null);
                            CloseableKt.closeFinally(gatedFile, null);
                            return importResultImportOne$failure;
                        } catch (Exception e) {
                            e = e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str2 = str;
                    }
                    function5 = function4;
                    return importOne$failure(function5, str2, e);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Function1<? super Exception, Unit> function9 = (Function1) attachments$importOne$2.L$2;
                Function1<? super Pair<String, Long>, Unit> function10 = (Function1) attachments$importOne$2.L$1;
                String str3 = (String) attachments$importOne$2.L$0;
                try {
                    ResultKt.throwOnFailure(objCopyOne);
                    function6 = function10;
                    function7 = function9;
                    str2 = str3;
                    gatedFile = (GatedFile) objCopyOne;
                    try {
                        gatedFile2 = gatedFile;
                        try {
                            JobKt.ensureActive(attachments$importOne$2.getContext());
                            try {
                                Pair<String, Long> pairEntry2 = INSTANCE.entry(gatedFile2);
                                function6.invoke(pairEntry2);
                                importResultImportOne$failure = new ImportResult(CollectionsKt.listOf(pairEntry2), CollectionsKt.emptyList(), null, 4, null);
                            } catch (Exception e3) {
                                gatedFile2.delete();
                                importResultImportOne$failure = importOne$failure(function7, str2, e3);
                            }
                            CloseableKt.closeFinally(gatedFile, null);
                            return importResultImportOne$failure;
                        } catch (Throwable th) {
                            gatedFile2.delete();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(gatedFile, th2);
                            throw th3;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    function5 = function9;
                    str2 = str3;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object importOne$app_release$default(Attachments attachments, File file, WorkspaceFileGate workspaceFileGate, String str, Function0 function0, Function0 function1, Function0 function2, Function1 function3, Function1 function4, AttachmentLimits attachmentLimits, Continuation continuation, int i, Object obj) {
        return attachments.importOne$app_release(file, workspaceFileGate, str, function0, function1, function2, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.sandbox.Attachments$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Attachments.importOne$lambda$3((Pair) obj2);
            }
        } : function3, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.sandbox.Attachments$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Attachments.importOne$lambda$4((Exception) obj2);
            }
        } : function4, (i & 256) != 0 ? AttachmentLimits.INSTANCE.getDEFAULT() : attachmentLimits, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit importOne$lambda$3(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit importOne$lambda$4(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final ImportResult importOne$failure(Function1<? super Exception, Unit> function1, String str, Exception exc) {
        AttachmentFailureReason reason;
        function1.invoke(exc);
        AttachmentLimitException attachmentLimitException = exc instanceof AttachmentLimitException ? (AttachmentLimitException) exc : null;
        if (attachmentLimitException == null || (reason = attachmentLimitException.getReason()) == null) {
            reason = AttachmentFailureReason.IO_ERROR;
        }
        return new ImportResult(CollectionsKt.emptyList(), CollectionsKt.listOf(str), CollectionsKt.listOf(new AttachmentFailure(str, reason)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachmentFailureReason importOne$lambda$6(Function0 function0, Function0 function1, AttachmentLimits attachmentLimits) {
        return INSTANCE.roomFailure(function0, function1, attachmentLimits);
    }

    /* JADX INFO: compiled from: Attachments.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/Attachments$AttachmentLimitException;", "Ljava/io/IOException;", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;)V", "getReason", "()Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class AttachmentLimitException extends IOException {
        private final AttachmentFailureReason reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachmentLimitException(AttachmentFailureReason reason) {
            super("Attachment storage limit reached: " + reason);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final AttachmentFailureReason getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.Attachments$withTaskFiles$2, reason: invalid class name */
    /* JADX INFO: compiled from: Attachments.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.Attachments$withTaskFiles$2", f = "Attachments.kt", i = {0}, l = {147}, m = "invokeSuspend", n = {"created"}, s = {"L$0"})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function1<Continuation<? super T>, Object> {
        final /* synthetic */ WorkspaceFileGate $gate;
        final /* synthetic */ Function1<List<Pair<String, Long>>, T> $launch;
        final /* synthetic */ AttachmentLimits $limits;
        final /* synthetic */ Function0<Boolean> $room;
        final /* synthetic */ List<Pair<String, File>> $sources;
        final /* synthetic */ File $workspace;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Pair<String, ? extends File>> list, Function0<Boolean> function0, File file, WorkspaceFileGate workspaceFileGate, AttachmentLimits attachmentLimits, Function1<? super List<Pair<String, Long>>, ? extends T> function1, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$sources = list;
            this.$room = function0;
            this.$workspace = file;
            this.$gate = workspaceFileGate;
            this.$limits = attachmentLimits;
            this.$launch = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$sources, this.$room, this.$workspace, this.$gate, this.$limits, this.$launch, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0040 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:6:0x0019, B:19:0x0094, B:12:0x003a, B:14:0x0040, B:16:0x0060, B:20:0x0098, B:21:0x009f, B:22:0x00a0, B:23:0x00b6, B:25:0x00bc, B:26:0x00cc, B:11:0x0033), top: B:46:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:16:0x0060 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:6:0x0019, B:19:0x0094, B:12:0x003a, B:14:0x0040, B:16:0x0060, B:20:0x0098, B:21:0x009f, B:22:0x00a0, B:23:0x00b6, B:25:0x00bc, B:26:0x00cc, B:11:0x0033), top: B:46:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:18:0x0093 A[RETURN] */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x00ea: MOVE (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) A[TRY_ENTER] (LINE:151), block:B:33:0x00ea */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0103: CHECK_CAST (r5 I:java.lang.Iterable) = (java.lang.Iterable) (r5 I:??[OBJECT, ARRAY]), block:B:39:0x0103 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0091 -> B:19:0x0094). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 282
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.sandbox.Attachments.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AttachmentFailureReason invokeSuspend$lambda$0(Function0 function0) {
            if (((Boolean) function0.invoke()).booleanValue()) {
                return null;
            }
            return AttachmentFailureReason.IO_ERROR;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream invokeSuspend$lambda$1(File file) {
            return new FileInputStream(file);
        }
    }

    public final <T> Object withTaskFiles(List<? extends Pair<String, ? extends File>> list, File file, WorkspaceFileGate workspaceFileGate, SandboxTree sandboxTree, Function0<Boolean> function0, AttachmentLimits attachmentLimits, Function1<? super List<Pair<String, Long>>, ? extends T> function1, Continuation<? super T> continuation) {
        return sandboxTree.shared(new AnonymousClass2(list, function0, file, workspaceFileGate, attachmentLimits, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object copyOne(File file, WorkspaceFileGate workspaceFileGate, String str, Function0<? extends AttachmentFailureReason> function0, Function0<? extends InputStream> function1, long j, Continuation<? super GatedFile> continuation) {
        byte[] bArrCopyOf;
        AttachmentFailureReason attachmentFailureReasonInvoke;
        file.mkdirs();
        GatedFile gatedFileComponent2 = workspaceFileGate.createNumbered(file, INBOX, str, 1000).component2();
        try {
            InputStream inputStreamInvoke = function1.invoke();
            try {
                InputStream inputStream = inputStreamInvoke;
                byte[] bArr = new byte[65536];
                long j2 = 0;
                while (true) {
                    JobKt.ensureActive(continuation.getContext());
                    int i = inputStream.read(bArr);
                    if (i < 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStreamInvoke, null);
                        return gatedFileComponent2;
                    }
                    long j3 = i;
                    j2 += j3;
                    if (j2 > j) {
                        throw new AttachmentLimitException(AttachmentFailureReason.TOO_LARGE);
                    }
                    if (j2 % CHECK_EVERY < j3 && (attachmentFailureReasonInvoke = function0.invoke()) != null) {
                        throw new AttachmentLimitException(attachmentFailureReasonInvoke);
                    }
                    if (i == 65536) {
                        bArrCopyOf = bArr;
                    } else {
                        bArrCopyOf = Arrays.copyOf(bArr, i);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    }
                    gatedFileComponent2.write(bArrCopyOf);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamInvoke, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                gatedFileComponent2.delete();
                throw th3;
            } finally {
                gatedFileComponent2.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, Long> entry(GatedFile gatedFile) {
        return TuplesKt.to("/workspace/inbox/" + gatedFile.getName(), Long.valueOf(gatedFile.currentSize()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String displayName(Context context, Uri uri) {
        Object objM9749constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            Attachments attachments = this;
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    string = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                    CloseableKt.closeFinally(cursor, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            } else {
                string = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(string);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }
}
