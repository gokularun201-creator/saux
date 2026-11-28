package com.wangzan101.mika.core.model.chatgpt;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGptAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/chatgpt/TokenResult;", "", "Ok", "Rejected", "Failed", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult$Failed;", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult$Ok;", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult$Rejected;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TokenResult {

    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/model/chatgpt/TokenResult$Ok;", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult;", "tokens", "Lcom/wangzan101/mika/core/model/chatgpt/TokenSet;", "<init>", "(Lcom/wangzan101/mika/core/model/chatgpt/TokenSet;)V", "getTokens", "()Lcom/wangzan101/mika/core/model/chatgpt/TokenSet;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ok implements TokenResult {
        private final TokenSet tokens;

        public static /* synthetic */ Ok copy$default(Ok ok, TokenSet tokenSet, int i, Object obj) {
            if ((i & 1) != 0) {
                tokenSet = ok.tokens;
            }
            return ok.copy(tokenSet);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TokenSet getTokens() {
            return this.tokens;
        }

        public final Ok copy(TokenSet tokens) {
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            return new Ok(tokens);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ok) && Intrinsics.areEqual(this.tokens, ((Ok) other).tokens);
        }

        public int hashCode() {
            return this.tokens.hashCode();
        }

        public String toString() {
            return "Ok(tokens=" + this.tokens + ")";
        }

        public Ok(TokenSet tokens) {
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            this.tokens = tokens;
        }

        public final TokenSet getTokens() {
            return this.tokens;
        }
    }

    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/model/chatgpt/TokenResult$Rejected;", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult;", "code", "", "terminal", "", "detail", "nonJson", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "getTerminal", "()Z", "getDetail", "getNonJson", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rejected implements TokenResult {
        private final String code;
        private final String detail;
        private final boolean nonJson;
        private final boolean terminal;

        public static /* synthetic */ Rejected copy$default(Rejected rejected, String str, boolean z, String str2, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rejected.code;
            }
            if ((i & 2) != 0) {
                z = rejected.terminal;
            }
            if ((i & 4) != 0) {
                str2 = rejected.detail;
            }
            if ((i & 8) != 0) {
                z2 = rejected.nonJson;
            }
            return rejected.copy(str, z, str2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTerminal() {
            return this.terminal;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getNonJson() {
            return this.nonJson;
        }

        public final Rejected copy(String code, boolean terminal, String detail, boolean nonJson) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new Rejected(code, terminal, detail, nonJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejected)) {
                return false;
            }
            Rejected rejected = (Rejected) other;
            return Intrinsics.areEqual(this.code, rejected.code) && this.terminal == rejected.terminal && Intrinsics.areEqual(this.detail, rejected.detail) && this.nonJson == rejected.nonJson;
        }

        public int hashCode() {
            int iHashCode = ((this.code.hashCode() * 31) + Boolean.hashCode(this.terminal)) * 31;
            String str = this.detail;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.nonJson);
        }

        public String toString() {
            return "Rejected(code=" + this.code + ", terminal=" + this.terminal + ", detail=" + this.detail + ", nonJson=" + this.nonJson + ")";
        }

        public Rejected(String code, boolean z, String str, boolean z2) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.terminal = z;
            this.detail = str;
            this.nonJson = z2;
        }

        public /* synthetic */ Rejected(String str, boolean z, String str2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z2);
        }

        public final String getCode() {
            return this.code;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final boolean getNonJson() {
            return this.nonJson;
        }

        public final boolean getTerminal() {
            return this.terminal;
        }
    }

    /* JADX INFO: compiled from: ChatGptAuth.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/model/chatgpt/TokenResult$Failed;", "Lcom/wangzan101/mika/core/model/chatgpt/TokenResult;", "error", "Lcom/wangzan101/mika/core/model/ModelError;", "<init>", "(Lcom/wangzan101/mika/core/model/ModelError;)V", "getError", "()Lcom/wangzan101/mika/core/model/ModelError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements TokenResult {
        private final ModelError error;

        public static /* synthetic */ Failed copy$default(Failed failed, ModelError modelError, int i, Object obj) {
            if ((i & 1) != 0) {
                modelError = failed.error;
            }
            return failed.copy(modelError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModelError getError() {
            return this.error;
        }

        public final Failed copy(ModelError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }

        public Failed(ModelError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final ModelError getError() {
            return this.error;
        }
    }
}
