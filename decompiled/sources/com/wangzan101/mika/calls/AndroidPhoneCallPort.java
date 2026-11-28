package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.calls.PhoneCallPort;
import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.calls.PhoneCallTask;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.task.TaskService;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: AndroidPhoneCallPort.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002J4\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0018\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/calls/AndroidPhoneCallPort;", "Lcom/wangzan101/mika/core/calls/PhoneCallPort;", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "<init>", "(Lcom/wangzan101/mika/calls/CallRuntime;)V", "state", "Lkotlinx/serialization/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", "result", "Lcom/wangzan101/mika/calls/CallActionResult;", "dial", "number", "", "simId", "task", "Lcom/wangzan101/mika/core/calls/PhoneCallTask;", "ownerConversationId", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/calls/PhoneCallTask;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TaskService.EXTRA_ANSWER, "callId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ConversationCall.END_HANGUP, "takeover", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidPhoneCallPort implements PhoneCallPort {
    public static final int $stable = 8;
    private final CallRuntime runtime;

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.AndroidPhoneCallPort$answer$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidPhoneCallPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.AndroidPhoneCallPort", f = "AndroidPhoneCallPort.kt", i = {}, l = {54}, m = TaskService.EXTRA_ANSWER, n = {}, s = {})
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
            return AndroidPhoneCallPort.this.answer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.AndroidPhoneCallPort$dial$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidPhoneCallPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.AndroidPhoneCallPort", f = "AndroidPhoneCallPort.kt", i = {}, l = {51}, m = "dial", n = {}, s = {})
    static final class C08191 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08191(Continuation<? super C08191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidPhoneCallPort.this.dial(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.AndroidPhoneCallPort$hangup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidPhoneCallPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.AndroidPhoneCallPort", f = "AndroidPhoneCallPort.kt", i = {}, l = {55}, m = ConversationCall.END_HANGUP, n = {}, s = {})
    static final class C08201 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08201(Continuation<? super C08201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidPhoneCallPort.this.hangup(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.AndroidPhoneCallPort$state$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidPhoneCallPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.AndroidPhoneCallPort", f = "AndroidPhoneCallPort.kt", i = {}, l = {10}, m = "state", n = {}, s = {})
    static final class C08211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08211(Continuation<? super C08211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidPhoneCallPort.this.state(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.AndroidPhoneCallPort$takeover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidPhoneCallPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.AndroidPhoneCallPort", f = "AndroidPhoneCallPort.kt", i = {}, l = {CapsuleController.PILL_DP}, m = "takeover", n = {}, s = {})
    static final class C08221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08221(Continuation<? super C08221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidPhoneCallPort.this.takeover(this);
        }
    }

    public AndroidPhoneCallPort(CallRuntime runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.runtime = runtime;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.calls.PhoneCallPort
    public Object state(Continuation<? super JsonObject> continuation) {
        C08211 c08211;
        if (continuation instanceof C08211) {
            c08211 = (C08211) continuation;
            if ((c08211.label & Integer.MIN_VALUE) != 0) {
                c08211.label -= Integer.MIN_VALUE;
            } else {
                c08211 = new C08211(continuation);
            }
        } else {
            c08211 = new C08211(continuation);
        }
        Object obj = c08211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08211.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CallRuntime callRuntime = this.runtime;
            c08211.label = 1;
            if (callRuntime.refresh(c08211) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return snapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit snapshot$lambda$8$lambda$7(CallRuntimeState callRuntimeState, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (CallSim callSim : callRuntimeState.getSimOptions()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", callSim.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "label", callSim.getLabel());
            JsonElementBuildersKt.put(jsonObjectBuilder, "default", Boolean.valueOf(callSim.isDefault()));
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.calls.PhoneCallPort
    public Object dial(String str, String str2, PhoneCallTask phoneCallTask, String str3, Continuation<? super JsonObject> continuation) {
        C08191 c08191;
        if (continuation instanceof C08191) {
            c08191 = (C08191) continuation;
            if ((c08191.label & Integer.MIN_VALUE) != 0) {
                c08191.label -= Integer.MIN_VALUE;
            } else {
                c08191 = new C08191(continuation);
            }
        } else {
            c08191 = new C08191(continuation);
        }
        C08191 c08192 = c08191;
        Object objDial = c08192.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08192.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDial);
            CallRuntime callRuntime = this.runtime;
            CallTaskBrief callTaskBrief = phoneCallTask != null ? new CallTaskBrief(phoneCallTask.getGoal(), phoneCallTask.getQuestions(), phoneCallTask.getContext(), phoneCallTask.getConstraints()) : null;
            c08192.L$0 = this;
            c08192.label = 1;
            objDial = CallControlOpsKt.dial(callRuntime, str, str2, callTaskBrief, str3, c08192);
            if (objDial == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AndroidPhoneCallPort) c08192.L$0;
            ResultKt.throwOnFailure(objDial);
        }
        return this.result((CallActionResult) objDial);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.calls.PhoneCallPort
    public Object answer(String str, Continuation<? super JsonObject> continuation) {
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
        Object objAnswer = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAnswer);
            CallRuntime callRuntime = this.runtime;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objAnswer = CallControlOpsKt.answer(callRuntime, str, anonymousClass1);
            if (objAnswer == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AndroidPhoneCallPort) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAnswer);
        }
        return this.result((CallActionResult) objAnswer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.calls.PhoneCallPort
    public Object hangup(String str, Continuation<? super JsonObject> continuation) {
        C08201 c08201;
        if (continuation instanceof C08201) {
            c08201 = (C08201) continuation;
            if ((c08201.label & Integer.MIN_VALUE) != 0) {
                c08201.label -= Integer.MIN_VALUE;
            } else {
                c08201 = new C08201(continuation);
            }
        } else {
            c08201 = new C08201(continuation);
        }
        Object objHangup = c08201.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08201.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objHangup);
            CallRuntime callRuntime = this.runtime;
            c08201.L$0 = this;
            c08201.label = 1;
            objHangup = CallControlOpsKt.hangup(callRuntime, str, c08201);
            if (objHangup == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AndroidPhoneCallPort) c08201.L$0;
            ResultKt.throwOnFailure(objHangup);
        }
        return this.result((CallActionResult) objHangup);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.calls.PhoneCallPort
    public Object takeover(Continuation<? super JsonObject> continuation) {
        C08221 c08221;
        if (continuation instanceof C08221) {
            c08221 = (C08221) continuation;
            if ((c08221.label & Integer.MIN_VALUE) != 0) {
                c08221.label -= Integer.MIN_VALUE;
            } else {
                c08221 = new C08221(continuation);
            }
        } else {
            c08221 = new C08221(continuation);
        }
        Object objTakeover = c08221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08221.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTakeover);
            CallRuntime callRuntime = this.runtime;
            c08221.L$0 = this;
            c08221.label = 1;
            objTakeover = CallControlOpsKt.takeover(callRuntime, c08221);
            if (objTakeover == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (AndroidPhoneCallPort) c08221.L$0;
            ResultKt.throwOnFailure(objTakeover);
        }
        return this.result((CallActionResult) objTakeover);
    }

    private final JsonObject snapshot() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        CallConfig value = this.runtime.getSettings().getState().getValue();
        final CallRuntimeState value2 = this.runtime.getState().getValue();
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(value.getEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "prepared", Boolean.valueOf(value2.getPrepared()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "audio_ready", Boolean.valueOf(value2.getAudioReady()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "audio_verified", Boolean.valueOf(value.getAudioVerified()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "helper_connected", Boolean.valueOf(value2.getShellConnected()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "notifications_available", Boolean.valueOf(value2.getNotificationsAvailable()));
        String audioDetail = value2.getAudioDetail();
        if (audioDetail != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "audio_detail", audioDetail);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "credentials_configured", Boolean.valueOf(value.getCredentialsConfigured()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "voice_profile_id", value.getActiveVoiceProfileId());
        JsonElementBuildersKt.put(jsonObjectBuilder, "voice_profile_name", CallVoiceOpsKt.activeVoiceProfile(this.runtime).getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "voice_connection_tested", Boolean.valueOf(CallVoiceOpsKt.activeVoiceProfile(this.runtime).getConnectionTested()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "service_ready", Boolean.valueOf(value2.getServiceReady()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "manual_ready", Boolean.valueOf(value2.getManualReady()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "dial_ready", Boolean.valueOf(value2.getDialReady()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "auto_answer_ready", Boolean.valueOf(value2.getAutoAnswerReady()));
        String lowerCase = value2.getPhase().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        JsonElementBuildersKt.put(jsonObjectBuilder, "phase", lowerCase);
        JsonElementBuildersKt.put(jsonObjectBuilder, "ai_active", Boolean.valueOf(value2.getAiActive()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "auto_answer", Boolean.valueOf(value.getAutoAnswer()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "auto_answer_pending", Boolean.valueOf(value2.getPendingAutoAnswer()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "max_call_seconds", Integer.valueOf(value.getMaxCallSeconds()));
        CallDirection direction = value2.getDirection();
        if (direction != null) {
            String lowerCase2 = direction.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            JsonElementBuildersKt.put(jsonObjectBuilder, "direction", lowerCase2);
        }
        String callId = value2.getCallId();
        if (callId != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, PhoneCallPortKt.CALL_ID_FIELD, callId);
        }
        String number = value2.getNumber();
        if (number != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "number", number);
        }
        String detail = value2.getDetail();
        if (detail != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "detail", detail);
        }
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "sims", new Function1() { // from class: com.wangzan101.mika.calls.AndroidPhoneCallPort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidPhoneCallPort.snapshot$lambda$8$lambda$7(value2, (JsonArrayBuilder) obj);
            }
        });
        return jsonObjectBuilder.build();
    }

    private final JsonObject result(CallActionResult result) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boolean.valueOf(result.getOk()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", result.getMessage());
        jsonObjectBuilder.put(NotificationCompat.CATEGORY_CALL, snapshot());
        return jsonObjectBuilder.build();
    }
}
