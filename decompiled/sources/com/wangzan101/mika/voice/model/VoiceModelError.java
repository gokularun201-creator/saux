package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.calls.VolcRealtimeException;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.TtsError;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: VoiceModelError.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00182\u00060\u0001j\u0002`\u0002:\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018B%\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011\u0082\u0001\u0006\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "category", "Lcom/wangzan101/mika/voice/model/VoiceErrorCategory;", "detail", "", "cause", "", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceErrorCategory;Ljava/lang/String;Ljava/lang/Throwable;)V", "getCategory", "()Lcom/wangzan101/mika/voice/model/VoiceErrorCategory;", "getDetail", "()Ljava/lang/String;", "isFailure", "", "()Z", "IncompleteConfig", "MissingAccount", "MissingCredentials", "Unsupported", "Protocol", "Cancelled", "Companion", "Lcom/wangzan101/mika/voice/model/VoiceModelError$Cancelled;", "Lcom/wangzan101/mika/voice/model/VoiceModelError$IncompleteConfig;", "Lcom/wangzan101/mika/voice/model/VoiceModelError$MissingAccount;", "Lcom/wangzan101/mika/voice/model/VoiceModelError$MissingCredentials;", "Lcom/wangzan101/mika/voice/model/VoiceModelError$Protocol;", "Lcom/wangzan101/mika/voice/model/VoiceModelError$Unsupported;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class VoiceModelError extends Exception {
    private final VoiceErrorCategory category;
    private final String detail;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ VoiceModelError(VoiceErrorCategory voiceErrorCategory, String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceErrorCategory, str, th);
    }

    public /* synthetic */ VoiceModelError(VoiceErrorCategory voiceErrorCategory, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceErrorCategory, str, (i & 4) != 0 ? null : th, null);
    }

    public final VoiceErrorCategory getCategory() {
        return this.category;
    }

    public final String getDetail() {
        return this.detail;
    }

    private VoiceModelError(VoiceErrorCategory voiceErrorCategory, String str, Throwable th) {
        super(str, th);
        this.category = voiceErrorCategory;
        this.detail = str;
    }

    public final boolean isFailure() {
        return this.category != VoiceErrorCategory.CANCELLED;
    }

    /* JADX INFO: compiled from: VoiceModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError$IncompleteConfig;", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class IncompleteConfig extends VoiceModelError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IncompleteConfig(String detail) {
            super(VoiceErrorCategory.INCOMPLETE_CONFIG, detail, null, 4, null);
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }

    /* JADX INFO: compiled from: VoiceModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError$MissingAccount;", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "accountId", "", "<init>", "(Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MissingAccount extends VoiceModelError {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MissingAccount(String accountId) {
            super(VoiceErrorCategory.MISSING_CREDENTIALS, "Voice account is no longer available: " + accountId, null, 4, null);
            Intrinsics.checkNotNullParameter(accountId, "accountId");
        }
    }

    /* JADX INFO: compiled from: VoiceModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError$MissingCredentials;", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MissingCredentials extends VoiceModelError {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public MissingCredentials() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ MissingCredentials(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "Voice account credentials are missing or incomplete" : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MissingCredentials(String detail) {
            super(VoiceErrorCategory.MISSING_CREDENTIALS, detail, null, 4, null);
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }

    /* JADX INFO: compiled from: VoiceModelError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError$Unsupported;", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "requested", "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "protocol", "", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceCapability;Ljava/lang/String;)V", "getRequested", "()Lcom/wangzan101/mika/voice/model/VoiceCapability;", "getProtocol", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Unsupported extends VoiceModelError {
        public static final int $stable = 8;
        private final String protocol;
        private final VoiceCapability requested;

        public /* synthetic */ Unsupported(VoiceCapability voiceCapability, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(voiceCapability, (i & 2) != 0 ? null : str);
        }

        public final String getProtocol() {
            return this.protocol;
        }

        public final VoiceCapability getRequested() {
            return this.requested;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Unsupported(VoiceCapability requested, String str) {
            Intrinsics.checkNotNullParameter(requested, "requested");
            VoiceErrorCategory voiceErrorCategory = VoiceErrorCategory.UNSUPPORTED;
            String str2 = str != null ? " for protocol " + str : null;
            super(voiceErrorCategory, "Voice capability " + requested + " is not supported" + (str2 == null ? "" : str2), null, 4, null);
            this.requested = requested;
            this.protocol = str;
        }
    }

    /* JADX INFO: compiled from: VoiceModelError.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError$Protocol;", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "category", "Lcom/wangzan101/mika/voice/model/VoiceErrorCategory;", "detail", "", "cause", "", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceErrorCategory;Ljava/lang/String;Ljava/lang/Throwable;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Protocol extends VoiceModelError {
        public static final int $stable = 8;

        public /* synthetic */ Protocol(VoiceErrorCategory voiceErrorCategory, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(voiceErrorCategory, str, (i & 4) != 0 ? null : th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Protocol(VoiceErrorCategory category, String detail, Throwable th) {
            super(category, detail, th, null);
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }

    /* JADX INFO: compiled from: VoiceModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError$Cancelled;", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Cancelled extends VoiceModelError {
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public Cancelled() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ Cancelled(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : th);
        }

        public Cancelled(Throwable th) {
            super(VoiceErrorCategory.CANCELLED, "Voice operation cancelled", th, null);
        }
    }

    /* JADX INFO: compiled from: VoiceModelError.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelError$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "error", "", "networkError", "detailOf", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: VoiceModelError.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VolcRealtimeException.Kind.values().length];
                try {
                    iArr[VolcRealtimeException.Kind.AUTH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VolcRealtimeException.Kind.RATE_LIMITED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VolcRealtimeException.Kind.TIMEOUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[VolcRealtimeException.Kind.NETWORK.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[VolcRealtimeException.Kind.BACKPRESSURE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[VolcRealtimeException.Kind.PROTOCOL.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[VolcRealtimeException.Kind.PROVIDER.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:54:0x00dc  */
        public final VoiceModelError from(Throwable error) {
            Protocol protocol;
            Protocol protocol2;
            Intrinsics.checkNotNullParameter(error, "error");
            if (error instanceof VoiceModelError) {
                return (VoiceModelError) error;
            }
            if (error instanceof TimeoutCancellationException) {
                return new Protocol(VoiceErrorCategory.TIMEOUT, detailOf(error), error);
            }
            if (error instanceof CancellationException) {
                return new Cancelled(error);
            }
            if (error instanceof SocketTimeoutException) {
                return new Protocol(VoiceErrorCategory.TIMEOUT, detailOf(error), error);
            }
            if (error instanceof UnknownHostException) {
                return new Protocol(VoiceErrorCategory.NETWORK, detailOf(error), error);
            }
            if ((error instanceof ModelError.Auth) || (error instanceof ModelError.SignInExpired) || (error instanceof ModelError.AccountPlanNotAllowed)) {
                return new Protocol(VoiceErrorCategory.AUTH_FAILED, detailOf(error), error);
            }
            if (error instanceof ModelError.IllegalHeader) {
                return new Protocol(VoiceErrorCategory.INCOMPLETE_CONFIG, detailOf(error), error);
            }
            if (error instanceof ModelError.RateLimited) {
                return new Protocol(VoiceErrorCategory.RATE_LIMITED, detailOf(error), error);
            }
            if ((error instanceof ModelError.ModelNotFound) || (error instanceof ModelError.ModelNotAvailable) || (error instanceof ModelError.ToolsUnsupported)) {
                return new Protocol(VoiceErrorCategory.UNSUPPORTED, detailOf(error), error);
            }
            if (error instanceof ModelError.Network) {
                return networkError(error);
            }
            if (error instanceof ModelError.Server) {
                int status = ((ModelError.Server) error).getStatus();
                if (status == 401 || status == 403) {
                    protocol2 = new Protocol(VoiceErrorCategory.AUTH_FAILED, detailOf(error), error);
                } else if (status == 408) {
                    protocol2 = new Protocol(VoiceErrorCategory.TIMEOUT, detailOf(error), error);
                } else if (status == 429) {
                    protocol2 = new Protocol(VoiceErrorCategory.RATE_LIMITED, detailOf(error), error);
                } else if (status == 504) {
                    protocol2 = new Protocol(VoiceErrorCategory.TIMEOUT, detailOf(error), error);
                } else {
                    protocol2 = new Protocol(VoiceErrorCategory.PROTOCOL_ERROR, detailOf(error), error);
                }
                return protocol2;
            }
            if (error instanceof ModelError.BadResponse) {
                return new Protocol(VoiceErrorCategory.PROTOCOL_ERROR, detailOf(error), error);
            }
            if (error instanceof TtsError.Unsupported) {
                return new Protocol(VoiceErrorCategory.UNSUPPORTED, detailOf(error), error);
            }
            if (error instanceof TtsError.BadAudio) {
                return new Protocol(VoiceErrorCategory.PROTOCOL_ERROR, detailOf(error), error);
            }
            if (error instanceof VolcRealtimeException) {
                switch (WhenMappings.$EnumSwitchMapping$0[((VolcRealtimeException) error).getKind().ordinal()]) {
                    case 1:
                        protocol = new Protocol(VoiceErrorCategory.AUTH_FAILED, detailOf(error), error);
                        break;
                    case 2:
                        protocol = new Protocol(VoiceErrorCategory.RATE_LIMITED, detailOf(error), error);
                        break;
                    case 3:
                        protocol = new Protocol(VoiceErrorCategory.TIMEOUT, detailOf(error), error);
                        break;
                    case 4:
                    case 5:
                        protocol = new Protocol(VoiceErrorCategory.NETWORK, detailOf(error), error);
                        break;
                    case 6:
                    case 7:
                        protocol = new Protocol(VoiceErrorCategory.PROTOCOL_ERROR, detailOf(error), error);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                return protocol;
            }
            if (error instanceof IOException) {
                return networkError(error);
            }
            return error instanceof IllegalArgumentException ? new Protocol(VoiceErrorCategory.INCOMPLETE_CONFIG, detailOf(error), error) : new Protocol(VoiceErrorCategory.PROTOCOL_ERROR, detailOf(error), error);
        }

        private final VoiceModelError networkError(Throwable error) {
            Iterator it = SequencesKt.generateSequence(error, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceModelError$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceModelError.Companion.networkError$lambda$0((Throwable) obj);
                }
            }).iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof SocketTimeoutException) {
                    return new Protocol(VoiceErrorCategory.TIMEOUT, detailOf(error), error);
                }
            }
            return new Protocol(VoiceErrorCategory.NETWORK, detailOf(error), error);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Throwable networkError$lambda$0(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getCause();
        }

        private final String detailOf(Throwable error) {
            String message = error.getMessage();
            if (message != null) {
                if (StringsKt.isBlank(message)) {
                    message = null;
                }
                if (message != null) {
                    return message;
                }
            }
            String simpleName = error.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }
}
