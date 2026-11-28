package com.wangzan101.mika.core.model.oauth;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AccountSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/oauth/AccountSignInException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/core/model/oauth/AccountSignInFailure;", "code", "", "cause", "", "<init>", "(Lcom/wangzan101/mika/core/model/oauth/AccountSignInFailure;Ljava/lang/String;Ljava/lang/Throwable;)V", "getReason", "()Lcom/wangzan101/mika/core/model/oauth/AccountSignInFailure;", "getCode", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSignInException extends Exception {
    private final String code;
    private final AccountSignInFailure reason;

    public /* synthetic */ AccountSignInException(AccountSignInFailure accountSignInFailure, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(accountSignInFailure, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : th);
    }

    public final AccountSignInFailure getReason() {
        return this.reason;
    }

    public final String getCode() {
        return this.code;
    }

    public AccountSignInException(AccountSignInFailure reason, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = new StringBuilder();
        sb.append(reason.name());
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            sb.append(": ").append(str);
        }
        super(sb.toString(), th);
        this.reason = reason;
        this.code = str;
    }
}
