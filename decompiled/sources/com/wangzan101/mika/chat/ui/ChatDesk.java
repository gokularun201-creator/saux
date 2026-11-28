package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.frontdesk.DeskSurface;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.core.frontdesk.FrontDesk;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DeskChatOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u000fJ\u0010\u0010\u001b\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u000fJ\u0016\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u000fJ\u0006\u0010!\u001a\u00020\u0017J\u001e\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatDesk;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "deps", "Lcom/wangzan101/mika/chat/ui/DeskChatDeps;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;Lcom/wangzan101/mika/chat/ui/DeskChatDeps;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "lines", "Ljava/util/HashMap;", "", "Lcom/wangzan101/mika/chat/ui/DeskChatOps;", "Lkotlin/collections/HashMap;", "shown", "", "children", "Ljava/util/concurrent/ConcurrentHashMap;", "pageShown", "", "value", "showing", TerminalActivity.EXTRA_CONVERSATION, "handles", "line", TaskService.EXTRA_ANSWER, "taskId", "words", "cancel", RootControl.KEY_START, "follow", "id", HelperHandoff.METHOD_ATTACH, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatDesk {
    public static final int $stable = 8;
    private final MutableStateFlow<ChatUi> _ui;
    private final ConcurrentHashMap<String, Boolean> children;
    private final DeskChatDeps deps;
    private final HashMap<String, DeskChatOps> lines;
    private final ChatSession session;
    private final MutableStateFlow<Boolean> shown;
    private final ChatViewModel vm;

    public ChatDesk(ChatViewModel vm, ChatSession session, DeskChatDeps deps) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(deps, "deps");
        this.vm = vm;
        this.session = session;
        this.deps = deps;
        this._ui = session.get_ui();
        this.lines = new HashMap<>();
        this.shown = StateFlowKt.MutableStateFlow(false);
        this.children = new ConcurrentHashMap<>();
    }

    public final void pageShown(boolean value) {
        this.shown.setValue(Boolean.valueOf(value));
    }

    public final boolean showing(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.shown.getValue().booleanValue() && Intrinsics.areEqual(this._ui.getValue().getConversationId(), conversationId);
    }

    public final boolean handles(String conversationId) {
        if (conversationId == null) {
            return true;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = this.children;
        Boolean bool = concurrentHashMap.get(conversationId);
        if (bool == null) {
            Boolean boolValueOf = Boolean.valueOf(this.vm.getStore().deskParent(conversationId) != null);
            Boolean boolPutIfAbsent = concurrentHashMap.putIfAbsent(conversationId, boolValueOf);
            bool = boolPutIfAbsent == null ? boolValueOf : boolPutIfAbsent;
        }
        return !bool.booleanValue();
    }

    public final DeskChatOps line(String conversationId) {
        DeskChatOps deskChatOps;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        synchronized (this.lines) {
            HashMap<String, DeskChatOps> map = this.lines;
            DeskChatOps deskChatOps2 = map.get(conversationId);
            if (deskChatOps2 == null) {
                deskChatOps2 = new DeskChatOps(conversationId, this.vm, this.session, this.deps, this);
                map.put(conversationId, deskChatOps2);
            }
            deskChatOps = deskChatOps2;
        }
        return deskChatOps;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$answer$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$answer$1", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $taskId;
        final /* synthetic */ String $words;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$taskId = str2;
            this.$words = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatDesk.this.new AnonymousClass1(this.$id, this.$taskId, this.$words, continuation);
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
            ChatDesk.this.deps.getDesk().invoke(this.$id).answer(this.$taskId, this.$words);
            return Unit.INSTANCE;
        }
    }

    public final void answer(String taskId, String words) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(words, "words");
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.vm.getScope(), this.vm.getIo(), null, new AnonymousClass1(conversationId, taskId, words, null), 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$cancel$1", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11981(String str, String str2, Continuation<? super C11981> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$taskId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatDesk.this.new C11981(this.$id, this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatDesk.this.deps.getDesk().invoke(this.$id).cancel(this.$taskId);
            return Unit.INSTANCE;
        }
    }

    public final void cancel(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.vm.getScope(), this.vm.getIo(), null, new C11981(conversationId, taskId, null), 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$start$1", f = "DeskChatOps.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class C11991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11991(Continuation<? super C11991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatDesk.this.new C11991(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: DeskChatOps.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "id", "s"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$start$1$2", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function3<String, Boolean, Continuation<? super Pair<? extends String, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(String str, Boolean bool, Continuation<? super Pair<? extends String, ? extends Boolean>> continuation) {
                return invoke(str, bool.booleanValue(), (Continuation<? super Pair<String, Boolean>>) continuation);
            }

            public final Object invoke(String str, boolean z, Continuation<? super Pair<String, Boolean>> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = str;
                anonymousClass2.Z$0 = z;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return TuplesKt.to((String) this.L$0, Boxing.boxBoolean(this.Z$0));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final MutableStateFlow mutableStateFlow = ChatDesk.this._ui;
                this.label = 1;
                if (FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.distinctUntilChanged(new Flow<String>() { // from class: com.wangzan101.mika.chat.ui.ChatDesk$start$1$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$start$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$start$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$start$1$invokeSuspend$$inlined$map$1$2", f = "DeskChatOps.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                        Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                }), ChatDesk.this.shown, new AnonymousClass2(null))), new AnonymousClass3(ChatDesk.this, null), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: DeskChatOps.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$start$1$3", f = "DeskChatOps.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends String, ? extends Boolean>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ChatDesk this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(ChatDesk chatDesk, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = chatDesk;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<String, Boolean>) pair, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<String, Boolean> pair, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    String str = (String) pair.component1();
                    boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                    if (str != null) {
                        this.label = 1;
                        if (this.this$0.follow(str, zBooleanValue, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
    }

    public final void start() {
        BuildersKt__Builders_commonKt.launch$default(this.vm.getScope(), null, null, new C11991(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.vm.getScope(), null, null, new C12002(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$start$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$start$2", f = "DeskChatOps.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class C12002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C12002(Continuation<? super C12002> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatDesk.this.new C12002(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<String> deletions = ChatDesk.this.vm.getStore().getDeletions();
                final ChatDesk chatDesk = ChatDesk.this;
                this.label = 1;
                if (deletions.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatDesk.start.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        HashMap map = chatDesk.lines;
                        ChatDesk chatDesk2 = chatDesk;
                        synchronized (map) {
                        }
                        chatDesk.children.remove(str);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$follow$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$follow$2", f = "DeskChatOps.kt", i = {0, 1, 2}, l = {111, 112, 119}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope", "handle"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $attach;
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$attach = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ChatDesk.this.new AnonymousClass2(this.$id, this.$attach, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00a5 A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:29:0x00a1, B:31:0x00a5, B:32:0x00b4), top: B:47:0x00a1 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00e5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            CoroutineScope coroutineScope;
            CoroutineScope coroutineScope2;
            FrontDesk frontDesk;
            DeskChatOps deskChatOpsLine;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Flow flowCombine;
            final ChatDesk chatDesk;
            final String str;
            AutoCloseable autoCloseable;
            AutoCloseable autoCloseable2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                this.L$0 = coroutineScope3;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(ChatDesk.this.vm.getIo(), new AnonymousClass1(ChatDesk.this, this.$id, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope3;
                obj = objWithContext;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        objectRef2 = (Ref.ObjectRef) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            autoCloseable2 = (AutoCloseable) objectRef2.element;
                            if (autoCloseable2 != null) {
                                autoCloseable2.close();
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            autoCloseable = (AutoCloseable) objectRef2.element;
                            if (autoCloseable != null) {
                                autoCloseable.close();
                            }
                            throw th;
                        }
                    }
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope2 = coroutineScope;
                    frontDesk = (FrontDesk) obj;
                    deskChatOpsLine = ChatDesk.this.line(this.$id);
                    objectRef = new Ref.ObjectRef();
                    try {
                        if (this.$attach) {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new C01932(frontDesk, objectRef, deskChatOpsLine, null), 3, null);
                        }
                        flowCombine = FlowKt.combine(frontDesk.getActive(), ChatDesk.this._ui, new AnonymousClass3(null));
                        chatDesk = ChatDesk.this;
                        str = this.$id;
                        this.L$0 = objectRef;
                        this.label = 3;
                        if (flowCombine.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatDesk.follow.2.4
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((List<DeskTaskView>) obj2, (Continuation<? super Unit>) continuation);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public final Object emit(List<DeskTaskView> list, Continuation<? super Unit> continuation) {
                                Object value;
                                ChatUi chatUiCopy;
                                MutableStateFlow mutableStateFlow = chatDesk._ui;
                                String str2 = str;
                                do {
                                    value = mutableStateFlow.getValue();
                                    chatUiCopy = (ChatUi) value;
                                    if (Intrinsics.areEqual(chatUiCopy.getConversationId(), str2) && !Intrinsics.areEqual(chatUiCopy.getDeskTasks(), list)) {
                                        chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : list, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                                    }
                                } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
                                return Unit.INSTANCE;
                            }
                        }, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef2 = objectRef;
                        autoCloseable2 = (AutoCloseable) objectRef2.element;
                        if (autoCloseable2 != null) {
                            autoCloseable2.close();
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        objectRef2 = objectRef;
                        autoCloseable = (AutoCloseable) objectRef2.element;
                        if (autoCloseable != null) {
                            autoCloseable.close();
                        }
                        throw th;
                    }
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            this.L$0 = coroutineScope;
            this.label = 2;
            obj = BuildersKt.withContext(ChatDesk.this.vm.getIo(), new ChatDesk$follow$2$desk$1(ChatDesk.this, this.$id, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope2 = coroutineScope;
            frontDesk = (FrontDesk) obj;
            deskChatOpsLine = ChatDesk.this.line(this.$id);
            objectRef = new Ref.ObjectRef();
            if (this.$attach) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new C01932(frontDesk, objectRef, deskChatOpsLine, null), 3, null);
            }
            flowCombine = FlowKt.combine(frontDesk.getActive(), ChatDesk.this._ui, new AnonymousClass3(null));
            chatDesk = ChatDesk.this;
            str = this.$id;
            this.L$0 = objectRef;
            this.label = 3;
            if (flowCombine.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatDesk.follow.2.4
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((List<DeskTaskView>) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final Object emit(List<DeskTaskView> list, Continuation<? super Unit> continuation) {
                    Object value;
                    ChatUi chatUiCopy;
                    MutableStateFlow mutableStateFlow = chatDesk._ui;
                    String str2 = str;
                    do {
                        value = mutableStateFlow.getValue();
                        chatUiCopy = (ChatUi) value;
                        if (Intrinsics.areEqual(chatUiCopy.getConversationId(), str2) && !Intrinsics.areEqual(chatUiCopy.getDeskTasks(), list)) {
                            chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : list, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                        }
                    } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef;
            autoCloseable2 = (AutoCloseable) objectRef2.element;
            if (autoCloseable2 != null) {
                autoCloseable2.close();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$follow$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DeskChatOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$follow$2$1", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $id;
            int label;
            final /* synthetic */ ChatDesk this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ChatDesk chatDesk, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = chatDesk;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$id, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.this$0.handles(this.$id));
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$follow$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DeskChatOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$follow$2$2", f = "DeskChatOps.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
        static final class C01932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FrontDesk $desk;
            final /* synthetic */ Ref.ObjectRef<AutoCloseable> $handle;
            final /* synthetic */ DeskChatOps $surface;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01932(FrontDesk frontDesk, Ref.ObjectRef<AutoCloseable> objectRef, DeskChatOps deskChatOps, Continuation<? super C01932> continuation) {
                super(2, continuation);
                this.$desk = frontDesk;
                this.$handle = objectRef;
                this.$surface = deskChatOps;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01932(this.$desk, this.$handle, this.$surface, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01932) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<DeskSurface> attached = this.$desk.getAttached();
                    final Ref.ObjectRef<AutoCloseable> objectRef = this.$handle;
                    final FrontDesk frontDesk = this.$desk;
                    final DeskChatOps deskChatOps = this.$surface;
                    this.label = 1;
                    if (attached.collect(new FlowCollector() { // from class: com.wangzan101.mika.chat.ui.ChatDesk.follow.2.2.1
                        public final Object emit(DeskSurface deskSurface, Continuation<? super Unit> continuation) {
                            if (deskSurface == null) {
                                objectRef.element = (T) frontDesk.attach(deskChatOps);
                            }
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((DeskSurface) obj2, (Continuation<? super Unit>) continuation);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.ChatDesk$follow$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: DeskChatOps.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "views", "<unused var>", "Lcom/wangzan101/mika/chat/ui/ChatUi;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatDesk$follow$2$3", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function3<List<? extends DeskTaskView>, ChatUi, Continuation<? super List<? extends DeskTaskView>>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(List<? extends DeskTaskView> list, ChatUi chatUi, Continuation<? super List<? extends DeskTaskView>> continuation) {
                return invoke2((List<DeskTaskView>) list, chatUi, (Continuation<? super List<DeskTaskView>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<DeskTaskView> list, ChatUi chatUi, Continuation<? super List<DeskTaskView>> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.L$0 = list;
                return anonymousClass3.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (List) this.L$0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object follow(String str, boolean z, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(str, z, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
