package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.oauth.XaiAuth;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountSignIn.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B#\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/SignInKind;", "", "account", "Lcom/wangzan101/mika/settings/ui/models/AccountProvider;", "label", "", "tag", "<init>", "(Ljava/lang/String;ILcom/wangzan101/mika/settings/ui/models/AccountProvider;Ljava/lang/String;Ljava/lang/String;)V", "getAccount", "()Lcom/wangzan101/mika/settings/ui/models/AccountProvider;", "getLabel", "()Ljava/lang/String;", "getTag", "ChatGpt", "Xai", ProviderStore.OPENROUTER_NAME, "keyPreset", "getKeyPreset", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SignInKind {
    ChatGpt(null, ProviderStore.CHATGPT_NAME, "chatgpt"),
    Xai(AccountProvider.Xai, ProviderStore.XAI_NAME, XaiAuth.PROVIDER),
    OpenRouter(AccountProvider.OpenRouter, ProviderStore.OPENROUTER_NAME, ProviderStore.OPENROUTER_SIGN_IN);

    private final AccountProvider account;
    private final String label;
    private final String tag;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AccountSignIn.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SignInKind.values().length];
            try {
                iArr[SignInKind.ChatGpt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignInKind.Xai.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SignInKind.OpenRouter.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<SignInKind> getEntries() {
        return $ENTRIES;
    }

    SignInKind(AccountProvider accountProvider, String str, String str2) {
        this.account = accountProvider;
        this.label = str;
        this.tag = str2;
    }

    public final AccountProvider getAccount() {
        return this.account;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getKeyPreset() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            return ProviderStore.XAI_ACCOUNT;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return ProviderStore.OPENROUTER_NAME;
    }

    /* JADX INFO: compiled from: AccountSignIn.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/SignInKind$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/settings/ui/models/SignInKind;", "account", "Lcom/wangzan101/mika/settings/ui/models/AccountProvider;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SignInKind of(AccountProvider account) {
            Intrinsics.checkNotNullParameter(account, "account");
            for (SignInKind signInKind : SignInKind.getEntries()) {
                if (signInKind.getAccount() == account) {
                    return signInKind;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
