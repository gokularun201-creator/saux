package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.net.ProxyFailure;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModelError.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u001a\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"B\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u001a#$%&'()*+,-./0123456789:;<¨\u0006="}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Auth", "IllegalHeader", "QuotaExceeded", "TaskBudgetExceeded", "DailyBudgetExceeded", "ProactiveBudgetExceeded", "RateLimited", "ContextTooLong", "ModelNotFound", "ModelNotAvailable", "ToolsUnsupported", "Network", "Proxy", "StreamCut", "Server", "ContentRefused", "ReasoningEffortRejected", "ServiceTierRejected", "ChatGptLimitReached", "ChatGptNotEligible", "SignInExpired", "AccountPlanNotAllowed", "BadResponse", "ChainFailed", "GroupUnavailable", "GroupExhausted", "Lcom/wangzan101/mika/core/model/ModelError$AccountPlanNotAllowed;", "Lcom/wangzan101/mika/core/model/ModelError$Auth;", "Lcom/wangzan101/mika/core/model/ModelError$BadResponse;", "Lcom/wangzan101/mika/core/model/ModelError$ChainFailed;", "Lcom/wangzan101/mika/core/model/ModelError$ChatGptLimitReached;", "Lcom/wangzan101/mika/core/model/ModelError$ChatGptNotEligible;", "Lcom/wangzan101/mika/core/model/ModelError$ContentRefused;", "Lcom/wangzan101/mika/core/model/ModelError$ContextTooLong;", "Lcom/wangzan101/mika/core/model/ModelError$DailyBudgetExceeded;", "Lcom/wangzan101/mika/core/model/ModelError$GroupExhausted;", "Lcom/wangzan101/mika/core/model/ModelError$GroupUnavailable;", "Lcom/wangzan101/mika/core/model/ModelError$IllegalHeader;", "Lcom/wangzan101/mika/core/model/ModelError$ModelNotAvailable;", "Lcom/wangzan101/mika/core/model/ModelError$ModelNotFound;", "Lcom/wangzan101/mika/core/model/ModelError$Network;", "Lcom/wangzan101/mika/core/model/ModelError$ProactiveBudgetExceeded;", "Lcom/wangzan101/mika/core/model/ModelError$Proxy;", "Lcom/wangzan101/mika/core/model/ModelError$QuotaExceeded;", "Lcom/wangzan101/mika/core/model/ModelError$RateLimited;", "Lcom/wangzan101/mika/core/model/ModelError$ReasoningEffortRejected;", "Lcom/wangzan101/mika/core/model/ModelError$Server;", "Lcom/wangzan101/mika/core/model/ModelError$ServiceTierRejected;", "Lcom/wangzan101/mika/core/model/ModelError$SignInExpired;", "Lcom/wangzan101/mika/core/model/ModelError$StreamCut;", "Lcom/wangzan101/mika/core/model/ModelError$TaskBudgetExceeded;", "Lcom/wangzan101/mika/core/model/ModelError$ToolsUnsupported;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ModelError extends Exception {
    public /* synthetic */ ModelError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$Auth;", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Auth extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public Auth() {
            super("API Key 无效或没有权限", null, 2, 0 == true ? 1 : 0);
        }
    }

    private ModelError(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ ModelError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$IllegalHeader;", "Lcom/wangzan101/mika/core/model/ModelError;", "header", "", "<init>", "(Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class IllegalHeader extends ModelError {
        private final String header;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public IllegalHeader(String header) {
            super("请求头含有无法使用的字符", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(header, "header");
            this.header = header;
        }

        public final String getHeader() {
            return this.header;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$QuotaExceeded;", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class QuotaExceeded extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public QuotaExceeded() {
            super("额度已用完", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$TaskBudgetExceeded;", "Lcom/wangzan101/mika/core/model/ModelError;", "limit", "", "used", "<init>", "(JJ)V", "getLimit", "()J", "getUsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TaskBudgetExceeded extends ModelError {
        private final long limit;
        private final long used;

        /* JADX WARN: Multi-variable type inference failed */
        public TaskBudgetExceeded(long j, long j2) {
            super("本任务的 Token 预算已用完", null, 2, 0 == true ? 1 : 0);
            this.limit = j;
            this.used = j2;
        }

        public final long getLimit() {
            return this.limit;
        }

        public final long getUsed() {
            return this.used;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$DailyBudgetExceeded;", "Lcom/wangzan101/mika/core/model/ModelError;", "providerName", "", "limit", "", "used", "providerId", "<init>", "(Ljava/lang/String;JJLjava/lang/String;)V", "getProviderName", "()Ljava/lang/String;", "getLimit", "()J", "getUsed", "getProviderId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DailyBudgetExceeded extends ModelError {
        private final long limit;
        private final String providerId;
        private final String providerName;
        private final long used;

        public /* synthetic */ DailyBudgetExceeded(String str, long j, long j2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, j2, (i & 8) != 0 ? null : str2);
        }

        public final long getLimit() {
            return this.limit;
        }

        public final String getProviderId() {
            return this.providerId;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public final long getUsed() {
            return this.used;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public DailyBudgetExceeded(String providerName, long j, long j2, String str) {
            super("服务商今日的 Token 预算已用完", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            this.providerName = providerName;
            this.limit = j;
            this.used = j2;
            this.providerId = str;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ProactiveBudgetExceeded;", "Lcom/wangzan101/mika/core/model/ModelError;", "limit", "", "used", "byCalls", "", "<init>", "(JJZ)V", "getLimit", "()J", "getUsed", "getByCalls", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ProactiveBudgetExceeded extends ModelError {
        private final boolean byCalls;
        private final long limit;
        private final long used;

        /* JADX WARN: Multi-variable type inference failed */
        public ProactiveBudgetExceeded(long j, long j2, boolean z) {
            super("主动能力今日的预算已用完", null, 2, 0 == true ? 1 : 0);
            this.limit = j;
            this.used = j2;
            this.byCalls = z;
        }

        public /* synthetic */ ProactiveBudgetExceeded(long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, (i & 4) != 0 ? false : z);
        }

        public final boolean getByCalls() {
            return this.byCalls;
        }

        public final long getLimit() {
            return this.limit;
        }

        public final long getUsed() {
            return this.used;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$RateLimited;", "Lcom/wangzan101/mika/core/model/ModelError;", "retryAfterMs", "", "<init>", "(Ljava/lang/Long;)V", "getRetryAfterMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RateLimited extends ModelError {
        private final Long retryAfterMs;

        /* JADX WARN: Multi-variable type inference failed */
        public RateLimited(Long l) {
            super("请求太频繁,请稍后再试", null, 2, 0 == true ? 1 : 0);
            this.retryAfterMs = l;
        }

        public final Long getRetryAfterMs() {
            return this.retryAfterMs;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ContextTooLong;", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContextTooLong extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public ContextTooLong() {
            super("对话内容超出模型上下文长度", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ModelNotFound;", "Lcom/wangzan101/mika/core/model/ModelError;", ProviderStore.USE_MODEL, "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ModelNotFound extends ModelError {
        private final String detail;
        private final String model;

        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotFound() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ModelNotFound(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getModel() {
            return this.model;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotFound(String model, String detail) {
            super(model.length() == 0 ? "找不到该模型" : "找不到模型「" + model + "」", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.model = model;
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ModelNotAvailable;", "Lcom/wangzan101/mika/core/model/ModelError;", ProviderStore.USE_MODEL, "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ModelNotAvailable extends ModelError {
        private final String detail;
        private final String model;

        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotAvailable() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ModelNotAvailable(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getModel() {
            return this.model;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotAvailable(String model, String detail) {
            super(model.length() == 0 ? "这个账号用不了该模型(没开通或没权限)" : "这个账号用不了模型「" + model + "」(没开通或没权限)", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.model = model;
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ToolsUnsupported;", "Lcom/wangzan101/mika/core/model/ModelError;", ProviderStore.USE_MODEL, "", "<init>", "(Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ToolsUnsupported extends ModelError {
        private final String model;

        /* JADX WARN: Multi-variable type inference failed */
        public ToolsUnsupported() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ToolsUnsupported(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        public final String getModel() {
            return this.model;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ToolsUnsupported(String model) {
            super(model.length() == 0 ? "该模型不支持调用工具" : "模型「" + model + "」不支持调用工具", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$Network;", "Lcom/wangzan101/mika/core/model/ModelError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Network extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public Network() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Network(Throwable th) {
            super("网络连接失败", th, null);
        }

        public /* synthetic */ Network(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$Proxy;", "Lcom/wangzan101/mika/core/model/ModelError;", "failure", "Lcom/wangzan101/mika/core/net/ProxyFailure;", "cause", "", "<init>", "(Lcom/wangzan101/mika/core/net/ProxyFailure;Ljava/lang/Throwable;)V", "getFailure", "()Lcom/wangzan101/mika/core/net/ProxyFailure;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Proxy extends ModelError {
        private final ProxyFailure failure;

        /* JADX INFO: compiled from: ModelError.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProxyFailure.values().length];
                try {
                    iArr[ProxyFailure.Unreachable.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProxyFailure.AuthFailed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Proxy(ProxyFailure proxyFailure, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(proxyFailure, (i & 2) != 0 ? null : th);
        }

        public final ProxyFailure getFailure() {
            return this.failure;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Proxy(ProxyFailure failure, Throwable th) {
            String str;
            Intrinsics.checkNotNullParameter(failure, "failure");
            int i = WhenMappings.$EnumSwitchMapping$0[failure.ordinal()];
            if (i == 1) {
                str = "连不上网络代理";
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "网络代理拒绝了账号或密码";
            }
            super(str, th, null);
            this.failure = failure;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$StreamCut;", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StreamCut extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public StreamCut() {
            super("回复还没传完,连接就被断开了", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$Server;", "Lcom/wangzan101/mika/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "", "detail", "", "<init>", "(ILjava/lang/String;)V", "getStatus", "()I", "getDetail", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Server extends ModelError {
        private final String detail;
        private final int status;

        public /* synthetic */ Server(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : str);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final int getStatus() {
            return this.status;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0028  */
        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public Server(int i, String str) {
            String str2;
            Throwable th = null;
            Object[] objArr = 0;
            if (str != null) {
                String str3 = !StringsKt.isBlank(str) ? str : null;
                if (str3 != null) {
                    str2 = ":" + StringsKt.take(str3, 200);
                    str2 = str2 == null ? "" : str2;
                }
            }
            super("模型服务出错(HTTP " + i + ")" + str2, th, 2, objArr == true ? 1 : 0);
            this.status = i;
            this.detail = str;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ContentRefused;", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContentRefused extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public ContentRefused() {
            super("模型拒绝处理该内容", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ReasoningEffortRejected;", "Lcom/wangzan101/mika/core/model/ModelError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ReasoningEffortRejected extends ModelError {
        private final String detail;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ReasoningEffortRejected(String detail) {
            super("模型不接受所选的思考强度", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ServiceTierRejected;", "Lcom/wangzan101/mika/core/model/ModelError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ServiceTierRejected extends ModelError {
        private final String detail;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ServiceTierRejected(String detail) {
            super("OpenAI 不接受所选的响应速度", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ChatGptLimitReached;", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ChatGptLimitReached extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public ChatGptLimitReached() {
            super("ChatGPT 额度用完了", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ChatGptNotEligible;", "Lcom/wangzan101/mika/core/model/ModelError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ChatGptNotEligible extends ModelError {
        private final String detail;

        /* JADX WARN: Multi-variable type inference failed */
        public ChatGptNotEligible() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ChatGptNotEligible(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        public final String getDetail() {
            return this.detail;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ChatGptNotEligible(String detail) {
            super(detail.length() == 0 ? "这个账号不能在其他 App 里用 ChatGPT 额度" : "这个账号不能在其他 App 里用 ChatGPT 额度: " + detail, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$SignInExpired;", "Lcom/wangzan101/mika/core/model/ModelError;", "account", "", "<init>", "(Ljava/lang/String;)V", "getAccount", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SignInExpired extends ModelError {
        private final String account;

        /* JADX WARN: Multi-variable type inference failed */
        public SignInExpired() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SignInExpired(String account) {
            super("登录已失效,请重新登录", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(account, "account");
            this.account = account;
        }

        public /* synthetic */ SignInExpired(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ProviderStore.CHATGPT_NAME : str);
        }

        public final String getAccount() {
            return this.account;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$AccountPlanNotAllowed;", "Lcom/wangzan101/mika/core/model/ModelError;", "account", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccount", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AccountPlanNotAllowed extends ModelError {
        private final String account;
        private final String detail;

        public /* synthetic */ AccountPlanNotAllowed(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2);
        }

        public final String getAccount() {
            return this.account;
        }

        public final String getDetail() {
            return this.detail;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AccountPlanNotAllowed(String account, String detail) {
            super("你的" + account + "订阅档位不能用这个接口", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.account = account;
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$BadResponse;", "Lcom/wangzan101/mika/core/model/ModelError;", "detail", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BadResponse extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public BadResponse() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ BadResponse(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BadResponse(String detail, Throwable th) {
            super(detail.length() == 0 ? "模型返回了无法解析的内容" : "模型返回了无法解析的内容: " + detail, th, null);
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0018\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR#\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$ChainFailed;", "Lcom/wangzan101/mika/core/model/ModelError;", "primary", "entries", "", "Lkotlin/Pair;", "", "<init>", "(Lcom/wangzan101/mika/core/model/ModelError;Ljava/util/List;)V", "getPrimary", "()Lcom/wangzan101/mika/core/model/ModelError;", "getEntries", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ChainFailed extends ModelError {
        private final List<Pair<String, ModelError>> entries;
        private final ModelError primary;

        public final List<Pair<String, ModelError>> getEntries() {
            return this.entries;
        }

        public final ModelError getPrimary() {
            return this.primary;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public ChainFailed(ModelError primary, List<? extends Pair<String, ? extends ModelError>> entries) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(entries, "entries");
            String message = primary.getMessage();
            super(message == null ? "" : message, null, 2, 0 == true ? 1 : 0);
            this.primary = primary;
            this.entries = entries;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$GroupUnavailable;", "Lcom/wangzan101/mika/core/model/ModelError;", ProviderStore.USE_GROUP, "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroup", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GroupUnavailable extends ModelError {
        private final String detail;
        private final String group;

        /* JADX WARN: Multi-variable type inference failed */
        public GroupUnavailable() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ GroupUnavailable(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getGroup() {
            return this.group;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GroupUnavailable(String group, String detail) {
            super((detail.length() == 0 ? new StringBuilder("模型组「").append(group).append("」没有可用的模型") : new StringBuilder("模型组「").append(group).append("」没有可用的模型: ").append(detail)).toString(), null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.group = group;
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelError$GroupExhausted;", "Lcom/wangzan101/mika/core/model/ModelError;", ProviderStore.USE_GROUP, "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroup", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GroupExhausted extends ModelError {
        private final String detail;
        private final String group;

        /* JADX WARN: Multi-variable type inference failed */
        public GroupExhausted() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ GroupExhausted(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getGroup() {
            return this.group;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GroupExhausted(String group, String detail) {
            super((detail.length() == 0 ? new StringBuilder("模型组「").append(group).append("」的模型都达到限额") : new StringBuilder("模型组「").append(group).append("」的模型都达到限额: ").append(detail)).toString(), null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.group = group;
            this.detail = detail;
        }
    }
}
