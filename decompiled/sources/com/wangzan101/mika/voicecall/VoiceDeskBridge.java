package com.wangzan101.mika.voicecall;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.frontdesk.DeskReport;
import com.wangzan101.mika.core.frontdesk.DeskSurface;
import com.wangzan101.mika.core.frontdesk.DeskToolExecutor;
import com.wangzan101.mika.core.frontdesk.DeskTools;
import com.wangzan101.mika.core.frontdesk.FrontDesk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: VoiceDeskBridge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0004\b\u000f\u0010\u0010J\n\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013J\u001c\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0086@¢\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceDeskBridge;", "Lcom/wangzan101/mika/core/frontdesk/DeskSurface;", DeskTurn.STATUS, "Lcom/wangzan101/mika/core/frontdesk/FrontDesk;", "executor", "Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;", "session", "Lkotlin/Function0;", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "copy", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "", "onSpoken", "", "<init>", "(Lcom/wangzan101/mika/core/frontdesk/FrontDesk;Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", HelperHandoff.METHOD_ATTACH, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "attachWhileLive", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFunctionCall", "Lkotlinx/serialization/json/JsonObject;", "callId", "name", "args", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchTyped", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliver", "", "report", "(Lcom/wangzan101/mika/core/frontdesk/DeskReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceDeskBridge implements DeskSurface {
    private static final JsonObject WORDS_TOO_LONG;
    private final Function1<DeskReport, String> copy;
    private final FrontDesk desk;
    private final DeskToolExecutor executor;
    private final Function1<String, Unit> onSpoken;
    private final Function0<CallRealtimeSession> session;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceDeskBridge$attachWhileLive$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceDeskBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceDeskBridge", f = "VoiceDeskBridge.kt", i = {0}, l = {44}, m = "attachWhileLive", n = {"handle"}, s = {"L$0"})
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
            return VoiceDeskBridge.this.attachWhileLive(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceDeskBridge$deliver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceDeskBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceDeskBridge", f = "VoiceDeskBridge.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "deliver", n = {}, s = {})
    static final class C18731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18731(Continuation<? super C18731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceDeskBridge.this.deliver(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceDeskBridge$onFunctionCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceDeskBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceDeskBridge", f = "VoiceDeskBridge.kt", i = {0}, l = {59}, m = "onFunctionCall", n = {"callId"}, s = {"L$0"})
    static final class C18741 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18741(Continuation<? super C18741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceDeskBridge.this.onFunctionCall(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceDeskBridge(FrontDesk desk, DeskToolExecutor executor, Function0<? extends CallRealtimeSession> session, Function1<? super DeskReport, String> copy, Function1<? super String, Unit> onSpoken) {
        Intrinsics.checkNotNullParameter(desk, "desk");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(copy, "copy");
        Intrinsics.checkNotNullParameter(onSpoken, "onSpoken");
        this.desk = desk;
        this.executor = executor;
        this.session = session;
        this.copy = copy;
        this.onSpoken = onSpoken;
    }

    public /* synthetic */ VoiceDeskBridge(FrontDesk frontDesk, DeskToolExecutor deskToolExecutor, Function0 function0, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(frontDesk, deskToolExecutor, function0, function1, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.VoiceDeskBridge$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceDeskBridge._init_$lambda$0((String) obj);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final AutoCloseable attach() {
        return this.desk.attach(this);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object attachWhileLive(StateFlow<? extends VoiceCallState> stateFlow, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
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
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                autoCloseable2 = (AutoCloseable) objectRef.element;
                if (autoCloseable2 != null) {
                    autoCloseable2.close();
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                autoCloseable = (AutoCloseable) objectRef.element;
                if (autoCloseable != null) {
                    autoCloseable.close();
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            Flow flowTakeWhile = FlowKt.takeWhile(stateFlow, new AnonymousClass2(null));
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wangzan101.mika.voicecall.VoiceDeskBridge.attachWhileLive.3
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                    return emit((VoiceCallState) obj2, (Continuation<? super Unit>) continuation2);
                }

                public final Object emit(VoiceCallState voiceCallState, Continuation<? super Unit> continuation2) throws Exception {
                    if (voiceCallState instanceof VoiceCallState.Failed) {
                        AutoCloseable autoCloseable3 = objectRef2.element;
                        if (autoCloseable3 != null) {
                            autoCloseable3.close();
                        }
                        objectRef2.element = null;
                    } else if (objectRef2.element == null) {
                        objectRef2.element = (T) this.attach();
                    }
                    return Unit.INSTANCE;
                }
            };
            anonymousClass1.L$0 = objectRef2;
            anonymousClass1.label = 1;
            if (flowTakeWhile.collect(flowCollector, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            autoCloseable2 = (AutoCloseable) objectRef.element;
            if (autoCloseable2 != null) {
                autoCloseable2.close();
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            objectRef = objectRef2;
            autoCloseable = (AutoCloseable) objectRef.element;
            if (autoCloseable != null) {
                autoCloseable.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceDeskBridge$attachWhileLive$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceDeskBridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/voicecall/VoiceCallState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceDeskBridge$attachWhileLive$2", f = "VoiceDeskBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<VoiceCallState, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VoiceCallState voiceCallState, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(voiceCallState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!(((VoiceCallState) this.L$0) instanceof VoiceCallState.Ended));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onFunctionCall(String str, String str2, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        C18741 c18741;
        if (continuation instanceof C18741) {
            c18741 = (C18741) continuation;
            if ((c18741.label & Integer.MIN_VALUE) != 0) {
                c18741.label -= Integer.MIN_VALUE;
            } else {
                c18741 = new C18741(continuation);
            }
        } else {
            c18741 = new C18741(continuation);
        }
        Object objExecute = c18741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18741.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objExecute);
            c18741.L$0 = str;
            c18741.label = 1;
            objExecute = execute(str2, jsonObject, c18741);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c18741.L$0;
            ResultKt.throwOnFailure(objExecute);
        }
        JsonObject jsonObject2 = (JsonObject) objExecute;
        CallRealtimeSession callRealtimeSessionInvoke = this.session.invoke();
        if (callRealtimeSessionInvoke != null) {
            Boxing.boxBoolean(callRealtimeSessionInvoke.sendToolResult(str, jsonObject2));
        }
        return jsonObject2;
    }

    public final Object execute(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        Object obj = jsonObject.get("words");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        if (content != null && content.length() > 4096) {
            return WORDS_TOO_LONG;
        }
        JsonObject jsonObject2 = jsonObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject2.size()));
        Iterator<T> it = jsonObject2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str2 = (String) entry.getKey();
            JsonPrimitive JsonPrimitive = (JsonElement) entry.getValue();
            if (!Intrinsics.areEqual(str2, "words") && (JsonPrimitive instanceof JsonPrimitive)) {
                JsonPrimitive jsonPrimitive2 = (JsonPrimitive) JsonPrimitive;
                if (jsonPrimitive2.getIsString()) {
                    JsonPrimitive = JsonElementKt.JsonPrimitive(StringsKt.take(jsonPrimitive2.getContent(), 256));
                }
            }
            linkedHashMap.put(key, JsonPrimitive);
        }
        return this.executor.execute(str, new JsonObject(linkedHashMap), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.frontdesk.DeskSurface
    public Object deliver(DeskReport deskReport, Continuation<? super Boolean> continuation) {
        C18731 c18731;
        if (continuation instanceof C18731) {
            c18731 = (C18731) continuation;
            if ((c18731.label & Integer.MIN_VALUE) != 0) {
                c18731.label -= Integer.MIN_VALUE;
            } else {
                c18731 = new C18731(continuation);
            }
        } else {
            c18731 = new C18731(continuation);
        }
        Object objAwait = c18731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18731.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwait);
            CallRealtimeSession callRealtimeSessionInvoke = this.session.invoke();
            if (callRealtimeSessionInvoke == null) {
                return Boxing.boxBoolean(false);
            }
            String strInvoke = this.copy.invoke(deskReport);
            if (StringsKt.isBlank(strInvoke)) {
                return Boxing.boxBoolean(true);
            }
            String str = strInvoke;
            final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            if (!callRealtimeSessionInvoke.sendNotice(str, new Function1() { // from class: com.wangzan101.mika.voicecall.VoiceDeskBridge$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceDeskBridge.deliver$lambda$4(completableDeferredCompletableDeferred$default, ((Boolean) obj).booleanValue());
                }
            })) {
                return Boxing.boxBoolean(false);
            }
            this.onSpoken.invoke(str);
            c18731.label = 1;
            objAwait = completableDeferredCompletableDeferred$default.await(c18731);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        if (!((Boolean) objAwait).booleanValue()) {
            throw new CancellationException("notice cut off");
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deliver$lambda$4(CompletableDeferred completableDeferred, boolean z) {
        completableDeferred.complete(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: VoiceDeskBridge.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceDeskBridge$Companion;", "", "<init>", "()V", "WORDS_TOO_LONG", "Lkotlinx/serialization/json/JsonObject;", "getWORDS_TOO_LONG", "()Lkotlinx/serialization/json/JsonObject;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JsonObject getWORDS_TOO_LONG() {
            return VoiceDeskBridge.WORDS_TOO_LONG;
        }
    }

    public final Object dispatchTyped(String str, Continuation<? super JsonObject> continuation) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "words", str);
        Unit unit = Unit.INSTANCE;
        return execute(DeskTools.DISPATCH, jsonObjectBuilder.build(), continuation);
    }

    static {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, "rejected");
        JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, "words_too_long");
        WORDS_TOO_LONG = jsonObjectBuilder.build();
    }
}
