package com.wangzan101.mika.core.cap.phone.sms;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SmsLoginAutomation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u0001:\u000256Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", "", KnowledgeIndex.APP, "", "signer", "sender", "signature", "account", "accountMarker", "accountField", "codeField", "sendButton", "loginButton", "successView", "successText", "successAccountView", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getApp", "()Ljava/lang/String;", "getSigner", "getSender", "getSignature", "getAccount", "getAccountMarker", "getAccountField", "getCodeField", "getSendButton", "getLoginButton", "getSuccessView", "getSuccessText", "getSuccessAccountView", "scope", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;", "getScope", "()Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;", "valid", "", "getValid", "()Z", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final class SmsLoginProfile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String account;
    private final String accountField;
    private final String accountMarker;
    private final String app;
    private final String codeField;
    private final String loginButton;
    private final String sendButton;
    private final String sender;
    private final String signature;
    private final String signer;
    private final String successAccountView;
    private final String successText;
    private final String successView;

    /* JADX INFO: compiled from: SmsLoginAutomation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SmsLoginProfile> serializer() {
            return SmsLoginProfile$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SmsLoginProfile(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, SerializationConstructorMarker serializationConstructorMarker) {
        if (8191 != (i & 8191)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8191, SmsLoginProfile$$serializer.INSTANCE.getDescriptor());
        }
        this.app = str;
        this.signer = str2;
        this.sender = str3;
        this.signature = str4;
        this.account = str5;
        this.accountMarker = str6;
        this.accountField = str7;
        this.codeField = str8;
        this.sendButton = str9;
        this.loginButton = str10;
        this.successView = str11;
        this.successText = str12;
        this.successAccountView = str13;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(SmsLoginProfile self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.app);
        output.encodeStringElement(serialDesc, 1, self.signer);
        output.encodeStringElement(serialDesc, 2, self.sender);
        output.encodeStringElement(serialDesc, 3, self.signature);
        output.encodeStringElement(serialDesc, 4, self.account);
        output.encodeStringElement(serialDesc, 5, self.accountMarker);
        output.encodeStringElement(serialDesc, 6, self.accountField);
        output.encodeStringElement(serialDesc, 7, self.codeField);
        output.encodeStringElement(serialDesc, 8, self.sendButton);
        output.encodeStringElement(serialDesc, 9, self.loginButton);
        output.encodeStringElement(serialDesc, 10, self.successView);
        output.encodeStringElement(serialDesc, 11, self.successText);
        output.encodeStringElement(serialDesc, 12, self.successAccountView);
    }

    public SmsLoginProfile(String app, String signer, String sender, String signature, String account, String accountMarker, String accountField, String codeField, String sendButton, String loginButton, String successView, String successText, String successAccountView) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(signer, "signer");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(accountMarker, "accountMarker");
        Intrinsics.checkNotNullParameter(accountField, "accountField");
        Intrinsics.checkNotNullParameter(codeField, "codeField");
        Intrinsics.checkNotNullParameter(sendButton, "sendButton");
        Intrinsics.checkNotNullParameter(loginButton, "loginButton");
        Intrinsics.checkNotNullParameter(successView, "successView");
        Intrinsics.checkNotNullParameter(successText, "successText");
        Intrinsics.checkNotNullParameter(successAccountView, "successAccountView");
        this.app = app;
        this.signer = signer;
        this.sender = sender;
        this.signature = signature;
        this.account = account;
        this.accountMarker = accountMarker;
        this.accountField = accountField;
        this.codeField = codeField;
        this.sendButton = sendButton;
        this.loginButton = loginButton;
        this.successView = successView;
        this.successText = successText;
        this.successAccountView = successAccountView;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getSigner() {
        return this.signer;
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getAccountMarker() {
        return this.accountMarker;
    }

    public final String getAccountField() {
        return this.accountField;
    }

    public final String getCodeField() {
        return this.codeField;
    }

    public final String getLoginButton() {
        return this.loginButton;
    }

    public final String getSendButton() {
        return this.sendButton;
    }

    public final String getSuccessAccountView() {
        return this.successAccountView;
    }

    public final String getSuccessText() {
        return this.successText;
    }

    public final String getSuccessView() {
        return this.successView;
    }

    public final SmsLoginScope getScope() {
        return new SmsLoginScope(this.sender, this.signature, this.accountMarker);
    }

    public final boolean getValid() {
        int length;
        if (!new Regex("[a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z0-9_]+)+").matches(this.app) || !new Regex("[a-f0-9]{64}").matches(this.signer) || !getScope().getValid() || !new Regex("[0-9]{4,11}").matches(this.account) || !StringsKt.endsWith$default(this.account, this.accountMarker, false, 2, (Object) null) || 2 > (length = this.successText.length()) || length >= 81) {
            return false;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{this.accountField, this.codeField, this.sendButton, this.loginButton, this.successView, this.successAccountView});
        List<String> list = listListOf;
        if (CollectionsKt.distinct(list).size() != listListOf.size()) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (String str : list) {
                if (!StringsKt.startsWith$default(str, this.app + ":id/", false, 2, (Object) null) || str.length() <= this.app.length() + 4) {
                    return false;
                }
            }
        }
        return true;
    }
}
