package com.wangzan101.mika.chat;

import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ConversationDeleter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0088\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t\u0012'\u0010\u000e\u001a#\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\t\u00121\u0010\u000f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\t\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\t\u0012$\b\u0002\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u000e\u001a#\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R;\u0010\u000f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\tX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001c¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/chat/ConversationDeleter;", "", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "active", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "cancelTasks", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, "", "schedulesOf", "deleteWorkspace", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "stopWaitMs", "", PluginErrors.IO, "Lkotlin/coroutines/CoroutineContext;", "forgetRemoteTasks", "isSharedWorkspace", "", "onDeleted", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;JLkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "impact", "Lcom/wangzan101/mika/chat/DeleteImpact;", "delete", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConversationDeleter {
    public static final int $stable = 8;
    private final StateFlow<List<String>> active;
    private final Function1<String, Unit> cancelTasks;
    private final Function2<String, Continuation<? super Unit>, Object> deleteWorkspace;
    private final Function1<String, Unit> forgetRemoteTasks;
    private final CoroutineContext io;
    private final Function1<String, Boolean> isSharedWorkspace;
    private final Function2<String, Continuation<? super Unit>, Object> onDeleted;
    private final Function1<String, List<String>> schedulesOf;
    private final long stopWaitMs;
    private final ConversationStore store;

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationDeleter$delete$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationDeleter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationDeleter", f = "ConversationDeleter.kt", i = {0, 1, 2}, l = {50, BuildConfig.VERSION_CODE, 60, 62}, m = "delete", n = {TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_CONVERSATION, TerminalActivity.EXTRA_CONVERSATION}, s = {"L$0", "L$0", "L$0"})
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
            return ConversationDeleter.this.delete(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationDeleter(ConversationStore store, StateFlow<? extends List<String>> active, Function1<? super String, Unit> cancelTasks, Function1<? super String, ? extends List<String>> schedulesOf, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> deleteWorkspace, long j, CoroutineContext io2, Function1<? super String, Unit> forgetRemoteTasks, Function1<? super String, Boolean> isSharedWorkspace, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> onDeleted) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(active, "active");
        Intrinsics.checkNotNullParameter(cancelTasks, "cancelTasks");
        Intrinsics.checkNotNullParameter(schedulesOf, "schedulesOf");
        Intrinsics.checkNotNullParameter(deleteWorkspace, "deleteWorkspace");
        Intrinsics.checkNotNullParameter(io2, "io");
        Intrinsics.checkNotNullParameter(forgetRemoteTasks, "forgetRemoteTasks");
        Intrinsics.checkNotNullParameter(isSharedWorkspace, "isSharedWorkspace");
        Intrinsics.checkNotNullParameter(onDeleted, "onDeleted");
        this.store = store;
        this.active = active;
        this.cancelTasks = cancelTasks;
        this.schedulesOf = schedulesOf;
        this.deleteWorkspace = deleteWorkspace;
        this.stopWaitMs = j;
        this.io = io2;
        this.forgetRemoteTasks = forgetRemoteTasks;
        this.isSharedWorkspace = isSharedWorkspace;
        this.onDeleted = onDeleted;
    }

    public /* synthetic */ ConversationDeleter(final ConversationStore conversationStore, StateFlow stateFlow, Function1 function1, Function1 function2, Function2 function3, long j, CoroutineContext coroutineContext, Function1 function4, Function1 function5, Function2 function6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationStore, stateFlow, function1, function2, function3, (i & 32) != 0 ? 15000L : j, (i & 64) != 0 ? Dispatchers.getIO() : coroutineContext, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ConversationDeleter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationDeleter._init_$lambda$0((String) obj);
            }
        } : function4, (i & 256) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ConversationDeleter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConversationDeleter._init_$lambda$1(conversationStore, (String) obj));
            }
        } : function5, (i & 512) != 0 ? new AnonymousClass3(null) : function6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationDeleter$3, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationDeleter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationDeleter$3", f = "ConversationDeleter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public static final boolean _init_$lambda$1(ConversationStore conversationStore, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return conversationStore.projectId(it) != null;
    }

    public final DeleteImpact impact(String conversationId) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        boolean zContains = this.active.getValue().contains(conversationId);
        try {
            Result.Companion companion = Result.INSTANCE;
            ConversationDeleter conversationDeleter = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.schedulesOf.invoke(conversationId).size()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = 0;
        }
        return new DeleteImpact(zContains, ((Number) objM9749constructorimpl).intValue());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[Catch: CancellationException -> 0x0048, Exception -> 0x00ae, TRY_ENTER, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0048, Exception -> 0x00ae, blocks: (B:21:0x0044, B:37:0x00a0), top: B:50:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object delete(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Function2<String, Continuation<? super Unit>, Object> function2;
        Function2<String, Continuation<? super Unit>, Object> function3;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objWithContext);
                    if (this.active.getValue().contains(str)) {
                        this.cancelTasks.invoke(str);
                        long j = this.stopWaitMs;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, null);
                        anonymousClass1.L$0 = str;
                        anonymousClass1.label = 1;
                        if (TimeoutKt.withTimeoutOrNull(j, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i == 1) {
                        str = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                    } else if (i == 2) {
                        str = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        if (!((Boolean) objWithContext).booleanValue()) {
                            function3 = this.deleteWorkspace;
                            anonymousClass1.L$0 = str;
                            anonymousClass1.label = 3;
                            if (function3.invoke(str, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        function2 = this.onDeleted;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 4;
                        if (function2.invoke(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 3) {
                        str = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objWithContext);
                        function2 = this.onDeleted;
                        anonymousClass1.L$0 = null;
                        anonymousClass1.label = 4;
                        if (function2.invoke(str, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objWithContext);
                    }
                    return Unit.INSTANCE;
                }
                CoroutineContext coroutineContext = this.io;
                ConversationDeleter$delete$sharedWorkspace$1 conversationDeleter$delete$sharedWorkspace$1 = new ConversationDeleter$delete$sharedWorkspace$1(this, str, null);
                anonymousClass1.L$0 = str;
                anonymousClass1.label = 2;
                objWithContext = BuildersKt.withContext(coroutineContext, conversationDeleter$delete$sharedWorkspace$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) objWithContext).booleanValue()) {
                    function3 = this.deleteWorkspace;
                    anonymousClass1.L$0 = str;
                    anonymousClass1.label = 3;
                    if (function3.invoke(str, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
            function2 = this.onDeleted;
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 4;
            if (function2.invoke(str, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused2) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationDeleter$delete$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationDeleter.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationDeleter$delete$2", f = "ConversationDeleter.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ String $conversationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$conversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConversationDeleter.this.new AnonymousClass2(this.$conversationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ConversationDeleter$delete$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ConversationDeleter.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ConversationDeleter$delete$2$1", f = "ConversationDeleter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $conversationId;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$conversationId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$conversationId, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Boolean> continuation) {
                return invoke2((List<String>) list, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<String> list, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!((List) this.L$0).contains(this.$conversationId));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.first(ConversationDeleter.this.active, new AnonymousClass1(this.$conversationId, null), this);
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
}
