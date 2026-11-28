package com.wangzan101.mika.chat;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.core.screen.user.CapturedScreen;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.screen.user.UserScreenJson;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: UserScreenFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J \u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0006J \u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/chat/UserScreenFiles;", "", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "resolveWorkspace", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Lkotlin/jvm/functions/Function1;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "save", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", TerminalActivity.EXTRA_CONVERSATION, "shot", "Lcom/wangzan101/mika/core/screen/user/CapturedScreen;", "(Ljava/lang/String;Lcom/wangzan101/mika/core/screen/user/CapturedScreen;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screen", "id", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "image", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "read", "name", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenFiles {

    @Deprecated
    public static final String DIR = "screens";

    @Deprecated
    public static final long MAX_BYTES = 20971520;
    private final SandboxDirs dirs;
    private final Function1<String, WorkspaceKey> resolveWorkspace;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex SAFE = new Regex("^[A-Za-z0-9_-]{1,64}\\.(jpg|json)$");

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.UserScreenFiles$screen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.UserScreenFiles", f = "UserScreenFiles.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "screen", n = {}, s = {})
    static final class C11891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11891(Continuation<? super C11891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserScreenFiles.this.screen(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserScreenFiles(SandboxDirs dirs, Function1<? super String, ? extends WorkspaceKey> resolveWorkspace) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        this.dirs = dirs;
        this.resolveWorkspace = resolveWorkspace;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.UserScreenFiles$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserScreenFiles.kt */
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

    public /* synthetic */ UserScreenFiles(SandboxDirs sandboxDirs, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxDirs, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserScreenFiles(Context context) {
        this(new SandboxDirs(context), WorkspaceResolver.INSTANCE.resolver(context));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.UserScreenFiles$save$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserScreenFiles.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/user/UserScreen;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.UserScreenFiles$save$2", f = "UserScreenFiles.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
    static final class C11882 extends SuspendLambda implements Function1<Continuation<? super UserScreen>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ CapturedScreen $shot;
        int label;
        final /* synthetic */ UserScreenFiles this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11882(CapturedScreen capturedScreen, UserScreenFiles userScreenFiles, String str, Continuation<? super C11882> continuation) {
            super(1, continuation);
            this.$shot = capturedScreen;
            this.this$0 = userScreenFiles;
            this.$conversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C11882(this.$shot, this.this$0, this.$conversationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super UserScreen> continuation) {
            return ((C11882) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.UserScreenFiles$save$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: UserScreenFiles.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.UserScreenFiles$save$2$1", f = "UserScreenFiles.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UserScreen>, Object> {
            final /* synthetic */ String $conversationId;
            final /* synthetic */ CapturedScreen $shot;
            int label;
            final /* synthetic */ UserScreenFiles this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CapturedScreen capturedScreen, UserScreenFiles userScreenFiles, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$shot = capturedScreen;
                this.this$0 = userScreenFiles;
                this.$conversationId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$shot, this.this$0, this.$conversationId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UserScreen> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws SandboxError {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str = "s" + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 12);
                UserScreen screen = this.$shot.getScreen();
                UserScreen userScreenCopy = screen.copy((WebSocketProtocol.PAYLOAD_SHORT & 1) != 0 ? screen.id : str, (WebSocketProtocol.PAYLOAD_SHORT & 2) != 0 ? screen.takenAt : 0L, (WebSocketProtocol.PAYLOAD_SHORT & 4) != 0 ? screen.packageName : null, (WebSocketProtocol.PAYLOAD_SHORT & 8) != 0 ? screen.appLabel : null, (WebSocketProtocol.PAYLOAD_SHORT & 16) != 0 ? screen.blocked : false, (WebSocketProtocol.PAYLOAD_SHORT & 32) != 0 ? screen.lines : null, (WebSocketProtocol.PAYLOAD_SHORT & 64) != 0 ? screen.fromOcr : false);
                File fileWorkspace = this.this$0.dirs.workspace((WorkspaceKey) this.this$0.resolveWorkspace.invoke(this.$conversationId));
                fileWorkspace.mkdirs();
                byte[] jpeg = this.$shot.getJpeg();
                if (jpeg != null) {
                    WorkspaceFileGate.replace$default(this.this$0.dirs.getGate(), fileWorkspace, "screens/" + str + ".jpg", jpeg, 0, 8, null);
                }
                byte[] bytes = UserScreenJson.INSTANCE.encode(userScreenCopy).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                WorkspaceFileGate.replace$default(this.this$0.dirs.getGate(), fileWorkspace, "screens/" + str + ".json", bytes, 0, 8, null);
                return userScreenCopy;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$shot, this.this$0, this.$conversationId, null), this);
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

    public final Object save(String str, CapturedScreen capturedScreen, Continuation<? super UserScreen> continuation) {
        return this.dirs.getTree().shared(new C11882(capturedScreen, this, str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object screen(String str, String str2, Continuation<? super UserScreen> continuation) {
        C11891 c11891;
        if (continuation instanceof C11891) {
            c11891 = (C11891) continuation;
            if ((c11891.label & Integer.MIN_VALUE) != 0) {
                c11891.label -= Integer.MIN_VALUE;
            } else {
                c11891 = new C11891(continuation);
            }
        } else {
            c11891 = new C11891(continuation);
        }
        Object obj = c11891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11891.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c11891.label = 1;
            obj = read(str, str2 + ".json", c11891);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            return UserScreenJson.INSTANCE.decode(new String(bArr, Charsets.UTF_8));
        }
        return null;
    }

    public final Object image(String str, String str2, Continuation<? super byte[]> continuation) {
        return read(str, str2 + ".jpg", continuation);
    }

    public final UserScreenSource source(final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new UserScreenSource() { // from class: com.wangzan101.mika.chat.UserScreenFiles.source.1
            @Override // com.wangzan101.mika.core.screen.user.UserScreenSource
            public Object screen(String str, Continuation<? super UserScreen> continuation) {
                return UserScreenFiles.this.screen(conversationId, str, continuation);
            }

            @Override // com.wangzan101.mika.core.screen.user.UserScreenSource
            public Object image(String str, Continuation<? super byte[]> continuation) {
                return UserScreenFiles.this.image(conversationId, str, continuation);
            }
        };
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.UserScreenFiles$read$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserScreenFiles.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.UserScreenFiles$read$2", f = "UserScreenFiles.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ String $name;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ UserScreenFiles this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, UserScreenFiles userScreenFiles, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$name = str;
            this.this$0 = userScreenFiles;
            this.$conversationId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$name, this.this$0, this.$conversationId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!UserScreenFiles.Companion.getSAFE().matches(this.$name)) {
                    return null;
                }
                UserScreenFiles userScreenFiles = this.this$0;
                String str = this.$conversationId;
                String str2 = this.$name;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(userScreenFiles.dirs.getGate(), userScreenFiles.dirs.workspace((WorkspaceKey) userScreenFiles.resolveWorkspace.invoke(str)), "screens/" + str2, null, 4, null);
                    try {
                        GatedFile gatedFile = gatedFileOpenRead$default;
                        byte[] bArr = gatedFile.getSize() > 20971520 ? null : gatedFile.read(0L, (int) gatedFile.getSize());
                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                        objM9749constructorimpl = Result.m9749constructorimpl(bArr);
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
                    return null;
                }
                return objM9749constructorimpl;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object read(String str, String str2, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str2, this, str, null), continuation);
    }

    /* JADX INFO: compiled from: UserScreenFiles.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/UserScreenFiles$Companion;", "", "<init>", "()V", "DIR", "", "MAX_BYTES", "", "SAFE", "Lkotlin/text/Regex;", "getSAFE", "()Lkotlin/text/Regex;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getSAFE() {
            return UserScreenFiles.SAFE;
        }
    }
}
