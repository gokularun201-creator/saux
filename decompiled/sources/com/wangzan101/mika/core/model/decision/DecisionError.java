package com.wangzan101.mika.core.model.decision;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0004\u0007\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "InvalidRequest", "InvalidResponse", "Network", "Http", "Lcom/wangzan101/mika/core/model/decision/DecisionError$Http;", "Lcom/wangzan101/mika/core/model/decision/DecisionError$InvalidRequest;", "Lcom/wangzan101/mika/core/model/decision/DecisionError$InvalidResponse;", "Lcom/wangzan101/mika/core/model/decision/DecisionError$Network;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DecisionError extends Exception {
    public /* synthetic */ DecisionError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: DecisionModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionError$InvalidRequest;", "Lcom/wangzan101/mika/core/model/decision/DecisionError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InvalidRequest extends DecisionError {
        public InvalidRequest() {
            super("决策请求配置无效", null);
        }
    }

    private DecisionError(String str) {
        super(str);
    }

    /* JADX INFO: compiled from: DecisionModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionError$InvalidResponse;", "Lcom/wangzan101/mika/core/model/decision/DecisionError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InvalidResponse extends DecisionError {
        public InvalidResponse() {
            super("决策模型返回了无效的选择或概率", null);
        }
    }

    /* JADX INFO: compiled from: DecisionModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionError$Network;", "Lcom/wangzan101/mika/core/model/decision/DecisionError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Network extends DecisionError {
        public Network() {
            super("决策模型网络连接失败或请求超时", null);
        }
    }

    /* JADX INFO: compiled from: DecisionModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionError$Http;", "Lcom/wangzan101/mika/core/model/decision/DecisionError;", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(I)V", "getStatus", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Http extends DecisionError {
        private final int status;

        public Http(int i) {
            super("决策模型请求失败(HTTP " + i + ")", null);
            this.status = i;
        }

        public final int getStatus() {
            return this.status;
        }
    }
}
