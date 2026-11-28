package com.wangzan101.mika.voicecall.ui;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.frontdesk.DeskPersona;
import com.wangzan101.mika.frontdesk.DeskRegistry;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001B\u0088\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\b\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u000b\u0012(\u0010\u0019\u001a$\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a\u0012*\b\u0002\u0010\u001d\u001a$\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a\u0012\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00100\u000b\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\b\u0012\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001c0\u000b\u0012#\b\u0002\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001c0\u000b\u0012 \b\u0002\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170)0\u000b\u00128\b\u0002\u0010*\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u001c0+\u0012\u0016\b\u0002\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0014\b\u0002\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0/0\u000f\u0012\u001e\b\u0002\u00100\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\u000f0\u000b¢\u0006\u0004\b2\u00103R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010:R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010<R#\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u000b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010<R5\u0010\u0019\u001a$\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a¢\u0006\n\n\u0002\u0010G\u001a\u0004\bE\u0010FR5\u0010\u001d\u001a$\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a¢\u0006\n\n\u0002\u0010G\u001a\u0004\bH\u0010FR\u001d\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\bI\u0010<R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\b¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010:R\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\bK\u0010<R,\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001c0\u000b¢\u0006\b\n\u0000\u001a\u0004\bL\u0010<R)\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170)0\u000b¢\u0006\b\n\u0000\u001a\u0004\bM\u0010<RA\u0010*\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\f¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u001c0+¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u001f\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bP\u0010<R\u001d\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0/0\u000f¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010>R'\u00100\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\bR\u0010<¨\u0006S"}, d2 = {"Lcom/wangzan101/mika/voicecall/ui/VoiceCallDeps;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "appScope", Scopes.PROFILE, "Lkotlin/Function0;", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "credentials", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "foregroundResumed", "Lkotlinx/coroutines/flow/StateFlow;", "", "desks", "Lcom/wangzan101/mika/frontdesk/DeskRegistry;", TerminalActivity.EXTRA_CONVERSATION, "newConversation", "deskParent", "turns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "appendTurn", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "recordCall", "Lcom/wangzan101/mika/chat/ConversationCall;", "attachService", "Lcom/wangzan101/mika/voicecall/VoiceCallSession;", "persona", "Lcom/wangzan101/mika/core/frontdesk/DeskPersona;", "openConversation", "openRun", "Lkotlin/ParameterName;", "name", "runId", "calls", "Lkotlinx/coroutines/flow/Flow;", "openCallRecord", "Lkotlin/Function2;", "callId", "liveRun", "screens", "", "frames", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/flow/StateFlow;Lcom/wangzan101/mika/frontdesk/DeskRegistry;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function1;)V", "getContext", "()Landroid/content/Context;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "getAppScope", "getProfile", "()Lkotlin/jvm/functions/Function0;", "getCredentials", "()Lkotlin/jvm/functions/Function1;", "getForegroundResumed", "()Lkotlinx/coroutines/flow/StateFlow;", "getDesks", "()Lcom/wangzan101/mika/frontdesk/DeskRegistry;", "getConversationId", "getNewConversation", "getDeskParent", "getTurns", "getAppendTurn", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "getRecordCall", "getAttachService", "getPersona", "getOpenConversation", "getOpenRun", "getCalls", "getOpenCallRecord", "()Lkotlin/jvm/functions/Function2;", "getLiveRun", "getScreens", "getFrames", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallDeps {
    public static final int $stable = 8;
    private final CoroutineScope appScope;
    private final Function3<String, Turn, Continuation<? super Unit>, Object> appendTurn;
    private final Function1<VoiceCallSession, Boolean> attachService;
    private final Function1<String, Flow<List<ConversationCall>>> calls;
    private final Context context;
    private final Function0<String> conversationId;
    private final Function1<String, VolcRealtimeCredentials> credentials;
    private final Function1<String, String> deskParent;
    private final DeskRegistry desks;
    private final StateFlow<Boolean> foregroundResumed;
    private final Function1<String, StateFlow<Bitmap>> frames;
    private final Function1<String, String> liveRun;
    private final Function0<String> newConversation;
    private final Function2<String, String, Unit> openCallRecord;
    private final Function1<String, Unit> openConversation;
    private final Function1<String, Unit> openRun;
    private final Function0<DeskPersona> persona;
    private final Function0<CallVoiceProfile> profile;
    private final Function3<String, ConversationCall, Continuation<? super Unit>, Object> recordCall;
    private final CoroutineScope scope;
    private final StateFlow<Set<String>> screens;
    private final Function1<String, List<Turn>> turns;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCallDeps(Context context, CoroutineScope scope, CoroutineScope appScope, Function0<CallVoiceProfile> profile, Function1<? super String, VolcRealtimeCredentials> credentials, StateFlow<Boolean> foregroundResumed, DeskRegistry desks, Function0<String> conversationId, Function0<String> newConversation, Function1<? super String, String> deskParent, Function1<? super String, ? extends List<Turn>> turns, Function3<? super String, ? super Turn, ? super Continuation<? super Unit>, ? extends Object> appendTurn, Function3<? super String, ? super ConversationCall, ? super Continuation<? super Unit>, ? extends Object> recordCall, Function1<? super VoiceCallSession, Boolean> attachService, Function0<DeskPersona> persona, Function1<? super String, Unit> openConversation, Function1<? super String, Unit> openRun, Function1<? super String, ? extends Flow<? extends List<ConversationCall>>> calls, Function2<? super String, ? super String, Unit> openCallRecord, Function1<? super String, String> liveRun, StateFlow<? extends Set<String>> screens, Function1<? super String, ? extends StateFlow<Bitmap>> frames) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(appScope, "appScope");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        Intrinsics.checkNotNullParameter(foregroundResumed, "foregroundResumed");
        Intrinsics.checkNotNullParameter(desks, "desks");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(newConversation, "newConversation");
        Intrinsics.checkNotNullParameter(deskParent, "deskParent");
        Intrinsics.checkNotNullParameter(turns, "turns");
        Intrinsics.checkNotNullParameter(appendTurn, "appendTurn");
        Intrinsics.checkNotNullParameter(recordCall, "recordCall");
        Intrinsics.checkNotNullParameter(attachService, "attachService");
        Intrinsics.checkNotNullParameter(persona, "persona");
        Intrinsics.checkNotNullParameter(openConversation, "openConversation");
        Intrinsics.checkNotNullParameter(openRun, "openRun");
        Intrinsics.checkNotNullParameter(calls, "calls");
        Intrinsics.checkNotNullParameter(openCallRecord, "openCallRecord");
        Intrinsics.checkNotNullParameter(liveRun, "liveRun");
        Intrinsics.checkNotNullParameter(screens, "screens");
        Intrinsics.checkNotNullParameter(frames, "frames");
        this.context = context;
        this.scope = scope;
        this.appScope = appScope;
        this.profile = profile;
        this.credentials = credentials;
        this.foregroundResumed = foregroundResumed;
        this.desks = desks;
        this.conversationId = conversationId;
        this.newConversation = newConversation;
        this.deskParent = deskParent;
        this.turns = turns;
        this.appendTurn = appendTurn;
        this.recordCall = recordCall;
        this.attachService = attachService;
        this.persona = persona;
        this.openConversation = openConversation;
        this.openRun = openRun;
        this.calls = calls;
        this.openCallRecord = openCallRecord;
        this.liveRun = liveRun;
        this.screens = screens;
        this.frames = frames;
    }

    public final Context getContext() {
        return this.context;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final CoroutineScope getAppScope() {
        return this.appScope;
    }

    public final Function0<CallVoiceProfile> getProfile() {
        return this.profile;
    }

    public final Function1<String, VolcRealtimeCredentials> getCredentials() {
        return this.credentials;
    }

    public final StateFlow<Boolean> getForegroundResumed() {
        return this.foregroundResumed;
    }

    public final DeskRegistry getDesks() {
        return this.desks;
    }

    public final Function0<String> getConversationId() {
        return this.conversationId;
    }

    public final Function0<String> getNewConversation() {
        return this.newConversation;
    }

    public /* synthetic */ VoiceCallDeps(Context context, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, Function0 function0, Function1 function1, StateFlow stateFlow, DeskRegistry deskRegistry, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function3 function6, Function3 function7, Function1 function8, Function0 function9, Function1 function10, Function1 function11, Function1 function12, Function2 function13, Function1 function14, StateFlow stateFlow2, Function1 function15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, coroutineScope, coroutineScope2, function0, function1, stateFlow, deskRegistry, function2, function3, (i & 512) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function4, function5, function6, (i & 4096) != 0 ? new AnonymousClass2(null) : function7, function8, (i & 16384) != 0 ? new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceCallDeps._init_$lambda$0();
            }
        } : function9, (32768 & i) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCallDeps._init_$lambda$1((String) obj);
            }
        } : function10, (65536 & i) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCallDeps._init_$lambda$2((String) obj);
            }
        } : function11, (131072 & i) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCallDeps._init_$lambda$3((String) obj);
            }
        } : function12, (262144 & i) != 0 ? new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VoiceCallDeps._init_$lambda$4((String) obj, (String) obj2);
            }
        } : function13, (524288 & i) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps.8
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function14, (1048576 & i) != 0 ? StateFlowKt.MutableStateFlow(SetsKt.emptySet()) : stateFlow2, (i & 2097152) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallDeps.9
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function15);
    }

    public final Function1<String, String> getDeskParent() {
        return this.deskParent;
    }

    public final Function1<String, List<Turn>> getTurns() {
        return this.turns;
    }

    public final Function3<String, Turn, Continuation<? super Unit>, Object> getAppendTurn() {
        return this.appendTurn;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.ui.VoiceCallDeps$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "", "Lcom/wangzan101/mika/chat/ConversationCall;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallDeps$2", f = "VoiceCallController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<String, ConversationCall, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, ConversationCall conversationCall, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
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

    public final Function3<String, ConversationCall, Continuation<? super Unit>, Object> getRecordCall() {
        return this.recordCall;
    }

    public final Function1<VoiceCallSession, Boolean> getAttachService() {
        return this.attachService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeskPersona _init_$lambda$0() {
        return new DeskPersona(null, null, 3, null);
    }

    public final Function0<DeskPersona> getPersona() {
        return this.persona;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getOpenConversation() {
        return this.openConversation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<String, Unit> getOpenRun() {
        return this.openRun;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Flow _init_$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FlowKt.flowOf(CollectionsKt.emptyList());
    }

    public final Function1<String, Flow<List<ConversationCall>>> getCalls() {
        return this.calls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<String, String, Unit> getOpenCallRecord() {
        return this.openCallRecord;
    }

    public final Function1<String, String> getLiveRun() {
        return this.liveRun;
    }

    public final StateFlow<Set<String>> getScreens() {
        return this.screens;
    }

    public final Function1<String, StateFlow<Bitmap>> getFrames() {
        return this.frames;
    }
}
