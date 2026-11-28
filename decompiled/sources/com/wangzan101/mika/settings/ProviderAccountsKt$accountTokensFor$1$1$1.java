package com.wangzan101.mika.settings;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.model.oauth.AccountSession;
import com.wangzan101.mika.core.model.oauth.OauthTokenResult;
import com.wangzan101.mika.core.model.oauth.XaiAuth;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderAccounts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/oauth/OauthTokenResult;", "session", "Lcom/wangzan101/mika/core/model/oauth/AccountSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ProviderAccountsKt$accountTokensFor$1$1$1", f = "ProviderAccounts.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
final class ProviderAccountsKt$accountTokensFor$1$1$1 extends SuspendLambda implements Function2<AccountSession, Continuation<? super OauthTokenResult>, Object> {
    final /* synthetic */ ProviderStore $this_accountTokensFor;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderAccountsKt$accountTokensFor$1$1$1(ProviderStore providerStore, Continuation<? super ProviderAccountsKt$accountTokensFor$1$1$1> continuation) {
        super(2, continuation);
        this.$this_accountTokensFor = providerStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProviderAccountsKt$accountTokensFor$1$1$1 providerAccountsKt$accountTokensFor$1$1$1 = new ProviderAccountsKt$accountTokensFor$1$1$1(this.$this_accountTokensFor, continuation);
        providerAccountsKt$accountTokensFor$1$1$1.L$0 = obj;
        return providerAccountsKt$accountTokensFor$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AccountSession accountSession, Continuation<? super OauthTokenResult> continuation) {
        return ((ProviderAccountsKt$accountTokensFor$1$1$1) create(accountSession, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AccountSession accountSession = (AccountSession) this.L$0;
            if (!Intrinsics.areEqual(accountSession.getProvider(), XaiAuth.PROVIDER)) {
                return new OauthTokenResult.Rejected(EnvironmentCompat.MEDIA_UNKNOWN, true);
            }
            this.label = 1;
            obj = this.$this_accountTokensFor.getXaiAuth().refresh(accountSession, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (OauthTokenResult) obj;
    }
}
