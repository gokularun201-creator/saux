package com.wangzan101.mika.calls;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.R;
import com.wangzan101.mika.voice.cascade.CallUse;
import com.wangzan101.mika.voice.model.CallEngine;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.RealtimeSelectionController;
import com.wangzan101.mika.voice.model.VoiceErrorCategory;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CallVoiceOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0080@¢\u0006\u0002\u0010\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u0004*\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\u0002H\u0000\u001a\u001a\u0010\u000b\u001a\u00020\f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000f\u001a&\u0010\u0010\u001a\u00020\f*\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0014\u001a:\u0010\u0015\u001a\u00020\f*\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001b\u001a&\u0010\u001c\u001a\u00020\f*\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0086@¢\u0006\u0002\u0010 \u001a\u001a\u0010!\u001a\u00020\f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000f\u001a\u001a\u0010\"\u001a\u00020\f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000f\u001a\u001a\u0010#\u001a\u00020\f*\u00020\u00022\u0006\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&¨\u0006'"}, d2 = {"activeVoiceProfile", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "Lcom/wangzan101/mika/calls/CallRuntime;", "loadVoiceProfiles", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncRealtimeState", "mode", "Lcom/wangzan101/mika/calls/CallAudioMode;", "realtimeProvider", "Lcom/wangzan101/mika/calls/CallRealtimeProvider;", "selectVoiceProfile", "Lcom/wangzan101/mika/calls/CallActionResult;", "id", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectCallVoice", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "speaker", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectPhoneVoice", "engine", "Lcom/wangzan101/mika/voice/model/CallEngine;", "stt", "tts", "ttsVoice", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/voice/model/CallEngine;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/voice/model/VoiceModelRef;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveVoiceProfile", Scopes.PROFILE, "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallVoiceProfile;Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteVoiceProfile", "testVoiceProfile", "setAudioVerified", "verified", "", "(Lcom/wangzan101/mika/calls/CallRuntime;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallVoiceOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$loadVoiceProfiles$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt", f = "CallVoiceOps.kt", i = {0}, l = {45}, m = "loadVoiceProfiles", n = {"$this$loadVoiceProfiles"}, s = {"L$0"})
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
            return CallVoiceOpsKt.loadVoiceProfiles(null, this);
        }
    }

    public static final CallVoiceProfile activeVoiceProfile(CallRuntime callRuntime) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        CallConfig value = callRuntime.getSettings().getState().getValue();
        if (callRuntime.getStandardCalls$app_release()) {
            boolean z = callRuntime.getCascade$app_release().blocker(CallUse.Phone) == null;
            return new CallVoiceProfile("standard", "standard", (CallVoiceProtocol) null, (String) null, (String) null, (String) null, z, z, (Set) null, 316, (DefaultConstructorMarker) null);
        }
        if (callRuntime.getRealtimeController$app_release().getMigrated()) {
            VoiceModelRef voiceModelRefCallCurrent = callRuntime.getRealtimeController$app_release().callCurrent();
            if (voiceModelRefCallCurrent != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(callRuntime.getRealtimeController$app_release().callProfile());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                    objM9749constructorimpl = new CallVoiceProfile(voiceModelRefCallCurrent.getModelId(), voiceModelRefCallCurrent.getModelId(), (CallVoiceProtocol) null, (String) null, (String) null, (String) null, false, false, (Set) null, 316, (DefaultConstructorMarker) null);
                }
                return (CallVoiceProfile) objM9749constructorimpl;
            }
            String activeVoiceProfileId = value.getActiveVoiceProfileId();
            String string = callRuntime.getApp().getString(R.string.calls_voice_default_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new CallVoiceProfile(activeVoiceProfileId, string, (CallVoiceProtocol) null, (String) null, (String) null, (String) null, false, false, (Set) null, 316, (DefaultConstructorMarker) null);
        }
        CallVoiceProfile callVoiceProfile = callRuntime.getVoiceProfiles().get(value.getActiveVoiceProfileId());
        if (callVoiceProfile != null) {
            return callVoiceProfile;
        }
        String activeVoiceProfileId2 = value.getActiveVoiceProfileId();
        String string2 = callRuntime.getApp().getString(R.string.calls_voice_default_name);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new CallVoiceProfile(activeVoiceProfileId2, string2, (CallVoiceProtocol) null, (String) null, (String) null, value.getSpeaker(), value.getCredentialsConfigured(), value.getCredentialsConfigured(), (Set) null, 284, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object loadVoiceProfiles(CallRuntime callRuntime, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        CallRuntime callRuntime2 = callRuntime;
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
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (callRuntime.getRealtimeController$app_release().getMigrated()) {
                syncRealtimeState$default(callRuntime2, null, 1, null);
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            CallVoiceOpsKt$loadVoiceProfiles$migrated$1 callVoiceOpsKt$loadVoiceProfiles$migrated$1 = new CallVoiceOpsKt$loadVoiceProfiles$migrated$1(callRuntime2, null);
            anonymousClass1.L$0 = callRuntime2;
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, callVoiceOpsKt$loadVoiceProfiles$migrated$1, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            callRuntime2 = (CallRuntime) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        if (!((Boolean) objWithContext).booleanValue()) {
            return Unit.INSTANCE;
        }
        CallConfig value = callRuntime2.getSettings().getState().getValue();
        CallVoiceProfile callVoiceProfile = callRuntime2.getVoiceProfiles().get(value.getActiveVoiceProfileId());
        CallConfig callConfigCopy = value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : false, (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : callVoiceProfile != null && CallVoiceProfileStore.isAudioVerified$default(callRuntime2.getVoiceProfiles(), callVoiceProfile.getId(), value.getAudioMode(), null, 4, null), (393215 & 128) != 0 ? value.credentialsConfigured : callVoiceProfile != null && callVoiceProfile.getCredentialsConfigured(), (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null);
        if (!Intrinsics.areEqual(callConfigCopy, value)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(callRuntime2.getSettings().save(callConfigCopy));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void syncRealtimeState$default(CallRuntime callRuntime, CallAudioMode callAudioMode, int i, Object obj) {
        if ((i & 1) != 0) {
            callAudioMode = callRuntime.getSettings().getState().getValue().getAudioMode();
        }
        syncRealtimeState(callRuntime, callAudioMode);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    public static final void syncRealtimeState(CallRuntime callRuntime, CallAudioMode mode) {
        boolean zBooleanValue;
        boolean z;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        VoiceModelRef voiceModelRefCallVoiceRef$app_release = callRuntime.callVoiceRef$app_release();
        try {
            Result.Companion companion = Result.INSTANCE;
            synchronized (callRuntime.getSettings()) {
                CallSettings settings = callRuntime.getSettings();
                if (callRuntime.getStandardCalls$app_release()) {
                    if (callRuntime.getCascade$app_release().blocker(CallUse.Phone) == null) {
                        zBooleanValue = true;
                        z = zBooleanValue;
                    } else {
                        z = false;
                    }
                } else if (voiceModelRefCallVoiceRef$app_release != null) {
                    zBooleanValue = Boolean.valueOf(callRuntime.getRealtimeController$app_release().credentialsConfigured(voiceModelRefCallVoiceRef$app_release)).booleanValue();
                    z = zBooleanValue;
                } else {
                    z = false;
                }
                settings.mirrorRealtimeState$app_release(z, voiceModelRefCallVoiceRef$app_release != null ? RealtimeSelectionController.isAudioVerified$default(callRuntime.getRealtimeController$app_release(), voiceModelRefCallVoiceRef$app_release, mode, null, 4, null) : false);
                Unit unit = Unit.INSTANCE;
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final CallRealtimeProvider realtimeProvider(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        return callRuntime.getRealtimeController$app_release().getMigrated() ? callRuntime.getRealtimeController$app_release().callProvider() : new ProfileRealtimeProvider();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$selectVoiceProfile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$selectVoiceProfile$2", f = "CallVoiceOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08592 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ CallRuntime $this_selectVoiceProfile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08592(CallRuntime callRuntime, String str, Continuation<? super C08592> continuation) {
            super(1, continuation);
            this.$this_selectVoiceProfile = callRuntime;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08592(this.$this_selectVoiceProfile, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08592) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$this_selectVoiceProfile.getWork() != null || this.$this_selectVoiceProfile.getLockedDial() != null) {
                return this.$this_selectVoiceProfile.fail$app_release("请先结束当前通话或锁屏拨出安排");
            }
            if (this.$this_selectVoiceProfile.getRealtimeController$app_release().getMigrated()) {
                CallVoiceProfile callVoiceProfile = this.$this_selectVoiceProfile.getVoiceProfiles().get(this.$id);
                if (callVoiceProfile == null) {
                    return this.$this_selectVoiceProfile.fail$app_release("实时语音配置不存在");
                }
                VoiceModelRef voiceModelRefLegacyProfileRef = RealtimeSelectionController.INSTANCE.legacyProfileRef(this.$id, callVoiceProfile.getModel());
                this.$this_selectVoiceProfile.getRealtimeController$app_release().select(voiceModelRefLegacyProfileRef);
                CallConfig value = this.$this_selectVoiceProfile.getSettings().getState().getValue();
                this.$this_selectVoiceProfile.getSettings().save(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : false, (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : RealtimeSelectionController.isAudioVerified$default(this.$this_selectVoiceProfile.getRealtimeController$app_release(), voiceModelRefLegacyProfileRef, value.getAudioMode(), null, 4, null), (393215 & 128) != 0 ? value.credentialsConfigured : this.$this_selectVoiceProfile.getRealtimeController$app_release().credentialsConfigured(voiceModelRefLegacyProfileRef), (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
                CallStateOpsKt.publish(this.$this_selectVoiceProfile);
                return this.$this_selectVoiceProfile.ok$app_release("已选择" + callVoiceProfile.getName() + "，自动接听需要重新开启");
            }
            CallVoiceProfile callVoiceProfile2 = this.$this_selectVoiceProfile.getVoiceProfiles().get(this.$id);
            if (callVoiceProfile2 == null) {
                return this.$this_selectVoiceProfile.fail$app_release("实时语音配置不存在");
            }
            CallSettings settings = this.$this_selectVoiceProfile.getSettings();
            CallConfig value2 = this.$this_selectVoiceProfile.getSettings().getState().getValue();
            String id = callVoiceProfile2.getId();
            settings.save(value2.copy((393215 & 1) != 0 ? value2.enabled : false, (393215 & 2) != 0 ? value2.autoAnswer : false, (393215 & 4) != 0 ? value2.incomingScope : null, (393215 & 8) != 0 ? value2.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value2.maxCallSeconds : 0, (393215 & 32) != 0 ? value2.audioMode : null, (393215 & 64) != 0 ? value2.audioVerified : CallVoiceProfileStore.isAudioVerified$default(this.$this_selectVoiceProfile.getVoiceProfiles(), callVoiceProfile2.getId(), this.$this_selectVoiceProfile.getSettings().getState().getValue().getAudioMode(), null, 4, null), (393215 & 128) != 0 ? value2.credentialsConfigured : callVoiceProfile2.getCredentialsConfigured(), (393215 & 256) != 0 ? value2.summaryEnabled : false, (393215 & 512) != 0 ? value2.greeting : null, (393215 & 1024) != 0 ? value2.systemPrompt : null, (393215 & 2048) != 0 ? value2.speaker : callVoiceProfile2.getSpeaker(), (393215 & 4096) != 0 ? value2.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value2.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value2.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value2.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value2.activeVoiceProfileId : id, (393215 & 131072) != 0 ? value2.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value2.allowedCallTypes : null));
            CallStateOpsKt.publish(this.$this_selectVoiceProfile);
            return this.$this_selectVoiceProfile.ok$app_release("已选择" + callVoiceProfile2.getName() + "，自动接听需要重新开启");
        }
    }

    public static final Object selectVoiceProfile(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08592(callRuntime, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$selectCallVoice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$selectCallVoice$2", f = "CallVoiceOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08572 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ VoiceModelRef $ref;
        final /* synthetic */ String $speaker;
        final /* synthetic */ CallRuntime $this_selectCallVoice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08572(CallRuntime callRuntime, VoiceModelRef voiceModelRef, String str, Continuation<? super C08572> continuation) {
            super(1, continuation);
            this.$this_selectCallVoice = callRuntime;
            this.$ref = voiceModelRef;
            this.$speaker = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08572(this.$this_selectCallVoice, this.$ref, this.$speaker, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08572) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$this_selectCallVoice.getWork() != null || this.$this_selectCallVoice.getLockedDial() != null) {
                return this.$this_selectCallVoice.fail$app_release("请先结束当前通话或锁屏拨出安排");
            }
            if (!this.$this_selectCallVoice.getRealtimeController$app_release().getMigrated()) {
                return this.$this_selectCallVoice.fail$app_release("实时语音配置尚未迁移");
            }
            VoiceModelRef voiceModelRefCallCurrent = this.$this_selectCallVoice.getRealtimeController$app_release().callCurrent();
            try {
                this.$this_selectCallVoice.getRealtimeController$app_release().selectForCalls(this.$ref, this.$speaker);
                VoiceModelRef voiceModelRefCallCurrent2 = this.$this_selectCallVoice.getRealtimeController$app_release().callCurrent();
                CallConfig value = this.$this_selectCallVoice.getSettings().getState().getValue();
                CallSettings settings = this.$this_selectCallVoice.getSettings();
                boolean zCredentialsConfigured = voiceModelRefCallCurrent2 != null ? this.$this_selectCallVoice.getRealtimeController$app_release().credentialsConfigured(voiceModelRefCallCurrent2) : false;
                settings.save(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : value.getAutoAnswer() && Intrinsics.areEqual(voiceModelRefCallCurrent2, voiceModelRefCallCurrent), (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : voiceModelRefCallCurrent2 != null ? RealtimeSelectionController.isAudioVerified$default(this.$this_selectCallVoice.getRealtimeController$app_release(), voiceModelRefCallCurrent2, value.getAudioMode(), null, 4, null) : false, (393215 & 128) != 0 ? value.credentialsConfigured : zCredentialsConfigured, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
                CallStateOpsKt.publish(this.$this_selectCallVoice);
                return this.$this_selectCallVoice.ok$app_release(Intrinsics.areEqual(voiceModelRefCallCurrent2, voiceModelRefCallCurrent) ? "电话语音已保存" : "电话语音已更换，自动接听需要重新开启");
            } catch (VoiceModelError unused) {
                return this.$this_selectCallVoice.fail$app_release("实时语音模型不存在");
            }
        }
    }

    public static final Object selectCallVoice(CallRuntime callRuntime, VoiceModelRef voiceModelRef, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08572(callRuntime, voiceModelRef, str, null), continuation);
    }

    public static /* synthetic */ Object selectCallVoice$default(CallRuntime callRuntime, VoiceModelRef voiceModelRef, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return selectCallVoice(callRuntime, voiceModelRef, str, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$selectPhoneVoice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$selectPhoneVoice$2", f = "CallVoiceOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08582 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ CallEngine $engine;
        final /* synthetic */ VoiceModelRef $stt;
        final /* synthetic */ CallRuntime $this_selectPhoneVoice;
        final /* synthetic */ VoiceModelRef $tts;
        final /* synthetic */ String $ttsVoice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08582(CallRuntime callRuntime, CallEngine callEngine, VoiceModelRef voiceModelRef, VoiceModelRef voiceModelRef2, String str, Continuation<? super C08582> continuation) {
            super(1, continuation);
            this.$this_selectPhoneVoice = callRuntime;
            this.$engine = callEngine;
            this.$stt = voiceModelRef;
            this.$tts = voiceModelRef2;
            this.$ttsVoice = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08582(this.$this_selectPhoneVoice, this.$engine, this.$stt, this.$tts, this.$ttsVoice, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08582) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$this_selectPhoneVoice.getWork() != null || this.$this_selectPhoneVoice.getLockedDial() != null) {
                return this.$this_selectPhoneVoice.fail$app_release("请先结束当前通话或锁屏拨出安排");
            }
            if (!this.$this_selectPhoneVoice.getRealtimeController$app_release().getMigrated()) {
                return this.$this_selectPhoneVoice.fail$app_release("实时语音配置尚未迁移");
            }
            Pair pair = TuplesKt.to(Boxing.boxBoolean(this.$this_selectPhoneVoice.getStandardCalls$app_release()), this.$this_selectPhoneVoice.callVoiceRef$app_release());
            this.$this_selectPhoneVoice.getRealtimeController$app_release().getCatalog$app_release().setPhoneVoice(this.$engine, this.$stt, this.$tts, this.$ttsVoice);
            if (this.$engine == null && this.$stt == null && this.$tts == null) {
                RealtimeSelectionController.selectForCalls$default(this.$this_selectPhoneVoice.getRealtimeController$app_release(), null, null, 2, null);
            }
            CallVoiceOpsKt.syncRealtimeState$default(this.$this_selectPhoneVoice, null, 1, null);
            boolean zAreEqual = Intrinsics.areEqual(TuplesKt.to(Boxing.boxBoolean(this.$this_selectPhoneVoice.getStandardCalls$app_release()), this.$this_selectPhoneVoice.callVoiceRef$app_release()), pair);
            if (!zAreEqual) {
                CallSettings settings = this.$this_selectPhoneVoice.getSettings();
                CallConfig value = this.$this_selectPhoneVoice.getSettings().getState().getValue();
                settings.save(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : false, (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : false, (393215 & 128) != 0 ? value.credentialsConfigured : false, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
            }
            CallStateOpsKt.publish(this.$this_selectPhoneVoice);
            return this.$this_selectPhoneVoice.ok$app_release(!zAreEqual ? "电话语音已更换，自动接听需要重新开启" : "电话语音已保存");
        }
    }

    public static final Object selectPhoneVoice(CallRuntime callRuntime, CallEngine callEngine, VoiceModelRef voiceModelRef, VoiceModelRef voiceModelRef2, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08582(callRuntime, callEngine, voiceModelRef, voiceModelRef2, str, null), continuation);
    }

    public static /* synthetic */ Object selectPhoneVoice$default(CallRuntime callRuntime, CallEngine callEngine, VoiceModelRef voiceModelRef, VoiceModelRef voiceModelRef2, String str, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            str = "";
        }
        return selectPhoneVoice(callRuntime, callEngine, voiceModelRef, voiceModelRef2, str, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$saveVoiceProfile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$saveVoiceProfile$2", f = "CallVoiceOps.kt", i = {0}, l = {164}, m = "invokeSuspend", n = {"previous"}, s = {"L$0"})
    static final class C08562 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ VolcRealtimeCredentials $credentials;
        final /* synthetic */ CallVoiceProfile $profile;
        final /* synthetic */ CallRuntime $this_saveVoiceProfile;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08562(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, Continuation<? super C08562> continuation) {
            super(1, continuation);
            this.$this_saveVoiceProfile = callRuntime;
            this.$profile = callVoiceProfile;
            this.$credentials = volcRealtimeCredentials;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08562(this.$this_saveVoiceProfile, this.$profile, this.$credentials, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08562) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objWithContext;
            CallVoiceProfile callVoiceProfile;
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$this_saveVoiceProfile.getWork() != null || this.$this_saveVoiceProfile.getLockedDial() != null) {
                    return this.$this_saveVoiceProfile.fail$app_release("请先结束当前通话或锁屏拨出安排");
                }
                if (this.$this_saveVoiceProfile.getRealtimeController$app_release().getMigrated()) {
                    VoiceModelRef voiceModelRefCallCurrent = this.$this_saveVoiceProfile.getRealtimeController$app_release().callCurrent();
                    if (voiceModelRefCallCurrent == null) {
                        return this.$this_saveVoiceProfile.fail$app_release("请先选择实时语音模型");
                    }
                    CallRuntime callRuntime = this.$this_saveVoiceProfile;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(callRuntime.getRealtimeController$app_release().model(voiceModelRefCallCurrent));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    VoiceModel voiceModel = (VoiceModel) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
                    if (voiceModel == null) {
                        return this.$this_saveVoiceProfile.fail$app_release("实时语音模型不存在");
                    }
                    RealtimeBinding realtime = voiceModel.getRealtime();
                    if (realtime == null) {
                        return this.$this_saveVoiceProfile.fail$app_release("实时语音模型不支持通话");
                    }
                    if (!Intrinsics.areEqual(realtime.getSpeaker(), this.$profile.getSpeaker())) {
                        this.$this_saveVoiceProfile.getRealtimeController$app_release().getCatalog$app_release().upsertModel(voiceModel.copy((254 & 1) != 0 ? voiceModel.serviceId : null, (254 & 2) != 0 ? voiceModel.id : null, (254 & 4) != 0 ? voiceModel.displayName : null, (254 & 8) != 0 ? voiceModel.stt : null, (254 & 16) != 0 ? voiceModel.tts : null, (254 & 32) != 0 ? voiceModel.realtime : RealtimeBinding.copy$default(realtime, null, null, this.$profile.getSpeaker(), 3, null), (254 & 64) != 0 ? voiceModel.origin : null, (254 & 128) != 0 ? voiceModel.guessed : false));
                    }
                    CallStateOpsKt.publish(this.$this_saveVoiceProfile);
                    return this.$this_saveVoiceProfile.ok$app_release("实时语音配置已保存");
                }
                CallVoiceProfile callVoiceProfile2 = this.$this_saveVoiceProfile.getVoiceProfiles().get(this.$profile.getId());
                this.L$0 = callVoiceProfile2;
                this.label = 1;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new CallVoiceOpsKt$saveVoiceProfile$2$saved$1(this.$this_saveVoiceProfile, this.$profile, this.$credentials, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                callVoiceProfile = callVoiceProfile2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                callVoiceProfile = (CallVoiceProfile) this.L$0;
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
            }
            CallVoiceProfile callVoiceProfile3 = (CallVoiceProfile) objWithContext;
            if (Intrinsics.areEqual(this.$this_saveVoiceProfile.getSettings().getState().getValue().getActiveVoiceProfileId(), callVoiceProfile3.getId())) {
                if (this.$credentials == null && (callVoiceProfile == null || (callVoiceProfile.getProtocol() == callVoiceProfile3.getProtocol() && Intrinsics.areEqual(callVoiceProfile.getEndpoint(), callVoiceProfile3.getEndpoint()) && Intrinsics.areEqual(callVoiceProfile.getModel(), callVoiceProfile3.getModel())))) {
                    z = false;
                }
                CallSettings settings = this.$this_saveVoiceProfile.getSettings();
                CallConfig value = this.$this_saveVoiceProfile.getSettings().getState().getValue();
                String speaker = callVoiceProfile3.getSpeaker();
                settings.save(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : z ? false : this.$this_saveVoiceProfile.getSettings().getState().getValue().getAutoAnswer(), (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : CallVoiceProfileStore.isAudioVerified$default(this.$this_saveVoiceProfile.getVoiceProfiles(), callVoiceProfile3.getId(), this.$this_saveVoiceProfile.getSettings().getState().getValue().getAudioMode(), null, 4, null), (393215 & 128) != 0 ? value.credentialsConfigured : callVoiceProfile3.getCredentialsConfigured(), (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : speaker, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
            }
            CallStateOpsKt.publish(this.$this_saveVoiceProfile);
            return this.$this_saveVoiceProfile.ok$app_release("实时语音配置已保存");
        }
    }

    public static final Object saveVoiceProfile(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08562(callRuntime, callVoiceProfile, volcRealtimeCredentials, null), continuation);
    }

    public static /* synthetic */ Object saveVoiceProfile$default(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            volcRealtimeCredentials = null;
        }
        return saveVoiceProfile(callRuntime, callVoiceProfile, volcRealtimeCredentials, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$deleteVoiceProfile$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$deleteVoiceProfile$2", f = "CallVoiceOps.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ CallRuntime $this_deleteVoiceProfile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRuntime callRuntime, String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$this_deleteVoiceProfile = callRuntime;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_deleteVoiceProfile, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$this_deleteVoiceProfile.getWork() != null || this.$this_deleteVoiceProfile.getLockedDial() != null) {
                    return this.$this_deleteVoiceProfile.fail$app_release("请先结束当前通话或锁屏拨出安排");
                }
                if (this.$this_deleteVoiceProfile.getRealtimeController$app_release().getMigrated()) {
                    return this.$this_deleteVoiceProfile.fail$app_release("请在语音模型目录中删除实时模型");
                }
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$this_deleteVoiceProfile, this.$id, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CallStateOpsKt.publish(this.$this_deleteVoiceProfile);
            return this.$this_deleteVoiceProfile.ok$app_release("实时语音配置已删除");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$deleteVoiceProfile$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CallVoiceOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$deleteVoiceProfile$2$1", f = "CallVoiceOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $id;
            final /* synthetic */ CallRuntime $this_deleteVoiceProfile;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CallRuntime callRuntime, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_deleteVoiceProfile = callRuntime;
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_deleteVoiceProfile, this.$id, continuation);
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
                this.$this_deleteVoiceProfile.getVoiceProfiles().delete(this.$id, this.$this_deleteVoiceProfile.getSettings().getState().getValue().getActiveVoiceProfileId());
                return Unit.INSTANCE;
            }
        }
    }

    public static final Object deleteVoiceProfile(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new AnonymousClass2(callRuntime, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$testVoiceProfile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$testVoiceProfile$2", f = "CallVoiceOps.kt", i = {0}, l = {200, 222}, m = "invokeSuspend", n = {"ref"}, s = {"L$0"})
    static final class C08612 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ CallRuntime $this_testVoiceProfile;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$testVoiceProfile$2$WhenMappings */
        /* JADX INFO: compiled from: CallVoiceOps.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[VoiceErrorCategory.values().length];
                try {
                    iArr[VoiceErrorCategory.AUTH_FAILED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VoiceErrorCategory.RATE_LIMITED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VoiceErrorCategory.TIMEOUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[VolcRealtimeException.Kind.values().length];
                try {
                    iArr2[VolcRealtimeException.Kind.AUTH.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[VolcRealtimeException.Kind.RATE_LIMITED.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[VolcRealtimeException.Kind.TIMEOUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08612(CallRuntime callRuntime, String str, Continuation<? super C08612> continuation) {
            super(1, continuation);
            this.$this_testVoiceProfile = callRuntime;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08612(this.$this_testVoiceProfile, this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08612) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0100 A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:13:0x0033, B:35:0x00e2, B:37:0x0100, B:38:0x0105, B:31:0x009a), top: B:105:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x01c9 A[Catch: Exception -> 0x0024, TryCatch #2 {Exception -> 0x0024, blocks: (B:6:0x001d, B:75:0x019d, B:77:0x01c9, B:78:0x01ce, B:72:0x0182), top: B:105:0x0017 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            int i;
            Object objConnect$default;
            Object objConnect$default2;
            VoiceModelRef voiceModelRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            String str = "无法连接实时语音服务";
            try {
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            voiceModelRef = (VoiceModelRef) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            objConnect$default2 = obj;
                            ((CallRealtimeSession) objConnect$default2).close();
                            this.$this_testVoiceProfile.getRealtimeController$app_release().markConnectionTested(voiceModelRef, true);
                            if (Intrinsics.areEqual(this.$this_testVoiceProfile.getRealtimeController$app_release().callCurrent(), voiceModelRef)) {
                                CallStateOpsKt.publish(this.$this_testVoiceProfile);
                            }
                            return this.$this_testVoiceProfile.ok$app_release("实时语音服务连接成功；手机双向音频仍需通过测试电话验证");
                        }
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objConnect$default = obj;
                        ((CallRealtimeSession) objConnect$default).close();
                        this.$this_testVoiceProfile.getVoiceProfiles().markConnectionTested(this.$id, true);
                        if (Intrinsics.areEqual(this.$this_testVoiceProfile.getSettings().getState().getValue().getActiveVoiceProfileId(), this.$id)) {
                            CallStateOpsKt.publish(this.$this_testVoiceProfile);
                        }
                        return this.$this_testVoiceProfile.ok$app_release("实时语音服务连接成功；手机双向音频仍需通过测试电话验证");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (this.$this_testVoiceProfile.getWork() != null || this.$this_testVoiceProfile.getLockedDial() != null) {
                        return this.$this_testVoiceProfile.fail$app_release("请先结束当前通话或锁屏拨出安排");
                    }
                    if (this.$this_testVoiceProfile.getRealtimeController$app_release().getMigrated()) {
                        CallVoiceProfile callVoiceProfile = this.$this_testVoiceProfile.getVoiceProfiles().get(this.$id);
                        if (callVoiceProfile == null) {
                            return this.$this_testVoiceProfile.fail$app_release("实时语音配置不存在");
                        }
                        VoiceModelRef voiceModelRefLegacyProfileRef = RealtimeSelectionController.INSTANCE.legacyProfileRef(this.$id, callVoiceProfile.getModel());
                        try {
                            CallRealtimeProvider callRealtimeProviderProvider = this.$this_testVoiceProfile.getRealtimeController$app_release().provider(voiceModelRefLegacyProfileRef);
                            this.$this_testVoiceProfile.getRealtimeController$app_release().markConnectionTested(voiceModelRefLegacyProfileRef, false);
                            CallStateOpsKt.publish(this.$this_testVoiceProfile);
                            this.L$0 = voiceModelRefLegacyProfileRef;
                            this.label = 1;
                            objConnect$default2 = CallRealtimeProvider.DefaultImpls.connect$default(callRealtimeProviderProvider, new CallVoiceProfile((String) null, (String) null, (CallVoiceProtocol) null, (String) null, (String) null, (String) null, false, false, (Set) null, 511, (DefaultConstructorMarker) null), new VolcRealtimeCredentials(null, null, null, 7, null), "连接测试。不要生成语音。", false, this, 8, null);
                            if (objConnect$default2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            voiceModelRef = voiceModelRefLegacyProfileRef;
                            ((CallRealtimeSession) objConnect$default2).close();
                            this.$this_testVoiceProfile.getRealtimeController$app_release().markConnectionTested(voiceModelRef, true);
                            if (Intrinsics.areEqual(this.$this_testVoiceProfile.getRealtimeController$app_release().callCurrent(), voiceModelRef)) {
                                CallStateOpsKt.publish(this.$this_testVoiceProfile);
                            }
                            return this.$this_testVoiceProfile.ok$app_release("实时语音服务连接成功；手机双向音频仍需通过测试电话验证");
                        } catch (VoiceModelError unused) {
                            return this.$this_testVoiceProfile.fail$app_release("实时语音配置不可用，请检查凭据");
                        }
                    }
                    CallVoiceProfile callVoiceProfile2 = this.$this_testVoiceProfile.getVoiceProfiles().get(this.$id);
                    if (callVoiceProfile2 == null) {
                        return this.$this_testVoiceProfile.fail$app_release("实时语音配置不存在");
                    }
                    VolcRealtimeCredentials volcRealtimeCredentialsCredentials = this.$this_testVoiceProfile.getVoiceProfiles().credentials(this.$id);
                    if (volcRealtimeCredentialsCredentials == null) {
                        return this.$this_testVoiceProfile.fail$app_release("请先配置实时语音凭据");
                    }
                    this.$this_testVoiceProfile.getVoiceProfiles().markConnectionTested(this.$id, false);
                    CallStateOpsKt.publish(this.$this_testVoiceProfile);
                    this.label = 2;
                    objConnect$default = CallRealtimeProvider.DefaultImpls.connect$default(CallVoiceOpsKt.realtimeProvider(this.$this_testVoiceProfile), callVoiceProfile2, volcRealtimeCredentialsCredentials, "连接测试。不要生成语音。", false, this, 8, null);
                    if (objConnect$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ((CallRealtimeSession) objConnect$default).close();
                    this.$this_testVoiceProfile.getVoiceProfiles().markConnectionTested(this.$id, true);
                    if (Intrinsics.areEqual(this.$this_testVoiceProfile.getSettings().getState().getValue().getActiveVoiceProfileId(), this.$id)) {
                        CallStateOpsKt.publish(this.$this_testVoiceProfile);
                    }
                    return this.$this_testVoiceProfile.ok$app_release("实时语音服务连接成功；手机双向音频仍需通过测试电话验证");
                } catch (Exception e) {
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    VoiceModelError voiceModelError = e instanceof VoiceModelError ? (VoiceModelError) e : null;
                    VoiceErrorCategory category = voiceModelError != null ? voiceModelError.getCategory() : null;
                    i = category != null ? WhenMappings.$EnumSwitchMapping$0[category.ordinal()] : -1;
                    if (i == 1) {
                        str = "凭据或服务权限无效";
                    } else if (i == 2) {
                        str = "实时语音服务请求过于频繁";
                    } else if (i == 3) {
                        str = "实时语音服务连接超时";
                    }
                    return this.$this_testVoiceProfile.fail$app_release(str);
                }
            } catch (Exception e2) {
                if (e2 instanceof CancellationException) {
                    throw e2;
                }
                VolcRealtimeException volcRealtimeException = e2 instanceof VolcRealtimeException ? (VolcRealtimeException) e2 : null;
                VolcRealtimeException.Kind kind = volcRealtimeException != null ? volcRealtimeException.getKind() : null;
                i = kind != null ? WhenMappings.$EnumSwitchMapping$1[kind.ordinal()] : -1;
                if (i == 1) {
                    str = "凭据或服务权限无效";
                } else if (i == 2) {
                    str = "实时语音服务请求过于频繁";
                } else if (i == 3) {
                    str = "实时语音服务连接超时";
                }
                return this.$this_testVoiceProfile.fail$app_release(str);
            }
        }
    }

    public static final Object testVoiceProfile(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08612(callRuntime, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$setAudioVerified$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallVoiceOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$setAudioVerified$2", f = "CallVoiceOps.kt", i = {0}, l = {250}, m = "invokeSuspend", n = {"config"}, s = {"L$0"})
    static final class C08602 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ CallRuntime $this_setAudioVerified;
        final /* synthetic */ boolean $verified;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08602(CallRuntime callRuntime, boolean z, Continuation<? super C08602> continuation) {
            super(1, continuation);
            this.$this_setAudioVerified = callRuntime;
            this.$verified = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08602(this.$this_setAudioVerified, this.$verified, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08602) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallConfig callConfig;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$this_setAudioVerified.getWork() != null || this.$this_setAudioVerified.getLockedDial() != null) {
                    return this.$this_setAudioVerified.fail$app_release("请先结束当前通话或锁屏拨出安排");
                }
                CallConfig value = this.$this_setAudioVerified.getSettings().getState().getValue();
                if (this.$this_setAudioVerified.getRealtimeController$app_release().getMigrated()) {
                    VoiceModelRef voiceModelRefCallVoiceRef$app_release = this.$this_setAudioVerified.callVoiceRef$app_release();
                    if (voiceModelRefCallVoiceRef$app_release == null) {
                        CallRuntime callRuntime = this.$this_setAudioVerified;
                        return callRuntime.fail$app_release(callRuntime.getStandardCalls$app_release() ? "请先选择通话的听写模型" : "请先选择实时语音模型");
                    }
                    RealtimeSelectionController.markAudioVerified$default(this.$this_setAudioVerified.getRealtimeController$app_release(), voiceModelRefCallVoiceRef$app_release, value.getAudioMode(), this.$verified, null, 8, null);
                    this.$this_setAudioVerified.getSettings().save(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : this.$verified && value.getAutoAnswer(), (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : this.$verified, (393215 & 128) != 0 ? value.credentialsConfigured : false, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
                    CallStateOpsKt.publish(this.$this_setAudioVerified);
                    return this.$this_setAudioVerified.ok$app_release(this.$verified ? "已记录本机双向音频验证" : "已取消双向音频验证，自动接听已关闭");
                }
                String activeVoiceProfileId = value.getActiveVoiceProfileId();
                this.L$0 = value;
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$this_setAudioVerified, activeVoiceProfileId, value, this.$verified, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                callConfig = value;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CallConfig callConfig2 = (CallConfig) this.L$0;
                ResultKt.throwOnFailure(obj);
                callConfig = callConfig2;
            }
            this.$this_setAudioVerified.getSettings().save(callConfig.copy((393215 & 1) != 0 ? callConfig.enabled : false, (393215 & 2) != 0 ? callConfig.autoAnswer : this.$verified && callConfig.getAutoAnswer(), (393215 & 4) != 0 ? callConfig.incomingScope : null, (393215 & 8) != 0 ? callConfig.allowedIncomingNumbers : null, (393215 & 16) != 0 ? callConfig.maxCallSeconds : 0, (393215 & 32) != 0 ? callConfig.audioMode : null, (393215 & 64) != 0 ? callConfig.audioVerified : this.$verified, (393215 & 128) != 0 ? callConfig.credentialsConfigured : false, (393215 & 256) != 0 ? callConfig.summaryEnabled : false, (393215 & 512) != 0 ? callConfig.greeting : null, (393215 & 1024) != 0 ? callConfig.systemPrompt : null, (393215 & 2048) != 0 ? callConfig.speaker : null, (393215 & 4096) != 0 ? callConfig.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? callConfig.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? callConfig.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? callConfig.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? callConfig.activeVoiceProfileId : null, (393215 & 131072) != 0 ? callConfig.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? callConfig.allowedCallTypes : null));
            CallStateOpsKt.publish(this.$this_setAudioVerified);
            return this.$this_setAudioVerified.ok$app_release(this.$verified ? "已记录本机双向音频验证" : "已取消双向音频验证，自动接听已关闭");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallVoiceOpsKt$setAudioVerified$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CallVoiceOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$setAudioVerified$2$1", f = "CallVoiceOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CallConfig $config;
            final /* synthetic */ String $id;
            final /* synthetic */ CallRuntime $this_setAudioVerified;
            final /* synthetic */ boolean $verified;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CallRuntime callRuntime, String str, CallConfig callConfig, boolean z, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_setAudioVerified = callRuntime;
                this.$id = str;
                this.$config = callConfig;
                this.$verified = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_setAudioVerified, this.$id, this.$config, this.$verified, continuation);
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
                CallVoiceProfileStore.markAudioVerified$default(this.$this_setAudioVerified.getVoiceProfiles(), this.$id, this.$config.getAudioMode(), this.$verified, null, 8, null);
                return Unit.INSTANCE;
            }
        }
    }

    public static final Object setAudioVerified(CallRuntime callRuntime, boolean z, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08602(callRuntime, z, null), continuation);
    }
}
