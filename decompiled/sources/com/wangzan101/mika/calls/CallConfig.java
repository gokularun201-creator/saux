package com.wangzan101.mika.calls;

import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b=\b\u0087\b\u0018\u0000 X2\u00020\u0001:\u0001XBÛ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010>\u001a\u00020\tH\u0016J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0006HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\rHÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\tHÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\u000bHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00105J\t\u0010O\u001a\u00020\tHÆ\u0003J\u000e\u0010P\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bQJ\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001c0\bHÆ\u0003Jâ\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\bHÆ\u0001¢\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020\u00032\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0011\u0010\u0014\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b2\u0010.R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0011\u0010\u0019\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0014\u0010\u001a\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010 R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0011\u0010:\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b;\u0010.R\u0011\u0010<\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b=\u0010 ¨\u0006Y"}, d2 = {"Lcom/wangzan101/mika/calls/CallConfig;", "", PocketGuardManager.ENABLED, "", "autoAnswer", "incomingScope", "Lcom/wangzan101/mika/calls/IncomingScope;", "allowedIncomingNumbers", "", "", "maxCallSeconds", "", "audioMode", "Lcom/wangzan101/mika/calls/CallAudioMode;", "audioVerified", "credentialsConfigured", "summaryEnabled", "greeting", "systemPrompt", "speaker", "autoAnswerDelaySeconds", "defaultOutgoingSimId", "bypassIncomingNumbers", "autoAnswerPausedUntilMs", "", "activeVoiceProfileId", "backgroundStandbyAuthorized", "allowedCallTypes", "Lcom/wangzan101/mika/calls/IncomingCallType;", "<init>", "(ZZLcom/wangzan101/mika/calls/IncomingScope;Ljava/util/Set;ILcom/wangzan101/mika/calls/CallAudioMode;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;Ljava/lang/Long;Ljava/lang/String;ZLjava/util/Set;)V", "getEnabled", "()Z", "getAutoAnswer", "getIncomingScope", "()Lcom/wangzan101/mika/calls/IncomingScope;", "getAllowedIncomingNumbers", "()Ljava/util/Set;", "getMaxCallSeconds", "()I", "getAudioMode", "()Lcom/wangzan101/mika/calls/CallAudioMode;", "getAudioVerified", "getCredentialsConfigured", "getSummaryEnabled", "getGreeting", "()Ljava/lang/String;", "getSystemPrompt", "getSpeaker", "getAutoAnswerDelaySeconds", "getDefaultOutgoingSimId", "getBypassIncomingNumbers", "getAutoAnswerPausedUntilMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getActiveVoiceProfileId", "getBackgroundStandbyAuthorized$app_release", "getAllowedCallTypes", ProviderStore.USE_MODEL, "getModel", "hasIncomingSelection", "getHasIncomingSelection", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component18$app_release", "component19", "copy", "(ZZLcom/wangzan101/mika/calls/IncomingScope;Ljava/util/Set;ILcom/wangzan101/mika/calls/CallAudioMode;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;Ljava/lang/Long;Ljava/lang/String;ZLjava/util/Set;)Lcom/wangzan101/mika/calls/CallConfig;", "equals", "other", "hashCode", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallConfig {
    public static final int MAX_AUTO_ANSWER_DELAY_SECONDS = 15;
    public static final int MIN_AUTO_ANSWER_DELAY_SECONDS = 3;
    private final String activeVoiceProfileId;
    private final Set<IncomingCallType> allowedCallTypes;
    private final Set<String> allowedIncomingNumbers;
    private final CallAudioMode audioMode;
    private final boolean audioVerified;
    private final boolean autoAnswer;
    private final int autoAnswerDelaySeconds;
    private final Long autoAnswerPausedUntilMs;
    private final boolean backgroundStandbyAuthorized;
    private final Set<String> bypassIncomingNumbers;
    private final boolean credentialsConfigured;
    private final String defaultOutgoingSimId;
    private final boolean enabled;
    private final String greeting;
    private final IncomingScope incomingScope;
    private final int maxCallSeconds;
    private final String speaker;
    private final boolean summaryEnabled;
    private final String systemPrompt;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CallPolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IncomingScope.values().length];
            try {
                iArr[IncomingScope.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IncomingScope.TYPES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IncomingScope.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IncomingScope.STRANGERS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CallConfig() {
        this(false, false, null, null, 0, null, false, false, false, null, null, null, 0, null, null, null, null, false, null, 524287, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGreeting() {
        return this.greeting;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSpeaker() {
        return this.speaker;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getAutoAnswerDelaySeconds() {
        return this.autoAnswerDelaySeconds;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDefaultOutgoingSimId() {
        return this.defaultOutgoingSimId;
    }

    public final Set<String> component15() {
        return this.bypassIncomingNumbers;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getAutoAnswerPausedUntilMs() {
        return this.autoAnswerPausedUntilMs;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getActiveVoiceProfileId() {
        return this.activeVoiceProfileId;
    }

    /* JADX INFO: renamed from: component18$app_release, reason: from getter */
    public final boolean getBackgroundStandbyAuthorized() {
        return this.backgroundStandbyAuthorized;
    }

    public final Set<IncomingCallType> component19() {
        return this.allowedCallTypes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAutoAnswer() {
        return this.autoAnswer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IncomingScope getIncomingScope() {
        return this.incomingScope;
    }

    public final Set<String> component4() {
        return this.allowedIncomingNumbers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxCallSeconds() {
        return this.maxCallSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CallAudioMode getAudioMode() {
        return this.audioMode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAudioVerified() {
        return this.audioVerified;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getCredentialsConfigured() {
        return this.credentialsConfigured;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getSummaryEnabled() {
        return this.summaryEnabled;
    }

    public final CallConfig copy(boolean enabled, boolean autoAnswer, IncomingScope incomingScope, Set<String> allowedIncomingNumbers, int maxCallSeconds, CallAudioMode audioMode, boolean audioVerified, boolean credentialsConfigured, boolean summaryEnabled, String greeting, String systemPrompt, String speaker, int autoAnswerDelaySeconds, String defaultOutgoingSimId, Set<String> bypassIncomingNumbers, Long autoAnswerPausedUntilMs, String activeVoiceProfileId, boolean backgroundStandbyAuthorized, Set<? extends IncomingCallType> allowedCallTypes) {
        Intrinsics.checkNotNullParameter(incomingScope, "incomingScope");
        Intrinsics.checkNotNullParameter(allowedIncomingNumbers, "allowedIncomingNumbers");
        Intrinsics.checkNotNullParameter(audioMode, "audioMode");
        Intrinsics.checkNotNullParameter(greeting, "greeting");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        Intrinsics.checkNotNullParameter(bypassIncomingNumbers, "bypassIncomingNumbers");
        Intrinsics.checkNotNullParameter(activeVoiceProfileId, "activeVoiceProfileId");
        Intrinsics.checkNotNullParameter(allowedCallTypes, "allowedCallTypes");
        return new CallConfig(enabled, autoAnswer, incomingScope, allowedIncomingNumbers, maxCallSeconds, audioMode, audioVerified, credentialsConfigured, summaryEnabled, greeting, systemPrompt, speaker, autoAnswerDelaySeconds, defaultOutgoingSimId, bypassIncomingNumbers, autoAnswerPausedUntilMs, activeVoiceProfileId, backgroundStandbyAuthorized, allowedCallTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallConfig)) {
            return false;
        }
        CallConfig callConfig = (CallConfig) other;
        return this.enabled == callConfig.enabled && this.autoAnswer == callConfig.autoAnswer && this.incomingScope == callConfig.incomingScope && Intrinsics.areEqual(this.allowedIncomingNumbers, callConfig.allowedIncomingNumbers) && this.maxCallSeconds == callConfig.maxCallSeconds && this.audioMode == callConfig.audioMode && this.audioVerified == callConfig.audioVerified && this.credentialsConfigured == callConfig.credentialsConfigured && this.summaryEnabled == callConfig.summaryEnabled && Intrinsics.areEqual(this.greeting, callConfig.greeting) && Intrinsics.areEqual(this.systemPrompt, callConfig.systemPrompt) && Intrinsics.areEqual(this.speaker, callConfig.speaker) && this.autoAnswerDelaySeconds == callConfig.autoAnswerDelaySeconds && Intrinsics.areEqual(this.defaultOutgoingSimId, callConfig.defaultOutgoingSimId) && Intrinsics.areEqual(this.bypassIncomingNumbers, callConfig.bypassIncomingNumbers) && Intrinsics.areEqual(this.autoAnswerPausedUntilMs, callConfig.autoAnswerPausedUntilMs) && Intrinsics.areEqual(this.activeVoiceProfileId, callConfig.activeVoiceProfileId) && this.backgroundStandbyAuthorized == callConfig.backgroundStandbyAuthorized && Intrinsics.areEqual(this.allowedCallTypes, callConfig.allowedCallTypes);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Boolean.hashCode(this.enabled) * 31) + Boolean.hashCode(this.autoAnswer)) * 31) + this.incomingScope.hashCode()) * 31) + this.allowedIncomingNumbers.hashCode()) * 31) + Integer.hashCode(this.maxCallSeconds)) * 31) + this.audioMode.hashCode()) * 31) + Boolean.hashCode(this.audioVerified)) * 31) + Boolean.hashCode(this.credentialsConfigured)) * 31) + Boolean.hashCode(this.summaryEnabled)) * 31) + this.greeting.hashCode()) * 31) + this.systemPrompt.hashCode()) * 31) + this.speaker.hashCode()) * 31) + Integer.hashCode(this.autoAnswerDelaySeconds)) * 31;
        String str = this.defaultOutgoingSimId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bypassIncomingNumbers.hashCode()) * 31;
        Long l = this.autoAnswerPausedUntilMs;
        return ((((((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + this.activeVoiceProfileId.hashCode()) * 31) + Boolean.hashCode(this.backgroundStandbyAuthorized)) * 31) + this.allowedCallTypes.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallConfig(boolean z, boolean z2, IncomingScope incomingScope, Set<String> allowedIncomingNumbers, int i, CallAudioMode audioMode, boolean z3, boolean z4, boolean z5, String greeting, String systemPrompt, String speaker, int i2, String str, Set<String> bypassIncomingNumbers, Long l, String activeVoiceProfileId, boolean z6, Set<? extends IncomingCallType> allowedCallTypes) {
        Intrinsics.checkNotNullParameter(incomingScope, "incomingScope");
        Intrinsics.checkNotNullParameter(allowedIncomingNumbers, "allowedIncomingNumbers");
        Intrinsics.checkNotNullParameter(audioMode, "audioMode");
        Intrinsics.checkNotNullParameter(greeting, "greeting");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        Intrinsics.checkNotNullParameter(bypassIncomingNumbers, "bypassIncomingNumbers");
        Intrinsics.checkNotNullParameter(activeVoiceProfileId, "activeVoiceProfileId");
        Intrinsics.checkNotNullParameter(allowedCallTypes, "allowedCallTypes");
        this.enabled = z;
        this.autoAnswer = z2;
        this.incomingScope = incomingScope;
        this.allowedIncomingNumbers = allowedIncomingNumbers;
        this.maxCallSeconds = i;
        this.audioMode = audioMode;
        this.audioVerified = z3;
        this.credentialsConfigured = z4;
        this.summaryEnabled = z5;
        this.greeting = greeting;
        this.systemPrompt = systemPrompt;
        this.speaker = speaker;
        this.autoAnswerDelaySeconds = i2;
        this.defaultOutgoingSimId = str;
        this.bypassIncomingNumbers = bypassIncomingNumbers;
        this.autoAnswerPausedUntilMs = l;
        this.activeVoiceProfileId = activeVoiceProfileId;
        this.backgroundStandbyAuthorized = z6;
        this.allowedCallTypes = allowedCallTypes;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getAutoAnswer() {
        return this.autoAnswer;
    }

    public /* synthetic */ CallConfig(boolean z, boolean z2, IncomingScope incomingScope, Set set, int i, CallAudioMode callAudioMode, boolean z3, boolean z4, boolean z5, String str, String str2, String str3, int i2, String str4, Set set2, Long l, String str5, boolean z6, Set set3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? IncomingScope.LIST : incomingScope, (i3 & 8) != 0 ? SetsKt.emptySet() : set, (i3 & 16) != 0 ? 600 : i, (i3 & 32) != 0 ? CallAudioMode.DIRECT : callAudioMode, (i3 & 64) != 0 ? false : z3, (i3 & 128) != 0 ? false : z4, (i3 & 256) != 0 ? false : z5, (i3 & 512) != 0 ? CallPolicy.DEFAULT_GREETING : str, (i3 & 1024) != 0 ? "" : str2, (i3 & 2048) != 0 ? VolcRealtimeConfig.DEFAULT_SPEAKER : str3, (i3 & 4096) != 0 ? 3 : i2, (i3 & 8192) != 0 ? null : str4, (i3 & 16384) != 0 ? SetsKt.emptySet() : set2, (i3 & 32768) == 0 ? l : null, (i3 & 65536) != 0 ? "default" : str5, (i3 & 131072) != 0 ? false : z6, (i3 & 262144) != 0 ? SetsKt.emptySet() : set3);
    }

    public final IncomingScope getIncomingScope() {
        return this.incomingScope;
    }

    public final Set<String> getAllowedIncomingNumbers() {
        return this.allowedIncomingNumbers;
    }

    public final int getMaxCallSeconds() {
        return this.maxCallSeconds;
    }

    public final CallAudioMode getAudioMode() {
        return this.audioMode;
    }

    public final boolean getAudioVerified() {
        return this.audioVerified;
    }

    public final boolean getCredentialsConfigured() {
        return this.credentialsConfigured;
    }

    public final boolean getSummaryEnabled() {
        return this.summaryEnabled;
    }

    public final String getGreeting() {
        return this.greeting;
    }

    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    public final String getSpeaker() {
        return this.speaker;
    }

    public final int getAutoAnswerDelaySeconds() {
        return this.autoAnswerDelaySeconds;
    }

    public final String getDefaultOutgoingSimId() {
        return this.defaultOutgoingSimId;
    }

    public final Set<String> getBypassIncomingNumbers() {
        return this.bypassIncomingNumbers;
    }

    public final Long getAutoAnswerPausedUntilMs() {
        return this.autoAnswerPausedUntilMs;
    }

    public final String getActiveVoiceProfileId() {
        return this.activeVoiceProfileId;
    }

    public final boolean getBackgroundStandbyAuthorized$app_release() {
        return this.backgroundStandbyAuthorized;
    }

    public final Set<IncomingCallType> getAllowedCallTypes() {
        return this.allowedCallTypes;
    }

    public final String getModel() {
        return VolcRealtimeConfig.MODEL;
    }

    public final boolean getHasIncomingSelection() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.incomingScope.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (this.allowedCallTypes.isEmpty()) {
                return false;
            }
        } else if (this.allowedIncomingNumbers.isEmpty()) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "CallConfig(enabled=" + this.enabled + ", autoAnswer=" + this.autoAnswer + ", incomingScope=" + this.incomingScope + ", allowlistSize=" + this.allowedIncomingNumbers.size() + ", maxCallSeconds=" + this.maxCallSeconds + ", audioMode=" + this.audioMode + ", audioVerified=" + this.audioVerified + ", credentialsConfigured=" + this.credentialsConfigured + ")";
    }
}
