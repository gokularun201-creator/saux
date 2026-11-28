package com.wangzan101.mika.chat;

import android.content.Context;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.task.TaskService;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: ConversationBrancher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ(\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J:\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0018J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0010\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0096@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/chat/AndroidBranchWorkspace;", "Lcom/wangzan101/mika/chat/BranchWorkspace;", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "resolveWorkspace", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lkotlin/jvm/functions/Function1;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "copyInbox", "Lcom/wangzan101/mika/chat/BranchCopyResult;", "sourceId", "targetId", "maxBytes", "", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyInboxForRetry", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "paths", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkInboxAttachments", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidBranchWorkspace implements BranchWorkspace {
    public static final int $stable = 8;
    private final SandboxDirs dirs;
    private final Function1<String, WorkspaceKey> resolveWorkspace;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidBranchWorkspace(SandboxDirs dirs, Function1<? super String, ? extends WorkspaceKey> resolveWorkspace) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        this.dirs = dirs;
        this.resolveWorkspace = resolveWorkspace;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.AndroidBranchWorkspace$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationBrancher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, WorkspaceKey.Conversation> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, WorkspaceKey.Conversation.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final WorkspaceKey.Conversation invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return new WorkspaceKey.Conversation(p0);
        }
    }

    public /* synthetic */ AndroidBranchWorkspace(SandboxDirs sandboxDirs, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxDirs, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidBranchWorkspace(Context context) {
        this(new SandboxDirs(context), WorkspaceResolver.INSTANCE.resolver(context));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInbox$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationBrancher.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/BranchCopyResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInbox$2", f = "ConversationBrancher.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    static final class C11822 extends SuspendLambda implements Function1<Continuation<? super BranchCopyResult>, Object> {
        final /* synthetic */ long $maxBytes;
        final /* synthetic */ String $sourceId;
        final /* synthetic */ String $targetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11822(String str, String str2, long j, Continuation<? super C11822> continuation) {
            super(1, continuation);
            this.$sourceId = str;
            this.$targetId = str2;
            this.$maxBytes = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidBranchWorkspace.this.new C11822(this.$sourceId, this.$targetId, this.$maxBytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super BranchCopyResult> continuation) {
            return ((C11822) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInbox$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ConversationBrancher.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/BranchCopyResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInbox$2$1", f = "ConversationBrancher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BranchCopyResult>, Object> {
            final /* synthetic */ long $maxBytes;
            final /* synthetic */ String $sourceId;
            final /* synthetic */ String $targetId;
            int label;
            final /* synthetic */ AndroidBranchWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidBranchWorkspace androidBranchWorkspace, String str, String str2, long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidBranchWorkspace;
                this.$sourceId = str;
                this.$targetId = str2;
                this.$maxBytes = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$sourceId, this.$targetId, this.$maxBytes, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BranchCopyResult> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                File fileWorkspace;
                File fileWorkspace2;
                BranchCopyResult branchCopyResultCopyInboxTree;
                BranchCopyResult branchCopyResultCopyGeneratedImagesTree;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    WorkspaceKey workspaceKey = (WorkspaceKey) this.this$0.resolveWorkspace.invoke(this.$sourceId);
                    WorkspaceKey workspaceKey2 = (WorkspaceKey) this.this$0.resolveWorkspace.invoke(this.$targetId);
                    if (Intrinsics.areEqual(workspaceKey, workspaceKey2) || (branchCopyResultCopyInboxTree = ConversationBrancherKt.copyInboxTree((fileWorkspace = this.this$0.dirs.workspace(workspaceKey)), (fileWorkspace2 = this.this$0.dirs.workspace(workspaceKey2)), this.$maxBytes)) == null) {
                        return null;
                    }
                    BranchCopyResult branchCopyResultCopyGeneratedAudioTree = ConversationBrancherKt.copyGeneratedAudioTree(fileWorkspace, fileWorkspace2, this.$maxBytes);
                    if (branchCopyResultCopyGeneratedAudioTree == null || (branchCopyResultCopyGeneratedImagesTree = ConversationBrancherKt.copyGeneratedImagesTree(fileWorkspace, fileWorkspace2, this.$maxBytes)) == null) {
                        return branchCopyResultCopyInboxTree;
                    }
                    return new BranchCopyResult(branchCopyResultCopyInboxTree.getCopied() + branchCopyResultCopyGeneratedAudioTree.getCopied() + branchCopyResultCopyGeneratedImagesTree.getCopied(), branchCopyResultCopyInboxTree.getSkipped() + branchCopyResultCopyGeneratedAudioTree.getSkipped() + branchCopyResultCopyGeneratedImagesTree.getSkipped(), branchCopyResultCopyInboxTree.getTruncated() || branchCopyResultCopyGeneratedAudioTree.getTruncated() || branchCopyResultCopyGeneratedImagesTree.getTruncated());
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidBranchWorkspace.this, this.$sourceId, this.$targetId, this.$maxBytes, null), this);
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

    @Override // com.wangzan101.mika.chat.BranchWorkspace
    public Object copyInbox(String str, String str2, long j, Continuation<? super BranchCopyResult> continuation) {
        return this.dirs.getTree().shared(new C11822(str, str2, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInboxForRetry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConversationBrancher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInboxForRetry$2", f = "ConversationBrancher.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class C11832 extends SuspendLambda implements Function1<Continuation<? super List<? extends RetryAttachmentResult>>, Object> {
        final /* synthetic */ long $maxBytes;
        final /* synthetic */ List<String> $paths;
        final /* synthetic */ String $sourceId;
        final /* synthetic */ String $targetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11832(String str, String str2, List<String> list, long j, Continuation<? super C11832> continuation) {
            super(1, continuation);
            this.$sourceId = str;
            this.$targetId = str2;
            this.$paths = list;
            this.$maxBytes = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidBranchWorkspace.this.new C11832(this.$sourceId, this.$targetId, this.$paths, this.$maxBytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends RetryAttachmentResult>> continuation) {
            return invoke2((Continuation<? super List<RetryAttachmentResult>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<RetryAttachmentResult>> continuation) {
            return ((C11832) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInboxForRetry$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ConversationBrancher.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInboxForRetry$2$1", f = "ConversationBrancher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RetryAttachmentResult>>, Object> {
            final /* synthetic */ long $maxBytes;
            final /* synthetic */ List<String> $paths;
            final /* synthetic */ String $sourceId;
            final /* synthetic */ String $targetId;
            int label;
            final /* synthetic */ AndroidBranchWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidBranchWorkspace androidBranchWorkspace, String str, String str2, List<String> list, long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidBranchWorkspace;
                this.$sourceId = str;
                this.$targetId = str2;
                this.$paths = list;
                this.$maxBytes = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$sourceId, this.$targetId, this.$paths, this.$maxBytes, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RetryAttachmentResult>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<RetryAttachmentResult>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<RetryAttachmentResult>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    WorkspaceKey workspaceKey = (WorkspaceKey) this.this$0.resolveWorkspace.invoke(this.$sourceId);
                    WorkspaceKey workspaceKey2 = (WorkspaceKey) this.this$0.resolveWorkspace.invoke(this.$targetId);
                    if (Intrinsics.areEqual(workspaceKey, workspaceKey2)) {
                        return ConversationBrancherKt.checkRetryAttachments(this.this$0.dirs.workspace(workspaceKey2), this.$paths, this.this$0.dirs.getGate());
                    }
                    final CoroutineContext coroutineContext = get$context();
                    return ConversationBrancherKt.copyRetryAttachments(this.this$0.dirs.workspace(workspaceKey), this.this$0.dirs.workspace(workspaceKey2), this.$paths, this.$maxBytes, this.this$0.dirs.getGate(), new Function0() { // from class: com.wangzan101.mika.chat.AndroidBranchWorkspace$copyInboxForRetry$2$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AndroidBranchWorkspace.C11832.AnonymousClass1.invokeSuspend$lambda$0(coroutineContext);
                        }
                    });
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(CoroutineContext coroutineContext) {
                JobKt.ensureActive(coroutineContext);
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
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidBranchWorkspace.this, this.$sourceId, this.$targetId, this.$paths, this.$maxBytes, null), this);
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

    @Override // com.wangzan101.mika.chat.BranchWorkspace
    public Object copyInboxForRetry(String str, String str2, List<String> list, long j, Continuation<? super List<RetryAttachmentResult>> continuation) {
        return this.dirs.getTree().shared(new C11832(str, str2, list, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.AndroidBranchWorkspace$checkInboxAttachments$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationBrancher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.AndroidBranchWorkspace$checkInboxAttachments$2", f = "ConversationBrancher.kt", i = {}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super List<? extends RetryAttachmentResult>>, Object> {
        final /* synthetic */ List<String> $paths;
        final /* synthetic */ String $targetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<String> list, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$targetId = str;
            this.$paths = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidBranchWorkspace.this.new AnonymousClass2(this.$targetId, this.$paths, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends RetryAttachmentResult>> continuation) {
            return invoke2((Continuation<? super List<RetryAttachmentResult>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<RetryAttachmentResult>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.AndroidBranchWorkspace$checkInboxAttachments$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ConversationBrancher.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.AndroidBranchWorkspace$checkInboxAttachments$2$1", f = "ConversationBrancher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RetryAttachmentResult>>, Object> {
            final /* synthetic */ List<String> $paths;
            final /* synthetic */ String $targetId;
            int label;
            final /* synthetic */ AndroidBranchWorkspace this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidBranchWorkspace androidBranchWorkspace, String str, List<String> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidBranchWorkspace;
                this.$targetId = str;
                this.$paths = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$targetId, this.$paths, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RetryAttachmentResult>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<RetryAttachmentResult>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<RetryAttachmentResult>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return ConversationBrancherKt.checkRetryAttachments(this.this$0.dirs.workspace((WorkspaceKey) this.this$0.resolveWorkspace.invoke(this.$targetId)), this.$paths, this.this$0.dirs.getGate());
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidBranchWorkspace.this, this.$targetId, this.$paths, null), this);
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

    @Override // com.wangzan101.mika.chat.BranchWorkspace
    public Object checkInboxAttachments(String str, List<String> list, Continuation<? super List<RetryAttachmentResult>> continuation) {
        return this.dirs.getTree().shared(new AnonymousClass2(str, list, null), continuation);
    }
}
